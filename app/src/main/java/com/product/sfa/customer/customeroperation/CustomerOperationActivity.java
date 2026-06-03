package com.product.sfa.customer.customeroperation;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.ManualDownload;
import com.product.sfa.OverRideFragment;
import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.advancepayment.AdvancePaymentHomeActivity;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.arcollection.ArCollectionHomeActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.collection.CollectionActivity;

import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerEndDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartConfirmFragment;

import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.CaptureActivityPortrait;
import com.product.sfa.merchandising.home.MerchandisingHomeActivity;
import com.product.sfa.merchandisingothers.MerchandisingOthersHome;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;


import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;

import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;

import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedSalesReqTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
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
import com.google.zxing.client.android.Intents;
import com.google.zxing.integration.android.IntentIntegrator;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;


public class CustomerOperationActivity extends AppCompact implements CustomerStartListener,
        CustomAlertDialog.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete {
    Button btnAlphabet;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    TextView tvlocaccuracy,tvCustomerCode, tvCustomerName, tv_title, tv_start, tv_exit, tvCollection, tvAr, tvProfile;
    ImageView iv_back, iv_Sync, ivCheckedSales, ivCheckedOrder, ivCheckedInventory, ivCheckedMerchandising, ivCheckedAR, ivCheckAdvancePayment, ivCheckedMerchandisingOthers;
    View albView, customerDetailView,geoLocation;
    CardView cvStart, cvExit, cvSalesJob, cvMerchandising, cvProfile, cvArCollection, cvOrderRequest, cvInventory, cvKPI, cvAdvancePayment,
    cvKPIs;
    String NewIspage;
    RelativeLayout rl_title, rl_on_call_layout, rlBack;
    SwitchCompat sw_on_call;
    String customer_id, customer_code, customer_name, transaction_count, transaction_id, transaction_id_backup, customer_arabic;
    String onCallEnabledAtLeastOnce = "N", mdnId = "";
    
    public ProgressBar progressBar;

    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    private FusedLocationProviderClient client;
    private static CustomerOperationActivity activity;
    public static Boolean isTouched = false;
    private String isCustomerLocNeeded = "", customerGeoCode = "",
            cusStartType = "", customerCode = "", isCustomerScheduled = "", cusFencingRadius = "", custype = "";
    private LogFile logFile;
    String isHold, cust_enforce_cust_selection;
    private final int BARCODE_SCAN_REQUEST_CODE = 101;
    private int Pkey = 0;
    CustomerDataModel cusData;

    CardView cvMerchOthers,cvGeoLocation;
    String pKeyInVanToVan = "0";
    LanguageManager languageManager;

    boolean isDcMAnd = false, isOosMAnd = false, isIaMAnd = false, isIpMAnd = false, isIMAnd = false, isCcMAnd = false,
            isSMAnd = false, isAtMAnd = false, isCaMAnd = false, isDaMAnd = false, isTMAnd = false, isIcMAnd = false;
    boolean isDcDone = false, isOosDone = false, isIaDone = false, isIpDone = false, isIDone = false, isCcDone = false,
            isSDone = false, isAtDone = false, isCaDone = false, isDaDone = false, isTDone = false, isIcDone = false;
    boolean isOosAvail = true, isIaAvail = true, isIpAvail = true, isIAvail = true,
            isSAvail = true, isAtAvail = true, isTAvail = true, isCcAvail = true, isCaAvail = true;

    protected void onCreate(Bundle savedInstanceState) {
        CustomerVisitStatusTableAdapter.init(this);
        RecentOrderDeliveryHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        SuggestedOrderReqTableAdapter.init(this);
        SuggestedSalesReqTableAdapter.init(this);
        ProductLocationMasterAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        NewCollectionDetailTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        InventoryHeaderTableAdapter.init(this);
        ARCollectionHeaderTableAdapter.init(this);
        AdvancePaymentHeaderTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        LocationTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        CustomerTasksTableAdapter.init(this);
        StockTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        CustomerCoolersTableAdapter.init(this);
        CustomerSurveyTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ItemAvilabiltyTableAdapter.init(this);
        ItemPricingTableAdapter.init(this);
        CustomerGenComplaintsTableAdapter.init(this);
        CompetitorActivitiesTableAdapter.init(this);
        CustomerSurveyHeaderTableAdapter.init(this);
        OuOfStockItemPricingHeaderTableAdapter.init(this);
        OutOfStockCaptureImageTableAdapter.init(this);
        CaptureImageMerchandisingTableAdapter.init(this);
        TransactionIDTableAdapter.init(this);
        CustomerCoolerUpdateTableAdapter.init(this);
        InventoryLocationTable.init(this);
        CompletedTaskTableAdapter.init(this);
        BrandTableAdapter.init(this);
        PHPMasterDataTableAdapter.init(this);
        CusMapHeaderTableAdapter.init(this);

        super.onCreate(savedInstanceState);
        activity = this;
        setContentView(R.layout.activity_customer_operation);
        getIntentValues();
        cast();

        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        cust_enforce_cust_selection = cusData.getCus_enforce_customerselection();
        listeners();
        checkLocationPermission();
        setLocationListener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }


    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        super.onResume();

        //initValuesToViews();
        onGoingTransaction_list.clear();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {
            transaction_id_backup = onGoingTransaction_list.get(0).getTransactionID();
            transaction_id = onGoingTransaction_list.get(0).getTransactionID();
        } else {
            transaction_id_backup = "0";
            transaction_id = "0";
        }
        if (!transaction_id.equals("0")) {
            rl_on_call_layout.setVisibility(View.INVISIBLE);
        } else {
          ///  rl_on_call_layout.setVisibility(View.VISIBLE);
        }
        toggleOnCallSwitch(sw_on_call.isChecked());

        setMandatory(CustomerTableAdapter.getSingleCustomerMandatory(customer_id));

        setMerchandiserDoneOrNot();
        setMasterDataAvailable();

        setLocationListener();
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_name = getIntent().getStringExtra("customer_name");
            transaction_count = getIntent().getStringExtra("transaction_count");
            transaction_id = getIntent().getStringExtra("transaction_id");
            transaction_id_backup = getIntent().getStringExtra("transaction_id");
            customer_arabic = getIntent().getStringExtra("customer_arabic");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        customer_code = savedInstanceState.getString("customer_code");
        customer_name = savedInstanceState.getString("customer_name");
        transaction_count = savedInstanceState.getString("transaction_count");
        transaction_id = savedInstanceState.getString("transaction_id");
        transaction_id_backup = savedInstanceState.getString("transaction_id");
        customer_arabic = savedInstanceState.getString("customer_arabic");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("customer_code", customer_code);
        outState.putString("customer_name", customer_name);
        outState.putString("transaction_count", transaction_count);
        outState.putString("transaction_id", transaction_id);
        outState.putString("transaction_id", transaction_id_backup);
        outState.putString("customer_arabic", customer_arabic);

    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rl_title = albView.findViewById(R.id.rl_title);
        rl_on_call_layout = albView.findViewById(R.id.rl_on_call_layout);


        sw_on_call = albView.findViewById(R.id.sw_on_call);
        // rl_on_call_layout.setVisibility(View.VISIBLE);
//        iv_Sync = albView.findViewById(R.id.iv_sync);
        tv_title = albView.findViewById(R.id.tv_activity_title);
        customerDetailView = findViewById(R.id.customer_container);
        geoLocation = findViewById(R.id.geo_container);
        btnAlphabet = customerDetailView.findViewById(R.id.btn_customer_icon);
        tvCustomerCode = customerDetailView.findViewById(R.id.tv_customer_id);
        tvCustomerName = customerDetailView.findViewById(R.id.tv_customer_name);
        cvExit = findViewById(R.id.cv_exit_customer_operation);
        cvStart = findViewById(R.id.cv_start_customer_operation);
        cvOrderRequest = findViewById(R.id.cv_order_request_customer_operations);
        cvSalesJob = findViewById(R.id.cv_sales_job_customer_operation);
        cvProfile = findViewById(R.id.cv_customer_profile_customer_operation);
        cvMerchandising = findViewById(R.id.cv_merchandising_customer_operation);
        cvArCollection = findViewById(R.id.cv_ar_collection_customer_operation);
        tvCollection = findViewById(R.id.tv_order_request);
        //cvInventory = findViewById(R.id.cv_inventory_customer_operation);
        cvKPI = findViewById(R.id.cv_kpis_customer_operation);
        cvAdvancePayment = findViewById(R.id.cv_advance_customer_operation);
        tvAr = findViewById(R.id.tv_ar_collection);
        tv_start = findViewById(R.id.tv_start);
        tv_exit = findViewById(R.id.tv_exit);
        tvProfile = findViewById(R.id.tv_cs_profile);
        ivCheckedSales = findViewById(R.id.iv_sales_job_checked);
        ivCheckedOrder = findViewById(R.id.iv_order_request_checked);
        ivCheckedAR = findViewById(R.id.iv_ar_collection_checked);
        ivCheckedMerchandising = findViewById(R.id.iv_merchandising_checked);
        ivCheckedMerchandisingOthers = findViewById(R.id.iv_merchandising_checked_others);
        // ivCheckedInventory = findViewById(R.id.iv_inventory_checked);
        ivCheckAdvancePayment = findViewById(R.id.iv_advance_checked);
        cvMerchOthers = findViewById(R.id.cv_merchandising_others_customer_operation);
        cvGeoLocation = geoLocation.findViewById(R.id.cv_geo_location);
        tvlocaccuracy = geoLocation.findViewById(R.id.tv_geo_loc_accuracy);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        client = LocationServices.getFusedLocationProviderClient(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_new_customer_operations));
        cvKPIs = findViewById(R.id.cv_kpi_customer_operation);

    }

    private void listeners() {

        rlBack.setOnClickListener(view -> {
            if (onCallEnabledAtLeastOnce.equals("Y")) {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationActivity.this, "customerExit", CustomerOperationActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                    finish();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.ok), "", "", null);
                }

            } else {
                finish();
            }
        });
        sw_on_call.setOnClickListener(v -> {
            toggleOnCallSwitch(sw_on_call.isChecked());

        });

        cvGeoLocation.setOnClickListener(v -> {
            tvlocaccuracy.setText("0.00");
            setLocationListener();

        });

        sw_on_call.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener()
        {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked)
            {
                        toggleOnCallSwitch(sw_on_call.isChecked());
            }
        });
        rlBack.setOnClickListener(v -> {
            if (onCallEnabledAtLeastOnce.equals("Y")) {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationActivity.this, "customerExit", CustomerOperationActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                    finish();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.ok), "", "", null);
                }

            } else {
                finish();
            }
        });

        cvStart.setOnClickListener(view -> {
            ArrayList<StockDataModel> StockList = new ArrayList<>();
            StockList = StockTableAdapter.getStockData();
            if(StockList.size() == 0){
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.There_is_no_stock_available), Toast.LENGTH_SHORT).show();
            }
            registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));
//            if (isCustomerScheduled.equals("N")) {
//                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
//                    if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
//                        new CustomAlertDialog.Builder()
//                                .with(CustomerOperationActivity.this)
//                                .setTitle(getResources().getString(R.string.alert))
//                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
//                                        getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning) +
//                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
//                                .setPositiveButtonText(getResources().getString(R.string.ok))
//                                .setNegativeButtonText(getResources().getString(R.string.cancel))
//                                .isCancelable(true)
//                                .setTag("CusStartEnd")
//                                .setListener(CustomerOperationActivity.this)
//                                .show();
//                    } else {
//                        unScheduledCusStart();
//                    }
//                }
//            } else {
//                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
//                    /// Checking if customer geo code is required
//                    if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
//                        new CustomAlertDialog.Builder()
//                                .with(CustomerOperationActivity.this)
//                                .setTitle(getResources().getString(R.string.alert))
//                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
//                                        getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning) +
//                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
//                                .setPositiveButtonText(getResources().getString(R.string.ok))
//                                .setNegativeButtonText(getResources().getString(R.string.cancel))
//                                .isCancelable(true)
//                                .setTag("CusStartEnd")
//                                .setListener(CustomerOperationActivity.this)
//                                .show();
//                    } else {
//                        switch (cusStartType) {
//                            case "M":
//                                startPopUp();
//                                break;
//                            case "B":
//                                callBarcodeForStartCustomer();
//                                break;
//                            case "G":
//                                compareGeoCodesForVerification();
//                                break;
//                        }
//                        //  startPopUp();
//                    }
//                }
//            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationActivity.this, "customerStart", CustomerOperationActivity.activity);
                dataSynchronizing.callAllOfflineData();
            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            switch (cusStartType) {
                                case "M":
                                    startPopUp();
                                    break;
                                case "B":
                                    callBarcodeForStartCustomer();
                                    break;
                                case "G":
                                    compareGeoCodesForVerification();
                                    break;
                            }
                            //  startPopUp();
                        }
                    }
                }
            }
        });
        cvExit.setOnClickListener(view -> {
            registerReceiver(broadcast_reciever, new IntentFilter("customerExit"));
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                        "", "start", null);
            } else {
               //if (checkMandatory()[0].equals("Y")) {
                    CustomerEndDialogFragment endDayDialog = new CustomerEndDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("customer_name", customer_name);
                    bundle.putString("transaction_id", transaction_id);
                    bundle.putString("customer_arabic", customer_arabic);
                    endDayDialog.setArguments(bundle);
                    endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
               // } else {
               //     showAlertDialog(getResources().getString(R.string.alert), "Complete all mandatory data" + checkMandatory()[1], getResources().getString(R.string.ok),
               //             "", "start", null);
               // }

            }
        });
        cvOrderRequest.setOnClickListener(view -> {
            int cusId = CusMapHeaderTableAdapter.IsItemExits(customer_id);
            if (cusId == 0){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                        "", "start", null);
            }
            else {
                SuggestedOrderReqTableAdapter.deleteSuggestedOrderReqItems();
                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerOperationActivity.this, CollectionActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            }
        });
        cvProfile.setOnClickListener(view -> {
//            if (transaction_id.equals("0")) {
//                showAlertDialog("Alert", "Customer start not done", "Ok",
//                        "", "start");
//            } else {
            Intent intent = new Intent(CustomerOperationActivity.this, CustomerProfileActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            startActivity(intent);

            //  }
        });


//        iv_Sync.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    //DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationsActivity.this,
//                    //        "customerOperation", CustomerOperationsActivity.activity);
//                    //dataSynchronizing.callAllOfflineData();
//                } else {
//                    showAlertDialog("Alert", "No internet connection",
//                            "Ok", "", "");
//                }
//            }
//        });
        cvSalesJob.setOnClickListener(view -> {
            int cusId = CusMapHeaderTableAdapter.IsItemExits(customer_id);
            if (cusId == 0){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                        "", "start", null);
            }
            else {
                SuggestedSalesReqTableAdapter.deleteSuggestedSalesReqItems();
                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerOperationActivity.this, SalesJobHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            }
        });

        cvArCollection.setOnClickListener(view -> {
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                        "", "start", null);
            } else {
                Intent intent = new Intent(CustomerOperationActivity.this, ArCollectionHomeActivity.class);
                //Intent intent = new Intent(CustomerOperationsActivity.this, ArCollectionActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            }

        });
//        cvInventory.setOnClickListener(v -> {
//            Intent intent = new Intent(CustomerOperationActivity.this, CustomerInventoryItemActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("fromPage", "cusOperation");
//            startActivity(intent);
//        });

        cvMerchandising.setOnClickListener(view -> {
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                        "", "start", null);
            } else {
                Intent intent = new Intent(CustomerOperationActivity.this, MerchandisingHomeActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "customerOperation");
                startActivity(intent);
            }

        });

        cvMerchOthers.setOnClickListener(view -> {
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                        "", "start", null);
            } else {
                Intent intent = new Intent(CustomerOperationActivity.this, MerchandisingOthersHome.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "customerOperation");
                startActivity(intent);
            }

        });


        cvKPI.setOnClickListener(view -> {
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                        "", "start", null);
            } else {
                Intent intent = new Intent(CustomerOperationActivity.this, KPICusOpActivity.class);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            }

        });

        cvAdvancePayment.setOnClickListener(view -> {
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                        "", "start", null);
            } else {
                Intent intent = new Intent(CustomerOperationActivity.this, AdvancePaymentHomeActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            }

        });
        cvKPIs.setOnClickListener(view -> {
            Intent intent = new Intent(CustomerOperationActivity.this, KPIsActivity.class);
            startActivity(intent);
            //  }
        });


    }

    private void masterdatanotification(String isPage) {
        NewIspage=isPage;
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.masterDataNotificationPHP)
                    .setTag(Constants.masterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.masterDataNotificationRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .start();
        }
        else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok),"", "",null);
            if (isPage.contains("customerStart")) {
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            switch (cusStartType) {
                                case "M":
                                    startPopUp();
                                    break;
                                case "B":
                                    callBarcodeForStartCustomer();
                                    break;
                                case "G":
                                    compareGeoCodesForVerification();
                                    break;
                            }
                            //  startPopUp();
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                                "", "exit", null);
                      //  rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            }
        }
    }

    private void updateMasterdatanotification(String mdnId, String isPage) {
        NewIspage=isPage;
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.UpdateMasterDataNotificationPHP)
                    .setTag(UpdateMasterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.UpdateMasterDataNotificationRequestKeys)
                    .setValues(new String[]{mdnId, getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok),"", "",null);
            if (isPage.contains("customerStart")) {
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            switch (cusStartType) {
                                case "M":
                                    startPopUp();
                                    break;
                                case "B":
                                    callBarcodeForStartCustomer();
                                    break;
                                case "G":
                                    compareGeoCodesForVerification();
                                    break;
                            }
                            //  startPopUp();
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                                "", "exit", null);
                    //    rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            }
        }
    }

    private void callTransferInHeaderPhp(String isPage) {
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
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", "",null);
        }
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {

            try {
                String action = intent.getAction();
                if (action.equals("customerStart")) {
                    unregisterReceiver(broadcast_reciever);
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp("customerStart");
                    }else{
                           masterdatanotification("customerStart");
                    }

                }
                if (action.equals("customerExit")) {
                    unregisterReceiver(broadcast_reciever);
                    masterdatanotification("customerExit");

                }
            }
            catch(Exception ex)
            {

            }

        }
    };

    private void initValuesToViews() {
        tv_title.setText(getResources().getString(R.string.customer_operations));
        tvCustomerCode.setText(customer_code);
        if (languageManager.getLang().equals("en")) {
            tvCustomerName.setText(customer_name);
        } else if (languageManager.getLang().equals("ar")) {
            tvCustomerName.setText(customer_arabic);
        }
        isHold = CustomerTableAdapter.getSingleCustomerHoldStatus(customer_id);

        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        isCustomerLocNeeded = cusData.getCus_RecaptureGeo();
        cusStartType = cusData.getRcs_SelectionType();
        custype = cusData.getRcs_CusType();
        customerGeoCode = cusData.getCus_GeoCode();
        customerCode = cusData.getCus_Code();
        isCustomerScheduled = cusData.getIsScheduled();
        cusFencingRadius = cusData.getRcs_FencingRadius();
        //isCustomerScheduled = "N";
       // if(!pKeyInVanToVan.equals("1")){
        if (!transaction_id.equals("0")) {

            if (!isHold.equals("") && isHold.equals("Y")) {
                cvStart.setAlpha(0.5f);
                cvOrderRequest.setAlpha(0.5f);
                cvSalesJob.setAlpha(0.5f);
                if (custype.equals("CS")) {
                    cvAdvancePayment.setAlpha(0.5f);
                    cvArCollection.setAlpha(0.5f);
                    cvAdvancePayment.setEnabled(false);
                    cvArCollection.setEnabled(false);
                } else {
                    if(cusData.getIsAR().equals("Y"))
                    {
                        cvArCollection.setAlpha(1.f);
                        cvArCollection.setEnabled(true);
                    }
                    else
                    {
                        cvArCollection.setAlpha(0.5f);
                        cvArCollection.setEnabled(false);
                    }
                    if(cusData.getIsAdvPayment().equals("Y"))
                    {
                        cvAdvancePayment.setAlpha(1.f);
                        cvAdvancePayment.setEnabled(true);
                    }
                    else
                    {
                        cvAdvancePayment.setAlpha(0.5f);
                        cvAdvancePayment.setEnabled(false);
                    }


                }

                if(cusData.getCustCategoryType().equals("NC")){
                    cvOrderRequest.setEnabled(false);
                    cvOrderRequest.setAlpha(0.5f);
                }
                else {
                    if(cusData.getIsSalesOrder().equals("Y"))
                    {
                        cvOrderRequest.setEnabled(true);
                        cvOrderRequest.setAlpha(1.0f);
                    }
                    else
                    {
                        cvOrderRequest.setEnabled(false);
                        cvOrderRequest.setAlpha(0.5f);
                    }

                }


                cvProfile.setAlpha(1.f);
                cvExit.setAlpha(1.f);
//                cvInventory.setAlpha(0.5f);
                cvKPI.setAlpha(0.5f);

                cvOrderRequest.setEnabled(false);
                cvSalesJob.setEnabled(false);


                cvMerchandising.setAlpha(0.5f);
                cvMerchOthers.setAlpha(0.5f);
                cvMerchandising.setEnabled(false);
                cvMerchOthers.setEnabled(false);


                cvProfile.setEnabled(true);
                cvExit.setEnabled(true);
                cvStart.setEnabled(false);
//                cvInventory.setEnabled(false);
                cvKPI.setEnabled(false);

            } else {
                cvStart.setAlpha(0.5f);
                if(cusData.getIsSalesOrder().equals("Y")) {
                    cvOrderRequest.setAlpha(1.f);
                    cvOrderRequest.setEnabled(true);
                }
                else
                {
                    cvOrderRequest.setAlpha(0.5f);
                    cvOrderRequest.setEnabled(false);
                }

                if(cusData.getIsSalesJob().equals("Y")) {
                    cvSalesJob.setAlpha(1.f);
                    cvSalesJob.setEnabled(true);
                }
                else
                {
                    cvSalesJob.setAlpha(0.5f);
                    cvSalesJob.setEnabled(false);
                }

                if(cusData.getIsMerchandising().equals("Y")) {
                    cvMerchandising.setAlpha(1.f);
                    cvMerchOthers.setAlpha(1.f);
                    cvMerchandising.setEnabled(true);
                    cvMerchOthers.setEnabled(true);
                }
                else
                {
                    cvMerchandising.setAlpha(0.5f);
                    cvMerchOthers.setAlpha(0.5f);
                    cvMerchandising.setEnabled(false);
                    cvMerchOthers.setEnabled(false);

                }
                //cvArCollection.setAlpha(1.f);
                cvProfile.setAlpha(1.f);
                cvExit.setAlpha(1.f);
                //   cvInventory.setAlpha(1.f);
                cvKPI.setAlpha(1.f);
                //cvAdvancePayment.setAlpha(1.f);
                cvStart.setEnabled(false);



                //cvArCollection.setEnabled(true);
                cvProfile.setEnabled(true);
                cvExit.setEnabled(true);
//                cvInventory.setEnabled(true);
                cvKPI.setEnabled(true);
                //cvAdvancePayment.setEnabled(true);
                if (custype.equals("CS")) {
                    cvAdvancePayment.setAlpha(0.5f);
                    cvArCollection.setAlpha(0.5f);
                    cvAdvancePayment.setEnabled(false);
                    cvArCollection.setEnabled(false);
                } else {
                    if(cusData.getIsAR().equals("Y"))
                    {
                        cvArCollection.setAlpha(1.f);
                        cvArCollection.setEnabled(true);
                    }
                    else
                    {
                        cvArCollection.setAlpha(0.5f);
                        cvArCollection.setEnabled(false);
                    }
                    if(cusData.getIsAdvPayment().equals("Y"))
                    {
                        cvAdvancePayment.setAlpha(1.f);
                        cvAdvancePayment.setEnabled(true);
                    }
                    else
                    {
                        cvAdvancePayment.setAlpha(0.5f);
                        cvAdvancePayment.setEnabled(false);
                    }

                }


                if(cusData.getCustCategoryType().equals("NC")){
                    cvOrderRequest.setEnabled(false);
                    cvOrderRequest.setAlpha(0.5f);
                }
                else {
                    if(cusData.getIsSalesOrder().equals("Y"))
                    {
                        cvOrderRequest.setEnabled(true);
                        cvOrderRequest.setAlpha(1.0f);
                    }
                    else
                    {
                        cvOrderRequest.setEnabled(false);
                        cvOrderRequest.setAlpha(0.5f);
                    }

                }
            }

//            float invCount = InventoryHeaderTableAdapter.getInventoryCount(transaction_id);
//            if (invCount > 0) {
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//            } else {
//                ivCheckedInventory.setVisibility(View.GONE);
//            }
            float invoiceCount = InvoiceHeaderTableAdapter.getInvoiceCount(transaction_id);
            if (invoiceCount > 0) {
                ivCheckedSales.setVisibility(View.VISIBLE);
            } else {
                ivCheckedSales.setVisibility(View.GONE);
            }
            float arCount = ARCollectionHeaderTableAdapter.getARCount(transaction_id);
            if (arCount > 0) {
                ivCheckedAR.setVisibility(View.VISIBLE);
            } else {
                ivCheckedAR.setVisibility(View.GONE);
            }
            float OrderCount = NewCollectionHeaderTableAdapter.getCollectionCountCusOptn(transaction_id);
            if (OrderCount > 0) {
                ivCheckedOrder.setVisibility(View.VISIBLE);
            } else {
                ivCheckedOrder.setVisibility(View.GONE);
            }
            float advPaymentCount = AdvancePaymentHeaderTableAdapter.getDoneCount(transaction_id);
            if (advPaymentCount > 0) {
                ivCheckAdvancePayment.setVisibility(View.VISIBLE);
            } else {
                ivCheckAdvancePayment.setVisibility(View.GONE);
            }

//            float merchandiserCount = CustomerVisitStatusTableAdapter.CheckIfMerchandisingDoneForCustomer(transaction_id);
//            if (merchandiserCount > 0) {
//                ivCheckedMerchandising.setVisibility(View.VISIBLE);
//            } else {
//                ivCheckedMerchandising.setVisibility(View.GONE);
//            }
//            if (CustomerTableAdapter.getSingleCollectionRoute(customer_id).length() > 0) {
//                if (Integer.parseInt(CustomerTableAdapter.getSingleCollectionRoute(customer_id)) ==
//                        Integer.parseInt(LoginSharedPref.getRouteId())) {
//                    cvOrderRequest.setEnabled(true);
//                    cvOrderRequest.setAlpha(1.f);
//                    // cvCollection.setCardBackgroundColor(getResources().getColor(R.color.white_one));
//                } else {
//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
////                cvCollection.setEnabled(true);
////                cvCollection.setAlpha(1.f);
//                    //cvCollection.setCardBackgroundColor(getResources().getColor(R.color.background));
//                }
//            }
      /*
            if (CustomerTableAdapter.getSingleDeliveryRoute(customer_id).length() > 0) {
                if (Integer.parseInt(CustomerTableAdapter.getSingleDeliveryRoute(customer_id)) ==
                        Integer.parseInt(LoginSharedPref.getRouteId())) {
                    cvDelivery.setEnabled(true);
                    cvDelivery.setAlpha(1.f);
                } else {
                    cvDelivery.setEnabled(false);
                    cvDelivery.setAlpha(0.5f);
                }
            }

            if (CustomerTableAdapter.getSingleReturnRoute(customer_id).length() > 0) {
                if (Integer.parseInt(CustomerTableAdapter.getSingleReturnRoute(customer_id)) ==
                        Integer.parseInt(LoginSharedPref.getRouteId())) {
                    cvPrevious.setEnabled(true);
                    cvPrevious.setAlpha(1.0f);
                    //cvPrevious.setCardBackgroundColor(getResources().getColor(R.color.white_one));
                } else {
                    cvPrevious.setEnabled(false);
                    cvPrevious.setAlpha(0.5f);
                    //cvPrevious.setCardBackgroundColor(getResources().getColor(R.color.background));
                }
            }

            if (CustomerTableAdapter.getSingleArRoute(customer_id).length() > 0) {
                if (Integer.parseInt(CustomerTableAdapter.getSingleArRoute(customer_id)) ==
                        Integer.parseInt(LoginSharedPref.getRouteId())) {
                    cvArCollection.setEnabled(true);
                    cvArCollection.setAlpha(1.0f);
                    //cvArCollection.setCardBackgroundColor(getResources().getColor(R.color.white_one));
                } else {
//                cvArCollection.setEnabled(false);
//                cvArCollection.setAlpha(0.5f);
//                    cvArCollection.setEnabled(false);
//                    cvArCollection.setAlpha(0.5f);
                    cvArCollection.setEnabled(true);
                    cvArCollection.setAlpha(1.0f);
                    //cvArCollection.setCardBackgroundColor(getResources().getColor(R.color.background));
                }
            }

             */

        }
        else {


            cvStart.setAlpha(1.f);
            cvOrderRequest.setAlpha(0.5f);
            cvArCollection.setAlpha(0.5f);
            cvMerchandising.setAlpha(0.5f);
            cvMerchOthers.setAlpha(0.5f);
            cvSalesJob.setAlpha(0.5f);
            cvProfile.setAlpha(1.f);
            //cvProfile.setAlpha(0.5f); // for disabling cvProfile
            cvExit.setAlpha(0.5f);
//            cvInventory.setAlpha(0.5f);
            cvKPI.setAlpha(0.5f);
            cvAdvancePayment.setAlpha(0.5f);
            cvOrderRequest.setEnabled(false);
            cvArCollection.setEnabled(false);
            // cvProfile.setEnabled(false); // for disabling cvProfile
            cvProfile.setEnabled(true);
            cvStart.setEnabled(true);
            cvMerchandising.setEnabled(false);
            cvMerchOthers.setEnabled(false);
            cvSalesJob.setEnabled(false);
            cvExit.setEnabled(false);
//            cvInventory.setEnabled(false);
            cvKPI.setEnabled(false);
            cvAdvancePayment.setEnabled(false);
        }
//        }else{
//            cvStart.setAlpha(0.5f);
//            cvStart.setEnabled(false);
//            cvOrderRequest.setAlpha(0.5f);
//            cvOrderRequest.setEnabled(false);
//            cvSalesJob.setAlpha(0.5f);
//            cvSalesJob.setEnabled(false);
//            cvMerchandising.setAlpha(0.5f);
//            cvMerchOthers.setAlpha(0.5f);
//            cvMerchandising.setEnabled(false);
//            cvMerchOthers.setEnabled(false);
//            cvArCollection.setAlpha(0.5f);
//            cvArCollection.setEnabled(false);
//            cvAdvancePayment.setAlpha(0.5f);
//            cvAdvancePayment.setEnabled(false);
//            cvKPI.setAlpha(0.5f);
//            cvKPI.setEnabled(false);
//            cvExit.setAlpha(0.5f);
//            cvExit.setEnabled(false);
//        }


    }

    private void toggleOnCallSwitch(boolean toggle) {
        String onCallFeatures = "";
        onCallFeatures = CustomerTableAdapter.getSingleCustomerType(customer_id).getRcs_OnCallFeatures();
        if (!(onCallFeatures == null)) {
            if ((toggle) && (onCallFeatures.length() > 1)) {
                //   if ((toggle)) {
                onCallEnabledAtLeastOnce = "Y";
                //    String listValue = "OR-AR";
                //    String[] separated = listValue.split("-");
                String[] separated = onCallFeatures.split("-");
                for (String s : separated) {
                    switch (s) {
                        case "SJ":
                            cvSalesJob.setAlpha(1f);
                            cvSalesJob.setEnabled(true);
                            break;
                        case "OR":
                            cvOrderRequest.setAlpha(1f);
                            cvOrderRequest.setEnabled(true);
                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            if(cusData.getCustCategoryType().equals("NC")){
                                cvOrderRequest.setEnabled(false);
                                cvOrderRequest.setAlpha(0.5f);

                            }
                            else {
//                                cvOrderRequest.setEnabled(true);
//                                cvOrderRequest.setAlpha(1.0f);
                            }
                            break;
                        case "AR":
                            if (custype.equals("CS")) {
                                // cvAdvancePayment.setAlpha(0.5f);
                                cvArCollection.setAlpha(0.5f);
                                //cvAdvancePayment.setEnabled(false);
                                cvArCollection.setEnabled(false);
                            } else {
                                //cvAdvancePayment.setAlpha(1.f);
                                cvArCollection.setAlpha(1.f);
                                //cvAdvancePayment.setEnabled(true);
                                cvArCollection.setEnabled(true);
                            }
                            //cvArCollection.setAlpha(1f);
                            //cvArCollection.setEnabled(true);
                            break;
                        case "AP":
                            //cvAdvancePayment.setAlpha(1f);
                            //cvAdvancePayment.setEnabled(true);
                            if (custype.equals("CS")) {
                                cvAdvancePayment.setAlpha(0.5f);
                                //  cvArCollection.setAlpha(0.5f);
                                cvAdvancePayment.setEnabled(false);
                                // cvArCollection.setEnabled(false);
                            } else {
                                cvAdvancePayment.setAlpha(1.f);
                                //cvArCollection.setAlpha(1.f);
                                cvAdvancePayment.setEnabled(true);
                                //cvArCollection.setEnabled(true);
                            }

                            break;
                        case "IN":
                            //  cvInventory.setAlpha(1f);
                            //  cvInventory.setEnabled(true);
                            break;
                        case "ME":
                            cvMerchandising.setEnabled(true);
                            cvMerchOthers.setEnabled(true);
                            cvMerchandising.setAlpha(1f);
                            cvMerchOthers.setAlpha(1f);
                            break;
                    }
                }
                cvStart.setAlpha(0.5f);
                cvStart.setEnabled(false);
                cvExit.setAlpha(0.5f);
                cvExit.setEnabled(false);
                //transaction_id = customer_id;

                transaction_id = customer_id+DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            } else {
                transaction_id = transaction_id_backup;
                initValuesToViews();
            }
        } else {
            transaction_id = transaction_id_backup;
            initValuesToViews();
        }


    }

    public void manualStart() {
//        ManualStartReasonFragment manualStartReasonFragment = new ManualStartReasonFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("customer_id", customer_id);
//        bundle.putString("customer_name", customer_name);
//        bundle.putString("transaction_count", transaction_count);
//        manualStartReasonFragment.setArguments(bundle);
//        manualStartReasonFragment.show(getSupportFragmentManager(), "ManualStart");
        NoTransactionReasonFragment manualStartFragment = new NoTransactionReasonFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_arabic", customer_arabic);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("message", getResources().getString(R.string.Please_select_a_reason_for_manual_start));
        bundle.putString("reasonType", "M");
        bundle.putString("Type", "MS");
        bundle.putString("isSch", isCustomerScheduled);
        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
    }

    public void unScheduledCusStart() {
//        ManualStartReasonFragment manualStartReasonFragment = new ManualStartReasonFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("customer_id", customer_id);
//        bundle.putString("customer_name", customer_name);
//        bundle.putString("transaction_count", transaction_count);
//        manualStartReasonFragment.setArguments(bundle);
//        manualStartReasonFragment.show(getSupportFragmentManager(), "ManualStart");
        NoTransactionReasonFragment manualStartFragment = new NoTransactionReasonFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_arabic", customer_arabic);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("message", getResources().getString(R.string.This_Customer_is_not_scheduled_Please_select_a_reason_for_start));
        bundle.putString("reasonType", "S");
        bundle.putString("Type", "UP");
        bundle.putString("isSch", isCustomerScheduled);
        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
    }

    public void normalStart() {
        startPopUp();
    }

    public void compareGeoCodesForVerification() {
        setLocationListener();
        if (customerGeoCode.length() == 0) {
            // No Geo Code available

            ManualStartConfirmFragment manualStartConfirmFragment = new ManualStartConfirmFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", customer_id);
            bundle.putString("customer_name", customer_name);
            bundle.putString("radius","");
            bundle.putString("curradius","");
            bundle.putString("customer_arabic", customer_arabic);
            bundle.putString("transaction_count", transaction_count);
            bundle.putString("type", cusStartType);
            manualStartConfirmFragment.setArguments(bundle);
            manualStartConfirmFragment.show(getSupportFragmentManager(), "StartDay");
        } else {
            String[] tempArray = customerGeoCode.split(",");
            double longitude = Double.parseDouble(tempArray[1]);
            double latitude = Double.parseDouble(tempArray[0]);

            setLocationListener();
            Location loc1 = new Location("");
            loc1.setLatitude(latitude);
            loc1.setLongitude(longitude);
            LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            Location loc2 = new Location("");
            loc2.setLatitude(Double.parseDouble(locData.getLatitude()));
            loc2.setLongitude(Double.parseDouble(locData.getLongitude()));
            int threshold = 50;
            if (cusFencingRadius.length() > 0) {
                threshold = Integer.parseInt(cusFencingRadius);
            }
            int DISTANCE_THRESHOLD_IN_METERS = threshold;
            float distanceInMeters = loc1.distanceTo(loc2);
            if (DISTANCE_THRESHOLD_IN_METERS < distanceInMeters) {
                // exceeded the threshold distance from customer
//                showAlertDialog("Alert", "You are too far from the customer location. " +
//                        "Please get closer to customer location.", "Try again", "Manual Start", "geocode");
                ManualStartConfirmFragment manualStartConfirmFragment = new ManualStartConfirmFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("radius", String.valueOf(DISTANCE_THRESHOLD_IN_METERS));
                bundle.putString("curradius", String.valueOf(distanceInMeters));
                bundle.putString("customer_name", customer_name);
                bundle.putString("customer_arabic", customer_arabic);
                bundle.putString("transaction_count", transaction_count);
                bundle.putString("type", cusStartType);
                manualStartConfirmFragment.setArguments(bundle);
                manualStartConfirmFragment.show(getSupportFragmentManager(), "StartDay");

            } else {
                // within the threshold distance from customer geo codes
                //  startPopUp();
                initiateStartCustomer();

            }
        }
    }

    public void callBarcodeForStartCustomer() {
        if (isCustomerLocNeeded.equals("Y")) {
            if (cust_enforce_cust_selection.equals("Y")) {
                new CustomAlertDialog.Builder()
                        .with(CustomerOperationActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                getResources().getString(R.string.if_not_reach_customer_location))
                        .setPositiveButtonText(getResources().getString(R.string.Scan))
                        .setNegativeButtonText(getResources().getString(R.string.Override))
                        .isCancelable(true)
                        .setTag("BarCodeStart")
                        .setListener(CustomerOperationActivity.this)
                        .show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CustomerOperationActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                getResources().getString(R.string.if_not_reach_customer_location))
                        .setPositiveButtonText(getResources().getString(R.string.Scan))
                        .setNegativeButtonText(getResources().getString(R.string.Manual_Start))
                        .isCancelable(true)
                        .setTag("BarCodeStart")
                        .setListener(CustomerOperationActivity.this)
                        .show();
            }
        } else {
            if (cust_enforce_cust_selection.equals("Y")) {

                new CustomAlertDialog.Builder()
                        .with(CustomerOperationActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning))
                        .setPositiveButtonText(getResources().getString(R.string.Scan_Barcode))
                        .setNegativeButtonText(getResources().getString(R.string.Override))
                        .isCancelable(true)
                        .setTag("BarCode")
                        .setListener(CustomerOperationActivity.this)
                        .show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CustomerOperationActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning))
                        .setPositiveButtonText(getResources().getString(R.string.Scan_Barcode))
                        .setNegativeButtonText(getResources().getString(R.string.Manual_Start))
                        .isCancelable(true)
                        .setTag("BarCode")
                        .setListener(CustomerOperationActivity.this)
                        .show();
            }

        }

    }

    public void barcodeStart() {
        IntentIntegrator integrator = new IntentIntegrator(this);
        integrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES);
        integrator.setPrompt("Scanning code");
        integrator.setRequestCode(BARCODE_SCAN_REQUEST_CODE);
        integrator.setCaptureActivity(CaptureActivityPortrait.class);
        integrator.initiateScan();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent intent) {
        super.onActivityResult(requestCode, resultCode, intent);
        if (requestCode == BARCODE_SCAN_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                if (intent != null) {
                    if (!intent.hasExtra(Intents.Scan.RESULT)) {
                        return;
                    }
                    String CodeResult = intent.getStringExtra(Intents.Scan.RESULT);

                    if (CodeResult.length() != 0) {
                        if (CodeResult.replaceAll("[\\n\\t ]", "").equals(customerCode)) {
                            // scan success
                            if (isCustomerScheduled.equals("Y")) {
                                initiateStartCustomer();
                            } else {
                                if (Pkey > 0) {
                                    int count = Integer.parseInt(transaction_count) + 1;
                                    int update = CustomerTableAdapter.updateTransactionCount(customer_id, String.valueOf(count));

                                    if (update > 0) {
                                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                        if (!isHold.equals("") && isHold.equals("Y")) {
                                            cvStart.setAlpha(0.5f);
                                            cvOrderRequest.setAlpha(0.5f);
                                            cvSalesJob.setAlpha(0.5f);
                                            cvMerchandising.setAlpha(0.5f);
                                            cvMerchOthers.setAlpha(0.5f);
                                            //cvArCollection.setAlpha(1.f);
                                            cvProfile.setAlpha(0.5f);
                                            cvExit.setAlpha(1.f);
                                            // cvInventory.setAlpha(0.5f);
                                            cvKPI.setAlpha(0.5f);
                                            //cvAdvancePayment.setAlpha(1.f);
                                            cvOrderRequest.setEnabled(false);
                                            cvSalesJob.setEnabled(false);
                                            cvMerchandising.setEnabled(false);
                                            cvMerchOthers.setEnabled(false);
                                            //cvArCollection.setEnabled(true);
                                            cvProfile.setEnabled(false);
                                            cvExit.setEnabled(true);
                                            //  cvInventory.setEnabled(false);
                                            cvKPI.setEnabled(false);
                                            //cvAdvancePayment.setEnabled(true);
                                            if (custype.equals("CS")) {
                                                cvAdvancePayment.setAlpha(0.5f);
                                                cvArCollection.setAlpha(0.5f);
                                                cvAdvancePayment.setEnabled(false);
                                                cvArCollection.setEnabled(false);
                                            } else {

                                                if(cusData.getIsAdvPayment().equals("Y")) {
                                                    cvAdvancePayment.setAlpha(1.f);
                                                    cvAdvancePayment.setEnabled(true);
                                                }
                                                else
                                                {
                                                    cvAdvancePayment.setAlpha(0.5f);
                                                    cvAdvancePayment.setEnabled(false);
                                                }
                                                if(cusData.getIsAR().equals("Y")) {
                                                    cvArCollection.setAlpha(1.f);
                                                    cvArCollection.setEnabled(true);
                                                }
                                                else
                                                {
                                                    cvArCollection.setAlpha(0.5f);
                                                    cvArCollection.setEnabled(false);
                                                }
                                            }

                                            if(cusData.getCustCategoryType().equals("NC")){
                                                cvOrderRequest.setEnabled(false);
                                                cvOrderRequest.setAlpha(0.5f);
                                            }
                                            else {
                                                if(cusData.getIsSalesOrder().equals("Y")) {
                                                    cvOrderRequest.setEnabled(true);
                                                    cvOrderRequest.setAlpha(1.0f);
                                                }
                                                else
                                                {
                                                    cvOrderRequest.setEnabled(false);
                                                    cvOrderRequest.setAlpha(0.5f);
                                                }
                                            }
                                        } else {
                                            cvStart.setAlpha(0.5f);


                                            if(cusData.getIsSalesOrder().equals("Y")) {
                                                cvOrderRequest.setEnabled(true);
                                                cvOrderRequest.setAlpha(1.0f);
                                            }
                                            else
                                            {
                                                cvOrderRequest.setEnabled(false);
                                                cvOrderRequest.setAlpha(0.5f);
                                            }

                                            //cvArCollection.setAlpha(1.f);
                                            cvProfile.setAlpha(1.f);
                                            cvExit.setAlpha(1.f);
                                            //  cvInventory.setAlpha(1.f);
                                            cvKPI.setAlpha(1.f);
                                            //cvAdvancePayment.setAlpha(1.f);


                                            if(cusData.getIsSalesJob().equals("Y")) {
                                                cvSalesJob.setAlpha(1.f);
                                                cvSalesJob.setEnabled(true);
                                            }
                                            else
                                            {
                                                cvSalesJob.setAlpha(0.5f);
                                                cvSalesJob.setEnabled(false);
                                            }

                                            if(cusData.getIsMerchandising().equals("Y")) {
                                                cvMerchandising.setEnabled(true);
                                                cvMerchOthers.setEnabled(true);
                                                cvMerchandising.setAlpha(1.f);
                                                cvMerchOthers.setAlpha(1.f);
                                            }
                                            else{
                                                cvMerchandising.setEnabled(false);
                                                cvMerchOthers.setEnabled(false);
                                                cvMerchandising.setAlpha(0.5f);
                                                cvMerchOthers.setAlpha(0.5f);
                                            }



                                            //cvArCollection.setEnabled(true);
                                            cvProfile.setEnabled(true);
                                            cvExit.setEnabled(true);
                                            //  cvInventory.setEnabled(true);
                                            cvKPI.setEnabled(true);
                                            //cvAdvancePayment.setEnabled(true);
                                            if (custype.equals("CS")) {
                                                cvAdvancePayment.setAlpha(0.5f);
                                                cvArCollection.setAlpha(0.5f);
                                                cvAdvancePayment.setEnabled(false);
                                                cvArCollection.setEnabled(false);
                                            } else {
                                                if(cusData.getIsAdvPayment().equals("Y")) {
                                                    cvAdvancePayment.setAlpha(1.f);
                                                    cvAdvancePayment.setEnabled(true);
                                                }
                                                else
                                                {
                                                    cvAdvancePayment.setAlpha(0.5f);
                                                    cvAdvancePayment.setEnabled(false);
                                                }
                                                if(cusData.getIsAR().equals("Y")) {
                                                    cvArCollection.setAlpha(1.f);
                                                    cvArCollection.setEnabled(true);
                                                }
                                                else
                                                {
                                                    cvArCollection.setAlpha(0.5f);
                                                    cvArCollection.setEnabled(false);
                                                }
                                            }

                                            if(cusData.getCustCategoryType().equals("NC")){
                                                cvOrderRequest.setEnabled(false);
                                                cvOrderRequest.setAlpha(0.5f);
                                            }
                                            else {
                                                if(cusData.getIsSalesOrder().equals("Y")) {
                                                    cvOrderRequest.setEnabled(true);
                                                    cvOrderRequest.setAlpha(1.0f);
                                                }
                                                else
                                                {
                                                    cvOrderRequest.setEnabled(false);
                                                    cvOrderRequest.setAlpha(0.5f);
                                                }
                                            }
                                        }

                                        showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
                                                "", "start", null);
                                    }
                                    if (logFile != null) {
                                        logFile.generateHeadLineLog("Customer start");
                                        logFile.generateKeyValueLog("CustomerID", customer_id);
                                        logFile.generateKeyValueLog("CustomerName", customer_name);
                                        logFile.generateKeyValueLog("customer_arabic", customer_arabic);
                                        logFile.generateKeyValueLog("TransactionId", transaction_id);
                                        logFile.generateKeyValueLog("Total transaction", String.valueOf(count));
                                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                        logFile.generateKeyValueLog("Status", "success");

                                    }

                                }
                            }
                            // startPopUp();
                            // startCustomerDialog.dismiss();

                        } else {
                            /// Scan failed
                            ManualStartConfirmFragment manualStartConfirmFragment = new ManualStartConfirmFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("customer_name", customer_name);
                            bundle.putString("radius","");
                            bundle.putString("curradius", "");
                            bundle.putString("customer_arabic", customer_arabic);
                            bundle.putString("transaction_count", transaction_count);
                            bundle.putString("type", cusStartType);
                            manualStartConfirmFragment.setArguments(bundle);
                            manualStartConfirmFragment.show(getSupportFragmentManager(), "StartDay");
                        }

                    }
                }
            } else if (resultCode == RESULT_CANCELED) {
                // Handle cancel
            }
        }
    }


    private void startPopUp() {
        CustomerStartDialogFragment startDayDialog = new CustomerStartDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_arabic", customer_arabic);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("cusStartType", cusStartType);
        startDayDialog.setArguments(bundle);
        startDayDialog.show(getSupportFragmentManager(), "StartDay");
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

    private void initiateStartCustomer() {
        int Tcount = Integer.parseInt(transaction_count) + 1;
        String transactionId = customer_id +
                DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMYYYY) + Tcount;

        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        transaction_id = transactionId;
        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
        model.setTransactionID(transactionId);
        model.setCusID(customer_id);
        model.setStartGeoCode(geoData.getLatLong());
        model.setGeo_loc_accuracy(geoData.getLocacuracy());
        model.setStartGeoCodeName(geoData.getAddress());
        model.setCusStartType(cusStartType);
        if (geoData.getLatLong().length() > 0 && customerGeoCode.length() == 0 && isCustomerLocNeeded.equals("Y")) {
            CustomerTableAdapter.updateGeoCode(customer_id, geoData.getLatLong(), geoData.getAddress());
            customToastCall(getResources().getString(R.string.Customer_GeoCode_Updated), false, 2);
        }

        model.setCus_start_reason_id("");
        model.setCus_unsch_start(isCustomerScheduled);
        model.setMan_start_res_id("");

        model.setSel_override_pass("");
        model.setSel_override_key("");
        model.setOverride_sel_type(cusStartType);
        model.setIsoutsidefence("N");
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setMode(Variables.ONLINE);
        } else {
            model.setMode(Variables.OFFLINE);
        }
        int Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);

//        tvlocaccuracy.setText(model.getGeo_loc_accuracy());
        if (Pkey > 0) {
            int count = Integer.parseInt(transaction_count) + 1;
            int update = CustomerTableAdapter.updateTransactionCount(customer_id, String.valueOf(count));

            if (update > 0) {
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (!isHold.equals("") && isHold.equals("Y")) {
                    cvStart.setAlpha(0.5f);
                    cvOrderRequest.setAlpha(0.5f);
                    cvSalesJob.setAlpha(0.5f);
                    cvMerchandising.setAlpha(0.5f);
                    cvMerchOthers.setAlpha(0.5f);
                    //cvArCollection.setAlpha(1.f);
                    cvProfile.setAlpha(0.5f);
                    cvExit.setAlpha(1.f);
                    //  cvInventory.setAlpha(0.5f);
                    cvKPI.setAlpha(0.5f);
                    //cvAdvancePayment.setAlpha(1.f);
                    cvOrderRequest.setEnabled(false);
                    cvSalesJob.setEnabled(false);
                    cvMerchandising.setEnabled(false);
                    cvMerchOthers.setEnabled(false);
                    //cvArCollection.setEnabled(true);
                    cvProfile.setEnabled(false);
                    cvExit.setEnabled(true);
                    // cvInventory.setEnabled(false);
                    cvKPI.setEnabled(false);
                    //cvAdvancePayment.setEnabled(true);
                    if (custype.equals("CS")) {
                        cvAdvancePayment.setAlpha(0.5f);
                        cvArCollection.setAlpha(0.5f);
                        cvAdvancePayment.setEnabled(false);
                        cvArCollection.setEnabled(false);
                    } else {
                        if(cusData.getIsAdvPayment().equals("Y")) {
                            cvAdvancePayment.setAlpha(1.f);
                            cvAdvancePayment.setEnabled(true);
                        }
                        else
                        {
                            cvAdvancePayment.setAlpha(0.5f);
                            cvAdvancePayment.setEnabled(false);
                        }
                        if(cusData.getIsAR().equals("Y")) {
                            cvArCollection.setAlpha(1.f);
                            cvArCollection.setEnabled(true);
                        }
                        else
                        {
                            cvArCollection.setAlpha(0.5f);
                            cvArCollection.setEnabled(false);
                        }
                    }

                    if(cusData.getCustCategoryType().equals("NC")){
                        cvOrderRequest.setEnabled(false);
                        cvOrderRequest.setAlpha(0.5f);
                    }
                    else {
                        if(cusData.getIsSalesOrder().equals("Y")) {
                            cvOrderRequest.setEnabled(true);
                            cvOrderRequest.setAlpha(1.0f);
                        }
                        else
                        {
                            cvOrderRequest.setEnabled(false);
                            cvOrderRequest.setAlpha(0.5f);
                        }
                    }
                } else {
                    cvStart.setAlpha(0.5f);
                    cvOrderRequest.setAlpha(1.f);

                    cvMerchandising.setAlpha(1.f);
                    cvMerchOthers.setAlpha(1.f);
                    //cvArCollection.setAlpha(1.f);
                    cvProfile.setAlpha(1.f);
                    cvExit.setAlpha(1.f);
                    //cvInventory.setAlpha(1.f);
                    cvKPI.setAlpha(1.f);
                    //cvAdvancePayment.setAlpha(1.f);
                    cvOrderRequest.setEnabled(true);
                    if(cusData.getIsSalesJob().equals("Y")) {
                        cvSalesJob.setAlpha(1.f);
                        cvSalesJob.setEnabled(true);
                    }
                    else
                    {
                        cvSalesJob.setAlpha(0.5f);
                        cvSalesJob.setEnabled(false);
                    }
                    if(cusData.getIsMerchandising().equals("Y")) {
                        cvMerchandising.setEnabled(true);
                        cvMerchOthers.setEnabled(true);
                        cvMerchandising.setAlpha(1.f);
                        cvMerchOthers.setAlpha(1.f);
                    }
                    else{
                        cvMerchandising.setEnabled(false);
                        cvMerchOthers.setEnabled(false);
                        cvMerchandising.setAlpha(0.5f);
                        cvMerchOthers.setAlpha(0.5f);
                    }
                    // cvArCollection.setEnabled(true);
                    cvProfile.setEnabled(true);
                    cvExit.setEnabled(true);
                    //cvInventory.setEnabled(true);
                    cvKPI.setEnabled(true);
                    // cvAdvancePayment.setEnabled(true);
                    if (custype.equals("CS")) {
                        cvAdvancePayment.setAlpha(0.5f);
                        cvArCollection.setAlpha(0.5f);
                        cvAdvancePayment.setEnabled(false);
                        cvArCollection.setEnabled(false);
                    } else {
                        if(cusData.getIsAdvPayment().equals("Y")) {
                            cvAdvancePayment.setAlpha(1.f);
                            cvAdvancePayment.setEnabled(true);
                        }
                        else
                        {
                            cvAdvancePayment.setAlpha(0.5f);
                            cvAdvancePayment.setEnabled(false);
                        }
                        if(cusData.getIsAR().equals("Y")) {
                            cvArCollection.setAlpha(1.f);
                            cvArCollection.setEnabled(true);
                        }
                        else
                        {
                            cvArCollection.setAlpha(0.5f);
                            cvArCollection.setEnabled(false);
                        }
                    }

                    if(cusData.getCustCategoryType().equals("NC")){
                        cvOrderRequest.setEnabled(false);
                        cvOrderRequest.setAlpha(0.5f);
                    }
                    else {
                        if(cusData.getIsSalesOrder().equals("Y")) {
                            cvOrderRequest.setEnabled(true);
                            cvOrderRequest.setAlpha(1.0f);
                        }
                        else
                        {
                            cvOrderRequest.setEnabled(false);
                            cvOrderRequest.setAlpha(0.5f);
                        }
                    }
                }
                RecentOrderDeliveryHeaderTableAdapter.updateOpentoNotDelivered(customer_id);
                showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
                        "", "start", null);
            }
            if (logFile != null) {
                logFile.generateHeadLineLog("Customer start");
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("CustomerName", customer_name);
                logFile.generateKeyValueLog("customer_arabic", customer_arabic);
                logFile.generateKeyValueLog("TransactionId", transactionId);
                logFile.generateKeyValueLog("Total transaction", String.valueOf(count));
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

            }

        }


    }

    @Override
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel,String key,String pass,ArrayList<ReasonModel> reasonModel2) {
      //  rl_on_call_layout.setVisibility(View.INVISIBLE);
        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        transaction_id = transaction_Id;
        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
        model.setTransactionID(transaction_Id);
        model.setCusID(cus_id);
        model.setStartGeoCode(geoData.getLatLong());
        model.setStartGeoCodeName(geoData.getAddress());
        model.setGeo_loc_accuracy(geoData.getLocacuracy());
        //model.setCusStartType(cusStartType);
        model.setCusStartType(startType);
        model.setOverride_sel_type(cusStartType);
        if(cusStartType.equals("G"))
        {
            model.setIsoutsidefence("Y");
        }
        else
        {
            model.setIsoutsidefence("N");
        }
        model.setSel_override_key(key);
        model.setSel_override_pass(pass);
        if (geoData.getLatLong().length() > 0 && customerGeoCode.length() == 0 && isCustomerLocNeeded.equals("Y")) {
            CustomerTableAdapter.updateGeoCode(customer_id, geoData.getLatLong(), geoData.getAddress());
            customToastCall("Customer GeoCode updated", false, 2);
        }


        /// isCustomerScheduled if the customer is Scheduled or not
        if (isCustomerScheduled.equals("N")) {
            if (reasonModel.size() > 0) {
                model.setCus_start_reason_id(reasonModel.get(0).getId());
            } else {
                model.setCus_start_reason_id("");
            }
            model.setCus_unsch_start("Y");
        } else {
            model.setCus_start_reason_id("");
            model.setCus_unsch_start("N");

        }
        // If the user starts with the start type in the cus master then should be redirected to else part,
        // if the user prefers to manual start, instead of start type mentioned master then if part
        if (startType.equals("M")) {
            if (reasonModel.size() > 0) {
                model.setMan_start_res_id(reasonModel.get(0).getId());
            } else {
                model.setMan_start_res_id("");
            }
        } else {
            model.setMan_start_res_id("");
        }


        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setMode(Variables.ONLINE);
        } else {
            model.setMode(Variables.OFFLINE);
        }
        Loggable.d("PkeyForNonSchStart", StartEndDayProcessSharedPref.getPkeyForNonSchStart());
        Loggable.d("isCustomerScheduled", isCustomerScheduled);
        Loggable.d("Pkey", "" + Pkey);

        if (Pkey == 0 && StartEndDayProcessSharedPref.getPkeyForNonSchStart().length() == 0 && isCustomerScheduled.equals("N")) {
            Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);

           // tvlocaccuracy.setText(model.getGeo_loc_accuracy());

            if (isCustomerScheduled.equals("N")) {
                StartEndDayProcessSharedPref.setPkeyForNonSchStart(String.valueOf(Pkey));
            }
            switch (cusStartType) {
                case "M":
                    startPopUp();
                    break;
                case "B":
                    callBarcodeForStartCustomer();
                    break;
                case "G":
                    compareGeoCodesForVerification();
                    break;
            }
        } else if (Pkey > 0 && StartEndDayProcessSharedPref.getPkeyForNonSchStart().length() > 0 && isCustomerScheduled.equals("N")) {
            String reasonID = "";
            if (model.getCus_start_reason_id().isEmpty() || model.getCus_start_reason_id().length() == 0) {
                reasonID = "";
            }
            CustomerVisitStatusTableAdapter.updateStartReason(reasonID, transaction_Id);

            if (Pkey > 0) {
                int count = Integer.parseInt(transaction_count) + 1;
                int update = CustomerTableAdapter.updateTransactionCount(cus_id, String.valueOf(count));
//                if (startType.equals("M")) {
//                    for (int i = 0; i < reasonModel.size(); i++) {
//                        ManualStartModel data = new ManualStartModel();
//                        data.setStartID(String.valueOf(Pkey));
//                        data.setTransactionID(transaction_Id);
//                        data.setUserID(LoginSharedPref.getUsrId());
//                        data.setReasonID(reasonModel.get(i).getId());
//                        data.setCusID(customer_id);
//                        long reasonTableRow = ManualStartTableAdapter.insertManualStartReasonData(data);
//                        Loggable.d("ManualStartTable Row Written: " + reasonTableRow + ", i:" + i);
//                    }
//                } else if (startType.equals("S")) {
//
//                }
//            } catch (Exception e) {
//                Loggable.d("ExpCatchCusOp", "" + e.getLocalizedMessage() + "::::" + e.getMessage());
//            }
                if (update > 0) {
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (!isHold.equals("") && isHold.equals("Y")) {
                        cvStart.setAlpha(0.5f);
                        cvOrderRequest.setAlpha(0.5f);
                        cvSalesJob.setAlpha(0.5f);
                        cvMerchandising.setAlpha(0.5f);
                        cvMerchOthers.setAlpha(0.5f);
                        //cvArCollection.setAlpha(1.f);
                        cvProfile.setAlpha(0.5f);
                        cvExit.setAlpha(1.f);
                        //cvInventory.setAlpha(0.5f);
                        cvKPI.setAlpha(0.5f);
                        //cvAdvancePayment.setAlpha(1.f);
                        cvOrderRequest.setEnabled(false);
                        cvSalesJob.setEnabled(false);
                        cvMerchandising.setEnabled(false);
                        cvMerchOthers.setEnabled(false);
                        // cvArCollection.setEnabled(true);
                        cvProfile.setEnabled(false);
                        cvExit.setEnabled(true);
                        // cvInventory.setEnabled(false);
                        cvKPI.setEnabled(false);
                        //cvAdvancePayment.setEnabled(true);
                        if (custype.equals("CS")) {
                            cvAdvancePayment.setAlpha(0.5f);
                            cvArCollection.setAlpha(0.5f);
                            cvAdvancePayment.setEnabled(false);
                            cvArCollection.setEnabled(false);
                        } else {
                            if(cusData.getIsAdvPayment().equals("Y")) {
                                cvAdvancePayment.setAlpha(1.f);
                                cvAdvancePayment.setEnabled(true);
                            }
                            else
                            {
                                cvAdvancePayment.setAlpha(0.5f);
                                cvAdvancePayment.setEnabled(false);
                            }
                            if(cusData.getIsAR().equals("Y")) {
                                cvArCollection.setAlpha(1.f);
                                cvArCollection.setEnabled(true);
                            }
                            else
                            {
                                cvArCollection.setAlpha(0.5f);
                                cvArCollection.setEnabled(false);
                            }
                        }

                        if(cusData.getCustCategoryType().equals("NC")){
                            cvOrderRequest.setEnabled(false);
                            cvOrderRequest.setAlpha(0.5f);
                        }
                        else {
                            if(cusData.getIsSalesOrder().equals("Y")) {
                                cvOrderRequest.setEnabled(true);
                                cvOrderRequest.setAlpha(1.0f);
                            }
                            else
                            {
                                cvOrderRequest.setEnabled(false);
                                cvOrderRequest.setAlpha(0.5f);
                            }
                        }
                    } else {
                        cvStart.setAlpha(0.5f);
                        cvOrderRequest.setAlpha(1.f);

                        //cvArCollection.setAlpha(1.f);
                        cvProfile.setAlpha(1.f);
                        cvExit.setAlpha(1.f);
                        //cvInventory.setAlpha(1.f);
                        cvKPI.setAlpha(1.f);
                        //cvAdvancePayment.setAlpha(1.f);
                        cvOrderRequest.setEnabled(true);
                        if(cusData.getIsSalesJob().equals("Y")) {
                            cvSalesJob.setAlpha(1.f);
                            cvSalesJob.setEnabled(true);
                        }
                        else
                        {
                            cvSalesJob.setAlpha(0.5f);
                            cvSalesJob.setEnabled(false);
                        }
                        if(cusData.getIsMerchandising().equals("Y")) {
                            cvMerchandising.setEnabled(true);
                            cvMerchOthers.setEnabled(true);
                            cvMerchandising.setAlpha(1.f);
                            cvMerchOthers.setAlpha(1.f);
                        }
                        else{
                            cvMerchandising.setEnabled(false);
                            cvMerchOthers.setEnabled(false);
                            cvMerchandising.setAlpha(0.5f);
                            cvMerchOthers.setAlpha(0.5f);
                        }
                        //cvArCollection.setEnabled(true);
                        cvProfile.setEnabled(true);
                        cvExit.setEnabled(true);
                        // cvInventory.setEnabled(true);
                        cvKPI.setEnabled(true);
                        //cvAdvancePayment.setEnabled(true);
                        if (custype.equals("CS")) {
                            cvAdvancePayment.setAlpha(0.5f);
                            cvArCollection.setAlpha(0.5f);
                            cvAdvancePayment.setEnabled(false);
                            cvArCollection.setEnabled(false);
                        } else {
                            if(cusData.getIsAdvPayment().equals("Y")) {
                                cvAdvancePayment.setAlpha(1.f);
                                cvAdvancePayment.setEnabled(true);
                            }
                            else
                            {
                                cvAdvancePayment.setAlpha(0.5f);
                                cvAdvancePayment.setEnabled(false);
                            }
                            if(cusData.getIsAR().equals("Y")) {
                                cvArCollection.setAlpha(1.f);
                                cvArCollection.setEnabled(true);
                            }
                            else
                            {
                                cvArCollection.setAlpha(0.5f);
                                cvArCollection.setEnabled(false);
                            }
                        }

                        if(cusData.getCustCategoryType().equals("NC")){
                            cvOrderRequest.setEnabled(false);
                            cvOrderRequest.setAlpha(0.5f);
                        }
                        else {
                            if(cusData.getIsSalesOrder().equals("Y")) {
                                cvOrderRequest.setEnabled(true);
                                cvOrderRequest.setAlpha(1.0f);
                            }
                            else
                            {
                                cvOrderRequest.setEnabled(false);
                                cvOrderRequest.setAlpha(0.5f);
                            }
                        }
                    }


//                if (CustomerTableAdapter.getSingleCollectionRoute(customer_id).length() > 0) {
//                    if (Integer.parseInt(CustomerTableAdapter.getSingleCollectionRoute(customer_id)) ==
//                            Integer.parseInt(LoginSharedPref.getRouteId())) {
//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.f);
//                    } else {
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
//                    }
//                }
               /*
                if (CustomerTableAdapter.getSingleDeliveryRoute(customer_id).length() > 0) {
                    if (Integer.parseInt(CustomerTableAdapter.getSingleDeliveryRoute(customer_id)) ==
                            Integer.parseInt(LoginSharedPref.getRouteId())) {
                        cvDelivery.setEnabled(true);
                        cvDelivery.setAlpha(1.f);
                    } else {
                        cvDelivery.setEnabled(false);
                        cvDelivery.setAlpha(0.5f);
                    }
                }

                if (CustomerTableAdapter.getSingleReturnRoute(customer_id).length() > 0) {
                    if (Integer.parseInt(CustomerTableAdapter.getSingleReturnRoute(customer_id)) ==
                            Integer.parseInt(LoginSharedPref.getRouteId())) {
                        cvPrevious.setEnabled(true);
                        cvPrevious.setAlpha(1.0f);
                    } else {
                        cvPrevious.setEnabled(false);
                        cvPrevious.setAlpha(0.5f);
                    }
                }

                if (CustomerTableAdapter.getSingleArRoute(customer_id).length() > 0) {
                    if (Integer.parseInt(CustomerTableAdapter.getSingleArRoute(customer_id)) ==
                            Integer.parseInt(LoginSharedPref.getRouteId())) {
                        cvArCollection.setEnabled(true);
                        cvArCollection.setAlpha(1.0f);
                    } else {
                        cvArCollection.setEnabled(false);
                        cvArCollection.setAlpha(0.5f);
                    }
                }

                 */
                    RecentOrderDeliveryHeaderTableAdapter.updateOpentoNotDelivered(customer_id);
                    showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
                            "", "start", null);
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog("Customer start");
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("CustomerName", customer_name);
                    logFile.generateKeyValueLog("customer_arabic", customer_arabic);
                    logFile.generateKeyValueLog("TransactionId", transaction_Id);
                    logFile.generateKeyValueLog("Total transaction", String.valueOf(count));
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                }

            }

        } else {
            Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);

        //    tvlocaccuracy.setText(model.getGeo_loc_accuracy());
            if (isCustomerScheduled.equals("N")) {
                StartEndDayProcessSharedPref.setPkeyForNonSchStart(String.valueOf(Pkey));
            }
            if (Pkey > 0) {
                int count = Integer.parseInt(transaction_count) + 1;
                int update = CustomerTableAdapter.updateTransactionCount(cus_id, String.valueOf(count));
//                if (startType.equals("M")) {
//                    for (int i = 0; i < reasonModel.size(); i++) {
//                        ManualStartModel data = new ManualStartModel();
//                        data.setStartID(String.valueOf(Pkey));
//                        data.setTransactionID(transaction_Id);
//                        data.setUserID(LoginSharedPref.getUsrId());
//                        data.setReasonID(reasonModel.get(i).getId());
//                        data.setCusID(customer_id);
//                        long reasonTableRow = ManualStartTableAdapter.insertManualStartReasonData(data);
//                        Loggable.d("ManualStartTable Row Written: " + reasonTableRow + ", i:" + i);
//                    }
//                } else if (startType.equals("S")) {
//
//                }
//            } catch (Exception e) {
//                Loggable.d("ExpCatchCusOp", "" + e.getLocalizedMessage() + "::::" + e.getMessage());
//            }
                if (update > 0) {
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (!isHold.equals("") && isHold.equals("Y")) {
                        cvStart.setAlpha(0.5f);
                        cvOrderRequest.setAlpha(0.5f);
                        cvSalesJob.setAlpha(0.5f);
                        cvMerchandising.setAlpha(0.5f);
                        cvMerchOthers.setAlpha(0.5f);
                        // cvArCollection.setAlpha(1.f);
                        cvProfile.setAlpha(0.5f);
                        cvExit.setAlpha(1.f);
                        // cvInventory.setAlpha(0.5f);
                        cvKPI.setAlpha(0.5f);
                        //cvAdvancePayment.setAlpha(1.f);
                        cvOrderRequest.setEnabled(false);
                        cvSalesJob.setEnabled(false);
                        cvMerchandising.setEnabled(false);
                        cvMerchOthers.setEnabled(false);
                        //cvArCollection.setEnabled(true);
                        cvProfile.setEnabled(false);
                        cvExit.setEnabled(true);
                        // cvInventory.setEnabled(false);
                        cvKPI.setEnabled(false);
                        //cvAdvancePayment.setEnabled(true);
                        if (custype.equals("CS")) {
                            cvAdvancePayment.setAlpha(0.5f);
                            cvArCollection.setAlpha(0.5f);
                            cvAdvancePayment.setEnabled(false);
                            cvArCollection.setEnabled(false);
                        } else {
                            if(cusData.getIsAdvPayment().equals("Y")) {
                                cvAdvancePayment.setAlpha(1.f);
                                cvAdvancePayment.setEnabled(true);
                            }
                            else
                            {
                                cvAdvancePayment.setAlpha(0.5f);
                                cvAdvancePayment.setEnabled(false);
                            }
                            if(cusData.getIsAR().equals("Y")) {
                                cvArCollection.setAlpha(1.f);
                                cvArCollection.setEnabled(true);
                            }
                            else
                            {
                                cvArCollection.setAlpha(0.5f);
                                cvArCollection.setEnabled(false);
                            }
                        }

                        if(cusData.getCustCategoryType().equals("NC")){
                            cvOrderRequest.setEnabled(false);
                            cvOrderRequest.setAlpha(0.5f);
                        }
                        else {
                            if(cusData.getIsSalesOrder().equals("Y")) {
                                cvOrderRequest.setEnabled(true);
                                cvOrderRequest.setAlpha(1.0f);
                            }
                            else
                            {
                                cvOrderRequest.setEnabled(false);
                                cvOrderRequest.setAlpha(0.5f);
                            }
                        }
                    } else {
                        cvStart.setAlpha(0.5f);
                        cvOrderRequest.setAlpha(1.f);

                        //cvArCollection.setAlpha(1.f);
                        cvProfile.setAlpha(1.f);
                        cvExit.setAlpha(1.f);
//                        cvInventory.setAlpha(1.f);
                        cvKPI.setAlpha(1.f);
                        //cvAdvancePayment.setAlpha(1.f);
                        cvOrderRequest.setEnabled(true);
                        if(cusData.getIsSalesJob().equals("Y")) {
                            cvSalesJob.setAlpha(1.f);
                            cvSalesJob.setEnabled(true);
                        }
                        else
                        {
                            cvSalesJob.setAlpha(0.5f);
                            cvSalesJob.setEnabled(false);
                        }
                        if(cusData.getIsMerchandising().equals("Y")) {
                            cvMerchandising.setEnabled(true);
                            cvMerchOthers.setEnabled(true);
                            cvMerchandising.setAlpha(1.f);
                            cvMerchOthers.setAlpha(1.f);
                        }
                        else{
                            cvMerchandising.setEnabled(false);
                            cvMerchOthers.setEnabled(false);
                            cvMerchandising.setAlpha(0.5f);
                            cvMerchOthers.setAlpha(0.5f);
                        }
                        //cvArCollection.setEnabled(true);
                        cvProfile.setEnabled(true);
                        cvExit.setEnabled(true);
//                        cvInventory.setEnabled(true);
                        cvKPI.setEnabled(true);
                        //cvAdvancePayment.setEnabled(true);
                        if (custype.equals("CS")) {
                            cvAdvancePayment.setAlpha(0.5f);
                            cvArCollection.setAlpha(0.5f);
                            cvAdvancePayment.setEnabled(false);
                            cvArCollection.setEnabled(false);
                        } else {
                            if(cusData.getIsAdvPayment().equals("Y")) {
                                cvAdvancePayment.setAlpha(1.f);
                                cvAdvancePayment.setEnabled(true);
                            }
                            else
                            {
                                cvAdvancePayment.setAlpha(0.5f);
                                cvAdvancePayment.setEnabled(false);
                            }
                            if(cusData.getIsAR().equals("Y")) {
                                cvArCollection.setAlpha(1.f);
                                cvArCollection.setEnabled(true);
                            }
                            else
                            {
                                cvArCollection.setAlpha(0.5f);
                                cvArCollection.setEnabled(false);
                            }
                        }

                        if(cusData.getCustCategoryType().equals("NC")){
                            cvOrderRequest.setEnabled(false);
                            cvOrderRequest.setAlpha(0.5f);
                        }
                        else {
                            if(cusData.getIsSalesOrder().equals("Y")) {
                                cvOrderRequest.setEnabled(true);
                                cvOrderRequest.setAlpha(1.0f);
                            }
                            else
                            {
                                cvOrderRequest.setEnabled(false);
                                cvOrderRequest.setAlpha(0.5f);
                            }
                        }
                    }


//                if (CustomerTableAdapter.getSingleCollectionRoute(customer_id).length() > 0) {
//                    if (Integer.parseInt(CustomerTableAdapter.getSingleCollectionRoute(customer_id)) ==
//                            Integer.parseInt(LoginSharedPref.getRouteId())) {
//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.f);
//                    } else {
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
//                    }
//                }
               /*
                if (CustomerTableAdapter.getSingleDeliveryRoute(customer_id).length() > 0) {
                    if (Integer.parseInt(CustomerTableAdapter.getSingleDeliveryRoute(customer_id)) ==
                            Integer.parseInt(LoginSharedPref.getRouteId())) {
                        cvDelivery.setEnabled(true);
                        cvDelivery.setAlpha(1.f);
                    } else {
                        cvDelivery.setEnabled(false);
                        cvDelivery.setAlpha(0.5f);
                    }
                }

                if (CustomerTableAdapter.getSingleReturnRoute(customer_id).length() > 0) {
                    if (Integer.parseInt(CustomerTableAdapter.getSingleReturnRoute(customer_id)) ==
                            Integer.parseInt(LoginSharedPref.getRouteId())) {
                        cvPrevious.setEnabled(true);
                        cvPrevious.setAlpha(1.0f);
                    } else {
                        cvPrevious.setEnabled(false);
                        cvPrevious.setAlpha(0.5f);
                    }
                }

                if (CustomerTableAdapter.getSingleArRoute(customer_id).length() > 0) {
                    if (Integer.parseInt(CustomerTableAdapter.getSingleArRoute(customer_id)) ==
                            Integer.parseInt(LoginSharedPref.getRouteId())) {
                        cvArCollection.setEnabled(true);
                        cvArCollection.setAlpha(1.0f);
                    } else {
                        cvArCollection.setEnabled(false);
                        cvArCollection.setAlpha(0.5f);
                    }
                }

                 */
                    RecentOrderDeliveryHeaderTableAdapter.updateOpentoNotDelivered(customer_id);
                    showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
                            "", "start", null);
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog("Customer start");
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("CustomerName", customer_name);
                    logFile.generateKeyValueLog("customer_arabic", customer_arabic);
                    logFile.generateKeyValueLog("TransactionId", transaction_Id);
                    logFile.generateKeyValueLog("Total transaction", String.valueOf(count));
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                }

            }
        }


    }

    @Override
    public void ExitSuccessful(String cus_id, String transaction_Id) {
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
        model.setTransactionID(transaction_Id);
        model.setExitGeoCode(geoData.getLatLong());
        model.setExitGeoCodeName(geoData.getAddress());
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setMode(Variables.ONLINE);
        } else {
            model.setMode(Variables.OFFLINE);
        }
        int Pkey = CustomerVisitStatusTableAdapter.updateCustomerEndVisit(model);
        StartEndDayProcessSharedPref.setPkeyForNonSchStart("");
        this.Pkey = 0;
        if (Pkey > 0) {
            if (logFile != null) {
                logFile.generateHeadLineLog("Customer exit");
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("CustomerName", customer_name);
                logFile.generateKeyValueLog("customer_arabic", customer_arabic);
                logFile.generateKeyValueLog("TransactionId", transaction_Id);
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

            }
            transaction_id = "0";
            cvStart.setAlpha(1.0f);

            if(InvoiceHeaderTableAdapter.getInvoiceData()>0) {
                if (status.isConnected() != null) {
                    insertVanStockPhp();
                }
                else
                {
                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                            "", "exit", "");
                }
            }
            else {
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationActivity.this, "customerExit", CustomerOperationActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                            "", "exit", "");
                }
            }
//            CustomerVisitStatusTableAdapter.updateExitStatus(cus_id);
//            showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                    "", "exit");
//            rl_on_call_layout.setVisibility(View.VISIBLE);

        }

    }

    @Override
    public void RejectSuccessful(ArrayList<ReasonModel> reasonModel) {

    }

    @Override
    public void unScheduleData(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel) {

    }

    @Override
    public void sequenceapprovalpage(String custid, String custcode, String cusname, String cusnamearb, String transcount, String trnid) {

    }

    @Override
    public void unScheduleDataApproval(String cus_id, String transaction_Id, String startType) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("exit")) {
            finish();
        } else if (String.valueOf(tag).contains("CusStartEnd")) {
            if (isCustomerScheduled.equals("N")) {
                unScheduledCusStart();
            } else {
                switch (cusStartType) {
                    case "M":
                        // manualStart();
                        startPopUp();
                        break;
                    case "B":
                        callBarcodeForStartCustomer();
                        break;
                    case "G":
                        if (customerGeoCode.length() == 0) {
                            manualStart();
                        } else {
                            //manualStart();
                            compareGeoCodesForVerification();
                        }
                        break;
                }
            }
        } else if (String.valueOf(tag).contains("geocode")) {
            compareGeoCodesForVerification();
        } else if (String.valueOf(tag).contains("BarCodeStart") || String.valueOf(tag).contains("BarCode")) {
//            if(cust_enforce_cust_selection.equals("1"))
//            {
//                OverRideFragment override  =new OverRideFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("customer_id", customer_id);
//                bundle.putString("customer_code", customer_code);
//                bundle.putString("customer_name", customer_name);
//                bundle.putString("transaction_count", transaction_count);
//                bundle.putString("start_type", "B");
//                override.setArguments(bundle);
//                override.show(getSupportFragmentManager(), "ManualStart");
//            }
//            else {
            barcodeStart();
//            }
        } else if (String.valueOf(tag).contains("manualDownload")) {
            for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
                PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                ManualDownload manual = new ManualDownload(CustomerOperationActivity.this, String.valueOf(supplementaryValues), CustomerOperationActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();


            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                if (String.valueOf(supplementaryValues).contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationActivity.this)
                                        .show();
                            } else {
                                switch (cusStartType) {
                                    case "M":
                                        startPopUp();
                                        break;
                                    case "B":
                                        callBarcodeForStartCustomer();
                                        break;
                                    case "G":
                                        compareGeoCodesForVerification();
                                        break;
                                }
                                //  startPopUp();
                            }
                        }
                    }
                } else {
                    CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                            "", "exit", null);
                 //   rl_on_call_layout.setVisibility(View.VISIBLE);
                }
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).contains("geocode")) {
            normalStart();
        } else if (String.valueOf(tag).contains("BarCodeStart") || String.valueOf(tag).contains("BarCode")) {
            if (cust_enforce_cust_selection.equals("Y")) {
                OverRideFragment override = new OverRideFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("customer_code", customer_code);
                bundle.putString("customer_name", customer_name);
                bundle.putString("transaction_count", transaction_count);
                bundle.putString("start_type", "B");
                override.setArguments(bundle);
                override.show(getSupportFragmentManager(), "ManualStart");
            } else {
                manualStart();
            }
        }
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(CustomerOperationActivity.this)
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

        //**************************accura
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
                                    CustomerOperationActivity.this, 1000);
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
        builder.setPositiveButton("Permit Manually", new DialogInterface.OnClickListener() {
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
        builder.setNegativeButton("Cancel", null);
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
                    tvlocaccuracy.setText(String.valueOf(location.getAccuracy()));

                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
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

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(this)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }

    @Override
    public void finished(String page) {
        updateMasterdatanotification(mdnId, page);
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);


                if (String.valueOf(supplementary).contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationActivity.this)
                                        .show();
                            } else {
                                switch (cusStartType) {
                                    case "M":
                                        startPopUp();
                                        break;
                                    case "B":
                                        callBarcodeForStartCustomer();
                                        break;
                                    case "G":
                                        compareGeoCodesForVerification();
                                        break;
                                }
                                //  startPopUp();
                            }
                        }
                    }
                } else {
                    CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                            "", "exit", null);
                //    rl_on_call_layout.setVisibility(View.VISIBLE);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

//                if (String.valueOf(supplementary).contains("customerStart")) {
//
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
//                            getResources().getString(R.string.manual_download), getResources().getString(R.string.Discard), "manualDownload", String.valueOf(supplementary));
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
//                            getResources().getString(R.string.manual_download), getResources().getString(R.string.Discard), "manualDownload", String.valueOf(supplementary));
//                }
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }


            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.masterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);

                if (res[0][3].contains("Y")) {
                    mdnId = res[0][0];
                    if (String.valueOf(supplementary).contains("customerStart")) {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
                                getResources().getString(R.string.manual_download), "cancel", "manualDownload", String.valueOf(supplementary));
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
                                getResources().getString(R.string.manual_download), "cancel", "manualDownload", String.valueOf(supplementary));
                    }


                } else {
                    if (String.valueOf(supplementary).contains("customerStart")) {
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationActivity.this)
                                            .show();
                                } else {
                                    switch (cusStartType) {
                                        case "M":
                                            startPopUp();
                                            break;
                                        case "B":
                                            callBarcodeForStartCustomer();
                                            break;
                                        case "G":
                                            compareGeoCodesForVerification();
                                            break;
                                    }
                                    //  startPopUp();
                                }
                            }
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                                "", "exit", null);
                     //   rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if (tag == InsVanStockTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(InsVanStockTag);
                    logFile.generateKeyValueLog("Response", response);
                }
                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    Loggable.d(res[0][1]);
                    if (res[0][1].contains("Success")) {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(InsVanStockTag);
                            logFile.generateKeyValueLog("Response", res[0][1]);
                        }

                        //if (status.isConnected() != null) {
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationActivity.this, "customerExit", CustomerOperationActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        //}else{
                        //    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                        //            "", "exit","");
                        //}



                    } else {

                        if (logFile != null) {
                            logFile.generateHeadLineLog(InsVanStockTag);
                            logFile.generateKeyValueLog("Response", res[0][2]);
                        }
                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                    }
                }
            }
        }

        if (tag == UpdateMasterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res[0][1].contains("Success")) {
                    if (String.valueOf(supplementary).contains("customerStart")) {
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationActivity.this)
                                            .show();
                                } else {
                                    switch (cusStartType) {
                                        case "M":
                                            startPopUp();
                                            break;
                                        case "B":
                                            callBarcodeForStartCustomer();
                                            break;
                                        case "G":
                                            compareGeoCodesForVerification();
                                            break;
                                    }
                                    //  startPopUp();
                                }
                            }
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                                "", "exit", null);
                    //    rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                } else {
                    showAlertDialog(res[0][1], res[0][2],
                            "OK", "", "updatemaster", null);
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if(tag == transferInHeaderTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                masterdatanotification( String.valueOf(supplementary));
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
                        masterdatanotification( String.valueOf(supplementary));
                    }else{
                        progressBar.dismiss();
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                getResources().getString(R.string.ok),"", "",null);
                    }

                }else {
                    masterdatanotification( String.valueOf(supplementary));
                }
            }


        }
    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == transferInHeaderTag) {
            masterdatanotification( String.valueOf(supplementary));
        }
        if (tag == Constants.masterDataNotificationTag) {
            if (NewIspage.contains("customerStart")) {
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationActivity.this)
                                    .show();
                        } else {
                            switch (cusStartType) {
                                case "M":
                                    startPopUp();
                                    break;
                                case "B":
                                    callBarcodeForStartCustomer();
                                    break;
                                case "G":
                                    compareGeoCodesForVerification();
                                    break;
                            }
                            //  startPopUp();
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
                                "", "exit", null);
                    //    rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else if(tag == InsVanStockTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);

            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else if(tag == UpdateMasterDataNotificationTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag, "");
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }

    public String[] checkMandatory() {
       String mandatory = "Y";
       String msg = "";
        if (isIpMAnd) {
            if (!isIpDone) {
                if (isIpAvail) {
                    msg = msg + "\n * Item Pricing";
                   mandatory = "N";
                }
            }
        }

        if (isIaMAnd) {
            if (!isIaDone) {
                if (isIaAvail) {
                    msg = msg + "\n * Item Availability";
                    mandatory = "N";
                }
            }
        }

//        if (isCcMAnd) {
//            if (!isCcDone) {
//                //   if(!isCcAvail){
//                msg = msg + "\n * Item Availability";
//                mandatory = "N";
//                //   }
//            }
//        }

//        if (isCaMAnd) {
//            if (!isCaDone) {
//                //    if(!isCaAvail){
//                return false;
//                //    }
//            }
//        }

        if (isIMAnd) {
            if (!isIDone) {
                if (isIAvail) {
                    msg = msg + "\n * Customer Inventory";
                    mandatory = "N";
                }
            }
        }

        if (isAtMAnd) {
            if (!isAtDone) {
                if (isAtAvail) {
                    msg = msg + "\n * Asset Tracking";
                    mandatory = "N";
                }
            }
        }

        if (isSMAnd) {
            if (!isSDone) {
                if (isSAvail) {
                    msg = msg + "\n * Survey";
                    mandatory = "N";
                }
            }
        }
        if (isTMAnd) {
            if (!isTDone) {
                if (isTAvail) {
                    msg = msg + "\n * Task";
                    mandatory = "N";
                }
            }
        }
        if (isOosMAnd) {
            if (!isOosDone) {
                if (isOosAvail) {
                    msg = msg + "\n * Out Of Stock";
                    mandatory = "N";
                }
            }
        }

        if (isIcMAnd) {
            if (!isIcDone) {
                msg = msg + "\n * Image Capture";
                mandatory = "N";
            }
        }
        String a[] = {mandatory,msg};
        return a;
    }


    public void setMandatory(String value) {
        String[] mand = value.split("\\s*-\\s*");
        for (int i = 0; i < mand.length; i++) {
            switch (mand[i]) {
                case "DC":
                    isDcMAnd = true;
                    break;
                case "OOS":
                    isOosMAnd = true;
                    break;
                case "IA":
                    isIaMAnd = true;
                    break;
                case "IP":
                    isIpMAnd = true;
                    break;
                case "I":
                    isIMAnd = true;
                    break;
                case "CC":
                    isCcMAnd = true;
                    break;
                case "S":
                    isSMAnd = true;
                    break;
                case "AT":
                    isAtMAnd = true;
                    break;
                case "CA":
                    isCaMAnd = true;
                    break;
                case "DA":
                    isDaMAnd = true;
                    break;
                case "T":
                    isTMAnd = true;
                    break;
                case "IC":
                    isIcMAnd = true;
                    break;

            }
        }

        ArrayList<CustomerSurveyDataModel> mandatorySurveyList = new ArrayList<>();
        mandatorySurveyList.addAll(CustomerSurveyTableAdapter.getMandSurveyheaderDetails(customer_id));
        if (mandatorySurveyList.size() > 0) {
            isSMAnd = true;
        }

        ArrayList<CustomerCoolersDataModel> mandatoryAssetList = new ArrayList<>();
        mandatoryAssetList.addAll(CustomerCoolersTableAdapter.getListOfMandatoryCoolers(customer_id));
        if (mandatoryAssetList.size() > 0) {
            isAtMAnd = true;
        }

        ArrayList<CustomerTasksDataModel> mandatoryTaskList = new ArrayList<>();
        mandatoryTaskList.addAll(CustomerTasksTableAdapter.getAllMandatoryTask(customer_id));
        if (mandatoryTaskList.size() > 0) {
            isTMAnd = true;
        }

        ArrayList<ProductLocationDataModel> mandatoryProductLocationList = new ArrayList<>();
        mandatoryProductLocationList.addAll(ProductLocationMasterAdapter.getAllMandatoryInvLocation(customer_id));
        if (mandatoryProductLocationList.size() > 0) {
            isIMAnd = true;
        }


    }

    public void setMerchandiserDoneOrNot() {

//item avil
        float ItmAvailabilityCount = ItemAvilabiltyTableAdapter.getInvoiceCount(transaction_id);
        if (ItmAvailabilityCount > 0) {
            isIaDone = true;
        } else {
            isIaDone = false;
        }


//itm price
        float ItmAPricingCount = ItemPricingTableAdapter.getInvoiceCount(transaction_id);

        if (ItmAPricingCount > 0) {
            isIpDone = true;
        } else {
            isIpDone = false;
        }


//cust compl

        float CusCountCount = CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
        if (CusCountCount > 0) {
            isCcDone = true;
        } else {
            isCcDone = false;
        }

        //Compt act

        float CompetitorActivitiesCount = CompetitorActivitiesTableAdapter.getInvoiceCount(transaction_id);
        if (CompetitorActivitiesCount > 0) {
            isCaDone = true;
        } else {
            isCaDone = false;
        }
//asset tracking

        if (checkMandatoryAssetTrackingIsDone()) {

            isAtDone = true;
        } else {
            isAtDone = false;

        }

//survey

        if (checkMandatorySurveyIsDone()) {

            isSDone = true;
        } else {
            isSDone = false;

        }


//task


        if (checkMandatoryTaskIsDone()) {
            isTDone = true;

        } else {
            isTDone = false;

        }


        //out of stock
        float OuOfStockItemCount = OuOfStockItemPricingHeaderTableAdapter.getItemCount(transaction_id);
        float OutOfStockCaptureImageCount = OutOfStockCaptureImageTableAdapter.getImageCount(transaction_id);
        if (OuOfStockItemCount > 0 || OutOfStockCaptureImageCount > 0) {
            isOosDone = true;
        } else {
            isOosDone = false;
        }

// customer inventory

        if (checkMandatoryCustomerInventoryIsDone()) {
            isIDone = true;

        } else {
            isIDone = false;

        }


//img capture

        float ImagCaptureCount = CaptureImageMerchandisingTableAdapter.getInvoiceCount(transaction_id);
        if (ImagCaptureCount > 0) {
            isIcDone = true;
        } else {
            isIcDone = false;
        }

        //display aggrement
        float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DA");
        if (DisplayAgreementCount > 0) {

            isDaDone = true;
        } else {
            isDaDone = false;
        }


    }

    public void setMasterDataAvailable() {

        //item avilabilty
        ArrayList<CustomerItemDataModel> product_list = RouteItemsTableAdapter.getAllCustomerProducts2(customer_id);
        if (product_list.size() > 0) {
            isIaAvail = true;
        } else {
            isIaAvail = false;
        }

        //item pricing
        ArrayList<CustomerItemDataModel> itmlist = RouteItemsTableAdapter.getAllCustomerProductsItemPrice(customer_id);
        if (itmlist.size() > 0) {
            isIpAvail = true;
        } else {
            isIpAvail = false;
        }

        //Task
        ArrayList<CustomerTasksDataModel> tasklist = CustomerTasksTableAdapter.getAllTask(customer_id);
        if(tasklist.size() > 0){
            isTAvail = true;
        }
        else {
            isTAvail = false;
        }

//        //AssetTracking
//        ArrayList<AssetTrackingHeaderModel> asset_list = CustomerCoolersTableAdapter.getListOfCoolers(customer_id);
//        if(asset_list.size() > 0){
//            isAtAvail = true;
//        }
//        else {
//            isAtAvail = false;
//        }

        //Survey
        ArrayList<CustomerSurveyDataModel> surveyList = CustomerSurveyTableAdapter.getSurveyheaderDetails(customer_id);
        if(surveyList.size() > 0){
            isSAvail = true;
        }
        else {
            isSAvail = false;
        }


        //out of stock
         ArrayList<BrandDataModel> brand_list = BrandTableAdapter.getAllBrandsWithCompitetor();
        if(brand_list.size() > 0){
            isOosAvail = true;
        }
        else {
            isOosAvail = false;
        }

        //customerInventory
        ArrayList<ProductLocationDataModel> inventoryList = ProductLocationMasterAdapter.getAllInvLocation(customer_id);
        ArrayList<OutOfStockDBModel> outOfStockRvTempLists = RouteItemsTableAdapter.getAllInventoryItemData(customer_id);
        if(inventoryList.size() > 0 && outOfStockRvTempLists.size() > 0){
            isIAvail = true;
        }
        else {
            isIAvail = false;
        }

    }


    public boolean checkMandatoryAssetTrackingIsDone() {

        ArrayList<CustomerCoolersDataModel> mandatoryAssetList = new ArrayList<>();
        mandatoryAssetList.addAll(CustomerCoolersTableAdapter.getListOfMandatoryCoolers(customer_id));
        if (mandatoryAssetList.size() == 0) {
            return false;
        }
        for (int i = 0; i < mandatoryAssetList.size(); i++) {
            ArrayList<CustomCoolerUpdateDataModel> updatedList = new ArrayList<>();
            updatedList.addAll(CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, mandatoryAssetList.get(i).getClmID()));
            if (updatedList.size() == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean checkMandatorySurveyIsDone() {

        ArrayList<CustomerSurveyDataModel> mandatorySurveyList = new ArrayList<>();
        mandatorySurveyList.addAll(CustomerSurveyTableAdapter.getMandSurveyheaderDetails(customer_id));
        if (mandatorySurveyList.size() == 0) {
            return false;
        }
        for (int i = 0; i < mandatorySurveyList.size(); i++) {
            ArrayList<CustomerSurveyHeaderDataModel> surveyDoneList = new ArrayList<>();
            surveyDoneList.addAll(CustomerSurveyHeaderTableAdapter.getSurveyHeaderIsDone(transaction_id, mandatorySurveyList.get(i).getSrm_ID()));
            if (surveyDoneList.size() == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean checkMandatoryTaskIsDone() {

        ArrayList<CustomerTasksDataModel> mandatoryTaskList = new ArrayList<>();
        mandatoryTaskList.addAll(CustomerTasksTableAdapter.getAllMandatoryTask(customer_id));
        if (mandatoryTaskList.size() == 0) {
            return false;
        }
        for (int i = 0; i < mandatoryTaskList.size(); i++) {
            ArrayList<CompleteTasksDataModel> updatedList = new ArrayList<>();
            updatedList.addAll(CompletedTaskTableAdapter.getSingleTask(transaction_id, mandatoryTaskList.get(i).getCst_ID()));
            if (updatedList.size() == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean checkMandatoryCustomerInventoryIsDone() {

        ArrayList<ProductLocationDataModel> mandatoryProductLocationList = new ArrayList<>();
        mandatoryProductLocationList.addAll(ProductLocationMasterAdapter.getAllMandatoryInvLocation(customer_id));
        if (mandatoryProductLocationList.size() == 0) {
            return false;
        }
        for (int i = 0; i < mandatoryProductLocationList.size(); i++) {
            ArrayList<InventoryHeaderDataModel> inventoryDoneList = new ArrayList<>();
            inventoryDoneList.addAll(InventoryLocationTable.getSingleDoneInvData(transaction_id, mandatoryProductLocationList.get(i).getCil_ID()));
            if (inventoryDoneList.size() == 0) {
                return false;
            }
        }
        return true;
    }



    public void insertVanStockPhp() {




        progressBar.setCancelable(false);
        progressBar.setTitle(getResources().getString(R.string.Please_wait));
        progressBar.setDescription(getResources().getString(R.string.Sync_VanStock));

        if (!progressBar.isShowing()) {
            progressBar.show();
        }


        if (logFile != null) {
            logFile.generateHeadLineLog(InsVanStockTag);
            logFile.generateKeyValueLog("vsn_udpID", StartEndDayProcessSharedPref.getUdpId());
            logFile.generateKeyValueLog("XMLdata", getVanStockItemsJson());
            logFile.generateKeyValueLog("vsn_rotID", LoginSharedPref.getRouteId());

        }
        //Log.d("status", getStatus());
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();


    }

    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list= StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

}