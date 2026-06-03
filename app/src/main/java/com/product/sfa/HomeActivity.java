package com.product.sfa;

//import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.Context;
import android.content.BroadcastReceiver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.pdf.PdfDocument;
import android.location.Location;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.provider.Settings;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.KPIAR;
import com.product.sfa.KPIs.KPIDeliveryActivity;
import com.product.sfa.KPIs.KPIOrder;
import com.product.sfa.KPIs.KPIOrderAndAr;
import com.product.sfa.KPIs.KPIOrderDeliveryActivity;
import com.product.sfa.KPIs.KPIService;
import com.product.sfa.KPIs.KPIsMerchandisingActivity;
import com.product.sfa.KPIs.RouteKPI.KPIARActivity;
import com.product.sfa.KPIs.RouteKPI.KPIOrderActivity;
import com.product.sfa.KPIs.RouteKPI.KPIOrderAndArActivity;
import com.product.sfa.creditNoteRequest.creditNoteRequestComplete.CreditNoteAddImageFragment;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.customer.customeroperation.Notification.NotificationAlertFragment;
import com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter.ReturnItemFilterActivity;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerEndDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.StartDayListener;
import com.product.sfa.fieldservice.servicejob.serviceJobKpi.ServiceJobKPIActivity;
import com.product.sfa.inventory.InventoryDynamicActivity;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.lmd.Inventory.InventoryHomeDynamicActivity;
import com.product.sfa.lmd.kpi.LmdKpiActivity;
import com.product.sfa.settlement.payment.PaymentActivity;
import com.product.sfa.settlement.payment.SettlementInitiationActivity;
import com.product.sfa.startdayenddayprocess.AppProcessComplete;
import com.product.sfa.startdayenddayprocess.AppProcessDialogFragment;

import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AssetTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerLicenseExpiryTable;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.FrequentlyBoughtItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.GetWebserviceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RBCouponCountTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteSettingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceChargesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceRequestMasterTableAdapter;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.LocationForegroundService;
import com.product.sfa.utils.volley.SpeedMonitor;
import com.squareup.picasso.Picasso;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.customer.customerlist.CustomerListActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.InventoryActivity;
import com.product.sfa.login.LoginActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.notification.NotificationActivity;
import com.product.sfa.settlement.EmployeeCodeSettlementFragment;
import com.product.sfa.startdayenddayprocess.RouteDetailsActivity;
import com.product.sfa.startdayenddayprocess.StartDayActivity;
import com.product.sfa.startdayenddayprocess.EndDayDialogFragment;
import com.product.sfa.startdayenddayprocess.OnStartDayCompletionListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;

import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AppConfigurationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceHeaderTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.LiveLocationTrackingAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PreviousLoadRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.StartDayTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedLoadReqTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorBrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CompetitorsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerRequestResponseTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.InnerLocationsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.LocationUpdatesService;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSink;
import okio.Okio;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.MyApplication.versionLabeling;
import static com.product.sfa.utils.volley.Constants.*;
import static java.lang.String.format;

public class HomeActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, ManualDownload.ManualDownloadComplete,
        OnStartDayCompletionListener, AppProcessComplete,CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownloadCallback, HomeMenuListeners , Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack, StartDayListener {


    public static final String MESSENGER_INTENT_KEY = "msg-intent-key";
    // location updates interval - 10sec
    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 10000;
    private static final long FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS = 5000;
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;
    private static final String TAG = HomeActivity.class.getSimpleName();
    private static final int REQUEST_CHECK_SETTINGS = 100;
    private static HomeActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    ProgressBar progressBar;
    Animation fadeInAnimation;
    String mdnId = "";
    public ProgressBar pbDataSync;
    public ProgressBar pbMasterDownloadApp;
    private long downloadId;
    private BroadcastReceiver onComplete;
    ImageView ivLogOut, ivManualDownload, ivlogUpload, ivBellNotification, ivNotificationDot, ivLogo;
    CardView cvStartDay, cvInventory, cvCustomer, cvSettlement, cvKPI, cvEndDay;
    ProgressBar pbMasterDownload;
    ProgressBar pbUploadLogFile;
    ProgressBar pbDownloadDatabase;
    CustomVolleyRequest customVolleyRequest;
    ImageView ivMenu;
    TextView tvVersionNumber,tvStartDayTime;
    RelativeLayout rlStartDate;
    String currentGeocode = "", pKeyGR = "0", pKeyBR = "0", GeoCodeStart = "",pkeyVantovan = "0",pKeyInVanToVan = "0";
    private LogFile logFile;
    String loh_Id,Status;
    boolean oneTimeFlag, locsettflag, storagesettflag;
    LanguageManager languageManager;
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            try {
                String action = intent.getAction();
                if (action.equals("home")) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    unregisterReceiver(broadcast_reciever);
                    if(LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LOS")) {
                        EmployeeCodeSettlementFragment employeeDialog = new EmployeeCodeSettlementFragment();
                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                    }
                    else
                    {
                        if (StartEndDayProcessSharedPref.getSettFrom().equals("A")) {

                            Intent intent1= new Intent(HomeActivity.this, PaymentActivity.class);
                          startActivity(intent1);
                    }   else
                        {
                            Intent intent1= new Intent(HomeActivity.this, SettlementInitiationActivity.class);
                            startActivity(intent1);

                        }
                    }
                }
            } catch (Exception ex) {

            }

        }
    };
    private int masterPhpCount = 0;
    private String[] masterPHPList;
    private Boolean autoUpdateFlag = false;
    private String autoUpdateMsg = "", autoUpdateUrl = "",startDayFlag="N";
    // bunch of location related apis
    private FusedLocationProviderClient mFusedLocationClient;
    private SettingsClient mSettingsClient;
    private LocationRequest mLocationRequest;
    private LocationSettingsRequest mLocationSettingsRequest;
    private LocationCallback mLocationCallback;
    private Location mCurrentLocation;
    private IncomingMessageHandler mHandler;
    // boolean flag to toggle the ui
    private Boolean mRequestingLocationUpdates;
    private BroadcastReceiver aLBReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // perform action here.
            cvStartDay.setAlpha(0.5f);
            //cvInventory.setAlpha(1.f);
            cvCustomer.setAlpha(1.f);
            cvSettlement.setAlpha(1.f);
            cvKPI.setAlpha(1.f);
            cvEndDay.setAlpha(1.f);
           // cvInventory.setEnabled(true);
            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
                cvInventory.setAlpha(0.5f);
                cvInventory.setEnabled(false);
            } else {
                cvInventory.setAlpha(1.0f);
                cvInventory.setEnabled(true);
            }
            cvCustomer.setEnabled(true);
            cvSettlement.setEnabled(true);
            cvKPI.setEnabled(true);
            cvEndDay.setEnabled(true);
            cvStartDay.setEnabled(false);

            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                cvSettlement.setAlpha(0.5f);
                cvSettlement.setEnabled(false);
                cvEndDay.setAlpha(1.f);
                cvEndDay.setEnabled(true);
            } else {
                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                    cvSettlement.setAlpha(1.0f);
                    cvSettlement.setEnabled(true);
                    if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                        cvEndDay.setAlpha(1.f);
                        cvEndDay.setEnabled(true);
                    }else {
                        cvEndDay.setAlpha(0.5f);
                        cvEndDay.setEnabled(false);
                    }
                }else {
                    cvSettlement.setAlpha(0.5f);
                    cvSettlement.setEnabled(false);
                }
            }



//            checkThenInsertMasterPHPTagsToDB();

            InsertRouteSetup();


//            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//            if (status.isConnected() != null) {
//                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                manual.checkThenInsertMasterPHPTagsToDB();
//            } else {
//                showAlertDialog("Alert", "No internet connection",
//                        "Ok", "", "");
//            }
//            LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);


        }
    };
    private BroadcastReceiver settingReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            recreate();

        }
    };


    private void masterdatanotification() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
            pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(getResources().getString(R.string.Checking_Van_Stock));


            //if (!pbMasterDownload.isShowing()) {
            if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.masterDataNotificationPHP)
                    .setTag(Constants.masterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.masterDataNotificationRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setLogfile(true)

                    .start();
        }

    }

    private void updateMasterdatanotification(String mdnId) {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            //   if (!pbMasterDownload.isShowing()) {
            if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
                pbMasterDownload.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.UpdateMasterDataNotificationPHP)
                    .setTag(Constants.UpdateMasterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.UpdateMasterDataNotificationRequestKeys)
                    .setValues(new String[]{mdnId, getString(R.string.datakey)})
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    //.setSupplementary(isPage)
                    .start();
        }
    }


    public static String getBase64FromPath(File file) {
        String base64 = "";
        try {
            byte[] buffer = new byte[(int) file.length() + 100];
            @SuppressWarnings("resource")
            int length = new FileInputStream(file).read(buffer);
            base64 = Base64.encodeToString(buffer, 0, length,
                    Base64.DEFAULT);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return base64;
    }




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        tableInit();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        createFolderForPrinting();
       // getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        cast();
        locsettflag = false;
        storagesettflag = false;
        initLocationService();
        checkAllPermission();
        buttonDisable();

//        mHandler = new IncomingMessageHandler();
        listeners();
        initView();
        FooterLogoPhpCall();
Log.d("webService",LoginSharedPref.getWebServiceList());


        if (StartEndDayProcessSharedPref.getIsStartDay()) {
//               checkThenInsertMasterPHPTagsToDB();
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {

                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();


            } else {
                //showAlertDialog("Alert", "No internet connection",
                //        "Ok", "", "");


                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }

        }

        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }

    private void getEndorsementStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + SelEndorsementStatusPHP)
                    .setListener(this)
                    .setKeys(SelEndorsementStatusRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                    .setTag(SelEndorsementStatusTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Calendar toCalendar = Calendar.getInstance();
        String date = dateFormat.format(toCalendar.getTime());
        if(!(StartEndDayProcessSharedPref.getIsEndDay()) && !(StartEndDayProcessSharedPref.getStartDate().equals(date))) {
            if(StartEndDayProcessSharedPref.getStartDayFlag().equals("N")){
                PopUpFragment popAlert = new PopUpFragment();
                popAlert.show(getSupportFragmentManager(), "popAlert");
                StartEndDayProcessSharedPref.setStartDayFlag("Y");
            }
        }else {

        }

        getNotificationdata();
        if (StartEndDayProcessSharedPref.getIsStartDay()) {
            FilterTableAdapter.dropAndCreate();
        }
        buttonDisable();
        if (Build.VERSION.SDK_INT > Build.VERSION_CODES.Q) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_BACKGROUND_LOCATION) != PackageManager.PERMISSION_GRANTED) {
                if (!locsettflag) {
                    showLocSettingDialog();
                }
            }
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                if (!storagesettflag) {
                    showStorageSettingDialog();
                }
            }
        }
        LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(settingReceiver);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        //progressBar.dismiss();
        //pbMasterDownload.dismiss();
        mHandler = null;

    }

    @Override
    protected void onPause() {
        super.onPause();
        //progressBar.dismiss();
        //pbMasterDownload.dismiss();
    }


    @Override
    public void onBackPressed() {
        finish();
    }

    private void tableInit() {
        PHPMasterDataTableAdapter.init(this);
        AssetLoadHeaderTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        CustomerTransactionMasterTableAdapter.init(this);
        GetWebserviceTableAdapter.init(this);
        CustomerLicenseExpiryTable.init(this);
        CustomerTableAdapter.init(this);
        CustomerSequenceTableAdapter.init(this);
        SuggestedLoadReqTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        RouteTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        ReturnItemsTableAdapter.init(this);
        ReasonTableAdapter.init(this);
        RecentOrdersTableAdapter.init(this);
        RecentOrderDeliveryHeaderTableAdapter.init(this);
        RecentOrderDeliveryDetailTableAdapter.init(this);
        RecentSalesTableAdapter.init(this);
        FocTableAdapter.init(this);
        ARCollectionTableMasterAdapter.init(this);
        BankListTableAdapter.init(this);
        ARCollectionHeaderTableAdapter.init(this);
        ARCollectionDetailTableAdapter.init(this);
        StockTableAdapter.init(this);
        FilterTableAdapter.init(this);
        PromotionTableAdapter.init(this);
        PromoQualificationTableAdapter.init(this);
        PromoAssignmentTableAdapter.init(this);
        PromoRangeTableAdapter.init(this);
        SalesPromoAssignItemsTableAdapter.init(this);
        BrandTableAdapter.init(this);
        ProductLocationMasterAdapter.init(this);
        ProductUomTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);
        PreviousLoadRequestTableAdapter.init(this);
        AppConfigurationTableAdapter.init(this);
        CusOrderAmtTableAdapter.init(this);
        CusMapHeaderTableAdapter.init(this);
        CusMapDetailTableAdapter.init(this);
        CusSpecialPriceHeaderTableAdapter.init(this);
        CusSpecialPriceDetailTableAdapter.init(this);

        BadStockTableAdapter.init(this);
        StockTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        LoadInBatchTableAdapter.init(this);
        LoadHeaderTableAdapter.init(this);
        TypeListTableAdapter.init(this);
        AreaListTableAdapter.init(this);
        LiveLocationTrackingAdapter.init(this);
        RBCouponCountTableAdapter.init(this);
        BookCustomerDetailsTableAdapter.init(this);
        BookLeafCustomerDetailsTableAdapter.init(this);
        BadStockBatchTableAdapter.init(this);

        //Merchandising

        BrochureTableAdapter.init(this);
        CustomerTasksTableAdapter.init(this);
        CompetitorBrandTableAdapter.init(this);
        CustomerSurveyTableAdapter.init(this);
        CustomerCoolerSurveyTableAdapter.init(this);
        CustomerCoolersTableAdapter.init(this);
        InnerLocationsTableAdapter.init(this);
        CompetitorsTableAdapter.init(this);
        CompetitorActivityTableAdapter.init(this);
        ComplaintsTableAdapter.init(this);
        CustomerActivityTableAdapter.init(this);
        NewRequestTypeAdapter.init(this);
        NewRequestTableAdapter.init(this);
        ImageNewRequestTableAdapter.init(this);
        CustomerRequestResponseTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        RouteDetailsTableAdapter.init(this);
        LoadDetailsTableAdapter.init(this);
        NewCollectionDetailTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        ScheduledReturnTableAdapter.init(this);
        ScheduledReturnDetailTableAdapter.init(this);
        CustomerComplaintsTypeTableAdapter.init(this);
        CustomerComplaintsTableAdapter.init(this);
        ServiceJobDetailTableAdapter.init(this);
        ServiceRequestHeaderTableAdapter.init(this);
        ServiceJobTableAdapter.init(this);
        ServiceJobHeaderTableAdapter.init(this);
        AssetTypeTableAdapter.init(this);
        ServiceRequestMasterTableAdapter.init(this);
        CouponMasterTableAdapter.init(this);
        CouponItemMappingTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        CurrencyTableAdapter.init(this);
        BookLeafDetailsTableAdapter.init(this);
        BookDetailsTableAdapter.init(this);
        CouponCollectionDetailTableAdapter.init(this);
        CouponCollectionHeaderTableAdapter.init(this);
        CouponItemMappingTableAdapter.init(this);
        CouponVanStockTableAdapter.init(this);
        ServiceChargesTableAdapter.init(this);
        CouponSecurityDetailTableAdapter.init(this);
        CouponSecurityHeaderTableAdapter.init(this);
        RouteSettingTableAdapter.init(this);
        FrequentlyBoughtItemsTableAdapter.init(this);
    }

    private void buttonDisable() {

        if (StartEndDayProcessSharedPref.getIsEndDay()) {
            StartEndDayProcessSharedPref.setIsSettlementDone(false);
            StartEndDayProcessSharedPref.setAppProcessComplete(false);
            cvStartDay.setAlpha(1.f);
            cvStartDay.setEnabled(true);
            cvInventory.setAlpha(0.5f);
            cvKPI.setAlpha(0.5f);
            cvSettlement.setAlpha(0.5f);
            cvCustomer.setAlpha(0.5f);
            cvEndDay.setAlpha(0.5f);
            cvInventory.setEnabled(false);
            cvKPI.setEnabled(false);
            cvSettlement.setEnabled(false);
            cvCustomer.setEnabled(false);
            cvEndDay.setEnabled(false);
        } else {
            if (StartEndDayProcessSharedPref.getIsStartDay()) {
                if(LoginSharedPref.getIsTracking().equals("Y")) {
                    if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                        Intent serviceIntent = new Intent(HomeActivity.this, LocationForegroundService.class);
                        ContextCompat.startForegroundService(HomeActivity.this, serviceIntent);
                    }
                }
                rlStartDate.setVisibility(View.VISIBLE);
                SimpleDateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                SimpleDateFormat hhmmampmFormat = new SimpleDateFormat("HH:mm", Locale.US);
                try {
                    Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
                    String startTime = hhmmampmFormat.format(oneWayTripDate);

                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.US);
                    String startDate = dateFormat.format(oneWayTripDate);

                    tvStartDayTime.setText(startDate + " | " + startTime);
                }catch (Exception e) {
                  //  tvStartDayTime.setText(" ..");
                    Loggable.d("route", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
                }

                cvStartDay.setAlpha(0.5f);
                cvStartDay.setEnabled(false);
                //cvInventory.setAlpha(1.f);
                cvCustomer.setAlpha(1.f);
//                cvSettlement.setAlpha(1.f);
                cvKPI.setAlpha(1.f);
//                cvEndDay.setAlpha(1.f);
                //cvInventory.setAlpha(1.f);
//                cvSettlement.setEnabled(true);
                cvKPI.setEnabled(true);
//                cvEndDay.setEnabled(true);
               // cvInventory.setEnabled(true);

                if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
                    cvInventory.setAlpha(0.5f);
                    cvInventory.setEnabled(false);
                } else {
                    cvInventory.setAlpha(1.0f);
                    cvInventory.setEnabled(true);
                }

                if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                    cvSettlement.setAlpha(0.5f);
                    cvSettlement.setEnabled(false);
                    cvEndDay.setAlpha(1.f);
                    cvEndDay.setEnabled(true);
                }
//                else if (!StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
//                    cvSettlement.setAlpha(0.5f);
//                    cvSettlement.setEnabled(false);
//                }
                else {
                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                        cvSettlement.setAlpha(1.0f);
                        cvSettlement.setEnabled(true);
                        if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                            cvEndDay.setAlpha(1.f);
                            cvEndDay.setEnabled(true);
                        }else {
                            cvEndDay.setAlpha(0.5f);
                            cvEndDay.setEnabled(false);
                        }
                    }else {
                        cvSettlement.setAlpha(0.5f);
                        cvSettlement.setEnabled(false);
                    }
                }
                if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan)) > 0) {
                    cvCustomer.setAlpha(0.5f);
                    cvCustomer.setEnabled(false);
                    cvSettlement.setAlpha(0.5f);
                    cvSettlement.setEnabled(false);

                }else {
                    cvCustomer.setAlpha(1.f);
                    cvCustomer.setEnabled(true);
                    if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                        cvSettlement.setAlpha(0.5f);
                        cvSettlement.setEnabled(false);
                        cvEndDay.setAlpha(1.f);
                        cvEndDay.setEnabled(true);
                    }else {
                        if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            cvSettlement.setAlpha(1.f);
                            cvSettlement.setEnabled(true);
                            if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                cvEndDay.setAlpha(1.f);
                                cvEndDay.setEnabled(true);
                            }else {
                                cvEndDay.setAlpha(0.5f);
                                cvEndDay.setEnabled(false);
                            }
                        }else {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                        }
                    }
                }
                pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();
                pKeyInVanToVan = TransferInHeaderTableAdapter.getSingleCheckStatus();
                ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                BadStockList = BadStockTableAdapter.getAllItems();
                ArrayList<StockDataModel> StockList = new ArrayList<>();
                //StockList = StockTableAdapter.getAllItems();
                StockList = StockTableAdapter.getAllItemstock();
                ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                    cvCustomer.setAlpha(0.5f);
                    cvCustomer.setEnabled(false);
                    cvInventory.setAlpha(0.5f);
                    cvInventory.setEnabled(false);
                } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {
//                    if (LoadList.size() > 0) {
//                        cvCustomer.setAlpha(0.5f);
//                        cvCustomer.setEnabled(false);
//                        cvInventory.setAlpha(0.5f);
//                        cvInventory.setEnabled(false);
//                    } else {
                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                        cvCustomer.setAlpha(0.5f);
                        cvCustomer.setEnabled(false);
                        cvInventory.setAlpha(0.5f);
                        cvInventory.setEnabled(false);

                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            cvEndDay.setAlpha(1.f);
                            cvEndDay.setEnabled(true);
                        }
//                        else if (!StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
//                            cvSettlement.setAlpha(0.5f);
//                            cvSettlement.setEnabled(false);
//                        }
                        else {
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                cvSettlement.setAlpha(1.0f);
                                cvSettlement.setEnabled(true);
                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    cvEndDay.setAlpha(1.f);
                                    cvEndDay.setEnabled(true);
                                }else {
                                    cvEndDay.setAlpha(0.5f);
                                    cvEndDay.setEnabled(false);
                                }
                            }else {
                                cvSettlement.setAlpha(0.5f);
                                cvSettlement.setEnabled(false);
                            }

                        }

                    } else {
                        if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan)) > 0) {
                            cvCustomer.setAlpha(0.5f);
                            cvCustomer.setEnabled(false);
                        }else {
                            cvCustomer.setAlpha(1.f);
                            cvCustomer.setEnabled(true);
                        }
                        //cvInventory.setAlpha(1.f);
                        //cvInventory.setEnabled(true);

                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
                            cvInventory.setAlpha(0.5f);
                            cvInventory.setEnabled(false);
                        } else {
                            cvInventory.setAlpha(1.0f);
                            cvInventory.setEnabled(true);
                        }

                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            cvEndDay.setAlpha(1.f);
                            cvEndDay.setEnabled(true);
                        }
//                        else if (!StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
//                            cvSettlement.setAlpha(0.5f);
//                            cvSettlement.setEnabled(false);
//                        }
                        else {
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                cvSettlement.setAlpha(1.0f);
                                cvSettlement.setEnabled(true);
                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    cvEndDay.setAlpha(1.f);
                                    cvEndDay.setEnabled(true);
                                }else {
                                    cvEndDay.setAlpha(0.5f);
                                    cvEndDay.setEnabled(false);
                                }
                            }else {
                                cvSettlement.setAlpha(0.5f);
                                cvSettlement.setEnabled(false);
                            }
                        }
                    }
//                    }

                } else {
                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                        cvCustomer.setAlpha(0.5f);
                        cvCustomer.setEnabled(false);
                        cvInventory.setAlpha(0.5f);
                        cvInventory.setEnabled(false);

                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            cvEndDay.setAlpha(1.f);
                            cvEndDay.setEnabled(true);
                        }
//                        else if (!StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
//                            cvSettlement.setAlpha(0.5f);
//                            cvSettlement.setEnabled(false);
//                        }
                        else {
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                cvSettlement.setAlpha(1.0f);
                                cvSettlement.setEnabled(true);
                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    cvEndDay.setAlpha(1.f);
                                    cvEndDay.setEnabled(true);
                                }else {
                                    cvEndDay.setAlpha(0.5f);
                                    cvEndDay.setEnabled(false);
                                }
                            }else {
                                cvSettlement.setAlpha(0.5f);
                                cvSettlement.setEnabled(false);
                            }
                        }
                    } else {

                        if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan)) > 0) {
                            cvCustomer.setAlpha(0.5f);
                            cvCustomer.setEnabled(false);

                        }else {
                            cvCustomer.setAlpha(1.f);
                            cvCustomer.setEnabled(true);

                        }
                        //cvInventory.setAlpha(1.f);
                        //cvInventory.setEnabled(true);
                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
                            cvInventory.setAlpha(0.5f);
                            cvInventory.setEnabled(false);
                        } else {
                            cvInventory.setAlpha(1.0f);
                            cvInventory.setEnabled(true);
                        }

                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            cvEndDay.setAlpha(1.f);
                            cvEndDay.setEnabled(true);
                        }
//                        else if (!StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
//                            cvSettlement.setAlpha(0.5f);
//                            cvSettlement.setEnabled(false);
//                        }
                        else {
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                cvSettlement.setAlpha(1.0f);
                                cvSettlement.setEnabled(true);
                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    cvEndDay.setAlpha(1.f);
                                    cvEndDay.setEnabled(true);
                                }else {
                                    cvEndDay.setAlpha(0.5f);
                                    cvEndDay.setEnabled(false);
                                }
                            }else {
                                cvSettlement.setAlpha(0.5f);
                                cvSettlement.setEnabled(false);
                            }
                        }
                    }
                }
                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                    cvInventory.setAlpha(0.5f);
                    cvInventory.setEnabled(false);
                    cvSettlement.setAlpha(0.5f);
                    cvSettlement.setEnabled(false);
                    cvCustomer.setAlpha(0.5f);
                    cvCustomer.setEnabled(false);
                } else {

                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                        cvCustomer.setAlpha(0.5f);
                        cvCustomer.setEnabled(false);
                        cvInventory.setAlpha(0.5f);
                        cvInventory.setEnabled(false);
                    } else {

                        if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                            cvInventory.setAlpha(0.5f);
                            cvInventory.setEnabled(false);

                        } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {
                            //if (LoadList.size() > 0) {
                            //    cvInventory.setAlpha(0.5f);
                            //    cvInventory.setEnabled(false);
                            //} else {
                            //cvInventory.setAlpha(1.f);
                            //cvInventory.setEnabled(true);
                            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
                                cvInventory.setAlpha(0.5f);
                                cvInventory.setEnabled(false);
                            } else {
                                cvInventory.setAlpha(1.0f);
                                cvInventory.setEnabled(true);
                            }
                            //}
                        } else {
                            //cvInventory.setAlpha(1.f);
                            //cvInventory.setEnabled(true);
                            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
                                cvInventory.setAlpha(0.5f);
                                cvInventory.setEnabled(false);
                            } else {
                                cvInventory.setAlpha(1.0f);
                                cvInventory.setEnabled(true);
                            }
                        }




                        if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan)) > 0) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                        }
                        else {

                            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                                cvSettlement.setAlpha(0.5f);
                                cvSettlement.setEnabled(false);
                                cvEndDay.setAlpha(1.f);
                                cvEndDay.setEnabled(true);
                            }
//                            else if (!StartEndDayProcessSharedPref.getSettFrom().equals("A")) {
//                                cvSettlement.setAlpha(0.5f);
//                                cvSettlement.setEnabled(false);
//                            }
                            else {
                                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    cvSettlement.setAlpha(1.0f);
                                    cvSettlement.setEnabled(true);
                                    if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                        cvEndDay.setAlpha(1.f);
                                        cvEndDay.setEnabled(true);
                                    }else {
                                        cvEndDay.setAlpha(0.5f);
                                        cvEndDay.setEnabled(false);
                                    }
                                }else {
                                    cvSettlement.setAlpha(0.5f);
                                    cvSettlement.setEnabled(false);
                                }
                            }
                            //cvSettlement.setAlpha(1.0f);
                            //cvSettlement.setEnabled(true);

                        }

                        if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan)) > 0) {
                            cvKPI.setAlpha(0.5f);
                            cvKPI.setEnabled(false);
                        }
                        else {

                            cvKPI.setAlpha(1.f);
                            cvKPI.setEnabled(true);
                        }
                        if((Integer.parseInt(pkeyVantovan)) > 0 || (Integer.parseInt(pKeyInVanToVan)) > 0) {
                            cvEndDay.setAlpha(0.5f);
                            cvEndDay.setEnabled(false);
                        }else {

                            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                                cvEndDay.setAlpha(1.f);
                                cvEndDay.setEnabled(true);
                            }else {
                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    cvEndDay.setAlpha(1.f);
                                    cvEndDay.setEnabled(true);
                                } else {
                                    cvEndDay.setAlpha(0.5f);
                                    cvEndDay.setEnabled(false);
                                }
                            }
                        }



                    }
                }


////
            } else {
                cvStartDay.setAlpha(1.f);
                cvStartDay.setEnabled(true);
                cvInventory.setAlpha(0.5f);
                cvKPI.setAlpha(0.5f);
                cvSettlement.setAlpha(0.5f);
                cvCustomer.setAlpha(0.5f);
                cvEndDay.setAlpha(0.5f);
                cvInventory.setEnabled(false);
                cvKPI.setEnabled(false);
                cvSettlement.setEnabled(false);
                cvCustomer.setEnabled(false);
                cvEndDay.setEnabled(false);

                rlStartDate.setVisibility(View.GONE);



            }
        }
    }

    private void checkAppIsUpToDate() {
//        checkWriteReadPermission();
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.autoUpdatePHP)
                    .setKeys(Constants.autoUpdateRequestKeys)
                    .setValues(new String[]{"S",getString(R.string.datakey),LoginSharedPref.getRouteId()})
                    .setTag(Constants.autoUpdateTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getResources().getString(R.string.alert))
                    .setDescription(getResources().getString(R.string.No_internet_connection))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .isCancelable(true)
                    .setListener(this)
                    .setTag("")
                    .show();
        }
    }

    private void checkAllPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            if (!Environment.isExternalStorageManager()) {
                if (!storagesettflag) {
                    showStorageSettingDialog();
                }
            }
            Dexter.withContext(this)
                    .withPermissions(Manifest.permission.READ_MEDIA_IMAGES,
                            Manifest.permission.ACCESS_FINE_LOCATION).withListener(new MultiplePermissionsListener() {
                @Override
                public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {

                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
                        // Permissions granted
                    }
                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {

                    }
                }

                @Override
                public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
                    permissionToken.continuePermissionRequest();
                }
            })
                    .withErrorListener(new PermissionRequestErrorListener() {
                        @Override
                        public void onError(DexterError dexterError) {

                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
                        }
                    }).onSameThread().check();
        } else {
            Dexter.withContext(this)
                    .withPermissions(Manifest.permission.READ_MEDIA_IMAGES,
                            Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.ACCESS_FINE_LOCATION).withListener(new MultiplePermissionsListener() {
                @Override
                public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {

                    if (multiplePermissionsReport.areAllPermissionsGranted()) {
                        // Permissions granted
                    }
                    if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {

                    }
                }

                @Override
                public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
                    permissionToken.continuePermissionRequest();
                }
            })
                    .withErrorListener(new PermissionRequestErrorListener() {
                        @Override
                        public void onError(DexterError dexterError) {

                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
                        }
                    }).onSameThread().check();
        }
    }

    private void cast() {

        cvStartDay = findViewById(R.id.cv_start_day_home);
        cvInventory = findViewById(R.id.cv_inventory_home);
        cvCustomer = findViewById(R.id.cv_customer_home);
        cvSettlement = findViewById(R.id.cv_settlement_home);
        cvKPI = findViewById(R.id.cv_action_history_home);
        cvEndDay = findViewById(R.id.cv_end_day_home);
        ivLogOut = findViewById(R.id.iv_log_out);
        ivManualDownload = findViewById(R.id.iv_manual_download);
        ivlogUpload = findViewById(R.id.iv_sync_hm);
//        ivlogUpload = findViewById(R.id.iv_sync);
        ivBellNotification = findViewById(R.id.iv_notification_home);
        ivNotificationDot = findViewById(R.id.iv_blue_dot_home);
        tvVersionNumber = findViewById(R.id.tv_version_number);
        tvStartDayTime = findViewById(R.id.tv_start_day_time);
        rlStartDate = findViewById(R.id.rl_date);
        //TextView speedTextView = findViewById(R.id.speedTextView);
        ivMenu = findViewById(R.id.iv_menu_home);
        ivLogo = findViewById(R.id.iv_logo_home);
        pbMasterDownloadApp = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.const_home_parent));
        customVolleyRequest = new CustomVolleyRequest(this);
        pbDataSync = new ProgressBar(this);
        progressBar = new ProgressBar(HomeActivity.this);
        languageManager = new LanguageManager(this);
        pbMasterDownload = new ProgressBar(HomeActivity.this);
        pbUploadLogFile = new ProgressBar(HomeActivity.this);
        pbDownloadDatabase = new ProgressBar(HomeActivity.this);
        mHandler = new IncomingMessageHandler();
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.anim_item);

    }

    private void getNotificationdata() {

        try {


            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + NotificationPHP)
                        .setListener(this)
                        .setKeys(NotificationRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                        .setTag(NotificationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                //        getResources().getString(R.string.ok), "", "");

                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception ex)
        {

        }
    }

    private void getSettlmentStatusNew() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + SelLoadOutSettlementStatusNewPHP)
                    .setListener(this)
                    .setKeys(SelLoadOutSettlementStatusNewKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                    .setTag(SelLoadOutSettlementStatusNewTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {

            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getSettlmentStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + SelLoadOutSettlementStatusPHP)
                    .setListener(this)
                    .setKeys(SelLoadOutSettlementStatusKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                    .setTag(SelLoadOutSettlementStatusTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {

            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getNotificationDataCusExit() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + NotificationPHP)
                .setListener(this)
                .setKeys(NotificationRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                .setTag(NotificationCETag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

    }
    private void CustomerExit() {

        if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
            if(LoginSharedPref.getRouteType().equals("DO")){
                Intent intent = new Intent(HomeActivity.this, InventoryHomeDynamicActivity.class);
                startActivity(intent);
            }
            else {
                Intent intent = new Intent(HomeActivity.this, InventoryDynamicActivity.class);
                startActivity(intent);
            }
//            Intent intent = new Intent(HomeActivity.this, InventoryDynamicActivity.class);
//            startActivity(intent);
        } else {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {

                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }

    }

    private void
    listeners() {

        cvStartDay.setOnClickListener(view -> {
            cvStartDay.startAnimation(fadeInAnimation);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_BACKGROUND_LOCATION) != PackageManager.PERMISSION_GRANTED) {

                    showLocSettingDialog();
                }
//                else if(ContextCompat.checkSelfPermission(this, Manifest.permission.MANAGE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED){
//                    showStorageSettingDialog();
//                }
                else {
                    if (StartEndDayProcessSharedPref.getIsStartDay()) {

                    } else {
                        checkAppIsUpToDate();

                    }
                }
            } else {
                if (StartEndDayProcessSharedPref.getIsStartDay()) {

                } else {
                    checkAppIsUpToDate();

                }
            }


//            if (StartEndDayProcessSharedPref.getIsStartDay()) {
//
//            } else {
//                checkAppIsUpToDate();
//
//            }
        });
        cvInventory.setOnClickListener(v -> {
            cvInventory.startAnimation(fadeInAnimation);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                if(LoginSharedPref.getRotIsunload().equals("Y")) {
                    checkOpeningStock();
                }
                else {
                     getNotificationDataCusExit();
                }
            }else{
                CustomerExit();
            }

        });

        cvCustomer.setOnClickListener(v -> {
            cvCustomer.startAnimation(fadeInAnimation);
            CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
            if (status1.isConnected() != null) {
                if(LoginSharedPref.getRotIsunload().equals("Y")) {
                    checkOpeningStock();
                }
                else
                {
                    String isCustomerExits = CustomerTableAdapter.isCustomerExits();
                    if (isCustomerExits.equals("1")) {
                        if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                            if (StartEndDayProcessSharedPref.getIsStartDay()) {
                                if (!StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                    if(LoginSharedPref.getRouteType().equals("SL") && LoginSharedPref.getRotVanstockChecking().equals("Y")){
                                        ArrayList<StockDataModel> StockList = new ArrayList<>();
                                        StockList = StockTableAdapter.getStockDataChecking();
                                        if(StockList.size() == 0){
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                                                    "", "", null);
                                        }
                                        else{
                                            if (status.isConnected() != null) {
                                                // progressBar.show();
                                                //downloadDelivery();
                                                Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);


                                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                startActivity(intent);


                                            } else {

                                                Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);
                                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                startActivity(intent);
                                            }
                                        }
                                    }
                                    else {
                                        if (status.isConnected() != null) {
                                            // progressBar.show();
                                            //downloadDelivery();
                                            Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);


                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                            startActivity(intent);


                                        } else {

                                            Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                            startActivity(intent);
                                        }
                                    }
                                } else {
                                    new CustomAlertDialog.Builder()
                                            .with(this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Settlement_is_done))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText("")
                                            .isCancelable(true)
                                            .setListener(this)
                                            .setTag("")
                                            .show();
                                }


                            } else {
                                new CustomAlertDialog.Builder()
                                        .with(this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText("")
                                        .isCancelable(true)
                                        .setListener(this)
                                        .setTag("collection")
                                        .show();
                            }
                        } else {
                            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                            if (status.isConnected() != null) {

                                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();

                            } else {
                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                            }
                        }
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_customer_master_Please_download_customer_master_again),
                                getResources().getString(R.string.ok), "", "");
                    }
                }
            }else{
                String isCustomerExits = CustomerTableAdapter.isCustomerExits();
                if (isCustomerExits.equals("1")) {
                    if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                        if (StartEndDayProcessSharedPref.getIsStartDay()) {
                            if (!StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                if(LoginSharedPref.getRouteType().equals("SL") && LoginSharedPref.getRotVanstockChecking().equals("Y")){
                                    ArrayList<StockDataModel> StockList = new ArrayList<>();
                                    StockList = StockTableAdapter.getStockDataChecking();
                                    if(StockList.size() == 0){
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                                                "", "", null);
                                    }
                                    else{
                                        if (status.isConnected() != null) {
                                            // progressBar.show();
                                            //downloadDelivery();
                                            Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);


                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                            startActivity(intent);


                                        } else {

                                            Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);
                                            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                            startActivity(intent);
                                        }
                                    }
                                }
                                else {
                                    if (status.isConnected() != null) {
                                        // progressBar.show();
                                        //downloadDelivery();
                                        Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);


                                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                        startActivity(intent);


                                    } else {

                                        Intent intent = new Intent(HomeActivity.this, CustomerListActivity.class);
                                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                        startActivity(intent);
                                    }
                                }
                            } else {
                                new CustomAlertDialog.Builder()
                                        .with(this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Settlement_is_done))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText("")
                                        .isCancelable(true)
                                        .setListener(this)
                                        .setTag("")
                                        .show();
                            }


                        } else {
                            new CustomAlertDialog.Builder()
                                    .with(this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText("")
                                    .isCancelable(true)
                                    .setListener(this)
                                    .setTag("collection")
                                    .show();
                        }
                    } else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {

                            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                            manual.checkThenInsertMasterPHPTagsToDB();

                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_customer_master_Please_download_customer_master_again),
                            getResources().getString(R.string.ok), "", "");
                }
            }


        });

        cvSettlement.setOnClickListener(view -> {

            cvSettlement.startAnimation(fadeInAnimation);
            registerReceiver(broadcast_reciever, new IntentFilter("home"));
//            EmployeeCodeSettlementFragment employeeCodeSettlementFragment = new EmployeeCodeSettlementFragment();
//            employeeCodeSettlementFragment.show(getSupportFragmentManager(), "MenuAlert");
            if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                if (StartEndDayProcessSharedPref.getIsStartDay()) {
                    if (!StartEndDayProcessSharedPref.getIsSettlementDone()) {

//                        getSettlmentStatus();
                        ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                        if (onGoingTransaction_list.size() > 0) {

                            new CustomAlertDialog.Builder()
                                    .with(HomeActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText("")
                                    .setTag("")
                                    .setListener(HomeActivity.this)
                                    .isCancelable(false)
                                    .show();
                        } else {


                                if(StartEndDayProcessSharedPref.getAppProcessComplete()){
//                                    if(LoginSharedPref.getIsEndrosementEnabled().equals("Y")) {
//                                        getEndorsementStatus();
//                                    }
//                                    else {
                                        getSettlmentStatus();
//                                    }
                                }
                                else {
                                    ArrayList<StockDataModel> onGoingLoadOut_list = new ArrayList<>();
                                    // onGoingLoadOut_list = StockTableAdapter.getAllItems();
                                    onGoingLoadOut_list = StockTableAdapter.getAllItemstock();
                                    ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                                    BadStockList = BadStockTableAdapter.getAllItems();
                                    if (onGoingLoadOut_list.size() > 0 || BadStockList.size() > 0) {
                                        new CustomAlertDialog.Builder()
                                                .with(this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.There_is_pending_data_in_load_out))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText("")
                                                .setTag("")
                                                .setListener(this)
                                                .isCancelable(false)
                                                .show();
                                    } else {

//                                        AppProcessDialogFragment endDayDialog = new AppProcessDialogFragment();
//                                        Bundle bundle2 = new Bundle();
//                                        bundle2.putString("geoCode", GeoCodeStart);
//                                        endDayDialog.setArguments(bundle2);
//                                        endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");

                                        //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.app_process_not_completed),
                                        //        getResources().getString(R.string.ok), getResources().getString(R.string.Discard), "AppProcessSettlement");
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.app_process_not_completed_do_from_menu),
                                                getResources().getString(R.string.ok), getResources().getString(R.string.Discard), "AppProcessSettlement");

                                    }
                                }

                        }



                    } else {

                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(getResources().getString(R.string.Settlement_is_done))
                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                .setNegativeButtonText("")
                                .isCancelable(true)
                                .setListener(this)
                                .setTag("")
                                .show();
                    }

                } else {
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setNegativeButtonText("")
                            .isCancelable(true)
                            .setListener(this)
                            .setTag("collection")
                            .show();
                }
                ///////////////////////////////
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {

                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                    manual.checkThenInsertMasterPHPTagsToDB();

                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            }
        });

        cvEndDay.setOnClickListener(view -> {
            cvEndDay.startAnimation(fadeInAnimation);
            CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
            if (status1.isConnected() != null) {
                callTransferInHeaderPhp("endDay");
            }
            else {
                if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                    if (StartEndDayProcessSharedPref.getIsStartDay()) {
                        getSettlmentStatusNew();


                    } else {
                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                .isCancelable(true)
                                .setListener(this)
                                .setTag("collection")
                                .show();
                    }
                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {

                        ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                        manual.checkThenInsertMasterPHPTagsToDB();

                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
                }
            }

        });
        cvKPI.setOnClickListener(v -> {
            cvKPI.startAnimation(fadeInAnimation);
            CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
            if (status1.isConnected() != null) {
                callTransferInHeaderPhp("kpi");
            }
            else{
                if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                    if(LoginSharedPref.getRouteType().equals("SL")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
                        startActivity(intent);
                    }else if(LoginSharedPref.getRouteType().equals("OR")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                        startActivity(intent);
                    }else if(LoginSharedPref.getRouteType().equals("OA")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                        startActivity(intent);
                    }else if(LoginSharedPref.getRouteType().equals("AR")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                        startActivity(intent);
                    }else if(LoginSharedPref.getRouteType().equals("MER")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                        startActivity(intent);
                    }else if(LoginSharedPref.getRouteType().equals("FS")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIService.class);
                        startActivity(intent);
                    }else if(LoginSharedPref.getRouteType().equals("DL")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                        startActivity(intent);
                    }
                    else if(LoginSharedPref.getRouteType().equals("OD")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);

                        startActivity(intent);
                    }
                    else if(LoginSharedPref.getRouteType().equals("DO")) {
                        Intent intent = new Intent(HomeActivity.this, LmdKpiActivity.class);
                        intent.putExtra("frompage", "outsideCustomer");
                        intent.putExtra("customer_id", "0");
                        startActivity(intent);
                    }

                } else {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {

                        ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                        manual.checkThenInsertMasterPHPTagsToDB();

                    } else {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                    }
                }
            }
        });
        ivBellNotification.setOnClickListener(v -> {
            ivBellNotification.startAnimation(fadeInAnimation);
            Intent intent = new Intent(HomeActivity.this, NotificationActivity.class);
            startActivity(intent);
        });
        ivMenu.setOnClickListener(view -> {
            ivMenu.startAnimation(fadeInAnimation);
            MenuFragment menuDialog = new MenuFragment();
            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
        });

//        ivManualDownload.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
//                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
//                if (onGoingTransaction_list.size() > 0) {
//
//                    new CustomAlertDialog.Builder()
//                            .with(HomeActivity.this)
//                            .setTitle("Alert")
//                            .setDescription("Already " + CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " is in progress")
//                            .setPositiveButtonText("Ok")
//                            .setNegativeButtonText("")
//                            .setTag("")
//                            .setListener(HomeActivity.this)
//                            .isCancelable(false)
//                            .show();
//                } else {
//                    showAlertDialog("", "Do you want to perform manual downloading?", "Yes", "No", "manualDownload");
//                }
//            }
//        });

//        ivlogUpload.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                showAlertDialog("", "Do you want to upload log file?", "Yes", "No", "uploadLog");
//            }
//        });
//
//        ivLogOut.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                showAlertDialog("", "Do you want to logout?", "Yes", "No", "logout");
//
//            }
//        });
        ivMenu.setOnClickListener(view -> {
            ivMenu.startAnimation(fadeInAnimation);
            MenuFragment menuDialog = new MenuFragment();
            menuDialog.show(getSupportFragmentManager(), "MenuAlert");
        });
    }

    private void initView() {
//        tvVersionNumber.setText(versionLabeling);
        tvVersionNumber.setText(LoginSharedPref.getPlatform() + "_v" + BuildConfig.VERSION_NAME);
        File root = new File(getApplicationContext().getExternalFilesDir(null) + "/SFA");
        if (!root.exists()) {
            root.mkdirs();
        }

    }

    private void registerBroadcastListener() {
        if (!StartEndDayProcessSharedPref.getIsStartDay()) {
            LocalBroadcastManager.getInstance(this).registerReceiver(aLBReceiver,
                    new IntentFilter("startday"));

        }
    }

    @Override
    public void onStartDayComplete() {
    }

    @Override
    public void onEndDayComplete() {
//        showAlertDialog("", "End day successfully done",
//                "Ok", "", "endDay");
        if(LoginSharedPref.getIsTracking().equals("Y")) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                Intent serviceIntent = new Intent(HomeActivity.this, LocationForegroundService.class);
                ContextCompat.startForegroundService(HomeActivity.this, serviceIntent);
            }
        }
        deleteAllDataFromDatabase();
        LogFile logFile = new LogFile(this);
        logFile.deleteLogFile();


        onResume();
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
    private void Logout(){
        deleteAllDataFromDatabase();
        LogFile logFile = new LogFile(this);
        logFile.deleteLogFile();
        StartEndDayProcessSharedPref.clearSharedPreferences();
        LoginSharedPref.clearSharedPreferences();
        Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("logout")) {
            if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                deleteAllDataFromDatabase();
                LogFile logFile = new LogFile(this);
                logFile.deleteLogFile();
                StartEndDayProcessSharedPref.clearSharedPreferences();
                LoginSharedPref.clearSharedPreferences();
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                showAlertDialog("", getResources().getString(R.string.End_day_is_not_done), getResources().getString(R.string.ok), "", "");
            }
        }
        else if (String.valueOf(tag).equals("manualDownload")) {

            //Previous data upload before downloading
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {

                LogFile logFile = new LogFile(this);
                if(logFile != null) {
                    logFile.generateHeadLineLog("Manual download Started");
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                }
                StartDayPhps();
//                DataSynchronizing dataSynchronizing = new DataSynchronizing(HomeActivity.this, "manualDownload", HomeActivity.activity);
//                dataSynchronizing.callAllOfflineData();
            } else {

                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }

        }
        else if (String.valueOf(tag).equals("uploadLog")) {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {


            logFileUpload();
//            } else {
//                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                //        getResources().getString(R.string.ok), "", "");
//
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//            }
        }
        else if (String.valueOf(tag).equals("auto_update_failed")) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                startDayFlag="Y";
                checkWriteReadPermission();
            }
        }
        else if (String.valueOf(tag).equals("processComplete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                // progressBar.setCancelable(false);
                // progressBar.show();
                //logFileUpload();
                AppProcessComplete();
            } else {

                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        else if (String.valueOf(tag).equals("TestPrint")) {
            try {


                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetailsBoth("'RP','DP'"));
                if (printerlist.size() >= 1) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription("Test Printing...");
                    progressBar.show();
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                        PrintMIP480 print = new PrintMIP480(HomeActivity.this, "", "", HomeActivity.activity, "duplicate", printerlist.get(0).getMacID(), "TestPrint",printerlist.get(0).getPrinterModel());
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(HomeActivity.this, path, macAdd, "van", "", "", "");
//                        printer.print();
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_DP_Added),
                            getResources().getString(R.string.ok), "", "", null);
                }
            }
            catch (Exception ex)
            {
                showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(),
                        getResources().getString(R.string.ok), "", "", null);
            }
        }
        else if (String.valueOf(tag).equals("AppProcessSettlement")) {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//
//                AppProcessCompleteSettlement();
//            } else {
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//            }
        }

//        else if (String.valueOf(tag).equals("endDay")) {
////            StartEndDayProcessSharedPref.clearSharedPreferences();
////            this.deleteDatabase(DatabaseHelper.DB_PATH);
//            deleteAllDataFromDatabase();
//
//        }
        else if (String.valueOf(tag).equals("update")) {
//            String url = (String) supplementaryValues;
//            if (url.length() != 0) {
//                Intent viewIntent =
//                        new Intent("android.intent.action.VIEW",
//                                Uri.parse(url));
//                startActivity(viewIntent);
//            } else {
//                finish();
//                System.exit(0);
//            }
            if (Build.VERSION.SDK_INT > Build.VERSION_CODES.Q) {
                if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
                    checkWriteReadPermission();
                } else {
                    String url = (String) supplementaryValues;

                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
                    if (file.exists()) {
//                        deleteAllDataFromDatabase();
//                        LogFile logFile = new LogFile(this);
//                        logFile.deleteLogFile();
                        pbMasterDownloadApp.setDescription(getResources().getString(R.string.download_in_progress));
                        pbMasterDownloadApp.setCancelable(false);
                        this.pbMasterDownloadApp.show();
                        deleteApkFileAfterInstall(url);
                    } else {
                        downloadFile(url);
                    }
                }
            }
        }
        else if (String.valueOf(tag).equals("CusExit")){
            if (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")){}
            else{
            CustomerExit();}
        } //else If condition Added by Arya 30Ap24
        else if (String.valueOf(tag).equals("download")) {
            Intent intent = new Intent(HomeActivity.this, VanStockActivity.class);
            intent.putExtra("loh_Id",loh_Id);
            intent.putExtra("Status",Status);
            startActivity(intent);

        }
        else if (String.valueOf(tag).equals("import")) {

            importDatabaseApproval();
        }
    }
    private void downloadFile(String url) {
        if(!pbMasterDownloadApp.isShowing()){
            pbMasterDownloadApp.setDescription(getResources().getString(R.string.download_in_progress));
            pbMasterDownloadApp.setCancelable(false);
            this.pbMasterDownloadApp.show();
        }

        DownloadManager downloadManager = (DownloadManager) getSystemService(DOWNLOAD_SERVICE);

        //Uri uri = Uri.parse("http://prod_portal.freshexpressint.com:90/UploadFiles/AppRelease/120.apk"); // Replace with your APK URL
        Uri uri = Uri.parse(url); // Replace with your APK URL

        DownloadManager.Request request = new DownloadManager.Request(uri);

        // Set destination path to External Public Downloads directory
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOCUMENTS, "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
        // Enqueue the download
        downloadId = downloadManager.enqueue(request);

        // BroadcastReceiver to handle download completion
        onComplete = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                long id = intent.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
                if (id == downloadId) {
                    if (pbMasterDownloadApp != null && pbMasterDownloadApp.isShowing() && !(isFinishing()))
                        pbMasterDownloadApp.dismiss();
//                    Logout();
//                    // The download with this ID is complete
//                    // Perform any post-download operations here
//                    instalApp();

                    // Verify download status
                    DownloadManager.Query query = new DownloadManager.Query();
                    query.setFilterById(downloadId);
                    Cursor cursor = downloadManager.query(query);
                    if (cursor.moveToFirst()) {
                        int columnIndex = cursor.getColumnIndex(DownloadManager.COLUMN_STATUS);
                        if (DownloadManager.STATUS_SUCCESSFUL == cursor.getInt(columnIndex)) {
//                            Logout();
                            // The download with this ID is complete
                            // Perform any post-download operations here
                            instalApp();
                        } else {

                            if (languageManager.getLang().equals("en")) {
                                showAlertDialog("Alert", "download failed, do yo want to proceed  with existing apk", getResources().getString(R.string.yes), getResources().getString(R.string.no), "auto_update_failed");
                            } else {
                                showAlertDialog("Alert", "فشل التحميل الخاص، هل تريد متابعة ملف APK الموجود", getResources().getString(R.string.no), getResources().getString(R.string.yes), "auto_update_failedA");
                            }               }
                    }
                    cursor.close();
                } else {
                    showAlertDialog("Alert", "download failed", "OK", "", "");
                }
            }
        };

        registerReceiver(onComplete, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE), Context.RECEIVER_EXPORTED);
    }

    private void instalApp(){
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
        Uri apkUri;
        if(file.exists()) {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                apkUri = FileProvider.getUriForFile(this, getApplicationContext().getPackageName() + ".fileprovider", file);
            } else {
                apkUri = Uri.fromFile(file);
            }

            Intent intent = new Intent(Intent.ACTION_VIEW);
            intent.setDataAndType(apkUri, "application/vnd.android.package-archive");
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
//            startActivityForResult(intent, 101);

            //deleteApkFileAfterInstall();


        }
        else {
            showAlertDialog("Alert", "file not found", "OK", "", "");
        }
    }
    private void deleteApkFileAfterInstall(String url) {
        final File apkFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (apkFile.exists()) {
                    boolean isDeleted = apkFile.delete();
                    if (isDeleted) {
                        downloadFile(url);
                        // File deleted successfully
                    } else {
                        // File deletion failed
                    }
                } else {
                    downloadFile(url);
                    // File doesn't exist
                }
                startDayFlag="Y";
            }
        }, 5000); // Delay deletion for 5 seconds (adjust as needed)
    }

    private void deleteAllDataFromDatabase() {
        Date c = Calendar.getInstance().getTime();
        SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
        String formattedDate = df.format(c);
        this.deleteDatabase(DatabaseHelper.DB_PATH);
        StartEndDayProcessSharedPref.clearSharedPreferences();
//        File PrevRoot = new File(this.getExternalFilesDir(null) + "/SFAAPP/LogFile/" + formattedDate + ".txt");
        File PrevRoot = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFAAPP/LogFile/" + formattedDate + ".txt");
        if (PrevRoot.exists()) {
            PrevRoot.delete();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("logoutA")) {
            if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                deleteAllDataFromDatabase();
                LogFile logFile = new LogFile(this);
                logFile.deleteLogFile();
                StartEndDayProcessSharedPref.clearSharedPreferences();
                LoginSharedPref.clearSharedPreferences();
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                showAlertDialog("", getResources().getString(R.string.End_day_is_not_done), getResources().getString(R.string.ok), "", "");
            }
        }
        else if (String.valueOf(tag).equals("manualDownloadA")) {

            //Previous data upload before downloading
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                StartDayPhps();
//
//                DataSynchronizing dataSynchronizing = new DataSynchronizing(HomeActivity.this, "manualDownload", HomeActivity.activity);
//                dataSynchronizing.callAllOfflineData();
            } else {

                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }

        }
        else if (String.valueOf(tag).equals("uploadLogA")) {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                pbUploadLogFile.setCancelable(false);
//                pbUploadLogFile.setTitle("Please wait");
//                pbUploadLogFile.setDescription(getResources().getString(R.string.uploading_files));
//                pbUploadLogFile.show();

            logFileUpload();
//            } else {
//                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                //        getResources().getString(R.string.ok), "", "");
//
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//            }
        }
        else if (String.valueOf(tag).equals("auto_update_failedA")) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                startDayFlag="Y";
                checkWriteReadPermission();
            }
        }
        else if (String.valueOf(tag).equals("processCompleteA")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                // progressBar.setCancelable(false);
                // progressBar.show();
                //logFileUpload();
                AppProcessComplete();
            } else {
                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                //        getResources().getString(R.string.ok), "", "");

                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        else if (String.valueOf(tag).equals("TestPrintA")) {

        }
        else if (String.valueOf(tag).equals("importA")) {

            importDatabaseApproval();

        }

    }

    private void checkThenInsertMasterPHPTagsToDB() {

        initMasterProgressBar();
        if (Variables.getMasterDataTags().length != PHPMasterDataTableAdapter.getTableCount()) {
            PHPMasterDataTableAdapter.insertMissingMasterPHP(Variables.getMasterDataTags());
        }
        checkEveryMasterDataIsCalled();

    }

    private void initMasterProgressBar() {


        pbMasterDownload.setTitle(getResources().getString(R.string.Data_Synchronization));
        pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_master_list));
        pbMasterDownload.setCancelable(false);
        this.pbMasterDownload.show();
    }

    private void checkEveryMasterDataIsCalled() {
        if (PHPMasterDataTableAdapter.getNotCalledPHPCount() > 0) {
            masterPhpCount = 0;
            masterPHPList = PHPMasterDataTableAdapter.getNotCalledMasterPHPList();

            for (String tag : masterPHPList) {
                Loggable.d("masterPHPList : " + tag);
            }

            handlePendingMasterPHPCalls();
        } else {
            if (pbMasterDownload != null && pbMasterDownload.isShowing())
                pbMasterDownload.dismiss();
        }
    }

    private void handlePendingMasterPHPCalls() {
        if (masterPhpCount < masterPHPList.length) {
            callNextMasterPHP(masterPHPList[masterPhpCount]);
        } else {
            if (pbMasterDownload != null && pbMasterDownload.isShowing())
                pbMasterDownload.dismiss();

            Toast.makeText(this, getResources().getString(R.string.Master_syncing_completed), Toast.LENGTH_SHORT).show();
        }
    }

    private void callNextMasterPHP(String tag) {

        switch (tag) {
            case routeCustomerTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customers));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + routeCustomerPHP)
                        .setListener(this)
                        .setKeys(routeCustomerRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(routeCustomerTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("rcs_Signature,rcs_IsSignatureInvoice,rcs_IsSignatureAR")
                        .start();
            }
            break;
            case GetTransactionTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customers));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetTransactionPHP)
                        .setListener(this)
                        .setKeys(GetTransactionKeys)
                        .setValues(new String[]{

                        })
                        .setTag(GetTransactionTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;
            case GetCusDocExpiryTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.SyncingExpiry));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetCusDocExpiryPHP)
                        .setListener(this)
                        .setKeys(GetCusDocExpiryRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId()
                        })
                        .setTag(GetCusDocExpiryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("")
                        .start();
            }
            break;

            case customerItemUOMTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + customerItemUOMPHP)
                        .setListener(this)
                        .setKeys(customerItemUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(customerItemUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case routeItemsUOMTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_route_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + routeItemsUOMPHP)
                        .setListener(this)
                        .setKeys(routeItemsUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(routeItemsUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case suggestedLoadReqTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_suggested_loadreq_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + suggestedLoadReqPHP)
                        .setListener(this)
                        .setKeys(suggestedLoadReqRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(suggestedLoadReqTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case itemsUOMTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_route_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + itemsUOMPHP)
                        .setListener(this)
                        .setKeys(itemsUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(itemsUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case routeItemsSelUOMTag: {
                Log.d("rot", LoginSharedPref.getRouteId());
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_route_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + routeItemsSelUOMPHP)
                        .setListener(this)
                        .setKeys(routeItemsSelUOMRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(routeItemsSelUOMTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case categoryTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_category_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + categoryPHP)
                        .setListener(this)
                        .setKeys(categoryRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(categoryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case subCategoryTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_sub_category_items));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + subCategoryPHP)
                        .setListener(this)
                        .setKeys(subCategoryRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(subCategoryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentOrdersTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_recent_orders));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + RecentOrdersPHP)
                        .setListener(this)
                        .setKeys(RecentOrdersRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(RecentOrdersTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentSalesTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_recent_sales));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + RecentSalesPHP)
                        .setListener(this)
                        .setKeys(RecentSalesRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(RecentSalesTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentOrderDeliveryHeaderTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_recent_order_delivery_header));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + RecentOrderDeliveryHeaderPHP)
                        .setListener(this)
                        .setKeys(RecentOrderDeliveryHeaderRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(RecentOrderDeliveryHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case RecentOrderDeliveryDetailTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_recent_order_delivery_detail));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + RecentOrderDeliveryDetailPHP)
                        .setListener(this)
                        .setKeys(RecentOrderDeliveryDetailRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(RecentOrderDeliveryDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case reasonTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_reason_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + reasonPHP)
                        .setListener(this)
                        .setKeys(reasonRequestKeys)
                        .setValues(new String[]{
                                //   LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(reasonTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case returnItemsTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_return_items_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + returnItemsPHP)
                        .setListener(this)
                        .setKeys(returnItemsRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(returnItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case SalesPromoAssignItemTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_return_promo_assign_items_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + SalesPromoAssignItemPHP)
                        .setListener(this)
                        .setKeys(SalesPromoAssignItemRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(SalesPromoAssignItemTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case FocTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_foc_items_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + FocPHP)
                        .setListener(this)
                        .setKeys(FocRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(FocTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case Constants.arCollectionMasterTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_AR_collections));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + arCollectionMasterPHP)
                        .setListener(this)
                        .setKeys(arCollectionMasterRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(arCollectionMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case BankMasterTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Bank_Lists));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + BankMasterPHP)
                        .setListener(this)
                        .setKeys(BankMasterRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(BankMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case BrandTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Brand_Lists));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + BrandPHP)
                        .setListener(this)
                        .setKeys(BrandRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(BrandTag)
                        .setLogfile(true)
                        .setExcludePrinting("brd_Image")
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case ProductLocationTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Location_Lists));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + ProductLocationPHP)
                        .setListener(this)
                        .setKeys(ProductLocationRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(ProductLocationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case productUomMasterTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Product_UOM));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + productUomMasterPHP)
                        .setListener(this)
                        .setKeys(productUomMasterRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(productUomMasterTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case PromotionTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Promotion_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + PromotionPHP)
                        .setListener(this)
                        .setKeys(PromotionRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(PromotionTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case PromoQualificationTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Promotion_Qualification_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + PromoQualificationPHP)
                        .setListener(this)
                        .setKeys(PromoQualificationRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(PromoQualificationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case PromoAssignmentTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Promotion_Assignment_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + PromoAssignmentPHP)
                        .setListener(this)
                        .setKeys(PromoAssignmentRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(PromoAssignmentTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case PromoRangeTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Promotion_Range_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + PromoRangePHP)
                        .setListener(this)
                        .setKeys(PromoRangeRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(PromoRangeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case PreLoadRequestTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Previous_Load_Request_details));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + PreLoadRequestPHP)
                        .setListener(this)
                        .setKeys(PreLoadRequestRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(PreLoadRequestTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case AppConfigTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_App_Configuration));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + AppConfigPHP)
                        .setListener(this)
                        .setKeys(AppConfigRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(AppConfigTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case CusMapHeaderTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Cus_Map_Header));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + CusMapHeaderPHP)
                        .setListener(this)
                        .setKeys(CusMapHeaderRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(CusMapHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            case CusMapDetailTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Cus_Map_Detail));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + CusMapDetailPHP)
                        .setListener(this)
                        .setKeys(CusMapDetailRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(CusMapDetailTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case typeTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Type_Lists));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + typePHP)
                        .setListener(this)
                        .setKeys(typeRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)
                        })
                        .setTag(typeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;

            case areaTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Area_Lists));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + areaPHP)
                        .setListener(this)
                        .setKeys(areaRequestKeys)
                        .setValues(new String[]{getString(R.string.datakey)
                        })
                        .setTag(areaTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
            break;
            //Merchandising
            case selBrochureTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_brochure));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + selBrochurePHP)
                        .setListener(this)
                        .setKeys(selBrochureRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(selBrochureTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case cusTaskTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_task));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + cusTaskPHP)
                        .setListener(this)
                        .setKeys(cusTaskRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(cusTaskTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("cst_ReferenceImage")
                        .start();

            }
            break;

            case CompetitorBrandTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_competitor_brand));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + CompetitorBrandPHP)
                        .setListener(this)
                        .setKeys(CompetitorBrandRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(CompetitorBrandTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case customerSurveyTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Customer_Survey));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + customerSurveyPHP)
                        .setListener(this)
                        .setKeys(customerSurveyRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(customerSurveyTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case assetsSurveyTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_asset));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + assetsSurveyPHP)
                        .setListener(this)
                        .setKeys(assetsSurveyRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(assetsSurveyTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case customerCoolersTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_asset));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + customerCoolersPHP)
                        .setListener(this)
                        .setKeys(customerCoolersRequestKeys)
                        .setValues(new String[]{
                                LoginSharedPref.getRouteId(),
                                getString(R.string.datakey)
                        })
                        .setTag(customerCoolersTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

            case InnerLocationsTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_inner_locations));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + InnerLocationsPHP)
                        .setListener(this)
                        .setKeys(InnerLocationsRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(InnerLocationsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            case competitorsTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_competitors));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + competitorsPHP)
                        .setListener(this)
                        .setKeys(competitorsRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(competitorsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;
            case competitorActivityTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_competitors_activities));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + competitorActivityPHP)
                        .setListener(this)
                        .setKeys(competitorActivityRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(competitorActivityTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;


            case complaintsTag: {
                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_complaints));
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + complaintsPHP)
                        .setListener(this)
                        .setKeys(complaintsRequestKeys)
                        .setValues(new String[]{
                                getString(R.string.datakey)
                        })
                        .setTag(complaintsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();

            }
            break;

//            case CusActivityTag: {
//                pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_customer_activity));
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URL + CusActivityPHP)
//                        .setListener(this)
//                        .setKeys(CusActivityRequestKeys)
//                        .setValues(new String[]{getString(R.string.datakey)
//                        })
//                        .setTag(CusActivityTag)
//                        .setLogfile(true)
//                        .start();
//
//            }
//            break;


            default: {
                masterPhpCount++;
                handlePendingMasterPHPCalls();
            }
            break;


        }
    }

    private boolean isOneOfMasterPHPFunctionCall(String functionCall) {
        String[] fnCalls = Variables.getMasterDataTags();
        for (int i = 0; i < Variables.getMasterDataTags().length; i++) {
            if (fnCalls[i].equals(functionCall))
                return true;
        }
        return false;
    }

    private boolean CheckStockExist() {

        return StockTableAdapter.StockExits();

    }

    private void InsertRouteSetup() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
            pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Route_Setup));

            //if (!pbMasterDownload.isShowing()) {
            if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + transactionsequencePHP)
                    .setTag(Constants.transactionsequenceTag)
                    .setListener(this)
                    .setKeys(Constants.transactionsequenceRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }

    }


    private void InsertVanStock() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
            pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
            pbMasterDownload.setDescription(getResources().getString(R.string.Sync_VanStock));

            //  if (!pbMasterDownload.isShowing()) {
            if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                pbMasterDownload.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.SelVanStockPHP)
                    .setTag(Constants.SelVanStockTag)
                    .setListener(this)
                    .setKeys(Constants.SelVanStockRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }

    }

    private void FooterLogoPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.footerLogoPHP)
                    .setKeys(Constants.footerLogoRequestKeys)
                    .setValues(new String[]{getString(R.string.datakey)})
                    .setTag(Constants.footerLogoTag)
                    .setListener(this)
                    .setExcludePrinting("footerImage")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void callTransferInHeaderPhp(String type) {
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
                    .setSupplementary(type)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       if (tag == Constants.footerLogoTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if(progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
            } else {
                if(progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.footerLogoJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        LoginSharedPref.setPlatform(res[0][1]);
                        Picasso.get().load(res[0][0]).into(ivLogo);
                    } else {
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("footer logo php called : " + footerLogoPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
        else if (tag == Constants.autoUpdateTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                    startDayFlag="Y";
                    checkWriteReadPermission();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.autoUpdateJson,
                        Constants.JSON_ARRAY_RESULT);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }//
                if (Integer.parseInt(res[0][0]) <= BuildConfig.VERSION_CODE) {
                    if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                        startDayFlag="Y";
                        checkWriteReadPermission();
                    }
                } else {
                    autoUpdateFlag = true;

                    String msg = "New update available, Please update to " + res[0][1].toString() + ". It seems  that you are " +
                            " using an older version " + BuildConfig.VERSION_NAME + " . Ignore this message if already update.";

                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(msg)//res[0][3]
                            .setPositiveButtonText(getResources().getString(R.string.Update))
                            .setTag("update")
                            .setListener(this)
                            .isCancelable(false)
                            .setSupplementValues(res[0][2])
                            .show();

                }


            }
        }
        else if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
            pbUploadLogFile.dismiss();
            if (response.contains(Constants.JSON_NO_DATA)) {
                Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UploadDbAndLogJson,
                        Constants.JSON_ARRAY_RESULT);
                if (response.contains("Success")) {
                    Toast.makeText(this, getResources().getString(R.string.Log_file_upload_success), Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                }

            }

        }
       else  if (tag == Constants.InsDatabaseImportRequestTag) {
           if (response.contains(Constants.JSON_NO_DATA)) {
               if (progressBar.isShowing()) {
                   progressBar.dismiss();
               }
               showAlertDialog("", getString(R.string.No_data_available), getString(R.string.Ok), "", "");
           } else {

               if (progressBar.isShowing()) {
                   progressBar.dismiss();
               }
               String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsDatabaseImportRequestJson,
                       Constants.JSON_ARRAY_RESULT);
               if (res[0][1].contains("Success") ) {
                   DatabaseDownloadApprovalFragment approvalFragment = new DatabaseDownloadApprovalFragment();
                   approvalFragment.setCancelable(true);
                   Bundle bundle = new Bundle();
                   bundle.putString("TransID", res[0][2]);
                   approvalFragment.setArguments(bundle);
                   approvalFragment.show(getSupportFragmentManager(), "approvalFragment");
               } else {
                   showAlertDialog(getString(R.string.alert), getString(R.string.something_went_wrong_please_try_again), getString(R.string.Ok), "", "");
               }
           }
       }

       else if (tag.equals(NotificationTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.NotificationJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        if (res[i][3].equals("N")) {
                            ivNotificationDot.setVisibility(View.VISIBLE);
                            break;
                        } else {
                            ivNotificationDot.setVisibility(View.GONE);
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("notification php called : " + NotificationPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
        else if (tag.equals(NotificationCETag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                CustomerExit();
            } else {
                try {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    String New = "N";
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.NotificationJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        if (res[i][3].equals("N")) {
                            New = "Y";
                            break;
                        }

                    }
                    if (New.equals("Y") && (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y"))) {

                        NotificationAlertFragment cusProceed = new NotificationAlertFragment();
                        Bundle bundle = new Bundle();
                        cusProceed.setArguments(bundle);
                        cusProceed.show(getSupportFragmentManager(), "Notification");
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Notification), getResources().getString(R.string.ok),
//                            "", "CusExit", null);
                    } else {
                        CustomerExit();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("notification php called : " + NotificationPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
        else if (tag == Constants.masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//

                //InsertRouteSetup();
                updateMasterdatanotification(mdnId);
//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                    manual.checkThenInsertMasterPHPTagsToDB();
//                } else {
//                    showAlertDialog("Alert", "No internet connection",
//                            "Ok", "", "");
//                }
//                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }

            } else {
                try {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.masterDataNotificationJson,
                            Constants.JSON_ARRAY_RESULT);
                    mdnId = res[0][0];
                    if (res[0][4].contains("Y") && !CheckStockExist()) {

                        InsertVanStock();

                    } else {
                        //  InsertRouteSetup();
                        updateMasterdatanotification(mdnId);
//                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                    if (status.isConnected() != null) {
//                        ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                        manual.checkThenInsertMasterPHPTagsToDB();
//                    } else {
//                        showAlertDialog("Alert", "No internet connection",
//                                "Ok", "", "");
//                    }
//                    LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                    if (pbMasterDownload.isShowing()) {
//                        pbMasterDownload.dismiss();
//                    }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("master data notification : " + masterDataNotificationPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }



            }
        }
        else if (tag == SelVanStockTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {

                if (pbMasterDownload.isShowing()) {
                    pbMasterDownload.dismiss();
                }

                //InsertRouteSetup();
                updateMasterdatanotification(mdnId);

//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                    manual.checkThenInsertMasterPHPTagsToDB();
//                } else {
//                    showAlertDialog("Alert", "No internet connection",
//                            "Ok", "", "");
//                }
//                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }

            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelVanStockJson,
                            Constants.JSON_ARRAY_RESULT);

                    StockTableAdapter.InsertAllGRBR(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.SelVanStockJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("van stock php called : " + SelVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
                // updateMasterdatanotification(mdnId);
                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }
                //InsertRouteSetup();
                updateMasterdatanotification(mdnId);

            }
        }
        else if (tag == transactionsequenceTag) {

            if (response.contains(Constants.JSON_NO_DATA)) {

                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Error_occured_docseq),
                        getResources().getString(R.string.ok), "", "");
            }
            else {
                try {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.transactionsequenceJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (!RouteTableAdapter.dataexist()) {
                        RouteTableAdapter.insertAllRoute(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        transactionsequenceJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("transaction seq php called : " + transactionsequencePHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }
                // masterdatanotification();

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {

                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", this);
                    manual.checkThenInsertMasterPHPTagsToDB();

                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);

                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }


//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                    manual.checkThenInsertMasterPHPTagsToDB();
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                            getResources().getString(R.string.ok), "", "");
//                }
//                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
//                if (pbMasterDownload.isShowing()) {
//                    pbMasterDownload.dismiss();
//                }


            }

        }
        else if (tag == Constants.AppProcessCompleteTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {

                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AppProcessCompleteJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][1].contains("Success")) {

                        StartEndDayProcessSharedPref.setAppProcessComplete(true);
                        if (pbMasterDownload.isShowing() && !isFinishing()) {
                            pbMasterDownload.dismiss();
                        }
                        buttonDisable();
                    } else {
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("App process complete php called : " + AppProcessCompletePHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }

            }
        }
        else if (tag == AppProcessCompleteSettlementTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (pbMasterDownload.isShowing() && !isFinishing()) {
                    pbMasterDownload.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, AppProcessCompleteSettlementJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][1].contains("Success")) {

                        StartEndDayProcessSharedPref.setAppProcessComplete(true);
                        if (pbMasterDownload.isShowing() && !isFinishing()) {
                            pbMasterDownload.dismiss();
                        }
                        buttonDisable();
                       // getEndorsementStatus();
                        getSettlmentStatus();
                    } else {
                        StartEndDayProcessSharedPref.setAppProcessComplete(false);

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("App process complete settlement php called : " + AppProcessCompleteSettlementPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
                if (pbMasterDownload.isShowing() && !isFinishing()) {
                    pbMasterDownload.dismiss();
                }

            }
        }
        else if (tag == Constants.UpdateMasterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {

                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                    manual.checkThenInsertMasterPHPTagsToDB();

                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
                LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);

                if (pbMasterDownload.isShowing()&& !isFinishing()) {
                    pbMasterDownload.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][1].contains("Success")) {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                            manual.checkThenInsertMasterPHPTagsToDB();
                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                        LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);

                        if (pbMasterDownload.isShowing() && !isFinishing()) {
                            pbMasterDownload.dismiss();
                        }
                    } else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {

                            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                            manual.checkThenInsertMasterPHPTagsToDB();

                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                        LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
                    }
                    if (pbMasterDownload.isShowing() && !isFinishing()) {
                        pbMasterDownload.dismiss();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("update master data notification php called :" + UpdateMasterDataNotificationPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
        }
        else if (tag.equals(SelLoadOutSettlementStatusTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelLoadOutSettlementStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        if (res[i][0].equals("N")) {
                            ////////////////////////////////////////////////////////////////////
                            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                            if (status.isConnected() != null) {
                                if (!progressBar.isShowing()) {
                                    progressBar.setCancelable(false);
                                    progressBar.setTitle(getResources().getString(R.string.Please_wait));
                                    progressBar.setDescription(getResources().getString(R.string.Sync_offline_data));
                                    progressBar.show();
                                }

                                DataSynchronizing dataSynchronizing = new DataSynchronizing(HomeActivity.this, "home", HomeActivity.activity);
                                dataSynchronizing.callAllOfflineData();
                            } else {
                                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                //        getResources().getString(R.string.ok),"", "");
                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                            }
//                        EmployeeCodeSettlementFragment employeeDialog = new EmployeeCodeSettlementFragment();
//                        employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
//                        }
                            /////////////////////////////////////////////////////////////////////////


                        } else {
                            StartEndDayProcessSharedPref.setIsSettlementDone(true);
                            cvInventory.setAlpha(0.5f);
                            cvInventory.setEnabled(false);
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            cvCustomer.setAlpha(0.5f);
                            cvCustomer.setEnabled(false);
                            new CustomAlertDialog.Builder()
                                    .with(this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Settlement_is_done_from_Backend))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText("")
                                    .isCancelable(true)
                                    .setListener(this)
                                    .setTag("")
                                    .show();

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("load out settlement status php called : " + SelLoadOutSettlementStatusPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
        else if (tag.equals(SelEndorsementStatusTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            } else {
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelEndorsementStatusJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        if (res[i][0].equals("Y")) {
                            getSettlmentStatus();

                        } else {

                            new CustomAlertDialog.Builder()
                                    .with(this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.endorsement_not_done_from_Backend))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText("")
                                    .isCancelable(true)
                                    .setListener(this)
                                    .setTag("")
                                    .show();

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("endorsement status php called : " + SelEndorsementStatusPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
        else if (tag.equals(SelLoadOutSettlementStatusNewTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelLoadOutSettlementStatusNewJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        if (res[i][0].equals("N")) {

                            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                                cvInventory.setAlpha(0.5f);
                                cvInventory.setEnabled(false);
                                cvSettlement.setAlpha(0.5f);
                                cvSettlement.setEnabled(false);
//                            cvCustomer.setAlpha(0.5f);
//                            cvCustomer.setEnabled(false);
                                if(StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    StartEndDayProcessSharedPref.setIsSettlementDone(true);
                                    if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                        EndDayDialogFragment endDayDialog = new EndDayDialogFragment();
                                        Bundle bundle2 = new Bundle();
                                        bundle2.putString("geoCode", GeoCodeStart);
                                        endDayDialog.setArguments(bundle2);
                                        endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    } else {
                                        new CustomAlertDialog.Builder()
                                                .with(this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Settlement_is_not_done))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText("")
                                                .isCancelable(true)
                                                .setListener(this)
                                                .setTag("")
                                                .show();
                                    }
                                }else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.app_process_not_completed_do_from_menu),
                                            getResources().getString(R.string.ok), getResources().getString(R.string.Discard), "AppProcessSettlement");
                                }
                            } else {
                                new CustomAlertDialog.Builder()
                                        .with(this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Settlement_is_not_done))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText("")
                                        .isCancelable(true)
                                        .setListener(this)
                                        .setTag("")
                                        .show();
                            }


                        } else {
                            StartEndDayProcessSharedPref.setIsSettlementDone(true);
                            cvInventory.setAlpha(0.5f);
                            cvInventory.setEnabled(false);
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            cvCustomer.setAlpha(0.5f);
                            cvCustomer.setEnabled(false);
                            if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                EndDayDialogFragment endDayDialog = new EndDayDialogFragment();
                                Bundle bundle2 = new Bundle();
                                bundle2.putString("geoCode", GeoCodeStart);
                                endDayDialog.setArguments(bundle2);
                                endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


                            } else {
                                new CustomAlertDialog.Builder()
                                        .with(this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Settlement_is_not_done))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText("")
                                        .isCancelable(true)
                                        .setListener(this)
                                        .setTag("")
                                        .show();
                            }
                        }
                        ////////////////////////////////////////

                        //////////////////////////////////////////////

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("load out settlement status php called : " + SelLoadOutSettlementStatusNewPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }
//        else if (tag == Constants.autoUpdateTag) {
//            if (response.contains(Constants.JSON_NO_DATA)) {
//                progressBar.dismiss();
//                if (!StartEndDayProcessSharedPref.getIsStartDay()) {
//                    checkWriteReadPermission();
//                }
//            } else {
//                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.autoUpdateJson,
//                        Constants.JSON_ARRAY_RESULT);
//                progressBar.dismiss();
//                try {
//
//                    PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
//                    int verCode = pInfo.versionCode;
//
//                        if (!StartEndDayProcessSharedPref.getIsStartDay()) {
//                            checkWriteReadPermission();
//                        }
//
//
//                } catch (PackageManager.NameNotFoundException e) {
//                    e.printStackTrace();
//                }
//            }
//        }


       else  if(tag == transferInHeaderTag){
            if (response.contains(Constants.JSON_NO_DATA)) {

                if(progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }
                if (supplementary.equals("kpi")) {
                    cvKPI.setAlpha(1.f);
                    cvKPI.setEnabled(true);

                    if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
//                        Intent intent = new Intent(HomeActivity.this, KPIOrderAndAr.class);
//                        Intent intent = new Intent(HomeActivity.this, KPIOrder.class);
                        if(LoginSharedPref.getRouteType().equals("SL")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("OR")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("OA")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("AR")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("MER")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("FS")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIService.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("DL")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                        startActivity(intent);
                        }
                        else if(LoginSharedPref.getRouteType().equals("OD")) {
                            Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
                            startActivity(intent);
                        }
                        else if(LoginSharedPref.getRouteType().equals("DO")) {
                            Intent intent = new Intent(HomeActivity.this, LmdKpiActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");

                            startActivity(intent);
                        }
                    } else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {

                            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                            manual.checkThenInsertMasterPHPTagsToDB();

                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
                }
                else if (supplementary.equals("endDay")) {
                    cvEndDay.setAlpha(1.f);
                    cvEndDay.setEnabled(true);

                    if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                        if (StartEndDayProcessSharedPref.getIsStartDay()) {
                            getSettlmentStatusNew();


                        } else {
                            new CustomAlertDialog.Builder()
                                    .with(this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .isCancelable(true)
                                    .setListener(this)
                                    .setTag("collection")
                                    .show();
                        }
                    } else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {

                            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                            manual.checkThenInsertMasterPHPTagsToDB();

                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
                }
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
                        if(supplementary.equals("kpi")){
                            cvKPI.setAlpha(1.f);
                            cvKPI.setEnabled(true);
                            if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderAndAr.class);
//                                Intent intent = new Intent(HomeActivity.this, KPIOrder.class);
                                if(LoginSharedPref.getRouteType().equals("SL")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("OR")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("OA")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("AR")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("MER")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("FS")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIService.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("DL")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                        startActivity(intent);
                                }
                                else if(LoginSharedPref.getRouteType().equals("OD")) {
                                    Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
                                    startActivity(intent);
                                }
                                else if(LoginSharedPref.getRouteType().equals("DO")) {
                                    Intent intent = new Intent(HomeActivity.this, LmdKpiActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");

                                    startActivity(intent);
                                }
                            } else {
                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                if (status.isConnected() != null) {

                                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                                    manual.checkThenInsertMasterPHPTagsToDB();

                                } else {
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                }
                            }
                        }
                        else if(supplementary.equals("endDay")){
                            cvEndDay.setAlpha(1.f);
                            cvEndDay.setEnabled(true);

                            if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                                if (StartEndDayProcessSharedPref.getIsStartDay()) {
                                    getSettlmentStatusNew();


                                } else {
                                    new CustomAlertDialog.Builder()
                                            .with(this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .isCancelable(true)
                                            .setListener(this)
                                            .setTag("collection")
                                            .show();
                                }
                            } else {
                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                if (status.isConnected() != null) {

                                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                                    manual.checkThenInsertMasterPHPTagsToDB();

                                } else {
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                }
                            }
                        }

                    }else{
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                getResources().getString(R.string.ok),"", "",null);
                    }

                }
                else {

                    if(supplementary.equals("kpi")){
                        cvKPI.setAlpha(1.f);
                        cvKPI.setEnabled(true);
                        if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                            if(LoginSharedPref.getRouteType().equals("SL")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("OR")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("OA")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("AR")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("MER")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("FS")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIService.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("DL")) {
                        Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                        startActivity(intent);
                            }
                            else if(LoginSharedPref.getRouteType().equals("OD")) {
                                Intent intent = new Intent(HomeActivity.this, KPIsActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
                                startActivity(intent);
                            }
                            else if(LoginSharedPref.getRouteType().equals("DO")) {
                                Intent intent = new Intent(HomeActivity.this, LmdKpiActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");

                                startActivity(intent);
                            }
                        } else {
                            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                            if (status.isConnected() != null) {

                                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();

                            } else {
                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                            }
                        }
                    }
                    else if(supplementary.equals("endDay")){
                        cvEndDay.setAlpha(1.f);
                        cvEndDay.setEnabled(true);

                        if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                            if (StartEndDayProcessSharedPref.getIsStartDay()) {
                                getSettlmentStatusNew();


                            } else {
                                new CustomAlertDialog.Builder()
                                        .with(this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .isCancelable(true)
                                        .setListener(this)
                                        .setTag("collection")
                                        .show();
                            }
                        } else {
                            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                            if (status.isConnected() != null) {

                                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();

                            } else {
                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                            }
                        }
                    }

                }
            }


        }
        else  if(tag == OpeningStockStatusTag){
            if (response.contains(Constants.JSON_NO_DATA)) {

                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }

                {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        getNotificationDataCusExit();
                    } else{
                        CustomerExit();
                    }
                }
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OpeningStockStatusJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    for (int i = 0; i < res.length; i++) {
                        if (res[i][0].equals("N"))
                        {
                            CustomerExit();
//                            if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
//                                Intent intent = new Intent(HomeActivity.this, InventoryActivity.class);
//                                intent.putExtra("loh_Id",res[i][1]);
//                                intent.putExtra("Status",res[i][0]);
//                                startActivity(intent);
//                            } else {
//                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                                if (status.isConnected() != null) {
////                                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
////                                    manual.checkThenInsertMasterPHPTagsToDB();
//                                    getNotificationDataCusExit();
//                                } else {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                                            getResources().getString(R.string.ok), "", "");
//                                }
//                            }
                        }
                        else{
                            if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                                loh_Id=res[i][1];
                                Status=res[i][0];
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.OpeningStock_download),
                                        getResources().getString(R.string.ok), "", "download");

                            } else {
                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                if (status.isConnected() != null) {
//                                    ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
//                                    manual.checkThenInsertMasterPHPTagsToDB();
                                    getNotificationDataCusExit();
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                            getResources().getString(R.string.ok), "", "");
                                }
                            }
                        }
                    }


                }else {

                }
            }


        }
        else  if (tag == Constants.SelGetLoadOutCountTag) {
           if (response.contains(Constants.JSON_NO_DATA)) {
               if (progressBar.isShowing()) {
                   progressBar.dismiss();
               }
               showAlertDialog("", getString(R.string.No_data_available), getString(R.string.Ok), "", "");
           } else {

               if (progressBar.isShowing()) {
                   progressBar.dismiss();
               }
               String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelGetLoadOutCountJson,
                       Constants.JSON_ARRAY_RESULT);
               if (res[0][0].equals("0") && res[0][1].equals("0") && res[0][2].equals("0") && res[0][4].equals("0") && res[0][5].equals("0")) {
                   AppProcessCompletePhp();
               } else {
                   showAlertDialog(getString(R.string.alert), getString(R.string.There_is_pending_data_in_load_out), getString(R.string.Ok), "", "");
//                    AppProcessCompletePhp();
               }
           }
        }
       else if (tag == Constants.GetWebservicesTag) {
           if (response.contains(Constants.JSON_NO_DATA)) {
               progressBar.dismiss();
           } else {
               String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetWebservicesJson, Constants.JSON_ARRAY_RESULT);
               int k=0;
               try {
                   JSONObject jsonObject = new JSONObject(response);
                   JSONArray resultArray = jsonObject.getJSONArray("result");
                   k= GetWebserviceTableAdapter.insertDatanew(String.valueOf(resultArray));
                   if (res.length==k) {
                       String list = "";
                       for (int x = 0; x < res.length; x++) {


                           if (x == res.length - 1)
                               list = list + res[x][5];
                           else
                               list = list + res[x][5] + ",";

                       }
                       LoginSharedPref.setWebServiceList(list);
                       DataSynchronizing dataSynchronizing = new DataSynchronizing(HomeActivity.this, "manualDownload", HomeActivity.activity);
                       dataSynchronizing.callAllOfflineData();
                   }



               } catch (JSONException e) {
                   e.printStackTrace();
               }
           }
       }


//        else if (tag.equals(InsertUserTrackingTag)) {
//            if (response.contains(Constants.JSON_NO_DATA)) {
//
//            } else {
//                String[][] res = CustomVolleyRequest.returnResponse(response,
//                        Constants.InsertUserTrackingJson, Constants.JSON_ARRAY_RESULT);
//                if (res.length > 0) {
//                    // if (res[0][0].contains("Success") || res[0][1].contains("Success")){
//
//                }
//            }
//        }

        if(progressBar.isShowing()&& !isFinishing()){
            progressBar.dismiss();
        }
    }

    private void AppProcessCompletePhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            // if (!pbMasterDownload.isShowing()) {
            if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
                pbMasterDownload.show();
                pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
                pbMasterDownload.setDescription(getResources().getString(R.string.Updating_App_Process_Completed));
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + AppProcessCompletePHP)
                    .setKeys(AppProcessCompleteRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),
                            StartEndDayProcessSharedPref.getUdpId(), "Y","", getString(R.string.datakey)})
                    .setListener(this)
                    .setTag(AppProcessCompleteTag)
                    .setLogfile(true)

                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Failed_to_upload_log_file),
                        getResources().getString(R.string.ok), "", "");
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.UploadDbAndLogPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }

        }
        else if (tag == Constants.masterDataNotificationTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.masterDataNotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {

                ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
            LocalBroadcastManager.getInstance(HomeActivity.this).unregisterReceiver(aLBReceiver);
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
        }
        else if (String.valueOf(tag).equals(UpdateMasterDataNotificationTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.UpdateMasterDataNotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (tag == transactionsequenceTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.transactionsequencePHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");

        }
        else if (tag == SelVanStockTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelVanStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");

        }
        else if (tag == Constants.autoUpdateTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.autoUpdatePHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                checkWriteReadPermission();
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else if (String.valueOf(tag).equals(NotificationTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.NotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelLoadOutSettlementStatusTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelLoadOutSettlementStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelEndorsementStatusTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelEndorsementStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelLoadOutSettlementStatusNewTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelLoadOutSettlementStatusNewPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(footerLogoTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.footerLogoPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(transferInHeaderTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.transferInHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(AppProcessCompleteTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AppProcessCompletePHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(AppProcessCompleteSettlementTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AppProcessCompleteSettlementPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelGetLoadOutCountTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelGetLoadOutCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(InsDatabaseImportRequestTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsDatabaseImportRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }

    }

//    private void JsonParsing(String response, String[] keys, String[] values, Object tag, Object
//            supplementary, String url) {
//        switch ((String) tag) {
//            case routeCustomerTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    CustomerTableAdapter.insertAllRouteCustomers(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.routeCustomerJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case routeItemsUOMTag: {
//                File PrevRoot = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath()
//                        + "/SFA Merchandiser/", "PDF");
//                if (PrevRoot.exists()) {
//                    PrevRoot.delete();
//                }
//                // downloadPDF();
//
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    RouteItemsTableAdapter.insertAllRouteItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.routeItemsUOMJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
////                    CustomerProductsTableAdapter.insertAllCustomerProducts(
////                            CustomVolleyRequest.returnResponse(
////                                    response,
////                                    Constants.routeItemsJson,
////                                    Constants.JSON_ARRAY_RESULT
////                            )
////                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case suggestedLoadReqTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    SuggestedLoadReqTableAdapter.insertAllSuggestLoadReqItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    suggestedLoadReqJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case itemsUOMTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    ItemsUOMTableAdapter.insertAllBrand(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.itemsUOMJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case routeItemsSelUOMTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    RouteItemsSelUOMTableAdapter.insertAllRouteItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    routeItemsSelUOMJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case categoryTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    CategoryTableAdapter.insertCategoryData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.categoryJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case subCategoryTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerTableAdapter.deleteCustomerData();
//                    SubCategoryTableAdapter.insertSubCategoryData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.subCategoryJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case customerItemUOMTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //CustomerItemsTableAdapter.deleteCustomerItemsData();
//                    CustomerItemsTableAdapter.insertAllCustomerItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.customerItemUOMJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case RecentOrdersTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    RecentOrdersTableAdapter.insertRecentOrderData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.RecentOrdersJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case RecentSalesTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    RecentSalesTableAdapter.insertRecentSalesData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.RecentSalesJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case RecentOrderDeliveryHeaderTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    RecentOrderDeliveryHeaderTableAdapter.insertRecentOrderDeliveryHeaderData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.RecentOrderDeliveryHeaderJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case RecentOrderDeliveryDetailTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    RecentOrderDeliveryDetailTableAdapter.insertRecentOrderDeliveryDetailData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.RecentOrderDeliveryDetailJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//
//            case reasonTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReasonTableAdapter.deleteReasonData();
//                    ReasonTableAdapter.insertAllReason(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.reasonJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case returnItemsTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    ReturnItemsTableAdapter.insertAllReturnItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.returnItemsJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case SalesPromoAssignItemTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    SalesPromoAssignItemsTableAdapter.insertAllItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.SalesPromoAssignItemJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case FocTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    FocTableAdapter.insertAllFocItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.FocJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case arCollectionMasterTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //
//
//                    //    ARCollectionTableMasterAdapter.deleteARData();
//                    ARCollectionTableMasterAdapter.insertArCollectionData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.arCollectionMasterJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case BankMasterTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    BankListTableAdapter.insertArCollectionData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.BankMasterJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case BrandTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    BrandTableAdapter.insertAllBrand(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.BrandJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case ProductLocationTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    ProductLocationMasterAdapter.insertAllLocation(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.ProductLocationJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case PromotionTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    PromotionTableAdapter.insertAllPromotions(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.PromotionJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case PromoRangeTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    PromoRangeTableAdapter.insertAllPromoRange(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.PromoRangeJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case PromoQualificationTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    PromoQualificationTableAdapter.insertAllPromoQualificationItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.PromoQualificationJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case PromoAssignmentTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    //ReturnItemsTableAdapter.deleteReturnItemsData();
//                    PromoAssignmentTableAdapter.insertAllPromoAssignmentItems(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.PromoAssignmentJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case complaintsTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    ComplaintsTableAdapter.insertAllComplaints(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.complaintsJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//
//            case productUomMasterTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    ProductUomTableAdapter.insertProductUomMaster(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.productUomMasterJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//
//
//            }
//            break;
//
//            case PreLoadRequestTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    PreviousLoadRequestTableAdapter.insertPreviousLoadRequestData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.PreLoadRequestJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case AppConfigTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    AppConfigurationTableAdapter.insertAppConfigData(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.AppConfigJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                    String[][] res = CustomVolleyRequest.returnResponse(response,
//                            Constants.AppConfigJson, Constants.JSON_ARRAY_RESULT);
//                    for (int i = 0; i < res.length; i++) {
//                        if (res[i][0].equals("DP")) {
//                            StartEndDayProcessSharedPref.setDecimalcount(res[i][1]);
//                        } else {
//                            StartEndDayProcessSharedPref.setCurrency(res[i][1]);
//                        }
//                    }
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case CusMapHeaderTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CusMapHeaderTableAdapter.insertAllCusMapHeader(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    CusMapHeaderJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case CusMapDetailTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CusMapDetailTableAdapter.insertAllCusMapDetail(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    CusMapDetailJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case typeTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    TypeListTableAdapter.insertAllType(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.typeJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case areaTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    AreaListTableAdapter.insertAllArea(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.areaJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case selBrochureTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    BrochureTableAdapter.insertAllBrochure(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.selBrochureJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case cusTaskTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CustomerTasksTableAdapter.insertAllTask(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.cusTaskJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case CompetitorBrandTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CompetitorBrandTableAdapter.insertAllComBrand(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.CompetitorBrandJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case customerSurveyTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CustomerSurveyTableAdapter.insertAllCustomerSurvey(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.customerSurveyJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case assetsSurveyTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CustomerCoolerSurveyTableAdapter.insertAllCustomerCoolerSurvey(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.assetsSurveyJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case customerCoolersTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CustomerCoolersTableAdapter.insertAllCustomerCoolers(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.customerCoolersJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//            case InnerLocationsTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    InnerLocationsTableAdapter.insertAllLocation(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.InnerLocationsJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case competitorsTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CompetitorsTableAdapter.insertAllCompetitors(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.competitorsJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//            case competitorActivityTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    PHPMasterDataTableAdapter.updateTagOfMasterTable((String) tag, "N");
//                } else {
//                    CompetitorActivityTableAdapter.insertAllCompetitorActivity(
//                            CustomVolleyRequest.returnResponse(
//                                    response,
//                                    Constants.competitorActivityJson,
//                                    Constants.JSON_ARRAY_RESULT
//                            )
//                    );
//                }
//                masterPhpCount++;
//                handlePendingMasterPHPCalls();
//            }
//            break;
//
//        }
//    }

    public void checkWriteReadPermission() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.READ_EXTERNAL_STORAGE,
                        Manifest.permission.WRITE_EXTERNAL_STORAGE).withListener(new MultiplePermissionsListener() {
            @Override
            public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {
                if (multiplePermissionsReport.areAllPermissionsGranted()) {

                    registerBroadcastListener();
                    if(startDayFlag.equals("Y")) {
                        Intent intent = new Intent(HomeActivity.this, StartDayActivity.class);
                        intent.putExtra("version", tvVersionNumber.getText().toString().trim());
                        intent.putExtra("geocode", GeoCodeStart);
                        startActivity(intent);
                    }
                }
                if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
                    showSettingsDialog();
                }
            }

            @Override
            public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
                //  permissionToken.continuePermissionRequest();
            }
        })
                .withErrorListener(new PermissionRequestErrorListener() {
                    @Override
                    public void onError(DexterError dexterError) {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
                    }
                }).onSameThread().check();
    }

    private void showSettingsDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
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

    private void showLocSettingDialog() {
        locsettflag = true;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getResources().getString(R.string.Need_Location_Permissions));
        builder.setMessage(getResources().getString(R.string.This_app_needs_Allow_all_the_time_permission_to_use_this_feature_You_can_grant_them_in_app_settings));
        builder.setPositiveButton(getResources().getString(R.string.GOTO_SETTINGS), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                locsettflag = false;
                dialog.cancel();
                openSettings();


            }
        });
        builder.setCancelable(false);
        builder.show();

    }

    private void showStorageSettingDialog() {
        storagesettflag = true;
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Need Storage Permissions");
        builder.setMessage("This app needs MANAGE_EXTERNAL_STORAGE permission to use this feature You can grant them in app settings");
        builder.setPositiveButton(getResources().getString(R.string.GOTO_SETTINGS), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                storagesettflag = false;
                dialog.cancel();
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                    try {
                        Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                        intent.addCategory("android.intent.category.DEFAULT");
                        intent.setData(Uri.parse(String.format("package:%s", getApplicationContext().getPackageName())));
                        startActivityForResult(intent, 2296);
                    } catch (Exception e) {
                        Intent intent = new Intent();
                        intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                        startActivityForResult(intent, 2296);
                    }
                } else {
                    openSettings();
                }


            }
        });
        builder.setCancelable(false);
        builder.show();

    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 1001);

    }

    private void initLocationService() {
        mFusedLocationClient = LocationServices.getFusedLocationProviderClient(this);
        mSettingsClient = LocationServices.getSettingsClient(this);

        mLocationCallback = new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                super.onLocationResult(locationResult);
                mCurrentLocation = locationResult.getLastLocation();
                currentGeocode = String.valueOf(mCurrentLocation.getLatitude() + "," + mCurrentLocation.getLongitude());
                GeoCodeStart = String.valueOf(mCurrentLocation.getLatitude() + "," + mCurrentLocation.getLongitude());
                if (mRequestingLocationUpdates) {
                    stopLocationUpdates();
                }

            }
        };

        mRequestingLocationUpdates = false;

        mLocationRequest = new LocationRequest();
//        mLocationRequest.setInterval(UPDATE_INTERVAL_IN_MILLISECONDS);
//        mLocationRequest.setInterval(Long.parseLong(LoginSharedPref.getTrackDuration()) * 1000);
//        mLocationRequest.setFastestInterval(FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS);
//        mLocationRequest.setFastestInterval(Long.parseLong(LoginSharedPref.getTrackDuration()) / 2);
        mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
        builder.addLocationRequest(mLocationRequest);
        mLocationSettingsRequest = builder.build();
    }

    //
    private void startLocationUpdates() {
        mSettingsClient
                .checkLocationSettings(mLocationSettingsRequest)
                .addOnSuccessListener(this, new OnSuccessListener<LocationSettingsResponse>() {
                    @SuppressLint("MissingPermission")
                    @Override
                    public void onSuccess(LocationSettingsResponse locationSettingsResponse) {
                        mFusedLocationClient.requestLocationUpdates(mLocationRequest,
                                mLocationCallback, Looper.myLooper());
                    }
                })
                .addOnFailureListener(this, new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        int statusCode = ((ApiException) e).getStatusCode();
                        switch (statusCode) {
                            case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                                try {
                                    ResolvableApiException rae = (ResolvableApiException) e;
                                    rae.startResolutionForResult(HomeActivity.this, REQUEST_CHECK_SETTINGS);
                                } catch (IntentSender.SendIntentException sie) {
//                                    Log.i(TAG, "PendingIntent unable to execute request.");
                                }
                                break;
                            case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                                String errorMessage = getResources().getString(R.string.Location_settings_are_inadequate_and_cannot_be) +
                                        getResources().getString(R.string.fixed_here_Fix_in_Settings);
//                                Log.e(TAG, errorMessage);

                                Toast.makeText(HomeActivity.this, errorMessage, Toast.LENGTH_LONG).show();
                        }

                        //  updateLocationUI();
                    }
                });
    }

    public void stopLocationUpdates() {
        // Removing location updates
        mFusedLocationClient
                .removeLocationUpdates(mLocationCallback)
                .addOnCompleteListener(this, new OnCompleteListener<Void>() {
                    @Override
                    public void onComplete(@NonNull Task<Void> task) {
                        // Toast.makeText(getApplicationContext(), "Location updates stopped!", Toast.LENGTH_SHORT).show();

                    }
                });
    }


//    public void downloadPDF() {
//        ArrayList<CustomerDataModel> list = CustomerTableAdapter.getAllRouteCustomersPdfUrl();
//        if (list.size() != 0) {
//            for (int i = 0; i < list.size(); i++) {
//                new DownloadFile().execute(list.get(i).getCbr_Path(),
//                        list.get(i).getCus_Name() + ".pdf");
//            }
//        }
//    }

    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        Loggable.d(TAG, "onRequestPermissionResult");
        if (requestCode == REQUEST_PERMISSIONS_REQUEST_CODE) {
            if (grantResults.length <= 0) {
                // If user interaction was interrupted, the permission request is cancelled and you
                // receive empty arrays.
                Loggable.d(TAG, "User interaction was cancelled.");
                finish();
            } else if (grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // can be schedule in this way also

                //      Utils.scheduleJob(this, LocationUpdatesService.class);
                //doing this way to communicate via messenger
                // Start service and provide it a way to communicate with this class.
//                Intent startServiceIntent = new Intent(this, LocationUpdatesService.class);
//                Messenger messengerIncoming = new Messenger(mHandler);
//                startServiceIntent.putExtra(MESSENGER_INTENT_KEY, messengerIncoming);
//                startService(startServiceIntent);
            } else {
                // Permission denied.
                finish();
            }
        }
    }

//    private static class DownloadFile extends AsyncTask<String, Void, Void> {
//
//        @Override
//        protected void onPreExecute() {
//            super.onPreExecute();
//            //   showpDialog();
//        }
//
//        @Override
//        protected Void doInBackground(String... strings) {
//
//            String fileUrl = strings[0];
//            String fileName = strings[1];
//
//
//            File folder = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath()
//                    + "/SFA Merchandiser/", "PDF");
//            folder.mkdir();
//
//            File pdfFile = new File(folder, fileName);
//
//            try {
//                pdfFile.createNewFile();
//            } catch (IOException e) {
//                e.printStackTrace();
//            }
//            FileDownloader.downloadFile(fileUrl, pdfFile);
//            return null;
//
//        }
//
//        @Override
//        protected void onPostExecute(Void aVoid) {
//            super.onPostExecute(aVoid);
//            //   hidepDialog();
//            //   Toast.makeText(getApplicationContext(), "Download PDf successfully", Toast.LENGTH_SHORT).show();
//
//            //   Log.d("Download complete", "----------");
//        }
//    }

    private void requestPermissions() {
        boolean shouldProvideRationale =
                ActivityCompat.shouldShowRequestPermissionRationale(this,
                        Manifest.permission.ACCESS_FINE_LOCATION);

        // Provide an additional rationale to the user. This would happen if the user denied the
        // request previously, but didn't check the "Don't ask again" checkbox.
        if (shouldProvideRationale) {
            Loggable.d(TAG, "Displaying permission rationale to provide additional context.");
            // Request permission
        } else {
            Loggable.d(TAG, "Requesting permission");
            // Request permission. It's possible this can be auto answered if device policy
            // sets the permission in a given state or the user denied the permission
            // previously and checked "Never ask again".
        }
        ActivityCompat.requestPermissions(HomeActivity.this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                REQUEST_PERMISSIONS_REQUEST_CODE);
    }

    private void liveLocationUpdate(String geoCode) {
//        CheckNetworkStatus status = new CheckNetworkStatus(this);
//        if (status.isConnected() != null) {
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + InsertUserTrackingPHP)
//                    .setListener(this)
//                    .setKeys(InsertUserTrackingRequestKeys)
//                    .setValues(new String[]{
//                            LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), geoCode,
//                            getString(R.string.datakey)
//                    })
//                    .setTag(InsertUserTrackingTag)
//                    .setLogfile(true)

//                    .start();
//
//        }
        if (StartEndDayProcessSharedPref.getIsStartDay()) {
            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setUdpId(StartEndDayProcessSharedPref.getUdpId());
            data.setGeoCode(geoCode);
            LiveLocationTrackingAdapter.insertGeoCode(data);
        }
    }

    @Override
    public void finished() {
        for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
            PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
        }
//        checkThenInsertMasterPHPTagsToDB();

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {

            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
            manual.checkThenInsertMasterPHPTagsToDB();


        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void logFileUpload() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.setTitle("Please wait");
//            progressBar.setDescription("Uploading files...");
//            progressBar.show();
            pbUploadLogFile.setCancelable(false);
            pbUploadLogFile.setTitle(getResources().getString(R.string.Please_wait));
            pbUploadLogFile.setDescription(getResources().getString(R.string.uploading_files));
            pbUploadLogFile.show();


            // Simplified path: Always look in App-Specific External Storage first
            File logFile = null;
            File privateDir = getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);

            if (privateDir != null) {
               logFile = new File(privateDir, "SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");
            }

            // Fallback to internal storage if external was unavailable
            if (logFile == null || !logFile.exists()) {
                logFile = new File(getFilesDir(), "SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");
            }

            File DbFile = getDatabasePath("SFAAPPDB.DB");
            if (logFile.exists() && logFile.length() > 0 && DbFile.exists() && DbFile.length() > 0) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + UploadDbAndLogPHP)
                        .setKeys(UploadDbAndLogRequestKeys)
                        .setValues(new String[]{getBase64FromPath(logFile), getBase64FromPath(DbFile),
                                StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                        .setListener(this)
                        .setTag(UploadDbAndLogTag)
                        .setLogfile(true)
                        .setExcludePrinting("logfile,database")
                        .start();

            }

        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", "");

            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void importDatabaseApproval() {

        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsDatabaseImportRequestPHP)
                        .setTag(InsDatabaseImportRequestTag)
                        .setListener(this)
                        .setKeys(Constants.InsDatabaseImportRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");

        }
    }

    private void AppProcessComplete() {

        ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {

            new CustomAlertDialog.Builder()
                    .with(HomeActivity.this)
                    .setTitle(getResources().getString(R.string.alert))
                    .setDescription(CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setNegativeButtonText("")
                    .setTag("")
                    .setListener(HomeActivity.this)
                    .isCancelable(false)
                    .show();
        } else {
            getLoadOutCount();
        }

    }
    private void getLoadOutCount() {
//
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelGetLoadOutCountPHP)
                        .setTag(SelGetLoadOutCountTag)
                        .setListener(this)
                        .setKeys(Constants.SelGetLoadOutCountRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), LoginSharedPref.getRouteId()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e){
//
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

        }
    }
    private void AppProcessCompleteSettlement() {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    // if (!pbMasterDownload.isShowing()) {
                    if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                        pbMasterDownload.setCancelable(false);
                        pbMasterDownload.show();
                        pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
                        pbMasterDownload.setDescription(getResources().getString(R.string.Updating_App_Process_Completed));
                    }

                    new CustomVolleyRequest.Builder()
                            .with(this)
                            .setUrl(URL + AppProcessCompleteSettlementPHP)
                            .setKeys(AppProcessCompleteSettlementRequestKeys)
                            .setValues(new String[]{
                                    LoginSharedPref.getRouteId(),
                                    StartEndDayProcessSharedPref.getUdpId(), "Y","", getString(R.string.datakey)})
                            .setListener(this)
                            .setTag(AppProcessCompleteSettlementTag)
                            .setLogfile(true)

                            .start();

                } else {
                    //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    //        getResources().getString(R.string.ok), "", "");

                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                }

    }

    @Override
    public void logoutMethod() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_logout), getResources().getString(R.string.yes), getResources().getString(R.string.no), "logout");
        } else {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_logout), getResources().getString(R.string.no), getResources().getString(R.string.yes), "logoutA");
        }
    }

    @Override
    public void manualDownload() {
        if (StartEndDayProcessSharedPref.getIsStartDay()) {
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {

                new CustomAlertDialog.Builder()
                        .with(HomeActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setNegativeButtonText("")
                        .setTag("")
                        .setListener(HomeActivity.this)
                        .isCancelable(false)
                        .show();
            } else {
                if (languageManager.getLang().equals("en")) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_perform_manual_downloading), getResources().getString(R.string.yes), getResources().getString(R.string.no), "manualDownload");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_perform_manual_downloading), getResources().getString(R.string.no), getResources().getString(R.string.yes), "manualDownloadA");
                }
            }
        }
    }

    @Override
    public void logDbFileUpload() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_upload_log_file), getResources().getString(R.string.yes), getResources().getString(R.string.no), "uploadLog");
        } else {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_upload_log_file), getResources().getString(R.string.no), getResources().getString(R.string.yes), "uploadLogA");
        }
    }

    @Override
    public void opnSettings() {
        LocalBroadcastManager.getInstance(this).registerReceiver(settingReceiver,
                new IntentFilter("changeLanguage"));
        Intent intent = new Intent(HomeActivity.this, SettingsActivity.class);
        startActivity(intent);

//            finish();
    }





    @Override
    public void pendinUpload() {
        ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getResources().getString(R.string.alert))
                    .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setTag("")
                    .setListener(this)
                    .isCancelable(false)
                    .show();
        } else {
            Intent intent = new Intent(HomeActivity.this, PendingUploadActivity.class);
            startActivity(intent);
        }

    }

    @Override
    public void processComplete() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed_app_process_complete),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no), "processComplete");
        } else {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed_app_process_complete),
                    getResources().getString(R.string.no), getResources().getString(R.string.yes), "processCompleteA");
        }
    }

    @Override
    public void routeDetails() {
        Intent intent = new Intent(HomeActivity.this, RouteDetailsActivity.class);
        startActivity(intent);
    }

    @Override
    public void testPrint() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Test_Print_do),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no), "TestPrint");
        } else {
            showAlertDialog("", getResources().getString(R.string.Test_Print_do),
                    getResources().getString(R.string.no), getResources().getString(R.string.yes), "TestPrintA");
        }
    }

    @Override
    public void ImportDatabase() {
        if (languageManager.getLang().equals("en")) {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_import_database), getResources().getString(R.string.yes), getResources().getString(R.string.no), "import");
        } else {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_import_database), getResources().getString(R.string.no), getResources().getString(R.string.yes), "importA");
        }

    }

    @Override
    public void finished(String page) {
//        logFile.generateHeadLineLog("Order Request data");
//        logFile.generateKeyValueLog("CustomerID", customer_id);
//        logFile.generateKeyValueLog("TransactionID", transaction_id);
////
//        logFile.generateKeyValueLog("Remark", "");//Comment
//        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
//        logFile.generateKeyValueLog("Vat", stvVat.trim());
//        logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
//        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
//        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
//        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
//        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
//        logFile.generateKeyValueLog("Status", "success");

        buttonDisable();
    }

    @Override
    public void Status(String status) {
        if (status.equals("Y")) {

            StartEndDayProcessSharedPref.setAppProcessComplete(true);
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
            buttonDisable();
            //getEndorsementStatus();
            getSettlmentStatus();
        } else {
            StartEndDayProcessSharedPref.setAppProcessComplete(false);

        }

    }

    @Override
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });

    }

    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "", "");
            }
        });
    }
    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
//                        "", "", "");
                Intent intent = new Intent(HomeActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "TestPrint");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);
            }
        });
    }

    @Override
    public void ExitSuccessful(String date, String time,String udpID) {
        StartEndDayProcessSharedPref.setIsStartDay(true);
        StartEndDayProcessSharedPref.setUdpId(udpID);
        StartEndDayProcessSharedPref.setIsSettlementDone(false);
        StartEndDayProcessSharedPref.setStartDayFlag("N");
        LoginSharedPref.setIsEndDay(false);

        StartEndDayProcessSharedPref.setStartDate(date);
        StartEndDayProcessSharedPref.setStartTime(time);
        StartEndDayProcessSharedPref.setStartDayApproval(true);

//        masterdatanotification();
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {

            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
            manual.checkThenInsertMasterPHPTagsToDB();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }


    }

    @Override
    public void RejectedStatus() {
        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.start_day_approval_rejected),
                getResources().getString(R.string.ok), "", "");
        for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
            PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
        }

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {

            ManualDownload manual = new ManualDownload(HomeActivity.this, "home", HomeActivity.activity);
            manual.checkThenInsertMasterPHPTagsToDB();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    @Override
    public void importDatabase(String dbURL) {

        if (!pbDownloadDatabase.isShowing()) {
            pbDownloadDatabase.setCancelable(false);
            pbDownloadDatabase.setTitle(getResources().getString(R.string.Please_wait));
            pbDownloadDatabase.setDescription(getResources().getString(R.string.downloading_files));
            pbDownloadDatabase.show();

        }
        downloadDatabase(dbURL, "SFAAPPDB.DB");

    }
    private void downloadDatabase(String fileUrl, String fileName) {
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url(fileUrl)
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                e.printStackTrace();
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (!response.isSuccessful()) {
                    throw new IOException("Unexpected code " + response);
                }

                // Save temp file
                File file = new File(getApplicationContext().getFilesDir(), fileName);
                try (BufferedSink sink = Okio.buffer(Okio.sink(file))) {
                    sink.writeAll(response.body().source());
                }

                Log.d("Download", "Database downloaded: " + file.getAbsolutePath());

                // Replace existing database
                replaceDatabase(file, "SFAAPPDB.DB"); // <- make sure this matches your local DB name
            }
        });
    }
    private void replaceDatabase(File downloadedFile, String dbName) {
        File dbPath = getDatabasePath(dbName);

        try {
            // 1. Validate downloaded file
            try (RandomAccessFile raf = new RandomAccessFile(downloadedFile, "r")) {
                byte[] header = new byte[16];
                raf.read(header);
                String headerStr = new String(header, StandardCharsets.US_ASCII);
                if (!headerStr.startsWith("SQLite format 3")) {
                    throw new IOException("Downloaded file is not a valid SQLite DB");
                }
            }

            // 2. Close any open connections
            SQLiteDatabase.releaseMemory();

            // 3. Delete old DB if exists
            if (dbPath.exists()) {
                boolean deleted = dbPath.delete();
                Log.d("DBReplace", "Old DB deleted: " + deleted);
            }

            // 4. Move downloaded file to databases directory
            File targetDir = dbPath.getParentFile();
            if (!targetDir.exists()) targetDir.mkdirs();

            File newFile = new File(targetDir, dbName);
            boolean moved = downloadedFile.renameTo(newFile);
            Log.d("DBReplace", "New DB moved: " + moved + " -> " + newFile.getAbsolutePath());

            if (pbDownloadDatabase != null && pbDownloadDatabase.isShowing()) {
                pbDownloadDatabase.dismiss();
            }
            new Handler(Looper.getMainLooper()).post(() -> {
                showAlertDialog(
                        "",
                        getResources().getString(R.string.download_completed_successfully),
                        getResources().getString(R.string.ok),
                        "",
                        ""
                );
            });


        } catch (Exception e) {
            Log.e("DBReplace", "Failed to replace DB: " + e.getMessage(), e);
            if (downloadedFile.exists()) downloadedFile.delete(); // cleanup bad file
        }

    }




    class IncomingMessageHandler extends Handler {
        @Override
        public void handleMessage(Message msg) {
            super.handleMessage(msg);

            if (msg.what == LocationUpdatesService.LOCATION_MESSAGE) {
                Location obj = (Location) msg.obj;
              //  liveLocationUpdate("" + obj.getLatitude() + "," + obj.getLongitude());
                GeoCodeStart = "" + obj.getLatitude() + "," + obj.getLongitude();
            }
        }
    }

    private File createFolderForPrinting() {
        File publicDir = new File(
                Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS),
                "SFA/Print"
        );
        boolean usePublic = false;

        try {
            if (!publicDir.exists()) {
                if (publicDir.mkdirs()) {
                    usePublic = true;
                }
            } else {
                // Directory exists, check write permission
                File testFile = new File(publicDir, "test_write_check.tmp");
                if (testFile.exists()) {
                    testFile.delete();
                }
                if (testFile.createNewFile()) {
                    testFile.delete();
                    usePublic = true;
                }
            }
        } catch (Exception e) {
            usePublic = false;
        }

        File folder;
        if (usePublic) {
            folder = publicDir;
        } else {
            // Fallback
            if (getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) != null) {
                folder = new File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "SFA/Print");
            } else {
                folder = new File(getFilesDir(), "SFA/Print");
            }
        }

        if (!folder.exists()) {
            folder.mkdirs();
        }
        return folder;
    }


    //VanPdf
    public void createVanPdf() {
        StartDayTableAdapter.init(this);
        StockTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);


        //path creation if not exists
        createFolderForPrinting();

        //Data fetching
        String Date1= StartDayTableAdapter.getstartdatetime();
        ArrayList<StockDataModel>  vanStockGoodDataModel = new ArrayList<>();
        vanStockGoodDataModel.addAll(StockTableAdapter.getPDFAllItems());
        ArrayList<BadStockDataModel>   vanStockBadDataModel = new ArrayList<>();
        vanStockBadDataModel.addAll(BadStockTableAdapter.getPDFAllItems());

        int pageHeight = 66;
        pageHeight = pageHeight + 57;


        //pdf init
        PdfDocument pdfDocument = new PdfDocument();
        PdfDocument.PageInfo mypageInfo = new PdfDocument.PageInfo.Builder(162, pageHeight, 1).create();
        PdfDocument.Page myPage = pdfDocument.startPage(mypageInfo);
        Canvas canvas = myPage.getCanvas();


        //Header
        Paint headerTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        headerTitle.setTextSize(2f);
        headerTitle.setTextAlign(Paint.Align.LEFT);
        canvas.drawText("KUWAIT DAIRY COMPANY", 5, 10, headerTitle);
        canvas.drawText("Salebyia block 1 building 68-69,P.O.BOX 3240,Safat 13033 Kuwait", 5, 12.5f, headerTitle);
        canvas.drawText("Tel:(+965)22257212", 5, 15, headerTitle);
        canvas.drawText("Fax:(+965)24676612", 5, 17.5f, headerTitle);

        Paint bitmapPaint = new Paint(Paint.FILTER_BITMAP_FLAG);
        Bitmap bmp = BitmapFactory.decodeResource(getResources(), R.drawable.kd500);
        Bitmap scaledbmp = Bitmap.createScaledBitmap(bmp, 40, 30, false);
        scaledbmp.setDensity(DisplayMetrics.DENSITY_XXXHIGH);
        canvas.drawBitmap(scaledbmp, 68.5f, 0, bitmapPaint);

        headerTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("شركة الألبان الكويتية", 157, 10, headerTitle);
        canvas.drawText("صليبية منع 1 بناء 68-69 صندوق بريد 3240 الصفاة 13033 الكويت", 157, 12.5f, headerTitle);
        canvas.drawText("هاتف:(+965)22257212", 157, 15, headerTitle);
        canvas.drawText("فاكس:(+965)24676612", 157, 17.5f, headerTitle);

        //vanStock Header

        //Larger heading 1
        Paint generatedHeadTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedHeadTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        generatedHeadTitle.setTextAlign(Paint.Align.CENTER);
        generatedHeadTitle.setTextSize(3f);
        canvas.drawText("INVENTORY REPORT      تقرير المخزونات", 81, 25, generatedHeadTitle);



        //Heading details
        Paint generatedTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
        generatedTitle.setTextAlign(Paint.Align.LEFT);
        generatedTitle.setTextSize(2.5f);
        canvas.drawText("DATE", 5, 33, generatedTitle);
        canvas.drawText(": " + Date1, 28, 33, generatedTitle);
        canvas.drawText("SM#  & NAME", 5, 36, generatedTitle);
        canvas.drawText(": " + LoginSharedPref.getUserCode() + " - " + LoginSharedPref.getUserName(), 28, 36, generatedTitle);
        canvas.drawText("ROUTE# & NAME", 5, 39, generatedTitle);
        canvas.drawText(": " + LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName(), 28, 39, generatedTitle);


        generatedTitle.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("تاريخ", 157, 33, generatedTitle);
        canvas.drawText(Date1 + " :", 134, 33, generatedTitle);
        canvas.drawText("رمز واسم البائع", 157, 36, generatedTitle);
        canvas.drawText(LoginSharedPref.getUserCode() + " - " + LoginSharedPref.getUserName() + " :" , 134, 36, generatedTitle);
        canvas.drawText("رمز الطريق واسمه", 157, 39, generatedTitle);
        canvas.drawText(LoginSharedPref.getRouteCode() + " - " + LoginSharedPref.getRouteName() + " :", 134, 39, generatedTitle);

        int y = 39;
         //VanStock Details
        //Good return
        if (vanStockGoodDataModel.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(3f);
            canvas.drawText(" GOOD STOCK    مخزون جيد", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(2f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("فنصلا مقر", 5, y + 16, columnNameTitle);
            canvas.drawText("ITEM NO", 5, y + 18, columnNameTitle);
            canvas.drawText("يزيلجنلااب فصولا", 16, y + 16, columnNameTitle);
            canvas.drawText("ENGLISH DESCRIPTION", 16, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("يبرعلاب فصولا", 62, y + 16, columnNameTitle);
            canvas.drawText("ARABIC DESCRIPTION", 62, y + 18, columnNameTitle);
            canvas.drawText("صافي التحميل", 77, y + 16, columnNameTitle);
            canvas.drawText("NET LOAD", 77, y + 18, columnNameTitle);
            canvas.drawText("العائد الصافي", 91, y + 16, columnNameTitle);
            canvas.drawText("NET RET", 91, y + 18, columnNameTitle);
            canvas.drawText("انقله خارجا", 107, y + 16, columnNameTitle);
            canvas.drawText("TRANSFER OUT", 107, y + 18, columnNameTitle);
            canvas.drawText("صافي المبيعات", 121, y + 16, columnNameTitle);
            canvas.drawText("NET SALES", 121, y + 18, columnNameTitle);
            canvas.drawText("كمية مجانية", 133, y + 16, columnNameTitle);
            canvas.drawText("FREE QTY", 133, y + 18, columnNameTitle);
            canvas.drawText("متاح", 145, y + 16, columnNameTitle);
            canvas.drawText("AVAILABLE", 145, y + 18, columnNameTitle);

            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 19, 157, y + 19, columnNameUnderLine);

            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(2f);

            y = y + 19;

            for (int inv = 0; inv < vanStockGoodDataModel.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(vanStockGoodDataModel.get(inv).getItem_id()), 4), 5, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(vanStockGoodDataModel.get(inv).getItem_id()), 20), 16, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(vanStockGoodDataModel.get(inv).getItem_id()), 20), 62, y2, columnValueTitle);

                int TotLoadinQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getLoadinqty());
                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
               //distribution in H
                String[] returnArrayH = getQtyDistribution(uomList,String.valueOf(TotLoadinQty));
                int Loadinhigheruomqty=Integer.parseInt(returnArrayH[1]);
                String LoadinHigherUOMname=returnArrayH[3];
                if(LoadinHigherUOMname.equals("0"))
                { LoadinHigherUOMname=""; }
                //distribution in L
                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int Loadinhloweruomqty=Integer.parseInt(returnArrayL[1]);
                String LoadinLowerUOMname=returnArrayL[3];
                if(LoadinLowerUOMname.equals("0"))
                { LoadinLowerUOMname=""; }

                canvas.drawText( String.valueOf(Loadinhloweruomqty)  + " " + LoadinLowerUOMname, 77, y2, columnValueTitle);
                canvas.drawText( String.valueOf(Loadinhigheruomqty)  + " " + LoadinHigherUOMname, 72, y2, columnValueTitle);

                int TotGrQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getGrqty());


                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH1 = getQtyDistribution(uomList1,String.valueOf(TotGrQty));
                int Grhigheruomqty=Integer.parseInt(returnArrayH1[1]);
                String GrHigherUOMname=returnArrayH1[3];
                if(GrHigherUOMname.equals("0"))
                {
                    GrHigherUOMname="  ";
                }

                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                int Grhloweruomqty=Integer.parseInt(returnArrayL1[1]);
                String GrLowerUOMname=returnArrayL1[3];
                if(GrLowerUOMname.equals("0"))
                {
                    GrLowerUOMname="  ";
                }

                canvas.drawText( String.valueOf(Grhloweruomqty)  + " " + GrLowerUOMname, 92, y2, columnValueTitle);
                canvas.drawText( String.valueOf(Grhigheruomqty)  + " " + GrHigherUOMname, 87, y2, columnValueTitle);


                int TotOffloadQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getOffloadqty());

                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH3 = getQtyDistribution(uomList3,String.valueOf(TotOffloadQty));
                int Offloadhigheruomqty=Integer.parseInt(returnArrayH3[1]);
                String OffloadHigherUOMname=returnArrayH3[3];
                if(OffloadHigherUOMname.equals("0"))
                {
                    OffloadHigherUOMname="  ";
                }
                String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                int Offloadhloweruomqty=Integer.parseInt(returnArrayL3[1]);
                String OffloadLowerUOMname=returnArrayL3[3];
                if(OffloadLowerUOMname.equals("0"))
                {
                    OffloadLowerUOMname="  ";
                }

                canvas.drawText( String.valueOf(Offloadhloweruomqty)  + " " + OffloadLowerUOMname, 107, y2, columnValueTitle);
                canvas.drawText( String.valueOf(Offloadhigheruomqty)  + " " + OffloadHigherUOMname, 102, y2, columnValueTitle);


                int TotSlQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getSlqty());

                ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
                uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH2 = getQtyDistribution(uomList2,String.valueOf(TotSlQty));
                int Slhigheruomqty=Integer.parseInt(returnArrayH2[1]);
                String SlHigherUOMname=returnArrayH2[3];
                if(SlHigherUOMname.equals("0"))
                {
                    SlHigherUOMname="  ";
                }
                String[] returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
                int Slhloweruomqty=Integer.parseInt(returnArrayL2[1]);
                String SlLowerUOMname=returnArrayL2[3];
                if(SlLowerUOMname.equals("0"))
                {
                    SlLowerUOMname="  ";
                }


                canvas.drawText( String.valueOf(Slhloweruomqty)  + " " + SlLowerUOMname, 121, y2, columnValueTitle);
                canvas.drawText( String.valueOf(Slhigheruomqty)  + " " + SlHigherUOMname, 116, y2, columnValueTitle);

                int TotfreeQty=Integer.parseInt(vanStockGoodDataModel.get(inv).getFreeqty());

                ArrayList<SpinnerDataModelUOM> uomList5 = new ArrayList<>();
                uomList5.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));
                String[] returnArrayH5 = getQtyDistribution(uomList5,String.valueOf(TotfreeQty));
                int freehigheruomqty=Integer.parseInt(returnArrayH5[1]);
                String freeHigherUOMname=returnArrayH5[3];
                if(freeHigherUOMname.equals("0"))
                {
                    freeHigherUOMname="  ";
                }
                String[] returnArrayL5 = getLQtyDistribution(uomList5, returnArrayH5[2]);
                int freehloweruomqty=Integer.parseInt(returnArrayL5[1]);
                String freeLowerUOMname=returnArrayL5[3];
                if(freeLowerUOMname.equals("0"))
                {
                    freeLowerUOMname="  ";
                }

                canvas.drawText( String.valueOf(freehloweruomqty)  + " " + freeLowerUOMname, 133, y2, columnValueTitle);
                canvas.drawText( String.valueOf(freehigheruomqty)  + " " + freeHigherUOMname, 128, y2, columnValueTitle);


                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockGoodDataModel.get(inv).getItem_id()));

                String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockGoodDataModel.get(inv).getQuantity());
                int VanSthigheruomqty=Integer.parseInt(returnArrayH4[1]);
                String VanStkHigherUOMname=returnArrayH4[3];
                if(VanStkHigherUOMname.equals("0"))
                {
                    VanStkHigherUOMname="  ";
                }
                String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                int VanSthloweruomqty=Integer.parseInt(returnArrayL4[1]);
                String VanStLowerUOMname=returnArrayL4[3];
                if(VanStLowerUOMname.equals("0"))
                {
                    VanStLowerUOMname="  ";
                }

                canvas.drawText( String.valueOf(VanSthloweruomqty)  + " " + VanStLowerUOMname, 145, y2, columnValueTitle);
                canvas.drawText( String.valueOf(VanSthigheruomqty)  + " " + VanStkHigherUOMname, 140, y2, columnValueTitle);

                y = y + 5;

            }

            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;




        }

        //bad return

        if (vanStockBadDataModel.size() > 0) {

            Paint detailTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            detailTitle.setTextAlign(Paint.Align.CENTER);
            detailTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            detailTitle.setTextSize(3f);
            canvas.drawText("BAD STOCK    مخزون سيء", 81, y + 7, detailTitle);


            //Line 1
            Paint columnNameUnderLine = new Paint();
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 14, 157, y + 14, columnNameUnderLine);


            //Table column name
            Paint columnNameTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnNameTitle.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
            columnNameTitle.setTextSize(2f);
            columnNameTitle.setTextAlign(Paint.Align.LEFT);
            canvas.drawText("فنصلا مقر", 5, y + 16, columnNameTitle);
            canvas.drawText("ITEM NO", 5, y + 18, columnNameTitle);
            canvas.drawText("يزيلجنلااب فصولا", 16, y + 16, columnNameTitle);
            canvas.drawText("ENGLISH DESCRIPTION", 16, y + 18, columnNameTitle);
            columnNameTitle.setTextAlign(Paint.Align.RIGHT);
            canvas.drawText("يبرعلاب فصولا", 62, y + 16, columnNameTitle);
            canvas.drawText("ARABIC DESCRIPTION", 62, y + 18, columnNameTitle);
            canvas.drawText("العائد الصافي", 77, y + 16, columnNameTitle);
            canvas.drawText("NET RET", 77, y + 18, columnNameTitle);
            canvas.drawText("انقله خارجا", 94, y + 16, columnNameTitle);
            canvas.drawText("TRANSFER OUT", 94, y + 18, columnNameTitle);
            canvas.drawText("متاح", 106, y + 16, columnNameTitle);
            canvas.drawText("AVAILABLE", 106, y + 18, columnNameTitle);


            //Line 2
            columnNameUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 19, 157, y + 19, columnNameUnderLine);

            //Table Coloum Value
            Paint columnValueTitle = new Paint(Paint.LINEAR_TEXT_FLAG);
            columnValueTitle.setTextSize(2f);

            y = y + 19;

            for (int inv = 0; inv < vanStockBadDataModel.size(); inv++) {
                int y2 = y + 5;
                columnValueTitle.setTextAlign(Paint.Align.LEFT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemCode(vanStockBadDataModel.get(inv).getItem_id()), 4), 5, y2, columnValueTitle);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleItemDesc(vanStockBadDataModel.get(inv).getItem_id()), 20), 16, y2, columnValueTitle);
                columnValueTitle.setTextAlign(Paint.Align.RIGHT);
                canvas.drawText(setStringLength(RouteItemsTableAdapter.getSingleArabicItemName(vanStockBadDataModel.get(inv).getItem_id()), 20), 62, y2, columnValueTitle);

                int TotBrQty=Integer.parseInt(vanStockBadDataModel.get(inv).getBrqty());
                ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
                uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));
                String[] returnArrayH1 = getQtyDistribution(uomList1,String.valueOf(TotBrQty));
                int Brhigheruomqty=Integer.parseInt(returnArrayH1[1]);
                String BrHigherUOMname=returnArrayH1[3];
                if(BrHigherUOMname.equals("0"))
                {
                    BrHigherUOMname="";
                }
                String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
                int Brhloweruomqty=Integer.parseInt(returnArrayL1[1]);
                String BrLowerUOMname=returnArrayL1[3];
                if(BrLowerUOMname.equals("0"))
                {
                    BrLowerUOMname="";
                }
                canvas.drawText( String.valueOf(Brhloweruomqty)  + " " + BrLowerUOMname, 77, y2, columnValueTitle);
                canvas.drawText( String.valueOf(Brhigheruomqty)  + " " + BrHigherUOMname, 72, y2, columnValueTitle);


                int TotOffloadQty=Integer.parseInt(vanStockBadDataModel.get(inv).getOffloadqty());
                ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
                uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));
                String[] returnArrayH3 = getQtyDistribution(uomList3,String.valueOf(TotOffloadQty));
                int Offloadhigheruomqty=Integer.parseInt(returnArrayH3[1]);
                String OffloadHigherUOMname=returnArrayH3[3];
                if(OffloadHigherUOMname.equals("0"))
                {
                    OffloadHigherUOMname="";
                }
                String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
                int Offloadhloweruomqty=Integer.parseInt(returnArrayL3[1]);
                String OffloadLowerUOMname=returnArrayL3[3];
                if(OffloadLowerUOMname.equals("0"))
                {
                    OffloadLowerUOMname="";
                }

                canvas.drawText( String.valueOf(Offloadhloweruomqty)  + " " + OffloadLowerUOMname, 94, y2, columnValueTitle);
                canvas.drawText( String.valueOf(Offloadhigheruomqty)  + " " + OffloadHigherUOMname, 81, y2, columnValueTitle);

                ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
                uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(vanStockBadDataModel.get(inv).getItem_id()));

                String[] returnArrayH4 = getQtyDistribution(uomList4, vanStockBadDataModel.get(inv).getQuantity());
                int VanSthigheruomqty=Integer.parseInt(returnArrayH4[1]);
                String VanStkHigherUOMname=returnArrayH4[3];
                if(VanStkHigherUOMname.equals("0"))
                {
                    VanStkHigherUOMname="";
                }
                String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
                int VanSthloweruomqty=Integer.parseInt(returnArrayL4[1]);
                String VanStLowerUOMname=returnArrayL4[3];
                if(VanStLowerUOMname.equals("0"))
                {
                    VanStLowerUOMname="";
                }

                canvas.drawText( String.valueOf(VanSthloweruomqty)  + " " + VanStLowerUOMname, 106, y2, columnValueTitle);
                canvas.drawText( String.valueOf(VanSthigheruomqty)  + " " + VanStkHigherUOMname, 101, y2, columnValueTitle);

                y = y + 5;

            }

            //Line 3
            Paint columnValueUnderLine = new Paint();
            columnValueUnderLine.setStrokeWidth(0.5f);
            canvas.drawLine(5, y + 2, 157, y + 2, columnValueUnderLine);
            y = y + 2;


        }

        // footer 1
        Paint columnFooter = new Paint(Paint.LINEAR_TEXT_FLAG);
        columnFooter.setTypeface(Typeface.create(Typeface.DEFAULT, Typeface.BOLD));
        columnFooter.setTextSize(2f);
        columnFooter.setTextAlign(Paint.Align.RIGHT);
        canvas.drawText("S.SUPERVISOR", 112, y + 20, columnFooter);

        pdfDocument.finishPage(myPage);
        File file = new File(createFolderForPrinting(), "RP4.pdf");

        try {
            pdfDocument.writeTo(new FileOutputStream(file));
            // Toast.makeText(HomeActivity.this, "PDF file generated successfully.", Toast.LENGTH_SHORT).show();
        } catch (IOException e) {

            e.printStackTrace();
        }
        pdfDocument.close();
    }

    public String setStringLength(String str, int length) {
        if(str != null) {
            return str.length() < length ? str : str.substring(0, length);
        }else{
            return "";
        }
    }

    private ArrayList<SalesDetailDataModel> getInvFilterByType(ArrayList<SalesDetailDataModel> list, String type) {
        ArrayList<SalesDetailDataModel> filteredData = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getTransactionType().equals(type)) {
                filteredData.add(list.get(i));
            }
        }
        return filteredData;
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private void checkOpeningStock() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.OpeningStockStatusPHP)
                .setTag(Constants.OpeningStockStatusTag)
                .setListener(this)
                .setKeys(Constants.OpeningStockStatusKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId() })// StartEndDayProcessSharedPref.getUdpId()})
                .setSupplementary(null)
                .setLogfile(true)
                .start();

    }
    private void StartDayPhps() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetWebservicesPHP)
                    .setKeys(Constants.GetWebservicesKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteType()})
                    .setTag(Constants.GetWebservicesTag)
                    .setListener(this)
                    .setExcludePrinting("")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
}