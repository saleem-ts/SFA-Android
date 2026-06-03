package com.product.sfa.actionhistory.opportunity;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptor;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.hbb20.CountryCodePicker;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.OpportunityDetailTag;
import static com.product.sfa.utils.volley.Constants.OpportunityDocumentsTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;

public class OpportunityDetailAhActivity  extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, OnMapReadyCallback,
        CustomAlertDialog.OnAlertButtonClickListeners{

    ImageView ivBackBtn;
    Spinner spCategory, spArea;
    ArrayList<SpinnerDataModel> spinnerCatList, spinnerAreaList;
    SpinnerAdapter spinnerCatAdapter, spinnerAreaAdapter;
    CardView cvSave, cvVatCertAttach, cvTradeLicenseAttach, cvOtherAttach, cvStartDate, cvExpDate, cvGeoLocation, cvMapView;
    TextView tvName, tvEmail, tvNumber, tvAddress, tvLocation, tvDocType, tvWhatsUp, tvArea, tvCategory, tvAttachText;
    ImageView ivLocation;
    MapView mapView;
    GoogleMap gMap;
    ProgressBar progressBar;
    TextView tvVatCertAttach, tvTradeLicenseAttach, tvOtherAttach, tvStartDate, tvExpDate;
    LanguageManager languageManager;
    RelativeLayout rlBack;
    String cusName, optId;
    String customerName, email, phNumber, whatsApp, address, category, area, geocode;
    String vatPdfUrl = "";
    String tradePdfUrl = "";
    String otherPdfUrl = "";
    RelativeLayout rlVatPdf, rlTradePdf, rlOtherPdf;
    LinearLayout liTradeDate, liDocType;
    TextView tvGeoText;
    private TextView tvActivityTitle;
    private CountryCodePicker ccp;
    private FusedLocationProviderClient client;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_opportunity_detail_ah);
            getIntentValues();
            cast();
            mapView.onCreate(savedInstanceState);
            initValuesToViews();
            callCusDetailtDataPhp();

    //        setLocationListener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    private void getIntentValues() {
        if (getIntent().hasExtra("optId")) {
            optId = getIntent().getStringExtra("optId");
            cusName = getIntent().getStringExtra("cusName");

        } else {
            throw new RuntimeException("No opportunity has been send via intent");
        }

    }

    private void callCusDetailtDataPhp() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }

                callForCustomerDetailPhp();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void callForCustomerDetailPhp() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.OpportunityDetailPHP)
                    .setTag(OpportunityDetailTag)
                    .setListener(this)
                    .setKeys(Constants.OpportunityDetailRequestKeys)
                    .setValues(new String[]{optId, getString(R.string.datakey)})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void callForDocumentDetailPhp() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.OpportunityDocumentsPHP)
                    .setTag(OpportunityDocumentsTag)
                    .setListener(this)
                    .setKeys(Constants.OpportunityDocumentsRequestKeys)
                    .setValues(new String[]{optId, getString(R.string.datakey)})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void cast() {
        View abView = findViewById(R.id.abl_new_cus);
        ivBackBtn = abView.findViewById(R.id.iv_back);
        rlBack = abView.findViewById(R.id.rl_back);
        tvActivityTitle = abView.findViewById(R.id.tv_activity_title);
        tvName = findViewById(R.id.et_new_cus_name);
        tvEmail = findViewById(R.id.et_new_cus_email);
        tvNumber = findViewById(R.id.et_new_cus_number);
        tvWhatsUp = findViewById(R.id.et_new_cus_whatsup);
        ccp = findViewById(R.id.cc_new_cus_picker);
        tvAddress = findViewById(R.id.et_new_cus_address);
        tvLocation = findViewById(R.id.et_new_cus_location);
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
        tvDocType = findViewById(R.id.et_doc_type);
        tvArea = findViewById(R.id.tv_cus_area);
        tvCategory = findViewById(R.id.tv_cus_category);
        rlVatPdf = findViewById(R.id.rel_vat_cert);
        rlTradePdf = findViewById(R.id.rel_trade_license);
        liTradeDate = findViewById(R.id.ll_trade_license_date);
        rlOtherPdf = findViewById(R.id.rel_other);
        liDocType = findViewById(R.id.ll_doc_type);
        tvAttachText = findViewById(R.id.tv_new_cus_attachment);
        tvGeoText = findViewById(R.id.tv_new_cus_location);
        cvGeoLocation = findViewById(R.id.cv_new_cus_location);
        cvMapView = findViewById(R.id.cv_new_cus_map);
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(cusName);
        mapView.getMapAsync(OpportunityDetailAhActivity.this);
        action();
        tvAttachText.setVisibility(View.GONE);
        rlVatPdf.setVisibility(View.GONE);
        rlTradePdf.setVisibility(View.GONE);
        rlOtherPdf.setVisibility(View.GONE);
        liTradeDate.setVisibility(View.GONE);
        liDocType.setVisibility(View.GONE);
//        rlVatPdf.setAlpha(0.5f);
//        rlVatPdf.setEnabled(false);
//
//        rlTradePdf.setAlpha(0.5f);
//        rlTradePdf.setEnabled(false);
//
//        rlOtherPdf.setAlpha(0.5f);
//        rlOtherPdf.setEnabled(false);

//        liTradeDate.setAlpha(0.5f);
//        liTradeDate.setEnabled(false);

//        liDocType.setAlpha(0.5f);
//        liDocType.setEnabled(false);

//        tvAttachText.setAlpha(0.5f);
//        tvAttachText.setEnabled(false);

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

//    private void setLocationListener() {

//        client.getLastLocation().addOnSuccessListener(this, new OnSuccessListener<Location>() {
//            @Override
//            public void onSuccess(Location location) {
//                if (location != null) {
//                    double lat = 10.5779168; //location.getLatitude();
//                    double longi = 76.0298964;// location.getLongitude();
//                    String msg = "New Latitude: " + lat + "New Longitude: " + longi;
//                    tvLocation.setText(geocode);
//                    LatLng loc = new LatLng(location.getLatitude(), location.getLongitude());
//                    gMap.addMarker(new MarkerOptions().position(loc).title("")
//                            .icon(BitmapFromVector(getApplicationContext(), R.drawable.mapicon)));
//                    gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(loc, 15));
//
//                }
//            }
//        });
//    }


    private void action() {
        try{
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });

            cvVatCertAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openVatPdf();

                }
            });
            cvTradeLicenseAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openTradePdf();

                }
            });
            cvOtherAttach.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    openOtherPdf();

                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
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
        switch (String.valueOf(tag)) {
            case OpportunityDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    if (logFile != null) {
                        logFile.generateHeadLineLog(OpportunityDetailTag);
                        logFile.generateKeyValueLog("Response", response);

                    }

                } else {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OpportunityDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    customerName = res[0][2];
                    address = res[0][3];
                    email = res[0][4];
                    phNumber = res[0][5];
                    geocode = res[0][6];
                    area = res[0][9];
                    category = res[0][10];
                    whatsApp = res[0][11];

                    tvName.setText(customerName);
                    tvAddress.setText(address);
                    tvEmail.setText(email);
                    tvNumber.setText(phNumber);
                    tvWhatsUp.setText(whatsApp);
                    tvArea.setText(area);
                    tvCategory.setText(category);
                    tvLocation.setText(geocode);

                    if (res[0][6].equals("")) {
                        tvGeoText.setVisibility(View.GONE);
                        cvGeoLocation.setVisibility(View.GONE);
                        cvMapView.setVisibility(View.GONE);
                    } else {
                        tvGeoText.setVisibility(View.VISIBLE);
                        cvGeoLocation.setVisibility(View.VISIBLE);
                        cvMapView.setVisibility(View.VISIBLE);
                        String gecode = res[0][6];
                        String[] list = gecode.split(",");

                        String latitude = list[0];
                        String Longitude = list[1];

                        double lat = Double.parseDouble(latitude);
                        double longi = Double.parseDouble(Longitude);

                        LatLng loc = new LatLng(lat, longi);
                        gMap.addMarker(new MarkerOptions().position(loc).title("")
                                .icon(BitmapFromVector(getApplicationContext(), R.drawable.mapicon)));
                        gMap.moveCamera(CameraUpdateFactory.newLatLngZoom(loc, 15));
                    }

                    callForDocumentDetailPhp();
                }

                break;
            }

            case OpportunityDocumentsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OpportunityDocumentsJson, Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

//                        tvAttachText.setAlpha(1.0f);
//                        tvAttachText.setEnabled(true);
                        tvAttachText.setVisibility(View.VISIBLE);
                        if (res[i][5].equals("Vat certificate")) {
//                            rlVatPdf.setAlpha(1.0f);
//                            rlVatPdf.setEnabled(true);
                            rlVatPdf.setVisibility(View.VISIBLE);
                            vatPdfUrl = res[i][2];
                        }
                        if (res[i][5].equals("Trade License")) {
//                            rlTradePdf.setAlpha(1.0f);
//                            rlTradePdf.setEnabled(true);
//                            liTradeDate.setAlpha(1.0f);
//                            liTradeDate.setEnabled(true);
                            rlTradePdf.setVisibility(View.VISIBLE);
                            liTradeDate.setVisibility(View.VISIBLE);
                            tradePdfUrl = res[i][2];
                            tvStartDate.setText(res[i][3]);
                            tvExpDate.setText(res[i][4]);

                        }
                        if (res[i][5].equals("Other")) {
//                            rlOtherPdf.setAlpha(1.0f);
//                            rlOtherPdf.setEnabled(true);
                            rlOtherPdf.setVisibility(View.VISIBLE);
                            liDocType.setVisibility(View.VISIBLE);
                            otherPdfUrl = res[i][2];
                            tvDocType.setText(res[i][1]);

                        }

                    }

                }
                break;

            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case OpportunityDetailTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "voidsales", "");
            }
            break;
            case OpportunityDocumentsTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "insStock", "");
            }
            break;
        }
    }

    private void openVatPdf() {
        if (URLUtil.isValidUrl(vatPdfUrl)) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(vatPdfUrl));
                intent.setPackage("com.google.android.apps.docs");
                this.startActivity(intent);

            } catch (Exception e) {
                Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
        }

    }

    private void openTradePdf() {
        if (URLUtil.isValidUrl(tradePdfUrl)) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(tradePdfUrl));
                intent.setPackage("com.google.android.apps.docs");
                this.startActivity(intent);

            } catch (Exception e) {
                Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
        }

    }

    private void openOtherPdf() {
        if (URLUtil.isValidUrl(otherPdfUrl)) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(otherPdfUrl));
                intent.setPackage("com.google.android.apps.docs");
                this.startActivity(intent);

            } catch (Exception e) {
                Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
        }

    }
}