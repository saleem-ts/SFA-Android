package com.product.sfa.startdayenddayprocess;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.Bundle;
import android.provider.Settings;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.R;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobDetailActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ToolsRequiredActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.ToolsRequired.ToolsRequiredStartDayActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.StartDayTableAdapter;
import com.product.sfa.utils.sqlite.model.StartdayModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.google.android.gms.location.FusedLocationProviderClient;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.datetime.DateTimeModel.DD_MMM_YYYY_1;
import static com.product.sfa.utils.volley.Constants.JSON_ARRAY_RESULT;
import static com.product.sfa.utils.volley.Constants.JSON_NO_DATA;
import static com.product.sfa.utils.volley.Constants.RoutineCheckPHP;
import static com.product.sfa.utils.volley.Constants.RoutineCheckRequestKeys;
import static com.product.sfa.utils.volley.Constants.RoutineCheckTag;
import static com.product.sfa.utils.volley.Constants.startDayBeforeJson;
import static com.product.sfa.utils.volley.Constants.startDayBeforePHP;
import static com.product.sfa.utils.volley.Constants.startDayBeforeRequestKeys;
import static com.product.sfa.utils.volley.Constants.startDayBeforeTag;

public class StartDayActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners,VehicleListener,HelperListener1,HelperListener2{

    private static final int REQUEST_CODE =121;
    private ArrayList<StartDayArrayList> checkList = new ArrayList<>();
    private RecyclerView rvList;
    ImageView ivBack;
    TextView tvActivityTitle;
    CardView btnToolsrequired;
    Button btnVehicleChange,btnHelper2Change;
    TextView tv_routeName, tv_routeDate, tv_routeTime, tvUserName,tvVEHICLE,tvHelper1,tvHelper2;
    ProgressBar progressBar;
    RelativeLayout rl_title,rlBack,rlRoutineCheck,rlOdoMeter,rlHelper,rlVehicle;
    private Button btnStart, btnCancel,btnHelper1Change;
    private EditText etPassword,etOdoMeterReading;
    View albView;
    ImageView iv_pass_show;
    Spinner sp_vehicle,sp_helper1,sp_helper2;
    private LogFile logFile;
    String versionNumber = "",version,geoCode;
    Boolean isPasswordShown = false;
    private StartDayAdapter startDayAdapter;
    private FusedLocationProviderClient client;
    LanguageManager languageManager;
    String VehicleID,VehicleName,HelperID1,HelperName1,HelperID2,HelperName2,geoCodeNew="";
    Animation fadeInAnimation;
    private FusedLocationProviderClient fusedLocationClient;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        LocationTableAdapter.init(this);
        StartDayTableAdapter.init(this);
        languageManager = new LanguageManager(this);

        super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_start_day);
        HelperID1 =LoginSharedPref.getHelper1id();
        HelperID2 =LoginSharedPref.getHelper2id();
        if(languageManager.getLang().equals("en")) {
            HelperName1 = LoginSharedPref.getHelper1name();
            HelperName2 = LoginSharedPref.getHelper2name();
        }
        else{
            HelperName1 = LoginSharedPref.getHelper1nameAr();
            HelperName2 = LoginSharedPref.getHelper2nameAr();
        }
        VehicleID =LoginSharedPref.getvehicleID();

        getIntentValues();
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        getLocation();
        initCustomerRecyclerView ();
        cast();
        initValuesToViews();
        getRoutineCheckupData();
        StartDayFunction();

    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("version")) {
            version = getIntent().getStringExtra("version");
            geoCode = getIntent().getStringExtra("geocode");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        version = savedInstanceState.getString("version");
        geoCode = savedInstanceState.getString("geocode");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("version", version);
        outState.putString("geocode", geoCode);
    }
    private void getLocation() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, REQUEST_CODE);
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(this, new OnSuccessListener<Location>() {
                    @Override
                    public void onSuccess(Location location) {
                        if (location != null) {
                            double latitude = location.getLatitude();
                            double longitude = location.getLongitude();
                            Log.d("Location", "Latitude: " + latitude + ", Longitude: " + longitude);
                            geoCodeNew = "" + latitude + "," + longitude;
                            // Do something with the location
                        }
                    }
                });
    }


    private void getRoutineCheckupData(){
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + RoutineCheckPHP)
                    .setListener(this)
                    .setKeys(RoutineCheckRequestKeys)
                    .setValues(new String[]{getString(R.string.datakey)})
                    .setTag(RoutineCheckTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    private void cast() {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            progressBar = new ProgressBar(this);
            rl_title = albView.findViewById(R.id.rl_title);
            versionNumber = version;
            tvVEHICLE = findViewById(R.id.VEHICLE);
        tvHelper2 = findViewById(R.id.tvHelper2);
        tvHelper1 = findViewById(R.id.tvHelper1);
            tvUserName = findViewById(R.id.tv_user_name);
            tv_routeName = findViewById(R.id.tv_route_name);
            tv_routeDate = findViewById(R.id.tv_date_start_day);
            tv_routeTime = findViewById(R.id.tv_time_start_day);
            etPassword = findViewById(R.id.et_start_day_password);
            btnStart = findViewById(R.id.btn_start_your_day);
            btnCancel = findViewById(R.id.btn_cancel_start_day);
            iv_pass_show = findViewById(R.id.iv_pass_show_start_day);
            etOdoMeterReading = findViewById(R.id.et_odo_reading);
            rlOdoMeter = findViewById(R.id.rl_odo);
            rlRoutineCheck = findViewById(R.id.rl_routine_checkup);
           // sp_vehicle=findViewById(R.id.sp_vehicle);
//            sp_helper1=findViewById(R.id.sp_helper1);
//            sp_helper2=findViewById(R.id.sp_helper2);
        btnVehicleChange=findViewById(R.id.btnVehicleChange);
        btnHelper2Change=findViewById(R.id.btnHelper2Change);
        btnHelper1Change=findViewById(R.id.btnHelper1Change);
        btnToolsrequired=findViewById(R.id.btn_tools_list);
        rlVehicle=findViewById(R.id.rl_vehicle);
        rlHelper=findViewById(R.id.rl_helper);

        new DismissKeyboard(this, findViewById(R.id.rl_start));
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
    }


    private void initValuesToViews() {
            tvActivityTitle.setText(R.string.start_day);
        if (VehicleID.equals("")|| VehicleID.equals("0")){
            tvVEHICLE.setText(getResources().getString(R.string.no_vehicle_is_assigned_choose_one));
        }else {
            if (languageManager.getLang().equals("en"))
                tvVEHICLE.setText(LoginSharedPref.getvehicleNumber());
            else
                tvVEHICLE.setText(LoginSharedPref.getVehicleNumberAr());

        }
        if (HelperID1.equals("") || HelperID1.equals("0")){
            tvHelper1.setText(getResources().getString(R.string.no_helper_is_assigned_choose_one));
        }else {
            String s= LoginSharedPref.getHelper1name();
            if(languageManager.getLang().equals("en"))
                 tvHelper1.setText(LoginSharedPref.getHelper1name());
            else
                tvHelper1.setText(LoginSharedPref.getHelper1nameAr());

        }
        if (HelperID2.equals("") || HelperID2.equals("0")){
            tvHelper2.setText(getResources().getString(R.string.no_helper_is_assigned_choose_one));
        }else {
            String s= LoginSharedPref.getHelper2name();
            if(languageManager.getLang().equals("en"))
                tvHelper2.setText(LoginSharedPref.getHelper2name());
            else
                tvHelper2.setText(LoginSharedPref.getHelper2nameAr());

        }

        //tvHelper2.setText(LoginSharedPref.getHelper2name());
        if(LoginSharedPref.getIsRoutineCheck().equals("Y")){
            rlRoutineCheck.setVisibility(View.VISIBLE);
        }
        else {
            rlRoutineCheck.setVisibility(View.GONE);
        }
        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            rlOdoMeter.setVisibility(View.VISIBLE);
        }
        else {
            rlOdoMeter.setVisibility(View.GONE);
        }
        if(LoginSharedPref.getEnableHelper().equals("Y")){
            rlHelper.setVisibility(View.VISIBLE);
        }
        else {
            rlHelper.setVisibility(View.GONE);
        }
        if(LoginSharedPref.getEnableVehicle().equals("Y")){
            rlVehicle.setVisibility(View.VISIBLE);
        }
        else {
            rlVehicle.setVisibility(View.GONE);
        }
        if(LoginSharedPref.getRotEnabletoollist().equals("Y")){
            btnToolsrequired.setVisibility(View.VISIBLE);
        }
        else {
            btnToolsrequired.setVisibility(View.GONE);
        }

    }


    private void initCustomerRecyclerView () {
        rvList = findViewById(R.id.rv_start_day);
        setCustomerLayoutManager();
        startDayAdapter = new StartDayAdapter( this, checkList);
        rvList.setAdapter(startDayAdapter);
    }


    private void setCustomerLayoutManager () {
        rvList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData(){
        checkList.clear();
        startDayAdapter.notifyDataSetChanged();
    }
    private void StartDayFunction() {
        if(languageManager.getLang().equals("en")) {
            tvUserName.setText(LoginSharedPref.getUserName());
        }
        else {
            tvUserName.setText(LoginSharedPref.getUsrArabicName());
        }
        tv_routeName.setText(LoginSharedPref.getRouteCode());
        tv_routeDate.setText(DateTimeUtils.getCurrentDateTimeFromFormat(DD_MMM_YYYY_1));
        //tv_routeTime.setText(DateTimeUtils.getCurrentDateTimeFromFormat(HH_MM_A_1));
        tv_routeTime.setText(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM));


        rlBack.setOnClickListener(v -> {
            finish();
        });

        iv_pass_show.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isPasswordShown){
                    isPasswordShown = false;
                    iv_pass_show.setImageDrawable(getResources().getDrawable(R.drawable.hide));
                    etPassword.setTransformationMethod(new PasswordTransformationMethod());
                }else{
                    isPasswordShown = true;
                    iv_pass_show.setImageDrawable(getResources().getDrawable(R.drawable.unhide));
                    etPassword.setTransformationMethod(new SingleLineTransformationMethod());
                }
                etPassword.setSelection(etPassword.getText().length());
            }
        });
        btnStart.setOnClickListener(v -> {
            btnStart.startAnimation(fadeInAnimation);
            if (etPassword.getText().toString().isEmpty()) {
                etPassword.setError(getResources().getString(R.string.Password_must_not_be_empty));
            }
//            else if((!(isSelected())) && LoginSharedPref.getIsRoutineCheck().equals("Y")) {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_to_select_atleast_one_routine), getResources().getString(R.string.ok), "", "back");
//            }
            else if(etOdoMeterReading.getText().toString().isEmpty() && LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
                Log.d("odometer",LoginSharedPref.getRouteEnableOdoMeter());
                {
                    etOdoMeterReading.setError(getResources().getString(R.string.alert));
//                    showAlertDialog("Alert", "You must enter odo meter reading", "Ok", "", "back");
                }
            }

            else if(LoginSharedPref.getEnableVehicle().equals("Y") && tvVEHICLE.getText().toString().equals("No Vehicle is Assigned Choose one") && LoginSharedPref.getIsVehicleNoMand().equals("Y")){
                Log.d("vehicle",LoginSharedPref.getIsVehicleNoMand());
                {
                    tvVEHICLE.setError(getResources().getString(R.string.alert));
//                    showAlertDialog("Alert", "You must enter odo meter reading", "Ok", "", "back");
                }
            }
            else if(LoginSharedPref.getEnableHelper().equals("Y") && tvHelper1.getText().toString().equals("No Helper is Assigned Choose one")
                    && LoginSharedPref.getRotHelperMand().equals("1")){
                Log.d("helper1",LoginSharedPref.getIsVehicleNoMand());
                {
                    tvHelper1.setError(getResources().getString(R.string.alert));
                }
            }
            else if(LoginSharedPref.getEnableHelper().equals("Y") && LoginSharedPref.getRotHelperMand().equals("2") && tvHelper1.getText().toString().equals("No Helper is Assigned Choose one")) {
                Log.d("helper1", tvHelper1.getText().toString());
                tvHelper1.setError(getResources().getString(R.string.alert));
            }
            else if(LoginSharedPref.getEnableHelper().equals("Y") && LoginSharedPref.getRotHelperMand().equals("2") && tvHelper2.getText().toString().equals("No Helper is Assigned Choose one")) {
                Log.d("helper2", tvHelper2.getText().toString());
                tvHelper2.setError(getResources().getString(R.string.alert));
            }

            else {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    StartDayPhpCall();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }
        });
        btnVehicleChange.setOnClickListener(v -> {
            btnVehicleChange.startAnimation(fadeInAnimation);

            VehicleFragment reasonDialogFragment = new VehicleFragment();
            Bundle bundle = new Bundle();
//                    bundle.putString("reasonId", reasonId);
            reasonDialogFragment.setArguments(bundle);
            reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
        });
        btnHelper2Change.setOnClickListener(v -> {
            btnHelper2Change.startAnimation(fadeInAnimation);
            HelperFragment2 reasonDialogFragment = new HelperFragment2();
            Bundle bundle = new Bundle();
            bundle.putString("pos", HelperID2);
            bundle.putString("sel", HelperID1);
//                    bundle.putString("reasonId", reasonId);
            reasonDialogFragment.setArguments(bundle);
            reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
        });
        btnHelper1Change.setOnClickListener(v -> {
            btnHelper1Change.startAnimation(fadeInAnimation);

            HelperFragment1 reasonDialogFragment = new HelperFragment1();
            Bundle bundle = new Bundle();
                   bundle.putString("pos", HelperID1);
            reasonDialogFragment.setArguments(bundle);
            reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
        });
        btnToolsrequired.setOnClickListener(view -> {
                Intent intent = new Intent(StartDayActivity.this, ToolsRequiredStartDayActivity.class);
                startActivity(intent);

        });

    }
    public Boolean isSelected() {
        for (int i = 0; i < checkList.size(); i++) {
            if(checkList.get(i).getSelect()) {
                return true;
            }
        }
        return false;
    }
    private String getOdoMeterReading() {
        String reading = etOdoMeterReading.getText().toString();
        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            return reading;
        }else {
            reading = "";
            return reading;
        }
    }
    private String getPassword() {
        return etPassword.getText().toString();
    }

    private void StartDayPhpCall() {

        String userID = LoginSharedPref.getUsrId();
        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        String routineCheck = "";
        String odoMeter = "";
        if(LoginSharedPref.getIsRoutineCheck().equals("Y")){
            routineCheck = getStartDayJson();
        }
        if(LoginSharedPref.getRouteEnableOdoMeter().equals("Y")){
            odoMeter = getOdoMeterReading();
        }
        StartdayModel model = new StartdayModel();
        model.setPassword(getPassword());
        model.setVersion(version);
        model.setRoutinecheck(routineCheck);
        model.setGeocode(geoCodeNew);
        model.setOdometer(odoMeter);
        model.setVehicleNumber(VehicleName);
        model.setVehicleID(VehicleID);
        model.setHelper2Name(HelperName2);
        model.setHelper1Name(HelperName1);
        model.setHelper2ID(HelperID2);
        model.setHelper1ID(HelperID1);
        StartDayTableAdapter.deletetartdayData();
        StartDayTableAdapter.insertStartday(model);

//        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
//        model.setTransactionID(transaction_Id);
//        model.setExitGeoCode(geoData.getLatLong());
//        model.setExitGeoCodeName(geoData.getAddress());
//        geoCode = geoData.getLatLong();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + startDayBeforePHP)
                .setKeys(startDayBeforeRequestKeys)
                .setValues(new String[]{userID, routeID, getPassword(),version,routineCheck,geoCodeNew,odoMeter,datakey,getDeviceUniqueID()})
                .setListener(this)
                .setTag(startDayBeforeTag)
                .setLogfile(true)
                .start();
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == startDayBeforeTag) {
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (response.contains(JSON_NO_DATA)) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Start_Day_Failed),
                        getResources().getString(R.string.ok), "", "");
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, startDayBeforeJson,
                            JSON_ARRAY_RESULT);
                    if (res[0][0].equals("0")) {
                        Log.d("title",res[0][3]);
                        Log.d("desc",res[0][4]);
                        if(languageManager.getLang().equals("en"))
                                showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "");
                        else
                            showAlertDialog(res[0][3], res[0][4],
                                    getResources().getString(R.string.ok), "", "");
                    } else {
                        if (res[0][1].contains("Success")) {
                            //                       StartEndDayProcessSharedPref.setUdpId(res[0][0]);

//                        StartEndDayProcessSharedPref.setIsStartDay(true);
//                        StartEndDayProcessSharedPref.setUdpId(res[0][0]);
//                        StartEndDayProcessSharedPref.setIsSettlementDone(false);
//
//                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                        String startDayTime = format.format(new Date());
//                        StartEndDayProcessSharedPref.setStartTime(startDayTime);

                            Intent intent = new Intent("startday");
                            writeLogFile("Success");
                            printResponse(response, keys, values, tag, url);
                            finish();
                            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);

                        } else if (res[0][1].contains("Already")) {
                            //                       StartEndDayProcessSharedPref.setUdpId(res[0][0]);
//                        StartEndDayProcessSharedPref.setIsStartDay(true);
//                        StartEndDayProcessSharedPref.setUdpId(res[0][0]);
//                        StartEndDayProcessSharedPref.setIsSettlementDone(false);
//
//                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//                        String startDayTime = format.format(new Date());
//                        StartEndDayProcessSharedPref.setStartTime(startDayTime);

                            writeLogFile("Success");
                            printResponse(response, keys, values, tag, url);
                            finish();
                            Intent intent = new Intent("startday");
                            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);

                        } else {

                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok), "", "");
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("start day php called : " + startDayBeforePHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
        else if(tag == RoutineCheckTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.RoutineCheckPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.RoutineCheckJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        StartDayArrayList model = new StartDayArrayList();
                        model.setRtc_id(res[i][0]);
                        if(languageManager.getLang().equals("en")) {
                            model.setRoutineCheckList(res[i][1]);
                        }else if(languageManager.getLang().equals("ar")){
                            model.setRoutineCheckList(res[i][2]);
                        }
                        model.setSelect(false);
                        checkList.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    startDayAdapter.notifyDataSetChanged();
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.RoutineCheckPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == startDayBeforeTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.startDayBeforePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Start_Day_Failed),
                    getResources().getString(R.string.ok), "", "");

        }
        else if (tag == RoutineCheckTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.RoutineCheckPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");

        }

    }

    public void writeLogFile(String status) {
        if (logFile != null) {
            logFile.generateLogFile();
            logFile.generateKeyValueLog("UserID", LoginSharedPref.getUsrId());
            logFile.generateKeyValueLog("RouteID", LoginSharedPref.getRouteId());
            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
            logFile.generateKeyValueLog("version", versionNumber);
        }
    }

    private void printResponse(String response, String[] keys, String[] values,
                               Object tag, String url){

        if (logFile != null) {
            logFile.generateHeadLineLog(String.valueOf(tag));
            logFile.generateKeyValueLog("PHP", url);
            logFile.generateValueLog("Input Parameter :-");
            for(int i = 0; i< keys.length;i++){
                logFile.generateKeyValueLog(keys[i], values[i]);
            }
            logFile.generateValueLog("Response :-");
            logFile.generateValueLog(response);
        }


    }


    private String getStartDayJson() {
        JSONArray jsonArray = new JSONArray();
        JSONObject obj;
        for(int i = 0; i < checkList.size(); i++){
            if(checkList.get(i).getSelect()){
                obj = new JSONObject();
                try {
                    obj.put("rtcID",checkList.get(i).rtc_id);
                }catch (Exception e){
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        return String.valueOf(jsonArray);

    }


    @Override
    public void Confirm(String selectedId,String selectdNumber) {
        VehicleID = selectedId;
        VehicleName= selectdNumber;
        tvVEHICLE.setText(VehicleName);

    }

    @Override
    public void Confirm1(String selectedId1, String selectdNumber1) {
        HelperID1 = selectedId1;
        HelperName1= selectdNumber1;
        tvHelper1.setText(HelperName1);
        tvHelper1.setError(null);
    }

    @Override
    public void Confirm2(String selectedId, String selectdNumber) {
        HelperID2 = selectedId;
        HelperName2= selectdNumber;
        tvHelper2.setText(HelperName2);
        tvHelper2.setError(null);
    }
    public String getDeviceUniqueID() {
        String device_unique_id = Settings.Secure.getString(getContentResolver(),
                Settings.Secure.ANDROID_ID);
        return device_unique_id;
    }
}