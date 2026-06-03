package com.product.sfa.customer.customeroperation.startexitprocess;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.text.style.StyleSpan;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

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
import com.product.sfa.OverRideNewFragment;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.NoTransactionReasonCusNewFragment;
import com.product.sfa.customer.newCustomerList.CustomerDetailDeliveryNewActivity;
import com.product.sfa.customer.newCustomerList.CustomerDetailNewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;


public class ManualStartConfirmNewFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener {

    Context mContext;
    Button btn_try_Again, btn_start;
    View view;
    TextView tv_try_again_reason, tv_customer_name_start_dialog;

    LinearLayout llCancel;
    String customer_arabic;
    LanguageManager languageManager;
    String curradius,radius,customer_id,customer_code, customer_name, transaction_count, startType,cust_enforce_cust_selection;
    private FusedLocationProviderClient client;
    ManualStartCancelListener listener;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
        listener = (ManualStartCancelListener) mContext;

    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
            setCancelable(false);
            Window window = dialog.getWindow();
            if (window != null) {

                window.setLayout(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );

                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                // 👇 bottom position
                window.setGravity(Gravity.BOTTOM);

                // 👇 slide animation
                window.setWindowAnimations(R.style.BottomDialogAnimation);

                // 👇 DULL EFFECT (Dimming)
                android.view.WindowManager.LayoutParams params = window.getAttributes();
                params.dimAmount = 0.7f;
                params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                window.setAttributes(params);
            }
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(mContext);
        LocationTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {
            customer_id = bundle.getString("customer_id");
            customer_name = bundle.getString("customer_name");
            transaction_count = bundle.getString("transaction_count");
            startType = bundle.getString("type");
            radius = bundle.getString("radius");
            curradius = bundle.getString("curradius");
            customer_arabic = bundle.getString("customer_arabic");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        outState.putString("type", startType);
        outState.putString("radius", radius);
        outState.putString("curradius", curradius);
        outState.putString("customer_arabic", customer_arabic);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_manual_start_confirm_new, container, false);
        try {
            cast();
            initListeners();

            if (languageManager.getLang().equals("en")) {
                tv_customer_name_start_dialog.setText(customer_name);
            } else if (languageManager.getLang().equals("ar")) {
                tv_customer_name_start_dialog.setText(customer_arabic);
            }
            if (startType.equals("B")) {
                tv_try_again_reason.setText(R.string.barcode_not_matching);
            } else if (startType.equals("G")) {
//                tv_try_again_reason.setText(R.string.loc_not_matching);
//                String s = tv_try_again_reason.getText().toString();
//                s = s + "\n" + getResources().getString(R.string.the_distance_to_the_customers_location) + curradius + "m) \n" + getResources().getString(R.string.exceeds_the_fencing_radius_of) +" "+ radius + "m.";
//                tv_try_again_reason.setText(s);

                String line1 = getResources().getString(R.string.loc_not_matching);
                String line2 = getResources().getString(R.string.the_distance_to_the_customers_location)
                        + curradius + "m)";
                String line3 = getResources().getString(R.string.exceeds_the_fencing_radius_of)
                        + " " + radius + "m.";

                String fullText = "  " + line1 + "\n" + line2 + "\n" + line3;

                SpannableString spannable = new SpannableString(fullText);

                // ✅ 1. Add EXCLAMATION ICON only to first line
                Drawable drawable = ContextCompat.getDrawable(mContext, R.drawable.exclamation);
                drawable.setBounds(0, 0, 40, 40); // adjust size
                ImageSpan imageSpan = new ImageSpan(drawable, ImageSpan.ALIGN_CENTER);

                spannable.setSpan(imageSpan, 0, 1, Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);

                // ✅ 2. Make "200m" (radius) BOLD
                String radiusText = radius + "m";
                int start = fullText.indexOf(radiusText);
                if (start >= 0) {
                    spannable.setSpan(new StyleSpan(Typeface.BOLD),
                            start,
                            start + radiusText.length(),
                            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE);
                }

                tv_try_again_reason.setText(spannable);
            } else {

            }
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

            cust_enforce_cust_selection = cusData.getCus_enforce_customerselection();
            customer_code = cusData.getCus_Code();
            if (!startType.equals("M") && cust_enforce_cust_selection.equals("Y")) {
                btn_start.setText(getResources().getString(R.string.Override));
            } else {
                btn_start.setText(getResources().getString(R.string.start));
            }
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
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    private void cast() {
        btn_start = view.findViewById(R.id.btn_start);
        btn_try_Again = view.findViewById(R.id.btn_try_again);
        tv_customer_name_start_dialog = view.findViewById(R.id.tv_customer_name_start_dialog);
        tv_try_again_reason = view.findViewById(R.id.tv_try_again_reason);
        llCancel = view.findViewById(R.id.ll_cancel);
    }

    private void initListeners() {
        try {
            btn_try_Again.setOnClickListener(v -> {
                if (startType.equals("B")) {
                    if (LoginSharedPref.getRouteType().equals("DO")) {
                        ((CustomerDetailDeliveryNewActivity) mContext).callBarcodeForStartCustomer();
                        dismiss();
                    }else {
                        ((CustomerDetailNewActivity) mContext).callBarcodeForStartCustomer();
                        dismiss();
                    }
                } else if (startType.equals("G")) {
                    if (LoginSharedPref.getRouteType().equals("DO")) {
                        ((CustomerDetailDeliveryNewActivity) mContext).compareGeoCodesForVerification();
                        dismiss();
                    }else {
                        ((CustomerDetailNewActivity) mContext).compareGeoCodesForVerification();
                        dismiss();
                    }
                } else {

                }
            });
            btn_start.setOnClickListener(v -> {

//            ManualStartReasonFragment manualStartReasonFragment = new ManualStartReasonFragment();
//            Bundle bundle = new Bundle();
//            bundle.putString("customer_id", customer_id);
//            bundle.putString("customer_name", customer_name);
//            bundle.putString("transaction_count", transaction_count);
//            manualStartReasonFragment.setArguments(bundle);
//            manualStartReasonFragment.show(getParentFragmentManager(), "ManualStart");
//            dismiss();

//            if(cust_enforce_cust_selection.equals("Y"))
                if (!startType.equals("M") && cust_enforce_cust_selection.equals("Y")) {
                    if (LoginSharedPref.getrot_OverrideOnline().equals("Y")) {
                        listener.overRideOnline(customer_id, startType, radius, curradius);
                        dismiss();

                    } else {
                        OverRideNewFragment override = new OverRideNewFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("customer_code", customer_code);
                        bundle.putString("customer_name", customer_name);
                        bundle.putString("transaction_count", transaction_count);
                        bundle.putString("start_type", startType);
                        bundle.putString("customer_arabic", customer_arabic);
                        override.setArguments(bundle);
                        override.show(getParentFragmentManager(), "ManualStart");
                        dismiss();
                    }
                    dismiss();
                } else {
//                NoTransactionReasonFragment manualStartFragment = new NoTransactionReasonFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("customer_id", customer_id);
//                bundle.putString("customer_name", customer_name);
//                bundle.putString("transaction_count", transaction_count);
//                bundle.putString("reasonType", startType);
//                bundle.putString("Type", "MS");
//                bundle.putString("message", getResources().getString(R.string.Please_select_a_reason_for_manual_start));
//                bundle.putString("customer_arabic", customer_arabic);
//                manualStartFragment.setArguments(bundle);
//                manualStartFragment.show(getParentFragmentManager(), "ManualStart");
//                dismiss();
                    checkLocationPermission();
                }

            });
            llCancel.setOnClickListener(v -> {
                listener.Cancel();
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

    private void checkLocationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(mContext, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager
                    .PERMISSION_GRANTED) {
                if (SingleRunTimePermissionHandler.neverAskAgainSelected(getActivity(), Manifest.permission.ACCESS_FINE_LOCATION)) {

                    displayNeverAskAgainDialog("location");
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

    private void displayNeverAskAgainDialog(String permissionName) {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(mContext);
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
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
        builder.setNegativeButton(getString(R.string.Cancel), null);
        builder.show();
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
                        Activity activity = getActivity();
                        if (activity != null) {
                            try {
                                // Show the dialog by calling startResolutionForResult(),
                                // and check the result in onActivityResult().
                                status.startResolutionForResult(
                                        getActivity(), 1000);
                            } catch (IntentSender.SendIntentException e) {
                                // Ignore the error.

                            }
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
                }else{
                    starting();
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(mContext, Locale.getDefault());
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
            starting();
        } catch (Exception e) {
            e.printStackTrace();
            starting();
        }
    }

    public void starting() {
        NoTransactionReasonCusNewFragment manualStartFragment = new NoTransactionReasonCusNewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_code", customer_code);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("reasonType", startType);
        bundle.putString("Type", "MS");
        bundle.putString("message", getResources().getString(R.string.Please_select_a_reason_for_manual_start));
        bundle.putString("customer_arabic", customer_arabic);
        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getParentFragmentManager(), "ManualStart");
        dismiss();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}