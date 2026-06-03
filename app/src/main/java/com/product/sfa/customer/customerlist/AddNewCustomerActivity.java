package com.product.sfa.customer.customerlist;

import androidx.appcompat.app.AlertDialog;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;

import android.graphics.drawable.Drawable;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.retrofit2.UploadFile;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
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
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.tasks.OnSuccessListener;
import com.hbb20.CountryCodePicker;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionDeniedResponse;
import com.karumi.dexter.listener.PermissionGrantedResponse;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.single.PermissionListener;

import org.checkerframework.checker.nullness.qual.NonNull;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.annotation.Nullable;

import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelOpportunityCustomerTypeKeys;
import static com.product.sfa.utils.volley.Constants.SelOpportunityCustomerTypeTag;
import static com.product.sfa.utils.volley.Constants.areaRequestKeys;
import static com.product.sfa.utils.volley.Constants.areaTag;
import static com.product.sfa.utils.volley.Constants.insNewCustomerRequestKeys;
import static com.product.sfa.utils.volley.Constants.insNewCustomerTag;
import static com.product.sfa.utils.volley.Constants.typeRequestKeys;
import static com.product.sfa.utils.volley.Constants.typeTag;


public class AddNewCustomerActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        OnMapReadyCallback, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, DatePickerDialog.OnDateSetListener {

    ImageView ivBackBtn;
    private TextView tvActivityTitle;
    Spinner spCategory, spArea,spCustomerType;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerAreaList,spinnerCustomerTypeList;
    SpinnerAdapter spinnerCatAdapter, spinnerAreaAdapter, spinnerCusTypeAdapter;
    CardView cvSave, cvVatCertAttach, cvTradeLicenseAttach, cvOtherAttach, cvStartDate, cvExpDate;
    EditText etName, etEmail, etNumber, etAddress, etLocation, etDocType,etWhatsUp,etContactName;
    private CountryCodePicker ccp;
    ImageView ivLocation;
    MapView mapView;
    GoogleMap gMap;
    private FusedLocationProviderClient client;
    ProgressBar progressBar;
    TextView tvVatCertAttach, tvTradeLicenseAttach, tvOtherAttach, tvStartDate, tvExpDate,tvCusCategory;
    Uri uriVatCertificate, uriTradeLicense, uriOther;
    final Calendar myCalendar = Calendar.getInstance();
    String dateFlag = "";
    private RequestQueue rQueue;
    String vatCertificateName = "", tradeLicenseName = "", otherFileName = "", newCustomerID = "";
    LanguageManager languageManager;
    RelativeLayout rlBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_add_new_customer);
            cast();
            mapView.onCreate(savedInstanceState);
            initValuesToViews();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    protected void onStart() {
        super.onStart();
        mapView.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
        mapView.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
        mapView.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
        mapView.onStop();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        mapView.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        mapView.onSaveInstanceState(outState);
    }

    @Override
    public void onLowMemory() {
        super.onLowMemory();
        mapView.onLowMemory();
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void cast() {
        try {
            View abView = findViewById(R.id.abl_new_cus);
            ivBackBtn = abView.findViewById(R.id.iv_back);
            rlBack = abView.findViewById(R.id.rl_back);
            tvActivityTitle = abView.findViewById(R.id.tv_activity_title);
            spCategory = findViewById(R.id.sp_new_cus_category);
            spCustomerType = findViewById(R.id.sp_new_cus_customer_type);
            spArea = findViewById(R.id.sp_new_cus_area);
            etName = findViewById(R.id.et_new_cus_name);
            etContactName = findViewById(R.id.et_contact_person_name);
            etEmail = findViewById(R.id.et_new_cus_email);
            etNumber = findViewById(R.id.et_new_cus_number);
            etWhatsUp = findViewById(R.id.et_new_cus_whatsup);
            ccp = findViewById(R.id.cc_new_cus_picker);
            etAddress = findViewById(R.id.et_new_cus_address);
            etLocation = findViewById(R.id.et_new_cus_location);
            ivLocation = findViewById(R.id.iv_new_cus_location);
            mapView = (MapView) findViewById(R.id.mv_new_cus);
            cvSave = findViewById(R.id.cv_submit_cust_compllaint);
            cvVatCertAttach = findViewById(R.id.cv_vat_cert_attach);
            tvVatCertAttach = findViewById(R.id.tv_attach_vat_cert);
            cvTradeLicenseAttach = findViewById(R.id.cv_trade_License_attach);
            tvTradeLicenseAttach = findViewById(R.id.tv_attach_trade_License);
            cvOtherAttach = findViewById(R.id.cv_other_attach);
            tvOtherAttach = findViewById(R.id.tv_attach_other);
            cvStartDate = findViewById(R.id.cv_start_date_new_cus);
            cvExpDate = findViewById(R.id.cv_exp_date_new_cus);
            tvStartDate = findViewById(R.id.tv_startdate_trade_license);
            tvExpDate = findViewById(R.id.tv_expdate_trade_license);
            tvCusCategory = findViewById(R.id.tv_new_cus_category);
            etDocType = findViewById(R.id.et_doc_type);
            progressBar = new ProgressBar(this);
            progressBar.setCancelable(false);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getText(R.string.new_customer));
            locationPermission();
            action();
            client = LocationServices.getFusedLocationProviderClient(this);
            areaPhpCall();
            typePhpCall();
            CustomerTypeCall();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

//    private void setSpinner() {
//        spinnerCatList = new ArrayList<>();
//        String[] data = {"Select", "Super Market", "Hyper Market"};
//        for (int i = 0; i < data.length; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//
//            model.setName(data[i]);
//            model.setId(String.valueOf(i));
//            spinnerCatList.add(model);
//        }
//        spinnerCatAdapter = new SpinnerAdapter(AddNewCustomerActivity.this, spinnerCatList);
//        spCategory.setAdapter(spinnerCatAdapter);
//    }

    private void action() {
        try {

            ivLocation.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    checkLocationPermission();
                }
            });
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            cvSave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (dataValidation()) {
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_save), getResources().getString(R.string.yes), getResources().getString(R.string.no), "save");
                    }

                    //     uploadPDF(vatCertificateName,uriVatCertificate);

                }
            });
            cvVatCertAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    askPermission(1001);
                }
            });
            cvTradeLicenseAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    askPermission(1002);
                }
            });
            cvOtherAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    askPermission(1003);
                }
            });
//        DatePickerDialog.OnDateSetListener date = (view, year, monthOfYear, dayOfMonth) -> {
//            myCalendar.set(Calendar.YEAR, year);
//            myCalendar.set(Calendar.MONTH, monthOfYear);
//            myCalendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
//            String myFormat = "dd/MM/yyyy"; //In which you need put here
//            SimpleDateFormat sdf = new SimpleDateFormat(myFormat, Locale.US);
//            if (dateFlag.equals("S")) {
//                tvStartDate.setText(sdf.format(myCalendar.getTime()));
//            } else if (dateFlag.equals("E")) {
//                tvExpDate.setText(sdf.format(myCalendar.getTime()));
//            }
//        };
            cvStartDate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dateFlag = "S";
                    showDatePickerDialog();

                }
            });
            cvExpDate.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dateFlag = "E";
                    showDatePickerDialog();

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void showDatePickerDialog() {

        changeLanguage("en");
        Calendar gc = Calendar.getInstance();
        gc.add(Calendar.DATE, 1);
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)
        );

        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        try {
            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }
            String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                    year, (month + 1), dayOfMonth);
            DateTimeModel model = new DateTimeModel();
            model.setValue(dateTime);
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat("dd/MM/yyyy");
            String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
            if (dateFlag.equals("S")) {
                tvStartDate.setText(parsedDate);
            } else if (dateFlag.equals("E")) {
                tvExpDate.setText(parsedDate);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    private void locationPermission() {
        Dexter.withContext(this)
                .withPermission(Manifest.permission.ACCESS_FINE_LOCATION)
                .withListener(new PermissionListener() {
                    @Override
                    public void onPermissionGranted(PermissionGrantedResponse response) {

                        if (checkGooglePlayService()) {
                            mapView.getMapAsync(AddNewCustomerActivity.this);
                        } else {
                            showAlertDialog("", getResources().getString(R.string.Google_play_services_not_available), getResources().getString(R.string.ok), "", "");
                        }
                    }

                    @Override
                    public void onPermissionDenied(PermissionDeniedResponse response) {
                        if (response.isPermanentlyDenied()) {
                            // open device settings when the permission is
                            // denied permanently
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(PermissionRequest permission, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivity(intent);
    }

    private Boolean checkGooglePlayService() {
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
        int result = googleApiAvailability.isGooglePlayServicesAvailable(this);
        if (result == ConnectionResult.SUCCESS) {
            return true;
        } else if (googleApiAvailability.isUserResolvableError(result)) {
            Dialog dialog = googleApiAvailability.getErrorDialog(this, result, 201, new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialog) {

                }
            });
            dialog.show();
        }
        return false;
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        gMap = googleMap;
        gMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
    }

    private BitmapDescriptor BitmapFromVector(Context context, int vectorResId) {
        Drawable vectorDrawable = ContextCompat.getDrawable(context, vectorResId);
        vectorDrawable.setBounds(0, 0, vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight());
        Bitmap bitmap = Bitmap.createBitmap(vectorDrawable.getIntrinsicWidth(), vectorDrawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmap);
        vectorDrawable.draw(canvas);
        return BitmapDescriptorFactory.fromBitmap(bitmap);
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
        try {
            if (String.valueOf(tag).equals("save")) {
                InsertNewCustomerPhpCall();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(AddNewCustomerActivity.this)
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
                                    AddNewCustomerActivity.this, 1000);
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
                    etLocation.setText(location.getLatitude() + "," + location.getLongitude());
                    LatLng loc = new LatLng(location.getLatitude(), location.getLongitude());
                    gMap.addMarker(new MarkerOptions().position(loc).title("")
                            .icon(BitmapFromVector(getApplicationContext(), R.drawable.mapicon)));
                    gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(loc, 15));

                }
            }
        });
    }

    private void areaPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.areaPHP)
                    .setKeys(areaRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),
                            getString(R.string.datakey)
                    })
                    .setTag(areaTag)
                    .setListener(this)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void typePhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.typePHP)
                    .setKeys(typeRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),
                            getString(R.string.datakey)
                    })
                    .setTag(typeTag)
                    .setListener(this)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void CustomerTypeCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelOpportunityCustomerTypePHP)
                    .setKeys(SelOpportunityCustomerTypeKeys)
                    .setValues(new String[]{})
                    .setTag(SelOpportunityCustomerTypeTag)
                    .setListener(this)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void InsertNewCustomerPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.insNewCustomerPHP)
                    .setKeys(insNewCustomerRequestKeys)
                    .setValues(new String[]{
                            etName.getText().toString().trim(),
                            etAddress.getText().toString().trim(),
                            etEmail.getText().toString().trim(),
                            etName.getText().toString().trim(),
                            etNumber.getText().toString().trim(),
                            etLocation.getText().toString().trim(),
                            spinnerAreaList.get(spArea.getSelectedItemPosition()).getId(),
                            spinnerCatList.get(spCategory.getSelectedItemPosition()).getId(),
                            LoginSharedPref.getRouteId(),
                            etWhatsUp.getText().toString().trim(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey),
                            LoginSharedPref.getRotCompanyCode(),
                            spinnerCustomerTypeList.get(spCustomerType.getSelectedItemPosition()).getName(),
                            etContactName.getText().toString().trim()

                    })
                    .setTag(insNewCustomerTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case insNewCustomerTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), response,
                                getResources().getString(R.string.ok), "", "");
                    } else {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.insNewCustomerJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (Integer.parseInt(res[0][0]) > 0) {
                            newCustomerID = res[0][0];
                            if (!vatCertificateName.equals("")) {
                                //  uploadPDF("Vat certificate", uriVatCertificate, res[0][0], "V");
                                uploadPDFUsingRetrofit("Vat certificate", uriVatCertificate, res[0][0], "V");
                            } else if (!tradeLicenseName.equals("")) {
                                //   uploadPDF("Trade License", uriVatCertificate, newCustomerID, "T");
                                uploadPDFUsingRetrofit("Trade License", uriTradeLicense, newCustomerID, "T");
                            } else if (!otherFileName.equals("")) {
                                //   uploadPDF(etDocType.getText().toString(), uriOther, newCustomerID, "O");
                                uploadPDFUsingRetrofit(etDocType.getText().toString(), uriOther, newCustomerID, "O");
                            } else {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Toast.makeText(AddNewCustomerActivity.this, getResources().getString(R.string.New_customer_successfully_added), Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok), "", "");
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }

                    }
                }
                break;
                case areaTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.areaJson,
                                Constants.JSON_ARRAY_RESULT);

                        spinnerAreaList = new ArrayList<>();
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(getResources().getString(R.string.Select));
                        model.setId(String.valueOf(0));
                        spinnerAreaList.add(model);
                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model1 = new SpinnerDataModel();
                            model1.setId(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model1.setName(res[i][1]);
                            } else {
                                model1.setName(res[i][2]);
                            }
                            spinnerAreaList.add(model1);
                        }
                        spinnerAreaAdapter = new SpinnerAdapter(AddNewCustomerActivity.this, spinnerAreaList);
                        spArea.setAdapter(spinnerAreaAdapter);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                }
                break;

                case typeTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.typeJson,
                                Constants.JSON_ARRAY_RESULT);

                        spinnerCatList = new ArrayList<>();
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(getResources().getString(R.string.Select));
                        model.setId(String.valueOf(0));
                        spinnerCatList.add(model);
                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model1 = new SpinnerDataModel();
                            model1.setId(res[i][0]);
                            if (languageManager.getLang().equals("en")) {
                                model1.setName(res[i][1]);
                            } else {
                                model1.setName(res[i][2]);
                            }
                            spinnerCatList.add(model1);
                        }
                        spinnerCatAdapter = new SpinnerAdapter(AddNewCustomerActivity.this, spinnerCatList);
                        spCategory.setAdapter(spinnerCatAdapter);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                }
                break;
                case SelOpportunityCustomerTypeTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelOpportunityCustomerTypeJson,
                                Constants.JSON_ARRAY_RESULT);

                        spinnerCustomerTypeList = new ArrayList<>();
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(getResources().getString(R.string.Select));
                        model.setId(String.valueOf(0));
                        spinnerCustomerTypeList.add(model);
                        for (int i = 0; i < res.length; i++) {
                            SpinnerDataModel model1 = new SpinnerDataModel();
                            model1.setId(res[i][0]);
                            model1.setName(res[i][1]);

                            spinnerCustomerTypeList.add(model1);
                        }
                        spinnerCusTypeAdapter = new SpinnerAdapter(AddNewCustomerActivity.this, spinnerCustomerTypeList);
                        spCustomerType.setAdapter(spinnerCusTypeAdapter);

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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case insNewCustomerTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "");
            }
            case areaTag: {

            }
        }
    }


    private Boolean dataValidation() {
//        if (tradeLicenseName.length() == 0) {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Choose_file_for_trade_license),
//                    getResources().getString(R.string.ok), "", "");
//            return false;
//        } else if (tvStartDate.getText().equals("") || tvStartDate.getText().equals("Select Date")) {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_start_date),
//                    getResources().getString(R.string.ok), "", "");
//            return false;
//        } else if (tvExpDate.getText().equals("") || tvExpDate.getText().equals("Select Date")) {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_expiry_date),
//                    getResources().getString(R.string.ok), "", "");
//            return false;
//        }
//        return true;
        if (spinnerCustomerTypeList.get(spCustomerType.getSelectedItemPosition()).getName().contains("Select")) {
            showAlertDialog("Alert", "Select customer type",
                    "Ok", "", "");
            return false;
        }else if (spinnerCatList.get(spCategory.getSelectedItemPosition()).getName().contains("Select")) {
            showAlertDialog("Alert", "Select category",
                    "Ok", "", "");
            return false;
        } else if (spinnerAreaList.get(spArea.getSelectedItemPosition()).getId().equals("0")) {
            showAlertDialog("Alert", "Select customer area",
                    "Ok", "", "");
            return false;
        } else if (etName.getText().length() == 0 || etName.getText().equals("")) {
            showAlertDialog("Alert", "Enter customer name",
                    "Ok", "", "");
            return false;
        } else if (etEmail.getText().length() == 0 || etEmail.getText().equals("")) {
            showAlertDialog("Alert", "Enter customer email",
                    "Ok", "", "");
            return false;

        } else if (etNumber.getText().length() == 0 || etNumber.getText().equals("")) {
            showAlertDialog("Alert", "Enter customer phone number",
                    "Ok", "", "");
            return false;

        } else if (etAddress.getText().length() == 0 || etAddress.getText().equals("")) {

            showAlertDialog("Alert", "Enter customer address",
                    "Ok", "", "");
            return false;

        } else if (etLocation.getText().length() == 0 || etLocation.getText().equals("")) {
            showAlertDialog("Alert", "Select customer location",
                    "Ok", "", "");
            return false;

        }
        return true;
    }

    private void askPermission(int reqCode) {
        Dexter.withContext(this)
                .withPermission(Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new PermissionListener() {
                    @Override
                    public void onPermissionGranted(PermissionGrantedResponse permissionGrantedResponse) {
                        showFileChooser(reqCode);
                    }

                    @Override
                    public void onPermissionDenied(PermissionDeniedResponse permissionDeniedResponse) {
                        showSettingsDialog();
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(PermissionRequest permissionRequest, PermissionToken permissionToken) {
                        permissionToken.continuePermissionRequest();
                    }
                }).withErrorListener(new PermissionRequestErrorListener() {
            @Override
            public void onError(DexterError dexterError) {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
            }
        }).onSameThread().check();

    }

    private void showSettingsDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.Need_Permissions));
        builder.setMessage(getResources().getString(R.string.This_app_needs_permission_to_use_this_feature_You_can_grant_them_in_app_settings));
        builder.setPositiveButton(getResources().getString(R.string.GOTO_SETTINGS), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
                openSettings();
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        builder.show();

    }

    private void showFileChooser(int reqCode) {
        String[] mimetypes = {"image/*", "application/pdf"};
        Intent intent = new Intent();
        // intent.putExtra(Intent.EXTRA_MIME_TYPES, mimetypes);
        intent.setType("application/pdf");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, getResources().getString(R.string.Select_Pdf)), reqCode);
    }

    @SuppressLint("Range")
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1001 && resultCode == RESULT_OK && data != null && data.getData() != null) {
                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriVatCertificate = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriVatCertificate, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                vatCertificateName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        vatCertificateName = myFile.getName();
                    }
                    if (vatCertificateName.equals("")) {
                        tvVatCertAttach.setText(uriVatCertificate.getLastPathSegment());
                    } else {
                        tvVatCertAttach.setText(vatCertificateName);
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }


            } else if (requestCode == 1002 && resultCode == RESULT_OK && data != null && data.getData() != null) {

                String uriString = data.getData().toString();
                File myFile = new File(uriString);

                if (getFileSize(data.getData()) <= 2.0) {
                    uriTradeLicense = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriTradeLicense, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                tradeLicenseName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        tradeLicenseName = myFile.getName();
                    }
                    if (tradeLicenseName.equals("")) {
                        tvTradeLicenseAttach.setText(uriTradeLicense.getLastPathSegment());
                    } else {
                        tvTradeLicenseAttach.setText(tradeLicenseName);
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }

            } else if (requestCode == 1003 && resultCode == RESULT_OK && data != null && data.getData() != null) {

                String uriString = data.getData().toString();
                File myFile = new File(uriString);
                if (getFileSize(data.getData()) <= 2.0) {
                    uriOther = data.getData();
                    if (uriString.startsWith("content://")) {
                        Cursor cursor = null;
                        try {
                            cursor = this.getContentResolver().query(uriOther, null, null, null, null);
                            if (cursor != null && cursor.moveToFirst()) {
                                otherFileName = cursor.getString(cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME));
                            }
                        } finally {
                            cursor.close();
                        }
                    } else if (uriString.startsWith("file://")) {
                        otherFileName = myFile.getName();
                    }
                    if (otherFileName.equals("")) {
                        tvOtherAttach.setText(uriTradeLicense.getLastPathSegment());
                    } else {
                        tvOtherAttach.setText(otherFileName);
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Pick_file_size_less_than_2mb), Toast.LENGTH_SHORT).show();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void uploadPDF(final String pdfname, Uri pdffile, String newCusId, String flag) {

        InputStream iStream = null;
        try {
            iStream = getContentResolver().openInputStream(pdffile);
            final byte[] inputData = getBytes(iStream);
            VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST, URL + Constants.insCusDocPHP,
                    new Response.Listener<NetworkResponse>() {
                        @Override
                        public void onResponse(NetworkResponse response) {
                            rQueue.getCache().clear();
                            try {
                                JSONObject jsonObject = new JSONObject(new String(response.data));
                                jsonObject.toString().replace("\\\\", "");
                                JSONArray dataArray = jsonObject.getJSONArray("result");
                                JSONObject dataobj = dataArray.getJSONObject(0);
                                if (Integer.valueOf(dataobj.optString("Res")) > 0) {
                                    if (flag.equals("V")) {
                                        uploadPDF("TradeLicense", uriVatCertificate, newCusId, "T");
                                    } else if (flag.equals("T")) {
                                        uploadPDF(etDocType.getText().toString(), uriOther, newCusId, "O");
                                    } else if (flag.equals("O")) {
                                        if (progressBar.isShowing()) {
                                            progressBar.dismiss();
                                        }
                                        Toast.makeText(AddNewCustomerActivity.this, getResources().getString(R.string.New_customer_successfully_added), Toast.LENGTH_SHORT).show();
                                        finish();
                                    }
                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    showAlertDialog(dataobj.optString("Title"), dataobj.optString("Descr"), getResources().getString(R.string.ok), "", "");

                                }
                            } catch (JSONException e) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                showAlertDialog("", getResources().getString(R.string.Failed_to_sent_files), getResources().getString(R.string.ok), "", "");
                                e.printStackTrace();
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog("", error.getMessage(), getResources().getString(R.string.ok), "", "");
                        }
                    }) {

                @Override
                protected Map<String, String> getParams() throws AuthFailureError {
                    Map<String, String> params = new HashMap<>();
                    params.put("cusID", newCusId);
                    params.put("DocName", pdfname);
                    if (flag.equals("V")) {
                        params.put("FromDate", "");
                        params.put("ToDate", "");
                    } else if (flag.equals("O")) {
                        params.put("FromDate", "");
                        params.put("ToDate", "");
                    } else if (flag.equals("T")) {
                        DateTimeModel model1 = new DateTimeModel();
                        DateTimeModel model2 = new DateTimeModel();
                        model1.setValue(tvStartDate.getText().toString());
                        model2.setValue(tvExpDate.getText().toString());
                        model1.setFromFormat("dd/MM/yyyy");
                        model2.setFromFormat("dd/MM/yyyy");
                        model1.setToFormat(DateTimeModel.YYYYMMDD);
                        model2.setToFormat(DateTimeModel.YYYYMMDD);
                        params.put("FromDate", DateTimeUtils.parseTwoDateFormats(model1));
                        params.put("ToDate", DateTimeUtils.parseTwoDateFormats(model2));
                    }
                    params.put("datakey", getString(R.string.datakey));

                    return params;
                }

                /*
                 *pass files using below method
                 * */
                @Override
                protected Map<String, DataPart> getByteData() {
                    Map<String, DataPart> params = new HashMap<>();
                    params.put("pdf", new DataPart(pdfname, inputData));
                    return params;
                }
            };


            volleyMultipartRequest.setRetryPolicy(new DefaultRetryPolicy(
                    0,
                    DefaultRetryPolicy.DEFAULT_MAX_RETRIES,
                    DefaultRetryPolicy.DEFAULT_BACKOFF_MULT));
            rQueue = Volley.newRequestQueue(AddNewCustomerActivity.this);
            rQueue.add(volleyMultipartRequest);

        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    public byte[] getBytes(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteBuffer = new ByteArrayOutputStream();
        int bufferSize = 1024;
        byte[] buffer = new byte[bufferSize];

        int len = 0;
        while ((len = inputStream.read(buffer)) != -1) {
            byteBuffer.write(buffer, 0, len);
        }
        return byteBuffer.toByteArray();
    }



    //FileShare with retrofit
    private void uploadPDFUsingRetrofit(final String pdfname, Uri pdffile, String newCusId, String flag) {
        try {

            String fromDate = "";
            String toDate = "";
            if (flag.equals("V")) {
                fromDate = "";
                toDate = "";
            } else if (flag.equals("O")) {
                fromDate = "";
                toDate = "";
            } else if (flag.equals("T")) {
                DateTimeModel model1 = new DateTimeModel();
                DateTimeModel model2 = new DateTimeModel();
                model1.setValue(tvStartDate.getText().toString());
                model2.setValue(tvExpDate.getText().toString());
                model1.setFromFormat("dd/MM/yyyy");
                model2.setFromFormat("dd/MM/yyyy");
                model1.setToFormat(DateTimeModel.YYYYMMDD);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                fromDate = DateTimeUtils.parseTwoDateFormats(model1);
                toDate = DateTimeUtils.parseTwoDateFormats(model2);
            }
            OkHttpClient client = new OkHttpClient.Builder()
                    .connectTimeout(60, TimeUnit.SECONDS)  // was too short
                    .writeTimeout(120, TimeUnit.SECONDS)   // upload time
                    .readTimeout(120, TimeUnit.SECONDS)    // server response
                    .retryOnConnectionFailure(true)
                    .build();


            Retrofit.Builder builder = new Retrofit.Builder()
                    .baseUrl(URL)
                    .client(client)
                    .addConverterFactory(GsonConverterFactory.create());
            Retrofit retrofit = builder.build();

            UploadFile uploadFile = retrofit.create(UploadFile.class);
            Call<ResponseBody> call = uploadFile.uploadFile(
                    createPartFromString(newCusId),
                    createPartFromString(pdfname),
                    createPartFromString(fromDate),
                    createPartFromString(toDate),
                    createPartFromString(getString(R.string.datakey)),
                    createFilePart("pdf", pdffile, flag)

            );
            call.enqueue(new Callback<ResponseBody>() {
                @Override
                public void onResponse(Call<ResponseBody> call, retrofit2.Response<ResponseBody> response) {
                    JSONObject jsonObject = null;
                    try {
                        String strBody = response.body().string();
                        jsonObject = new JSONObject(strBody);
                        jsonObject.toString().replace("\\\\", "");
                        JSONArray dataArray = jsonObject.getJSONArray("result");
                        JSONObject dataobj = dataArray.getJSONObject(0);
                        if (Integer.valueOf(dataobj.optString("Res")) > 0) {
                            if (flag.equals("V")) {
                                if (!tradeLicenseName.equals("")) {
                                    uploadPDFUsingRetrofit("Trade License", uriTradeLicense, newCusId, "T");
                                } else if (!otherFileName.equals("")) {
                                    uploadPDFUsingRetrofit(etDocType.getText().toString(), uriOther, newCusId, "O");
                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Toast.makeText(AddNewCustomerActivity.this, getResources().getString(R.string.New_customer_successfully_added), Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            } else if (flag.equals("T")) {
                                if (!otherFileName.equals("")) {
                                    uploadPDFUsingRetrofit(etDocType.getText().toString(), uriOther, newCusId, "O");
                                } else {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    Toast.makeText(AddNewCustomerActivity.this, getResources().getString(R.string.New_customer_successfully_added), Toast.LENGTH_SHORT).show();
                                    finish();
                                }
                            } else if (flag.equals("O")) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                Toast.makeText(AddNewCustomerActivity.this, getResources().getString(R.string.New_customer_successfully_added), Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog(dataobj.optString("Title"), dataobj.optString("Descr"), getResources().getString(R.string.ok), "", "");

                        }

                    } catch (IOException | JSONException e) {
                        e.printStackTrace();
                    }

                }

                @Override
                public void onFailure(Call<ResponseBody> call, Throwable t) {

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    Log.e("UPLOAD_ERROR", "Error: " + t.getMessage());


                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.upload_failed_please_try_again), getResources().getString(R.string.ok), "", "");

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }




    private double getFileSize(Uri uri) {
        if (uri.getScheme().equals("file")) {
            File file = new File(uri.toString());
            double fileSizeInBytes = file.length();
            double fileSizeInKB = fileSizeInBytes / 1024;
            double fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        } else if (uri.getScheme().equals("content")) {
            Cursor returnCursor = this.getContentResolver().query(uri, null, null, null, null);
            assert returnCursor != null;
            int sizeIndex = returnCursor.getColumnIndex(OpenableColumns.SIZE);
            returnCursor.moveToFirst();
            double fileSizeInBytes = Long.parseLong(returnCursor.getString(sizeIndex));
            double fileSizeInKB = fileSizeInBytes / 1024;
            double fileSizeInMB = fileSizeInKB / 1024;
            return fileSizeInMB;
        }else{
            return 0;
        }

    }


    @NonNull
    private RequestBody createPartFromString(String desc) {
        return RequestBody.create(MultipartBody.FORM, desc);
    }

    private MultipartBody.Part createFilePart(String partName, Uri fileUri, String flag) {
        String fileName = "";

        if (flag.equals("V")) {
            fileName = vatCertificateName;
        } else if (flag.equals("O")) {
            fileName = otherFileName;
        } else if (flag.equals("T")) {
            fileName = tradeLicenseName;
        }
        fileName = fileName.replaceAll("[^a-zA-Z0-9\\s.-]", "");

        fileName = fileName.replaceAll(" ", "");
        InputStream iStream = null;
        try {
            iStream = getContentResolver().openInputStream(fileUri);
            final byte[] inputData = getBytes(iStream);
            RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), inputData);
            return MultipartBody.Part.createFormData(partName, fileName, requestFile);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        return null;
//        String uriString = fileUri.toString();
//      //  File file = new File(getRealPathFromURI(fileUri));
//        File file = new File(fileUri.getPath());
//        RequestBody requestFile = RequestBody.create(MediaType.parse(getContentResolver().getType(fileUri)), file);
        // RequestBody requestFile = RequestBody.create(MediaType.parse("multipart/form-data"), file);
        //  return MultipartBody.Part.createFormData(partName, fileName, requestFile);
    }
}