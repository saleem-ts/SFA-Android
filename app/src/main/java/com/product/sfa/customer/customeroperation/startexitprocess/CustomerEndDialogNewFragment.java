package com.product.sfa.customer.customeroperation.startexitprocess;

import static com.product.sfa.utils.MyApplication.screenTextSize;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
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
import androidx.fragment.app.Fragment;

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
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.NoTransactionExitNewFragment;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssetTrackingDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerCouponIssuingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ProductFeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerProdComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageAssetRemoveTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.PlanogramImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.LocationDBModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;


public class CustomerEndDialogNewFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners,GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener {
    private Button btnExit,btnCancel;
    TextView tvCustomer,tvConfirm;
    String customer_id, customer_name, transaction_id,customer_arabic;
    View view;
    CustomerStartListener listener;
    Context mContext;
    LanguageManager languageManager;
    LinearLayout llCancel;

    private FusedLocationProviderClient client;
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (CustomerStartListener) context;
        languageManager = new LanguageManager(mContext);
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
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            ARCollectionHeaderTableAdapter.init(mContext);
            NewCollectionHeaderTableAdapter.init(mContext);
            PlanogramImageTableAdapter.init(mContext);
            CustomerVisitStatusTableAdapter.init(mContext);
            CompetitorActivitiesTableAdapter.init(mContext);
            ItemAvilabiltyTableAdapter.init(mContext);
            CompletedTaskTableAdapter.init(mContext);
            CaptureImageMerchandisingTableAdapter.init(mContext);
            CustomerSurveyHeaderTableAdapter.init(mContext);
            OuOfStockItemPricingHeaderTableAdapter.init(mContext);
            OutOfStockCaptureImageTableAdapter.init(mContext);
            CustomerCoolerUpdateTableAdapter.init(mContext);
            CustomerGenComplaintsTableAdapter.init(mContext);
            CustomerProdComplaintsTableAdapter.init(mContext);
            ItemPricingTableAdapter.init(mContext);
            CusActivityDetailTableAdapter.init(mContext);
            NewRequestTableAdapter.init(mContext);
            ServiceJobHeaderNewTableAdapter.init(mContext);
            ServiceRequestHeaderTableAdapter.init(mContext);
            TransactionIDTableAdapter.init(mContext);
            AssetTrackingDetailsTableAdapter.init(mContext);
            ImageAssetRemoveTableAdapter.init(mContext);
            InventoryHeaderTableAdapter.init(mContext);
            AdvancePaymentHeaderTableAdapter.init(mContext);
            InvoiceHeaderTableAdapter.init(mContext);
            InvoiceHeaderCouponTableAdapter.init(mContext);
            ReturnEmptyBottleHeaderTableAdapter.init(mContext);
            CustomerCouponIssuingTableAdapter.init(mContext);
            ProductFeedbackImageTableAdapter.init(mContext);
            FeedbackImageTableAdapter.init(mContext);
            LocationTableAdapter.init(mContext);
            Bundle bundle = getArguments();
            if (bundle != null) {
                customer_id = bundle.getString("customer_id");
                customer_name = bundle.getString("customer_name");
                transaction_id = bundle.getString("transaction_id");
                customer_arabic = bundle.getString("customer_arabic");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_id", transaction_id);
        outState.putString("customer_arabic", customer_arabic);

    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.fragment_customer_end_dialog_new, container, false);
        try {
            btnCancel = view.findViewById(R.id.btn_cancel_end_dialog);
            btnExit = view.findViewById(R.id.btn_exit);
            tvConfirm = view.findViewById(R.id.tv_confirm);
            tvCustomer = view.findViewById(R.id.tv_customer_end_dialog);
            llCancel = view.findViewById(R.id.ll_cancel);
            if (languageManager.getLang().equals("en")) {
                tvCustomer.setText(customer_name);
            } else if (languageManager.getLang().equals("ar")) {
                tvCustomer.setText(customer_arabic);
            }
            StartDayFunction();
            fontSizeAssign(screenTextSize);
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
    private void fontSizeAssign(float i) {
        tvCustomer.setTextSize(i + 2);
        tvConfirm.setTextSize(i + 2);
    }

    private void StartDayFunction() {
        try {

            btnExit.setOnClickListener(v -> {
                btnExit.setEnabled(false);
                btnExit.postDelayed(() -> btnExit.setEnabled(true), 3000);
                if (!IsAnyTransaction()) {
                    Bundle bundle = new Bundle();
                    //bundle.putString("pageType", Variables.CUSTOPERATION);
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("customer_name", customer_name);
                    bundle.putString("customer_arabic", customer_arabic);
                    bundle.putString("transaction_id", transaction_id);
                    NoTransactionExitNewFragment notransactionreasonDialog = new NoTransactionExitNewFragment();
                    notransactionreasonDialog.setArguments(bundle);
                    notransactionreasonDialog.show(getActivity().getSupportFragmentManager(), "EmployeeFailAlert");
                    dismiss();
                } else {

                    checkLocationPermission();
                }

            });
            btnCancel.setOnClickListener(v -> {
                btnCancel.setEnabled(false);
                btnCancel.postDelayed(() -> btnCancel.setEnabled(true), 3000);
                dismiss();
            });
            llCancel.setOnClickListener(v -> {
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

    private boolean IsAnyTransaction() {

//        boolean IsAr=false,IsDel=false,IsOrder=false,IsRet=false;
//        IsAr= ARCollectionHeaderTableAdapter.IsArHeader(transaction_id);
//        IsRet= InvoiceHeaderTableAdapter.IsReturnHeader(transaction_id);
//        IsOrder=NewCollectionHeaderTableAdapter.IsOrderHeader(transaction_id);
//        IsDel=NewDeliveryHeaderTableAdapter.IsDeliveryHeader(transaction_id);
//        if(IsAr==true || IsDel==true || IsOrder==true || IsRet==true)
//        {
//            CustomerVisitStatusTableAdapter.updateStartEndTrasnStatus(transaction_id,"Y");
//            return true;
//        }
//        CustomerVisitStatusTableAdapter.updateStartEndTrasnStatus(transaction_id,"N");
//        return false;
        float invCount = InventoryHeaderTableAdapter.getInventoryCount(transaction_id);
        float invoiceCount = InvoiceHeaderTableAdapter.getInvoiceCount(transaction_id);
        float arCount = ARCollectionHeaderTableAdapter.getARCount(transaction_id);
        float OrderCount = NewCollectionHeaderTableAdapter.getCollectionCountCusOptn(transaction_id);
        float advPaymentCount = AdvancePaymentHeaderTableAdapter.getDoneCount(transaction_id);
        float competitorCount = CompetitorActivitiesTableAdapter.getInvoiceCount(transaction_id);
        float itemAvailabilityCount = ItemAvilabiltyTableAdapter.getInvoiceCount(transaction_id);
        float taskCount = CompletedTaskTableAdapter.getInvoiceCount(transaction_id);
        float ImageCount = CaptureImageMerchandisingTableAdapter.getInvoiceCount(transaction_id);
        float surveyHeaderCount = CustomerSurveyHeaderTableAdapter.getSurveyCount(transaction_id);
        float AssetTrackCount = CustomerCoolerUpdateTableAdapter.getInvoiceCount(transaction_id);
        float OutofStockPricingCount = OuOfStockItemPricingHeaderTableAdapter.getItemCount(transaction_id);
        float OutofStockImageCount = OutOfStockCaptureImageTableAdapter.getImageCount(transaction_id);
        float CustComplaintsCount= CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
        float ItemPricing= ItemPricingTableAdapter.getInvoiceCount(transaction_id);
        float prdComplaintsCount= CustomerProdComplaintsTableAdapter.getInvoiceCount(transaction_id);
        float CusActivity= CusActivityDetailTableAdapter.getCusActivityCount(transaction_id);
        float CusRequest= NewRequestTableAdapter.getCusRequestCount(transaction_id);
        float CusRequestClosed= NewRequestTableAdapter.getCusRequestCountClosed();
        float serviceJobCount = ServiceJobHeaderNewTableAdapter.getInvoiceCount(transaction_id);
        float serviceReqCount =  ServiceRequestHeaderTableAdapter.getInvoiceCount(transaction_id);
        float disputeCount =  TransactionIDTableAdapter.getCount(transaction_id,"DSR");
        float creditNoteCount =  TransactionIDTableAdapter.getCount(transaction_id,"CRN");
        float scheWICount =  TransactionIDTableAdapter.getCount(transaction_id,"SHWI");
        float scheWOICount =  TransactionIDTableAdapter.getCount(transaction_id,"SHWOI");
        float cfocCount =  TransactionIDTableAdapter.getCount(transaction_id,"CFOC");
        float displayAgreementCount =  TransactionIDTableAdapter.getCount(transaction_id,"DA");
        float assetReturn =  TransactionIDTableAdapter.getCount(transaction_id,"ARTN");
        float assetDelivery =  TransactionIDTableAdapter.getCount(transaction_id,"ADR");
        float AssetAddRequestCount =  AssetTrackingDetailsTableAdapter.getAssetAddRequestCount(transaction_id);
        float AssetRemoveRequestCount =  ImageAssetRemoveTableAdapter.getAssetRemoveRequestCount(transaction_id);
        float planogramImageCount =  PlanogramImageTableAdapter.getAssetRemoveRequestCount(transaction_id);
        float couponinvoice =  InvoiceHeaderCouponTableAdapter.getCouponinvoicecount(transaction_id);
        float CouponIssuecount =  CustomerCouponIssuingTableAdapter.getCouponinvoicecount(transaction_id);
        float Returnemptycount =  ReturnEmptyBottleHeaderTableAdapter.getCouponinvoicecount(transaction_id);
        float pdctfeedbackcount =  ProductFeedbackImageTableAdapter.getInvoiceCount(transaction_id);
        float generalfeedbackcount =  FeedbackImageTableAdapter.getInvoiceCount(transaction_id);

//        float merchandiserCount = CustomerVisitStatusTableAdapter.CheckIfMerchandisingDoneForCustomer(transaction_id);
//        if(invCount > 0 || invoiceCount > 0 || arCount > 0 || OrderCount > 0 || advPaymentCount > 0 || merchandiserCount > 0 ){
        if(invCount > 0 || invoiceCount > 0 || arCount > 0 || OrderCount > 0 || advPaymentCount > 0 || competitorCount > 0 || itemAvailabilityCount > 0 || taskCount > 0 || ImageCount > 0
                || surveyHeaderCount > 0 || AssetTrackCount > 0 || CustComplaintsCount > 0 || OutofStockPricingCount > 0 || OutofStockImageCount > 0 || ItemPricing > 0 || CusActivity > 0 || CusRequest > 0
                || serviceJobCount > 0 || serviceReqCount > 0 || disputeCount > 0 || creditNoteCount > 0 || scheWICount > 0 || scheWOICount > 0 || AssetAddRequestCount > 0 || AssetRemoveRequestCount > 0 || CusRequestClosed > 0 || planogramImageCount >0 || cfocCount >0 || couponinvoice >0 || CouponIssuecount >0 || Returnemptycount >0|| displayAgreementCount>0|| assetReturn>0|| assetDelivery>0|| pdctfeedbackcount >0|| generalfeedbackcount>0){

            CustomerVisitStatusTableAdapter.updateStartEndTrasnStatus(transaction_id,"1");
            if(LoginSharedPref.getProductiveVisit().equals("SL") && invoiceCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("OR") && OrderCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("AR") && arCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("S") && surveyHeaderCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("SJ") && serviceJobCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("SR") && serviceReqCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("AT") && AssetRemoveRequestCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("AT") && AssetAddRequestCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }

            else if(LoginSharedPref.getProductiveVisit().equals("OOS") && OutofStockPricingCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("OOS") && OutofStockImageCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("CC") && CustComplaintsCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("IA") && itemAvailabilityCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("IP") && ItemPricing > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }
            else if(LoginSharedPref.getProductiveVisit().equals("T") && taskCount > 0)
            {
                CustomerVisitStatusTableAdapter.updateProductiveStatus(transaction_id,"Y");
            }




            return true;
        }
        CustomerVisitStatusTableAdapter.updateStartEndTrasnStatus(transaction_id,"0");
        return false;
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
        builder.setNegativeButton("Cancel", null);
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
                        listener.ExitSuccessful(customer_id,transaction_id);
                        dismiss();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
//                            status.startResolutionForResult(
//                                    getActivity(), 1000);
                            listener.ExitSuccessful(customer_id,transaction_id);
                            dismiss();
                        } catch (Exception e) {
                            // Ignore the error.

                        }
                        break;
                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                        listener.ExitSuccessful(customer_id,transaction_id);
                        dismiss();
                        break;
                }
            }
        });
    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {
        Loggable.d("End - Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        Loggable.d("End - Location Service", "onConnectionSuspended i :" + i);
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        Loggable.d("End - Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());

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
                    data.setLatitude("" + location.getLatitude());
                    data.setLocacuracy("" + location.getAccuracy());
                    data.setLongitude("" + location.getLongitude());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi,String.valueOf(location.getAccuracy()));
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
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}