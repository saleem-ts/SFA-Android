package com.product.sfa.utils.LocationServices;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Looper;
import android.provider.Settings;

import androidx.annotation.RequiresApi;
import androidx.core.content.ContextCompat;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;

import java.net.URLEncoder;
import java.util.List;
import java.util.Locale;

/**
 * Created by Ecosoft Solutions on 14,July,2019
 **/
@RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
public class LocationUpdatingJobService extends JobService {

    @Override
    public boolean onStartJob(JobParameters params) {

//        dbCoord = new DatabaseHelper(this);
//        dbLoc = new DatabaseHelper(this);
//        dbisMock = new DatabaseHelper(this);
        LocationTableAdapter.init(this);

        requestLocationUpdates();

        return false;
    }

    @Override
    public boolean onStopJob(JobParameters params) {
        return false;
    }

    @SuppressLint("HardwareIds")
    private void requestLocationUpdates() {

        // Functionality coming next step
        LocationRequest request = new LocationRequest();
        request.setInterval(1000);
        request.setFastestInterval(1000);
        request.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        FusedLocationProviderClient client = LocationServices.getFusedLocationProviderClient(this);
        int permission = ContextCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION);
        HandlerThread handlerThread = new HandlerThread("LocationUpdatingJobService");
        handlerThread.start();
        // Now get the Looper from the HandlerThread
        // NOTE: This call will block until the HandlerThread gets control and initializes its Looper
        Looper looper = handlerThread.getLooper();
        if (permission == PackageManager.PERMISSION_GRANTED) {
            // Request location updates and when an update is
            // received, store the location in Firebase
            client.requestLocationUpdates(request, new LocationCallback() {
                @Override
                public void onLocationResult(LocationResult locationResult) {
                    Location location = locationResult.getLastLocation();
                    if (location != null) {

                        Loggable.d("locationservice", "location lat : " + location.getLatitude());
                        Loggable.d("locationservice", "location long : " + location.getLongitude());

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

                        fetchAddress(location.getLatitude(), location.getLongitude());

                        isMockProviding(location);
                    }
                }
            }, looper);
        }
    }

    private void fetchAddress(double latitude, double longitude) {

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

//            String fullAddress =
            //if (BS_OE_Survey_Application.isLoggable){
            Loggable.d("locationservice", "knownName : " + knownName
                    + "\n address : " + URLEncoder.encode(address, "UTF-8")
                    + "\n city : " + city
                    + "\n state : " + state
                    + "\n country : " + country
                    + "\n postalCode : " + postalCode);

            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setAddress(URLEncoder.encode(address, "UTF-8"));
            LocationTableAdapter.updateGeoLocation(data);

        } catch (Exception e) {
            e.printStackTrace();

        }

    }

    @SuppressLint("ObsoleteSdkInt")
    private void isMockProviding(Location location) {
        boolean isMock;
        if (android.os.Build.VERSION.SDK_INT >= 18) {
            isMock = location.isFromMockProvider();
        } else {
            isMock = !Settings.Secure.getString(this.getContentResolver(),
                    Settings.Secure.ALLOW_MOCK_LOCATION).equals("0");
        }

      //  LocationTableAdapter.updateIsMockLoc(LoginSharedPref.getUsrId(), isMock);

    }

}
