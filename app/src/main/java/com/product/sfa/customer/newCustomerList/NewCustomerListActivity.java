package com.product.sfa.customer.newCustomerList;

import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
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
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.HomeActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.NewHomeActivity;
import com.product.sfa.R;
import com.product.sfa.calenderView.WeekViewActivity;
import com.product.sfa.customer.NoTransactionReasonForSequenceoverride;
import com.product.sfa.customer.customerlist.AddNewCustomerActivity;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.DismissKeyboard;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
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
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.routeMapPHP;
import static com.product.sfa.utils.volley.Constants.routeMapRequestKeys;
import static com.product.sfa.utils.volley.Constants.routeMapTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

public class NewCustomerListActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomerListListener {


    private ArrayList<CustomerDataModel> customer_list = new ArrayList<>();
    private ArrayList<CustomerDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    private RecyclerView rvCustomer;
    LanguageManager languageManager;
    ProgressBar progressBar;
    TextView tvIdealRouteDistance, tvIdelTimeDistance,tvcust_list;
    RelativeLayout rl_title, rlBack,rl_calender,rlOppurtunity,rlFilter,rlFilterDetail,rlClear;
    EditText etSearch;
    ImageView ivBack, ivSearch, ivClear, iv_menu;
    TextView tvActivityTitle, tv_customer_count;
    View albView,viewPopUp;
    String cus_id, transaction_id;
    private NewCustomerListAdapter customerListAdapter;
    CardView cv_maps, cv_Idealtime;
    private Spinner scheduleSpinner, cusTypeSpinner, areaSpinner;
    SpinnerAdapter schAdapter, typeAdapter, areaAdapter;
    boolean loadMapData = false;
    String selectedCusType = "0", selectedArea = "0", selectedSch = "1";
    String selectedSchsign = "";
    private FusedLocationProviderClient client;
    boolean scheduledTouchFlag = false, areaTouchFlag = false, typeTouchFlag = false;
    private ArrayList<SpinnerDataModel> cusTypeList;
    private ArrayList<SpinnerDataModel> schList, areaList;
    String idealRouteString = "", idealTimeString = "";
    RelativeLayout relIdealRoute, relIdealTime;
    android.widget.ProgressBar pbIdealRoute, pbIdealTime;
    String selectSpinnerId = "-1";
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    CardView cvTabCash,cvTabCredit,cvTabTempCredit;
    TextView tvScheduledTab,tvUnScheduledTab,tvAllTab,tvDeliveryTab,tvAllCustomersTab,tvDeliveryTab2,tvReturnTab,tvAllTab2,tvPreviousTab,tvTodayTab,tvFutureTab,tvAllDate,
                 tvCashLabel,tvCreditLabel,tvTempCredit;
    ImageView ivCashChecked,ivCreditChecked,ivTcChecked;
    Boolean CashChecked = true,CreditChecked = true,TcChecked = true;
    int Sch=1,UnSchedled=0,all=0;
    int Del=0,AllDel=1;
    int Delivery2=0,Return=0,AllCustomer=1;
    int today=0,previous=0,future=0,allDates=1;
    LinearLayout llTabScheduledContainner,llTabDeliveryContainner,llTabDeliveryReturnContainner,llTabDatesContainner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        LocationTableAdapter.init(this);
        AreaListTableAdapter.init(this);
        TypeListTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_customer_list);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
        initSpinners();
        listeners();
        checkLocationPermission();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        // callIdealRoutePhp();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onResume() {
        super.onResume();
        getcustomerdata();
        //   clearData();
        // filteredCustomers();
        //   customer_list.clear();
        //  customer_list.addAll(CustomerTableAdapter.getAllRouteCustomers());
        initCustomerRecyclerView();
        filteredCustomers();

    }

    @Override
    public void onBackPressed() {
        StartEndDayProcessSharedPref.setSearchText(etSearch.getText().toString());
        //Intent intent = new Intent(CustomerListActivity.this, HomeActivity.class);
        Intent intent = new Intent(NewCustomerListActivity.this, NewHomeActivity.class);
        startActivity(intent);
        finish();
    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void filteredCustomers() {
        customer_list.clear();
        if (progressBar.isShowing()) {
            progressBar.show();
        }

        if (LoginSharedPref.getRouteType().equals("FS")) {

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.US);
            LocalDate now = LocalDate.now();
            String date2 = formatter.format(now);

            // Parse the date string back to a LocalDate object
            LocalDate dateObj = LocalDate.parse(date2, formatter);

            // Format the LocalDate object as desired
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

            String dateS=dateObj.format(outputFormatter);
            String date  = dateS;

            if (allDates==1) {
                selectedSch = "0";
                selectedSchsign="";
                tvcust_list.setText(R.string.customers);


            }
            else if (future==1) {
                selectedSch = date;
                selectedSchsign=">";
                tvcust_list.setText(R.string.customers);

            }
            else if (today==1) {
                selectedSch = date;
                selectedSchsign="=";
                tvcust_list.setText(R.string.customers);

            } else if (previous==1) {
                selectedSch = date;
                selectedSchsign="<";
                tvcust_list.setText(R.string.customers);

            }

            getCustomerDataFilterForFS();
            tv_customer_count.setText(String.valueOf(customer_list.size()));

        }
        else if (LoginSharedPref.getRouteType().equals("DL")) {

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.US);
            LocalDate now = LocalDate.now();
            String date2 = formatter.format(now);

            // Parse the date string back to a LocalDate object
            LocalDate dateObj = LocalDate.parse(date2, formatter);

            // Format the LocalDate object as desired
            DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

            String dateS=dateObj.format(outputFormatter);
            String date  = dateS;


            if (AllDel==1) {
                selectedSch = "0";
                selectedSchsign="";
            }
            else if (Del==1) {

                String date1 = formatter.format(now);

                // Parse the date string to a LocalDate object
                DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy",Locale.US);
                LocalDate dateObj1 = LocalDate.parse(date1, formatter1);

                // Format the LocalDate object as desired
                DateTimeFormatter outputFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

                String S=dateObj.format(outputFormatter1);
                selectedSch = S;
                selectedSchsign="=";
            }

            getCustomerDataFilterForDL();
            tv_customer_count.setText(String.valueOf(customer_list.size()));

        }
        else if (LoginSharedPref.getRouteType().equals("DO")){
            if (AllCustomer==1) {
                selectedSch = "0";
                tvcust_list.setText(R.string.all_customers);

            } else if (Delivery2==1) {
                selectedSch = "D";
                tvcust_list.setText(R.string.Delivery_Customer);

            } else if (Return==1) {
                selectedSch = "R";
                tvcust_list.setText(R.string.return_Customer);

            }
            Loggable.d("SelectedItems", "Area: " + selectedArea + ", type:" + selectedCusType);
            getCustomerDataFilterDO();

            customerListAdapter.notifyDataSetChanged();
            tv_customer_count.setText(String.valueOf(customer_list.size()));

        }
        else
        {
            if(!StartEndDayProcessSharedPref.getCus_type().equals("")) {
                if (StartEndDayProcessSharedPref.getCus_type().equals("All")) {
                    all = 1;
                    tvAllTab.setTextColor(getResources().getColor(R.color.white)); //selected
                    tvAllTab.setBackgroundResource(R.drawable.button_blue_all);
                    tvScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                    tvScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);
                    tvUnScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                    tvUnScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);
                } else if (StartEndDayProcessSharedPref.getCus_type().equals("Scheduled")) {
                    Sch = 1;
                    tvcust_list.setText(R.string.scheduled_cus);
                    tvScheduledTab.setTextColor(getResources().getColor(R.color.white)); //selected
                    tvScheduledTab.setBackgroundResource(R.drawable.button_blue_all);
                    tvUnScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                    tvUnScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);
                    tvAllTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                    tvAllTab.setBackgroundResource(R.drawable.tab_background_containner);
                } else {
                    UnSchedled = 1;
                    tvUnScheduledTab.setTextColor(getResources().getColor(R.color.white)); //selected
                    tvUnScheduledTab.setBackgroundResource(R.drawable.button_blue_all);
                    StartEndDayProcessSharedPref.setCus_type(tvUnScheduledTab.getText().toString());

                    tvScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                    tvScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);

                    tvAllTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                    tvAllTab.setBackgroundResource(R.drawable.tab_background_containner);
                }
            }
            if (all==1) {
                selectedSch = "0";
                tvcust_list.setText(R.string.all_customers);


            } else if (UnSchedled==1) {
                selectedSch = "N";
                tvcust_list.setText(R.string.unscheduled_cus);


            } else if (Sch==1) {
                selectedSch = "Y";

            }
            getCustomerDataFilter();
            tv_customer_count.setText(String.valueOf(customer_list.size()));

        }
        customerListAdapter.updateList(filter(etSearch.getText().toString()));
        tv_customer_count.setText(String.valueOf(customer_list.size()));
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
                model.setRcs_CusType(list.get(i).getRcs_CusType());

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

        customer_list.clear();
        double longitude=0;
        double latitude=0;

        try {
            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            longitude = Double.parseDouble(locData.getLongitude());
            latitude = Double.parseDouble(locData.getLatitude());
        }
        catch (Exception e){

        }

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
            model.setArdata(item_list.get(i).getArdata());
            model.setOrddata(item_list.get(i).getOrddata());
            model.setInvdata(item_list.get(i).getInvdata());
            model.setCus_end_status(item_list.get(i).getCus_end_status());
            model.setCus_area_name(item_list.get(i).getCus_area_name());
            model.setCus_type_name(item_list.get(i).getCus_type_name());
            model.setRcs_CusType(item_list.get(i).getRcs_CusType());
            try {

                String[] tempArray = item_list.get(i).getCus_GeoCode().split(",");
                double cusLongitude = Double.parseDouble(tempArray[1]);
                double cusLatitude = Double.parseDouble(tempArray[0]);

                float[] results = new float[1];
                Location.distanceBetween(latitude, longitude, cusLatitude, cusLongitude, results);

//                    if (results[0] < 1000) {
//                        // Show in meters
//                        //    model.setLocDistance(String.format(Locale.getDefault(), "You are %.0f m away from this customer", results[0]));
//                        model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %.0f m "+getResources().getString(R.string.away_from_this_customer), results[0]));
//                    } else {
//                        // Show in kilometers with 4 decimal places
//                        float distanceInKm = results[0] / 1000f;
//                        model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %."+ StartEndDayProcessSharedPref.getDecimalcount()+"f km "+getResources().getString(R.string.away_from_this_customer), distanceInKm));
//                    }
                String distanceText;

                if (results[0] < 1000) {
                    // Distance in meters
                    String distance = String.format(Locale.ENGLISH, "%.0f", results[0]); // force English digits
                    distanceText = distance + " m " ;
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " m " +
//                            getResources().getString(R.string.away_from_this_customer);
                } else {
                    // Distance in kilometers
                    float distanceInKm = results[0] / 1000f;
                    String distance = String.format(Locale.ENGLISH, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", distanceInKm);
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " km " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " km " ;
                }

                model.setLocDistance(distanceText);


                // float distanceInKm = results[0] / 1000;
                // model.setLocDistance(String.valueOf(distanceInKm));
            } catch (Exception e) {

            }
            if (cus_id.equals(item_list.get(i).getCus_ID())) {
                customer_list.add(0, model);
            } else {
                customer_list.add(model);
            }


        }
        customerListAdapter.notifyDataSetChanged();
        /////////////


        //commented by Hrishi on 17June2023
        // callIdealRoutePhp("N");
        // callIdealTimePhp("N");
    }
    private void getCustomerDataFilterForFS() {
        customer_list.clear();
        double longitude=0;
        double latitude=0;
//        if(!LocationTableAdapter.isTableEmpty()) {
//            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//            longitude = Double.parseDouble(locData.getLongitude());
//            latitude = Double.parseDouble(locData.getLatitude());
//        }
        try {
            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            longitude = Double.parseDouble(locData.getLongitude());
            latitude = Double.parseDouble(locData.getLatitude());
        }
        catch (Exception e){

        }
        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditionsForFS(selectedSch,selectedSchsign, areaList.get(areaSpinner.getSelectedItemPosition()).getId(), cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId(),getWhereQuery());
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
            model.setArdata(item_list.get(i).getArdata());
            model.setOrddata(item_list.get(i).getOrddata());
            model.setInvdata(item_list.get(i).getInvdata());
            model.setCus_end_status(item_list.get(i).getCus_end_status());
            model.setCus_area_name(item_list.get(i).getCus_area_name());
            model.setCus_type_name(item_list.get(i).getCus_type_name());
            model.setRcs_CusType(item_list.get(i).getRcs_CusType());
            try {

                String[] tempArray = item_list.get(i).getCus_GeoCode().split(",");
                double cusLongitude = Double.parseDouble(tempArray[1]);
                double cusLatitude = Double.parseDouble(tempArray[0]);

                float[] results = new float[1];
                Location.distanceBetween(latitude, longitude, cusLatitude, cusLongitude, results);

//                if (results[0] < 1000) {
//                    // Show in meters
//                //    model.setLocDistance(String.format(Locale.getDefault(), "You are %.0f m away from this customer", results[0]));
//                    model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %.0f m "+getResources().getString(R.string.away_from_this_customer), results[0]));
//                } else {
//                    // Show in kilometers with 4 decimal places
//                    float distanceInKm = results[0] / 1000f;
//                    model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %."+ StartEndDayProcessSharedPref.getDecimalcount()+"f km "+getResources().getString(R.string.away_from_this_customer), distanceInKm));
//                }
                String distanceText;

                if (results[0] < 1000) {
                    // Distance in meters
                    String distance = String.format(Locale.ENGLISH, "%.0f", results[0]); // force English digits
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " m " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " m " ;
                } else {
                    // Distance in kilometers
                    float distanceInKm = results[0] / 1000f;
                    String distance = String.format(Locale.ENGLISH, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", distanceInKm);
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " km " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " km " ;
                }

                model.setLocDistance(distanceText);


                // float distanceInKm = results[0] / 1000;
                // model.setLocDistance(String.valueOf(distanceInKm));
            } catch (Exception e) {

            }
            if (cus_id.equals(item_list.get(i).getCus_ID())) {
                customer_list.add(0, model);
            } else {
                customer_list.add(model);
            }

        }
        customerListAdapter.notifyDataSetChanged();

        //commented by Hrishi on 17June2023
        // callIdealRoutePhp("N");
        // callIdealTimePhp("N");
    }
    private void getCustomerDataFilterForDL() {
        customer_list.clear();
        double longitude=0;
        double latitude=0;
        try {
            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            longitude = Double.parseDouble(locData.getLongitude());
            latitude = Double.parseDouble(locData.getLatitude());
        }
        catch (Exception e){

        }
        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditionsForDL(selectedSch,selectedSchsign, areaList.get(areaSpinner.getSelectedItemPosition()).getId(), cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId(),getWhereQuery());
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
            model.setArdata(item_list.get(i).getArdata());
            model.setOrddata(item_list.get(i).getOrddata());
            model.setInvdata(item_list.get(i).getInvdata());
            model.setCus_end_status(item_list.get(i).getCus_end_status());
            model.setCus_area_name(item_list.get(i).getCus_area_name());
            model.setCus_type_name(item_list.get(i).getCus_type_name());
            model.setRcs_CusType(item_list.get(i).getRcs_CusType());
            model.setRcs_DelNoteInvoiceType(item_list.get(i).getRcs_DelNoteInvoiceType());
            try {

                String[] tempArray = item_list.get(i).getCus_GeoCode().split(",");
                double cusLongitude = Double.parseDouble(tempArray[1]);
                double cusLatitude = Double.parseDouble(tempArray[0]);

                float[] results = new float[1];
                Location.distanceBetween(latitude, longitude, cusLatitude, cusLongitude, results);

//
//                if (results[0] < 1000) {
//                    // Show in meters
//                    //    model.setLocDistance(String.format(Locale.getDefault(), "You are %.0f m away from this customer", results[0]));
//                    model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %.0f m "+getResources().getString(R.string.away_from_this_customer), results[0]));
//                } else {
//                    // Show in kilometers with 4 decimal places
//                    float distanceInKm = results[0] / 1000f;
//                    model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %."+ StartEndDayProcessSharedPref.getDecimalcount()+"f km "+getResources().getString(R.string.away_from_this_customer), distanceInKm));
//                }
                String distanceText;

                if (results[0] < 1000) {
                    // Distance in meters
                    String distance = String.format(Locale.ENGLISH, "%.0f", results[0]); // force English digits
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " m " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " m " ;
                } else {
                    // Distance in kilometers
                    float distanceInKm = results[0] / 1000f;
                    String distance = String.format(Locale.ENGLISH, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", distanceInKm);
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " km " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " km " ;
                }

                model.setLocDistance(distanceText);


                // float distanceInKm = results[0] / 1000;
                // model.setLocDistance(String.valueOf(distanceInKm));
            } catch (Exception e) {

            }
            if (cus_id.equals(item_list.get(i).getCus_ID())) {
                customer_list.add(0, model);
            } else {
                customer_list.add(model);
            }

        }
        customerListAdapter.notifyDataSetChanged();

        //commented by Hrishi on 17June2023
        // callIdealRoutePhp("N");
        // callIdealTimePhp("N");
    }
    private void getCustomerDataFilterDO() {
//        try {
        customer_list.clear();
        double longitude=0;
        double latitude=0;
        try {
            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            longitude = Double.parseDouble(locData.getLongitude());
            latitude = Double.parseDouble(locData.getLatitude());
        }
        catch (Exception e){

        }
        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditionsForDO( areaList.get(areaSpinner.getSelectedItemPosition()).getId(), cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId(),selectedSch,getWhereQuery());

        for (int i = 0; i < item_list.size(); i++) {

            CustomerDataModel model = new CustomerDataModel();
            model.setpKey(item_list.get(i).getpKey());
            model.setCus_ID(item_list.get(i).getCus_ID());
            if (languageManager.getLang().equals("en")) {
                model.setCus_Name(item_list.get(i).getCus_Name());
            } else {
                model.setCus_Name(item_list.get(i).getCusNameArabic());
            }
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
            model.setArdata(item_list.get(i).getArdata());
            model.setOrddata(item_list.get(i).getOrddata());
            model.setInvdata(item_list.get(i).getInvdata());
            model.setCus_end_status(item_list.get(i).getCus_end_status());
            model.setCus_area_name(item_list.get(i).getCus_area_name());
            model.setCus_type_name(item_list.get(i).getCus_type_name());
            model.setRcs_CusType(item_list.get(i).getRcs_CusType());
            model.setRcs_DelNoteInvoiceType(item_list.get(i).getRcs_DelNoteInvoiceType());

            try {

                String[] tempArray = item_list.get(i).getCus_GeoCode().split(",");
                double cusLongitude = Double.parseDouble(tempArray[1]);
                double cusLatitude = Double.parseDouble(tempArray[0]);

                float[] results = new float[1];
                Location.distanceBetween(latitude, longitude, cusLatitude, cusLongitude, results);


//                if (results[0] < 1000) {
//                    // Show in meters
//                    //    model.setLocDistance(String.format(Locale.getDefault(), "You are %.0f m away from this customer", results[0]));
//                    model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %.0f m "+getResources().getString(R.string.away_from_this_customer), results[0]));
//                } else {
//                    // Show in kilometers with 4 decimal places
//                    float distanceInKm = results[0] / 1000f;
//                    model.setLocDistance(String.format(Locale.getDefault(), getResources().getString(R.string.you_are)+" %."+ StartEndDayProcessSharedPref.getDecimalcount()+"f km "+getResources().getString(R.string.away_from_this_customer), distanceInKm));
//                }
                String distanceText;

                if (results[0] < 1000) {
                    // Distance in meters
                    String distance = String.format(Locale.ENGLISH, "%.0f", results[0]); // force English digits
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " m " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " m " ;
                } else {
                    // Distance in kilometers
                    float distanceInKm = results[0] / 1000f;
                    String distance = String.format(Locale.ENGLISH, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", distanceInKm);
//                    distanceText = getResources().getString(R.string.you_are) + " " + distance + " km " +
//                            getResources().getString(R.string.away_from_this_customer);
                    distanceText = distance + " km " ;
                }

                model.setLocDistance(distanceText);


                // float distanceInKm = results[0] / 1000;
                // model.setLocDistance(String.valueOf(distanceInKm));
            } catch (Exception e) {

            }
            if (cus_id.equals(item_list.get(i).getCus_ID())) {
                customer_list.add(0, model);
            } else {
                customer_list.add(model);
            }
        }
        customerListAdapter.notifyDataSetChanged();
//        }
//        catch (Exception e){
////            Log.d("Error Message", String.valueOf(e));
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//
//        }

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

        cusTypeList = new ArrayList<>();
        ArrayList<TypeModel> typeList = TypeListTableAdapter.getAllType();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.filter_by_custype));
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

        typeAdapter = new SpinnerAdapter(NewCustomerListActivity.this, cusTypeList);
        cusTypeSpinner.setAdapter(typeAdapter);


        areaList = new ArrayList<>();
        ArrayList<AreaModel> areas = AreaListTableAdapter.getAllArea();
        dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.filter_by_area));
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

        areaAdapter = new SpinnerAdapter(NewCustomerListActivity.this, areaList);
        areaSpinner.setAdapter(areaAdapter);

        schList = new ArrayList<>();

//        if(LoginSharedPref.getRouteType().equals("SL")) {
//            String[] data = {getResources().getString(R.string.all_customers), getResources().getString(R.string.scheduled), getResources().getString(R.string.unscheduled)};
//
//            for (int i = 0; i < data.length; i++) {
//                dataModel = new SpinnerDataModel();
//                dataModel.setId(String.valueOf(i));
//                dataModel.setName(data[i]);
//                schList.add(dataModel);
//            }
//            schAdapter = new SpinnerAdapter(NewCustomerListActivity.this, schList);
//            scheduleSpinner.setAdapter(schAdapter);
//
//            if (cus_id.equals("0")) {
//
//                if (CustomerTableAdapter.isScheduledCustomers().size() > 0) {
//                    scheduleSpinner.setSelection(1);
//                } else {
//                    scheduleSpinner.setSelection(0);
//                }
//
//            } else {
//                scheduleSpinner.setSelection(0);
//            }
//        }
//        else if(LoginSharedPref.getRouteType().equals("FS")) {
//            String[] data = {getResources().getString(R.string.all_dates), getResources().getString(R.string.previous_date), getResources().getString(R.string.today_date),getResources().getString(R.string.future_date)};
//
//            for (int i = 0; i < data.length; i++) {
//                dataModel = new SpinnerDataModel();
//                dataModel.setId(String.valueOf(i));
//                dataModel.setName(data[i]);
//                schList.add(dataModel);
//            }
//            schAdapter = new SpinnerAdapter(NewCustomerListActivity.this, schList);
//            scheduleSpinner.setAdapter(schAdapter);
//
//            if (cus_id.equals("0")) {
//
//                if (CustomerTableAdapter.isScheduledCustomers().size() > 0) {
//                    scheduleSpinner.setSelection(2);
//                } else {
//                    scheduleSpinner.setSelection(0);
//                }
//
//            } else {
//                scheduleSpinner.setSelection(0);
//            }
//        }
//        else if(LoginSharedPref.getRouteType().equals("DL") || LoginSharedPref.getRouteType().equals("OD")) {
//            String[] data = {getResources().getString(R.string.all_customers), getResources().getString(R.string.delivery)};
//
//            for (int i = 0; i < data.length; i++) {
//                dataModel = new SpinnerDataModel();
//                dataModel.setId(String.valueOf(i));
//                dataModel.setName(data[i]);
//                schList.add(dataModel);
//            }
//            schAdapter = new SpinnerAdapter(NewCustomerListActivity.this, schList);
//            scheduleSpinner.setAdapter(schAdapter);
//
//            if (cus_id.equals("0")) {
//
//                if (CustomerTableAdapter.isScheduledCustomers().size() > 0) {
//                    scheduleSpinner.setSelection(1);
//                } else {
//                    scheduleSpinner.setSelection(0);
//                }
//
//            } else {
//                scheduleSpinner.setSelection(0);
//            }
//        }
//        else if(LoginSharedPref.getRouteType().equals("DO")) {
//            String[] data = {getResources().getString(R.string.all_customers), getResources().getString(R.string.delivery),getResources().getString(R.string.Return)};
//
//            for (int i = 0; i < data.length; i++) {
//                dataModel = new SpinnerDataModel();
//                dataModel.setId(String.valueOf(i));
//                dataModel.setName(data[i]);
//                schList.add(dataModel);
//            }
//            schAdapter = new SpinnerAdapter(NewCustomerListActivity.this, schList);
//            scheduleSpinner.setAdapter(schAdapter);
//
//            if (cus_id.equals("0")) {
//
//                if (CustomerTableAdapter.isScheduledCustomers().size() > 0) {
//                    scheduleSpinner.setSelection(1);
//                } else {
//                    scheduleSpinner.setSelection(0);
//                }
//
//            } else {
//                scheduleSpinner.setSelection(0);
//            }
//        }
//        else {
//            String[] data = {getResources().getString(R.string.all_customers), getResources().getString(R.string.scheduled), getResources().getString(R.string.unscheduled)};
//
//            for (int i = 0; i < data.length; i++) {
//                dataModel = new SpinnerDataModel();
//                dataModel.setId(String.valueOf(i));
//                dataModel.setName(data[i]);
//                schList.add(dataModel);
//            }
//            schAdapter = new SpinnerAdapter(NewCustomerListActivity.this, schList);
//            scheduleSpinner.setAdapter(schAdapter);
//
//            if (cus_id.equals("0")) {
//
//                if (CustomerTableAdapter.isScheduledCustomers().size() > 0) {
//                    scheduleSpinner.setSelection(1);
//                } else {
//                    scheduleSpinner.setSelection(0);
//                }
//
//            } else {
//                scheduleSpinner.setSelection(0);
//            }
//        }


    }

    private void getcustomerdata() {
        onGoingTransaction_list.clear();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {
            cus_id = onGoingTransaction_list.get(0).getCusID();
            transaction_id = onGoingTransaction_list.get(0).getTransactionID();
        } else {
            cus_id = "0";
            transaction_id = "0";
        }

        customerListAdapter = new NewCustomerListAdapter(this, customer_list, cus_id, transaction_id);
        rvCustomer.setAdapter(customerListAdapter);


    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        iv_menu = findViewById(R.id.iv_menu);
        rl_calender = findViewById(R.id.rl_calender_layout);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        rl_title = albView.findViewById(R.id.rl_title);
        tv_customer_count = findViewById(R.id.tv_customer_count);
//        scheduleSpinner = findViewById(R.id.sp_schedule);
        areaSpinner = findViewById(R.id.sp_area_list);
        cusTypeSpinner = findViewById(R.id.sp_cus_type);
//        cv_maps = findViewById(R.id.cv_maps);
        cv_Idealtime = findViewById(R.id.cv_ideal_time);
        tvIdealRouteDistance = findViewById(R.id.tv_km_hr_min);
        tvIdelTimeDistance = findViewById(R.id.tv_km_min);
        relIdealRoute = findViewById(R.id.rel_ideal_route);
        relIdealTime = findViewById(R.id.rel_ideal_time);
        pbIdealRoute = findViewById(R.id.pb_ideal_route);
        pbIdealTime = findViewById(R.id.pb_ideal_time);
        ivCashChecked = findViewById(R.id.imgCash);
        ivCreditChecked = findViewById(R.id.imgCredit);
        ivTcChecked = findViewById(R.id.imgTempCredit);
        tvcust_list = findViewById(R.id.tv_label_customer_list);
        languageManager = new LanguageManager(this);
//        scheduleSpinner.setFocusableInTouchMode(true);
        areaSpinner.setFocusableInTouchMode(true);
        cusTypeSpinner.setFocusableInTouchMode(true);
        client = LocationServices.getFusedLocationProviderClient(this);
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);

        new DismissKeyboard(this, findViewById(R.id.rl_customer_operations_home));

        rlOppurtunity = albView.findViewById(R.id.rl_oppurtunity);
        
        tvScheduledTab = findViewById(R.id.tabScheduled);
        tvUnScheduledTab = findViewById(R.id.tabUnscheduled);
        tvAllTab = findViewById(R.id.tabAll);
        
        tvDeliveryTab = findViewById(R.id.tabDelivery);
        tvAllCustomersTab = findViewById(R.id.tabAllCustomers);
        
        tvDeliveryTab2 = findViewById(R.id.tabDelivery2);
        tvReturnTab = findViewById(R.id.tabReturn);
        tvAllTab2 = findViewById(R.id.tabAll2);

        tvPreviousTab = findViewById(R.id.tabPrevious);
        tvTodayTab = findViewById(R.id.tabToday);
        tvFutureTab = findViewById(R.id.tabFuture);
        tvAllDate = findViewById(R.id.tabAll3);
        
        cvTabCash = findViewById(R.id.tabCash);
        cvTabCredit = findViewById(R.id.tabCredit);
        cvTabTempCredit = findViewById(R.id.tabTempCredit);
        rlClear = findViewById(R.id.rl_clear);
        rlFilter = findViewById(R.id.rl_filter);
        rlFilterDetail = findViewById(R.id.rl_filtering_section);
        tvCashLabel = findViewById(R.id.tvCash);
        tvCreditLabel = findViewById(R.id.tvCredit);
        tvTempCredit = findViewById(R.id.tvTempCredit);
        llTabScheduledContainner = findViewById(R.id.tabContainer);
        llTabDeliveryContainner = findViewById(R.id.tabContainer2);
        llTabDeliveryReturnContainner = findViewById(R.id.tabContainer3);
        llTabDatesContainner = findViewById(R.id.tabContainer4);

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.customers));
//        if (LoginSharedPref.getEnableOptCreation().equals("Y")) {
//            iv_menu.setVisibility(View.VISIBLE);
//        }
//        else {
//            iv_menu.setVisibility(View.GONE);
//        }//
        iv_menu.setVisibility(View.VISIBLE);
        if (LoginSharedPref.getRotEnableCalenderView().equals("Y")) {
            rl_calender.setVisibility(View.VISIBLE);
        }
        else {
            rl_calender.setVisibility(View.GONE);
        }

        etSearch.setText(StartEndDayProcessSharedPref.getSearchText());
        if (etSearch.getText().length() > 0) {
            rlClear.setVisibility(View.VISIBLE);
            rlFilter.setVisibility(View.GONE);
        } else {
            rlClear.setVisibility(View.INVISIBLE);
            rlFilter.setVisibility(View.VISIBLE);
        }
        ivCashChecked.setImageResource(R.drawable.tick_s);
        ivCreditChecked.setImageResource(R.drawable.tick_s);
        ivTcChecked.setImageResource(R.drawable.tick_s);
        tvCashLabel.setTextColor(getResources().getColor(R.color.blue1));
        tvCreditLabel.setTextColor(getResources().getColor(R.color.blue1));
        tvTempCredit.setTextColor(getResources().getColor(R.color.blue1));

        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
        pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
        if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan) > 0)) {
            iv_menu.setAlpha(0.3f);
            iv_menu.setEnabled(false);
        }else {
            iv_menu.setAlpha(1f);
            iv_menu.setEnabled(true);
        }
        rlFilterDetail.setVisibility(View.GONE);
        if (LoginSharedPref.getRouteType().equals("FS")) {
            llTabDatesContainner.setVisibility(View.VISIBLE);
            llTabScheduledContainner.setVisibility((View.GONE));
            llTabDeliveryContainner.setVisibility((View.GONE));
            llTabDeliveryReturnContainner.setVisibility((View.GONE));
        }
        else if (LoginSharedPref.getRouteType().equals("DL")) {
            llTabDatesContainner.setVisibility(View.GONE);
            llTabScheduledContainner.setVisibility((View.GONE));
            llTabDeliveryContainner.setVisibility((View.VISIBLE));
            llTabDeliveryReturnContainner.setVisibility((View.GONE));
        }
        else if (LoginSharedPref.getRouteType().equals("DO")) {
            llTabDatesContainner.setVisibility(View.GONE);
            llTabScheduledContainner.setVisibility((View.GONE));
            llTabDeliveryContainner.setVisibility((View.GONE));
            llTabDeliveryReturnContainner.setVisibility((View.VISIBLE)); 
        }
        else{
            llTabDatesContainner.setVisibility(View.GONE);
            llTabScheduledContainner.setVisibility((View.VISIBLE));
            llTabDeliveryContainner.setVisibility((View.GONE));
            llTabDeliveryReturnContainner.setVisibility((View.GONE));
        }

    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        etSearch.setText("");
        rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        customerListAdapter = new NewCustomerListAdapter(this, customer_list, cus_id, transaction_id);
        rvCustomer.setAdapter(customerListAdapter);
    }

    private void clearData() {
        customer_list.clear();
        customerListAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        //Scheduled,unscheduled and All
        tvScheduledTab.setOnClickListener(view -> {
            if(Sch==0) {
                Sch = 1;
                UnSchedled = 0;
                all = 0;
                tvcust_list.setText(R.string.scheduled_cus);
                tvScheduledTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvScheduledTab.setBackgroundResource(R.drawable.button_blue_all);
                StartEndDayProcessSharedPref.setCus_type(tvScheduledTab.getText().toString());
                tvUnScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvUnScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllTab.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }

        });
        tvUnScheduledTab.setOnClickListener(view -> {
            if(UnSchedled==0) {
                Sch = 0;
                UnSchedled = 1;
                all = 0;
                tvcust_list.setText(R.string.unscheduled_cus);

                tvUnScheduledTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvUnScheduledTab.setBackgroundResource(R.drawable.button_blue_all);
                StartEndDayProcessSharedPref.setCus_type(tvUnScheduledTab.getText().toString());

                tvScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllTab.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvAllTab.setOnClickListener(view -> {
            if(all==0) {

                Sch = 0;
                UnSchedled = 0;
                all = 1;
                tvcust_list.setText(R.string.all_customers);

                tvAllTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvAllTab.setBackgroundResource(R.drawable.button_blue_all);
                StartEndDayProcessSharedPref.setCus_type(tvAllTab.getText().toString());

                tvScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvUnScheduledTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvUnScheduledTab.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        //DElivery and All
        tvDeliveryTab.setOnClickListener(view -> {
            if(Del==0) {
                Del = 1;
                AllDel = 0;

                tvDeliveryTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvDeliveryTab.setBackgroundResource(R.drawable.button_blue_all);

                tvAllCustomersTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllCustomersTab.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvAllCustomersTab.setOnClickListener(view -> {
            if(AllDel==0) {
                Del = 0;
                AllDel = 1;

                tvAllCustomersTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvAllCustomersTab.setBackgroundResource(R.drawable.button_blue_all);

                tvDeliveryTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvDeliveryTab.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        // Delivery,Return and All
        tvDeliveryTab2.setOnClickListener(view -> {
            if(Delivery2==0) {
                Delivery2 = 1;
                Return = 0;
                AllCustomer = 0;

                tvDeliveryTab2.setTextColor(getResources().getColor(R.color.white)); //selected
                tvDeliveryTab2.setBackgroundResource(R.drawable.button_blue_all);

                tvReturnTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvReturnTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllTab2.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllTab2.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvReturnTab.setOnClickListener(view -> {
            if(Return==0) {
                Delivery2 = 0;
                Return = 1;
                AllCustomer = 0;

                tvReturnTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvReturnTab.setBackgroundResource(R.drawable.button_blue_all);

                tvDeliveryTab2.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvDeliveryTab2.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllTab2.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllTab2.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvAllTab2.setOnClickListener(view -> {
            if(AllCustomer==0) {
                Delivery2 = 0;
                Return = 0;
                AllCustomer = 1;

                tvAllTab2.setTextColor(getResources().getColor(R.color.white)); //selected
                tvAllTab2.setBackgroundResource(R.drawable.button_blue_all);

                tvReturnTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvReturnTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvDeliveryTab2.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvDeliveryTab2.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        // Filtering based on dates
        //today,previous,future,allDates
        tvPreviousTab.setOnClickListener(view -> {
            if(previous==0) {
                today = 0;
                previous = 1;
                future = 0;
                allDates = 0;

                tvPreviousTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvPreviousTab.setBackgroundResource(R.drawable.button_blue_all);

                tvTodayTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvTodayTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvFutureTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvFutureTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllDate.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllDate.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvTodayTab.setOnClickListener(view -> {
            if(today==0) {
                today = 1;
                previous = 0;
                future = 0;
                allDates = 0;

                tvTodayTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvTodayTab.setBackgroundResource(R.drawable.button_blue_all);

                tvPreviousTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvPreviousTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvFutureTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvFutureTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllDate.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllDate.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvFutureTab.setOnClickListener(view -> {
            if(future==0) {
                today = 0;
                previous = 0;
                future = 1;
                allDates = 0;

                tvFutureTab.setTextColor(getResources().getColor(R.color.white)); //selected
                tvFutureTab.setBackgroundResource(R.drawable.button_blue_all);

                tvPreviousTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvPreviousTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvTodayTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvTodayTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvAllDate.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvAllDate.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });
        tvAllDate.setOnClickListener(view -> {
            if(allDates==0) {
                today = 0;
                previous = 0;
                future = 0;
                allDates = 1;

                tvAllDate.setTextColor(getResources().getColor(R.color.white)); //selected
                tvAllDate.setBackgroundResource(R.drawable.button_blue_all);

                tvPreviousTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvPreviousTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvTodayTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvTodayTab.setBackgroundResource(R.drawable.tab_background_containner);

                tvFutureTab.setTextColor(getResources().getColor(R.color.black2)); //unselected
                tvFutureTab.setBackgroundResource(R.drawable.tab_background_containner);

                filteredCustomers();

            }
        });

        rlFilter.setOnClickListener(view -> {
            if (rlFilterDetail.getVisibility() == View.VISIBLE) {
                rlFilterDetail.setVisibility(View.GONE);
            } else {
                rlFilterDetail.setVisibility(View.VISIBLE);
            }
        });
        rlBack.setOnClickListener(view -> {
            StartEndDayProcessSharedPref.setSearchText(etSearch.getText().toString());
            etSearch.setText("");
            Intent intent = new Intent(NewCustomerListActivity.this, NewHomeActivity.class);
            startActivity(intent);
            finish();
        });

        rl_calender.setOnClickListener(view -> {

            Intent intent = new Intent(NewCustomerListActivity.this, WeekViewActivity.class);
            intent.putExtra("cus_id",String.valueOf(cus_id));
            intent.putExtra("transaction_id",String.valueOf(transaction_id));
            startActivity(intent);
            // finish();
        });

        iv_menu.setOnClickListener(v -> {
            viewPopUp = v;
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                callTransferInHeaderPhp();
            }
            else{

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
                    rlClear.setVisibility(View.VISIBLE);
                    rlFilter.setVisibility(View.GONE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                    rlFilter.setVisibility(View.VISIBLE);

                }
            }

            @Override
            public void afterTextChanged(Editable editable) {


                if (etSearch.getText().length() > 0) {
                    customerListAdapter.updateList(filter(editable.toString().toLowerCase()));
                    rlClear.setVisibility(View.VISIBLE);
                    rlFilter.setVisibility(View.GONE);
                } else {
                    customerListAdapter.updateList(customer_list);
                    rlClear.setVisibility(View.INVISIBLE);
                    rlFilter.setVisibility(View.VISIBLE);

                }
            }

        });
        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
            tv_customer_count.setText(String.valueOf(customer_list.size()));
        });
//        scheduleSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @RequiresApi(api = Build.VERSION_CODES.O)
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (scheduledTouchFlag) {
//                    scheduleSpinner.clearFocus();
//                    filteredCustomers();
////
//
//                }
//
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//                scheduleSpinner.clearFocus();
//            }
//        });
//        scheduleSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View v, boolean hasFocus) {
//                if (hasFocus) {
//                    scheduledTouchFlag = true;
//                    scheduleSpinner.performClick();
//                } else {
//                    scheduledTouchFlag = false;
//                }
//            }
//        });

        cusTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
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
            @RequiresApi(api = Build.VERSION_CODES.O)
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
//        cv_maps.setOnClickListener(v -> {
//            if (!idealRouteString.equals("")) {
//                setLocationListener();
//                LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//                String source = locData.getLatitude() + "," + locData.getLongitude();
//                Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + idealRouteString);
//                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
//                mapIntent.setPackage("com.google.android.apps.maps");
//                startActivity(mapIntent);
//            } else {
//                callIdealRoutePhp("Y");
//            }
//        });
//        cv_Idealtime.setOnClickListener(v -> {
//
//            if (!idealTimeString.equals("")) {
//                setLocationListener();
//                LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//                String source = locData.getLatitude() + "," + locData.getLongitude();
//                Uri gmmIntentUri = Uri.parse("https://www.google.co.in/maps/dir/" + source + "" + idealTimeString);
//                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
//                mapIntent.setPackage("com.google.android.apps.maps");
//                startActivity(mapIntent);
//            } else {
//                callIdealTimePhp("Y");
//            }
//
//        });

        cvTabCash.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {

                if(CashChecked) {
                    CashChecked = false;

                    ivCashChecked.setImageResource(R.drawable.tick_us);
                    tvCashLabel.setTextColor(getResources().getColor(R.color.black2));

                }else{
                    CashChecked = true;
                    ivCashChecked.setImageResource(R.drawable.tick_s);
                    tvCashLabel.setTextColor(getResources().getColor(R.color.blue1));

                }
                filteredCustomers();
            }

        });

        cvTabCredit.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {

                if(CreditChecked) {
                    CreditChecked = false;
                    ivCreditChecked.setImageResource(R.drawable.tick_us);
                    tvCreditLabel.setTextColor(getResources().getColor(R.color.black2));

                }else{
                    CreditChecked = true;
                    ivCreditChecked.setImageResource(R.drawable.tick_s);
                    tvCreditLabel.setTextColor(getResources().getColor(R.color.blue1));

                }
                filteredCustomers();
            }

        });


        cvTabTempCredit.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {

                if(TcChecked) {
                    TcChecked = false;
                    ivTcChecked.setImageResource(R.drawable.tick_us);
                    tvTempCredit.setTextColor(getResources().getColor(R.color.black2));

                }else{
                    TcChecked = true;
                    ivTcChecked.setImageResource(R.drawable.tick_s);
                    tvTempCredit.setTextColor(getResources().getColor(R.color.blue1));

                }
                filteredCustomers();
            }

        });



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
                } catch (JSONException e) {
                    e.printStackTrace();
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
        tv_customer_count.setText(String.valueOf(list.size()));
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
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("LessCusGeoCode")) {
            generateRouteMapIntent();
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(NewCustomerListActivity.this)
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
                                    NewCustomerListActivity.this, 1000);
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
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    private void addNewCus() {
        CheckNetworkStatus status = new CheckNetworkStatus(NewCustomerListActivity.this);
        if (status.isConnected() != null) {
            Intent intent = new Intent(NewCustomerListActivity.this, AddNewCustomerActivity.class);
            startActivity(intent);
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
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
                    if (progressBar.isShowing()){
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
                            if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR"))
                            {
                                pKeyInVanToVan = "1";
                            }
                        }
                        if(pKeyInVanToVan.equals("0")){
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

                        }else{
                            progressBar.dismiss();
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                    getResources().getString(R.string.ok),"", "",null);
                        }

                    }else {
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
                    if (progressBar.isShowing()){
                        progressBar.dismiss();
                    }
                }


            }
            break;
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

    @Override
    public void OnClick() {

    }

    @Override
    public void popupforseqoverride(String custid,String custcode,String cusname,String cusnamearb,String transcount,String trnid,int prevseq,int currseq) {
        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", custid);
        bundle.putString("customer_name", cusname);
        bundle.putString("customer_code", custcode);
        bundle.putString("customer_arabic", cusnamearb);
        bundle.putString("transaction_count", transcount);
        bundle.putString("prevseq", String.valueOf(prevseq));
        bundle.putString("currseq", String.valueOf(currseq));
        bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
        bundle.putString("Type", "UP");
        bundle.putString("transaction_id", trnid);
        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
    }

    @Override
    public void sequenceapprovalpage(String custid,String custcode,String cusname,String cusnamearb,String transcount,String trnid) {
        Intent intent = new Intent(NewCustomerListActivity.this, CustomerOperationDynamicActivity.class);
        intent.putExtra("customer_id", custid);
        intent.putExtra("customer_code", custcode);
        intent.putExtra("customer_name", cusname);
        intent.putExtra("customer_arabic", cusnamearb);
        intent.putExtra("transaction_count", transcount);
        intent.putExtra("transaction_id", trnid);
        startActivity(intent);
        finish();
    }
}