package com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import com.product.sfa.utils.sqlite.model.LocationDBModel;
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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;


public class ManualStartReasonFragment extends DialogFragmentChild implements GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener {

    Context mContext;
    ManualStartReasonAdapter adapter;
    ArrayList<ReasonModel> reasonList;
    RecyclerView rc_reasons;
    View view;
    Button btn_confirm, btn_cancel;
    String customer_id, customer_name, transaction_count;
    CustomerStartListener listener;
    private FusedLocationProviderClient client;
    LanguageManager languageManager;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();
        listener = (CustomerStartListener) mContext;
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            customer_id = bundle.getString("customer_id");
            customer_name = bundle.getString("customer_name");
            transaction_count = bundle.getString("transaction_count");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        // outState.putString("type", startType);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {
            view = inflater.inflate(R.layout.fragment_manual_start_reason, container, false);
            ReasonTableAdapter.init(mContext);
            LocationTableAdapter.init(mContext);
            CustomerVisitStatusTableAdapter.init(mContext);
            cast();
            initListeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

        return view;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    private void initListeners() {
        try {
            btn_confirm.setOnClickListener(v -> {
                checkLocationPermission();
            });
            btn_cancel.setOnClickListener(v -> {
                dismiss();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    private void cast() {
        try {
            rc_reasons = view.findViewById(R.id.rc_reasons);
            btn_cancel = view.findViewById(R.id.btn_cancel);
            btn_confirm = view.findViewById(R.id.btn_confirm);
            fontSizeAssign(screenTextSize);
            reasonList = new ArrayList<>();
            initRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initRecyclerView() {
        try {

            ArrayList<ReasonModel> reasonData = ReasonTableAdapter.getAllReason("CS");
            reasonList.clear();
            for (int i = 0; i < reasonData.size(); i++) {
                ReasonModel model = new ReasonModel();
                model.setId(reasonData.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    model.setReason(reasonData.get(i).getReason());
                } else if (languageManager.getLang().equals("ar")) {
                    model.setArabicReason(reasonData.get(i).getArabicReason());
                }
                reasonList.add(model);
            }

            rc_reasons.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
            adapter = new ManualStartReasonAdapter(mContext, reasonList);
            rc_reasons.setAdapter(adapter);
            adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    private void fontSizeAssign(float i) {
//        btnCancel.setTextSize(i);
//        btnStart.setTextSize(i);
        btn_confirm.setTextSize(i + 2);
        btn_confirm.setTextSize(i + 2);
    }

    public void starting() {
        try {
            if (!isAnyReasonChecked()) {
                customToastCall(getResources().getString(R.string.please_select_reason), false, 3);
            } else {
                int Tcount = Integer.parseInt(transaction_count) + 1;
                String transactionId = customer_id +
                        DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;

                String unScheduledReasonId = CustomerVisitStatusTableAdapter.getCusUnschStartReasonId(transactionId);

                ArrayList<ReasonModel> model2 = new ArrayList<>();
                ReasonModel data2 = new ReasonModel();
                data2.setId(unScheduledReasonId);
//            data2.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));

                if (languageManager.getLang().equals("en"))
                    data2.setReason(ReasonTableAdapter.getSingleReasonName(unScheduledReasonId));
                else
                    data2.setReason(ReasonTableAdapter.getSingleArabicReasonName(unScheduledReasonId));

                model2.add(data2);

                listener.StartSuccessful(customer_id, transactionId, "M", model2, "", "", reasonList);
                dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

    }

    private boolean isAnyReasonChecked() {

        for (int i = 0; i < reasonList.size(); i++) {
            if (reasonList.get(i).getSelected()) {
                return true;
            }
        }
        return false;
    }

    private void checkLocationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager
                    .PERMISSION_GRANTED) {
                if (SingleRunTimePermissionHandler.neverAskAgainSelected(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION)) {

                    displayNeverAskAgainDialog();
                } else {

                    ActivityCompat.requestPermissions(getActivity(), new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(mContext)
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
                        client = LocationServices.getFusedLocationProviderClient(getActivity());
                        setLocationListener();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    getActivity(), 1000);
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
        Loggable.d("Start - Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        dismiss();
        Loggable.d("Start - Location Service", "onConnectionSuspended i :" + i);
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        dismiss();
        Loggable.d("Start - Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());
    }

    private void displayNeverAskAgainDialog() {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(mContext);
        builder.setMessage("We need the " + "location".toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
        builder.setCancelable(false);
        builder.setPositiveButton("Permit Manually", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                Intent intent = new Intent();
                intent.setAction(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        });
        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    @SuppressLint("MissingPermission")
    private void setLocationListener() {

        client.getLastLocation().addOnSuccessListener(getActivity(), new OnSuccessListener<Location>() {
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
                    fetchAddress(lat, longi,String.valueOf(location.getAccuracy()));
                } else {
                    starting();
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Geocoder geocoder;
        List<Address> addresses;
        //        try {
//            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
//            String address = ((addresses.get(0).getAddressLine(0) == null) ? "" : addresses.get(0).getAddressLine(0)); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
//            String city = addresses.get(0).getLocality();
//            String state = addresses.get(0).getAdminArea();
//            String country = addresses.get(0).getCountryName();
//            String postalCode = addresses.get(0).getPostalCode();
//            String knownName = addresses.get(0).getFeatureName();
//            String subLocality = addresses.get(0).getSubLocality();
//            String locality = addresses.get(0).getLocality();
//            String fullAddress = "" + knownName + ", " + subLocality + ", " + locality + ", " + city + ", " + state + ", " + country + ", " + postalCode;
        String strAdd = "";
        geocoder = new Geocoder(mContext, Locale.getDefault());
        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1);
            if (addresses != null) {
                Address returnedAddress = addresses.get(0);
                StringBuilder strReturnedAddress = new StringBuilder("");

                for (int i = 0; i <= returnedAddress.getMaxAddressLineIndex(); i++) {
                    strReturnedAddress.append(returnedAddress.getAddressLine(i)).append("\n");
                }
                strAdd = strReturnedAddress.toString();
                Loggable.d("My Current loction address", strReturnedAddress.toString());
            } else {
                Loggable.d("My Current loction address", "No Address returned!");
            }
        } catch (Exception e) {
            e.printStackTrace();
            Loggable.d("My Current loction address", "Canont get Address!");
        }


        LocationDBModel data = new LocationDBModel();
        data.setUsrID(LoginSharedPref.getUsrId());
        data.setAddress(strAdd);
        LocationTableAdapter.updateGeoLocation(data);
        starting();
//        } catch (Exception e) {
//            Loggable.d("AddressFetchExp",""+e.getMessage());
//            e.printStackTrace();
//
//        }
    }


    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(getActivity())
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }
}