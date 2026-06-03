package com.product.sfa;


import android.Manifest;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Environment;
import android.os.Looper;
import android.os.Message;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.core.widget.NestedScrollView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.bumptech.glide.Glide;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.progressindicator.CircularProgressIndicator;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.DexterError;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.PermissionRequestErrorListener;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.KPIs.AssetAdding.AssetAddingDetailKpiActivity;
import com.product.sfa.KPIs.AssetAdding.AssetAddingStatusKPIActivity;
import com.product.sfa.KPIs.JourneyPlan.JourneyPlanActivity;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.KPIsNewActivity;
import com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey.AssignedSurveyActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.RouteDeliveriesActivity;
import com.product.sfa.KPIs.Tasks.KPIMerchCompletedTaskActivity;
import com.product.sfa.KPIs.TodaysServiceJob.TodaysServiceJobActivity;
import com.product.sfa.KPIs.assetRemovalRequests.AssetRemovalStatusKPIActivity;
import com.product.sfa.KPIs.assetRemovalRequests.AssetRemovalTodaysAssignedActivity;
import com.product.sfa.customer.customerlist.CustomerListActivity;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.customer.customeroperation.Notification.NotificationAlertNewFragment;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.startexitprocess.StartDayListener;
import com.product.sfa.customer.newCustomerList.CustomerDetailDeliveryNewActivity;
import com.product.sfa.customer.newCustomerList.CustomerDetailNewActivity;
import com.product.sfa.customer.newCustomerList.NewCustomerListActivity;
import com.product.sfa.inventory.EmployeeCodeFragment;
import com.product.sfa.inventory.InventoryDynamicActivity;
import com.product.sfa.inventory.InventoryDynamicNewActivity;
import com.product.sfa.inventory.NewEmployeeFragmentCodeDesign;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferActivity;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.inventory.coupons.CouponsNewActivity;
import com.product.sfa.inventory.inventoryreconfirmation.InventoryReconfirmationHeaderActivity;
import com.product.sfa.inventory.loadRequest.LoadRequestActivity;
import com.product.sfa.inventory.loadin.LoadInHomeActivity;
import com.product.sfa.inventory.loadin.LoadInHomeNewActivity;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadout.LoadOutActivity;
import com.product.sfa.inventory.vanstock.VanStockActivity;
import com.product.sfa.inventory.vanstock.Vanstocknew.VanStockDetailNewActivity;
import com.product.sfa.lmd.Inventory.InventoryHomeDynamicActivity;
import com.product.sfa.lmd.Inventory.InventoryHomeLmdNewDynamicActivity;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.CusOperationsDynamicActivity;
import com.product.sfa.lmd.kpi.LmdKpiActivity;
import com.product.sfa.lmd.kpi.Return.KPIReturnActivity;
import com.product.sfa.lmd.kpi.delivery.KpiDeliveryHeaderActivity;
import com.product.sfa.login.LoginActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.newHome.EndDayFragmentNew;
import com.product.sfa.newHome.OrderDetailsDataModel;
import com.product.sfa.newHome.RoutineCheckupFragment;
import com.product.sfa.newHome.StartDayFragment;
import com.product.sfa.newHome.TargetWidgetDataModel;
import com.product.sfa.newHome.ToBeCollectedFragment;
import com.product.sfa.newHome.UpcomingVisitCustomerAdapter;
import com.product.sfa.notification.NotificationActivity;
import com.product.sfa.routesetting.RouteSettingListDataModel;
import com.product.sfa.settlement.EmployeeCodeSettlementFragment;
import com.product.sfa.settlement.payment.PaymentActivity;
import com.product.sfa.settlement.payment.SettlementInitiationActivity;
import com.product.sfa.startdayenddayprocess.AppProcessComplete;
import com.product.sfa.startdayenddayprocess.EndDayDialogFragment;
import com.product.sfa.startdayenddayprocess.OnStartDayCompletionListener;
import com.product.sfa.startdayenddayprocess.RouteDetailsActivity;
import com.product.sfa.startdayenddayprocess.StartDayActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.PermissionHelper;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OfflineHomeWidgetTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OnlineWidgetHomeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AppConfigurationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.AssetTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusSpecialPriceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerLicenseExpiryTable;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.FrequentlyBoughtItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.GetWebserviceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.LiveLocationTrackingAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PreviousLoadRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RBCouponCountTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteSettingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceChargesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceRequestMasterTableAdapter;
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
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.LocationForegroundService;
import com.product.sfa.utils.volley.LocationUpdatesService;
import com.product.sfa.utils.volley.WarehouseStockForegroundService;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import android.os.Handler;
import android.widget.Toast;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okio.BufferedSink;
import okio.Okio;

import static android.Manifest.permission.ACCESS_BACKGROUND_LOCATION;
import static android.Manifest.permission.ACCESS_FINE_LOCATION;
import static android.Manifest.permission.READ_EXTERNAL_STORAGE;
import static android.Manifest.permission.READ_MEDIA_IMAGES;
import static android.Manifest.permission.READ_MEDIA_VIDEO;
import static android.Manifest.permission.WRITE_EXTERNAL_STORAGE;
import static android.view.View.GONE;
import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AppProcessCompletePHP;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteRequestKeys;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementJson;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementPHP;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteSettlementTag;
import static com.product.sfa.utils.volley.Constants.AppProcessCompleteTag;
import static com.product.sfa.utils.volley.Constants.GetAttendedServiceJobsCountPHP;
import static com.product.sfa.utils.volley.Constants.GetAttendedServiceJobsCountRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetAttendedServiceJobsCountTag;
import static com.product.sfa.utils.volley.Constants.GetWebservicesPHP;
import static com.product.sfa.utils.volley.Constants.InsDatabaseImportRequestPHP;
import static com.product.sfa.utils.volley.Constants.InsDatabaseImportRequestTag;
import static com.product.sfa.utils.volley.Constants.NotificationCETag;
import static com.product.sfa.utils.volley.Constants.NotificationPHP;
import static com.product.sfa.utils.volley.Constants.NotificationRequestKeys;
import static com.product.sfa.utils.volley.Constants.NotificationTag;
import static com.product.sfa.utils.volley.Constants.OpeningStockStatusTag;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCount;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountKeys;
import static com.product.sfa.utils.volley.Constants.SelCusVisitCountTag;
import static com.product.sfa.utils.volley.Constants.SelEndorsementStatusPHP;
import static com.product.sfa.utils.volley.Constants.SelEndorsementStatusRequestKeys;
import static com.product.sfa.utils.volley.Constants.SelEndorsementStatusTag;
import static com.product.sfa.utils.volley.Constants.SelGetLoadOutCountPHP;
import static com.product.sfa.utils.volley.Constants.SelGetLoadOutCountTag;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusKeys;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusNewKeys;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusNewPHP;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusNewTag;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusPHP;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusTag;
import static com.product.sfa.utils.volley.Constants.SelVanStockPHP;
import static com.product.sfa.utils.volley.Constants.SelVanStockTag;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationPHP;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.footerLogoTag;
import static com.product.sfa.utils.volley.Constants.masterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.transactionsequenceJson;
import static com.product.sfa.utils.volley.Constants.transactionsequencePHP;
import static com.product.sfa.utils.volley.Constants.transactionsequenceTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetDispatchOrderCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetDispatchOrderCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetDispatchOrderCountTag;
import static com.product.sfa.utils.volley.ConstantsNew.DeliveryCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.DeliveryCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.DeliveryCountTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetHomeSettingsJson;
import static com.product.sfa.utils.volley.ConstantsNew.GetHomeSettingsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetHomeSettingsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetHomeSettingsTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetSalesQtnCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetSalesQtnCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetSalesQtnCountTag;
import static com.product.sfa.utils.volley.ConstantsNew.HomeMerchSurveyTaskJson;
import static com.product.sfa.utils.volley.ConstantsNew.HomeMerchSurveyTaskKeys;
import static com.product.sfa.utils.volley.ConstantsNew.HomeMerchSurveyTaskPHP;
import static com.product.sfa.utils.volley.ConstantsNew.HomeMerchSurveyTaskTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetRtnDelCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetRtnDelCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetRtnDelCountTag;
import static com.product.sfa.utils.volley.ConstantsNew.MonthlySalesTargetKeys;
import static com.product.sfa.utils.volley.ConstantsNew.MonthlySalesTargetPHP;
import static com.product.sfa.utils.volley.ConstantsNew.MonthlySalesTargetTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelOutstandingCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelOutstandingCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelOutstandingCountTag;
import static com.product.sfa.utils.volley.ConstantsNew.TodaysSalesTargetKeys;
import static com.product.sfa.utils.volley.ConstantsNew.TodaysSalesTargetPHP;
import static com.product.sfa.utils.volley.ConstantsNew.TodaysSalesTargetTag;
import static com.product.sfa.utils.volley.ConstantsNew.ViewRouteMapPHP;
import static com.product.sfa.utils.volley.ConstantsNew.ViewRouteMapTag;


public class NewHomeActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, ManualDownload.ManualDownloadComplete,
        OnStartDayCompletionListener, AppProcessComplete,CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownloadCallback, HomeMenuListeners , Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack, StartDayListener{

    public static final String MESSENGER_INTENT_KEY = "msg-intent-key";
    // location updates interval - 10sec
    private static final long UPDATE_INTERVAL_IN_MILLISECONDS = 10000;
    private static final long FASTEST_UPDATE_INTERVAL_IN_MILLISECONDS = 5000;
    private static final int REQUEST_PERMISSIONS_REQUEST_CODE = 34;
    private static final String TAG = NewHomeActivity.class.getSimpleName();
    private static final int REQUEST_CHECK_SETTINGS = 100;
    private static NewHomeActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    ArrayList<TargetWidgetDataModel> LoadInList = new ArrayList<>();
    ProgressBar progressBar;
    String cusShortName;
    String manualandLogfileFlag = "N";
    String mdnId = "";
    public ProgressBar pbDataSync;
    public ProgressBar pbMasterDownloadApp;
    public ProgressBar progressBarLog;
    private long downloadId;
    private BroadcastReceiver onComplete;
    ImageView ivLogOut, ivManualDownload, ivlogUpload, ivNotificationDot, ivLogo;
    CardView cvStartDay, cvEndDay;
    ProgressBar pbMasterDownload;
    ProgressBar pbUploadLogFile;
    ProgressBar pbDownloadDatabase;
    CustomVolleyRequest customVolleyRequest;
    TextView tvVersionNumber,tvStartDayTime;
    RelativeLayout rlStartDate;
    String currentGeocode = "", pKeyGR = "0", pKeyBR = "0", GeoCodeStart = "",pkeyVantovan = "0",pKeyInVanToVan = "0";
    private LogFile logFile;
    String loh_Id,Status;
    boolean oneTimeFlag, locsettflag, storagesettflag;
    LanguageManager languageManager;
    SwipeRefreshLayout homeSwipeRefresh;
    final float[] dX = {0};
    final float[] startX = {0};
    final long[] touchStartTime = {0};
    final boolean[] isHidden = {false};
    final float[] dXLoadIn = {0}, startXLoadIn = {0};
    final long[] touchStartTimeLoadIn = {0};
    final boolean[] isHiddenLoadIn = {false};
    final float[] dXEndDay = {0}, startXEndDay = {0};
    final long[] touchStartTimeEndDay = {0};
    final boolean[] isHiddenEndDay = {false};

    NestedScrollView scrollview;
    android.widget.ProgressBar progressBar_quotation,progressBar_tasks_completed,progressMonthlySales;
    Animation fadeInAnimation;
    String weekDay,outstanding_amt,over_due_amt,planned_count;
    TextView tv_over_due_amount,tv_over_due_count, tv_plannedheader,tv_plannedvisitcount,tvProgressPercent,tv_month_value,tv_total_days_value,tv_dispatched_order,tv_deliverypendingorders,tv_plannedvisitlabel,



    tv_completed_value,tv_target_amount_value,tv_achieved_value,tv_monthly_gap_value,tv_monthly_gap_percent,tv_salesorder_amount,tv_salesorder_countpoints,tv_quotation_ratio,tvtodayssalesamnt,tvtodaytargetsalesamnt,tvstodayalesmessage,tvsalespts,tvtodayssalesprogress;
    LinearLayout cvKPI,cvInventory, cvCustomer, cvSettlement,ll_planned_leaderboard,ll_sales_target,ll_no_internet_widget,ll_service_job_layout_points_leaderboard,layout_points_leaderboard,schedule_layout_points_leaderboard,layout_sales_order_leaderboard;
    TextView tvWeek,tvDate,tvTimer,tvRouteType,tvDayStartLabel,tvRouteCode,tvUserName;
    TextView tvAssetDelCount,tvAssetRetCount,tv_leaderboard;
    TextView tv_dispatched_order_count,tvSurveyProgressCount,tvAssignedSurveyCount,tvAssignedSurveyPrecnt,tvDeliveryProgressCount,
            tvDeliveryCount,tvDeliveryPrecnt,tvScheduledReturnCount,tvReturnCount,tvReturnPrecnt,tvTodaysDelivery,tvPendingDelivery,
            tvservice_job_ProgressPercent,tv_service_job_attended_progress_text,tv_tasks_completed_progress_text,tv_pendingdelivery_order_count,tv_monthly_sales_Progress;

    RecyclerView rv_customerlist;
    private UpcomingVisitCustomerAdapter customerAdapter;
    ImageView ivMenu,ivBellNotification,ivToggle,ivAssetRetrieve,ivAssetDelivery,iv_cus_icon,ivWinnerTag,ivDispatchedOrder,ivPendingDelivery,ivJourneyPlan,iv_loadin_icon,iv_endday_icon,ivProfileImage;
    TextView tvAssetDeliveryLabel,tvAssetDeliveryCount,tvAssetRetrieveLabel,tvAssetRetrieveCount,tv_assets_tracked_progress_text,
            tvPointsCount,tvPointsLabel,tvViewLeaderboard,tv_StratedCus,tvGreetingsText;
    private ArrayList<RouteSettingListDataModel> routeSettingsList = new ArrayList<>();
    Button btnStartDay;
    View viewBg2,delivery_percent_widget,scheduled_return_widget;
    RelativeLayout rl_planned_visit,rl_overdue_tobe_collected,rl_todayssaleslayout,rlLoadIn,rlEndDay;
    CircularProgressIndicator progressIndicator,progressIndicatorSJ,cpAssignedSurveyProgressBar,schedulertndelivery,deliveryprogress;
    Handler handler = new Handler();
    long startTime = 0;
    boolean isTimerRunning = false;
    private ArrayList<CustomerDataModel> customerList = new ArrayList<>();

    View ivBluedot ;
    private Boolean autoUpdateFlag = false;
    private String autoUpdateMsg = "", autoUpdateUrl = "",startDayFlag="N";
    android.widget.ProgressBar pbtodayssales;
    private Handler timerHandler = new Handler();
    private Runnable timerRunnable;
    private long startTimeMillis;
    View asset_retrieve_widget,asset_delivery_widget;

    LinearLayout ll_planned_overdue,rl_dispatched_order_home,ll_today_pending_delivery,ll_delivery_return,
            ll_service_job_attended,ll_asset_delivery_retrieve,ll_assets_tracked_task_completed,ll_assets_tracked_points_leaderboard,overdue_layout_points_leaderboard;
    RelativeLayout rl_upcomimgcustomervisit_home,rl_salesorder_quotaion_home,rl_todays_sales_target_home_layout,rl_montly_target_sales_home,rl_quotation;
    View overdue_tobe_collected_widget,planned_visit_widget;
    View dispatched_order_widget,pending_delivery_order;
    View customerVisit;

    View assigned_survey_widget,assets_tracked_widget,tasks_completed_widget,todays_delivery_widget,pending_delivery_widget;
    FrameLayout fl_progress_container;
    LinearLayout expandedLayout,ll_floating_cus,ll_allCustomer;
    RelativeLayout rl_header,rl_viewroutemap,rl_customer_visit_floating,rl_loadin_floating;
    CardView cv_over_due;
//    final float[] dX = {0};
//    final boolean[] isHidden = {false};

    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private  ArrayList<ArCollectionArrayList> overduelist = new ArrayList<>();

    int newCurrentValueSJ=0;
    int newTotalValueSJ=0;
    int astreturn=0;
    int astdel=0;
    int totaldelivery=0;
    int todaysdelivery=0;
    int pendingdelivery=0;
    int schedulecountTotal=0;
    int schedulecount=0;
    double totalovedueamt=0.0,totaloutstanding=0.0;
    int totalRows=0,yRows=0;
    String cus_id,transaction_id;
    private ArrayList<CustomerDataModel> customer_list = new ArrayList<>();
    private ArrayList<CustomerDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    ArrayList<CustomerVisitStatusDataModel> visitStatusDataModels = new ArrayList<>();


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

                            Intent intent1= new Intent(NewHomeActivity.this, PaymentActivity.class);
                            startActivity(intent1);
                        }   else
                        {
                            Intent intent1= new Intent(NewHomeActivity.this, SettlementInitiationActivity.class);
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


            cvCustomer.setAlpha(1.f);
            cvSettlement.setAlpha(1.f);
            cvKPI.setAlpha(1.f);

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

            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                cvSettlement.setAlpha(0.5f);
                cvSettlement.setEnabled(false);

            } else {
                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                    cvSettlement.setAlpha(1.0f);
                    cvSettlement.setEnabled(true);
//                    if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
//                        cvEndDay.setAlpha(1.f);
//                        cvEndDay.setEnabled(true);
//                    }else {
//                        cvEndDay.setAlpha(0.5f);
//                        cvEndDay.setEnabled(false);
//                    }//newhme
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
        try{
            tableInit();
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_new_home);
            createFolderForPrinting();
            cast();
//        isenddaydata();
            HomeSettingsCall();
            OnlineServiceCall();
            OfflineCall();
            locsettflag = false;
            storagesettflag = false;
            initLocationService();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                checkAllPermission();
            }
            else {
                checkAllPermissionBelowSdk33();
            }
            initUpcomingCustomerRecyclerView();
            buttonDisable();
            listeners();
            initView();
            getCustomerData();
            Log.d("webService",LoginSharedPref.getWebServiceList());
            if (StartEndDayProcessSharedPref.getIsStartDay()) {
//               checkThenInsertMasterPHPTagsToDB();
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {

                    ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                    manual.checkThenInsertMasterPHPTagsToDB();


                } else {

                    ll_no_internet_widget.setVisibility(View.VISIBLE);

//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }

            }
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    @Override
    public void onBackPressed() {
        finishAffinity();
    }

    private void isenddaydata() {
        if (LoginSharedPref.getIsEndDay()) {
            StartEndDayProcessSharedPref.setIsSettlementDone(false);
            StartEndDayProcessSharedPref.setAppProcessComplete(false);
            btnStartDay.setVisibility(View.VISIBLE);
            tvDayStartLabel.setVisibility(View.VISIBLE);
            tvDayStartLabel.setText(R.string.Day_has_not_started_yet);
            tvTimer.setVisibility(View.GONE);
            rl_upcomimgcustomervisit_home.setVisibility(GONE);

            cvInventory.setAlpha(0.5f);
            cvKPI.setAlpha(0.5f);
            cvSettlement.setAlpha(0.5f);
            cvCustomer.setAlpha(0.5f);
            rlEndDay.setVisibility(GONE);
            cvInventory.setEnabled(false);
            cvKPI.setEnabled(false);
            cvSettlement.setEnabled(false);
            cvCustomer.setEnabled(false);

        }
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            if (StartEndDayProcessSharedPref.getIsStartDay())
                callForLoadInCustomerListPhp();
            getCustomerData();
            setVisibility();
            setttingValuestoTextview();
            visitStatusDataModels.clear();
            visitStatusDataModels.addAll(CustomerVisitStatusTableAdapter.getOpenedCustomer());
            if(visitStatusDataModels.size()>0) {
                rl_customer_visit_floating.setVisibility(View.VISIBLE);
                tv_StratedCus.setText(visitStatusDataModels.get(0).getCusCode() + " - " + visitStatusDataModels.get(0).getCustName());
            }
            else
                rl_customer_visit_floating.setVisibility(GONE);
            CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
            if (status2.isConnected() != null) {
                ll_no_internet_widget.setVisibility(GONE);
            } else {
                ll_no_internet_widget.setVisibility(View.VISIBLE);
            }


            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());
            if (!(StartEndDayProcessSharedPref.getIsEndDay()) && !(StartEndDayProcessSharedPref.getStartDate().equals(date))) {
                if (StartEndDayProcessSharedPref.getStartDayFlag().equals("N")) {
                    PopUpFragment popAlert = new PopUpFragment();
                    popAlert.show(getSupportFragmentManager(), "popAlert");
                    StartEndDayProcessSharedPref.setStartDayFlag("Y");
                }
            } else {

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
            LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(settingReceiver);



            if (StartEndDayProcessSharedPref.getIsStartDay()) {
                setTimer();
            } else
                btnStartDay.setVisibility(View.VISIBLE);


            int cusCount= CustomerTableAdapter.getCustomerCount();
            if(cusCount > 0)

                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                    rl_upcomimgcustomervisit_home.setVisibility(GONE);

                } else {
                    rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
                }            else
                rl_upcomimgcustomervisit_home.setVisibility(GONE);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    private String getGreetingMessage() {
        int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);

        if (hour >= 4 && hour < 12) {
            return getResources().getString(R.string.good_morning);
        } else if (hour >= 12 && hour < 17) {
            return getResources().getString(R.string.good_afternoon);
        } else  {
            return getResources().getString(R.string.good_evening);
        }
    }

    private void OnlineServiceCall() {
        try{
            CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
            if (status2.isConnected() != null) {
                ll_no_internet_widget.setVisibility(GONE);
            } else {
                ll_no_internet_widget.setVisibility(View.VISIBLE);
            }
            getDispatchedOrderCount();
            getTodaysTarget();
            getMonthlyTarget();
            getAssetDeliveryRetrievalCount();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void OfflineCall() {
        try{
            if(!StartEndDayProcessSharedPref.getIsStartDay()) {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    getPlannedVisit();
                    getSurveyTaskDataWS();
                    AssetsTrackedDataWS();
                    getOverDueData();
                    getSalesOrderQuotationCount();
                    getserviceJobCount();
                    getdeliverycounts();

                }
                else{
                    OverdueOfflineData();
                    getSurveyTaskOfflineData();
                    getAssetTrackedOfflineData();
                    getserviceJobOfflineData();
                    getdeliverycountsOfflineData();
                    plannedDataAfter();
                }
            }
            else {

                getSurveyTaskDataTB();
                getAssetsTrackedDataTB();
                OverdueOfflineData();
                getservicejobDb();
                if(LoginSharedPref.getRouteType().equals("DL"))
                    getdeliverycountDb();
                else
                    getdeliverycountLMDDb();


            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getdeliverycountLMDDb() {
        totalRows = ScheduledReturnTableAdapter.getScheduledReturnCount();
        yRows = ScheduledReturnTableAdapter.getReturnedStatusYCount();
        Log.d("COUNT_CHECK", "yRows = " + yRows + "  totalRows = " + totalRows);

        updateCircularProgress(
                yRows,
                totalRows,
                tvScheduledReturnCount,
                tvReturnPrecnt,
                schedulertndelivery
        );
        int[] summary = DeliveryHeaderTableAdapter.getDeliveryHeaderSummary();

        int totalRows = summary[0];
        int deliveredCount = summary[1];
        int pendingCount = summary[2];
        tvPendingDelivery.setText(String.valueOf(pendingCount));
        tvTodaysDelivery.setText(String.valueOf(deliveredCount));
        updateCircularProgress(
                deliveredCount,
                totalRows,
                tvDeliveryProgressCount,
                tvDeliveryPrecnt,
                deliveryprogress
        );
    }


    private void getdeliverycountDb() {
        // Fetch pending, delivered, total
        int[] summary = RecentOrderDeliveryHeaderTableAdapter.getTodayDeliverySummary();

        int pending = summary[0];
        int deliveredToday = summary[1];
        int total = summary[2];

        // Show in UI
        tvPendingDelivery.setText(String.valueOf(pending));
        tvTodaysDelivery.setText(String.valueOf(deliveredToday));

        // Set for progress usage
        todaysdelivery = deliveredToday;
        totaldelivery = total;

        // Update delivery progress only
        updateCircularProgress(
                todaysdelivery,
                totaldelivery,
                tvDeliveryProgressCount,
                tvDeliveryPrecnt,
                deliveryprogress
        );
        int[] delcount = OfflineHomeWidgetTableAdapter.getDeliverycountCounts();
        schedulecountTotal = delcount[3];
        schedulecount=  delcount[2];
        updateCircularProgress(
                schedulecount,
                schedulecountTotal,
                tvScheduledReturnCount,
                tvReturnPrecnt,
                schedulertndelivery
        );

    }

    private void getdeliverycountsOfflineData() {
        int[] delcount = OfflineHomeWidgetTableAdapter.getDeliverycountCounts();

        tvPendingDelivery.setText(String.valueOf(delcount[1]));
        tvTodaysDelivery.setText(String.valueOf(delcount[0]));
        totaldelivery = delcount[4];
        todaysdelivery = delcount[0];
        schedulecountTotal = delcount[3];
        schedulecount=  delcount[2];
        updateCircularProgress(
                todaysdelivery,
                totaldelivery,
                tvDeliveryProgressCount,
                tvDeliveryPrecnt,
                deliveryprogress
        );
        updateCircularProgress(
                schedulecount,
                schedulecountTotal,
                tvScheduledReturnCount,
                tvReturnPrecnt,
                schedulertndelivery
        );
    }

    private void getservicejobDb() {
        int totaljob=ServiceJobHeaderTableAdapter.getTodayScheduledJobCount();
        int attemptcount=ServiceJobHeaderTableAdapter.getTodayNonOpenStatusCount();
        updateCircularProgress(
                attemptcount, totaljob, tv_service_job_attended_progress_text, tvservice_job_ProgressPercent, progressIndicatorSJ
        );
        tv_service_job_attended_progress_text.setText(attemptcount + " of " + totaljob);

    }

    private void getAssetDeliveryRetrieval() {
        int[] astCounts = OnlineWidgetHomeTableAdapter.getAstCounts();
        tvAssetRetrieveCount.setText(String.valueOf(astCounts[0]));
        tvAssetDeliveryCount.setText(String.valueOf(astCounts[1]));

    }

    private void getserviceJobOfflineData() {
        int[] sjCounts = OfflineHomeWidgetTableAdapter.getServiceJobCounts();
        int actual = sjCounts[0];
        int total = sjCounts[1];
        updateCircularProgress(
                actual, total, tv_service_job_attended_progress_text, tvservice_job_ProgressPercent, progressIndicatorSJ
        );
        tv_service_job_attended_progress_text.setText(actual + " of " + total);

    }

    private void getSurveyTaskOfflineData() {
        String TotalSurvey= OfflineHomeWidgetTableAdapter.GetTotalSurveyCount();
        String completedSurvey= OfflineHomeWidgetTableAdapter.GetCompletedSurveyCount();
        updateCircularProgress(Integer.parseInt(completedSurvey),Integer.parseInt(TotalSurvey),tvSurveyProgressCount,tvAssignedSurveyPrecnt,cpAssignedSurveyProgressBar);


    }
    private void getAssetTrackedOfflineData() {
        String TotalAssets= OfflineHomeWidgetTableAdapter.GetTotalAssetsCount();
        String completedTracked= OfflineHomeWidgetTableAdapter.GetAssetsTrackedCount();
        tv_assets_tracked_progress_text.setText(completedTracked+ " of "+TotalAssets);


    }

    private void getSurveyTaskDataTB() {
        //Survey
        int TotalSurvey= CustomerSurveyTableAdapter.GetTotalSurveyCount();
        int completedSurvey= CustomerSurveyHeaderTableAdapter.GetCompletedSurveyCount();
        updateCircularProgress(completedSurvey,TotalSurvey,tvSurveyProgressCount,tvAssignedSurveyPrecnt,cpAssignedSurveyProgressBar);

        //Task
        int TotalTask= CustomerTasksTableAdapter.GetTotalTaskCount();
        int completedTask= CompletedTaskTableAdapter.GetCompletedTaskCount();
        updateLineProgress(completedTask,TotalTask,tv_tasks_completed_progress_text,progressBar_tasks_completed);


    }
    private void getAssetsTrackedDataTB() {
        //assets tracked
        int TotalAssets= CustomerCoolersTableAdapter.GetTotalAssetsCount();
        int completedTracked= CustomerCoolerUpdateTableAdapter.GetTrackedAssetsCount();
        tv_assets_tracked_progress_text.setText(completedTracked+ "/"+TotalAssets);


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




    private void setVisibility() {

        if (!LoginSharedPref.getRotHomeSetting().isEmpty()) {
            //  String settings = routeSettingsList.get(0).getRouteHomeSetting();
            String settings = LoginSharedPref.getRotHomeSetting();

            if (settings.contains("PV")) {
                ll_planned_overdue.setVisibility(View.VISIBLE);
                planned_visit_widget.setVisibility(View.VISIBLE);
            }

            if (settings.contains("OC")) {
                ll_planned_overdue.setVisibility(View.VISIBLE);
                overdue_tobe_collected_widget.setVisibility(View.VISIBLE);
            }

            if (settings.contains("TT")) {
                rl_todays_sales_target_home_layout.setVisibility(View.VISIBLE);
            }

            if (settings.contains("MT")) {
                rl_montly_target_sales_home.setVisibility(View.VISIBLE);
            }
            if (settings.contains("SJ")) {
                ll_service_job_attended.setVisibility(View.VISIBLE);
            }
            ///
            if (settings.contains("AD") && settings.contains("AR")) {
                ll_asset_delivery_retrieve.setVisibility(View.VISIBLE);
                asset_delivery_widget.setVisibility(View.VISIBLE);
                asset_retrieve_widget.setVisibility(View.VISIBLE);

            }
            else if (settings.contains("AD") && !settings.contains("AR")) {
                ll_asset_delivery_retrieve.setVisibility(View.VISIBLE);
                asset_delivery_widget.setVisibility(View.VISIBLE);
                updateWidgetLayout(asset_retrieve_widget, ivAssetDelivery, tvAssetDeliveryLabel, tvAssetDeliveryCount);

            }
            else if (!settings.contains("AD") && settings.contains("AR")) {
                ll_asset_delivery_retrieve.setVisibility(View.VISIBLE);
                asset_retrieve_widget.setVisibility(View.VISIBLE);
                updateWidgetLayout(asset_delivery_widget, ivAssetRetrieve, tvAssetRetrieveLabel, tvAssetRetrieveCount);

            }

            ///
            if (settings.contains("AS")) {
                assigned_survey_widget.setVisibility(View.VISIBLE);
            }
            if (settings.contains("AT")) {
                ll_assets_tracked_task_completed.setVisibility(View.VISIBLE);
                assets_tracked_widget.setVisibility(View.VISIBLE);
            }
            if (settings.contains("TC")) {
                ll_assets_tracked_task_completed.setVisibility(View.VISIBLE);
                tasks_completed_widget.setVisibility(View.VISIBLE);
            }
            if (settings.contains("TS")) {
                ll_delivery_return.setVisibility(View.VISIBLE);
                delivery_percent_widget.setVisibility(View.VISIBLE);

            }
            if (settings.contains("SR")) {
                ll_delivery_return.setVisibility(View.VISIBLE);
                scheduled_return_widget.setVisibility(View.VISIBLE);
                ll_delivery_return.setVisibility(View.VISIBLE);
                delivery_percent_widget.setVisibility(View.VISIBLE);
            }
            if (settings.contains("PD")) {
                ll_today_pending_delivery.setVisibility(View.VISIBLE);
                pending_delivery_widget.setVisibility(View.VISIBLE);
            }
            if (settings.contains("TD")) {
                ll_today_pending_delivery.setVisibility(View.VISIBLE);
                todays_delivery_widget.setVisibility(View.VISIBLE);
            }
            if (settings.contains("LP")) { // points and leaderboard
                //profile pic
                tvPointsCount.setVisibility(View.VISIBLE);
                tvPointsLabel.setVisibility(View.VISIBLE);
                tvViewLeaderboard.setVisibility(View.VISIBLE);
                ivWinnerTag.setVisibility(View.VISIBLE);
                viewBg2.setVisibility(View.VISIBLE);
                ll_planned_leaderboard.setVisibility(View.VISIBLE);
                tv_over_due_count.setVisibility(View.VISIBLE);
                tv_leaderboard.setVisibility(View.VISIBLE);
                ll_sales_target.setVisibility(View.VISIBLE);
                ll_assets_tracked_points_leaderboard.setVisibility(View.VISIBLE);
                ll_service_job_layout_points_leaderboard.setVisibility(View.VISIBLE);
                layout_points_leaderboard.setVisibility(View.VISIBLE);
                schedule_layout_points_leaderboard.setVisibility(View.VISIBLE);
                overdue_layout_points_leaderboard.setVisibility(View.VISIBLE);
                layout_sales_order_leaderboard.setVisibility(View.VISIBLE);

            }else{
                tvPointsCount.setVisibility(GONE);
                tvPointsLabel.setVisibility(GONE);
                tvViewLeaderboard.setVisibility(GONE);
                ivWinnerTag.setVisibility(GONE);
                viewBg2.setVisibility(GONE);
                ll_planned_leaderboard.setVisibility(GONE);
                tv_over_due_count.setVisibility(GONE);
                tv_leaderboard.setVisibility(GONE);
                ll_sales_target.setVisibility(GONE);
                ll_assets_tracked_points_leaderboard.setVisibility(GONE);
                ll_service_job_layout_points_leaderboard.setVisibility(GONE);
                layout_points_leaderboard.setVisibility(GONE);
                schedule_layout_points_leaderboard.setVisibility(GONE);
                overdue_layout_points_leaderboard.setVisibility(GONE);
                layout_sales_order_leaderboard.setVisibility(GONE);

            }

            if (settings.contains("SC")) {
                rl_salesorder_quotaion_home.setVisibility(View.VISIBLE);
            }
            if (settings.contains("QC")) {
                rl_salesorder_quotaion_home.setVisibility(View.VISIBLE);
                rl_quotation.setVisibility(View.VISIBLE);
            }

            ///dispatchedorder
            if (settings.contains("DO") && settings.contains("DP")) {
                rl_dispatched_order_home.setVisibility(View.VISIBLE);
                dispatched_order_widget.setVisibility(View.VISIBLE);
                pending_delivery_order.setVisibility(View.VISIBLE);

            }
            else if (settings.contains("DO") && !settings.contains("DP")) {
                rl_dispatched_order_home.setVisibility(View.VISIBLE);
                dispatched_order_widget.setVisibility(View.VISIBLE);
                updateWidgetLayout(pending_delivery_order, ivDispatchedOrder, tv_dispatched_order, tv_dispatched_order_count);

            }
            else if (!settings.contains("DO") && settings.contains("DP")) {
                rl_dispatched_order_home.setVisibility(View.VISIBLE);
                pending_delivery_order.setVisibility(View.VISIBLE);
                updateWidgetLayout(dispatched_order_widget, ivPendingDelivery,tv_deliverypendingorders , tv_pendingdelivery_order_count);

            }

        }


        int cusCount= CustomerTableAdapter.getCustomerCount();
        if(cusCount > 0) {
            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                rl_upcomimgcustomervisit_home.setVisibility(GONE);

            } else {
                rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
            }
        }
        else
            rl_upcomimgcustomervisit_home.setVisibility(GONE);



//        if (LoginSharedPref.getRouteType().equals("SL")){
//            ll_planned_overdue.setVisibility(View.VISIBLE);
//            assigned_survey_widget.setVisibility(View.GONE);
//            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
//            rl_todays_sales_target_home_layout.setVisibility(View.VISIBLE);
//            rl_montly_target_sales_home.setVisibility(View.VISIBLE);
//        }else if (LoginSharedPref.getRouteType().equals("OR")){//OR
//            ll_planned_overdue.setVisibility(View.VISIBLE);
//            assigned_survey_widget.setVisibility(View.GONE);
//            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
//            overdue_tobe_collected_widget.setVisibility(View.GONE);
//            rl_todays_sales_target_home_layout.setVisibility(View.VISIBLE);
//            rl_salesorder_quotaion_home.setVisibility(View.VISIBLE);
//            rl_montly_target_sales_home.setVisibility(View.VISIBLE);
//            rl_dispatched_order_home.setVisibility(View.VISIBLE);
//        }else if (LoginSharedPref.getRouteType().equals("OA")){
//            ll_planned_overdue.setVisibility(View.VISIBLE);
//            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
//            assigned_survey_widget.setVisibility(View.GONE);
//            rl_todays_sales_target_home_layout.setVisibility(View.VISIBLE);
//            rl_salesorder_quotaion_home.setVisibility(View.VISIBLE);
//            rl_montly_target_sales_home.setVisibility(View.VISIBLE);
//            rl_dispatched_order_home.setVisibility(View.VISIBLE);
//        }else if (LoginSharedPref.getRouteType().equals("DL")){//DL
//            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
//            ll_delivery_return.setVisibility(View.VISIBLE);
//            assigned_survey_widget.setVisibility(View.GONE);
//            ll_today_pending_delivery.setVisibility(View.VISIBLE);
//        }else if (LoginSharedPref.getRouteType().equals("MER")){//MER
//            ll_asset_delivery_retrieve.setVisibility(GONE);
//            ll_planned_overdue.setVisibility(View.VISIBLE);
//            overdue_tobe_collected_widget.setVisibility(View.GONE);
//            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
//            ll_assets_tracked_task_completed.setVisibility(View.VISIBLE);
//
//
//
//        }
//        else if (LoginSharedPref.getRouteType().equals("FS")){//MER
//            ll_service_job_attended.setVisibility(View.VISIBLE);
//            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
//            rl_todays_sales_target_home_layout.setVisibility(View.VISIBLE);
//            rl_montly_target_sales_home.setVisibility(View.VISIBLE);
//
//
//        }

    }

    private void setttingValuestoTextview(){

        OfflineCall();
        //setting valuees
        tv_dispatched_order_count.setText( OnlineWidgetHomeTableAdapter.GetDispatchOrderCount());
        tv_pendingdelivery_order_count.setText(OnlineWidgetHomeTableAdapter.GetDelPendingOrderCount());

        //        Todays Target
        TodaysTarget();
//        Monthly Target
        MonthlyTarget();
//Saleorder quotation
        if(!StartEndDayProcessSharedPref.getIsStartDay()) {
            plannedDataBefore();
            quotationBefore();
            OverDueBefore();
        }
        else{

            plannedDataAfter();
            quotationAfter();
            OverDueAfter();
        }

        //Overdue

        getAssetDeliveryRetrieval();
        getSurveyTaskOfflineData();
        getAssetTrackedOfflineData();
        getSurveyTaskDataTB();
        getAssetsTrackedDataTB();


        getserviceJobOfflineData();
        getdeliverycountsOfflineData();
        if (StartEndDayProcessSharedPref.getIsStartDay()){
            OverdueOfflineData();
            getservicejobDb();
            if(LoginSharedPref.getRouteType().equals("DL"))
                getdeliverycountDb();
            else
                getdeliverycountLMDDb();        }


    }

    private void TodaysTarget(){

        ArrayList<TargetWidgetDataModel> list = OnlineWidgetHomeTableAdapter.getSingleValidTodaysTarget();
        if (!list.isEmpty()) {
            tvtodaytargetsalesamnt.setText(list.get(0).getTodayTarget());
            tvtodayssalesamnt.setText(list.get(0).getTodayAchieved());
            updateTargetLineProgress(Double.parseDouble(list.get(0).getTodayAchieved()),Double.parseDouble(list.get(0).getTodayTarget()),tvtodayssalesprogress,pbtodayssales);
            tvstodayalesmessage.setText(list.get(0).getMoreVisitsNeeded()+" "+getResources().getString(R.string.productive_visit_todays_target));
        }else{
            tvstodayalesmessage.setText("0 "+getResources().getString(R.string.productive_visit_todays_target));;
        }
    }
    private void MonthlyTarget(){
        ArrayList<TargetWidgetDataModel> mnth_list = OnlineWidgetHomeTableAdapter.getSingleValidMonthlyTarget();
        if (!mnth_list.isEmpty()) {
            tv_month_value.setText(mnth_list.get(0).getMonth());
            tv_total_days_value.setText(mnth_list.get(0).getWorkingDays());
            tv_completed_value.setText(mnth_list.get(0).getWorkedDays());
            tv_target_amount_value.setText(mnth_list.get(0).getTargetAmount());
            tv_achieved_value.setText(mnth_list.get(0).getAchievedAmount());
            tv_monthly_gap_value.setText(mnth_list.get(0).getMonthlyGapAmount());
            tv_monthly_gap_percent.setText(mnth_list.get(0).getGapPercent() +"%");
            updateTargetLineProgress(Double.parseDouble(mnth_list.get(0).getAchievedAmount()),Double.parseDouble(mnth_list.get(0).getTargetAmount()),tv_monthly_sales_Progress,progressMonthlySales);

        }
    }
    private void OverDueBefore(){
        over_due_amt=OfflineHomeWidgetTableAdapter.GetOverDueAmount();
        outstanding_amt=OfflineHomeWidgetTableAdapter.GetOutstandingAmt();
        tv_over_due_amount.setText(over_due_amt);
    }
    private void OverDueAfter(){
        OverdueOfflineData();
        tv_over_due_amount.setText(String.valueOf(totalovedueamt));
        over_due_amt=String.valueOf(totalovedueamt);
        outstanding_amt=String.valueOf(totaloutstanding);
    }
    private void quotationBefore(){
        tv_salesorder_amount.setText(OfflineHomeWidgetTableAdapter.GetSalesOrderQuotationAmount());
        tv_quotation_ratio.setText(OfflineHomeWidgetTableAdapter.GetQuotationCount());
    }
    private void quotationAfter(){
        tv_salesorder_amount.setText(NewCollectionHeaderTableAdapter.getTotalAmountTypeD());
        tv_quotation_ratio.setText(NewCollectionHeaderTableAdapter.getQuotationCount());
    }
    private void plannedDataBefore(){
        ArrayList<TargetWidgetDataModel> planned_list = OfflineHomeWidgetTableAdapter.getActualPlannedCount();
        if (!planned_list.isEmpty()) {
            int totalValue = Integer.parseInt(planned_list.get(0).getTotalPlannedCount());
            int currentValue = Integer.parseInt(planned_list.get(0).getVisitedCount());

            if (currentValue == 0) {
                tv_plannedheader.setText(String.valueOf(totalValue));
                planned_count=String.valueOf(totalValue);
                tv_plannedvisitlabel.setText(getResources().getString(R.string.Planned_Visits));
                tvProgressPercent.setVisibility(View.GONE);
                progressIndicator.setVisibility(View.GONE);
            } else {
                tv_plannedheader.setText(currentValue + " of " + totalValue);
                updateCircularProgress(currentValue, totalValue, tv_plannedheader, tvProgressPercent, progressIndicator);
            }
        }

    }
    private void plannedDataAfter(){
        int totalValue = CustomerTableAdapter.getScheduledCustomerCount();
        int currentValue = CustomerVisitStatusTableAdapter.getTotalVisitCount();

        if (currentValue == 0) {
            tv_plannedheader.setText(String.valueOf(totalValue));
            tv_plannedvisitlabel.setText(getResources().getString(R.string.Planned_Visits));
            tvProgressPercent.setVisibility(View.GONE);
            progressIndicator.setVisibility(View.GONE);
        } else {
            tv_plannedheader.setText(currentValue + " of " + totalValue);
            updateCircularProgress(currentValue, totalValue, tv_plannedheader, tvProgressPercent, progressIndicator);
        }


    }

    private void OverdueOfflineData(){
        totalovedueamt=totaloutstanding=0.0;
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getOverdueDetailsForhome();

        for (int i = 0; i < masterList.size(); i++) {

            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
            model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList.get(i).getInvBalance())));
            model.setInvoiceDate(masterList.get(i).getDate());
            String bal = masterList.get(i).getInvBalance();
            double value = 0.0;

            if (bal != null && !bal.isEmpty()) {
                try {
                    value = Double.parseDouble(bal);
                } catch (Exception ignored) {}
            }
            totaloutstanding += value;
            long creditlimitdays = Long.parseLong(masterList.get(i).getCustomer_credit_days());
            if (masterList.get(i).getCsh_DueDateSettings().equals("INV")) {
                if (CheckDueDays(creditlimitdays, masterList.get(i).getDate())) {
                    model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                    totalovedueamt+=Double.parseDouble(bal);
                } else {
                    model.setDueOverDueStatus(getResources().getString(R.string.Due));
                }
            } else {
                if (masterList.get(i).getOid_InvoiceDueDate() != null
                        && !masterList.get(i).getOid_InvoiceDueDate().isEmpty()) {

                    if (CheckDueDays(creditlimitdays, masterList.get(i).getOid_InvoiceDueDate())) {
                        model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                        totalovedueamt+=Double.parseDouble(bal);
                    } else {
                        model.setDueOverDueStatus(getResources().getString(R.string.Due));
                    }
                } else {
                    model.setDueOverDueStatus("");
                }
            }

            overduelist.add(model);
        }

        tv_over_due_amount.setText(String.format(Locale.US, "%." + "2" + "f",totalovedueamt));
        Log.d("outstnd",String.valueOf(totaloutstanding));
        Log.d("overdue",String.valueOf(totalovedueamt));
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays, String date) {
        boolean exceeded = false;

        if (masterList.size() > 0) {

            Date date1 = parseDateFlexible(date);
            if (date1 == null) {
                return exceeded;  // return false if parsing fails
            }

            Date date2 = Calendar.getInstance().getTime();

            long diff = date2.getTime() - date1.getTime();
            long daysBetween = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

            return credilitlimitdays < daysBetween;
        }

        return exceeded;
    }

    private Date parseDateFlexible(String dateStr) {
        String[] formats = {
                "dd MMM yy",
                "dd MMM yyyy",
                "yyyy-MM-dd"
        };

        for (String format : formats) {
            try {
                SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.US);
                return sdf.parse(dateStr);
            } catch (Exception ignored) {}
        }

        return null; // if no format works
    }

    private void setTimer () {
        btnStartDay.setVisibility(View.GONE);
        tvTimer.setVisibility(View.VISIBLE);
        if (StartEndDayProcessSharedPref.getIsStartDay())
            callForLoadInCustomerListPhp();
        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
        SimpleDateFormat hhmmampmFormat = new SimpleDateFormat("HH:mm", Locale.US);

        try {
            Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
            String startTime = hhmmampmFormat.format(oneWayTripDate);

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.US);
            String startDate = dateFormat.format(oneWayTripDate);
            tvDayStartLabel.setText(getResources().getString(R.string.Day_Started_at )+ " " + startTime );
            tvDate.setText(startDate );
            btnStartDay.setVisibility(View.GONE);

        }catch (Exception e) {
            //  tvStartDayTime.setText(" ..");
            Loggable.d("route", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
        }
        tvTimer.setText(StartEndDayProcessSharedPref.getStartTime());
        //   String startTimeString = "2025-11-07 08:55:21";

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
        try {
            Date startDate = sdf.parse(StartEndDayProcessSharedPref.getStartTime());
            if (startDate != null) {
                startTimeMillis = startDate.getTime();  // store start time in millis
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }

// Find TextView
        //   tvTimer = findViewById(R.id.tvTimer); // your timer TextView ID

// Start the timer
        startTimer();
//            if (!isTimerRunning) {
//                startTime = System.currentTimeMillis();
//                handler.post(runnable);
//                isTimerRunning = true;
//            }
    }
    private void startTimer () {
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                long now = System.currentTimeMillis();
                long elapsed = now - startTimeMillis;

                int seconds = (int) (elapsed / 1000) % 60;
                int minutes = (int) ((elapsed / (1000 * 60)) % 60);
                int hours = (int) ((elapsed / (1000 * 60 * 60)) % 24);

                String time = String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds);
                tvTimer.setText(time);

                timerHandler.postDelayed(this, 1000); // update every second
            }
        };

        timerHandler.post(timerRunnable);
    }

    @TargetApi(Build.VERSION_CODES.N)
    private void initView() {

//        tvVersionNumber.setText(LoginSharedPref.getPlatform() + "_v" + BuildConfig.VERSION_NAME);
        File root = new File(getApplicationContext().getExternalFilesDir(null) + "/SFA");
        if (!root.exists()) {
            root.mkdirs();
        }
        SimpleDateFormat weekFormat = new SimpleDateFormat("EEEE", Locale.getDefault());
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

        String weekName = weekFormat.format(new Date());
        String date = dateFormat.format(new Date());
        tvWeek.setText(weekName+" ,");
        tvDate.setText(date);
        tvGreetingsText.setText(getGreetingMessage());
        if(languageManager.getLang().equals("en")) {
            tvUserName.setText(LoginSharedPref.getUserName());
        }
        else {
            tvUserName.setText(LoginSharedPref.getUsrArabicName());
        }
        Glide.with(ivProfileImage.getContext())
                .load(LoginSharedPref.getUsrImage())
                .placeholder(R.drawable.user)
                .error(R.drawable.user)
                .into(ivProfileImage);
        if(LoginSharedPref.getRouteType().equals("SL"))
            tvRouteType.setText(getResources().getString(R.string.sales_route));
        else if(LoginSharedPref.getRouteType().equals("OR")) {
            tvRouteType.setText(getResources().getString(R.string.order_route));
            cvInventory.setVisibility(GONE);
            cvSettlement.setVisibility(GONE);

        }
        else if(LoginSharedPref.getRouteType().equals("MER")) {
            tvRouteType.setText(getResources().getString(R.string.merchandising_route));
            cvInventory.setVisibility(GONE);
            cvSettlement.setVisibility(GONE);
        }
        else if(LoginSharedPref.getRouteType().equals("DL"))
            tvRouteType.setText(getResources().getString(R.string.delivery_route));
        else if(LoginSharedPref.getRouteType().equals("DO"))
            tvRouteType.setText(getResources().getString(R.string.delivery_route));
        else if(LoginSharedPref.getRouteType().equals("OA")) {
            tvRouteType.setText(getResources().getString(R.string.order_and_ar_route));
            cvInventory.setVisibility(GONE);
        }
        else if(LoginSharedPref.getRouteType().equals("FS"))
            tvRouteType.setText(getResources().getString(R.string.field_service_route));

        tvRouteCode.setText(LoginSharedPref.getRouteCode()+" - "+LoginSharedPref.getRouteName());

        //Quotation ProgressBar setting
//        int currentQuotation = 4;   // this is dynamic
//        int totalQuotation = 12;    // this also dynamic
//
//        updateLineProgress(currentQuotation, totalQuotation,tv_quotation_ratio,progressBar_quotation);

        // service jobs attended

//        updateProgressServiceJob(newCurrentValueSJ, newTotalValueSJ);

        int cusCount= CustomerTableAdapter.getCustomerCount();
        if(cusCount > 0)
            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                rl_upcomimgcustomervisit_home.setVisibility(GONE);

            } else {
                rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
            }        else
            rl_upcomimgcustomervisit_home.setVisibility(GONE);

//        asset_delivery_widget.setVisibility(GONE);
//
//        if (asset_delivery_widget.getVisibility() == View.GONE) {
//            updateWidgetLayout(asset_delivery_widget, ivAssetRetrieve, tvAssetRetrieveLabel, tvAssetRetrieveCount);
//        }


//// Wait until layout is drawn
//        fl_progress_container.getViewTreeObserver().addOnGlobalLayoutListener(() -> {
//            int max = pbtodayssales.getMax();
//            float ratio = progress / (float) max;
//
//            int barWidth = fl_progress_container.getWidth();
//            int textWidth = tvtodayssalesprogress.getWidth();
//
//            // Calculate base position (end of green bar)
//            float textPosition = (barWidth * ratio) - textWidth - 8f; // pull 8px inside the green
//
//            // keep within bounds
//            if (textPosition < 0) textPosition = 0;
//            if (textPosition > barWidth - textWidth) textPosition = barWidth - textWidth;
//
//            tvtodayssalesprogress.setTranslationX(textPosition);
//        });

    }
    private void cast() {
        try{
            ivMenu = findViewById(R.id.iv_menu_home);
            ivBellNotification = findViewById(R.id.iv_notification_home);
            ivBluedot = findViewById(R.id.view_blue_dot_home);
            ivJourneyPlan = findViewById(R.id.iv_journey_plan);
            tvWeek = findViewById(R.id.tv_weekday);
            tvDate = findViewById(R.id.tv_month_date);
            btnStartDay = findViewById(R.id.btn_start_my_day);
            tvTimer = findViewById(R.id.tvTimer);
            tvRouteType = findViewById(R.id.tv_route_type);
            tvDayStartLabel = findViewById(R.id.tv_dayStart_label);
            tvRouteCode = findViewById(R.id.tv_route_code);
            tvUserName = findViewById(R.id.nameText);
            cvKPI = findViewById(R.id.ll_kpi);
            cvInventory = findViewById(R.id.ll_inventory);
            cvCustomer = findViewById(R.id.ll_customers);
            cvSettlement = findViewById(R.id.ll_settlement);
            ll_no_internet_widget = findViewById(R.id.ll_no_internet_connection);
            ll_planned_overdue = findViewById(R.id.ll_planned_overdue);
            ll_delivery_return = findViewById(R.id.ll_delivery_return);
            ll_today_pending_delivery = findViewById(R.id.ll_today_pending_delivery);
            rl_upcomimgcustomervisit_home = findViewById(R.id.rl_upcomimgcustomervisit_home);
            rl_dispatched_order_home = findViewById(R.id.rl_dispatched_order_home);
            rl_todays_sales_target_home_layout = findViewById(R.id.rl_todays_sales_target_home_layout);
            rl_montly_target_sales_home = findViewById(R.id.rl_montly_target_sales_home);
            rl_salesorder_quotaion_home = findViewById(R.id.rl_salesorder_quotaion_home);
            ll_service_job_attended = findViewById(R.id.ll_service_job_attended);
            ll_assets_tracked_task_completed = findViewById(R.id.ll_assets_tracked_task_completed);
            ll_asset_delivery_retrieve = findViewById(R.id.ll_asset_delivery_retrieve);
            ll_assets_tracked_points_leaderboard = findViewById(R.id.ll_assets_tracked_points_leaderboard);
            ivWinnerTag = findViewById(R.id.winnerTag);
            tvPointsCount = findViewById(R.id.tvpoints_count);
            tvPointsLabel = findViewById(R.id.tvpoints_label);
            tvViewLeaderboard = findViewById(R.id.tv_view_leaderboard);
            viewBg2 = findViewById(R.id.viewBg2);
            pbMasterDownload = new ProgressBar(NewHomeActivity.this);
            pbMasterDownloadApp = new ProgressBar(NewHomeActivity.this);
            pbUploadLogFile = new ProgressBar(NewHomeActivity.this);
            pbDownloadDatabase = new ProgressBar(NewHomeActivity.this);
            progressBarLog = new ProgressBar(this);
            homeSwipeRefresh = findViewById(R.id.sr_refresh_layout);
            scrollview = findViewById(R.id.scrollview);
            ivProfileImage = findViewById(R.id.iv_profileImage);
            tvGreetingsText = findViewById(R.id.tv_greetingText);

            rl_todayssaleslayout = findViewById(R.id.rl_todays_sales_target_home_layout);

            View todays_salestarget = findViewById(R.id.todays_sales_target_home_layout);

            //todays sales target
            tvtodayssalesamnt = todays_salestarget.findViewById(R.id.tv_obtained_sales_amount);
            tvtodaytargetsalesamnt = todays_salestarget.findViewById(R.id.tv_target_sales_value);
            tvtodayssalesprogress = todays_salestarget.findViewById(R.id.tvtodays_sales_Progress);
            tvstodayalesmessage = todays_salestarget.findViewById(R.id.tv_sales_message);
            pbtodayssales = todays_salestarget.findViewById(R.id.sales_progressbar);
            tvsalespts = todays_salestarget.findViewById(R.id.tv_cloud_value);
            fl_progress_container = todays_salestarget.findViewById(R.id.fl_progress_container);
            ll_sales_target = todays_salestarget.findViewById(R.id.ll_sales_target);


            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.anim_item);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            //widgets

            planned_visit_widget = findViewById(R.id.planned_visit_widget);
            overdue_tobe_collected_widget = findViewById(R.id.overdue_tobe_collected_widget);
            View saleorder_quotation_homewidget = findViewById(R.id.salesorder_quotaion_home_layout);
            View monthly_target = findViewById(R.id.montly_target_sales_home_layout);
            asset_delivery_widget = findViewById(R.id.asset_delivery_widget);
            asset_retrieve_widget = findViewById(R.id.asset_retrieve_widget);
            dispatched_order_widget = findViewById(R.id.dispatched_order_home_layout);
            pending_delivery_order = findViewById(R.id.pending_delivery_order_widget);
            assigned_survey_widget = findViewById(R.id.assigned_survey_home_layout);
            delivery_percent_widget = findViewById(R.id.todays_delivery_percent_widget);
            scheduled_return_widget = findViewById(R.id.scheduled_return_widget);
            todays_delivery_widget = findViewById(R.id.todays_delivery_widget);
            pending_delivery_widget = findViewById(R.id.pending_delivery_widget);
            schedule_layout_points_leaderboard = findViewById(R.id.layout_points_leaderboard);

            View upcomingvisit_customer = findViewById(R.id.upcomimgcustomer_layout);
            View service_jobs_attended_widget = findViewById(R.id.service_jobs_attended_widget);
            tasks_completed_widget = findViewById(R.id.task_completed_widget);
            assets_tracked_widget = findViewById(R.id.assets_tracked_widget);
            customerVisit = findViewById(R.id.customer_visit_widget);
//        Floating LoadIn
            View LoadIn = findViewById(R.id.loadin_floating_widget);
            rlLoadIn = findViewById(R.id.rl_loadin_floating);
            iv_loadin_icon = LoadIn.findViewById(R.id.iv_load_in_ic);

            //        Floating Endday
            View Endday = findViewById(R.id.endday_floating_widget);
            rlEndDay = findViewById(R.id.rl_endday_floating);
            iv_endday_icon = Endday.findViewById(R.id.iv_endday_icon);



            // planned visit
            tv_plannedheader = planned_visit_widget.findViewById(R.id.tv_plannedvisit_progress_text);
            tv_plannedvisitcount = planned_visit_widget.findViewById(R.id.tv_plannedvisit_count);
            tv_plannedvisitlabel = planned_visit_widget.findViewById(R.id.tv_plannedvisit_label);
            progressIndicator = planned_visit_widget.findViewById(R.id.circularProgressIndicator);
            tvProgressPercent = planned_visit_widget.findViewById(R.id.tv_progress_percent);
            ll_planned_leaderboard = planned_visit_widget.findViewById(R.id.layout_points_leaderboard);

            // overdue
            tv_over_due_amount = overdue_tobe_collected_widget.findViewById(R.id.tv_over_due_amount);
            tv_over_due_count = overdue_tobe_collected_widget.findViewById(R.id.tv_over_due_count);
            tv_leaderboard = overdue_tobe_collected_widget.findViewById(R.id.tv_leaderboard);
            cv_over_due = overdue_tobe_collected_widget.findViewById(R.id.cv_over_due);
            overdue_layout_points_leaderboard = overdue_tobe_collected_widget.findViewById(R.id.layout_points_leaderboard);

            // monthly target
            ivToggle = monthly_target.findViewById(R.id.ivToggle);
            tv_month_value = monthly_target.findViewById(R.id.tv_month_value);
            tv_total_days_value = monthly_target.findViewById(R.id.tv_total_days_value);
            tv_completed_value = monthly_target.findViewById(R.id.tv_completed_value);
            tv_target_amount_value = monthly_target.findViewById(R.id.tv_target_amount_value);
            tv_achieved_value = monthly_target.findViewById(R.id.tv_achieved_value);
            tv_monthly_gap_value = monthly_target.findViewById(R.id.tv_monthly_gap_value);
            tv_monthly_gap_percent = monthly_target.findViewById(R.id.tv_monthly_gap_percent);
            expandedLayout = monthly_target.findViewById(R.id.expandedLayout);
            rl_header = monthly_target.findViewById(R.id.rl_header);
            tv_monthly_sales_Progress = monthly_target.findViewById(R.id.tv_monthly_sales_Progress);
            progressMonthlySales = monthly_target.findViewById(R.id.progressMonthlySales);


            //salesorderquotation

            tv_salesorder_amount = saleorder_quotation_homewidget.findViewById(R.id.tv_salesorder_amount);
            tv_salesorder_countpoints = saleorder_quotation_homewidget.findViewById(R.id.tv_salesorder_count);
            tv_quotation_ratio = saleorder_quotation_homewidget.findViewById(R.id.tv_quotation_ratio);
            rl_quotation = saleorder_quotation_homewidget.findViewById(R.id.rl_quotation);
            layout_sales_order_leaderboard = saleorder_quotation_homewidget.findViewById(R.id.layout_sales_order_leaderboard);
//        progressBar_quotation = saleorder_quotation_homewidget.findViewById(R.id.pb_quotation_progress);

            //asset delivery and retrieve
            tvAssetDelCount = asset_delivery_widget.findViewById(R.id.tv_asset_delivery_count);
            tvAssetRetCount = asset_delivery_widget.findViewById(R.id.tv_asset_retrieve_count);

            //dispatched order
            tv_dispatched_order_count = dispatched_order_widget.findViewById(R.id.tv_dispatched_order_count);
            ivDispatchedOrder = dispatched_order_widget.findViewById(R.id.iv_dispatched_order);
            tv_dispatched_order = dispatched_order_widget.findViewById(R.id.tv_dispatched_order_label);

            //delivery pending orders
            tv_pendingdelivery_order_count = pending_delivery_order.findViewById(R.id.tv_pending_order_delivery_count);
            ivPendingDelivery = pending_delivery_order.findViewById(R.id.iv_pending_delivery);

            tv_deliverypendingorders = pending_delivery_order.findViewById(R.id.tv_pending_delivery_label);

            //assigned survey
            tvSurveyProgressCount = assigned_survey_widget.findViewById(R.id.tv_assigned_survey_progress_text);
            tvAssignedSurveyCount = assigned_survey_widget.findViewById(R.id.tv_assigned_survey_count);
            tvAssignedSurveyPrecnt = assigned_survey_widget.findViewById(R.id.tv_progress_percent);
            cpAssignedSurveyProgressBar = assigned_survey_widget.findViewById(R.id.circularProgressIndicatorAssignedSurvey);

            //delivery percent
            tvDeliveryProgressCount = delivery_percent_widget.findViewById(R.id.tv_todays_delivery_progress_text);
            tvDeliveryCount = delivery_percent_widget.findViewById(R.id.tv_delivery_count);
            tvDeliveryPrecnt = delivery_percent_widget.findViewById(R.id.tv_progress_percent);
            deliveryprogress = delivery_percent_widget.findViewById(R.id.circularProgressIndicator);
            layout_points_leaderboard = delivery_percent_widget.findViewById(R.id.layout_points_leaderboard);

            //scheduled return
            tvScheduledReturnCount = scheduled_return_widget.findViewById(R.id.tv_schedule_return_progress_text);
            tvReturnCount = scheduled_return_widget.findViewById(R.id.tv_schedule_return_count);
            tvReturnPrecnt = scheduled_return_widget.findViewById(R.id.tv_progress_percent);
            schedulertndelivery = scheduled_return_widget.findViewById(R.id.circularProgressIndicator);
            schedule_layout_points_leaderboard = scheduled_return_widget.findViewById(R.id.layout_points_leaderboard);


            //todays delivery
            tvTodaysDelivery = todays_delivery_widget.findViewById(R.id.tv_todays_delivery_count);

            //pending delivery
            tvPendingDelivery = pending_delivery_widget.findViewById(R.id.tv_pending_delivery_count);
//        tv = pending_delivery_widget.findViewById(R.id.tv_dispatched_order_count);


            //upcomimg customervisit
            rv_customerlist = upcomingvisit_customer.findViewById(R.id.rv_customer_list);
            ll_allCustomer = upcomingvisit_customer.findViewById(R.id.ll_center_group);
            rl_viewroutemap = upcomingvisit_customer.findViewById(R.id.rl_viewroutemap);



            asset_delivery_widget = findViewById(R.id.asset_delivery_widget);
            asset_retrieve_widget = findViewById(R.id.asset_retrieve_widget);

            //asset delivery and retrieve

            ivAssetRetrieve = asset_retrieve_widget.findViewById(R.id.iv_asset_retrieve);
            tvAssetRetrieveCount = asset_retrieve_widget.findViewById(R.id.tv_asset_retrieve_count);
            tvAssetRetrieveLabel = asset_retrieve_widget.findViewById(R.id.tv_asset_retrieve_label);
            ivAssetDelivery = asset_delivery_widget.findViewById(R.id.iv_asset_delivery);
            tvAssetDeliveryCount = asset_delivery_widget.findViewById(R.id.tv_asset_delivery_count);
            tvAssetDeliveryLabel = asset_delivery_widget.findViewById(R.id.tv_asset_delivery_label);

            //Assets tracked
            tv_assets_tracked_progress_text = assets_tracked_widget.findViewById(R.id.tv_assets_tracked_progress_text);

            // Service jobs attended
            progressIndicatorSJ = service_jobs_attended_widget.findViewById(R.id.circularProgressIndicator);
            tvservice_job_ProgressPercent = service_jobs_attended_widget.findViewById(R.id.tv_progress_percent);
            tv_service_job_attended_progress_text = service_jobs_attended_widget.findViewById(R.id.tv_service_job_attended_progress_text);
            ll_service_job_layout_points_leaderboard = service_jobs_attended_widget.findViewById(R.id.layout_points_leaderboard);

            //Tasks completed
            tv_tasks_completed_progress_text = tasks_completed_widget.findViewById(R.id.tv_tasks_completed_progress_text);
            progressBar_tasks_completed = tasks_completed_widget.findViewById(R.id.pb_tasks_progress);

//        customer floating
            ll_floating_cus = customerVisit.findViewById(R.id.customer_floating_widget);
            tv_StratedCus = customerVisit.findViewById(R.id.tv_customer_detail);
            iv_cus_icon = customerVisit.findViewById(R.id.iv_cus_icon);
            rl_customer_visit_floating = findViewById(R.id.rl_customer_visit_floating);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void tableInit() {
        try{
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
            CustomerSurveyHeaderTableAdapter.init(this);
            CustomerCoolerSurveyTableAdapter.init(this);
            CustomerCoolersTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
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

            StartDayTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            OnlineWidgetHomeTableAdapter.init(this);
            OfflineHomeWidgetTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            ServiceJobHeaderTableAdapter.init(this);
            DeliveryHeaderTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void updateWidgetLayout(View siblingWidget,
                                    ImageView icon,
                                    TextView label,
                                    TextView count) {

        boolean siblingGone = siblingWidget.getVisibility() == View.GONE;

        int marginEndPx = (int) getResources().getDimension(R.dimen._10sdp);
        int marginTopPx = (int) getResources().getDimension(R.dimen._10sdp);
        int marginStartPx = (int) getResources().getDimension(R.dimen._8sdp);

        if (siblingGone) {

            // --- ICON: Always vertically centered ---
            RelativeLayout.LayoutParams lpIcon = (RelativeLayout.LayoutParams) icon.getLayoutParams();
            lpIcon.addRule(RelativeLayout.CENTER_VERTICAL, RelativeLayout.TRUE);
            icon.setLayoutParams(lpIcon);

            // ---------- HORIZONTAL LAYOUT ----------
            RelativeLayout.LayoutParams lpCount = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            lpCount.addRule(RelativeLayout.ALIGN_PARENT_END);
            lpCount.addRule(RelativeLayout.CENTER_VERTICAL);
            lpCount.setMargins(0, marginTopPx, marginEndPx, 0);
            count.setLayoutParams(lpCount);

            RelativeLayout.LayoutParams lpLabel = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            lpLabel.addRule(RelativeLayout.END_OF, icon.getId());
            lpLabel.addRule(RelativeLayout.START_OF, count.getId());
            lpLabel.addRule(RelativeLayout.CENTER_VERTICAL);
            lpLabel.setMargins(marginStartPx, 0, marginStartPx, 0);
            label.setLayoutParams(lpLabel);
        } else {
            // ---------- DEFAULT VERTICAL LAYOUT ----------
            RelativeLayout.LayoutParams lpCount = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            lpCount.addRule(RelativeLayout.END_OF, icon.getId());
            lpCount.setMargins(marginStartPx, marginTopPx, 0, 0);
            count.setLayoutParams(lpCount);

            RelativeLayout.LayoutParams lpLabel = new RelativeLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            );
            lpLabel.addRule(RelativeLayout.BELOW, count.getId());
            lpLabel.addRule(RelativeLayout.ALIGN_START, count.getId());
            lpLabel.setMargins(marginStartPx, 0, 0, 0);
            label.setLayoutParams(lpLabel);
        }

        ((ViewGroup) icon.getParent()).requestLayout();
    }

    private void listeners() {
        try{
            ivMenu.setOnClickListener(view -> {
                ivMenu.startAnimation(fadeInAnimation);
                MenuFragment menuDialog = new MenuFragment();
                menuDialog.show(getSupportFragmentManager(), "MenuAlert");
            });
            ivBellNotification.setOnClickListener(v -> {
                ivBellNotification.startAnimation(fadeInAnimation);
                Intent intent = new Intent(NewHomeActivity.this, NotificationActivity.class);
                startActivity(intent);
            });
            ivJourneyPlan.setOnClickListener(view -> {
                ivJourneyPlan.startAnimation(fadeInAnimation);
                Intent intent = new Intent(NewHomeActivity.this, JourneyPlanActivity.class);
                startActivity(intent);
            });
            ll_service_job_attended.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (StartEndDayProcessSharedPref.getIsStartDay()) {
                        Intent intent = new Intent(NewHomeActivity.this, TodaysServiceJobActivity.class);
                        startActivity(intent);
                    }
                }
            });
            delivery_percent_widget.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(NewHomeActivity.this, RouteDeliveriesActivity.class);
                    intent.putExtra("customer_id","");
                    intent.putExtra("frompage","");
                    startActivity(intent);
                }
            });
            scheduled_return_widget.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(NewHomeActivity.this, KPIReturnActivity.class);
                    intent.putExtra("frompage", "");
                    intent.putExtra("customer_id", "");
                    startActivity(intent);
                }
            });
            btnStartDay.setOnClickListener(v -> {
                btnStartDay.startAnimation(fadeInAnimation);
                checkAndRequestLocationPermission("start");
            });

            cv_over_due.setOnClickListener(v -> {
                cv_over_due.startAnimation(fadeInAnimation);
                if(StartEndDayProcessSharedPref.getIsStartDay()) {
                    if (totalovedueamt == 0.0 && totaloutstanding == 0.0) {
                        OverdueOfflineData();
                    }

                    over_due_amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",totalovedueamt);
                    outstanding_amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",totaloutstanding);
                    planned_count=String.valueOf(CustomerTableAdapter.getScheduledCustomerCount());
                }
                ToBeCollectedFragment customerDialog = new ToBeCollectedFragment();
                Bundle bundle = new Bundle();
                bundle.putString("over_due_amt", over_due_amt);
                bundle.putString("outstanding_amt", outstanding_amt);
                bundle.putString("planned_count", planned_count);
//            bundle.putString("transaction_id", transaction_id);
                customerDialog.setArguments(bundle);
                customerDialog.show(getSupportFragmentManager(), "flag");

            });
            rl_header.setOnClickListener(v -> {
                if (expandedLayout.getVisibility() == View.VISIBLE) {
                    expandedLayout.setVisibility(View.GONE);
                } else {
                    expandedLayout.setVisibility(View.VISIBLE);
                }
            });
            cvKPI.setOnClickListener(v -> {
                cvKPI.startAnimation(fadeInAnimation);
                EndDayFragmentNew dialog = new EndDayFragmentNew();
                Bundle bundle = new Bundle();
                //bundle.putString("ItemCode", item_list.get(index).getItemCode());
                dialog.setArguments(bundle);
                dialog.show(getSupportFragmentManager(), "AddItemDetail");
            });
            rlEndDay.setOnClickListener(v -> {
                rlEndDay.startAnimation(fadeInAnimation);
                EndDayFragmentNew endDayDialog = new EndDayFragmentNew();
                Bundle bundle2 = new Bundle();
                bundle2.putString("geoCode", GeoCodeStart);
                endDayDialog.setArguments(bundle2);
                endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            });
            cvCustomer.setOnClickListener(v -> {
                cvCustomer.startAnimation(fadeInAnimation);
                CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
                if (status1.isConnected() != null) {
//                    if (LoginSharedPref.getRotIsunload().equals("Y")) {
//                        checkOpeningStock();
//                    } else {
                        String isCustomerExits = CustomerTableAdapter.isCustomerExits();
                        if (isCustomerExits.equals("1")) {
                            if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
                                if (StartEndDayProcessSharedPref.getIsStartDay()) {
                                    if (!StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                        if (LoginSharedPref.getRouteType().equals("SL") && LoginSharedPref.getRotVanstockChecking().equals("Y")) {
                                            ArrayList<StockDataModel> StockList = new ArrayList<>();
                                            StockList = StockTableAdapter.getStockDataChecking();
                                            if (StockList.size() == 0) {
                                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                                                        "", "", null);
                                            } else {
                                                if (status.isConnected() != null) {
                                                    // progressBar.show();
                                                    //downloadDelivery();
                                                    Intent intent = new Intent(NewHomeActivity.this, NewCustomerListActivity.class);
                                                    // Intent intent = new Intent(NewHomeActivity.this, CustomerListActivity.class);


                                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                    startActivity(intent);


                                                } else {

                                                    Intent intent = new Intent(NewHomeActivity.this, NewCustomerListActivity.class);
                                                    //   Intent intent = new Intent(NewHomeActivity.this, CustomerListActivity.class);

                                                    intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                    startActivity(intent);
                                                }
                                            }
                                        } else {
                                            if (status.isConnected() != null) {
                                                // progressBar.show();
                                                //downloadDelivery();
                                                Intent intent = new Intent(NewHomeActivity.this, NewCustomerListActivity.class);
//                                    Intent intent = new Intent(NewHomeActivity.this, CustomerListActivity.class);


                                                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                                startActivity(intent);


                                            } else {

                                                Intent intent = new Intent(NewHomeActivity.this, NewCustomerListActivity.class);
//                                    Intent intent = new Intent(NewHomeActivity.this, CustomerListActivity.class);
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

                                    ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                    manual.checkThenInsertMasterPHPTagsToDB();

                                } else {
//                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                                    ll_no_internet_widget.setVisibility(View.VISIBLE);
                                }
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_customer_master_Please_download_customer_master_again),
                                    getResources().getString(R.string.ok), "", "");
                        }
//                    }
                }

            });
            cvInventory.setOnClickListener(v -> {
                cvInventory.startAnimation(fadeInAnimation);
//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    checkOpeningStock();
//                    // getNotificationDataCusExit();
//                } else {
//                    CustomerExit();
//                }
                if ((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0 )) {
                    CustomerExit();
                }else {
                    if (!StartEndDayProcessSharedPref.getIsStockdata().equals("Y")) {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            checkOpeningStock();
                        }else {
                            CustomerExit();
                        }

                    }else {
                        CustomerExit();
                    }
                }
            });
            cvSettlement.setOnClickListener(view -> {

                cvSettlement.startAnimation(fadeInAnimation);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("home"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("home"));

                }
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
                                        .with(NewHomeActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText("")
                                        .setTag("")
                                        .setListener(NewHomeActivity.this)
                                        .isCancelable(false)
                                        .show();
                            } else {


                                if(StartEndDayProcessSharedPref.getAppProcessComplete()){
//                                    if(LoginSharedPref.getIsEndrosementEnabled().equals("Y")) {
//                                        getEndorsementStatus();
//                                    }
//                                    else {
                                        getSettlmentStatus();
                                    //}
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

                        ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                        manual.checkThenInsertMasterPHPTagsToDB();

                    } else {
//                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        ll_no_internet_widget.setVisibility(View.VISIBLE);
                    }
                }
            });
//        cvEndDay.setOnClickListener(view -> {
//            cvEndDay.startAnimation(fadeInAnimation);
//            CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
//            if (status1.isConnected() != null) {
//                callTransferInHeaderPhp("endDay");
//            }
//            else {
//                if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
//                    if (StartEndDayProcessSharedPref.getIsStartDay()) {
//                        getSettlmentStatusNew();
//
//
//                    } else {
//                        new CustomAlertDialog.Builder()
//                                .with(this)
//                                .setTitle(getResources().getString(R.string.alert))
//                                .setDescription(getResources().getString(R.string.Start_Day_Not_Done))
//                                .setPositiveButtonText(getResources().getString(R.string.ok))
//                                .isCancelable(true)
//                                .setListener(this)
//                                .setTag("collection")
//                                .show();
//                    }
//                } else {
//                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                    if (status.isConnected() != null) {
//
//                        ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
//                        manual.checkThenInsertMasterPHPTagsToDB();
//
//                    } else {
//                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//
//                    }
//                }
//            }
//
//        });


//        final float[] downX = new float[1];
//        final float[] downY = new float[1];
//
//        ll_floating_cus.setOnTouchListener((v, event) -> {
//            switch (event.getAction()) {
//
//                case MotionEvent.ACTION_DOWN:
//                    downX[0] = event.getRawX();
//                    downY[0] = event.getRawY();
//                    return true;
//
//                case MotionEvent.ACTION_MOVE:
//                    float newX = event.getRawX() - downX[0] + v.getX();
//
//                    // restrict horizontal movement if needed
//                    if (newX < 0 && newX > -v.getWidth() + iv_cus_icon.getWidth() + 40) {
//                        v.setX(newX);
//                    }
//                    return true;
//
//                case MotionEvent.ACTION_UP:
//                    float totalDx = event.getRawX() - downX[0];
//                    float totalDy = event.getRawY() - downY[0];
//
//                    // consider it a click only if total movement is small
//                    if (Math.abs(totalDx) < 10 && Math.abs(totalDy) < 10) {
//                        rl_customer_visit_floating.performClick();
//                    }
//                    return true;
//            }
//            return false;
//        });



//        ll_floating_cus.setOnTouchListener(new View.OnTouchListener() {
//            @Override
//            public boolean onTouch(View v, MotionEvent event) {
//                Log.d("SwipeTest", "Touch detected: " + event.getAction());
//                switch (event.getAction()) {
//                    case MotionEvent.ACTION_DOWN:
//                        dX[0] = v.getX() - event.getRawX();
//                        break;
//
//                    case MotionEvent.ACTION_MOVE:
//                        if (!isHidden[0]) {
//                            float newX = event.getRawX() + dX[0];
//                            if (newX < 0 && newX > -v.getWidth() + iv_cus_icon.getWidth() + 40) {
//                                v.setX(newX);
//                            }
//                        }
//                        break;
//
//                    case MotionEvent.ACTION_UP:
//                        if (v.getX() < -v.getWidth() / 3) {
//                            v.animate()
//                                    .x(-v.getWidth() + iv_cus_icon.getWidth() + 40f)
//                                    .setDuration(200)
//                                    .start();
//                            isHidden[0] = true;
//                        } else {
//                            v.animate().x(0f).setDuration(200).start();
//                            isHidden[0] = false;
//                        }
//                        break;
//                }
//                return true;
//            }
//        });
//
//        iv_cus_icon.setOnClickListener(v -> {
//            if (isHidden[0]) {
//                ll_floating_cus.animate().x(0f).setDuration(200).start();
//                isHidden[0] = false;
//            }
//        });
//        rl_customer_visit_floating.setOnClickListener(v -> {
//            rl_customer_visit_floating.startAnimation(fadeInAnimation);
//            if (LoginSharedPref.getRouteType().equals("DO")){
//                Intent intent = new Intent(this, CusOperationsDynamicActivity.class);
//                intent.putExtra("customer_id", visitStatusDataModels.get(0).getCusID());
//                intent.putExtra("customer_code", visitStatusDataModels.get(0).getCusCode());
//                intent.putExtra("customer_name", visitStatusDataModels.get(0).getCustName());
//                intent.putExtra("customer_arabic", visitStatusDataModels.get(0).getCustNameArabic());
//                intent.putExtra("transaction_count", "0");
//                intent.putExtra("transaction_id", visitStatusDataModels.get(0).getTransactionID());
//                startActivity(intent);
//            }else{
//                Intent intent = new Intent(this, CustomerOperationDynamicActivity.class);
//                intent.putExtra("customer_id", visitStatusDataModels.get(0).getCusID());
//                intent.putExtra("customer_code", visitStatusDataModels.get(0).getCusCode());
//                intent.putExtra("customer_name", visitStatusDataModels.get(0).getCustName());
//                intent.putExtra("customer_arabic", visitStatusDataModels.get(0).getCustNameArabic());
//                intent.putExtra("transaction_count", "0");
//                intent.putExtra("transaction_id", visitStatusDataModels.get(0).getTransactionID());
//                startActivity(intent);
//            }
//
//        });
            scrollview.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() {
                @Override
                public void onScrollChange(NestedScrollView v, int scrollX, int scrollY, int oldScrollX, int oldScrollY) {
                    if (scrollY > oldScrollY + 10) {
                        // Scrolling down - hide widgets downwards
                        if (rl_customer_visit_floating != null) rl_customer_visit_floating.animate().translationY(rl_customer_visit_floating.getHeight() + 100).setDuration(300).start();
                        if (rlLoadIn != null) rlLoadIn.animate().translationY(rlLoadIn.getHeight() + 200).setDuration(300).start();
                        if (rlEndDay != null) rlEndDay.animate().translationY(rlEndDay.getHeight() + 100).setDuration(300).start();
                    } else if (scrollY < oldScrollY - 10 || scrollY == 0) {
                        // Scrolling up or at top - show widgets
                        if (rl_customer_visit_floating != null) rl_customer_visit_floating.animate().translationY(0).setDuration(300).start();
                        if (rlLoadIn != null) rlLoadIn.animate().translationY(0).setDuration(300).start();
                        if (rlEndDay != null) rlEndDay.animate().translationY(0).setDuration(300).start();
                    }
                }
            });

            ll_floating_cus.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    Log.d("SwipeTest", "Touch detected: " + event.getAction());
                    int action = event.getAction();
                    if (action == MotionEvent.ACTION_DOWN) {
                        dX[0] = v.getX() - event.getRawX();
                        startX[0] = event.getRawX();
                        touchStartTime[0] = System.currentTimeMillis();
                    } else if (action == MotionEvent.ACTION_MOVE) {
                        float newX = event.getRawX() + dX[0];
                        float minX = -v.getWidth() + iv_cus_icon.getWidth() + 40;
                        float maxX = 0;
                        if (newX >= minX && newX <= maxX) {
                            v.setX(newX);
                        }
                    } else if (action == MotionEvent.ACTION_UP) {
                        float endX = event.getRawX();
                        long touchEndTime = System.currentTimeMillis();
                        float distance = Math.abs(endX - startX[0]);
                        long duration = touchEndTime - touchStartTime[0];
                        // If movement is minimal and duration is short, treat it as a click
                        if (distance < 10 && duration < 200) {
                            v.performClick();
                        } else {
                            // Otherwise, handle the snap animation based on position
                            if (v.getX() < -v.getWidth() / 3) {
                                v.animate()
                                        .x(-v.getWidth() + iv_cus_icon.getWidth() + 40f)
                                        .setDuration(200)
                                        .start();
                                isHidden[0] = true;
                            } else {
                                v.animate().x(0f).setDuration(200).start();
                                isHidden[0] = false;
                            }
                        }
                    }
                    return true;
                }
            });
            iv_cus_icon.setOnClickListener(v -> {
                if (isHidden[0]) {
                    ll_floating_cus.animate().x(0f).setDuration(200).start();
                    isHidden[0] = false;
                }
            });
            ll_floating_cus.setOnClickListener(v -> {
                if (visitStatusDataModels.size() > 0) {
                    rl_customer_visit_floating.startAnimation(fadeInAnimation);
                    String cusID = visitStatusDataModels.get(0).getCusID();
                    CustomerDataModel customerDataModel = CustomerTableAdapter.getSingleCustomerType(cusID);
                    if (LoginSharedPref.getRouteType().equals("DO")) {
                        Intent intent = new Intent(NewHomeActivity.this, CustomerDetailDeliveryNewActivity.class);
                        intent.putExtra("customer_id", cusID);
                        intent.putExtra("customer_code", customerDataModel.getCus_Code() != null ? customerDataModel.getCus_Code() : "");
                        intent.putExtra("customer_name", customerDataModel.getCus_Name() != null ? customerDataModel.getCus_Name() : "");
                        intent.putExtra("customer_arabic", customerDataModel.getCusNameArabic() != null ? customerDataModel.getCusNameArabic() : "");
                        intent.putExtra("transaction_count", "0");
                        intent.putExtra("transaction_id", visitStatusDataModels.get(0).getTransactionID());
                        intent.putExtra("IsScheduled", customerDataModel.getIsScheduled() != null ? customerDataModel.getIsScheduled() : "N");
                        intent.putExtra("Visit_seqNo", customerDataModel.getVisit_seqNo() != null ? customerDataModel.getVisit_seqNo() : "0");
                        intent.putExtra("Cus_type", customerDataModel.getRcs_CusType() != null ? customerDataModel.getRcs_CusType() : "");
                        intent.putExtra("LocDistance", customerDataModel.getLocDistance() != null ? customerDataModel.getLocDistance() : "0");
                        intent.putExtra("Cus_GeoCode", customerDataModel.getCus_GeoCode() != null ? customerDataModel.getCus_GeoCode() : "0.0,0.0");
                        intent.putExtra("Cus_Address", customerDataModel.getCus_Address() != null ? customerDataModel.getCus_Address() : "");
                        intent.putExtra("CusAddressArabic", customerDataModel.getCusAddressArabic() != null ? customerDataModel.getCusAddressArabic() : "");
                        startActivity(intent);
                    }else{
                        Intent intent = new Intent(NewHomeActivity.this,CustomerDetailNewActivity.class);
                        intent.putExtra("customer_id", cusID);
                        intent.putExtra("customer_code", customerDataModel.getCus_Code() != null ? customerDataModel.getCus_Code() : "");
                        intent.putExtra("customer_name", customerDataModel.getCus_Name() != null ? customerDataModel.getCus_Name() : "");
                        intent.putExtra("customer_arabic", customerDataModel.getCusNameArabic() != null ? customerDataModel.getCusNameArabic() : "");
                        intent.putExtra("transaction_count", "0");
                        intent.putExtra("transaction_id", visitStatusDataModels.get(0).getTransactionID());
                        intent.putExtra("IsScheduled", customerDataModel.getIsScheduled() != null ? customerDataModel.getIsScheduled() : "N");
                        intent.putExtra("Visit_seqNo", customerDataModel.getVisit_seqNo() != null ? customerDataModel.getVisit_seqNo() : "0");
                        intent.putExtra("Cus_type", customerDataModel.getRcs_CusType() != null ? customerDataModel.getRcs_CusType() : "");
                        intent.putExtra("LocDistance", customerDataModel.getLocDistance() != null ? customerDataModel.getLocDistance() : "0");
                        intent.putExtra("Cus_GeoCode", customerDataModel.getCus_GeoCode() != null ? customerDataModel.getCus_GeoCode() : "0.0,0.0");
                        intent.putExtra("Cus_Address", customerDataModel.getCus_Address() != null ? customerDataModel.getCus_Address() : "");
                        intent.putExtra("CusAddressArabic", customerDataModel.getCusAddressArabic() != null ? customerDataModel.getCusAddressArabic() : "");
                        startActivity(intent);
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
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("OR")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIOrderActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("OA")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIOrderAndArActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("AR")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIARActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("MER")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIsMerchandisingActivity.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("FS")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIService.class);
                            startActivity(intent);
                        }else if(LoginSharedPref.getRouteType().equals("DL")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIDeliveryActivity.class);
                            startActivity(intent);
                        }
                        else if(LoginSharedPref.getRouteType().equals("OD")) {
                            Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(NewHomeActivity.this, KPIOrderDeliveryActivity.class);
//                        Intent intent = new Intent(NewHomeActivity.this, KPIDeliveryActivity.class);

                            startActivity(intent);
                        }
                        else if(LoginSharedPref.getRouteType().equals("DO")) {
                            Intent intent = new Intent(NewHomeActivity.this, LmdKpiActivity.class);
                            intent.putExtra("frompage", "outsideCustomer");
                            intent.putExtra("customer_id", "0");
                            startActivity(intent);
                        }

                    } else {
                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {

                            ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                            manual.checkThenInsertMasterPHPTagsToDB();

                        } else {
//                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                            ll_no_internet_widget.setVisibility(View.VISIBLE);
                        }
                    }
                }
            });
            homeSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    OnlineServiceCall();
                    OfflineCall();
                    homeSwipeRefresh.setRefreshing(false);
                }
            });
            ll_allCustomer.setOnClickListener(v -> {
                Intent intent = new Intent(NewHomeActivity.this, NewCustomerListActivity.class);
                //           Intent intent = new Intent(NewHomeActivity.this, CustomerListActivity.class);

                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            });
            rl_viewroutemap.setOnClickListener(v -> {
                viewRouteMap();
            });
            assigned_survey_widget.setOnClickListener(v -> {
                assigned_survey_widget.startAnimation(fadeInAnimation);
                Intent intent = new Intent(NewHomeActivity.this, AssignedSurveyActivity.class);
                startActivity(intent);
            });
            tasks_completed_widget.setOnClickListener(v -> {
                tasks_completed_widget.startAnimation(fadeInAnimation);
                Intent intent = new Intent(NewHomeActivity.this, KPIMerchCompletedTaskActivity.class);
                startActivity(intent);
            });
            asset_delivery_widget.setOnClickListener(v -> {
                asset_delivery_widget.startAnimation(fadeInAnimation);

                Intent intent = new Intent(NewHomeActivity.this, AssetAddingDetailKpiActivity.class);
                intent.putExtra("fromPage","D");
                startActivity(intent);
            });
            asset_retrieve_widget.setOnClickListener(view -> {
                asset_retrieve_widget.startAnimation(fadeInAnimation);
                Intent intent = new Intent(NewHomeActivity.this, AssetRemovalTodaysAssignedActivity.class);
                intent.putExtra("page", "Today");
                startActivity(intent);

            });
            rlLoadIn.setOnClickListener(v->{
                String isItemExits = RouteItemsTableAdapter.isItemExits();
                if (isItemExits.equals("1")) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_recieverLO, new IntentFilter("loadIn"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_recieverLO, new IntentFilter("loadIn"));

                    }
                    ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                    onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();

                    if (onGoingTransaction_list.size() > 0) {
                        if(languageManager.getLang().equals("en"))
                            cusShortName=CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID());
                        else
                            cusShortName=CustomerTableAdapter.getSingleCustomerShortNameArabic(onGoingTransaction_list.get(0).getCusID());
                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle(getResources().getString(R.string.alert))
                                .setDescription(cusShortName + " - " + getResources().getString(R.string.is_in_progress))
                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                .setTag("")
                                .setListener(this)
                                .isCancelable(false)
                                .show();
                    } else {

                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                        if (status.isConnected() != null) {
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(NewHomeActivity.this, "loadIn", NewHomeActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        } else {
                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                        }
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_no_data_in_items_master_Please_download_item_master_again),
                            getResources().getString(R.string.ok), "", "", null);
                }

            });
            rlLoadIn.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    int action = event.getAction();
                    if (action == MotionEvent.ACTION_DOWN) {
                        dXLoadIn[0] = v.getX() - event.getRawX();
                        startXLoadIn[0] = event.getRawX();
                        touchStartTimeLoadIn[0] = System.currentTimeMillis();
                    } else if (action == MotionEvent.ACTION_MOVE) {
                        float newX = event.getRawX() + dXLoadIn[0];
                        // minX allows the widget to go "behind" the edge, leaving 20px + icon visible
                        float minX = -v.getWidth() + iv_loadin_icon.getWidth() + 20;
                        float maxX = 0;
                        if (newX >= minX && newX <= maxX) {
                            v.setX(newX);
                        }
                    } else if (action == MotionEvent.ACTION_UP) {
                        float distance = Math.abs(event.getRawX() - startXLoadIn[0]);
                        long duration = System.currentTimeMillis() - touchStartTimeLoadIn[0];
                        if (distance < 10 && duration < 200) {
                            if (isHiddenLoadIn[0]) {
                                v.animate().x(0f).setDuration(200).start();
                                isHiddenLoadIn[0] = false;
                            } else {
                                v.performClick(); // Triggers the main action (Load-In sync)
                            }
                        } else {
                            if (v.getX() < -v.getWidth() / 3) {
                                v.animate()
                                        .x(-v.getWidth() + iv_loadin_icon.getWidth() + 20f)
                                        .setDuration(200).start();
                                isHiddenLoadIn[0] = true;
                            } else {
                                v.animate().x(0f).setDuration(200).start();
                                isHiddenLoadIn[0] = false;
                            }
                        }
                    }
                    return true;
                }
            });
// Click reveal for Load-In icon
            iv_loadin_icon.setOnClickListener(v -> {
                if (isHiddenLoadIn[0]) {
                    rlLoadIn.animate().x(0f).setDuration(200).start();
                    isHiddenLoadIn[0] = false;
                }
            });

            rlEndDay.setOnTouchListener(new View.OnTouchListener() {
                @Override
                public boolean onTouch(View v, MotionEvent event) {
                    int action = event.getAction();
                    if (action == MotionEvent.ACTION_DOWN) {
                        dXEndDay[0] = v.getX() - event.getRawX();
                        startXEndDay[0] = event.getRawX();
                        touchStartTimeEndDay[0] = System.currentTimeMillis();
                    } else if (action == MotionEvent.ACTION_MOVE) {
                        float newX = event.getRawX() + dXEndDay[0];
                        float minX = -v.getWidth() + iv_endday_icon.getWidth() + 20;
                        float maxX = 0;
                        if (newX >= minX && newX <= maxX) {
                            v.setX(newX);
                        }
                    } else if (action == MotionEvent.ACTION_UP) {
                        float distance = Math.abs(event.getRawX() - startXEndDay[0]);
                        long duration = System.currentTimeMillis() - touchStartTimeEndDay[0];
                        if (distance < 10 && duration < 200) {
                            if (isHiddenEndDay[0]) {
                                v.animate().x(0f).setDuration(200).start();
                                isHiddenEndDay[0] = false;
                            } else {
                                v.performClick(); // Triggers the main action (End Day Dialog)
                            }
                        } else {
                            if (v.getX() < -v.getWidth() / 3) {
                                v.animate()
                                        .x(-v.getWidth() + iv_endday_icon.getWidth() + 20f)
                                        .setDuration(200).start();
                                isHiddenEndDay[0] = true;
                            } else {
                                v.animate().x(0f).setDuration(200).start();
                                isHiddenEndDay[0] = false;
                            }
                        }
                    }
                    return true;
                }
            });
// Click reveal for End Day icon
            iv_endday_icon.setOnClickListener(v -> {
                if (isHiddenEndDay[0]) {
                    rlEndDay.animate().x(0f).setDuration(200).start();
                    isHiddenEndDay[0] = false;
                }
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private Runnable runnable = new Runnable() {
        @Override
        public void run() {
            long elapsed = System.currentTimeMillis() - startTime;

            long hours = (elapsed / 1000) / 3600;
            long minutes = ((elapsed / 1000) % 3600) / 60;
            long seconds = (elapsed / 1000) % 60;

            String timeFormatted = String.format("%02d:%02d:%02d", hours, minutes, seconds);
            tvTimer.setText(timeFormatted);

            handler.postDelayed(this, 1000);
        }
    };


    @Override
    public void logoutMethod() {
//        if (languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_logout), getResources().getString(R.string.yes), getResources().getString(R.string.no), "logout");
//        } else {
//            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_logout), getResources().getString(R.string.no), getResources().getString(R.string.yes), "logoutA");
//        }
    }

    @Override
    public void manualDownload() {
        if (StartEndDayProcessSharedPref.getIsStartDay()) {
            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {

                new CustomAlertDialog.Builder()
                        .with(NewHomeActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setNegativeButtonText("")
                        .setTag("")
                        .setListener(NewHomeActivity.this)
                        .isCancelable(false)
                        .show();
            } else {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_perform_manual_downloading), getResources().getString(R.string.yes), getResources().getString(R.string.no), "manualDownload");
//                } else {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_perform_manual_downloading), getResources().getString(R.string.no), getResources().getString(R.string.yes), "manualDownloadA");
//                }
            }
        }
    }

    @Override
    public void logDbFileUpload() {
//        if (languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_upload_log_file), getResources().getString(R.string.yes), getResources().getString(R.string.no), "uploadLog");
//        } else {
//            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_upload_log_file), getResources().getString(R.string.no), getResources().getString(R.string.yes), "uploadLogA");
//        }
    }


    @Override
    public void opnSettings() {
        LocalBroadcastManager.getInstance(this).registerReceiver(settingReceiver,
                new IntentFilter("changeLanguage"));
        Intent intent = new Intent(NewHomeActivity.this, SettingsNewActivity.class);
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
            Intent intent = new Intent(NewHomeActivity.this, PendingUploadActivity.class);
            startActivity(intent);
        }

    }


    @Override
    public void processComplete() {
//        if (languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_proceed_app_process_complete),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no), "processComplete");
//        } else {
//            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed_app_process_complete),
//                    getResources().getString(R.string.no), getResources().getString(R.string.yes), "processCompleteA");
//        }
    }

    @Override
    public void routeDetails() {
        Intent intent = new Intent(NewHomeActivity.this, RouteDetailsActivity.class);
        startActivity(intent);
    }

    @Override
    public void testPrint() {
//        if (languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Test_Print_do),
                    getResources().getString(R.string.yes), getResources().getString(R.string.no), "TestPrint");
//        } else {
//            showAlertDialog("", getResources().getString(R.string.Test_Print_do),
//                    getResources().getString(R.string.no), getResources().getString(R.string.yes), "TestPrintA");
//        }
    }

    @Override
    public void ImportDatabase() {
//        if (languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_import_database), getResources().getString(R.string.yes), getResources().getString(R.string.no), "import");
//        } else {
//            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_import_database), getResources().getString(R.string.no), getResources().getString(R.string.yes), "importA");
//        }

    }
    private void CustomerExit() {

        if (StartEndDayProcessSharedPref.getDownloadSuccess().equals("Y")) {
            if(LoginSharedPref.getRouteType().equals("DO")){
//                Intent intent = new Intent(NewHomeActivity.this, InventoryHomeDynamicActivity.class);
                Intent intent = new Intent(NewHomeActivity.this, InventoryHomeLmdNewDynamicActivity.class);
                startActivity(intent);
            }
            else {
//                Intent intent = new Intent(NewHomeActivity.this, InventoryDynamicActivity.class);
                Intent intent = new Intent(NewHomeActivity.this, InventoryDynamicNewActivity.class);
                intent.putExtra("loh_Id","0");
                intent.putExtra("Status","N");
                startActivity(intent);
            }

        } else {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {

                ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();

            } else {
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                ll_no_internet_widget.setVisibility(View.VISIBLE);
            }
        }

    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
            if (tag == Constants.autoUpdateTag) {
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
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.No_data_available), getString(R.string.Ok), "", "");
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
                    ivBluedot.setVisibility(View.GONE);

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
                                ivBluedot.setVisibility(View.VISIBLE);
                                break;
                            } else {
                                ivBluedot.setVisibility(View.GONE);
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

                            NotificationAlertNewFragment cusProceed = new NotificationAlertNewFragment();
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

                        ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", this);
                        manual.checkThenInsertMasterPHPTagsToDB();

                    } else {
//                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        ll_no_internet_widget.setVisibility(View.VISIBLE);
                    }
                    LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(aLBReceiver);

                    if (pbMasterDownload.isShowing()&& !isFinishing()) {
                        pbMasterDownload.dismiss();
                    }


//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
//                    manual.checkThenInsertMasterPHPTagsToDB();
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                            getResources().getString(R.string.ok), "", "");
//                }
//                LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(aLBReceiver);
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

                        ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                        manual.checkThenInsertMasterPHPTagsToDB();

                    } else {
//                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        ll_no_internet_widget.setVisibility(View.VISIBLE);
                    }
                    LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(aLBReceiver);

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
                                ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();
                            } else {
//                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                                ll_no_internet_widget.setVisibility(View.VISIBLE);
                            }
                            LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(aLBReceiver);

                            if (pbMasterDownload.isShowing() && !isFinishing()) {
                                pbMasterDownload.dismiss();
                            }
                        } else {
                            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                            if (status.isConnected() != null) {

                                ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();

                            } else {
//                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                                ll_no_internet_widget.setVisibility(View.VISIBLE);
                            }
                            LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(aLBReceiver);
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
//                                    progressBar.setTitle(getResources().getString(R.string.Please_wait));
//                                    progressBar.setDescription(getResources().getString(R.string.Sync_offline_data));
                                        progressBar.show();
                                    }

                                    DataSynchronizing dataSynchronizing = new DataSynchronizing(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                    dataSynchronizing.callAllOfflineData();
                                } else {
                                    //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                    //        getResources().getString(R.string.ok),"", "");
//                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                                    ll_no_internet_widget.setVisibility(View.VISIBLE);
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
                                rl_upcomimgcustomervisit_home.setVisibility(GONE);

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
                                            rlEndDay.setVisibility(View.VISIBLE);
//                                        EndDayDialogFragment endDayDialog = new EndDayDialogFragment();
//                                        Bundle bundle2 = new Bundle();
//                                        bundle2.putString("geoCode", GeoCodeStart);
//                                        endDayDialog.setArguments(bundle2);
//                                        endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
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
                                rl_upcomimgcustomervisit_home.setVisibility(GONE);

                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    rlEndDay.setVisibility(View.VISIBLE);
//                                EndDayDialogFragment endDayDialog = new EndDayDialogFragment();
//                                Bundle bundle2 = new Bundle();
//                                bundle2.putString("geoCode", GeoCodeStart);
//                                endDayDialog.setArguments(bundle2);
//                                endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//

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
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("OR")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("OA")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("AR")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("MER")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("FS")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIService.class);
                                startActivity(intent);
                            }else if(LoginSharedPref.getRouteType().equals("DL")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                                startActivity(intent);
                            }
                            else if(LoginSharedPref.getRouteType().equals("OD")) {
                                Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");
                                intent.putExtra("customer_id", "0");
//                            Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
                                startActivity(intent);
                            }
                            else if(LoginSharedPref.getRouteType().equals("DO")) {
                                Intent intent = new Intent(NewHomeActivity.this, LmdKpiActivity.class);
                                intent.putExtra("frompage", "outsideCustomer");

                                startActivity(intent);
                            }
                        } else {
                            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                            if (status.isConnected() != null) {

                                ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();

                            } else {
//                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

                                ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                manual.checkThenInsertMasterPHPTagsToDB();

                            } else {
//                            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                            }
                        }
                    }

                    else if (supplementary.equals("LI")){
                        masterdatanotification( String.valueOf(supplementary));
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
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
                                        startActivity(intent);
                                    }else if(LoginSharedPref.getRouteType().equals("OR")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                                        startActivity(intent);
                                    }else if(LoginSharedPref.getRouteType().equals("OA")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                                        startActivity(intent);
                                    }else if(LoginSharedPref.getRouteType().equals("AR")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                                        startActivity(intent);
                                    }else if(LoginSharedPref.getRouteType().equals("MER")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                                        startActivity(intent);
                                    }else if(LoginSharedPref.getRouteType().equals("FS")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIService.class);
                                        startActivity(intent);
                                    }else if(LoginSharedPref.getRouteType().equals("DL")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                                        startActivity(intent);
                                    }
                                    else if(LoginSharedPref.getRouteType().equals("OD")) {
                                        Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");
//                                    Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
                                        startActivity(intent);
                                    }
                                    else if(LoginSharedPref.getRouteType().equals("DO")) {
                                        Intent intent = new Intent(NewHomeActivity.this, LmdKpiActivity.class);
                                        intent.putExtra("frompage", "outsideCustomer");
                                        intent.putExtra("customer_id", "0");

                                        startActivity(intent);
                                    }
                                } else {
                                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                    if (status.isConnected() != null) {

                                        ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                        manual.checkThenInsertMasterPHPTagsToDB();

                                    } else {
//                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

                                        ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                        manual.checkThenInsertMasterPHPTagsToDB();

                                    } else {
//                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                    }
                                }
                            }
                            else if(supplementary.equals("LI")){
                                masterdatanotification(String.valueOf(supplementary));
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
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("OR")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("OA")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderAndArActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("AR")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIARActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("MER")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIsMerchandisingActivity.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("FS")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIService.class);
                                    startActivity(intent);
                                }else if(LoginSharedPref.getRouteType().equals("DL")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                        Intent intent = new Intent(HomeActivity.this, KPIDeliveryActivity.class);
                                    startActivity(intent);
                                }
                                else if(LoginSharedPref.getRouteType().equals("OD")) {
                                    Intent intent = new Intent(NewHomeActivity.this, KPIsNewActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");
//                                Intent intent = new Intent(HomeActivity.this, KPIOrderDeliveryActivity.class);
                                    startActivity(intent);
                                }
                                else if(LoginSharedPref.getRouteType().equals("DO")) {
                                    Intent intent = new Intent(NewHomeActivity.this, LmdKpiActivity.class);
                                    intent.putExtra("frompage", "outsideCustomer");
                                    intent.putExtra("customer_id", "0");

                                    startActivity(intent);
                                }
                            } else {
                                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                if (status.isConnected() != null) {

                                    ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                    manual.checkThenInsertMasterPHPTagsToDB();

                                } else {
//                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

                                    ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                                    manual.checkThenInsertMasterPHPTagsToDB();

                                } else {
//                                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                }
                            }
                        }
                        else if(supplementary.equals("LI")){
                            masterdatanotification(String.valueOf(supplementary));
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
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                                            getResources().getString(R.string.ok), "", "");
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
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.No_data_available), getString(R.string.Ok), "", "");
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
                    if(progressBar.isShowing()){
                        progressBar.dismiss();}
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
                            if(progressBar.isShowing()){
                                progressBar.dismiss();}
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(NewHomeActivity.this, "manualDownload", NewHomeActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        }



                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }

            else if (String.valueOf(tag).equals(GetHomeSettingsTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, GetHomeSettingsJson,
                            Constants.JSON_ARRAY_RESULT);
                    routeSettingsList.clear();
                    for (int i = 0; i < res.length; i++) {
                        RouteSettingListDataModel model = new RouteSettingListDataModel();
                        model.setRouteHomeSetting(res[i][0]);

                        routeSettingsList.add(model);
                    }
                    LoginSharedPref.setRotHomeSetting(routeSettingsList.get(0).getRouteHomeSetting());
                    setVisibility();
                }
            }
            else if (String.valueOf(tag).equals(Constants.SelCusVisitCountTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    ArrayList<TargetWidgetDataModel> actualVisitList = new ArrayList<>();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCusVisitCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    try {
                        for (int i = 0; i < res.length; i++) {
                            TargetWidgetDataModel model = new TargetWidgetDataModel();
                            model.setTotalPlannedCount(res[i][0]);
                            model.setVisitedCount(res[i][1]);

                            actualVisitList.add(model);
                        }
                        OfflineHomeWidgetTableAdapter.insertAllPlannedVisit(actualVisitList);

                        plannedDataBefore();
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                        tv_plannedheader.setText("0");
                        tvProgressPercent.setVisibility(View.GONE);
                        progressIndicator.setVisibility(View.GONE);
                    }

//                planned_count=res[0][0];

                }
            }
            else if (String.valueOf(tag).equals(ConstantsNew.SelOutstandingCountTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    ArrayList<TargetWidgetDataModel> overduedetails = new ArrayList<>();
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelOutstandingCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    TargetWidgetDataModel model = new TargetWidgetDataModel();
                    model.setOutstanding_amt(res[0][4]);
                    model.setOver_due_amt(res[0][3]);
                    overduedetails.add(model);
                    OfflineHomeWidgetTableAdapter.insertAllOverdue(overduedetails);
                    OverDueBefore();

                }
            }
            else if (String.valueOf(tag).equals(ConstantsNew.TodaysSalesTargetTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    ArrayList<TargetWidgetDataModel> todaysTargetList = new ArrayList<>();
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.TodaysSalesTargetJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        TargetWidgetDataModel model = new TargetWidgetDataModel();
                        model.setTodayTarget(res[i][0]);
                        model.setTodayAchieved(res[i][1]);
                        model.setMoreVisitsNeeded(res[i][2]);

                        todaysTargetList.add(model);
                    }
                    OnlineWidgetHomeTableAdapter.insertAllTodaysTarget(todaysTargetList);
//
//                tvtodayssalesamnt.setText(res[0][1]);
//                tvtodaytargetsalesamnt.setText(res[0][0]);
//                updateTargetLineProgress(Double.parseDouble(res[0][1]),Double.parseDouble(res[0][0]),tvtodayssalesprogress,pbtodayssales);
//                tvstodayalesmessage.setText(res[0][2]+" "+getResources().getString(R.string.productive_visit_todays_target));

                }
            }
            else if (String.valueOf(tag).equals(ConstantsNew.MonthlySalesTargetTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    ArrayList<TargetWidgetDataModel> monthlyTargetList = new ArrayList<>();
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.MonthlySalesTargetJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        TargetWidgetDataModel model = new TargetWidgetDataModel();
                        model.setMonth(res[i][0]);
                        model.setWorkingDays(res[i][1]);
                        model.setWorkedDays(res[i][2]);
                        model.setTargetAmount(res[i][3]);
                        model.setAchievedAmount(res[i][4]);
                        model.setMonthlyGapAmount(res[i][5]);
                        model.setAchievedPercent(res[i][6]);
                        model.setGapPercent(res[i][7]);

                        monthlyTargetList.add(model);
                    }
                    OnlineWidgetHomeTableAdapter.insertAllMonthlyTarget(monthlyTargetList);
//
//                tv_month_value.setText(res[0][0]);
//                tv_total_days_value.setText(res[0][1]);
//                tv_completed_value.setText(res[0][2]);
//                tv_target_amount_value.setText(res[0][3]);
//                tv_achieved_value.setText(res[0][4]);
//                tv_monthly_gap_value.setText(res[0][5]);
//                tv_monthly_gap_percent.setText(res[0][7] +"%");
//                updateTargetLineProgress(Double.parseDouble(res[0][4]),Double.parseDouble(res[0][3]),tv_monthly_sales_Progress,progressMonthlySales);

                }
            }
            else if (String.valueOf(tag).equals(HomeMerchSurveyTaskTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, HomeMerchSurveyTaskJson,
                            Constants.JSON_ARRAY_RESULT);
                    //assigned survey
                    int completedSurvey=Integer.parseInt(res[0][0]);
                    int totalSurvey=Integer.parseInt(res[0][1]);
                    updateCircularProgress(completedSurvey,totalSurvey,tvSurveyProgressCount,tvAssignedSurveyPrecnt,cpAssignedSurveyProgressBar);

                    //tasks completed
                    int completedTask=Integer.parseInt(res[0][2]);
                    int totalTask=Integer.parseInt(res[0][3]);
                    updateLineProgress(completedTask,totalTask,tv_tasks_completed_progress_text,progressBar_tasks_completed);
                    OfflineHomeWidgetTableAdapter.insertOrUpdateSurveyAndTaskCounts(totalSurvey,completedSurvey,totalTask,completedTask);
                }
            }
            else if (tag == Constants.GetAttendedServiceJobsCountTag) {
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAttendedServiceJobsCountJson,
                            Constants.JSON_ARRAY_RESULT);

                    for (int i = 0; i < res.length; i++) {
                        try {
                            newCurrentValueSJ = (int) Double.parseDouble(res[i][0]);
                            newTotalValueSJ = (int) Double.parseDouble(res[i][3]);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            newCurrentValueSJ = 0;
                            newTotalValueSJ = 0;
                        }
                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    updateCircularProgress(
                            newCurrentValueSJ,
                            newTotalValueSJ,
                            tv_service_job_attended_progress_text,
                            tvservice_job_ProgressPercent,
                            progressIndicatorSJ
                    );
                    OfflineHomeWidgetTableAdapter.insertOrUpdateServiceJobCounts(newCurrentValueSJ, newTotalValueSJ);

                }

            }
            else if (tag == ConstantsNew.GetAssetRtnDelCountTag) {
                if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetAssetRtnDelCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        tvAssetRetrieveCount.setText(res[i][0]);
                        tvAssetDeliveryCount.setText(res[i][1]);
                        astreturn = (int) Double.parseDouble(res[i][0]);
                        astdel = (int) Double.parseDouble(res[i][1]);


                    }
                    OnlineWidgetHomeTableAdapter.insertOrUpdateAsset(astreturn, astdel);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            else if (String.valueOf(tag).equals(Constants.GetAssetManagementCountTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetManagementCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    tv_assets_tracked_progress_text.setText(res[0][1]+ "/"+res[0][0]);
                    OfflineHomeWidgetTableAdapter.insertOrUpdateAssetTrackedCounts(Integer.parseInt(res[0][1]),Integer.parseInt(res[0][1]));


                }
            }
            else if (tag == ConstantsNew.DeliveryCountTag) {
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.DeliveryCountJson,
                            Constants.JSON_ARRAY_RESULT);

                    for (int i = 0; i < res.length; i++) {
                        try {
                            tvPendingDelivery.setText(res[i][1]);
                            tvTodaysDelivery.setText(res[i][0]);
                            totaldelivery = (int) Double.parseDouble(res[i][4]);
                            todaysdelivery = (int) Double.parseDouble(res[i][0]);
                            pendingdelivery = (int) Double.parseDouble(res[i][1]);
                            schedulecountTotal = (int) Double.parseDouble(res[i][3]);
                            schedulecount= (int) Double.parseDouble(res[i][2]);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            totaldelivery = 0;
                            todaysdelivery = 0;
                            schedulecountTotal = 0;
                            schedulecount = 0;
                        }
                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    updateCircularProgress(
                            todaysdelivery,
                            totaldelivery,
                            tvDeliveryProgressCount,
                            tvDeliveryPrecnt,
                            deliveryprogress
                    );
                    updateCircularProgress(
                            schedulecount,
                            schedulecountTotal,
                            tvScheduledReturnCount,
                            tvReturnPrecnt,
                            schedulertndelivery
                    );
                    OfflineHomeWidgetTableAdapter.insertOrUpdateDeliveryCounts(todaysdelivery, pendingdelivery,schedulecount,schedulecountTotal,totaldelivery);

                }

            }

            else if (String.valueOf(tag).equals(ConstantsNew.GetSalesQtnCountTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    ArrayList<OrderDetailsDataModel> SalesOrderdetails = new ArrayList<>();

                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetSalesQtnCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        OrderDetailsDataModel model = new OrderDetailsDataModel();
                        model.setDispatchOrderCount(res[i][0]);
                        model.setDelPendingORCount(res[i][1]);

                        SalesOrderdetails.add(model);
                    }
                    OfflineHomeWidgetTableAdapter.insertAllSalesOrder(SalesOrderdetails);

//
//                tv_salesorder_amount.setText(res[0][0]);
//                tv_quotation_ratio.setText(res[0][1]);

                }
            }
            else if (tag == ConstantsNew.GetDispatchOrderCountTag) {
                if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                    ArrayList<OrderDetailsDataModel> Orderdetails = new ArrayList<>();

                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetDispatchOrderCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        tv_dispatched_order_count.setText(res[i][0]);
                        tv_pendingdelivery_order_count.setText(res[i][1]);

                        OrderDetailsDataModel model = new OrderDetailsDataModel();
                        model.setDispatchOrderCount(res[i][0]);
                        model.setDelPendingORCount(res[i][1]);

                        Orderdetails.add(model);
                        OnlineWidgetHomeTableAdapter.insertAllOrderDetailsCount(Orderdetails);


                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }else if (tag == Constants.LoadInListTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadInListJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        TargetWidgetDataModel model = new TargetWidgetDataModel();
                        model.setStatus(res[i][3]);

                        LoadInList.add(model);
                    }
                }
                boolean hasDD = false;
                for (int i = 0; i < LoadInList.size(); i++) {
                    if ("DD".equalsIgnoreCase(LoadInList.get(i).getStatus())) {
                        hasDD = true;
                        break;
                    }
                }
                if (!(LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OA") || LoginSharedPref.getRouteType().equals("DO"))) {
                    ArrayList<StockDataModel> StockList = new ArrayList<>();
                    StockList = StockTableAdapter.getStockData();

                    if (StockList.size() == 0 && hasDD) {
                        rlLoadIn.setVisibility(View.VISIBLE);
                    } else {
                        rlLoadIn.setVisibility(View.GONE);
                    }
                }

            }
            else if (String.valueOf(tag).equals(ConstantsNew.ViewRouteMapTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.optJSONArray("result");

                        if (resultArray != null && resultArray.length() > 0) {
                            JSONObject firstObject = resultArray.getJSONObject(0);
                            String mapUrl = firstObject.optString("MapURL", "");

                            if (mapUrl != null && !mapUrl.trim().isEmpty()) {
                                // ✅ Open in browser (Google Chrome or default)
                                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(mapUrl));
                                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                                // Verify if any app can handle this
                                if (intent.resolveActivity(getPackageManager()) != null) {
                                    startActivity(intent);
                                } else {
                                    Toast.makeText(this, "No app found to open map URL", Toast.LENGTH_SHORT).show();
                                }

                            } else {
                                Toast.makeText(this, "Invalid map URL received", Toast.LENGTH_SHORT).show();
                            }

                        } else {
                            Toast.makeText(this, "No map data available", Toast.LENGTH_SHORT).show();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error parsing map data", Toast.LENGTH_SHORT).show();
                    } finally {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                }
            }
            if (tag == masterDataNotificationTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(NewHomeActivity.this, LoadInHomeNewActivity.class);
//                            Intent intent = new Intent(NewHomeActivity.this, LoadInHomeActivity.class);
                            intent.putExtra("intentFlag", "after");
                            intent.putExtra("empID", "");
                            startActivity(intent);
                        }
                    }
                    else {
                        if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                        {
                            Bundle bundle = new Bundle();
                            bundle.putString("pageType", String.valueOf(supplementary));
//                            EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                            NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                            employeeDialog.setArguments(bundle);
                            employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                        }
                        else
                        {
                            Intent intent = new Intent(NewHomeActivity.this, CouponsNewActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                            startActivity(intent);
                        }
                    }

                }
                else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.masterDataNotificationJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (res[0][3].contains("Y") && res[0][5].contains("Y")) {
                        mdnId = res[0][0];
                        manualandLogfileFlag = "Y";
                        logFileUploadLo(String.valueOf(supplementary));
                    } else if (res[0][3].contains("Y")) {
                        manualandLogfileFlag = "N";
                        mdnId = res[0][0];
                        if(String.valueOf(supplementary).equals(Variables.LOAD_IN)){
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_loadin),
                                    getResources().getString(R.string.manual_download),"", "manualDownload",String.valueOf(supplementary));
                        }

                    }else if (res[0][5].contains("Y")) {
                        manualandLogfileFlag = "N";
                        mdnId = res[0][0];
                        logFileUploadLo(String.valueOf(supplementary));


                    }
                    else {
                        if(String.valueOf(supplementary).equals(Variables.LOAD_IN)) {

                            if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("LI"))
                            {
                                Bundle bundle = new Bundle();
                                bundle.putString("pageType", String.valueOf(supplementary));
//                                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                                NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();
                                employeeDialog.setArguments(bundle);
                                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                            }
                            else
                            {
//                                Intent intent = new Intent(NewHomeActivity.this, LoadInHomeActivity.class);
                                Intent intent = new Intent(NewHomeActivity.this, LoadInHomeNewActivity.class);
                                intent.putExtra("intentFlag", "after");
                                intent.putExtra("empID", "");
                                startActivity(intent);
                            }
                        }
                        else {
                            if (LoginSharedPref.getROT_ENABLEPROCESSVERIFICATION().contains("CP"))
                            {
                                Bundle bundle = new Bundle();
                                bundle.putString("pageType", String.valueOf(supplementary));
//                                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                                NewEmployeeFragmentCodeDesign employeeDialog = new NewEmployeeFragmentCodeDesign();

                                employeeDialog.setArguments(bundle);
                                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                            }
                            else
                            {
                                Intent intent = new Intent(NewHomeActivity.this, CouponsNewActivity.class);
//                    intent.putExtra("empID", "");
//                    intent.putExtra("isPage", "inventoryLoadOut");
                                startActivity(intent);
                            }
                        }

                    }
                    progressBar.dismiss();

                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        setVisibility();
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

                ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();

            } else {
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
            LocalBroadcastManager.getInstance(NewHomeActivity.this).unregisterReceiver(aLBReceiver);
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

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelEndorsementStatusTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelEndorsementStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelLoadOutSettlementStatusNewTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelLoadOutSettlementStatusNewPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(footerLogoTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.footerLogoPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(transferInHeaderTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.transferInHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(AppProcessCompleteTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AppProcessCompletePHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(AppProcessCompleteSettlementTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AppProcessCompleteSettlementPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(SelGetLoadOutCountTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.SelGetLoadOutCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }
        else if (String.valueOf(tag).equals(InsDatabaseImportRequestTag)) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsDatabaseImportRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }

        if (tag == GetHomeSettingsTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( GetHomeSettingsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
        else if (tag == SelOutstandingCountTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( SelOutstandingCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }else if (tag == SelCusVisitCountTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( SelCusVisitCount);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }else if (tag == TodaysSalesTargetTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( TodaysSalesTargetPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }else if (tag == MonthlySalesTargetTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( MonthlySalesTargetPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }else if (tag == GetAssetRtnDelCountTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( GetAssetRtnDelCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }else if (tag == GetAttendedServiceJobsCountTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( GetAttendedServiceJobsCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }else if (tag == ViewRouteMapTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( ViewRouteMapPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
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
                Intent intent = new Intent(NewHomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.End_day_is_not_done), getResources().getString(R.string.ok), "", "");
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

//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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

//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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
                        PrintMIP480 print = new PrintMIP480(NewHomeActivity.this, "", "", NewHomeActivity.activity, "duplicate", printerlist.get(0).getMacID(), "TestPrint",printerlist.get(0).getPrinterModel());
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
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                if (ContextCompat.checkSelfPermission(this, READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED || ContextCompat.checkSelfPermission(this, READ_MEDIA_VIDEO) != PackageManager.PERMISSION_GRANTED) {
                    checkAllPermission();
                } else {
                    String url = (String) supplementaryValues;

                    File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath(), "/SFA/APP_RELEASE/SFA_PRODUCT_APP.apk");
                    if (file.exists()) {
                        deleteAllDataFromDatabase();
                        LogFile logFile = new LogFile(this);
                        logFile.deleteLogFile();
                        pbMasterDownloadApp.setDescription(getResources().getString(com.product.sfa.R.string.download_in_progress));
                        pbMasterDownloadApp.setCancelable(false);
                        this.pbMasterDownloadApp.show();
                        deleteApkFileAfterInstall(url);
                    } else {
                        downloadFile(url);
                    }
                }
            }
            else {
                if (ContextCompat.checkSelfPermission(this, READ_MEDIA_IMAGES) != PackageManager.PERMISSION_GRANTED) {
                    checkWriteReadPermission();
                }
            }
        }
        else if (String.valueOf(tag).equals("CusExit")){
            if (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")){}
            else{
                CustomerExit();}
        } //else If condition Added by Arya 30Ap24
        else if (String.valueOf(tag).equals("download")) {
            StockTableAdapter.deleteStockItemsData();
            StockBatchTableAdapter.deleteTempTable();
            LoadHeaderTableAdapter.deleteTempTable();
            LoadDetailsTableAdapter.deleteTempTable();
            LoadInBatchTableAdapter.deleteTempTable();
            Intent intent = new Intent(NewHomeActivity.this, VanStockDetailNewActivity.class);
            intent.putExtra("loh_Id",loh_Id);
            intent.putExtra("Status",Status);
            startActivity(intent);

        }
        else if (String.valueOf(tag).equals("import")) {

            importDatabaseApproval();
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
                Intent intent = new Intent(NewHomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.End_day_is_not_done), getResources().getString(R.string.ok), "", "");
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

//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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

//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        else if (String.valueOf(tag).equals("TestPrintA")) {

        }
        else if (String.valueOf(tag).equals("importA")) {

            importDatabaseApproval();

        }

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
                .isCancelable(false)
                .show();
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
    private void checkAllPermission() {
        try{
            Dexter.withContext(this)
                    .withPermissions(READ_MEDIA_IMAGES,
                            READ_MEDIA_VIDEO, ACCESS_FINE_LOCATION,ACCESS_BACKGROUND_LOCATION).withListener(new MultiplePermissionsListener() {
                        @Override
                        public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {

                            if (multiplePermissionsReport.areAllPermissionsGranted()) {
//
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

                            Toast.makeText(getApplicationContext(), getResources().getString(com.product.sfa.R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
                        }
                    }).onSameThread().check();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 1001);

    }

    public void checkWriteReadPermission() {
//        Dexter.withContext(this)
//                .withPermissions(Manifest.permission.READ_EXTERNAL_STORAGE,
//                        Manifest.permission.WRITE_EXTERNAL_STORAGE).withListener(new MultiplePermissionsListener() {
//            @Override
//            public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {
//                if (multiplePermissionsReport.areAllPermissionsGranted()) {
//
//                    registerBroadcastListener();
//                    if(startDayFlag.equals("Y")) {
////                        Intent intent = new Intent(NewHomeActivity.this, StartDayActivity.class);
////                        intent.putExtra("version", "");
////                        intent.putExtra("geocode", GeoCodeStart);
////                        startActivity(intent);
//                        if (progressBar.isShowing()){
//                            progressBar.dismiss();
//                        }
//                        if(LoginSharedPref.getIsRoutineCheck().equals("Y")){
//
//                            RoutineCheckupFragment dialog = new RoutineCheckupFragment();
//                            Bundle bundle = new Bundle();
//                            //bundle.putString("ItemCode", item_list.get(index).getItemCode());
//                            dialog.setArguments(bundle);
//                            dialog.show(getSupportFragmentManager(), "AddItemDetail");
//                        }
//                        else{
//                        StartDayFragment dialog = new StartDayFragment();
//                        Bundle bundle = new Bundle();
//                            bundle.putString("jsonToSend", "[]");
//                        //bundle.putString("ItemCode", item_list.get(index).getItemCode());
//                        dialog.setArguments(bundle);
//                        dialog.show(getSupportFragmentManager(), "AddItemDetail");}
//                    }
//                }
//                if (multiplePermissionsReport.isAnyPermissionPermanentlyDenied()) {
//                    showSettingsDialog();
//                }
//            }
//
//            @Override
//            public void onPermissionRationaleShouldBeShown(List<PermissionRequest> list, PermissionToken permissionToken) {
//                //  permissionToken.continuePermissionRequest();
//            }
//        })
//                .withErrorListener(new PermissionRequestErrorListener() {
//                    @Override
//                    public void onError(DexterError dexterError) {
//                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
//                    }
//                }).onSameThread().check();
        PermissionHelper.requestCommonPermissions(this,
                new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            // your existing success logic
                            registerBroadcastListener();
                            if (startDayFlag.equals("Y")) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                if (LoginSharedPref.getIsRoutineCheck().equals("Y")) {

                                    RoutineCheckupFragment dialog = new RoutineCheckupFragment();
                                    Bundle bundle = new Bundle();
                                    //bundle.putString("ItemCode", item_list.get(index).getItemCode());
                                    dialog.setArguments(bundle);
                                    dialog.show(getSupportFragmentManager(), "AddItemDetail");
                                } else {
                                    StartDayFragment dialog = new StartDayFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("jsonToSend", "[]");
                                    //bundle.putString("ItemCode", item_list.get(index).getItemCode());
                                    dialog.setArguments(bundle);
                                    dialog.show(getSupportFragmentManager(), "AddItemDetail");
                                }
                            }
                        }
                        else {
                            showSettingsDialog();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(
                            List<PermissionRequest> requests, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                },
                new PermissionRequestErrorListener() {
                    @Override
                    public void onError(DexterError error) {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();

                    }
                });
    }
    private void registerBroadcastListener() {
        if (!StartEndDayProcessSharedPref.getIsStartDay()) {
            LocalBroadcastManager.getInstance(this).registerReceiver(aLBReceiver,
                    new IntentFilter("startday"));

        }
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



    @Override
    public void finished() {
        for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
            PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
        }
//        checkThenInsertMasterPHPTagsToDB();

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {

            ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
            manual.checkThenInsertMasterPHPTagsToDB();


        } else {
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    @Override
    public void Status(String status) {
        if (status.equals("Y")) {

            StartEndDayProcessSharedPref.setAppProcessComplete(true);
            if (pbMasterDownload.isShowing()) {
                pbMasterDownload.dismiss();
            }
            buttonDisable();
          //  getEndorsementStatus();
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
                Intent intent = new Intent(NewHomeActivity.this, BluetoothDevicesListActivity.class);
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

            ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
            manual.checkThenInsertMasterPHPTagsToDB();

        } else {
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

            ManualDownload manual = new ManualDownload(NewHomeActivity.this, "home", NewHomeActivity.activity);
            manual.checkThenInsertMasterPHPTagsToDB();

        } else {
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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
                        getResources().getString(R.string.alert),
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

    @Override
    public void onStartDayComplete() {

    }


    @Override
    public void onEndDayComplete() {
//        showAlertDialog("", "End day successfully done",
//                "Ok", "", "endDay");
        if(LoginSharedPref.getIsTracking().equals("Y")) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                Intent serviceIntent = new Intent(NewHomeActivity.this, LocationForegroundService.class);
                ContextCompat.startForegroundService(NewHomeActivity.this, serviceIntent);
            }
        }
        deleteAllDataFromDatabase();
        LogFile logFile = new LogFile(this);
        logFile.deleteLogFile();


        onResume();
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

    private void buttonDisable() {

        if (LoginSharedPref.getIsEndDay()) {
            StartEndDayProcessSharedPref.setIsSettlementDone(false);
            StartEndDayProcessSharedPref.setAppProcessComplete(false);
            btnStartDay.setVisibility(View.VISIBLE);
            tvDayStartLabel.setVisibility(View.VISIBLE);
            tvDayStartLabel.setText(R.string.Day_has_not_started_yet);
            tvTimer.setVisibility(View.GONE);
            rl_upcomimgcustomervisit_home.setVisibility(GONE);

            cvInventory.setAlpha(0.5f);
            cvKPI.setAlpha(0.5f);
            cvSettlement.setAlpha(0.5f);
            cvCustomer.setAlpha(0.5f);
            rlEndDay.setVisibility(GONE);
            cvInventory.setEnabled(false);
            cvKPI.setEnabled(false);
            cvSettlement.setEnabled(false);
            cvCustomer.setEnabled(false);
        }
        else {
            if (StartEndDayProcessSharedPref.getIsStartDay()) {
                int cusCount= CustomerTableAdapter.getCustomerCount();
                if(cusCount > 0){

                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                        rl_upcomimgcustomervisit_home.setVisibility(GONE);

                    } else {
                        rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
                    }      }          else
                    rl_upcomimgcustomervisit_home.setVisibility(GONE);

                getCustomerData();

                if(LoginSharedPref.getIsTracking().equals("Y")) {
                    if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                        Intent serviceIntent = new Intent(NewHomeActivity.this, LocationForegroundService.class);
                        ContextCompat.startForegroundService(NewHomeActivity.this, serviceIntent);
                    }
                }
                if(LoginSharedPref.getRouteType().equals("OR")||LoginSharedPref.getRouteType().equals("OA")) {
                    Intent intent = new Intent(this, WarehouseStockForegroundService.class);
                    ContextCompat.startForegroundService(this, intent);

                }
                tvDayStartLabel.setVisibility(View.VISIBLE);

                SimpleDateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
                SimpleDateFormat hhmmampmFormat = new SimpleDateFormat("HH:mm", Locale.US);
                try {
                    Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
                    String startTime = hhmmampmFormat.format(oneWayTripDate);

                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.US);
                    String startDate = dateFormat.format(oneWayTripDate);
                    tvDayStartLabel.setText(getResources().getString(R.string.Day_Started_at )+ " " + startTime );
                    tvDate.setText(startDate );
                    btnStartDay.setVisibility(View.GONE);
                    setTimer();

                }catch (Exception e) {
                    //  tvStartDayTime.setText(" ..");
                    Loggable.d("route", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
                }

//                cvStartDay.setAlpha(0.5f);
//                cvStartDay.setEnabled(false);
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
//                    rlEndDay.setVisibility(View.VISIBLE);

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
                            rlEndDay.setVisibility(View.VISIBLE);
                        }else {
                            rlEndDay.setVisibility(GONE);
//                            cvEndDay.setEnabled(false);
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
                    rl_upcomimgcustomervisit_home.setVisibility(GONE);

                }else {
                    cvCustomer.setAlpha(1.f);
                    cvCustomer.setEnabled(true);
                    rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
                    if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                        cvSettlement.setAlpha(0.5f);
                        cvSettlement.setEnabled(false);
                        if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            rlEndDay.setVisibility(View.VISIBLE);
                        }
//                        cvEndDay.setEnabled(true);
                    }else {
                        if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            cvSettlement.setAlpha(1.f);
                            cvSettlement.setEnabled(true);
                            rl_upcomimgcustomervisit_home.setVisibility(GONE);
                            if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                rlEndDay.setVisibility(View.VISIBLE);
                                rl_upcomimgcustomervisit_home.setVisibility(GONE);

//                                cvEndDay.setEnabled(true);
                            }else {
                                rlEndDay.setVisibility(GONE);
//                                cvEndDay.setEnabled(false);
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
                    rl_upcomimgcustomervisit_home.setVisibility(GONE);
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
                        rl_upcomimgcustomervisit_home.setVisibility(GONE);


                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                rlEndDay.setVisibility(View.VISIBLE);
                            }
//                            cvEndDay.setEnabled(true);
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
                                    rlEndDay.setVisibility(View.VISIBLE);
                                    rl_upcomimgcustomervisit_home.setVisibility(GONE);

//                                    cvEndDay.setEnabled(true);
                                }else {
                                    rlEndDay.setVisibility(GONE);
//                                    cvEndDay.setEnabled(false);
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
                            rl_upcomimgcustomervisit_home.setVisibility(GONE);
                        }else {
                            cvCustomer.setAlpha(1.f);
                            cvCustomer.setEnabled(true);
                            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);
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
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                rlEndDay.setVisibility(View.VISIBLE);
                                rl_upcomimgcustomervisit_home.setVisibility(GONE);

                            }
//                            cvEndDay.setEnabled(true);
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
                                    rlEndDay.setVisibility(View.VISIBLE);
//                                    cvEndDay.setEnabled(true);
                                }else {
                                    rlEndDay.setVisibility(GONE);
//                                    cvEndDay.setEnabled(false);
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
                        rl_upcomimgcustomervisit_home.setVisibility(GONE);


                        if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                            cvSettlement.setAlpha(0.5f);
                            cvSettlement.setEnabled(false);
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                rlEndDay.setVisibility(View.VISIBLE);
                            }
//                            cvEndDay.setEnabled(true);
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
                                    rlEndDay.setVisibility(View.VISIBLE);
//                                    cvEndDay.setEnabled(true);
                                }else {
                                    rlEndDay.setVisibility(GONE);
//                                    cvEndDay.setEnabled(false);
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
                            rl_upcomimgcustomervisit_home.setVisibility(GONE);


                        }else {
                            cvCustomer.setAlpha(1.f);
                            cvCustomer.setEnabled(true);
                            rl_upcomimgcustomervisit_home.setVisibility(View.VISIBLE);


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
                            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                rlEndDay.setVisibility(View.VISIBLE);
                            }
//                            cvEndDay.setEnabled(true);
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
                                    rlEndDay.setVisibility(View.VISIBLE);
//                                    cvEndDay.setEnabled(true);
                                }else {
                                    rlEndDay.setVisibility(GONE);
//                                    cvEndDay.setEnabled(false);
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
                    rl_upcomimgcustomervisit_home.setVisibility(GONE);
                } else {

                    if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                        cvCustomer.setAlpha(0.5f);
                        cvCustomer.setEnabled(false);
                        cvInventory.setAlpha(0.5f);
                        cvInventory.setEnabled(false);
                        rl_upcomimgcustomervisit_home.setVisibility(GONE);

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
                                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    rlEndDay.setVisibility(View.VISIBLE);
                                }
//                                cvEndDay.setEnabled(true);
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
                                        rlEndDay.setVisibility(View.VISIBLE);
//                                        cvEndDay.setEnabled(true);
                                    }else {
                                        rlEndDay.setVisibility(GONE);
//                                        cvEndDay.setEnabled(false);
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
                            rlEndDay.setVisibility(GONE);
//                            cvEndDay.setEnabled(false);
                        }else {

                            if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
                                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    rlEndDay.setVisibility(View.VISIBLE);
                                }
//                                cvEndDay.setEnabled(true);
                            }else {
                                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                                    rlEndDay.setVisibility(View.VISIBLE);
//                                    cvEndDay.setEnabled(true);
                                } else {
                                    rlEndDay.setVisibility(GONE);
//                                    cvEndDay.setEnabled(false);
                                }
                            }
                        }



                    }
                }


////
            } else {
//                cvStartDay.setEnabled(true);
                cvInventory.setAlpha(0.5f);
                cvKPI.setAlpha(0.5f);
                cvSettlement.setAlpha(0.5f);
                cvCustomer.setAlpha(0.5f);
                rlEndDay.setVisibility(GONE);
                cvInventory.setEnabled(false);
                cvKPI.setEnabled(false);
                cvSettlement.setEnabled(false);
                cvCustomer.setEnabled(false);
                rl_upcomimgcustomervisit_home.setVisibility(GONE);

//                rlStartDate.setVisibility(View.GONE);



            }
        }
    }

    @Override
    public void finished(String page) {
        buttonDisable();}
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
    @TargetApi(Build.VERSION_CODES.N)
    private void updateCircularProgress(int current, int total,TextView tvCount, TextView tvProgressPercent,CircularProgressIndicator progressIndicator) {
//        int percentage=0;
//        if (total <= 0)// total = 1; // prevent crash
//        {
//            progressIndicator.setMax(100);
//            progressIndicator.setProgress(0);
//        }
//        else {
//            percentage = (int) ((current * 100.0f) / total);
//
//            progressIndicator.setMax(100);
//          progressIndicator.setProgress(percentage, true);
//
//        }
//
//
//        tvCount.setText(current + " of " + total);
//        tvProgressPercent.setText(percentage + " % ");
        if (total <= 0) {
            progressIndicator.setProgress(0);
            tvCount.setText("0 of 0");
            tvProgressPercent.setText("0%");
            return;
        }
        if (current <= 0) {
            progressIndicator.setProgress(0);
            tvCount.setText("0 of "+total);
            tvProgressPercent.setText("0%");
            return;
        }

        // Calculate fractional percentage
        double percentage = (current * 100.0) / total;

        // Configure progress indicator for higher precision (1 decimal place)
        progressIndicator.setIndeterminate(false);
        progressIndicator.setMax(1000); // allows 0.1% precision

        int currentProgress = progressIndicator.getProgress();
        int targetProgress = (int) Math.round(percentage * 10); // scale for decimal precision

        // Smooth animation using ValueAnimator
        ValueAnimator animator = ValueAnimator.ofInt(currentProgress, targetProgress);
        animator.setDuration(600); // adjust duration as needed
        animator.addUpdateListener(animation -> {
            int animatedValue = (int) animation.getAnimatedValue();
            progressIndicator.setProgressCompat(animatedValue, false);

            // Update percentage text with one decimal place
//            double animatedPercent = animatedValue / 10.0;
//            tvProgressPercent.setText(String.format(Locale.getDefault(), "%.1f%%", animatedPercent));
            double animatedPercent = animatedValue / 10.0;

            // 🔹 Show decimal only if needed
            if (animatedPercent % 1 == 0) {
                // whole number → no decimal
                tvProgressPercent.setText(
                        String.format(Locale.getDefault(), "%.0f%%", animatedPercent)
                );
            } else {
                // fractional → one decimal
                tvProgressPercent.setText(
                        String.format(Locale.getDefault(), "%.1f%%", animatedPercent)
                );
            }
        });
        animator.start();

        // Update count text
        tvCount.setText(current + " of " + total);
    }
    private void updateLineProgress(int current, int total, TextView tvRatio, android.widget.ProgressBar pbLineProgress) {

        if (total <=0) {
            pbLineProgress.setProgress(0);
            pbLineProgress.setMax(100);

        }
        else {
            int percentage = (int) ((current * 100.0f) / total);
            pbLineProgress.setMax(100);
            pbLineProgress.setProgress(percentage); // no need animation for horizontal
        }
        tvRatio.setText(current + "/" + total);
    }

    private void updateTargetLineProgress(double current, double total, TextView tvPercent, android.widget.ProgressBar pbLineProgress) {

        if (total <= 0) {
            pbLineProgress.setProgress(0);
            pbLineProgress.setMax(100);
            tvPercent.setText("0%");

        }
        else {
            double percentage = (current / total) * 100.0;
            int progressValue = (int) Math.round(percentage);
            pbLineProgress.setMax(100);
            pbLineProgress.setProgress(progressValue);
            tvPercent.setText(String.format("%.0f%%", percentage));
            pbLineProgress.post(() -> {
                int barWidth = pbLineProgress.getWidth();
                int textWidth = tvPercent.getWidth();

                float percentages = (float) ((current / total) * 100.0);
                float newX = (float) (barWidth * (percentages / 100.0));
                float adjustedX = newX - (textWidth / 2f);
                float offsetPx = TypedValue.applyDimension(
                        TypedValue.COMPLEX_UNIT_DIP, 10, pbLineProgress.getResources().getDisplayMetrics());

                // Move a bit left
                adjustedX -= offsetPx;

                adjustedX = Math.max(0, Math.min(adjustedX, barWidth - textWidth));

                tvPercent.setTranslationX(adjustedX); // Use setTranslationX, not animate
            });
        }
    }

    @TargetApi(Build.VERSION_CODES.N)
    private void updateProgressServiceJob(int current, int total) {

        if (total <= 0) total = 1; // prevent crash

        int percentage = (int) ((current * 100.0f) / total);

        progressIndicatorSJ.setMax(100);
        progressIndicatorSJ.setProgress(percentage, true);

        tv_service_job_attended_progress_text.setText(current + " of " + total);
        tvservice_job_ProgressPercent.setText(percentage+"%");
    }
    private void initUpcomingCustomerRecyclerView() {
        try{

            onGoingTransaction_list.clear();
            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
            if (onGoingTransaction_list.size() > 0) {
                cus_id = onGoingTransaction_list.get(0).getCusID();
                transaction_id = onGoingTransaction_list.get(0).getTransactionID();
            } else {
                cus_id = "0";
                transaction_id = "0";
            }


            rv_customerlist.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            customerAdapter = new UpcomingVisitCustomerAdapter(this, customer_list, cus_id, transaction_id);
            rv_customerlist.setAdapter(customerAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    private void createFolderForPrinting() {
        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print";
        File root = new File(path);
        if (!root.exists()) {
            root.mkdirs();
        }
    }

    private void initLocationService() {
        try{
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
            mLocationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
            LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder();
            builder.addLocationRequest(mLocationRequest);
            mLocationSettingsRequest = builder.build();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
    private void Logout(){
        deleteAllDataFromDatabase();
        LogFile logFile = new LogFile(this);
        logFile.deleteLogFile();
        StartEndDayProcessSharedPref.clearSharedPreferences();
        LoginSharedPref.clearSharedPreferences();
        Intent intent = new Intent(NewHomeActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }



    private void AppProcessComplete() {

        ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {

            new CustomAlertDialog.Builder()
                    .with(NewHomeActivity.this)
                    .setTitle(getResources().getString(R.string.alert))
                    .setDescription(CustomerTableAdapter.getSingleCustomerName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setNegativeButtonText("")
                    .setTag("")
                    .setListener(NewHomeActivity.this)
                    .isCancelable(false)
                    .show();
        } else {
            getLoadOutCount();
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

//                            if (languageManager.getLang().equals("en")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_failed_do_yo_want_to_proceed_with_existing_apk), getResources().getString(R.string.yes), getResources().getString(R.string.no), "auto_update_failed");
//                            } else {
//                                showAlertDialog("Alert", "فشل التحميل الخاص، هل تريد متابعة ملف APK الموجود", getResources().getString(R.string.no), getResources().getString(R.string.yes), "auto_update_failedA");
//                            }
                        }
                    }
                    cursor.close();
                } else {
                    showAlertDialog("Alert", "download failed", "OK", "", "");
                }
            }
        };

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(onComplete, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE),Context.RECEIVER_EXPORTED);

        } else {
            registerReceiver(onComplete, new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE));

        }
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
    private boolean CheckStockExist() {

        return StockTableAdapter.StockExits();

    }



    private void HomeSettingsCall() {
        try{
            progressBar.setCancelable(false);
            //progressBar.show();

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetHomeSettingsPHP)
                        .setKeys(GetHomeSettingsKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRouteType()})
//                    .setValues(new String[]{"44",LoginSharedPref.getRouteType()})
                        .setTag(GetHomeSettingsTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getOverDueData() {
        try{
            progressBar.setCancelable(false);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelOutstandingCountPHP)
                        .setKeys(SelOutstandingCountKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId()})
                        .setTag(SelOutstandingCountTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getPlannedVisit() {
        progressBar.setCancelable(false);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCusVisitCount)
                    .setKeys(SelCusVisitCountKeys)
                    .setValues(new String[]{"","",LoginSharedPref.getRouteId()})
                    .setTag(SelCusVisitCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getTodaysTarget() {
        progressBar.setCancelable(false);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + TodaysSalesTargetPHP)
                    .setKeys(TodaysSalesTargetKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(TodaysSalesTargetTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getMonthlyTarget() {
        String todayDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD);

        progressBar.setCancelable(false);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + MonthlySalesTargetPHP)
                    .setKeys(MonthlySalesTargetKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),todayDate})
                    .setTag(MonthlySalesTargetTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void AssetsTrackedDataWS() {
        progressBar.setCancelable(false);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAssetManagementCountPhp)
                    .setKeys(Constants.GetAssetManagementCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(Constants.GetAssetManagementCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getAssetDeliveryRetrievalCount() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + GetAssetRtnDelCountPHP)
                .setListener(this)
                .setKeys(GetAssetRtnDelCountKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId()})
                .setTag(GetAssetRtnDelCountTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

    }
    private void getserviceJobCount() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + GetAttendedServiceJobsCountPHP)
                .setListener(this)
                .setKeys(GetAttendedServiceJobsCountRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId()})
                .setTag(GetAttendedServiceJobsCountTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

    }
    private void getdeliverycounts() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + DeliveryCountPHP)
                .setListener(this)
                .setKeys(DeliveryCountKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId()})
                .setTag(DeliveryCountTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

    }
    private void getSurveyTaskDataWS() {
        progressBar.setCancelable(false);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + HomeMerchSurveyTaskPHP)
                    .setKeys(HomeMerchSurveyTaskKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(HomeMerchSurveyTaskTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getSalesOrderQuotationCount() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + GetSalesQtnCountPHP)
                .setListener(this)
                .setKeys(GetSalesQtnCountKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId()})
                .setTag(GetSalesQtnCountTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

    }
    private void getDispatchedOrderCount() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + GetDispatchOrderCountPHP)
                .setListener(this)
                .setKeys(GetDispatchOrderCountKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId()})
                .setTag(GetDispatchOrderCountTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();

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

//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception ex)
        {

        }
    }
    private void masterdatanotification(String isPage) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.masterDataNotificationPHP)
                    .setTag(masterDataNotificationTag)
                    .setListener(this)
                    .setKeys(Constants.masterDataNotificationRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.masterDataNotificationTag,isPage);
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
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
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
                .setFullResponsePrint(true)
                .start();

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

//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");

        }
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
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

    private void InsertRouteSetup() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            pbMasterDownload.setCancelable(false);
//            pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
//            pbMasterDownload.setDescription(getResources().getString(R.string.Syncing_Route_Setup));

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
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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

//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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

            Date c = Calendar.getInstance().getTime();
            SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
            String formattedDate = df.format(c);
            File logFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");   //formattedDate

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

//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception e){
//
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");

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

    private void AppProcessCompletePhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            // if (!pbMasterDownload.isShowing()) {
            if (!(isFinishing()) && !pbMasterDownload.isShowing()) {
                pbMasterDownload.setCancelable(false);
                pbMasterDownload.show();
//                pbMasterDownload.setTitle(getResources().getString(R.string.Please_wait));
//                pbMasterDownload.setDescription(getResources().getString(R.string.Updating_App_Process_Completed));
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
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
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
        } else if (requestCode == 102) {
            if (grantResults.length > 0 &&
                    grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                // Storage permission granted, proceed to location check
                checkAndRequestLocationPermission("start");
            } else {
                // Storage permission denied
                showSettingsDialog();
            }
        }
    }
    public String setStringLength(String str, int length) {
        if(str != null) {
            return str.length() < length ? str : str.substring(0, length);
        }else{
            return "";
        }
    }
    private void callForLoadInCustomerListPhp() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.LoadInListPHP)
                .setTag(Constants.LoadInListTag)
                .setListener(this)
                .setKeys(Constants.LoadInListRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                .setSupplementary(null)
                .setLogfile(true)
                .start();

    }
    private void viewRouteMap(){
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ViewRouteMapPHP)
                    .setTag(ViewRouteMapTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.ViewRouteMapKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void getCustomerData() {
        try {
            if (LoginSharedPref.getRouteType().equals("DL")) {
                getCustomerDataFilterForDLNew();
            } else if (LoginSharedPref.getRouteType().equals("DO")) {
                getCustomerDataFilterDONew();
            } else if (LoginSharedPref.getRouteType().equals("FS")) {
                getCustomerDataFilterForFSNew();
            } else {
                getCustomerDataFilter();
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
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

        item_list = CustomerTableAdapter.getAllRouteCustomersNew();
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
        customerAdapter.notifyDataSetChanged();
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void getCustomerDataFilterForDLNew() {

        String selectedSch = "";
        String selectedSchsign = "";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.US);
        LocalDate now = LocalDate.now();
        String date2 = formatter.format(now);

        // Parse the date string back to a LocalDate object
        LocalDate dateObj = LocalDate.parse(date2, formatter);

        // Format the LocalDate object as desired
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

        String dateS=dateObj.format(outputFormatter);
        String date  = dateS;

        String date1 = formatter.format(now);

        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd-MMM-yyyy",Locale.US);
        LocalDate dateObj1 = LocalDate.parse(date1, formatter1);

        // Format the LocalDate object as desired
        DateTimeFormatter outputFormatter1 = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

        String S = dateObj.format(outputFormatter1);
        selectedSch = S;
        selectedSchsign="=";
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

        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditionsForDLNew(selectedSch,selectedSchsign);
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
        customerAdapter.notifyDataSetChanged();

    }
    private void getCustomerDataFilterDONew() {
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
        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditionsForDONew();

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
        customerAdapter.notifyDataSetChanged();

    }
    @TargetApi(Build.VERSION_CODES.O)
    private void getCustomerDataFilterForFSNew() {
        customer_list.clear();

        String selectedSch = "";
        String selectedSchsign = "";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.US);
        LocalDate now = LocalDate.now();
        String date2 = formatter.format(now);

        // Parse the date string back to a LocalDate object
        LocalDate dateObj = LocalDate.parse(date2, formatter);

        // Format the LocalDate object as desired
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-00-00-00-000");

        String dateS=dateObj.format(outputFormatter);
        String date  = dateS;
        selectedSch = date;
        selectedSchsign="=";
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
        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditionsForFSNew(selectedSch,selectedSchsign);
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
        customerAdapter.notifyDataSetChanged();

    }
    private void logFileUploadLo(String isPage) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            progressBarLog.setCancelable(false);
            progressBarLog.setTitle(getResources().getString(R.string.Please_wait));
            progressBarLog.setDescription(getResources().getString(R.string.uploading_files));

            if (!progressBarLog.isShowing()) {
                progressBarLog.show();
            }



            Date c = Calendar.getInstance().getTime();
            SimpleDateFormat df = new SimpleDateFormat("dd-MMM-yyyy", Locale.ENGLISH);
            String formattedDate = df.format(c);
            File logFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");

            if (!logFile.exists()) {
                File privateDir = getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS);
                if (privateDir != null) {
                    logFile = new File(privateDir, "SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");
                }
            }
            
            if (!logFile.exists()) {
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
                        .setSupplementary(isPage)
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
    BroadcastReceiver broadcast_recieverLO = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {

            try {
                String action = intent.getAction();

                if (action.equals("loadIn")) {
                    unregisterReceiver(broadcast_recieverLO);
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("VT") ){
                        callTransferInHeaderPhp(Variables.LOAD_IN);
                    }else{
                        masterdatanotification(Variables.LOAD_IN);
                    }




                }

            }
            catch (Exception ex)
            {

            }

        }
    };
//    private void checkAndRequestLocationPermission(String part) {
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
//            if (!Environment.isExternalStorageManager()) {
//                AlertDialog.Builder builder = new AlertDialog.Builder(this);
//                builder.setTitle(getResources().getString(R.string.Need_Permissions));
//                builder.setMessage("This app needs access to all files to save logs and data. Please grant the permission in settings.");
//                builder.setPositiveButton(getResources().getString(R.string.GOTO_SETTINGS), (dialog, which) -> {
//                    try {
//                        Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
//                        intent.addCategory("android.intent.category.DEFAULT");
//                        intent.setData(Uri.parse(String.format("package:%s", getApplicationContext().getPackageName())));
//                        startActivity(intent);
//                    } catch (Exception e) {
//                        Intent intent = new Intent();
//                        intent.setAction(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
//                        startActivity(intent);
//                    }
//                });
//                builder.setNegativeButton(getResources().getString(R.string.cancel), (dialog, which) -> dialog.cancel());
//                builder.setCancelable(false);
//                builder.show();
//                return;
//            }
//        } else {
//            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED ||
//                    ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
//
//                ActivityCompat.requestPermissions(this,
//                        new String[]{Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE},
//                        102);
//                return;
//            }
//        }
//
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
//
//            boolean fineLocationGranted =
//                    ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
//                            == PackageManager.PERMISSION_GRANTED;
//
//            boolean backgroundLocationGranted =
//                    ContextCompat.checkSelfPermission(this, ACCESS_BACKGROUND_LOCATION)
//                            == PackageManager.PERMISSION_GRANTED;
//
//            if (!fineLocationGranted) {
//                // Foreground location not granted → request it first
//                if (!locsettflag) {
//                    showLocSettingDialog();
//                }
//
//                ActivityCompat.requestPermissions(
//                        this,
//                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
//                        101
//                );
//            } else if (!backgroundLocationGranted) {
//                // Foreground granted, but background (all the time) not granted
//                // ⚠️ Android 11+ no longer shows this request dialog automatically
//                // So we guide user to app settings page
//                if (!locsettflag) {
//                    showLocSettingDialog();
//                }
//
//                // Optionally, you can still try requesting once (works on Android 10)
//                if (Build.VERSION.SDK_INT == Build.VERSION_CODES.Q) {
//                    ActivityCompat.requestPermissions(
//                            this,
//                            new String[]{ACCESS_BACKGROUND_LOCATION},
//                            101
//                    );
//                } else {
//                    // For Android 11+ (R and above), must go to Settings
//                    Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
//                    intent.setData(Uri.fromParts("package", getPackageName(), null));
//                    startActivity(intent);
//                }
//
//            } else {
//                // ✅ Both fine + background permissions granted → "Allow all the time" active
//                if (part.equals("start")) {
//                    if (StartEndDayProcessSharedPref.getIsStartDay()) {
//                        // Already started day
//                    } else {
//                        checkAppIsUpToDate();
//                    }
//                }
//            }
//
//        } else {
//            // ✅ For Android 9 and below (no background permission concept)
//            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
//                    != PackageManager.PERMISSION_GRANTED) {
//
//                if (!locsettflag) {
//                    showLocSettingDialog();
//                }
//
//                ActivityCompat.requestPermissions(
//                        this,
//                        new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
//                        101
//                );
//
//            } else {
//                if (part.equals("start")) {
//                    if (StartEndDayProcessSharedPref.getIsStartDay()) {
//
//                    } else {
//                        checkAppIsUpToDate();
//                    }
//                }
//            }
//        }
//
//    }

    private void checkAndRequestLocationPermission(String part) {

        // ---------------- STORAGE PERMISSION ----------------
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {

            if (!Environment.isExternalStorageManager()) {

                new AlertDialog.Builder(this)
                        .setTitle("Need Permissions")
                        .setMessage("This app needs access to all files to save logs and data. Please grant permission in Settings.")
                        .setPositiveButton("Go To Settings", (dialog, which) -> {
                            try {
                                Intent intent = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION);
                                intent.setData(Uri.parse("package:" + getPackageName()));
                                startActivity(intent);
                            } catch (Exception e) {
                                Intent intent = new Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION);
                                startActivity(intent);
                            }
                        })
                        .setNegativeButton("Cancel", null)
                        .show();

                return;
            }

        } else {

            if (ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE)
                    != PackageManager.PERMISSION_GRANTED ||
                    ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE)
                            != PackageManager.PERMISSION_GRANTED) {

                ActivityCompat.requestPermissions(
                        this,
                        new String[]{
                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                Manifest.permission.WRITE_EXTERNAL_STORAGE
                        },
                        102
                );
                return;
            }
        }


        // ---------------- LOCATION PERMISSION ----------------

        boolean fineLocationGranted =
                ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                        == PackageManager.PERMISSION_GRANTED;

        if (!fineLocationGranted) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    101
            );
            return;
        }


        // ---------------- BACKGROUND LOCATION (Android 10+) ----------------

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {

            boolean backgroundGranted =
                    ContextCompat.checkSelfPermission(this,
                            Manifest.permission.ACCESS_BACKGROUND_LOCATION)
                            == PackageManager.PERMISSION_GRANTED;

            if (!backgroundGranted) {

                new AlertDialog.Builder(this)
                        .setTitle("Allow Background Location")
                        .setMessage("Please select 'Allow all the time' in location permission settings.")
                        .setPositiveButton("Open Settings", (dialog, which) -> {
                            Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                            intent.setData(Uri.fromParts("package", getPackageName(), null));
                            startActivity(intent);
                        })
                        .setNegativeButton("Cancel", null)
                        .show();

                return;
            }
        }


        // ---------------- GPS ENABLE CHECK ----------------

        LocationManager locationManager =
                (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        boolean isLocationEnabled =
                locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);

        if (!isLocationEnabled) {
            Toast.makeText(this, "Please turn ON Location (GPS)", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS));
            return;
        }


        // ---------------- ALL PERMISSIONS GRANTED ----------------

        if (part.equals("start")) {

            if (!StartEndDayProcessSharedPref.getIsStartDay()) {
                checkAppIsUpToDate();
            }

        }
    }
    private void checkAllPermissionBelowSdk33() {
        Dexter.withContext(this)
                .withPermissions(READ_MEDIA_IMAGES, ACCESS_FINE_LOCATION).withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport multiplePermissionsReport) {

                        if (multiplePermissionsReport.areAllPermissionsGranted()) {
//                    mRequestingLocationUpdates = true;
//                    startLocationUpdates();
//                    Calendar cal = Calendar.getInstance();
//                    cal.add(Calendar.MINUTE, 1);
//
//                    Intent startServiceIntent = new Intent(HomeActivity.this, LocationUpdatesService.class);
//                    Messenger messengerIncoming = new Messenger(mHandler);
//                    startServiceIntent.putExtra(MESSENGER_INTENT_KEY, messengerIncoming);
//                    startService(startServiceIntent);
//                    if(LoginSharedPref.getIsTracking().equals("Y")) {
//                        Intent serviceIntent = new Intent(HomeActivity.this, LocationForegroundService.class);
//                        ContextCompat.startForegroundService(HomeActivity.this, serviceIntent);
//
//                    }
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

                        Toast.makeText(getApplicationContext(), getResources().getString(com.product.sfa.R.string.Error_occurred_in_Permission_requesting), Toast.LENGTH_SHORT).show();
                    }
                }).onSameThread().check();
    }


}