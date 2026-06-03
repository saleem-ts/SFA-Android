package com.product.sfa.customer.newCustomerList;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.appcompat.widget.TooltipCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.CustomerCreditLimitApprovalFragment;
import com.product.sfa.KPIs.KPIsNewActivity;
import com.product.sfa.CustomerCreditLimitApprovalFragmentNew;
import com.product.sfa.customer.NoTransactionReasonForSequenceoverrideNew;
import com.product.sfa.OverRideNewFragment;
import com.product.sfa.customer.NoTransactionReasonForUnscheduledNewFragment;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivityNew;
import com.product.sfa.customer.customeroperation.NoTransactionReasonCusNewFragment;
import com.product.sfa.customer.customeroperation.Notification.NotificationAlertNewFragment;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;

import android.Manifest;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.DialogInterface;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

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
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.zxing.client.android.Intents;
import com.google.zxing.integration.android.IntentIntegrator;
import com.product.sfa.Asset.AssetDynamicActivity;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.KPIsActivity;

import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.product.sfa.KPIs.MerchandisingDashBoard.MerchSurvey.assignedSurvey.AssignedSurveyActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.Tasks.KPIMerchCompletedTaskActivity;
import com.product.sfa.ManualDownload;
import com.product.sfa.NewHomeActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.customer.customeroperation.arcollection.ArCollectionDashboardActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.customerprofile.AttachmentDataModel;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerAttachmentsActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerItemListActivity;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerEndDialogNewFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartNewDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartCancelListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartConfirmNewFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.customer.customeroperation.startexitprocess.UnScheduledApprovalFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.UnScheduledApprovalFragmentNew;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.CaptureActivityPortrait;
import com.product.sfa.newHome.HomeTaskDetailActivity;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListNewActivity;
import com.product.sfa.routesetting.RouteSettingListDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.adapter.ARCollectionCustomerDetailsTableNew;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerSurveyViewListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.customer.NoTransactionReasonForSequenceoverride;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicArrayList;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicListener;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.advancepayment.AdvancePaymentHomeActivity;
import com.product.sfa.customer.customeroperation.arcollection.ArCollectionHomeActivity;
import com.product.sfa.customer.customeroperation.collection.CollectionActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeActivity;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottleListActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.ActivityManagementActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.CustomerService.CustomerServiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.fieldservice.dynamic.FieldServiceDynamicActivity;
import com.product.sfa.merchandising.home.merchandisingDynamic.MerchandisingHomeDynamicActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssetLoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOffTakeSalesDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerLicenseExpiryTable;
import com.product.sfa.utils.sqlite.adapter.master.CustomerSequenceTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.FrequentlyBoughtItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.FrequentlyBoughtOrderItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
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
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DocumentsPHP;
import static com.product.sfa.utils.volley.Constants.DocumentsTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.NotificationCETag;
import static com.product.sfa.utils.volley.Constants.NotificationPHP;
import static com.product.sfa.utils.volley.Constants.NotificationRequestKeys;
import static com.product.sfa.utils.volley.Constants.NotificationTag;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalTag;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqJson;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqPHP;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqRequestKeys;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAvgSaleAmountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetAvgSaleAmountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetAvgSaleAmountTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetSummaryKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetSummaryPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetSummaryTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetCategoryOOSReviewPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetCategoryOOSReviewTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetCusDetailPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetCusDetailTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetManifestSummaryPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetManifestSummaryTag;

import static com.product.sfa.utils.volley.ConstantsNew.GetPreviousServiceHistoryKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetPreviousServiceHistoryPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetPreviousServiceHistoryTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetSalesARChartLastSixMonthsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetSalesARChartLastSixMonthsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetSalesARChartLastSixMonthsTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetUpsellDataPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetUpsellDataTag;
import static com.product.sfa.utils.volley.ConstantsNew.OrderCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.OrderCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.OrderCountTag;


import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;


import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderPHP;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderRequestKeys;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderTag;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsPHP;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsTag;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

public class CustomerDetailNewActivity extends AppCompact implements CustomerStartListener,
        CustomAlertDialog.OnAlertButtonClickListeners, ManualStartCancelListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete,DynamicListener, CreditapprovalListener {
    TextView dispatched_order_count,pending_delivery_count,order_quotation_count,order_quotation_amount,collection_today_amountcurre,collection_tot_amount,collection_tot_amountcurr,collection_today_amount,collection_info,
            total_schedule_return,return_taken,pending_returns,asset_installed_count,tv_title,tvExpiryDays,
            tv_outstanding_status,tv_outstanding_amount,tv_outstanding_credit_limit,tv_outstanding_remaining,tv_outstanding_payment_term_days,tv_outstanding_no_of_invoices,
            tv_outstanding_avg_basket,tv_outstanding_coverage,tv_utilized_percentage,tvMustsellCount,tvMustsellHighMargin,tvForecastedSalesCount,tvForecastedPromotionsCount,
            tv_SurveyScheduled,tvCustomerCode,tvCustomerName,tag_credit,tag_planned,tag_seq,tag_distance;
    TextView  asset_installed_service_count,asset_request_count,asset_request_deliver_count,return_pending_count ,tv_AssignedSurvey,tv_survey_progresstext,
            tvPerformanceStatus,tv_tasks_completed_progress_text,tvPromotionsActive,tvPromotionsExpiry;
    TextView tv_total_orders,tv_delivered,tv_not_delivered,tv_progress_percent,tag_DelInvType;
    android.widget.ProgressBar pB_outstanding,progressBar_tasks_completed;
    LinearLayout ll_categoryoos,layoutBars,layoutLabels,yAxisLayout,hGridLayout,ll_dispatched_order_delivery,ll_order_quotation,ll_collection,ll_Return_schedule,
            ll_asset_details,llCoverageInfoIcon,llAverageBasketInfoIcon,ll_previous_service_history,ll_documentexpires_mustsell,ll_manifest_customers,
            ll_promotions_salesforecast,ll_customer_survey,ll_assigned_survey, ll_scheduled_service_job,ll_outstanding_customers;
    String RouteType,CusDelNoteInvType;
    RelativeLayout rl_must_sell_header,rl_back,rlDocExpiry,rl_on_call_layout,rl_performance_chart,rl_upsell;
    View docExpires,manifest,mustsell,surveyLists,AssignedSurvey,category_oos,active_promotions,sales_forcast,tasks_completed_widget;
    View dispatched_order,pending_delivery,order_quotation,collection,return_schedule,asset_installed,asset_requests,return_pendings,outstanding,scheduled_service_job,previous_service_history;
    CircularProgressIndicator manifestProgress;
//    List<String> names = Arrays.asList("Milk", "Yoghurt", "Cheese", "Juice", "Butter", "Water", "Milk", "Cheese");
//    List<Integer> values = Arrays.asList(1, 2, 0, 1, 1,2,2,3);
    ProgressBar progressBar;
    private ArrayList<ArCollectionMasterModel> masterList= new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();

    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private final ArrayList<PreviousServiceHistoryDataModel> service_list = new ArrayList<>();
    private final ArrayList<CustomerSurveyDataModel> survey_list = new ArrayList<>();
    private ArrayList<RouteSettingListDataModel> routeSettingsList = new ArrayList<>();
    ImageView ivCoverageIcon;
    View customer_performance,upsell_layout;
    private LineChart lineChart;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();
    private ArrayList<CustomerDataModel> cusList = new ArrayList<>();
    private ArrayList<OutOfStockDBModel> mustsell_itemList = new ArrayList<>();
    ArrayList<OutOfStockDBModel> invProductList = new ArrayList<>();
    ArrayList<OutOfStockDBModel> mustsell_promoList = new ArrayList<>();
    ArrayList<ScheduleServicejobArrayList> servicejob_list = new ArrayList<>();
    private ArrayList<AttachmentDataModel> del_list = new ArrayList<>();
    private ArrayList<OutOfStockDBModel> forcast_list = new ArrayList<>();
    private ArrayList<OutOfStockDBModel> forcast_list2 = new ArrayList<>();
    private ArrayList<OutOfStockDBModel> forcast_Promolist = new ArrayList<>();

    private ArrayList<PromotionListDataModel> promotionList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> promotionexpiryList = new ArrayList<>();
    SwipeRefreshLayout customerSwipeRefresh;


    private FusedLocationProviderClient client;
    private static CustomerDetailNewActivity activity;
    CustomerDataModel cusData;
    RecyclerView rv_dynamic,rv_previous_his,rv_servicejob;
    RecyclerView rv_SurveyList;
    RecyclerView.LayoutManager layoutManager;
    ActionsCustomerDetailAdapter dynamicHomeAdaptor;
    PreviousserviceHistoryAdapter previousserviceHistoryAdapter;
    AssignedSurveyListAdapter surveyListAdapter;
    ScheduledSeviceJobCustomerDetail servicejobAdapter;
    LanguageManager languageManager;
    public ProgressBar progressBarLog;
    private LogFile logFile;
    int key = 0;
    Animation fadeInAnimation;
    boolean isExpanded = false;
    CircularProgressIndicator cpAssignedSurveyProgressBar;
    CardView cv_assigned_survey,cv_task_completed;

    String customer_id, customer_code, customer_name, transaction_count, transaction_id, transaction_id_backup, customer_arabic,IsScheduled,Cus_type,Visit_seqNo,LocDistance;
    String NewIspage,cust_enforce_cust_selection;
    String isHold, mdnId = "";
    String manualandLogfileFlag = "N";
    String manualandUpdateFlag = "N";
    String pKeyInVanToVan = "0";
    private String isCustomerLocNeeded = "", customerGeoCode = "",
            cusStartType = "", customerCode = "", isCustomerScheduled = "", cusFencingRadius = "", custype = "";
    String[] months = new String[6];
    String[] MonthSalesAmount = new String[6];
    String[] MonthCollectionAmount = new String[6];

    //upsell
    private ArrayList<UpsellModel> upsellModels = new ArrayList<>();
    private RecyclerView rvUpsell;
    private UpsellAdapter upsellAdapter;
    String AvgBasketMeaningText="",CoverageMeaningText="";

    ImageView iv_back,ivmenu,ivcalender;
    View albView;
    RelativeLayout rlBack;

    String onCallEnabledAtLeastOnce = "N";
    SwitchCompat sw_on_call;
    RelativeLayout cvStart,cvExit;
    View customerView;

    String exitCancel = "N",StartTime;
    TextView tv_sales_value,tv_last_visit_date,tv_start_Text_Timer,tv_start_Text,tv_last_visit_label;
    RelativeLayout rl_navigate,rl_start_Text;

    String address, Cus_GeoCode,Cus_Address,CusAddressArabic;

    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();

    boolean isDcMAnd = false, isOosMAnd = false, isIaMAnd = false, isIpMAnd = false, isIMAnd = false, isCcMAnd = false,
            isSMAnd = false, isAtMAnd = false, isCaMAnd = false, isDaMAnd = false, isTMAnd = false, isIcMAnd = false,
            isCuaMAnd=false, isCurMAnd=false, isSrrMAnd=false, isDisMAnd=false,isCnrMAnd=false ;
    boolean isDcDone = false, isOosDone = false, isIaDone = false, isIpDone = false, isIDone = false, isCcDone = false,
            isSDone = false, isAtDone = false, isCaDone = false, isDaDone = false, isTDone = false, isIcDone = false,
            isCuaDone =false, isCurDone=false, isSrrDone=false, isDisDone=false, isCnrDone=false;
    boolean isOosAvail = true, isIaAvail = true, isIpAvail = true, isIAvail = true,
            isSAvail = true, isAtAvail = true, isTAvail = true, isCcAvail = true, isCaAvail = true;


    private final int BARCODE_SCAN_REQUEST_CODE = 101;
    private int Pkey = 0;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    Button btnViewInvoices;
    String widgetSetting;
    public void setDynamicRv() {
        layoutManager = new GridLayoutManager(this, 3);

        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);

        dynamicHomeAdaptor = new ActionsCustomerDetailAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }

    private ArrayList<DynamicArrayList> filterByVisibility() {

        ArrayList<DynamicArrayList> Alist = new ArrayList<>();

        for (DynamicArrayList item : dynamicArrayLists) {
            if (item.isVisible()) {
                Alist.add(item);
            }
        }
        if (isExpanded) {
            return Alist;
        }

        return addMoreItemIfRequired(Alist);
    }
    @TargetApi(Build.VERSION_CODES.O)

//
//    private ArrayList<DynamicArrayList> filterByVisibility() {
//        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
//
//        for (int i = 0; i < dynamicArrayLists.size(); i++) {
//            if (dynamicArrayLists.get(i).isVisible()) {
//                Alist.add(dynamicArrayLists.get(i));
//            }
//        }
//        return addMoreItemIfRequired(Alist);
//    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        {
            TempOffTakeSalesDetailTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            AssetLoadHeaderTableAdapter.init(this);
            CustomerLicenseExpiryTable.init(this);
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
            RouteItemsTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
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
            PendingReturnTableAdapter.init(this);
            ServiceJobHeaderNewTableAdapter.init(this);
            ServiceRequestHeaderTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            CustomerSequenceTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            FrequentlyBoughtItemsTableAdapter.init(this);
            FrequentlyBoughtOrderItemsTableAdapter.init(this);
            TempOffTakeSalesDetailTableAdapter.init(this);
            ARCollectionCustomerDetailsTableNew.init(this);
            CustomerSurveyViewListTableAdapter.init(this);
            CustomerSurveyTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            ServiceJobHeaderTableAdapter.init(this);
        }
        super.onCreate(savedInstanceState);
        activity = this;
        setContentView(R.layout.activity_customer_detail_new);
        getIntentValues();
        cast();
        getCusData();
        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        cust_enforce_cust_selection = cusData.getCus_enforce_customerselection();
        listener();
        checkLocationPermission();
        setLocationListener();

        setDynamicRv();
        getCustomerARDataFromDB(customer_id);


        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(customer_id);
        getCustomerARData();
        initRecyclerView();
//        buildExactChart(names, values);
        setDynamicRv();
        loadAndInsertSurveyViewList();
        getquotationcounts();
        getCollectiondata();
        getSchedulecounts();
        getAssetReturnsCount();
        getOutstandingData();
        getMustSellData();
        setPreviousserviceRecycler();
        getPreviousServiceHistoryData();
        setServicejobRecyclerView();
        getScheduledServicejobData();
        getSalesForcastingData();
        getPerformanceChartData();
        getTaskData();
        setsurveylistRecyclerview();
        listener();
        RouteType= LoginSharedPref.getRouteType();
        StartTime=CustomerVisitStatusTableAdapter.getStartTime(transaction_id);



    }
    @Override
    protected void onResume() {
        super.onResume();

         widgetSetting = CustomerTableAdapter.getRcs_CusDetSettings(customer_id);
        setInitData();
        initValuesToViews();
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
       // initValuesToViews();


        setWidgetVisibility();
        getAssetReturnsCount();

    }

    @TargetApi(Build.VERSION_CODES.O)
    private void getPromotionData() {
        promotionList.clear();
        promotionexpiryList.clear();

        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String formattedTodayDate = today.format(formatter);

        promotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));

        for (int i = 0; i < promotionList.size(); i++) {
            String expDateStr = promotionList.get(i).getPrmEndDate(); // exp date as string

            // Parse the expiry date
            LocalDate expDate = LocalDate.parse(expDateStr, formatter);

            // Calculate difference in days
            long daysBetween = ChronoUnit.DAYS.between(today, expDate);

            // If expiring within next 5 days (including today), add to pomotionList2
            if (daysBetween >= 0 && daysBetween <= 5) {
                promotionexpiryList.add(promotionList.get(i));
            }

        }
        tvPromotionsActive.setText(String.valueOf(promotionList.size())+" "+getResources().getString(R.string.active));
        tvPromotionsExpiry.setText(String.valueOf(promotionexpiryList.size())+" "+getResources().getString(R.string.expiring_soon));
    }

    private void getTaskData() {
        int TotalTask= CustomerTasksTableAdapter.GetTotalCustomerTaskCount(customer_id);
        int completedTask= CustomerTasksTableAdapter.GetCompletedCustomerTaskCount(customer_id);
        updateLineProgress(completedTask,TotalTask,tv_tasks_completed_progress_text,progressBar_tasks_completed);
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
        tvRatio.setText(current + " / " + total);
    }

    private void getScheduledServicejobData() {
            servicejob_list = ServiceJobHeaderTableAdapter.getJobsByCustomerId(customer_id);

            Log.d("JOB_LIST", "Total Jobs = " + servicejob_list.size());

            if(servicejobAdapter == null){
                servicejobAdapter = new ScheduledSeviceJobCustomerDetail(this, servicejob_list);
                rv_servicejob.setAdapter(servicejobAdapter);
            } else {
                servicejobAdapter.updateList(servicejob_list); // update list inside adapter
            }



    }

    private void setServicejobRecyclerView() {
        rv_servicejob.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false));
        servicejobAdapter = new ScheduledSeviceJobCustomerDetail(this, servicejob_list);
        rv_servicejob.setAdapter(servicejobAdapter);
    }

    private void getPreviousServiceHistoryData() {
        try {


            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetPreviousServiceHistoryPHP)
                        .setListener(this)
                        .setKeys(GetPreviousServiceHistoryKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id})
                        .setTag(GetPreviousServiceHistoryTag)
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

    private void setPreviousserviceRecycler() {
        rv_previous_his.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        previousserviceHistoryAdapter = new PreviousserviceHistoryAdapter(this, service_list);
        rv_previous_his.setAdapter(previousserviceHistoryAdapter);

    }

    private void setsurveylistRecyclerview() {
        rv_SurveyList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        surveyListAdapter = new AssignedSurveyListAdapter(this, survey_list);
        rv_SurveyList.setAdapter(surveyListAdapter);

    }
    @Override
    public void onBackPressed() {
//        Intent intent = new Intent(CustomerDetailNewActivity.this, NewCustomerListActivity.class);
//        startActivity(intent);
//        finish();
        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
            showAlertDialog(
                    getResources().getString(R.string.alert),
                    getResources().getString(R.string.Do_you_want_to_return_to_the_customer_list),
                    getResources().getString(R.string.yes),
                    getResources().getString(R.string.no),"proceedWithBackAction", null);
        }
        else {
            if (LoginSharedPref.getRotCustomerExitEnforce().equals("Y") && exitCancel.equals("N")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.customer_exit_not_completed_please_exit_the_customer_session_before_going_back), getResources().getString(R.string.ok),
                        "", "", null);
            } else {
                showAlertDialog(
                        getResources().getString(R.string.alert),
                        getResources().getString(R.string.Do_you_want_to_return_to_the_customer_list),
                        getResources().getString(R.string.yes),
                        getResources().getString(R.string.no),"proceedWithBackAction", null);
            }
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void listener() {
//        rl_back.setOnClickListener(v -> {
//            Intent intent = new Intent(CustomerDetailNewActivity.this, NewCustomerListActivity.class);
//            startActivity(intent);
//            finish();
//
//        });

        try {
            rlBack.setOnClickListener(view -> {
                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getResources().getString(R.string.Do_you_want_to_return_to_the_customer_list),
                            getResources().getString(R.string.yes),
                            getResources().getString(R.string.no),"proceedWithBackAction", null);
                }
                else {
                    if (LoginSharedPref.getRotCustomerExitEnforce().equals("Y")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.customer_exit_not_completed_please_exit_the_customer_session_before_going_back), getResources().getString(R.string.ok),
                                "", "", null);
                    } else {
                        showAlertDialog(
                                getResources().getString(R.string.alert),
                                getResources().getString(R.string.Do_you_want_to_return_to_the_customer_list),
                                getResources().getString(R.string.yes),
                                getResources().getString(R.string.no),"proceedWithBackAction", null);
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
        customerSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                getCusData();
                customerSwipeRefresh.setRefreshing(false);
            }
        });

        active_promotions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                active_promotions.startAnimation(fadeInAnimation);

                Intent intent = new Intent(CustomerDetailNewActivity.this, PromotionListNewActivity.class);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            }
        });

        btnViewInvoices.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                btnViewInvoices.startAnimation(fadeInAnimation);

                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, ArCollectionDashboardActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            }
        });

        llAverageBasketInfoIcon.setOnClickListener(v -> {
            TooltipCompat.setTooltipText(v,AvgBasketMeaningText);
            v.performLongClick();
        });
        llCoverageInfoIcon.setOnClickListener(v -> {
            TooltipCompat.setTooltipText(v, CoverageMeaningText);
            v.performLongClick();  // Forces the tooltip to show immediately
        });
        rl_must_sell_header.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                rl_must_sell_header.startAnimation(fadeInAnimation);
                Intent intent = new Intent(CustomerDetailNewActivity.this, CustomerItemListActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            }
        });
        cv_assigned_survey.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cv_assigned_survey.startAnimation(fadeInAnimation);
                Intent intent = new Intent(CustomerDetailNewActivity.this, AssignedSurveyActivity.class);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);

            }
        });
        cv_task_completed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                cv_task_completed.startAnimation(fadeInAnimation);
                Intent intent = new Intent(CustomerDetailNewActivity.this, HomeTaskDetailActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("from_page", "insideCustomer");
                startActivity(intent);

            }
        });

        rlDocExpiry.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                rlDocExpiry.startAnimation(fadeInAnimation);
                Intent intent = new Intent(CustomerDetailNewActivity.this, CustomerAttachmentsActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("page", "customer home");
                startActivity(intent);
            }
        });

        sw_on_call.setOnClickListener(v -> {
            toggleOnCallSwitch(sw_on_call.isChecked());

        });

        sw_on_call.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                toggleOnCallSwitch(sw_on_call.isChecked());
            }
        });

        //        llCoverageIcon.setOnClickListener(v -> {
//            Toast.makeText(this, "Weekly coverage means the beat will be visited once every week.", Toast.LENGTH_SHORT).show();
//        });

        cvStart.setOnClickListener(view -> {
            cvStart.setEnabled(false);
            cvStart.postDelayed(() -> cvStart.setEnabled(true), 3000);
            TempOffTakeSalesDetailTableAdapter.deleteTempLoadReqTable();
            cvStart.startAnimation(fadeInAnimation);
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                getNotificationData();
            } else {
                CustomerStart();
            }

        });

        cvExit.setOnClickListener(view -> {
            cvExit.setEnabled(false);
            cvExit.postDelayed(() -> cvExit.setEnabled(true), 3000);
            cvExit.startAnimation(fadeInAnimation);
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            String ndcound = "0";
            String cusCode = CustomerTableAdapter.getCustomerCode(customer_id);
            CheckNetworkStatus statusNew = new CheckNetworkStatus(getApplicationContext());
            if (statusNew.isConnected() != null) {
                ndcound = AssetLoadHeaderTableAdapter.getcountofnd(cusCode);
            }

            if (Integer.parseInt(ndcound) == 0) {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    getNotificationDataCusExit();
                } else {
                    CustomerExit();
                }
            }

            else {
                if (progressBar.isShowing()) {
                    // progressBar.setCancelable(false);
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.dispatchedasset_continue), getResources().getString(R.string.ok),
                        "", "", null);
            }
        });

        rl_navigate.setOnClickListener(v -> {
            if (!Cus_GeoCode.equals("")) {
                if(languageManager.getLang().equals("en"))
                    address=Cus_Address;
                else
                    address=CusAddressArabic;

                String uri = "http://maps.google.com/maps?q=loc:" + Cus_GeoCode + " (" + address + ")";
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(uri));
                startActivity(intent);

            }
            else{
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.no_geocode_is_mapped_with_this_outlet_kindly_contact_the_back_office), getResources().getString(R.string.ok),
                        "", "", null);
            }
        });
    }

    private void getMustSellData() {
        invProductList.clear();
        mustsell_promoList.clear();

        invProductList = RouteItemsTableAdapter.getMustSellProductListByCusId(customer_id);
        for (int i = 0; i < invProductList.size(); i++) {

            OutOfStockDBModel model = new OutOfStockDBModel();
            model.setPrd_ID(invProductList.get(i).prd_ID);
            model.setPrd_code(invProductList.get(i).prd_code);
            model.setPrd_Name(invProductList.get(i).prd_Name);
            model.setIs_must_sell(invProductList.get(i).is_must_sell);
            model.setIsPromo(invProductList.get(i).IsPromo);
            model.setIndex(i);
            if(invProductList.get(i).is_must_sell.equals("Y")) {
                mustsell_itemList.add(model);
                if (!"0".equals(invProductList.get(i).IsPromo))
                    mustsell_promoList.add(model);
            }

        }
        tvMustsellCount.setText(String.valueOf(mustsell_itemList.size())+" "+"SKU's");
        if(mustsell_promoList.size()>0)
            tvMustsellHighMargin.setText(String.valueOf(mustsell_promoList.size())+"  "+"SKU has promotion");
        else
            tvMustsellHighMargin.setText(getResources().getString(R.string.high_margin));


    }

    private void getAssetReturnsCount() {
        try {


            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetAssetSummaryPHP)
                        .setListener(this)
                        .setKeys(GetAssetSummaryKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id})
                        .setTag(GetAssetSummaryTag)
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

    private void getSchedulecounts() {
        int returnedCount = ScheduledReturnTableAdapter.getReturnedStatusYCount(customer_id);
        int totalCount = ScheduledReturnTableAdapter.getScheduledReturnTotalCount(customer_id);
        int pendingCount = ScheduledReturnTableAdapter.getpendingStatusYCount(customer_id);
        return_taken.setText(String.valueOf(returnedCount));
        total_schedule_return.setText(String.valueOf(totalCount));
        pending_returns.setText(String.valueOf(pendingCount));
    }
    private void  getSalesForcastingData() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + suggestedSalesReqPHP)
                .setListener(this)
                .setKeys(suggestedSalesReqRequestKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),
                        customer_id,
                        getString(R.string.datakey)
                })
                .setTag(suggestedSalesReqTag)
                .setLogfile(true)
                .start();
    }
    private void  getPerformanceChartData() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + GetSalesARChartLastSixMonthsPHP)
                .setListener(this)
                .setKeys(GetSalesARChartLastSixMonthsKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),
                        customer_id})
                .setTag(GetSalesARChartLastSixMonthsTag)
                .setLogfile(true)
                .start();
    }


    private void getOutstandingData() {
        for (int i = 0; i < masterList.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setIndex(i);

            model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));
            String creditlimitdays=  cusData.getRcs_CreditDays();
            item_list.add(model);

            String strCreditLimit = String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(cusData.getRcs_TotalCreditLimit()));
            double creditLimit = Double.parseDouble(strCreditLimit.replace(",", ""));
            tv_outstanding_credit_limit.setText(getResources().getString(R.string.credit_limit)+" : "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",creditLimit)+" "+StartEndDayProcessSharedPref.getCurrency());
            double totalOutstanding=getTotalBalance();
            tv_outstanding_amount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalOutstanding)+" "+StartEndDayProcessSharedPref.getCurrency());
            tv_outstanding_no_of_invoices.setText(getResources().getString(R.string.no_of_invoices)+" : "+String.valueOf(item_list.size()));
            tv_outstanding_payment_term_days.setText(getResources().getString(R.string.payment_terms_colon)+" "+creditlimitdays+ " "+getResources().getString(R.string.days));

            double balanceAmt=creditLimit-getTotalBalance();
            if(balanceAmt<0){
                tv_outstanding_remaining.setText(getResources().getString(R.string.remaining) + "  " + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.0)+" "+StartEndDayProcessSharedPref.getCurrency());
                tv_utilized_percentage.setText("100 %"+" "+getResources().getString(R.string.utilized));
                updateLineProgress(creditLimit,creditLimit,pB_outstanding);

            }
            else {
                tv_outstanding_remaining.setText(getResources().getString(R.string.remaining) + "  " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balanceAmt) + " " + StartEndDayProcessSharedPref.getCurrency());
                double utilizedPercentage=(totalOutstanding/creditLimit)*100;
                tv_utilized_percentage.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", utilizedPercentage) + " % " +getResources().getString(R.string.utilized));
                updateLineProgress(totalOutstanding, creditLimit, pB_outstanding);
            }

        }

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + GetAvgSaleAmountPHP)
                .setListener(this)
                .setKeys(GetAvgSaleAmountKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),customer_id
                })
                .setTag(GetAvgSaleAmountTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();
    }
    private double getTotalBalance() {
        if (item_list.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list.size(); i++) {
                total = Double.parseDouble(item_list.get(i).getBalanceAmount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    private void updateLineProgress(double current, double total, android.widget.ProgressBar pbLineProgress) {

        if (total <= 0) {
            pbLineProgress.setProgress(0);
            pbLineProgress.setMax(100);
        }
        else {
            double percentage = (current / total) * 100.0;
            int progressValue = (int) Math.round(percentage);
            pbLineProgress.setMax(100);
            pbLineProgress.setProgress(progressValue);

        }
    }

    private void getCollectiondata() {
        if (customer_id == null || customer_id.isEmpty()) return;

        int totalOverdueInvoices = ARCollectionCustomerDetailsTableNew.getTotalOverdueInvoices(customer_id);

        double masterTotalBalance = ARCollectionTableMasterAdapter.getTotalInvoiceBalance(customer_id);

        double customerwiseTotalBalance = ARCollectionCustomerDetailsTableNew.getTotalInvoiceBalance(customer_id);

//        double collectedToday = masterTotalBalance - customerwiseTotalBalance;
        double collectedToday = ARCollectionHeaderTableAdapter.getTotalBaseAmountByCustomer(customer_id);

        int maxOverdueDays = ARCollectionCustomerDetailsTableNew.getMaxOverdueDays(customer_id);

        collection_info.setText(totalOverdueInvoices + getResources().getString(R.string.overdue_invoice_string)+ maxOverdueDays + getResources().getString(R.string.days));
        collection_today_amount.setText(String.format(Locale.US, "%.2f", collectedToday, LoginSharedPref.getBaseCurrency()));
        collection_tot_amount.setText(String.format(Locale.US, "%.2f", customerwiseTotalBalance));
        collection_today_amountcurre.setText(LoginSharedPref.getBaseCurrency());
        collection_tot_amountcurr.setText(LoginSharedPref.getBaseCurrency());

        Log.d("CollectionData", "Total Overdue Invoices: " + totalOverdueInvoices);
        Log.d("CollectionData", "Max Overdue Days: " + maxOverdueDays);
        Log.d("CollectionData", "Collected Today: " + collectedToday);
        Log.d("CollectionData", "Total Overdue Amount: " + customerwiseTotalBalance);
    }


    private void getCustomerARData() {
        List<ArCollectionArrayList> insertList = new ArrayList<>();

        ARCollectionCustomerDetailsTableNew.DeleteARCollectionDataByCusID(customer_id);

        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());

        for (int i = 0; i < masterList.size(); i++) {

            ArCollectionArrayList model = new ArCollectionArrayList();

            model.setCustomer_id(customer_id);
            model.setInvoiceID(masterList.get(i).getInvId());
            model.setInvoiceNumber(masterList.get(i).getInvNumber());
            model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
            model.setBalanceAmount(masterList.get(i).getInvBalance());
            model.setInvoiceDate(masterList.get(i).getDate());

            boolean isOverdue=false;
            if (cusData.getCsh_DueDateSettings().equals("INV")) {
                isOverdue = CheckDueDays(creditlimitdays, masterList.get(i).getDate());
            } else {
                if (masterList.get(i).getOid_InvoiceDueDate() != null
                        && !masterList.get(i).getOid_InvoiceDueDate().isEmpty()) {

                    isOverdue = CheckDueDays(creditlimitdays, masterList.get(i).getOid_InvoiceDueDate());
                }
            }

            model.setDueOverDueStatus(isOverdue ? "Overdue" : "Due");

            long overdueDays = getOverdueDays(
                    masterList.get(i).getDate(),
                    masterList.get(i).getOid_InvoiceDueDate(),
                    cusData.getCsh_DueDateSettings(),
                    creditlimitdays
            );

            model.setDuedays(String.valueOf(overdueDays));

            insertList.add(model);
        }

        // 🔥 BULK INSERT (super fast)
        ARCollectionCustomerDetailsTableNew.bulkInsertCustomerARDetails(insertList);




    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays, String date) {
        boolean exceeded = false;

        // ❗ FIRST CONDITION – prevent crashes
        if (date == null || date.trim().isEmpty() || date.equals("0")) {
            return false;
        }

        if (masterList.size() > 0) {
            String invdate = "";
            DateTimeModel model1 = new DateTimeModel();
            model1.setValue(date);
            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
            model1.setToFormat("dd MMM yyyy");
            invdate = DateTimeUtils.parseTwoDateFormats(model1);

            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
            Date date1 = null;
            try {
                date1 = sdf.parse(invdate);
            } catch (ParseException e) {
                // parsing failed → avoid crash, return false
                return false;
            }

            if (date1 == null) return false;

            Date date2 = Calendar.getInstance().getTime();
            long diff = date2.getTime() - date1.getTime();
            long daysBetween = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

            if (credilitlimitdays < daysBetween) {
                exceeded = true;
            }
        }

        return exceeded;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private long getOverdueDays(String invDate, String dueDate, String setting, long creditLimitDays) {

        // Choose date depending on settings
        String finalDate = setting.equals("INV") ? invDate : dueDate;

        if (finalDate == null || finalDate.isEmpty())
            return 0;

        // Convert to standard format
        DateTimeModel model1 = new DateTimeModel();
        model1.setValue(finalDate);
        model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
        model1.setToFormat("dd MMM yyyy");

        String parsed = DateTimeUtils.parseTwoDateFormats(model1);

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
            Date invoiceDate = sdf.parse(parsed);
            Date today = Calendar.getInstance().getTime();

            long diff = today.getTime() - invoiceDate.getTime();
            long totalDays = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);

            long overdue = totalDays - creditLimitDays;

            return Math.max(overdue, 0); // never return negative

        } catch (Exception e) {
            return 0;
        }
    }

    private void loadAndInsertSurveyViewList() {
        ArrayList<CustomerSurveyDataModel> s_list =
                CustomerSurveyTableAdapter.getUniqueSrmHeaders(customer_id);
        long count = CustomerSurveyViewListTableAdapter.insertSurveyViewList(s_list);

        Log.d("INSERT", "Inserted: " + count);
        ArrayList<CustomerSurveyDataModel> list =
                CustomerSurveyViewListTableAdapter.getAllSurveyViewList(customer_id);
        for (int i = 0; i < list.size(); i++) {

            CustomerSurveyDataModel model = new CustomerSurveyDataModel();
            model.setId(list.get(i).getId());
            model.setSrm_ID(list.get(i).getSrm_ID());
            model.setSrm_Name(list.get(i).getSrm_Name());
            model.setCus_ID(list.get(i).getCus_ID());
            model.setStatus(list.get(i).getStatus());
            model.setSurveynumber(list.get(i).getSurveynumber());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getDate());
            survey_list.add(model);
        }
        int completedSurveyCount = CustomerSurveyViewListTableAdapter.getSurveyStatusCount(customer_id);
        int TotalSurvey=survey_list.size();

        tv_AssignedSurvey.setText(String.valueOf(completedSurveyCount)+" of "+survey_list.size());
        tv_SurveyScheduled.setText(survey_list.size()+"  "+getResources().getString(R.string.scheduled));
        //assigned survey data set
        updateCircularProgress(completedSurveyCount,TotalSurvey,tv_AssignedSurvey,tv_survey_progresstext,cpAssignedSurveyProgressBar);


    }

    private void getquotationcounts() {
        int draftCount = NewCollectionHeaderTableAdapter.getDraftCount(customer_id);
        int orderCount = NewCollectionHeaderTableAdapter.getorderCount(customer_id);
        double totalOrderAmount = NewCollectionHeaderTableAdapter.getTotalAmountForOrders(customer_id);
        order_quotation_count.setText(orderCount +"/"+ draftCount);
        order_quotation_amount.setText(String.format("%.2f", totalOrderAmount));

        Log.d("QuotationCounts", "Draft Count = " + draftCount);
        Log.d("QuotationCounts", "Order Count = " + orderCount);
        Log.d("QuotationCounts", "Total Order Amount = " + totalOrderAmount);
    }


    private void setInitData() {
        dynamicArrayLists.clear();
        String flag="N";
        String str = LoginSharedPref.getMerchTransName();

        cusList = CustomerTransactionMasterTableAdapter.getSingleCustomerType();
        String[] name = new String[cusList.size()];
        for (int i = 0; i < cusList.size(); i++) {
            if(LoginSharedPref.getRouteType().equals("DL")){
                if(flag.equals("N")){
                    name[0] = getResources().getString(R.string.delivery_and_return);
                    flag = "Y";
                    continue;
                }
                else {
                    if (languageManager.getLang().equals("en")) {

                        name[i] = cusList.get(i).getTrn_Name();
                    } else {
                        name[i] = cusList.get(i).getTrn_arName();

                    }
                }
            }
            else {
                if (languageManager.getLang().equals("en")) {

                    name[i] = cusList.get(i).getTrn_Name();
                } else {
                    name[i] = cusList.get(i).getTrn_arName();

                }
            }
        }
        String[] id = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11","12","13","14","15","16"};
        int[] img = {R.drawable.invoice, R.drawable.order, R.drawable.arcollection, R.drawable.advancess, R.drawable.inventorymonitory, R.drawable.outletactivity, R.drawable.cusservice,
                R.drawable.fieldservice,R.drawable.couponsss, R.drawable.insight, R.drawable.profiless, R.drawable.kpiss, R.drawable.bottles, R.drawable.assetss,R.drawable.delivery1, R.drawable.gr};

        for (int i = 0; i < name.length; i++) {
            Log.d("i", String.valueOf(i));
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(true);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }
//        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//        if (cusData.getCustCategoryType().equals("NC")) {
//            dynamicArrayLists.get(1).setVisible(false);
//            dynamicArrayLists.get(1).setEnable(false);
//
//        } else {
//            if (cusData.getIsSalesOrder().equals("Y")) {
//                dynamicArrayLists.get(1).setVisible(true);
//                dynamicArrayLists.get(1).setEnable(true);
//            } else {
//                dynamicArrayLists.get(1).setVisible(false);
//                dynamicArrayLists.get(1).setEnable(false);
//            }
//        }
    }
    private ArrayList<DynamicArrayList> addMoreItemIfRequired(ArrayList<DynamicArrayList> visibleList) {

        int maxVisible = 6;

        if (visibleList.size() > maxVisible) {

            ArrayList<DynamicArrayList> limited = new ArrayList<>(visibleList.subList(0, 5));

            DynamicArrayList more = new DynamicArrayList();
            more.setFnName("More");
            more.setImg(R.drawable.more);
            more.setId("-1");
            more.setVisible(true);
            more.setEnable(true);

            limited.add(more);

            return limited;
        }

        return visibleList;
    }
    private void initRecyclerView() {
        rvUpsell.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        upsellAdapter = new UpsellAdapter(this, upsellModels);
        rvUpsell.setAdapter(upsellAdapter);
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
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setSupplementary(isPage)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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
                    } else {

//                        masterdatanotification("customerStart");
                        if(LoginSharedPref.getRouteType().equals("SL")) {
                            CustomerFrequentlyBoughtItems("customerStart");
                        }else if(LoginSharedPref.getRouteType().equals("OA")){
                            CustomerFrequentlyBoughtItemsOrder("customerStart");

                        }else if(LoginSharedPref.getRouteType().equals("OR")){
                            CustomerFrequentlyBoughtItemsOrder("customerStart");
                        }else {
                            masterdatanotification("customerStart");
                        }
                    }

                }
                if (action.equals("customerExit")) {
                    unregisterReceiver(broadcast_reciever);
                    masterdatanotification("customerExit");

                }
            } catch (Exception ex) {

            }

        }
    };

    private void initValuesToViews() {
        tv_title.setText(getResources().getString(R.string.customer_detail));
        tvCustomerCode.setText(customer_code);
        ivcalender.setVisibility(View.GONE);
        ivmenu.setVisibility(View.GONE);
        if (languageManager.getLang().equals("en")) {
            tvCustomerName.setText(customer_name);
        } else if (languageManager.getLang().equals("ar")) {
            tvCustomerName.setText(customer_arabic);
        }
        if (Cus_type.equals("CR"))
            tag_credit.setText(R.string.Credit);
        else if (Cus_type.equals("CS"))
            tag_credit.setText(R.string.Cash);
        else
            tag_credit.setText(Cus_type);

        if (IsScheduled.equals("Y"))
        tag_planned.setVisibility(View.VISIBLE);
        else
        tag_planned.setVisibility(View.GONE);

        if (Visit_seqNo == null || Visit_seqNo.trim().isEmpty() || Visit_seqNo.equals("0")) {
            tag_seq.setVisibility(View.GONE);
        } else {
            tag_seq.setVisibility(View.VISIBLE);
            tag_seq.setText("Seq No. " + Visit_seqNo);
        }

        if (LocDistance==null || LocDistance.trim().isEmpty() || LocDistance.equals("0"))
            tag_distance.setVisibility(View.GONE);
        else{
            tag_distance.setVisibility(View.VISIBLE);
            tag_distance.setText( LocDistance);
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


        if(LoginSharedPref.getRouteType().equals("DL")) {
            if (("INV").equals(CusDelNoteInvType)) {
                tag_DelInvType.setVisibility(View.VISIBLE);
                tag_DelInvType.setText(getResources().getString(R.string.invoice1));
            } else if (("DNS").equals(CusDelNoteInvType)) {
                tag_DelInvType.setVisibility(View.VISIBLE);
                tag_DelInvType.setText(getResources().getString(R.string.delivery_note));
            }
            else{
                tag_DelInvType.setVisibility(View.GONE);
            }
        }
        else{
            tag_DelInvType.setVisibility(View.GONE);
        }


        if (!transaction_id.equals("0")) {

            if (!isHold.equals("") && isHold.equals("Y")) {
//                cvStart.setEnabled(false);
//                cvStart.setAlpha(0.5f);
//                cvExit.setEnabled(true);
//                cvExit.setAlpha(1.f);
                cvStart.setVisibility(View.GONE);
                cvExit.setVisibility(View.VISIBLE);

                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
                dynamicArrayLists.get(0).setVisible(false);
                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(4).setVisible(false);
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(5).setVisible(false);
                dynamicArrayLists.get(5).setEnable(false);
                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
                dynamicArrayLists.get(9).setVisible(true);
                dynamicArrayLists.get(9).setEnable(true);
                dynamicArrayLists.get(10).setVisible(true);
                dynamicArrayLists.get(10).setEnable(true);
                dynamicArrayLists.get(11).setVisible(true);
                dynamicArrayLists.get(11).setEnable(true);
                dynamicArrayLists.get(12).setVisible(true);
                dynamicArrayLists.get(12).setEnable(true);

                //dynamicArrayLists.get(6).setEnable(false);
                //dynamicArrayLists.get(6).setVisible(false);

//                cvOrderRequest.setEnabled(false);
//                cvOrderRequest.setAlpha(0.5f);
//                cvSalesJob.setEnabled(false);
//                cvSalesJob.setAlpha(0.5f);
//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);

//                cvKPI.setEnabled(false);
//                cvKPI.setAlpha(0.5f);
//                cvMerchandising.setAlpha(0.5f);
//                cvMerchOthers.setAlpha(0.5f);
//                cvMerchandising.setEnabled(false);
//                cvMerchOthers.setEnabled(false);


                if (custype.equals("CS")) {
                    dynamicArrayLists.get(2).setVisible(false);
                    dynamicArrayLists.get(3).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(3).setEnable(false);



                } else {
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                        if (cusData.getIsAR().equals("Y")) {
                            dynamicArrayLists.get(2).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(true);

                        } else {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);


                        }
                    } else {
                        dynamicArrayLists.get(2).setVisible(false);
                        dynamicArrayLists.get(2).setEnable(false);



                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                            if (cusData.getIsAdvPayment().equals("Y")) {
                                dynamicArrayLists.get(3).setVisible(true);
                                dynamicArrayLists.get(3).setEnable(true);

                            } else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);


                            }
                        } else {
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                        }

                    }


                }


                if (cusData.getCustCategoryType().equals("NC")) {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);

                } else {
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                        if (cusData.getIsSalesOrder().equals("Y")) {
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(1).setEnable(true);

                        } else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

                        }
                    } else {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);

                    }

                }


            }
            else {
//                cvStart.setEnabled(false);
//                cvStart.setAlpha(0.5f);
//                cvExit.setEnabled(true);
//                cvExit.setAlpha(1.f);
                cvStart.setVisibility(View.GONE);
                cvExit.setVisibility(View.VISIBLE);
                dynamicArrayLists.get(10).setVisible(true);
                dynamicArrayLists.get(11).setVisible(true);
                dynamicArrayLists.get(10).setEnable(true);
                dynamicArrayLists.get(11).setEnable(true);


                if (cusData.getCustCategoryType().equals("NC")) {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);

                } else {
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                        if (cusData.getIsSalesOrder().equals("Y")) {
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(1).setEnable(true);

                        } else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);


                        }
                    } else {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);


                    }
                }


                dynamicArrayLists.get(10).setVisible(true);
                dynamicArrayLists.get(10).setEnable(true);

                dynamicArrayLists.get(11).setVisible(true);
                dynamicArrayLists.get(11).setEnable(true);

//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);
//                cvKPI.setEnabled(true);
//                cvKPI.setAlpha(1.f);
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {

                    if (cusData.getIsSalesOrder().equals("Y")) {
                        dynamicArrayLists.get(1).setVisible(true);
                        dynamicArrayLists.get(1).setEnable(true);

//                    cvOrderRequest.setAlpha(1.f);
//                    cvOrderRequest.setEnabled(true);
                    } else {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setAlpha(0.5f);
//                    cvOrderRequest.setEnabled(false);
                    }
                } else {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);
                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {
                    if (cusData.getIsSalesJob().equals("Y")) {

                        if(LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                            dynamicArrayLists.get(0).setVisible(true);
                            dynamicArrayLists.get(0).setEnable(true);
                        }
                        else {
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(0).setEnable(false);
                        }

                    } else {
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(0).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(0).setEnable(false);

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")) {


                    if (cusData.getIsMerchandising().equals("Y")) {
                        dynamicArrayLists.get(4).setVisible(true);
                        dynamicArrayLists.get(4).setEnable(true);
                        //dynamicArrayLists.get(5).setEnable(true);

                        //dynamicArrayLists.get(5).setVisible(true);

                    } else {
                        dynamicArrayLists.get(4).setVisible(false);
                        dynamicArrayLists.get(4).setEnable(false);
                        //dynamicArrayLists.get(5).setEnable(false);

                        //dynamicArrayLists.get(5).setVisible(false);


                    }
                } else {
                    dynamicArrayLists.get(4).setVisible(false);
                    dynamicArrayLists.get(4).setEnable(false);
                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y")) {

                    if (cusData.getIsActivityManagement().equals("Y")) {
                        dynamicArrayLists.get(5).setVisible(true);
                        dynamicArrayLists.get(5).setEnable(true);


                    } else {

                        dynamicArrayLists.get(5).setVisible(false);
                        dynamicArrayLists.get(5).setEnable(false);
                    }
                } else {

                    dynamicArrayLists.get(5).setVisible(false);
                    dynamicArrayLists.get(5).setEnable(false);
                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y")) {

                    if (cusData.getIsCustomerService().equals("Y")) {
                        dynamicArrayLists.get(6).setVisible(true);
                        dynamicArrayLists.get(6).setEnable(true);


                    } else {

                        dynamicArrayLists.get(6).setVisible(false);
                        dynamicArrayLists.get(6).setEnable(false);
                    }
                } else {

                    dynamicArrayLists.get(6).setVisible(false);
                    dynamicArrayLists.get(6).setEnable(false);
                }
                //field service
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("7").equals("Y")) {


                    if (cusData.getIsFS().equals("Y")) {
                        dynamicArrayLists.get(7).setVisible(true);
                        dynamicArrayLists.get(7).setEnable(true);

                    } else {
                        dynamicArrayLists.get(7).setVisible(false);
                        dynamicArrayLists.get(7).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(7).setEnable(false);

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("8").equals("Y")) {

                    if (cusData.getIs_coupon().equals("Y")) {
                        dynamicArrayLists.get(8).setVisible(true);
                        dynamicArrayLists.get(8).setEnable(true);

                    } else {
                        dynamicArrayLists.get(8).setVisible(false);
                        dynamicArrayLists.get(8).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(8).setVisible(false);
                    dynamicArrayLists.get(8).setEnable(false);

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("9").equals("Y")) {

                    if (cusData.getEnableInsight().equals("Y")) {
                        dynamicArrayLists.get(9).setVisible(true);
                        dynamicArrayLists.get(9).setEnable(true);

                    } else {
                        dynamicArrayLists.get(9).setVisible(false);
                        dynamicArrayLists.get(9).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(9).setVisible(false);
                    dynamicArrayLists.get(9).setEnable(false);

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("12").equals("Y")) {

                    if (cusData.getIs_BottleReturn().equals("Y")) {
                        dynamicArrayLists.get(12).setVisible(true);
                        dynamicArrayLists.get(12).setEnable(true);

                    } else {
                        dynamicArrayLists.get(12).setVisible(false);
                        dynamicArrayLists.get(12).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(12).setVisible(false);
                    dynamicArrayLists.get(12).setEnable(false);

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {

                    if (cusData.getRcs_EnableAsset().equals("Y")) {
                        dynamicArrayLists.get(13).setVisible(true);
                        dynamicArrayLists.get(13).setEnable(true);

                    } else {
                        dynamicArrayLists.get(13).setVisible(false);
                        dynamicArrayLists.get(13).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(13).setVisible(false);
                    dynamicArrayLists.get(13).setEnable(false);

                }
                //cvArCollection.setAlpha(1.f);


                //   cvInventory.setAlpha(1.f);

                //cvAdvancePayment.setAlpha(1.f);


                //cvArCollection.setEnabled(true);


//                cvInventory.setEnabled(true);

                //cvAdvancePayment.setEnabled(true);
                if (custype.equals("CS")) {
                    dynamicArrayLists.get(2).setVisible(false);
                    dynamicArrayLists.get(3).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(3).setEnable(false);


                } else {
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                        if (cusData.getIsAR().equals("Y")) {
                            dynamicArrayLists.get(2).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(true);

                        } else {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);


                        }
                    } else {
                        dynamicArrayLists.get(2).setVisible(false);
                        dynamicArrayLists.get(2).setEnable(false);

                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {


                        if (cusData.getIsAdvPayment().equals("Y")) {
                            dynamicArrayLists.get(3).setVisible(true);
                            dynamicArrayLists.get(3).setEnable(true);

                        } else {
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);

                        }
                    } else {
                        dynamicArrayLists.get(3).setVisible(false);
                        dynamicArrayLists.get(3).setEnable(false);

                    }

                }


                if (cusData.getCustCategoryType().equals("NC")) {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);

                } else {
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                        if (cusData.getIsSalesOrder().equals("Y")) {
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(1).setEnable(true);

                        } else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

                        }
                    } else {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);

                    }

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {


                    if (cusData.getRcs_EnableAsset().equals("Y")) {
                        dynamicArrayLists.get(13).setVisible(true);
                        dynamicArrayLists.get(13).setEnable(true);

                    } else {
                        dynamicArrayLists.get(13).setVisible(false);
                        dynamicArrayLists.get(13).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(13).setVisible(false);
                    dynamicArrayLists.get(13).setEnable(false);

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
                dynamicArrayLists.get(0).setDone(true);
                //   ivCheckedSales.setVisibility(View.VISIBLE);
            } else {
                dynamicArrayLists.get(0).setDone(false);
//                ivCheckedSales.setVisibility(View.GONE);
            }
            float arCount = ARCollectionHeaderTableAdapter.getARCount(transaction_id);
            if (arCount > 0) {
                dynamicArrayLists.get(2).setDone(true);
//                ivCheckedAR.setVisibility(View.VISIBLE);
            } else {
                dynamicArrayLists.get(2).setDone(false);
//                ivCheckedAR.setVisibility(View.GONE);
            }
            float OrderCount = NewCollectionHeaderTableAdapter.getCollectionCountCusOptn(transaction_id);
            if (OrderCount > 0) {
                dynamicArrayLists.get(1).setDone(true);
//                ivCheckedOrder.setVisibility(View.VISIBLE);
            } else {
                dynamicArrayLists.get(1).setDone(false);
//                ivCheckedOrder.setVisibility(View.GONE);
            }
            float advPaymentCount = AdvancePaymentHeaderTableAdapter.getDoneCount(transaction_id);
            if (advPaymentCount > 0) {
                dynamicArrayLists.get(3).setDone(true);
//                ivCheckAdvancePayment.setVisibility(View.VISIBLE);
            } else {
                dynamicArrayLists.get(3).setDone(false);
//                ivCheckAdvancePayment.setVisibility(View.GONE);
            }
            float serviceJobCount = ServiceJobHeaderNewTableAdapter.getInvoiceCount(transaction_id);
            float serviceReqCount = ServiceRequestHeaderTableAdapter.getInvoiceCount(transaction_id);
            float assetCount = CustomerCoolerUpdateTableAdapter.getInvoiceCount(transaction_id);
            if (serviceJobCount > 0 || serviceReqCount > 0 || assetCount > 0) {
                dynamicArrayLists.get(7).setDone(true);
            } else {
                dynamicArrayLists.get(7).setDone(false);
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
            dynamicHomeAdaptor.updateList(filterByVisibility());

            rl_start_Text.setVisibility(View.VISIBLE);
            tv_start_Text.setText(getResources().getString(R.string.visit_started_at)   +" "+StartTime);
            setTimer();
        }
        else {


//            cvStart.setEnabled(true);
//            cvStart.setAlpha(1.f);
//            cvExit.setEnabled(false);
//            cvExit.setAlpha(0.5f);
            cvStart.setVisibility(View.VISIBLE);
            cvExit.setVisibility(View.GONE);
            rl_start_Text.setVisibility(View.GONE);


            //////////////////////////////////////
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                if (cusData.getIsSalesOrder().equals("Y")) {
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(1).setEnable(false);

                } else {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);


                }
            } else {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("10").equals("Y")) {

                dynamicArrayLists.get(10).setVisible(true);
                dynamicArrayLists.get(10).setEnable(true);
            } else {
                dynamicArrayLists.get(10).setVisible(true);
                dynamicArrayLists.get(10).setEnable(true);
            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("11").equals("Y")) {


                dynamicArrayLists.get(11).setVisible(true);
                dynamicArrayLists.get(11).setEnable(true);
            } else {
                dynamicArrayLists.get(11).setVisible(false);
                dynamicArrayLists.get(11).setEnable(false);
            }

//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);
//                cvKPI.setEnabled(true);
//                cvKPI.setAlpha(1.f);
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                if (cusData.getIsSalesOrder().equals("Y")) {
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setAlpha(1.f);
//                    cvOrderRequest.setEnabled(true);
                } else {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setAlpha(0.5f);
//                    cvOrderRequest.setEnabled(false);
                }
            } else {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
            }

            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {
                if (cusData.getIsSalesJob().equals("Y")) {

                    if(LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                        dynamicArrayLists.get(0).setVisible(true);
                        dynamicArrayLists.get(0).setEnable(false);
                    }
                    else {
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(0).setEnable(false);
                    }


                } else {
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(0).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(0).setVisible(false);
                dynamicArrayLists.get(0).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")) {

                if (cusData.getIsMerchandising().equals("Y")) {
                    dynamicArrayLists.get(4).setVisible(true);
                    dynamicArrayLists.get(4).setEnable(false);

                } else {
                    dynamicArrayLists.get(4).setVisible(false);
                    dynamicArrayLists.get(4).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(4).setVisible(false);
                dynamicArrayLists.get(4).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y")) {

                if (cusData.getIsActivityManagement().equals("Y")) {
                    dynamicArrayLists.get(5).setVisible(true);
                    dynamicArrayLists.get(5).setEnable(false);

                } else {
                    dynamicArrayLists.get(5).setVisible(false);
                    dynamicArrayLists.get(5).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(5).setVisible(false);
                dynamicArrayLists.get(5).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y")) {

                if (cusData.getIsCustomerService().equals("Y")) {
                    dynamicArrayLists.get(6).setVisible(true);
                    dynamicArrayLists.get(6).setEnable(false);

                } else {
                    dynamicArrayLists.get(6).setVisible(false);
                    dynamicArrayLists.get(6).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("7").equals("Y")) {

                if (cusData.getIsFS().equals("Y")) {
                    dynamicArrayLists.get(7).setVisible(true);
                    dynamicArrayLists.get(7).setEnable(false);

                } else {
                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(7).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("8").equals("Y")) {

                if (cusData.getIs_coupon().equals("Y")) {
                    dynamicArrayLists.get(8).setVisible(true);
                    dynamicArrayLists.get(8).setEnable(false);

                } else {
                    dynamicArrayLists.get(8).setVisible(false);
                    dynamicArrayLists.get(8).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("9").equals("Y")) {

                if (cusData.getEnableInsight().equals("Y")) {
                    dynamicArrayLists.get(9).setVisible(true);
                    dynamicArrayLists.get(9).setEnable(true);

                } else {
                    dynamicArrayLists.get(9).setVisible(false);
                    dynamicArrayLists.get(9).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(9).setVisible(false);
                dynamicArrayLists.get(9).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("12").equals("Y")) {

                if (cusData.getIs_BottleReturn().equals("Y")) {
                    dynamicArrayLists.get(12).setVisible(true);
                    dynamicArrayLists.get(12).setEnable(false);

                } else {
                    dynamicArrayLists.get(12).setVisible(false);
                    dynamicArrayLists.get(12).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(12).setVisible(false);
                dynamicArrayLists.get(12).setEnable(false);

            }
            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {

                if (cusData.getRcs_EnableAsset().equals("Y")) {
                    dynamicArrayLists.get(13).setVisible(true);
                    dynamicArrayLists.get(13).setEnable(false);

                } else {
                    dynamicArrayLists.get(13).setVisible(false);
                    dynamicArrayLists.get(13).setEnable(false);

                }
            } else {
                dynamicArrayLists.get(13).setVisible(false);
                dynamicArrayLists.get(13).setEnable(false);

            }

            if (custype.equals("CS")) {
                dynamicArrayLists.get(2).setVisible(false);
                dynamicArrayLists.get(3).setVisible(false);
                dynamicArrayLists.get(2).setEnable(false);
                dynamicArrayLists.get(3).setEnable(false);


            } else {
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                    if (cusData.getIsAR().equals("Y")) {
                        dynamicArrayLists.get(2).setVisible(true);
                        dynamicArrayLists.get(2).setEnable(false);

                    } else {
                        dynamicArrayLists.get(2).setVisible(false);
                        dynamicArrayLists.get(2).setEnable(false);


                    }
                } else {
                    dynamicArrayLists.get(2).setVisible(false);
                    dynamicArrayLists.get(2).setEnable(false);

                }
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {


                    if (cusData.getIsAdvPayment().equals("Y")) {
                        dynamicArrayLists.get(3).setVisible(true);
                        dynamicArrayLists.get(3).setEnable(false);

                    } else {
                        dynamicArrayLists.get(3).setVisible(false);
                        dynamicArrayLists.get(3).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(3).setVisible(false);
                    dynamicArrayLists.get(3).setEnable(false);
                }

            }


            if (cusData.getCustCategoryType().equals("NC")) {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);

            } else {
                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                    if (cusData.getIsSalesOrder().equals("Y")) {
                        dynamicArrayLists.get(1).setVisible(true);
                        dynamicArrayLists.get(1).setEnable(false);


                    } else {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);

                    }
                } else {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);
                }

            }
            dynamicHomeAdaptor.updateList(filterByVisibility());
            ///////////////////////////////////////
        }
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
            IsScheduled = getIntent().getStringExtra("IsScheduled");
            Visit_seqNo = getIntent().getStringExtra("Visit_seqNo");
            Cus_type = getIntent().getStringExtra("Cus_type");
            LocDistance = getIntent().getStringExtra("LocDistance");
            Cus_GeoCode = getIntent().getStringExtra("Cus_GeoCode");
            Cus_Address = getIntent().getStringExtra("Cus_Address");
            CusAddressArabic = getIntent().getStringExtra("CusAddressArabic");
            CusDelNoteInvType = getIntent().getStringExtra("CusDelNoteInvType");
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
        IsScheduled = getIntent().getStringExtra("IsScheduled");
        Cus_type = getIntent().getStringExtra("Cus_type");
        Visit_seqNo = getIntent().getStringExtra("Visit_seqNo");
        LocDistance = getIntent().getStringExtra("LocDistance");
        Cus_GeoCode = getIntent().getStringExtra("Cus_GeoCode");
        Cus_Address = getIntent().getStringExtra("Cus_Address");
        CusAddressArabic = getIntent().getStringExtra("CusAddressArabic");
        CusDelNoteInvType = getIntent().getStringExtra("CusDelNoteInvType");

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
        outState.putString("IsScheduled", IsScheduled);
        outState.putString("Cus_type", Cus_type);
        outState.putString("Visit_seqNo", Visit_seqNo);
        outState.putString("LocDistance", LocDistance);
        outState.putString("Cus_GeoCode", Cus_GeoCode);
        outState.putString("Cus_Address", Cus_Address);
        outState.putString("CusAddressArabic", CusAddressArabic);
        outState.putString("CusDelNoteInvType", CusDelNoteInvType);
    }

    private void cast() {
        progressBar=new ProgressBar(this);
        albView = findViewById(R.id.abl_customer_selection);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        ivmenu = albView.findViewById(R.id.iv_menu);
        ivcalender = albView.findViewById(R.id.iv_calender);
        rl_on_call_layout = albView.findViewById(R.id.rl_on_call_layout);
        sw_on_call = albView.findViewById(R.id.sw_on_call);
        tv_title = albView.findViewById(R.id.tv_activity_title);
        tvCustomerCode = findViewById(R.id.tvCustomerCode);
        tvCustomerName = findViewById(R.id.tvCustomerName);
        tag_credit = findViewById(R.id.tag_credit);
        tag_planned = findViewById(R.id.tag_planned);
        tag_seq = findViewById(R.id.tag_seq);
        tag_distance = findViewById(R.id.tag_distance);
        ll_customer_survey = findViewById(R.id.ll_customer_survey);
        ll_assigned_survey = findViewById(R.id.ll_assigned_survey_task_completed);
        ll_categoryoos = findViewById(R.id.ll_category_oos);
        ll_dispatched_order_delivery = findViewById(R.id.ll_dispatched_order_home);
        ll_order_quotation = findViewById(R.id.ll_order_quotation_customers);
        ll_Return_schedule = findViewById(R.id.rl_schedule_return_design);
        ll_asset_details = findViewById(R.id.rl_asset_return);
        ll_previous_service_history = findViewById(R.id.rl_previous_service_history);
        ll_documentexpires_mustsell = findViewById(R.id.ll_documentexpires_mustsell);
        category_oos = findViewById(R.id.category_oos_layout);
        ll_promotions_salesforecast = findViewById(R.id.ll_promotions_salesforecast);
        ll_scheduled_service_job = findViewById(R.id.rl_scheduled_sj);
        dispatched_order = findViewById(R.id.dispatched_order_home_layout);
         pending_delivery = findViewById(R.id.pending_delivery_order_widget);
         order_quotation = findViewById(R.id.order_quotation_customer_detail);
         return_schedule = findViewById(R.id.schedule_return);
         asset_installed = findViewById(R.id.asset_installed);
         asset_requests = findViewById(R.id.asset_request);
         return_pendings = findViewById(R.id.returns_pending);
         outstanding = findViewById(R.id.outstanding_customer_detail);
        ll_outstanding_customers = findViewById(R.id.ll_outstanding_customers);
        View dispatched_order = findViewById(R.id.dispatched_order_home_layout);
        View pending_delivery = findViewById(R.id.pending_delivery_order_widget);
        View order_quotation = findViewById(R.id.order_quotation_customer_detail);
        View return_schedule = findViewById(R.id.schedule_return);
        View asset_installed = findViewById(R.id.asset_installed);
        View asset_requests = findViewById(R.id.asset_request);
        View return_pendings = findViewById(R.id.returns_pending);
        outstanding = findViewById(R.id.outstanding_customer_detail);
        mustsell = findViewById(R.id.mustsell_cus_detail);
         previous_service_history = findViewById(R.id.prev_service_his);
        sales_forcast = findViewById(R.id.sales_forcasting_customer_detail);
        tasks_completed_widget = findViewById(R.id.task_completed_widget);
        surveyLists = findViewById(R.id.customer_survey_layout);
        AssignedSurvey = findViewById(R.id.assigned_survey_widget);
        active_promotions = findViewById(R.id.active_promotions);
        rl_performance_chart= findViewById(R.id.rl_performance_chart);

        //Document Expiry
        docExpires = findViewById(R.id.document_expires);
        tvExpiryDays = docExpires.findViewById(R.id.tv_days);
        rlDocExpiry = docExpires.findViewById(R.id.rl_document_expires);

        //manifest
        ll_manifest_customers = findViewById(R.id.ll_manifest_customers);
        manifest = findViewById(R.id.manifest_customer_detail);
        tv_total_orders = manifest.findViewById(R.id.tv_total_orders);
        tv_delivered = manifest.findViewById(R.id.tv_delivered);
        tv_not_delivered = manifest.findViewById(R.id.tv_not_delivered);
        tv_progress_percent = manifest.findViewById(R.id.tv_progress_percent);
        manifestProgress = manifest.findViewById(R.id.circularProgressIndicatorManifest);
        scheduled_service_job = findViewById(R.id.scheduled_sj);

        //category oos
        layoutBars = category_oos.findViewById(R.id.layoutBars);
        layoutLabels = category_oos.findViewById(R.id.layoutLabels);
        yAxisLayout = category_oos.findViewById(R.id.yAxisLayout);
        //dispatched order
        dispatched_order_count = dispatched_order.findViewById(R.id.tv_dispatched_order_count);
        //pending delivery
        pending_delivery_count = pending_delivery.findViewById(R.id.tv_pending_order_delivery_count);
        //order quotation
        order_quotation_count = order_quotation.findViewById(R.id.tv_quotation_ratio);
        order_quotation_amount = order_quotation.findViewById(R.id.tv_salesorder_amount);
        //collection
        ll_collection = findViewById(R.id.rl_collection);
        collection = findViewById(R.id.ar_collection);
        collection_tot_amount = collection.findViewById(R.id.tvAmount);
        collection_today_amount = collection.findViewById(R.id.tvCollAmount);
        collection_tot_amountcurr = collection.findViewById(R.id.tvcurrency);
        collection_today_amountcurre = collection.findViewById(R.id.tvcurrency2);
        collection_info = collection.findViewById(R.id.tvInfo);
        btnViewInvoices = collection.findViewById(R.id.btnViewInvoices);


        //Schedulereturn counts
        total_schedule_return = return_schedule.findViewById(R.id.tv_total_scheduled);
        return_taken = return_schedule.findViewById(R.id.tv_return_taken);
        pending_returns = return_schedule.findViewById(R.id.tv_pending_returns);

        //Asset Installed
        asset_installed_count = asset_installed.findViewById(R.id.tv_count);
        asset_installed_service_count = asset_installed.findViewById(R.id.tv_subtitle);

        //Asset Request
        asset_request_count = asset_requests.findViewById(R.id.tv_count);
        asset_request_deliver_count = asset_requests.findViewById(R.id.tv_subtitle);
        //return_pending
        return_pending_count = return_pendings.findViewById(R.id.tv_count);

        //previous service history
        rv_previous_his = previous_service_history.findViewById(R.id.rv_history);
        rv_servicejob = scheduled_service_job.findViewById(R.id.rvServiceJobs);


        //oustanding
        tv_outstanding_status = outstanding.findViewById(R.id.tv_status);
        tv_outstanding_amount = outstanding.findViewById(R.id.tv_amount);
        tv_outstanding_credit_limit = outstanding.findViewById(R.id.tv_credit_limit);
        tv_outstanding_remaining = outstanding.findViewById(R.id.tv_remaining);
        tv_outstanding_payment_term_days = outstanding.findViewById(R.id.tv_payment_term_days);
        tv_outstanding_no_of_invoices = outstanding.findViewById(R.id.tv_no_of_invoices);
        tv_outstanding_avg_basket = outstanding.findViewById(R.id.tv_average_basket);
        tv_outstanding_coverage = outstanding.findViewById(R.id.tv_coverage);
        tv_utilized_percentage = outstanding.findViewById(R.id.tv_utilized_percentage);
        ivCoverageIcon = outstanding.findViewById(R.id.iv_coverage_icon);
        llCoverageInfoIcon = outstanding.findViewById(R.id.layout_coverage);
        llAverageBasketInfoIcon = outstanding.findViewById(R.id.layout_average_basket);
        pB_outstanding = outstanding.findViewById(R.id.progressbar_utl);

        //must-sell
        tvMustsellCount = mustsell.findViewById(R.id.tv_must_sell_count);
        tvMustsellHighMargin = mustsell.findViewById(R.id.tv_must_sell_sub);
        rl_must_sell_header = mustsell.findViewById(R.id.rl_must_sell_header);

        //forcasted sales
        tvForecastedSalesCount = sales_forcast.findViewById(R.id.tv_forecasted_sales_count);
        tvForecastedPromotionsCount = sales_forcast.findViewById(R.id.tv_promotions_sub);

        //task completed
        tv_tasks_completed_progress_text = tasks_completed_widget.findViewById(R.id.tv_tasks_completed_progress_text);
        progressBar_tasks_completed = tasks_completed_widget.findViewById(R.id.pb_tasks_progress);
        cv_task_completed = findViewById(R.id.cv_tasks_completed);

        //survey
        rv_SurveyList = surveyLists.findViewById(R.id.rvSurveys);
        tv_SurveyScheduled = surveyLists.findViewById(R.id.tv_scheduled);

        //Assigned Survey
        tv_AssignedSurvey = AssignedSurvey.findViewById(R.id.tv_assigned_survey_progress_text);
        tv_survey_progresstext = AssignedSurvey.findViewById(R.id.tv_progress_percent);
        cpAssignedSurveyProgressBar = AssignedSurvey.findViewById(R.id.circularProgressIndicatorAssignedSurvey);
        cv_assigned_survey = AssignedSurvey.findViewById(R.id.cv_assigned_survey);


        //promotions
        tvPromotionsActive = active_promotions.findViewById(R.id.tv_promotions_active);
        tvPromotionsExpiry = active_promotions.findViewById(R.id.tv_promotions_expiry);

        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        client = LocationServices.getFusedLocationProviderClient(this);
        if (logFile == null)
            logFile = new LogFile(this);


        View customerActions = findViewById(R.id.action_customers_details);
        rv_dynamic = customerActions.findViewById(R.id.rvActions);

        customer_performance = findViewById(R.id.customer_performance);
        lineChart = customer_performance.findViewById(R.id.lineChart);
        tvPerformanceStatus = customer_performance.findViewById(R.id.tvPerformanceStatus);

        //upsell
        rl_upsell = findViewById(R.id.rl_upsell);
        upsell_layout = findViewById(R.id.upsell_layout);
        rvUpsell = upsell_layout.findViewById(R.id.rvUpsell);

        //customer
        customerView = findViewById(R.id.last_visit_customer_widget);
        cvStart = customerView.findViewById(R.id.rl_start_visit);
        cvExit = customerView.findViewById(R.id.rl_End_visit);
        tv_start_Text = customerView.findViewById(R.id.tv_start_Text);
        tv_start_Text_Timer = customerView.findViewById(R.id.tv_start_Text_Timer);
        tv_last_visit_date = customerView.findViewById(R.id.tv_last_visit_date);
        tv_last_visit_label = customerView.findViewById(R.id.tv_last_visit_label);
        tv_sales_value = customerView.findViewById(R.id.tv_sales_value);
        rl_navigate = customerView.findViewById(R.id.rl_navigate);;
        rl_start_Text = customerView.findViewById(R.id.rl_start_Text);
        tag_DelInvType = findViewById(R.id.tag_DelnoteInvtype);
        customerSwipeRefresh = findViewById(R.id.sr_refresh_layout);

    }

    @TargetApi(Build.VERSION_CODES.N)
    private void updateCircularProgress(int current, int total,TextView tvCount, TextView tvProgressPercent,CircularProgressIndicator progressIndicator) {
        if (total <= 0) {
            progressIndicator.setProgress(0);
            tvCount.setText("0 of 0");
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
            double animatedPercent = animatedValue / 10.0;
            tvProgressPercent.setText(String.format(Locale.getDefault(), "%.1f%%", animatedPercent));
        });
        animator.start();

        // Update count text
        tvCount.setText(current + " of " + total);
    }


    private void buildExactChart(List<String> names, List<Integer> values) {


        layoutBars.removeAllViews();
        layoutLabels.removeAllViews();
        yAxisLayout.removeAllViews();

        int max = Collections.max(values);
        if (max == 0) max = 1;

        for (int i = max; i >= 0; i--) {

            TextView tv = new TextView(this);
            LinearLayout.LayoutParams params =
                    new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            0, 1f);   // equal spacing
            tv.setLayoutParams(params);

            tv.setText(String.valueOf(i));
            tv.setTextColor(Color.parseColor("#777777"));
            tv.setTextSize(10);
            tv.setGravity(Gravity.CENTER);

            yAxisLayout.addView(tv);
        }

        for (int i = 0; i < values.size(); i++) {

            int barHeight = (int) (140f * values.get(i) / max);

            // BAR
            View bar = new View(this);
            LinearLayout.LayoutParams barParams =
                    new LinearLayout.LayoutParams(120, dp(barHeight));
            barParams.setMargins(30, 0, 30, 0);
            bar.setLayoutParams(barParams);
            bar.setBackgroundResource(R.drawable.bar_rounded);
            layoutBars.addView(bar);

            // LABEL
            TextView tv = new TextView(this);
            LinearLayout.LayoutParams labelParams =
                    new LinearLayout.LayoutParams(120, LinearLayout.LayoutParams.WRAP_CONTENT);
            labelParams.setMargins(30, 8, 30, 0);
            tv.setLayoutParams(labelParams);

            tv.setText(names.get(i));
            tv.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            tv.setTextColor(Color.BLACK);
            tv.setTextSize(10);

            layoutLabels.addView(tv);

        }
    }

    private int dp(float dp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, dp,
                getResources().getDisplayMetrics()
        );
    }
    private void getPendingDeliverycount() {
        progressBar.setCancelable(false);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + OrderCountPHP)
                    .setKeys(OrderCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setTag(OrderCountTag)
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

    @Override
    public void OnClick(String id) {
        switch (id) {
            case "-1":{
                isExpanded = true;
                dynamicHomeAdaptor.updateList(filterByVisibility());
            }
            break;
            case "1": {

                int cusId = CusMapHeaderTableAdapter.IsItemExits(customer_id);
                if (cusId == 0 && !(LoginSharedPref.getRouteType().equals("DL"))) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    SuggestedSalesReqTableAdapter.deleteSuggestedSalesReqItems();
                    if (transaction_id.equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        Intent intent = new Intent(CustomerDetailNewActivity.this, SalesJobHomeActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                    }
                }
            }
            break;
            case "2": {

                int cusId = CusMapHeaderTableAdapter.IsItemExits(customer_id);
                if (cusId == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    SuggestedOrderReqTableAdapter.deleteSuggestedOrderReqItems();
                    if (transaction_id.equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        Intent intent = new Intent(CustomerDetailNewActivity.this, CollectionActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                    }
                }
            }
            break;
            case "3": {

//                if (transaction_id.equals("0")) {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
//                            "", "start", null);
//                } else {
//                    Intent intent = new Intent(CustomerDetailNewActivity.this, ArCollectionHomeActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    startActivity(intent);
//                }
                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, ArCollectionDashboardActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            }
            break;
            case "4": {

                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, AdvancePaymentHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }
            }
            break;
            case "5": {

                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, MerchandisingHomeDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "customerOperation");
                    intent.putExtra("pageName", LoginSharedPref.getMerchTransName());

                    startActivity(intent);
                }
            }
            break;
            case "6": {

                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, ActivityManagementActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "customerOperation");
                    intent.putExtra("pageName", LoginSharedPref.getMerchTransName());

                    startActivity(intent);
                }
            }
            break;
            case "7": {

                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, CustomerServiceActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "customerOperation");
                    intent.putExtra("pageName", LoginSharedPref.getMerchTransName());
                    intent.putExtra("CusVisit","CusOp");

                    startActivity(intent);
                }
            }
            break;
            case "8": {
                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, FieldServiceDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "customerOperation");
                    intent.putExtra("customer_code", customer_code);
                    intent.putExtra("customer_name", customer_name);
                    intent.putExtra("transaction_count", transaction_count);
                    intent.putExtra("customer_arabic", customer_arabic);
                    startActivity(intent);
                }
            }
            break;
            case "9": {
                Intent intent = new Intent(CustomerDetailNewActivity.this, CustomerCouponHomeActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            }
            break;
            case "10": {
//                Intent intent = new Intent(CustomerDetailNewActivity.this, KPICusOpActivity.class);
                Intent intent = new Intent(CustomerDetailNewActivity.this, KPICusOpActivityNew.class);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);

            }
            break;
            case "11": {
                if (transaction_id.equals("0")) {
                    String  RouteType= LoginSharedPref.getRouteType();
                    String isFreqBoughtEnabled = CustomerTableAdapter.getEnableCustomerFrequentlyBoughtItems(customer_id);
                    if (("Y").equals(isFreqBoughtEnabled)) {
                        if ("OR".equalsIgnoreCase(RouteType) || "OA".equalsIgnoreCase(RouteType) || "DL".equalsIgnoreCase(RouteType)) {
                            CustomerFrequentlyBoughtItemsOrder("CustomerStart");
                        } else {
                            CustomerFrequentlyBoughtItems("CustomerStart");
                        }
                    }
                }
                Intent intent = new Intent(CustomerDetailNewActivity.this, NewCustomerProfileActivity.class);
//                Intent intent = new Intent(CustomerDetailNewActivity.this, CustomerProfileActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            }
            break;
            case "12": {
                if (LoginSharedPref.getRouteType().equals("SL")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("frompage", "insideCustomer");
                    startActivity(intent);
                } else if (LoginSharedPref.getRouteType().equals("OR")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("frompage", "insideCustomer");
                    startActivity(intent);
                } else if (LoginSharedPref.getRouteType().equals("OA")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("frompage", "insideCustomer");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                } else if (LoginSharedPref.getRouteType().equals("AR")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("frompage", "insideCustomer");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                } else if (LoginSharedPref.getRouteType().equals("MER")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("frompage", "insideCustomer");
                    startActivity(intent);
                } else if (LoginSharedPref.getRouteType().equals("FS")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("frompage", "insideCustomer");
                    startActivity(intent);
                } else if (LoginSharedPref.getRouteType().equals("DL")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("frompage", "insideCustomer");
                    startActivity(intent);
                }
                else if (LoginSharedPref.getRouteType().equals("OD")) {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, KPIsNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("frompage", "insideCustomer");
                    startActivity(intent);
                }
            }
            break;
            case "13": {

                Intent intent = new Intent(CustomerDetailNewActivity.this, ReturnEmptyBottleListActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            }
            break;
            case "14": {
                if (transaction_id.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerDetailNewActivity.this, AssetDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "customerOperation");
                    intent.putExtra("customer_code", customer_code);
                    intent.putExtra("customer_name", customer_name);
                    intent.putExtra("transaction_count", transaction_count);
                    intent.putExtra("customer_arabic", customer_arabic);
                    startActivity(intent);
                }
            }
            break;
            default:
                break;
        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("exit")) {
            finish();
        } else if (String.valueOf(tag).equals("CusExpiry")){
            if (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")){

            }
            else{//If condition Added by Arya 30Ap24
                getCusExpiry();
            }
        }else if (String.valueOf(tag).equals("CusStart")){
            CustomerStart();
        }else if (String.valueOf(tag).equals("CreditLimitExceed")){
            CustomerStartCreditLimitExceed();
        }else if (String.valueOf(tag).equals("CusExit")){
            if (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")){
            }
            else{//If condition Added by Arya 30Ap24
                CustomerExit();}
        }
        else if (String.valueOf(tag).contains("CusStartEnd"))
        {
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
                            compareGeoCodesForVerification();
//                            manualStart();
                        } else {
                            //manualStart();
                            compareGeoCodesForVerification();
                        }
                        break;
                }
            }
        } else if (String.valueOf(tag).contains("geocode")) {
            compareGeoCodesForVerification();
        } else if (String.valueOf(tag).contains("BarCodeStart") || String.valueOf(tag).contains("BarCode"))
        {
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
        }
        else if (String.valueOf(tag).contains("manualDownload")) {
            for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
                PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                ManualDownload manual = new ManualDownload(CustomerDetailNewActivity.this, String.valueOf(supplementaryValues), CustomerDetailNewActivity.activity);
                manual.checkThenInsertMasterPHPTagsToDB();


            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                if (String.valueOf(supplementaryValues).contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerDetailNewActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(false)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerDetailNewActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", customer_id);
                                        bundle.putString("customer_name", customer_name);
                                        bundle.putString("customer_code", customer_code);
                                        bundle.putString("customer_arabic", customer_arabic);
                                        bundle.putString("transaction_count", transaction_count);
                                        bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                        bundle.putString("currseq", String.valueOf(customersequence));
                                        bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                        bundle.putString("Type", "JP");
                                        bundle.putString("transaction_id", transaction_id);
                                        manualStartFragment.setArguments(bundle);
                                        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                    }
                                }
                                else
                                {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            startPopUp();
                                            break;
                                        }
                                    case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            callBarcodeForStartCustomer();
                                            break;
                                        }
                                    case "G":
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                compareGeoCodesForVerification();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            compareGeoCodesForVerification();
                                            break;
                                        }
                                }
                                //  startPopUp();
                            }
                        }
                    }
                } else {
                    CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                            "", "exit", null);
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                    //   rl_on_call_layout.setVisibility(View.VISIBLE);
                }
            }
        }else if (String.valueOf(tag).equals("logfile")) {
            if (NewIspage.contains("customerStart")) {
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerDetailNewActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(false)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerDetailNewActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                if (customersequence <= (lastvisitseq + 1)) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                } else {
                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("customer_name", customer_name);
                                    bundle.putString("customer_code", customer_code);
                                    bundle.putString("customer_arabic", customer_arabic);
                                    bundle.putString("transaction_count", transaction_count);
                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                    bundle.putString("currseq", String.valueOf(customersequence));
                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                    bundle.putString("Type", "JP");
                                    bundle.putString("transaction_id", transaction_id);
                                    manualStartFragment.setArguments(bundle);
                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                }
                            }
                            else
                            {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            }
                        } else {
                            switch (cusStartType) {
                                case "M":
//                                            startPopUp();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            startPopUp();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        startPopUp();
                                        break;
                                    }
                                case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            callBarcodeForStartCustomer();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        callBarcodeForStartCustomer();
                                        break;
                                    }
                                case "G":
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            compareGeoCodesForVerification();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        compareGeoCodesForVerification();
                                        break;
                                    }
                            }
                            //  startPopUp();
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                                "", "exit", null);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                        finish();
                        //    rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            }
        }else if (String.valueOf(tag).equals("proceedWithBackAction")) {
            proceedWithBackAction();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).contains("geocode")) {
            normalStart();
        } else if (String.valueOf(tag).contains("BarCodeStart") || String.valueOf(tag).contains("BarCode")) {
            if (cust_enforce_cust_selection.equals("Y")) {
                if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                    sendOverrideApproval(customer_id,"B","","");
                }else {
                    OverRideNewFragment override = new OverRideNewFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("customer_code", customer_code);
                    bundle.putString("customer_name", customer_name);
                    bundle.putString("transaction_count", transaction_count);
                    bundle.putString("start_type", "B");
                    override.setArguments(bundle);
                    override.show(getSupportFragmentManager(), "ManualStart");
                }
            } else {
                manualStart();
            }
        }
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
                .isCancelable(false)
                .show();
    }
    private void CustomerFrequentlyBoughtItems(String isPage) {
        NewIspage = isPage;
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + FrequentlyBoughtItemsPHP)
                    .setListener(this)
                    .setKeys(FrequentlyBoughtItemsRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),customer_id
                    })
                    .setTag(FrequentlyBoughtItemsTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
        else
        {
            masterdatanotification(isPage);
        }

    }

    private void CustomerFrequentlyBoughtItemsOrder(String isPage) {
        NewIspage = isPage;
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + FrequentlyBoughtItemsOrderPHP)
                    .setListener(this)
                    .setKeys(FrequentlyBoughtItemsOrderRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),customer_id
                    })
                    .setTag(FrequentlyBoughtItemsOrderTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        }
        else
        {
            masterdatanotification(isPage);
        }

    }
    private void masterdatanotification(String isPage) {
        NewIspage = isPage;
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
        } else {
            if (isPage.contains("customerStart")) {
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0")) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerDetailNewActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(false)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerDetailNewActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0")) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                if (customersequence <= (lastvisitseq + 1)) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                } else {
                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("customer_name", customer_name);
                                    bundle.putString("customer_code", customer_code);
                                    bundle.putString("customer_arabic", customer_arabic);
                                    bundle.putString("transaction_count", transaction_count);
                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                    bundle.putString("currseq", String.valueOf(customersequence));
                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                    bundle.putString("Type", "JP");
                                    bundle.putString("transaction_id", transaction_id);
                                    manualStartFragment.setArguments(bundle);
                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                }
                            }
                            else
                            {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            }
                        } else {
                            switch (cusStartType) {
                                case "M":
//                                            startPopUp();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            startPopUp();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        startPopUp();
                                        break;
                                    }
                                case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            callBarcodeForStartCustomer();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        callBarcodeForStartCustomer();
                                        break;
                                    }
                                case "G":
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            compareGeoCodesForVerification();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        compareGeoCodesForVerification();
                                        break;
                                    }
                            }
                            //  startPopUp();
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                                "", "exit", null);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                        finish();
                        //  rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            }
        }
    }
    private void updateMasterdatanotification(String mdnId, String isPage) {
        NewIspage = isPage;
        manualandUpdateFlag = "Y";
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
                    if (transaction_id.equals("0")) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerDetailNewActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(false)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerDetailNewActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0")) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                if (customersequence <= (lastvisitseq + 1)) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                } else {
                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("customer_name", customer_name);
                                    bundle.putString("customer_code", customer_code);
                                    bundle.putString("customer_arabic", customer_arabic);
                                    bundle.putString("transaction_count", transaction_count);
                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                    bundle.putString("currseq", String.valueOf(customersequence));
                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                    bundle.putString("Type", "JP");
                                    bundle.putString("transaction_id", transaction_id);
                                    manualStartFragment.setArguments(bundle);
                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                }
                            }
                            else
                            {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            }
                        } else {
                            switch (cusStartType) {
                                case "M":
//                                            startPopUp();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            startPopUp();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        startPopUp();
                                        break;
                                    }
                                case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            callBarcodeForStartCustomer();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        callBarcodeForStartCustomer();
                                        break;
                                    }
                                case "G":
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            compareGeoCodesForVerification();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        compareGeoCodesForVerification();
                                        break;
                                    }
                            }
                            //  startPopUp();
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                                "", "exit", null);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                        finish();
                        //    rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            }
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == FrequentlyBoughtItemsTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(FrequentlyBoughtItemsTag);
                    logFile.generateKeyValueLog("Response", response);
                }
                FrequentlyBoughtItemsTableAdapter.deleteData();
                masterdatanotification(NewIspage);
            } else {

                try {

                    String value =CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    try {
                        if(value.equals("Y")) {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            FrequentlyBoughtItemsTableAdapter.insertData(String.valueOf(resultArray));
                        }else {
                            FrequentlyBoughtItemsTableAdapter.deleteData();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    masterdatanotification(NewIspage);
                }
                catch (Exception ex)
                {
                    logFile.generateHeadLineLog(ex.getLocalizedMessage());
                }
            }
        }
        if (tag == FrequentlyBoughtItemsOrderTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(FrequentlyBoughtItemsOrderTag);
                    logFile.generateKeyValueLog("Response", response);
                }
                FrequentlyBoughtOrderItemsTableAdapter.deleteData();
                masterdatanotification(NewIspage);
            } else {

                try {

                    String value =CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    try {
                        if(value.equals("Y")) {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            FrequentlyBoughtOrderItemsTableAdapter.insertData(String.valueOf(resultArray));
                        }else {
                            FrequentlyBoughtOrderItemsTableAdapter.deleteData();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    masterdatanotification(NewIspage);
                }
                catch (Exception ex)
                {
                    logFile.generateHeadLineLog(ex.getLocalizedMessage());
                }
            }
        }
        if (tag == Constants.masterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);


                if (String.valueOf(supplementary).contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0")) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0")) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                Log.d("journey plan seq",LoginSharedPref.getJourneyPlanSeq());
                                if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerDetailNewActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(false)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerDetailNewActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", customer_id);
                                        bundle.putString("customer_name", customer_name);
                                        bundle.putString("customer_code", customer_code);
                                        bundle.putString("customer_arabic", customer_arabic);
                                        bundle.putString("transaction_count", transaction_count);
                                        bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                        bundle.putString("currseq", String.valueOf(customersequence));
                                        bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                        bundle.putString("Type", "JP");
                                        bundle.putString("transaction_id", transaction_id);
                                        manualStartFragment.setArguments(bundle);
                                        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                    }
                                }else{
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                startPopUp();
                                                break;
                                            }
                                        case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                callBarcodeForStartCustomer();
                                                break;
                                            }
                                        case "G":
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    compareGeoCodesForVerification();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                compareGeoCodesForVerification();
                                                break;
                                            }
                                    }
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            startPopUp();
                                            break;
                                        }
                                    case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            callBarcodeForStartCustomer();
                                            break;
                                        }
                                    case "G":
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                compareGeoCodesForVerification();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            compareGeoCodesForVerification();
                                            break;
                                        }
                                }
                                //  startPopUp();
                            }
                        }
                    }
                } else {
                    CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                            "", "exit", null);
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                    finish();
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

                if (res[0][3].contains("Y") && res[0][5].contains("Y")) {
                    mdnId = res[0][0];
                    manualandLogfileFlag = "Y";
                    logFileUpload(String.valueOf(supplementary));
                }else if (res[0][3].contains("Y")) {
                    manualandLogfileFlag = "N";
                    mdnId = res[0][0];
                    if (String.valueOf(supplementary).contains("customerStart")) {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
                                getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
                                getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                    }


                }else if (res[0][5].contains("Y")) {
                    manualandLogfileFlag = "N";
                    mdnId = res[0][0];
                    logFileUpload(String.valueOf(supplementary));


                } else {
                    if (String.valueOf(supplementary).contains("customerStart")) {
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0")) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0")) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerDetailNewActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(false)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerDetailNewActivity.this)
                                                    .show();
                                        } else {
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                        }
                                    }
                                    else
                                    {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerDetailNewActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(false)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerDetailNewActivity.this)
                                                .show();
                                    }
                                } else {
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                startPopUp();
                                                break;
                                            }
                                        case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                callBarcodeForStartCustomer();
                                                break;
                                            }
                                        case "G":
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    compareGeoCodesForVerification();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                compareGeoCodesForVerification();
                                                break;
                                            }
                                    }
                                    //  startPopUp();
                                }
                            }
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                                "", "exit", null);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                        finish();
                        //   rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                manualandLogfileFlag = "N";
                Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                if (String.valueOf(supplementary).contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0")) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0")) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerDetailNewActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(false)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerDetailNewActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", customer_id);
                                        bundle.putString("customer_name", customer_name);
                                        bundle.putString("customer_code", customer_code);
                                        bundle.putString("customer_arabic", customer_arabic);
                                        bundle.putString("transaction_count", transaction_count);
                                        bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                        bundle.putString("currseq", String.valueOf(customersequence));
                                        bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                        bundle.putString("Type", "JP");
                                        bundle.putString("transaction_id", transaction_id);
                                        manualStartFragment.setArguments(bundle);
                                        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                    }
                                }
                                else
                                {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            startPopUp();
                                            break;
                                        }
                                    case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            callBarcodeForStartCustomer();
                                            break;
                                        }
                                    case "G":
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                compareGeoCodesForVerification();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            compareGeoCodesForVerification();
                                            break;
                                        }
                                }
                                //  startPopUp();
                            }
                        }
                    }
                } else {
                    CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                            "", "exit", null);
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                }
                if (progressBarLog.isShowing()) {
                    progressBarLog.dismiss();
                }
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UploadDbAndLogJson,
                        Constants.JSON_ARRAY_RESULT);
                if (response.contains("Success")) {
                    Toast.makeText(this, getResources().getString(R.string.Log_file_upload_success), Toast.LENGTH_SHORT).show();
                    if(manualandLogfileFlag.equals("Y")){
                        if (String.valueOf(supplementary).contains("customerStart")) {

                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
                                    getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
                                    getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                        }

                    }else {
                        updateMasterdatanotification(mdnId, String.valueOf(supplementary));
                    }
                } else {
                    Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                    if(manualandLogfileFlag.equals("Y")){
                        if (String.valueOf(supplementary).contains("customerStart")) {

                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
                                    getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
                                    getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                        }
                    }
                }

                if (progressBarLog.isShowing()) {
                    progressBarLog.dismiss();
                }

            }

        }
        if (tag == UpdateMasterDataNotificationTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                manualandUpdateFlag = "N";
            } else {

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res[0][1].contains("Success")) {
                    manualandUpdateFlag = "N";
                    if (String.valueOf(supplementary).contains("customerStart")) {
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0")) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0")) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerDetailNewActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(false)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerDetailNewActivity.this)
                                                    .show();
                                        } else {
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                        }
                                    }
                                    else
                                    {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerDetailNewActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(false)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerDetailNewActivity.this)
                                                .show();
                                    }
                                } else {
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                startPopUp();
                                                break;
                                            }
                                        case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                callBarcodeForStartCustomer();
                                                break;
                                            }
                                        case "G":
                                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    compareGeoCodesForVerification();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                    Bundle bundle = new Bundle();
                                                    bundle.putString("customer_id", customer_id);
                                                    bundle.putString("customer_name", customer_name);
                                                    bundle.putString("customer_code", customer_code);
                                                    bundle.putString("customer_arabic", customer_arabic);
                                                    bundle.putString("transaction_count", transaction_count);
                                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                    bundle.putString("currseq", String.valueOf(customersequence));
                                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                    bundle.putString("Type", "JP");
                                                    bundle.putString("transaction_id", transaction_id);
                                                    manualStartFragment.setArguments(bundle);
                                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                    break;
                                                }
                                            }
                                            else {
                                                compareGeoCodesForVerification();
                                                break;
                                            }
                                    }
                                    //  startPopUp();
                                }
                            }
                        }
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                        showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                                "", "exit", null);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                        finish();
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
        if (tag == transferInHeaderTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                masterdatanotification(String.valueOf(supplementary));
                if(LoginSharedPref.getRouteType().equals("SL")) {
                    CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                }else if(LoginSharedPref.getRouteType().equals("OA")){
                    CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                }else if(LoginSharedPref.getRouteType().equals("OR")){
                    CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                }else {
                    masterdatanotification(String.valueOf(supplementary));
                }

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    for (int i = 0; i < res.length; i++) {
                        if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR")) {
                            pKeyInVanToVan = "1";
                        }
                    }
                    if (pKeyInVanToVan.equals("0")) {
//                        masterdatanotification(String.valueOf(supplementary));
                        if(LoginSharedPref.getRouteType().equals("SL")) {
                            CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                        }else if(LoginSharedPref.getRouteType().equals("OA")){
                            CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                        }else if(LoginSharedPref.getRouteType().equals("OR")){
                            CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                        }else {
                            masterdatanotification(String.valueOf(supplementary));
                        }
                    } else {
                        progressBar.dismiss();
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                getResources().getString(R.string.ok), "", "", null);
                    }

                } else {
//                    masterdatanotification(String.valueOf(supplementary));
                    if(LoginSharedPref.getRouteType().equals("SL")) {
                        CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                    }else if(LoginSharedPref.getRouteType().equals("OA")){
                        CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                    }else if(LoginSharedPref.getRouteType().equals("OR")){
                        CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                    }else {
                        masterdatanotification(String.valueOf(supplementary));
                    }

                }
            }


        }
        if (tag == ConstantsNew.GetAvgSaleAmountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {

                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetAvgSaleAmountJson,
                        Constants.JSON_ARRAY_RESULT);
                if(!res[0][0].equals(""))
                    tv_outstanding_avg_basket.setText(getResources().getString(R.string.avg_basket)+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(res[0][0]))+" "+StartEndDayProcessSharedPref.getCurrency());
                else
                    tv_outstanding_avg_basket.setText(getResources().getString(R.string.avg_basket)+" "+"0"+" "+StartEndDayProcessSharedPref.getCurrency());

                tv_outstanding_coverage.setText(getResources().getString(R.string.coverage)+" "+res[0][1]);
                if(res[0][2].equals("")) {
                    tv_outstanding_status.setVisibility(View.INVISIBLE);
                }
                else {
                    tv_outstanding_status.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en"))
                         tv_outstanding_status.setText(res[0][2]);
                    else
                        tv_outstanding_status.setText(res[0][5]);
                }
                if (languageManager.getLang().equals("en")) {
                    AvgBasketMeaningText = res[0][3];
                    CoverageMeaningText = res[0][4];
                }
                else{
                    AvgBasketMeaningText = res[0][6];
                    CoverageMeaningText = res[0][7];
                }

            }
        }
        if (tag == ConstantsNew.GetSalesARChartLastSixMonthsTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {

                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetSalesARChartLastSixMonthsJson,
                        Constants.JSON_ARRAY_RESULT);

                months = res[0][0].split(",");
                MonthSalesAmount = res[0][1].split(",");
                MonthCollectionAmount = res[0][2].split(",");
                tvPerformanceStatus.setText(" "+res[0][3]);
                if(res[0][3].equals("Bad"))
                    tvPerformanceStatus.setTextColor(getResources().getColor(R.color.cancel));
                else
                    tvPerformanceStatus.setTextColor(getResources().getColor(R.color.green8));

                loadPerformanceChart(months,MonthSalesAmount,MonthCollectionAmount);

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if (tag==suggestedSalesReqTag) {
            if (!response.contains(Constants.JSON_NO_DATA))
            {
                try {
                    SuggestedSalesReqTableAdapter.deleteSuggestedSalesReqItems();
                    key = SuggestedSalesReqTableAdapter.insertAllSuggestSalesReqItems(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    suggestedSalesReqJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                    getForcastingData();
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.suggestedSalesReqPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }

        }

        if (tag == ConstantsNew.GetPreviousServiceHistoryTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
//                tvNoData.setVisibility(View.VISIBLE);
                previousserviceHistoryAdapter.notifyDataSetChanged();

            } else {
//                tvNoData.setVisibility(View.GONE);
                service_list.clear();
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetPreviousServiceHistoryJson, Constants.JSON_ARRAY_RESULT);

                if (res == null || res.length == 0) {
                    if (progressBar.isShowing()) progressBar.dismiss();
//                    tvNoData.setVisibility(View.VISIBLE);
                    return;
                }

                for (int i = 0; i < res.length; i++) {
                    PreviousServiceHistoryDataModel model = new PreviousServiceHistoryDataModel();
                    model.setCreatedDate(res[i][0]);
                    if(languageManager.getLang().equals("en")) {
                        model.setComplaintTitle(res[i][1]);
                        model.setComplaintType(res[i][2]);
                        model.setAssetName(res[i][3]);
                        model.setStatus(res[i][4]);
                    }else{
                        model.setComplaintTitle(res[i][6]);
                        model.setComplaintType(res[i][7]);
                        model.setAssetName(res[i][8]);
                        model.setStatus(res[i][9]);
                    }
                    model.setServiceJobNumber(res[i][5]);


                    service_list.add(model);
                }

                previousserviceHistoryAdapter.notifyDataSetChanged();
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

        }

        if (tag == ConstantsNew.OrderCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.OrderCountJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    dispatched_order_count.setText(res[i][0]);
                    pending_delivery_count.setText(res[i][1]);

                }

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if (tag == ConstantsNew.GetAssetSummaryTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetAssetSummaryJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    asset_installed_count.setText(res[i][0]);
                    asset_request_count.setText(res[i][1]);
                    return_pending_count.setText(res[i][2]);
                    asset_installed_service_count.setText(res[i][3] +" " +getResources().getString(R.string.flagged_for_service));
                    asset_request_deliver_count.setText(res[i][4] +" " +getResources().getString(R.string.deliver_tday));

                }

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if (tag == Constants.DocumentsTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DocumentsJson,
                        Constants.JSON_ARRAY_RESULT);
                int minExpiryDays = Integer.MAX_VALUE;
                SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                Date today = new Date();
                for (int i = 0; i < res.length; i++) {

                    AttachmentDataModel model = new AttachmentDataModel();
                    model.setDocName(res[i][0]);
                    model.setDocUrl(res[i][1]);
                    model.setFromDate(res[i][2]);
                    model.setEndDate(res[i][3]);

                    try {
                        Date endDate = sdf.parse(res[i][3]);
                        long diff = endDate.getTime() - today.getTime();
                        int daysLeft = (int) (diff / (1000 * 60 * 60 * 24));
                        if (daysLeft < 0) {
                            daysLeft = 0;
                        }
                        if (daysLeft < minExpiryDays) {
                            minExpiryDays = daysLeft;
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }

                    del_list.add(model);
                }

                if (minExpiryDays != Integer.MAX_VALUE) {
                    tvExpiryDays.setText(getResources().getString(R.string.in)+" " + String.valueOf(minExpiryDays)+" "+getResources().getString(R.string.days));
                } else {
                    tvExpiryDays.setText("-");
                }

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
        if (tag == GetUpsellDataTag) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                upsellModels.clear();
                upsellAdapter.notifyDataSetChanged();

            }
            else{
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetUpsellDataJson,
                        Constants.JSON_ARRAY_RESULT);
                upsellModels.clear();
                for(int i=0;i< res.length;i++)
                {
                    UpsellModel model = new UpsellModel();

                    model.setItemCode(res[i][2]);
                    model.setItemName(res[i][3]);
                    model.setType(res[i][0]);


                    upsellModels.add(model); //saving data into arraylist
                }
                upsellAdapter.notifyDataSetChanged();

            }
        }

        if (tag == GetCusDetailTag) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                upsellModels.clear();
                upsellAdapter.notifyDataSetChanged();
                tv_last_visit_label.setVisibility(View.VISIBLE);
                tv_last_visit_date.setText(getResources().getString(R.string.no_visit_information_found));

            }
            else{
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetCusDetailJson,
                        Constants.JSON_ARRAY_RESULT);
                upsellModels.clear();
                for(int i=0;i< res.length;i++) {
                    String salesValue = res[i][2];
                    tv_last_visit_label.setVisibility(View.VISIBLE);
                    if (res[i][0].equals("")) {
                        tv_last_visit_date.setText(getResources().getString(R.string.no_visit_information_found));
                    }else {
                        String startTime ="";
                        try {
                            String timeRange = res[i][1];
                            startTime= timeRange.split("-")[0];
                        }
                        catch (Exception ex)
                        {
                            startTime="";
                        }
                        tv_last_visit_date.setText(res[i][0]+" "+startTime);
                    }
                    if (salesValue == null || salesValue.equals("") || salesValue.equals("0") || salesValue.equals("0.00")) {
                        tv_sales_value.setVisibility(View.GONE);
                    }else {
                        tv_sales_value.setVisibility(View.VISIBLE);
                        if (LoginSharedPref.getRouteType().equals("SL"))
//                            tv_sales_value.setText("Sales value : " + res[i][2] + " • " + res[i][3] +" lines");
                            tv_sales_value.setText(Html.fromHtml("Sales value : <b>" + res[i][2] + " • " + res[i][3] + "</b> lines"));

                        else if (LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OA"))
                            tv_sales_value.setText(Html.fromHtml("Order value : <b>" + res[i][2] + " • " + res[i][3] + "</b> lines"));

//                        tv_sales_value.setText("Order value : " + res[i][2] + " • " + res[i][3] +" lines");
                        else if (LoginSharedPref.getRouteType().equals("DL"))
                            tv_sales_value.setText(Html.fromHtml("Delivery value : <b>" + res[i][2] + " • " + res[i][3] + "</b> lines"));

//                        tv_sales_value.setText("Delivery value : " + res[i][2] + " • " + res[i][3] +" lines");

                    }
                }
                upsellAdapter.notifyDataSetChanged();

            }
        }

        if (tag == GetManifestSummaryTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetManifestSummaryJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    String totalOrders = (res[i][0] != null && !res[i][0].isEmpty()) ? res[i][0] : "0";
                    String delivered = (res[i][1] != null && !res[i][1].isEmpty()) ? res[i][1] : "0";
                    String notDelivered = (res[i][2] != null && !res[i][2].isEmpty()) ? res[i][2] : "0";

                    tv_total_orders.setText(totalOrders);
                    tv_delivered.setText(delivered);
                    tv_not_delivered.setText(notDelivered);

                    if (res[i][3] != null && !res[i][3].isEmpty()) {
                        double value = Double.parseDouble(res[i][3]);
                        String displayedValue = value % 1 == 0 ? String.valueOf((int) value) : String.valueOf(value);
                        tv_progress_percent.setText(displayedValue);
                    }

                    double percent = Double.parseDouble(res[i][3]);
                    setManifestProgress(percent, tv_progress_percent, manifestProgress);

                }

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        if (tag == GetCategoryOOSReviewTag) {

            if (!response.contains(Constants.JSON_NO_DATA)) {
                layoutBars.removeAllViews();
                layoutLabels.removeAllViews();
                yAxisLayout.removeAllViews();
                LinearLayout gridLinesLayout = findViewById(R.id.gridLinesLayout);
                gridLinesLayout.removeAllViews();
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetCategoryOOSReviewJson, Constants.JSON_ARRAY_RESULT);
                int maxValue = 0;
                for (int i = 0; i < res.length; i++) {
                    int count = Integer.parseInt(res[i][0]);
                    if (count > maxValue) maxValue = count;
                }
                if (maxValue == 0) maxValue = 1;
                int interval = 1;
                if (maxValue > 10) interval = 5;
                if (maxValue > 50) interval = 10;
                if (maxValue > 100) interval = 20;
                int topValue = ((maxValue + interval - 1) / interval) * interval;
                int chartHeightDp = 150;
                float density = getResources().getDisplayMetrics().density;
                int chartHeightPx = (int) (chartHeightDp * density);
                int steps = topValue / interval;
                for (int i = steps; i >= 0; i--) {
                    int value = i * interval;
                    TextView tvLabel = new TextView(this);
                    tvLabel.setText(String.valueOf(value));
                    tvLabel.setTextSize(10);
                    tvLabel.setTextColor(Color.parseColor("#888888"));
                    tvLabel.setGravity(Gravity.CENTER_VERTICAL | Gravity.RIGHT);
                    LinearLayout.LayoutParams yParams = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.WRAP_CONTENT,
                            0,
                            1f
                    );
                    tvLabel.setLayoutParams(yParams);
                    yAxisLayout.addView(tvLabel);
                    View lineView = new View(this);
                    LinearLayout.LayoutParams lineParams = new LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            0,
                            1f
                    );
                    FrameLayout rowContainer = new FrameLayout(this);
                    rowContainer.setLayoutParams(lineParams);
                    View line = new View(this);
                    if(i > 0) {
                        line.setBackgroundColor(Color.parseColor("#E0E0E0"));
                    } else {
                        line.setBackgroundColor(Color.TRANSPARENT);
                    }
                    FrameLayout.LayoutParams lpLine = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, (int)(1*density));
                    lpLine.gravity = Gravity.TOP;
                    line.setLayoutParams(lpLine);

                    rowContainer.addView(line);
                    gridLinesLayout.addView(rowContainer);
                }
                int barWidthPx = (int) (40 * density);
                int spaceWidthPx = (int) (20 * density);

                for (int i = 0; i < res.length; i++) {
                    int count = 0;
                    try { count = Integer.parseInt(res[i][0]); } catch (Exception e){}
                    String categoryName = res[i][1];
                    View bar = new View(this);
                    int barHeight = (int) (((float)count / topValue) * chartHeightPx);

                    LinearLayout.LayoutParams barParams = new LinearLayout.LayoutParams(barWidthPx, barHeight);
                    barParams.setMargins(spaceWidthPx/2, 0, spaceWidthPx/2, 0);
                    bar.setLayoutParams(barParams);
                    android.graphics.drawable.GradientDrawable shape = new android.graphics.drawable.GradientDrawable();
                    shape.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
                    shape.setColor(Color.parseColor("#F75D5F"));
                    float r = 8 * density;
                    shape.setCornerRadii(new float[] { r, r, r, r, 0, 0, 0, 0 });
                    bar.setBackground(shape);

                    layoutBars.addView(bar);
                    TextView lbl = new TextView(this);
                    lbl.setText(categoryName);
                    lbl.setTextSize(10);
                    lbl.setTextColor(Color.parseColor("#666666"));
                    lbl.setGravity(Gravity.CENTER);
                    lbl.setSingleLine(true);
                    lbl.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams lblParams = new LinearLayout.LayoutParams(barWidthPx, LinearLayout.LayoutParams.WRAP_CONTENT);
                    lblParams.setMargins(spaceWidthPx/2, (int)(8*density), spaceWidthPx/2, 0);
                    lbl.setLayoutParams(lblParams);

                    layoutLabels.addView(lbl);
                }

                if (progressBar.isShowing()) progressBar.dismiss();

            } else {
                layoutBars.removeAllViews();
                layoutLabels.removeAllViews();
                yAxisLayout.removeAllViews();

                TextView tv = new TextView(this);
                tv.setText("No Data Available");
                tv.setTextSize(12);
                tv.setGravity(Gravity.CENTER);

                layoutBars.addView(tv);

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                return;
            }
        }


        if (tag.equals(NotificationTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                getCusExpiry();
                // CustomerStart();
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String New = "N" ;
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.NotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

                    if (res[i][3].equals("N")) {
                        New ="Y" ;
                        break;
                    }
                }
                if (New.equals("Y") && (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")))
                {
                    NotificationAlertNewFragment cusProceed = new NotificationAlertNewFragment();
                    Bundle bundle = new Bundle();
                    cusProceed.setArguments(bundle);
                    cusProceed.show(getSupportFragmentManager(), "Notification");
                }
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Notification), getResources().getString(R.string.ok),
//                            "", "CusExpiry", null);
                else {
                    getCusExpiry();
                }
            }

        }
        if (tag.equals(NotificationCETag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
//                cvExit.setEnabled(true); Arya cust
                CustomerExit();
            } else {
//                cvExit.setEnabled(true); Arya cust
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String New ="N" ;
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.NotificationJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

                    if (res[i][3].equals("N")) {
                        New ="Y" ;
                        break;
                    }

                }
                if (New.equals("Y") && (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y"))){
                    NotificationAlertNewFragment cusProceed = new NotificationAlertNewFragment();
                    Bundle bundle = new Bundle();
                    cusProceed.setArguments(bundle);
                    cusProceed.show(getSupportFragmentManager(), "Notification");
                }
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Notification), getResources().getString(R.string.ok),
//                            "", "CusExit", null);
                else {
                    CustomerExit();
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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerExit", CustomerDetailNewActivity.activity);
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

        if (tag == OverrideOnlineApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Approval_Not_Send_Successfully), getString(R.string.ok), "", "", "");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OverrideOnlineApprovalJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            CustomerCreditLimitApprovalFragmentNew creditApprovalDialog = new CustomerCreditLimitApprovalFragmentNew();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("transaction_id", transaction_id);
                            bundle.putString("transaction_count", transaction_count);
                            bundle.putString("headerId", res[0][3]);
                            bundle.putString("OverrideType", String.valueOf(supplementary));
                            creditApprovalDialog.setArguments(bundle);
                            creditApprovalDialog.show(getSupportFragmentManager(), "CreditLimitApproval");
                            return;


                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    "OK", "", "Approval", "");
                        }

                    } else {
                        showAlertDialog("Error", "An error occurred while Sending Data to Backend.", "OK", "", "", "");
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.OverrideOnlineApprovalPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }

    }

    private void getForcastingData() {
        forcast_list = SuggestedSalesReqTableAdapter.getForcastedCustomerData();
        forcast_list2 = SuggestedSalesReqTableAdapter.getForcastedPromotionItemsData(customer_id);

        for (int i = 0; i < forcast_list2.size(); i++) {

            OutOfStockDBModel model = new OutOfStockDBModel();
            model.setPrd_ID(forcast_list2.get(i).prd_ID);
            if (!"0".equals(forcast_list2.get(i).IsPromo))
                forcast_Promolist.add(model);
        }

        tvForecastedSalesCount.setText(String.valueOf(forcast_list.size())+" "+"SKU's");
        tvForecastedPromotionsCount.setText(String.valueOf(forcast_Promolist.size())+" "+"SKU's having promotion");

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == FrequentlyBoughtItemsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            FrequentlyBoughtItemsTableAdapter.deleteData();
            masterdatanotification(String.valueOf(supplementary));
        }
        if (tag == FrequentlyBoughtItemsOrderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            FrequentlyBoughtOrderItemsTableAdapter.deleteData();
            masterdatanotification(String.valueOf(supplementary));
        }
        if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
            manualandLogfileFlag = "N";
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Failed_to_upload_log_file),
                    getResources().getString(R.string.ok), "", "logfile","");
            if (progressBarLog.isShowing()) {
                progressBarLog.dismiss();
            }

        }
        if (tag == UpdateMasterDataNotificationTag) {
            manualandUpdateFlag = "N";
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag, "");
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == transferInHeaderTag) {
//            masterdatanotification(String.valueOf(supplementary));
            if(LoginSharedPref.getRouteType().equals("SL")) {
                CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
            }else if(LoginSharedPref.getRouteType().equals("OA")){
                CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

            }else if(LoginSharedPref.getRouteType().equals("OR")){
                CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
            }else {
                masterdatanotification(String.valueOf(supplementary));
            }
        }
        if (tag == GetAvgSaleAmountTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetAvgSaleAmountTag, "");
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag ==  DocumentsTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), DocumentsTag, "");
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.DocumentsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if (tag ==  GetManifestSummaryTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetManifestSummaryTag, "");
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(ConstantsNew.GetManifestSummaryPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if (tag ==  GetCategoryOOSReviewTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetCategoryOOSReviewTag, "");
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetCategoryOOSReviewPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
       if (String.valueOf(tag).equals(OverrideOnlineApprovalTag)) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", "");
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.OverrideOnlineApprovalTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }

    }
    public void unScheduledCusStart() {

        NoTransactionReasonForUnscheduledNewFragment manualStartFragment = new NoTransactionReasonForUnscheduledNewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_code", customer_code);
        bundle.putString("customer_arabic", customer_arabic);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("message", getResources().getString(R.string.This_Customer_is_not_scheduled_Please_select_a_reason_for_start));
        bundle.putString("reasonType", "UVA");
        bundle.putString("Type", "UVA");
        bundle.putString("isSch", isCustomerScheduled);
        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");


    }
    private void startPopUp() {
        CustomerStartNewDialogFragment startDayDialog = new CustomerStartNewDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_arabic", customer_arabic);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("cusStartType", cusStartType);
        startDayDialog.setArguments(bundle);
        startDayDialog.show(getSupportFragmentManager(), "StartDay");
    }
    public void callBarcodeForStartCustomer() {
        if (isCustomerLocNeeded.equals("Y")) {
            if (cust_enforce_cust_selection.equals("Y")) {
                new CustomAlertDialog.Builder()
                        .with(CustomerDetailNewActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                getResources().getString(R.string.if_not_reach_customer_location))
                        .setPositiveButtonText(getResources().getString(R.string.Scan))
                        .setNegativeButtonText(getResources().getString(R.string.Override))
                        .isCancelable(false)
                        .setTag("BarCodeStart")
                        .setListener(CustomerDetailNewActivity.this)
                        .show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CustomerDetailNewActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                getResources().getString(R.string.if_not_reach_customer_location))
                        .setPositiveButtonText(getResources().getString(R.string.Scan))
                        .setNegativeButtonText(getResources().getString(R.string.Manual_Start))
                        .isCancelable(false)
                        .setTag("BarCodeStart")
                        .setListener(CustomerDetailNewActivity.this)
                        .show();
            }
        } else {
            if (cust_enforce_cust_selection.equals("Y")) {

                new CustomAlertDialog.Builder()
                        .with(CustomerDetailNewActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning))
                        .setPositiveButtonText(getResources().getString(R.string.Scan_Barcode))
                        .setNegativeButtonText(getResources().getString(R.string.Override))
                        .isCancelable(false)
                        .setTag("BarCode")
                        .setListener(CustomerDetailNewActivity.this)
                        .show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CustomerDetailNewActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning))
                        .setPositiveButtonText(getResources().getString(R.string.Scan_Barcode))
                        .setNegativeButtonText(getResources().getString(R.string.Manual_Start))
                        .isCancelable(false)
                        .setTag("BarCode")
                        .setListener(CustomerDetailNewActivity.this)
                        .show();
            }

        }

    }
    public void compareGeoCodesForVerification() {
        setLocationListener();
        if (customerGeoCode == null || customerGeoCode.trim().isEmpty()) {
            // No Geo Code available

            ManualStartConfirmNewFragment manualStartConfirmFragment = new ManualStartConfirmNewFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", customer_id);
            bundle.putString("customer_name", customer_name);
            bundle.putString("radius", "");
            bundle.putString("curradius", "");
            bundle.putString("customer_arabic", customer_arabic);
            bundle.putString("transaction_count", transaction_count);
            bundle.putString("type", cusStartType);
            manualStartConfirmFragment.setArguments(bundle);
            manualStartConfirmFragment.show(getSupportFragmentManager(), "StartDay");
        } else {
//            String[] tempArray = customerGeoCode.split(",");
            String[] tempArray = customerGeoCode.split(",");
            if (tempArray.length == 2) {

                double longitude = 0.0;
                double latitude = 0.0;
                if (tempArray[1] != null && !tempArray[1].trim().isEmpty() &&
                        tempArray[0] != null && !tempArray[0].trim().isEmpty()) {
                    try {
                        longitude = Double.parseDouble(tempArray[1]);
                        latitude = Double.parseDouble(tempArray[0]);
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }

                setLocationListener();
                Location loc1 = new Location("");
                loc1.setLatitude(latitude);
                loc1.setLongitude(longitude);
                LocationDBModel locData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//                Location loc2 = new Location("");
//                loc2.setLatitude(Double.parseDouble(locData.getLatitude()));
//                loc2.setLongitude(Double.parseDouble(locData.getLongitude()));
                Location loc2 = new Location("");
                double currentLat = 0.0;
                double currentLng = 0.0;
// Add a null safety check to comfortably handle missing locations on the emulator
                if (locData.getLatitude() != null && !locData.getLatitude().trim().isEmpty() &&
                        locData.getLongitude() != null && !locData.getLongitude().trim().isEmpty()) {

                    try {
                        currentLat = Double.parseDouble(locData.getLatitude());
                        currentLng = Double.parseDouble(locData.getLongitude());
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
                loc2.setLatitude(currentLat);
                loc2.setLongitude(currentLng);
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
                    ManualStartConfirmNewFragment manualStartConfirmFragment = new ManualStartConfirmNewFragment();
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
            else {
                // Handle invalid format (e.g., no comma or incorrect split)
                ManualStartConfirmNewFragment manualStartConfirmFragment = new ManualStartConfirmNewFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("customer_name", customer_name);
                bundle.putString("radius", "");
                bundle.putString("curradius", "");
                bundle.putString("customer_arabic", customer_arabic);
                bundle.putString("transaction_count", transaction_count);
                bundle.putString("type", cusStartType);
                manualStartConfirmFragment.setArguments(bundle);
                manualStartConfirmFragment.show(getSupportFragmentManager(), "StartDay");
            }
        }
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
                    try {

                        String[] tempArray = customerGeoCode.split(",");
                        double longitude = 0.0;
                        double latitude = 0.0;
                        if (tempArray[1] != null && !tempArray[1].trim().isEmpty() &&
                                tempArray[0] != null && !tempArray[0].trim().isEmpty()) {
                            try {
                                longitude = Double.parseDouble(tempArray[1]);
                                latitude = Double.parseDouble(tempArray[0]);
                            } catch (NumberFormatException e) {
                                e.printStackTrace();
                            }
                        }


                        Location loc1 = new Location("");
                        loc1.setLatitude(latitude);
                        loc1.setLongitude(longitude);
                        float distance = location.distanceTo(loc1);
                        if (distance < 1000) {
                            // Show in meters
//                            tvlocaccuracy.setText(String.format(Locale.US,getResources().getString(R.string.you_are)+" %.0f m "+getResources().getString(R.string.away_from_this_customer),distance));
//                            tvlocaccuracy.setTextColor(getResources().getColor(R.color.green_4));

                        } else {
                            // Show in kilometers with 4 decimal places
                            float distanceInKm =distance/ 1000f;
//                            tvlocaccuracy.setText(String.format(Locale.US,getResources().getString(R.string.you_are)+" %,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f km "+getResources().getString(R.string.away_from_this_customer),distanceInKm));
//                            tvlocaccuracy.setTextColor(getResources().getColor(R.color.red_4));
                        }


                        //tvlocaccuracy.setText(String.valueOf(location.getAccuracy()));
                        //tvlocaccuracy.setText(String.valueOf(distance));

                    }
                    catch (Exception ex)
                    {
//                        tvlocaccuracy.setText(getResources().getString(R.string.location_not_available));
//                        tvlocaccuracy.setTextColor(getResources().getColor(R.color.grey_new));
                    }

                }
            }
        });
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
    private void logFileUpload(String isPage) {
        NewIspage = isPage;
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
            File logFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/LogFile/" + LoginSharedPref.getRouteCode() + ".txt");   //formattedDate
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


    private void loadPerformanceChart(String[] months,String[] monthSalesAmount,String[] monthCollectionAmount) {

        // X-axis labels
//        final String[] months = new String[]{"Jun", "Jul", "Aug", "Sep", "Oct", "Nov"};

        // Dummy data
//        float[] salesData = new float[]{70f, 85f, 60f, 90f, 80f, 60f};
//        float[] collectionData = new float[]{75f, 55f, 50f, 95f, 60f, 65f};

        float[] SalesAmount = new float[monthSalesAmount.length];
        float[] CollectionAmount = new float[monthCollectionAmount.length];

        List<Entry> salesEntries = new ArrayList<>();
        List<Entry> collectionEntries = new ArrayList<>();
//        for (int i = 0; i < months.length; i++) {
//            SalesAmount[i] = Float.parseFloat(monthSalesAmount[i].trim());
//            CollectionAmount[i] = Float.parseFloat(monthCollectionAmount[i].trim());
//
//            salesEntries.add(new Entry(i, SalesAmount[i]));
//            collectionEntries.add(new Entry(i, CollectionAmount[i]));
//        }

        for (int i = 0; i < months.length; i++) {
            SalesAmount[i] = Float.parseFloat(monthSalesAmount[i]);
            CollectionAmount[i] = Float.parseFloat(monthCollectionAmount[i]);

            salesEntries.add(new Entry(i, SalesAmount[i]));
            collectionEntries.add(new Entry(i, CollectionAmount[i]));
        }

        // Sales line
        LineDataSet salesSet = new LineDataSet(salesEntries, getResources().getString(R.string.Sales));
        salesSet.setColor(Color.parseColor("#2563EB"));
        salesSet.setCircleColor(Color.parseColor("#2563EB"));
        salesSet.setCircleRadius(4f);
        salesSet.setLineWidth(2f);
        salesSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        salesSet.setDrawValues(false);

        // Collection line
        LineDataSet collectionSet = new LineDataSet(collectionEntries, getResources().getString(R.string.collection));
        collectionSet.setColor(Color.parseColor("#10B981"));
        collectionSet.setCircleColor(Color.parseColor("#10B981"));
        collectionSet.setCircleRadius(4f);
        collectionSet.setLineWidth(2f);
        collectionSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        collectionSet.setDrawValues(false);

        LineData lineData = new LineData(salesSet, collectionSet);
        lineChart.setData(lineData);

        // General chart settings
        lineChart.getDescription().setEnabled(false);
        lineChart.setTouchEnabled(false);
        lineChart.setScaleEnabled(false);
        lineChart.setPinchZoom(false);
        lineChart.setExtraBottomOffset(12f);

        // X-Axis
        XAxis xAxis = lineChart.getXAxis();
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(months));
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setTextSize(12f);



        // Y-Axis
        lineChart.getAxisRight().setEnabled(false);
        lineChart.getAxisLeft().setDrawGridLines(false);
        lineChart.getAxisLeft().setTextSize(12f);

        // Legend (we hide it because you have custom legend in XML)
        Legend legend = lineChart.getLegend();
        legend.setEnabled(false);

        lineChart.invalidate(); // refresh
    }
    private void getDocumentData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + DocumentsPHP)
                    .setTag(DocumentsTag)
                    .setListener(this)
                    .setKeys(Constants.DocumentsKeys)
                    .setValues(new String[]{customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void getManifestSummaryData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetManifestSummaryPHP)
                    .setTag(GetManifestSummaryTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.GetManifestSummaryKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void setManifestProgress(double percent,
                                     TextView tvProgressPercent,
                                     CircularProgressIndicator progressIndicator) {
        if (percent < 0) percent = 0;
        if (percent > 100) percent = 100;
        if (percent % 1 == 0) {
            tvProgressPercent.setText(String.format(Locale.getDefault(), "%d%%", (int) percent));
        } else {
            tvProgressPercent.setText(String.format(Locale.getDefault(), "%.1f%%", percent));
        }
        int progressInt = (int) Math.round(percent);
        progressIndicator.setIndeterminate(false);
        progressIndicator.setMax(100);
        progressIndicator.setProgressCompat(progressInt, true);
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(CustomerDetailNewActivity.this)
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
                                    CustomerDetailNewActivity.this, 1000);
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

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    //    @RequiresApi(api = Build.VERSION_CODES.O)
    @TargetApi(Build.VERSION_CODES.O)
    @Override
    public void unScheduleData(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel) {
        OverRideNewFragment override = new OverRideNewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_code", customer_code);
        bundle.putString("customer_name", customer_name);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("start_type", "M");
        override.setArguments(bundle);
        override.show(getSupportFragmentManager(), "ManualStart");
    }
    @Override
    public void unScheduleDataApproval(String cus_id, String transaction_Id, String startType) {

        UnScheduledApprovalFragmentNew newDialogFragment = new UnScheduledApprovalFragmentNew();
        Bundle bundle1 = new Bundle();
        bundle1.putString("cusId",customer_id);
        bundle1.putString("transaction_count", transaction_count);
        newDialogFragment.setArguments(bundle1);
        FragmentTransaction transaction =this.getSupportFragmentManager().beginTransaction();
        newDialogFragment.show(transaction, "New_Dialog_Fragment");
    }



    @Override
    public void sequenceapprovalpage(String custid, String custcode, String cusname, String cusnamearb, String transcount, String trnid) {
        customer_id= custid;
        customer_code=custcode;
        customer_name= cusname;
        customer_arabic= cusnamearb;
        transaction_count= transcount;
        transaction_id=trnid;
        compareGeoCodesForVerification();
    }


    @Override
    public void finished(String page) {
        if(manualandUpdateFlag.equals("N")) {
            updateMasterdatanotification(mdnId, page);
        }
    }
    private void getCustomerDataAR() {
        //   clearDataAR();
        item_list_AR.clear();
        for (int i = 0; i < masterList.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceID(masterList.get(i).getInvId());
            model.setInvoiceNo(masterList.get(i).getInvNumber());
            model.setInvAmount(masterList.get(i).getInvTotalAmt());
            model.setBalAmount(masterList.get(i).getInvBalance());
            model.setPdcamount(masterList.get(i).getPdcAmount());
            model.setAllocatedAmount("0");
            model.setDate(masterList.get(i).getDate());
            item_list_AR.add(model);
        }
        item_list_ARWithAllStatus.clear();
        for (int i = 0; i < masterListWithAllStatus.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceID(masterListWithAllStatus.get(i).getInvId());
            model.setInvoiceNo(masterListWithAllStatus.get(i).getInvNumber());
            model.setInvAmount(masterListWithAllStatus.get(i).getInvTotalAmt());
            model.setBalAmount(masterListWithAllStatus.get(i).getInvBalance());
            model.setPdcamount(masterListWithAllStatus.get(i).getPdcAmount());
            model.setAllocatedAmount("0");
            model.setDate(masterListWithAllStatus.get(i).getDate());
            item_list_ARWithAllStatus.add(model);
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        masterListWithAllStatus.clear();
        masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(cusID);
        getCustomerDataAR();
        if (masterList.isEmpty()) {
            //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
        }
    }

    @Override
    public void SendCreditApproval(String cus_id, String overridetype) {

    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype) {

    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype, String ooa_id) {

    }

    @Override
    public void garceAlert(String cus_id, String key, String pass, String overridetype, String totalinvamtnew, String cuscreditdays, String creditlimitdays, String usedcreditlimit, String cuscreditlimit, String creditlimit, String orderamt, String totalinvamttopaid) {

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
//                        case "SJ":
//
//                            cusOperationsDynamicArrayLists.get(0).setVisible(true);
//                            cusOperationsDynamicArrayLists.get(0).setEnable(true);
//                            break;
//                        case "OR":
//
//                            cusOperationsDynamicArrayLists.get(1).setVisible(true);
//                            cusOperationsDynamicArrayLists.get(1).setEnable(true);
//
//                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//                            if (cusData.getCustCategoryType().equals("NC")) {
//                                cusOperationsDynamicArrayLists.get(1).setVisible(false);
//                                cusOperationsDynamicArrayLists.get(1).setEnable(false);
//
//                            } else {
//                                cusOperationsDynamicArrayLists.get(1).setVisible(true);
//                                cusOperationsDynamicArrayLists.get(1).setEnable(true);
//
//                            }
//                            break;
                        case "AR":
                            if (custype.equals("CS")) {
                                dynamicArrayLists.get(2).setVisible(true);
                                dynamicArrayLists.get(2).setEnable(true);
                            } else {

                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);
                            }

                            break;

                        case "IN":

                            break;

                    }
                }
//                cvStart.setAlpha(0.5f);
//                cvStart.setEnabled(false);
//                cvExit.setAlpha(0.5f);
//                cvExit.setEnabled(false);

                cvStart.setVisibility(View.GONE);
                cvExit.setVisibility(View.VISIBLE);

                transaction_id = customer_id + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            } else {
                transaction_id = transaction_id_backup;
                initValuesToViews();
            }
        } else {
            transaction_id = transaction_id_backup;
            initValuesToViews();
        }


    }
    private void getNotificationData() {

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

    }
    private void CustomerStart() {
        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        if (cusData.getRcs_CusType().equals("CR") && !LoginSharedPref.getRouteType().equals("DL")){
            double graceamt = 0.0;
            double creditamt = 0.0;
            try {
                String graceAmountStr = cusData.getRcs_Grace_Amount();
                if (graceAmountStr != null) {
                    graceamt = Double.parseDouble(graceAmountStr);
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid grace amount: " + e.getMessage());
                graceamt = 0.0;
            }
            try {
                String creditAmountStr = cusData.getRcs_TotalCreditLimit();
                if (creditAmountStr != null) {
                    creditamt = Double.parseDouble(creditAmountStr);
                }
            } catch (NumberFormatException e) {
                System.err.println("Invalid credit amount: " + e.getMessage());
                creditamt = 0.0;
            }
            double creditlimit = creditamt - graceamt;
            double usedcreditlimit = 0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
            long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
            usedcreditlimit = getTotalBalance();
            double pdcamount = getTotalBalancepdc();
            usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
            double availblegracelimit=creditamt-usedcreditlimit;
            int decimalCount = Integer.parseInt(
                    StartEndDayProcessSharedPref.getDecimalcount()
            );
            DecimalFormat df = new DecimalFormat();
            df.setMinimumFractionDigits(decimalCount);
            df.setMaximumFractionDigits(decimalCount);
            df.setGroupingUsed(false);
            String usedCreditStr = df.format(usedcreditlimit);
            String creditLimitStr = df.format(creditlimit);
            String availableGraceStr = df.format(availblegracelimit);
            String graceAmtStr = df.format(graceamt);
//            if(availblegracelimit<0)
//                availblegracelimit=0;
//            if (creditlimit < usedcreditlimit ) {
//                String message = getResources().getString(R.string.customer_outstanding_amount_is) + " "+usedcreditlimit +
//                        getResources().getString(R.string.which_has_been_exceeded)+" "+ creditlimit +".";
//
//                if (availblegracelimit > 0) {
//                    message += getResources().getString(R.string.you_proceed_available_grace_limit_of) +" "+ availblegracelimit +" "+
//                            getResources().getString(R.string.available_out_of) +" " + graceamt;
//                }
//
//                message += checkMandatory()[1];
//
//                showAlertDialog(getResources().getString(R.string.alert),
//                        message,
//                        getResources().getString(R.string.proceed),
//                        "",
//                        "CreditLimitExceed",
//                        null);
            if (creditlimit < usedcreditlimit) {

                String message = getResources().getString(R.string.customer_outstanding_amount_is)
                        + " " + usedCreditStr + " "
                        + getResources().getString(R.string.which_has_been_exceeded)
                        + " " + creditLimitStr + ".";

                if (availblegracelimit > 0) {
                    message += " "
                            + getResources().getString(R.string.you_proceed_available_grace_limit_of)
                            + " " + availableGraceStr + " "
                            + getResources().getString(R.string.available_out_of)
                            + " " + graceAmtStr;
                }

                message += checkMandatory()[1];

                showAlertDialog(
                        getResources().getString(R.string.alert),
                        message,
                        getResources().getString(R.string.proceed),
                        "",
                        "CreditLimitExceed",
                        null
                );
            }

//                showAlertDialog(getResources().getString(R.string.alert),"Your current Outstanding amount is"+usedcreditlimit+"Your Credit Limit "+creditamt+"has been exceeded,you have a pending Grace Limit of"+availblegracelimit+"available out of "+graceamt + checkMandatory()[1], getResources().getString(R.string.ok),
//                        "", "CreditLimitExceed", null);


            else{
                ArrayList<StockDataModel> StockList = new ArrayList<>();
                StockList = StockTableAdapter.getStockData();
                if (!(LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OA"))) {
                    if (StockList.size() == 0) {
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.There_is_no_stock_available), Toast.LENGTH_SHORT).show();
                    }
                }
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

                }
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
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerDetailNewActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(false)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerDetailNewActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", customer_id);
                                        bundle.putString("customer_name", customer_name);
                                        bundle.putString("customer_code", customer_code);
                                        bundle.putString("customer_arabic", customer_arabic);
                                        bundle.putString("transaction_count", transaction_count);
                                        bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                        bundle.putString("currseq", String.valueOf(customersequence));
                                        bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                        bundle.putString("Type", "JP");
                                        bundle.putString("transaction_id", transaction_id);
                                        manualStartFragment.setArguments(bundle);
                                        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                    }
                                }
                                else
                                {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            startPopUp();
                                            break;
                                        }
                                    case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            callBarcodeForStartCustomer();
                                            break;
                                        }
                                    case "G":
                                        if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                compareGeoCodesForVerification();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("customer_name", customer_name);
                                                bundle.putString("customer_code", customer_code);
                                                bundle.putString("customer_arabic", customer_arabic);
                                                bundle.putString("transaction_count", transaction_count);
                                                bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                                bundle.putString("currseq", String.valueOf(customersequence));
                                                bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                                bundle.putString("Type", "JP");
                                                bundle.putString("transaction_id", transaction_id);
                                                manualStartFragment.setArguments(bundle);
                                                manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                                break;
                                            }
                                        }
                                        else {
                                            compareGeoCodesForVerification();
                                            break;
                                        }
                                }
                                //  startPopUp();
                            }
                        }
                    }
                }
            }
        }
        else{
            if (!(LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OA"))) {

                ArrayList<StockDataModel> StockList = new ArrayList<>();
                StockList = StockTableAdapter.getStockData();

                if (StockList.size() == 0) {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.There_is_no_stock_available), Toast.LENGTH_SHORT).show();
                }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

            }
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
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                dataSynchronizing.callAllOfflineData();
            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerDetailNewActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(false)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerDetailNewActivity.this)
                                    .show();
                        } else {
                            unScheduledCusStart();
                        }
                    }
                } else {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        /// Checking if customer geo code is required
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                if (customersequence <= (lastvisitseq + 1)) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerDetailNewActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(false)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerDetailNewActivity.this)
                                            .show();
                                } else {
                                    NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("customer_name", customer_name);
                                    bundle.putString("customer_code", customer_code);
                                    bundle.putString("customer_arabic", customer_arabic);
                                    bundle.putString("transaction_count", transaction_count);
                                    bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                    bundle.putString("currseq", String.valueOf(customersequence));
                                    bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                    bundle.putString("Type", "JP");
                                    bundle.putString("transaction_id", transaction_id);
                                    manualStartFragment.setArguments(bundle);
                                    manualStartFragment.show(getSupportFragmentManager(), "ManualStart");

                                }
                            }
                            else
                            {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerDetailNewActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(false)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerDetailNewActivity.this)
                                        .show();
                            }
                        } else {
                            switch (cusStartType) {
                                case "M":
//                                            startPopUp();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            startPopUp();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        startPopUp();
                                        break;
                                    }
                                case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            callBarcodeForStartCustomer();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        callBarcodeForStartCustomer();
                                        break;
                                    }
                                case "G":
                                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            compareGeoCodesForVerification();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    }
                                    else {
                                        compareGeoCodesForVerification();
                                        break;
                                    }
                            }
                            //  startPopUp();
                        }
                    }
                }
            }
        }
    }

    private double getTotalBalancepdc() {
        if (item_list_ARWithAllStatus.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
                total = Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
            }
            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }

    private double getTotalOrderAmt() {

        double total = 0.000;
        //total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total = CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);
        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        return Double.parseDouble(strTotal);

    }

    public String[] checkMandatory() {
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        String value = (cusData.getRcs_MerchFeatures());
        String mandatory = "Y";
        String msg = "";
        if (isIpMAnd && (value.contains("ITP")) && CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")
                && cusData.getIsMerchandising().equals("Y")  ) {
            if (!isIpDone) {
                if (isIpAvail) {
                    msg = msg + "\n * Item Pricing";
                    mandatory = "N";
                }
            }
        }

        if (isIaMAnd && (value.contains("ITA"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y") && cusData.getIsMerchandising().equals("Y")  ) {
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

        if (isIMAnd && (value.contains("CUI"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y") && cusData.getIsMerchandising().equals("Y")) {
            if (!isIDone) {
                if (isIAvail) {
                    msg = msg + "\n * Customer Inventory";
                    mandatory = "N";
                }
            }
        }

//        if (isAtMAnd && (value.contains("AT"))) {
//            if (!isAtDone) {
//                if (isAtAvail) {
//                    msg = msg + "\n * Asset Tracking";
//                    mandatory = "N";
//                }
//            }
//        }

        if (isSMAnd && (value.contains("SUY"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y") && cusData.getIsActivityManagement().equals("Y")) {
            if (!isSDone) {
                if (isSAvail) {
                    msg = msg + "\n * Survey";
                    mandatory = "N";
                }
            }
        }
        if (isTMAnd && (value.contains("TAS"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y") && cusData.getIsActivityManagement().equals("Y")) {
            if (!isTDone) {
                if (isTAvail) {
                    msg = msg + "\n * Task";
                    mandatory = "N";
                }
            }
        }
        if (isOosMAnd && (value.contains("OOS"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y") && cusData.getIsMerchandising().equals("Y")) {
            if (!isOosDone) {
                if (isOosAvail) {
                    msg = msg + "\n * Out Of Stock";
                    mandatory = "N";
                }
            }
        }

        if (isIcMAnd && (value.contains("IMC"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y") && cusData.getIsActivityManagement().equals("Y")) {
            if (!isIcDone) {
                msg = msg + "\n * Image Capture";
                mandatory = "N";
            }
        }
        if (isDcMAnd && (value.contains("DEC"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y") && cusData.getIsMerchandising().equals("Y")) {
            if (!isDcDone) {
                msg = msg + "\n * Deliver Check";
                mandatory = "N";
            }
        }
        if (isCaMAnd && (value.contains("COA"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y") && cusData.getIsActivityManagement().equals("Y")) {
            if (!isCaDone) {
                if (isCaAvail) {
                    msg = msg + "\n * Competitor Activities";
                    mandatory = "N";
                }
            }
        }
        if (isCcMAnd && (value.contains("CUC"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y") && cusData.getIsCustomerService().equals("Y")) {
            if (!isCcDone) {
                if (isCcAvail) {
                    msg = msg + "\n * Customer Complaints";
                    mandatory = "N";
                }
            }
        }
        if (isDaMAnd && (value.contains("DIA"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y") && cusData.getIsActivityManagement().equals("Y")) {
            if (!isDaDone) {
                msg = msg + "\n * Display Agreements";
                mandatory = "N";
            }
        }

        if (isCurMAnd && (value.contains("CUR"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y") && cusData.getIsCustomerService().equals("Y")) {
            if (!isCurDone) {
                msg = msg + "\n * Customer Request";
                mandatory = "N";
            }
        }
        if (isSrrMAnd && (value.contains("SRR"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y") && cusData.getIsCustomerService().equals("Y")) {
            if (!isSrrDone) {
                msg = msg + "\n * Scheduled Return Request";
                mandatory = "N";
            }
        }
        if (isDisMAnd && (value.contains("DIS"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y") && cusData.getIsCustomerService().equals("Y")) {
            if (!isDisDone) {
                msg = msg + "\n * Dispute Request";
                mandatory = "N";
            }
        }
        if (isCnrMAnd && (value.contains("CNR"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y") && cusData.getIsCustomerService().equals("Y")) {
            if (!isCnrDone) {
                msg = msg + "\n * Credit Note Request";
                mandatory = "N";
            }
        }
        String a[] = {mandatory, msg};
        return a;
    }


    public void setMandatory(String value) {
        String[] mand = value.split("\\s*-\\s*");
        for (int i = 0; i < mand.length; i++) {
            switch (mand[i]) {
                case "DEC":
                    isDcMAnd = true;
                    break;
                case "OOS":
                    isOosMAnd = true;
                    break;
                case "ITA":
                    isIaMAnd = true;
                    break;
                case "ITP":
                    isIpMAnd = true;
                    break;
                case "CUI":
                    isIMAnd = true;
                    break;
                case "CUC":
                    isCcMAnd = true;
                    break;
                case "SUY":
                    isSMAnd = true;
                    break;

                case "COA":
                    isCaMAnd = true;
                    break;
                case "DIA":
                    isDaMAnd = true;
                    break;
                case "TAS":
                    isTMAnd = true;
                    break;
                case "IMC":
                    isIcMAnd = true;
                    break;
                case "CUA":
                    isCuaMAnd = true;
                    break;
                case "CUR":
                    isCurMAnd = true;
                    break;
                case "SRR":
                    isSrrMAnd = true;
                    break;
                case "DIS":
                    isDisMAnd = true;
                    break;
                case "CNR":
                    isCnrMAnd = true;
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


//customer complaints

        float CusCountCount = CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
        if (CusCountCount > 0) {
            isCcDone = true;
        } else {
            isCcDone = false;
        }

        //Competitor activities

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

        // Credit note request
        float CreditNoteRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "CRN");
        if (CreditNoteRequestCount > 0) {
            isCnrDone = true;
        } else {
            isCnrDone = false;
        }

        //Scheduled return request
        float ReturnRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "SHWOI");
        if (ReturnRequestCount > 0) {
            isSrrDone= true;
        } else {
            isSrrDone = false;
        }

        //Dispute request
        float DisputeRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DSR");
        if (DisputeRequestCount > 0) {
            isDisDone=true;
        } else{
            isDisDone=false;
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
            ArrayList<CustomerSurveyHeaderDataModel> surveyDoneList1 = new ArrayList<>();
            surveyDoneList1.addAll(CustomerSurveyHeaderTableAdapter.getSurveyHeaderIsDone_anyone(transaction_id));
            if (surveyDoneList1.size() == 0) {
                return false;
            }
            else {
                return true;
            }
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
        if (mandatoryProductLocationList.size() != 0) {
            for (int i = 0; i < mandatoryProductLocationList.size(); i++) {
                ArrayList<InventoryHeaderDataModel> inventoryDoneList = new ArrayList<>();
                inventoryDoneList.addAll(InventoryLocationTable.getSingleDoneInvData(transaction_id, mandatoryProductLocationList.get(i).getCil_ID()));
                if (inventoryDoneList.size() == 0) {
                    return false;
                }
            }
        }else {
            String tranid = InventoryLocationTable.GetTransaction(transaction_id);
            if(tranid.equals("")){
                return false;
            }
        }
        return true;
    }

    private void showAlertDialogs(String title, String message, String positiveButtonText, String negativeButtonText) {
        AlertDialog.Builder builder = new AlertDialog.Builder(CustomerDetailNewActivity.this);
        builder.setTitle(title);
        builder.setMessage(message);
        builder.setPositiveButton(positiveButtonText, (dialogInterface, i) -> {
            proceedWithBackAction();
        });
        builder.setNegativeButton(negativeButtonText, (dialogInterface, i) -> {
            dialogInterface.dismiss();
        });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }

    private void proceedWithBackAction() {
        if (onCallEnabledAtLeastOnce.equals("Y")) {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerExit", CustomerDetailNewActivity.activity);
                dataSynchronizing.callAllOfflineData();
                Intent intent = new Intent(CustomerDetailNewActivity.this, NewCustomerListActivity.class);
                startActivity(intent);
                finish();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        } else {
            Intent intent = new Intent(CustomerDetailNewActivity.this, NewCustomerListActivity.class);
            startActivity(intent);
            finish();
        }
    }

    @Override
    public void Cancel() {
        exitCancel = "Y";
    }

    @Override
    public void overRideOnline(String cusId, String type, String radius, String currRadius) {
        sendOverrideApproval(cusId,type,radius,currRadius);
    }
    private void sendOverrideApproval(String cusId,String overrideType,String radius,String currRadius) {
        try {

            String feRadius = "";
            String feCurrRadius = "";
            String type="";
            if(overrideType.equals("B"))
                type="Barcode Scanning";
            else if(overrideType.equals("M"))
                type="Manual Selection";
            else if(overrideType.equals("G"))
                type="Geo Fencing";

            if(radius.equals(""))
                feRadius = "0";
            else
                feRadius = radius;

            if(feCurrRadius.equals(""))
                feCurrRadius = "0";
            else
                feCurrRadius = currRadius;


            String creditdays="";
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String creditAmountStr = "0";
            String usedcrlimit = "0";

            // Check network status
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + OverrideOnlineApprovalPHP)
                        .setTag(OverrideOnlineApprovalTag)
                        .setKeys(OverrideOnlineApprovalKeys)
                        .setValues(new String[]{"", StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), cusId, type,feRadius, feCurrRadius,creditAmountStr,usedcrlimit,creditdays,LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(overrideType)
                        .start();
            } else {
                // Handle no internet connection
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "","");
            }


        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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
        if (tasklist.size() > 0) {
            isTAvail = true;
        } else {
            isTAvail = false;
        }

//        //AssetTracking
//        ArrayList<CustomerCoolersDataModel> asset_list = CustomerCoolersTableAdapter.getListOfCoolers(customer_id);
//        if (asset_list.size() > 0) {
//            isAtAvail = true;
//        } else {
//            isAtAvail = false;
//        }

        //Survey
        ArrayList<CustomerSurveyDataModel> surveyList = CustomerSurveyTableAdapter.getSurveyheaderDetails(customer_id);
        if (surveyList.size() > 0) {
            isSAvail = true;
        } else {
            isSAvail = false;
        }


        //out of stock
        ArrayList<BrandDataModel> brand_list = BrandTableAdapter.getAllBrandsWithCompitetor();
        if (brand_list.size() > 0) {
            isOosAvail = true;
        } else {
            isOosAvail = false;
        }

        //customerInventory
        ArrayList<ProductLocationDataModel> inventoryList = ProductLocationMasterAdapter.getAllInvLocation(customer_id);
        ArrayList<OutOfStockDBModel> outOfStockRvTempLists = RouteItemsTableAdapter.getAllInventoryItemData(customer_id);
        if (inventoryList.size() > 0 && outOfStockRvTempLists.size() > 0) {
            isIAvail = true;
        } else {
            isIAvail = false;
        }

    }

    private void CustomerExit() {

        int isReturnApproval = ScheduledReturnTableAdapter.isPending(customer_id);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            registerReceiver(broadcast_reciever, new IntentFilter("customerExit"),Context.RECEIVER_NOT_EXPORTED);

        } else {
            registerReceiver(broadcast_reciever, new IntentFilter("customerExit"));

        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                    "", "start", null);
        } else {
            setMerchandiserDoneOrNot();
            setMasterDataAvailable();
            if (checkMandatory()[0].equals("Y")) {

                if (isReturnApproval <= 0) {
                    CustomerEndDialogNewFragment endDayDialog = new CustomerEndDialogNewFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("customer_name", customer_name);
                    bundle.putString("transaction_id", transaction_id);
                    bundle.putString("customer_arabic", customer_arabic);
                    endDayDialog.setArguments(bundle);
                    endDayDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.there_is_pending_data_in_approval), getResources().getString(R.string.ok),
                            "", "", null);
                }
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.complete_all_mandatory_data) + checkMandatory()[1], getResources().getString(R.string.ok),
                        "", "start", null);
            }

        }

    }

    private void CustomerStartCreditLimitExceed() {

        {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                dataSynchronizing.callAllOfflineData();
            } else
            {
                if (isCustomerScheduled.equals("N")) {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerDetailNewActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(false)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerDetailNewActivity.this)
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
                                    .with(CustomerDetailNewActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(false)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerDetailNewActivity.this)
                                    .show();
                        } else {
                            switch (cusStartType) {
                                case "M":

                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            startPopUp();
                                            break;
                                        } else {

                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    } else {
                                        startPopUp();
                                        break;
                                    }
                                case "B":

                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            callBarcodeForStartCustomer();
                                            break;
                                        } else {

                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    } else {
                                        callBarcodeForStartCustomer();
                                        break;
                                    }
                                case "G":
                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            compareGeoCodesForVerification();
                                            break;
                                        } else {

                                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("customer_name", customer_name);
                                            bundle.putString("customer_code", customer_code);
                                            bundle.putString("customer_arabic", customer_arabic);
                                            bundle.putString("transaction_count", transaction_count);
                                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                                            bundle.putString("currseq", String.valueOf(customersequence));
                                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                                            bundle.putString("Type", "JP");
                                            bundle.putString("transaction_id", transaction_id);
                                            manualStartFragment.setArguments(bundle);
                                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                                            break;
                                        }
                                    } else {
                                        compareGeoCodesForVerification();
                                        break;
                                    }
                            }
                            //  startPopUp();
                        }
                    }
                }
            }

        }
    }

    @TargetApi(Build.VERSION_CODES.O)
    private void getCusExpiry() {
        int IsExist = CustomerLicenseExpiryTable.IsExist(customer_id);
        if (IsExist != 0) {
            CustomerDataModel cusData = CustomerTableAdapter.getCusExpiry(customer_id);
            if (cusData.getEnableCusDocExpiryAlert().equals("Y")) {
                String AlertDays = cusData.getAlertDays();
                // Current date
                LocalDate currentDate = LocalDate.now();

                // Date in the format "DD-MMM-YYYY"
                String dateString = CustomerLicenseExpiryTable.getExpDate(customer_id); // Example date
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMM yyyy");
                LocalDate otherDate = LocalDate.parse(dateString, formatter);

                // Calculate the number of days between the two dates
                long daysBetween = ChronoUnit.DAYS.between(currentDate, otherDate);
                if (AlertDays.equals("") || AlertDays.equals("0")) {
                    CustomerStart();
                } else {
                    int days = (int) (Integer.parseInt(AlertDays) - daysBetween);
                    if (daysBetween < 0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Expiered), getResources().getString(R.string.ok),
                                "", "CusStart", null);
                    } else if (days >= 0) {

                        if (daysBetween > 0)
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.will_Expiered) + " " + daysBetween + " " + getResources().getString(R.string.days), getResources().getString(R.string.ok),
                                    "", "CusStart", null);
                        else
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Expire_today), getResources().getString(R.string.ok),
                                    "", "CusStart", null);
                    }
                }
            } else {
                CustomerStart();
            }
        } else {
            CustomerStart();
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
//                                            cvStart.setEnabled(false);
//                                            cvStart.setAlpha(0.5f);
//                                            cvExit.setEnabled(true);
//                                            cvExit.setAlpha(1.f);
                                            cvStart.setVisibility(View.GONE);
                                            cvExit.setVisibility(View.VISIBLE);

                                            dynamicArrayLists.get(1).setVisible(false);
                                            dynamicArrayLists.get(0).setVisible(false);
                                            dynamicArrayLists.get(10).setVisible(true);
                                            dynamicArrayLists.get(11).setVisible(true);
                                            dynamicArrayLists.get(4).setVisible(false);
                                            dynamicArrayLists.get(7).setVisible(false);
                                            dynamicArrayLists.get(8).setVisible(false);
                                            dynamicArrayLists.get(9).setVisible(false);
                                            dynamicArrayLists.get(12).setVisible(false);

                                            dynamicArrayLists.get(1).setEnable(false);
                                            dynamicArrayLists.get(0).setEnable(false);
                                            dynamicArrayLists.get(10).setEnable(true);
                                            dynamicArrayLists.get(11).setEnable(true);
                                            dynamicArrayLists.get(4).setEnable(false);
                                            dynamicArrayLists.get(7).setEnable(false);
                                            dynamicArrayLists.get(8).setEnable(false);
                                            dynamicArrayLists.get(9).setEnable(false);
                                            dynamicArrayLists.get(12).setEnable(false);


                                            //dynamicArrayLists.get(6).setVisible(false);

//                cvOrderRequest.setEnabled(false);
//                cvOrderRequest.setAlpha(0.5f);
//                cvSalesJob.setEnabled(false);
//                cvSalesJob.setAlpha(0.5f);
//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);

//                cvKPI.setEnabled(false);
//                cvKPI.setAlpha(0.5f);
//                cvMerchandising.setAlpha(0.5f);
//                cvMerchOthers.setAlpha(0.5f);
//                cvMerchandising.setEnabled(false);
//                cvMerchOthers.setEnabled(false);


                                            if (custype.equals("CS")) {

                                                dynamicArrayLists.get(2).setVisible(false);
                                                dynamicArrayLists.get(3).setVisible(false);

                                                dynamicArrayLists.get(2).setEnable(false);
                                                dynamicArrayLists.get(3).setEnable(false);


//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                                            } else {
                                                if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                                                    if (cusData.getIsAR().equals("Y")) {
                                                        dynamicArrayLists.get(2).setVisible(true);
                                                        dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                                                    } else {
                                                        dynamicArrayLists.get(2).setVisible(false);
                                                        dynamicArrayLists.get(2).setEnable(false);
                                                    }}
                                                else {
                                                    dynamicArrayLists.get(2).setVisible(false);
                                                    dynamicArrayLists.get(2).setEnable(false);}

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                                            }
                                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                                                if (cusData.getIsAdvPayment().equals("Y")) {
                                                    dynamicArrayLists.get(3).setVisible(true);
                                                    dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                                                } else {
                                                    dynamicArrayLists.get(3).setVisible(false);
                                                    dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                                                }}
                                            else {
                                                dynamicArrayLists.get(3).setVisible(false);
                                                dynamicArrayLists.get(3).setEnable(false);
                                            }

                                        }

                                        if (cusData.getCustCategoryType().equals("NC")) {
                                            dynamicArrayLists.get(1).setVisible(false);
                                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                                        } else {
                                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                                if (cusData.getIsSalesOrder().equals("Y")) {
                                                    dynamicArrayLists.get(1).setVisible(true);
                                                    dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                                                } else {
                                                    dynamicArrayLists.get(1).setVisible(false);
                                                    dynamicArrayLists.get(1).setEnable(false);
                                                }
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                                            }
                                            else {
                                                dynamicArrayLists.get(1).setVisible(false);
                                                dynamicArrayLists.get(1).setEnable(false);
                                            }

                                        }


                                    }
                                    else {
//                                        cvStart.setEnabled(false);
//                                        cvStart.setAlpha(0.5f);
//                                        cvExit.setEnabled(true);
//                                        cvExit.setAlpha(1.f);

                                        cvStart.setVisibility(View.GONE);
                                        cvExit.setVisibility(View.VISIBLE);
                                        //dynamicArrayLists.get(6).setEnable(true);
                                        dynamicArrayLists.get(10).setVisible(true);
                                        dynamicArrayLists.get(11).setVisible(true);
                                        dynamicArrayLists.get(10).setEnable(true);
                                        dynamicArrayLists.get(11).setEnable(true);

//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);
//                cvKPI.setEnabled(true);
//                cvKPI.setAlpha(1.f);
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                            if (cusData.getIsSalesOrder().equals("Y")) {
                                                dynamicArrayLists.get(1).setVisible(true);
                                                dynamicArrayLists.get(1).setEnable(true);

//                    cvOrderRequest.setAlpha(1.f);
//                    cvOrderRequest.setEnabled(true);
                                            } else {
                                                dynamicArrayLists.get(1).setVisible(false);
                                                dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setAlpha(0.5f);
//                    cvOrderRequest.setEnabled(false);
                                            }}
                                        else {
                                            dynamicArrayLists.get(1).setVisible(false);
                                            dynamicArrayLists.get(1).setEnable(false);}
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {

                                            if (cusData.getIsSalesJob().equals("Y")) {
                                                if(LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                                    dynamicArrayLists.get(0).setVisible(true);
                                                    dynamicArrayLists.get(0).setEnable(true);
                                                }
                                                else {
                                                    dynamicArrayLists.get(0).setVisible(false);
                                                    dynamicArrayLists.get(0).setEnable(false);
                                                }

//                    cvSalesJob.setAlpha(1.f);
//                    cvSalesJob.setEnabled(true);
                                            } else {
                                                dynamicArrayLists.get(0).setVisible(false);
                                                dynamicArrayLists.get(0).setEnable(false);

//                    cvSalesJob.setAlpha(0.5f);
//                    cvSalesJob.setEnabled(false);
                                            }
                                        }else {
                                            dynamicArrayLists.get(0).setVisible(false);
                                            dynamicArrayLists.get(0).setEnable(false);
                                        }

                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")) {

                                            if (cusData.getIsMerchandising().equals("Y")) {
                                                dynamicArrayLists.get(4).setVisible(true);
                                                dynamicArrayLists.get(4).setEnable(true);
                                                //dynamicArrayLists.get(5).setEnable(true);

                                                //dynamicArrayLists.get(5).setVisible(true);
//                    cvMerchandising.setAlpha(1.f);
//                    cvMerchOthers.setAlpha(1.f);
//                    cvMerchandising.setEnabled(true);
//                    cvMerchOthers.setEnabled(true);
                                            } else {
                                                dynamicArrayLists.get(4).setVisible(false);
                                                dynamicArrayLists.get(4).setEnable(false);
                                            }
                                            //dynamicArrayLists.get(5).setEnable(false);

                                            //dynamicArrayLists.get(5).setVisible(false);
//                    cvMerchandising.setAlpha(0.5f);
//                    cvMerchOthers.setAlpha(0.5f);
//                    cvMerchandising.setEnabled(false);
//                    cvMerchOthers.setEnabled(false);

                                        }
                                        else {
                                            dynamicArrayLists.get(4).setVisible(false);
                                            dynamicArrayLists.get(4).setEnable(false);
                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y")) {

                                            if (cusData.getIsActivityManagement().equals("Y")) {
                                                dynamicArrayLists.get(5).setVisible(true);
                                                dynamicArrayLists.get(5).setEnable(true);

                                            } else {
                                                dynamicArrayLists.get(5).setVisible(false);
                                                dynamicArrayLists.get(5).setEnable(false);
                                            }
                                        }
                                        else {
                                            dynamicArrayLists.get(5).setVisible(false);
                                            dynamicArrayLists.get(5).setEnable(false);
                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y")) {

                                            if (cusData.getIsCustomerService().equals("Y")) {
                                                dynamicArrayLists.get(6).setVisible(true);
                                                dynamicArrayLists.get(6).setEnable(true);

                                            } else {
                                                dynamicArrayLists.get(6).setVisible(false);
                                                dynamicArrayLists.get(6).setEnable(false);
                                            }
                                        }
                                        else {
                                            dynamicArrayLists.get(6).setVisible(false);
                                            dynamicArrayLists.get(6).setEnable(false);
                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("7").equals("Y")) {

                                            if (cusData.getIsFS().equals("Y")) {
                                                dynamicArrayLists.get(7).setVisible(true);
                                                dynamicArrayLists.get(7).setEnable(true);

                                            } else {
                                                dynamicArrayLists.get(7).setVisible(false);
                                                dynamicArrayLists.get(7).setEnable(false);

                                            }
                                        }
                                        else {
                                            dynamicArrayLists.get(7).setVisible(false);
                                            dynamicArrayLists.get(7).setEnable(false);

                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("8").equals("Y")) {

                                            if (cusData.getIs_coupon().equals("Y")) {
                                                dynamicArrayLists.get(8).setVisible(true);
                                                dynamicArrayLists.get(8).setEnable(true);

                                            }
                                            else
                                            {
                                                dynamicArrayLists.get(8).setVisible(false);
                                                dynamicArrayLists.get(8).setEnable(false);

                                            }
                                        }
                                        else
                                        {
                                            dynamicArrayLists.get(8).setVisible(false);
                                            dynamicArrayLists.get(8).setEnable(false);

                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("9").equals("Y")) {

                                            if (cusData.getEnableInsight().equals("Y")) {
                                                dynamicArrayLists.get(9).setVisible(true);
                                                dynamicArrayLists.get(9).setEnable(true);

                                            }
                                            else
                                            {
                                                dynamicArrayLists.get(9).setVisible(false);
                                                dynamicArrayLists.get(9).setEnable(false);

                                            }
                                        }
                                        else
                                        {
                                            dynamicArrayLists.get(9).setVisible(false);
                                            dynamicArrayLists.get(9).setEnable(false);

                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("12").equals("Y")) {

                                            if (cusData.getIs_BottleReturn().equals("Y")) {
                                                dynamicArrayLists.get(12).setVisible(true);
                                                dynamicArrayLists.get(12).setEnable(true);

                                            }
                                            else
                                            {
                                                dynamicArrayLists.get(12).setVisible(false);
                                                dynamicArrayLists.get(12).setEnable(false);

                                            }
                                        }
                                        else
                                        {
                                            dynamicArrayLists.get(12).setVisible(false);
                                            dynamicArrayLists.get(12).setEnable(false);

                                        }
                                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {

                                            if (cusData.getRcs_EnableAsset().equals("Y")) {
                                                dynamicArrayLists.get(13).setVisible(true);
                                                dynamicArrayLists.get(13).setEnable(true);

                                            }
                                            else
                                            {
                                                dynamicArrayLists.get(13).setVisible(false);
                                                dynamicArrayLists.get(13).setEnable(false);

                                            }
                                        }
                                        else
                                        {
                                            dynamicArrayLists.get(13).setVisible(false);
                                            dynamicArrayLists.get(13).setEnable(false);

                                        }
                                        //cvArCollection.setAlpha(1.f);


                                        //   cvInventory.setAlpha(1.f);

                                        //cvAdvancePayment.setAlpha(1.f);



                                        //cvArCollection.setEnabled(true);


//                cvInventory.setEnabled(true);

                                        //cvAdvancePayment.setEnabled(true);
                                        if (custype.equals("CS")) {
                                            dynamicArrayLists.get(2).setVisible(false);
                                            dynamicArrayLists.get(3).setVisible(false);
                                            dynamicArrayLists.get(2).setEnable(false);
                                            dynamicArrayLists.get(3).setEnable(false);

//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                                        } else {
                                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                                                if (cusData.getIsAR().equals("Y")) {
                                                    dynamicArrayLists.get(2).setVisible(true);
                                                    dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                                                } else {
                                                    dynamicArrayLists.get(2).setVisible(false);
                                                    dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                                                }
                                            }
                                            else {
                                                dynamicArrayLists.get(2).setVisible(false);
                                                dynamicArrayLists.get(2).setEnable(false);
                                            }
                                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {


                                                if (cusData.getIsAdvPayment().equals("Y")) {
                                                    dynamicArrayLists.get(3).setVisible(true);
                                                    dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                                                } else {
                                                    dynamicArrayLists.get(3).setVisible(false);
                                                    dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                                                }}
                                            else {
                                                dynamicArrayLists.get(3).setVisible(false);
                                                dynamicArrayLists.get(3).setEnable(false);
                                            }

                                        }


                                        if (cusData.getCustCategoryType().equals("NC")) {
                                            dynamicArrayLists.get(1).setVisible(false);
                                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                                        } else {
                                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                                if (cusData.getIsSalesOrder().equals("Y")) {
                                                    dynamicArrayLists.get(1).setVisible(true);
                                                    dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                                                } else {
                                                    dynamicArrayLists.get(1).setVisible(false);
                                                    dynamicArrayLists.get(1).setEnable(false);

//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                                                }}
                                            else {
                                                dynamicArrayLists.get(1).setVisible(false);
                                                dynamicArrayLists.get(1).setEnable(false);
                                            }

                                        }
                                    }
                                    dynamicHomeAdaptor.updateList(filterByVisibility());
//                                        if (!isHold.equals("") && isHold.equals("Y")) {
//                                            cvStart.setAlpha(0.5f);
//                                            cvOrderRequest.setAlpha(0.5f);
//                                            cvSalesJob.setAlpha(0.5f);
//                                            cvMerchandising.setAlpha(0.5f);
//                                            cvMerchOthers.setAlpha(0.5f);
//                                            //cvArCollection.setAlpha(1.f);
//                                            cvProfile.setAlpha(0.5f);
//                                            cvExit.setAlpha(1.f);
//                                            // cvInventory.setAlpha(0.5f);
//                                            cvKPI.setAlpha(0.5f);
//                                            //cvAdvancePayment.setAlpha(1.f);
//                                            cvOrderRequest.setEnabled(false);
//                                            cvSalesJob.setEnabled(false);
//                                            cvMerchandising.setEnabled(false);
//                                            cvMerchOthers.setEnabled(false);
//                                            //cvArCollection.setEnabled(true);
//                                            cvProfile.setEnabled(false);
//                                            cvExit.setEnabled(true);
//                                            //  cvInventory.setEnabled(false);
//                                            cvKPI.setEnabled(false);
//                                            //cvAdvancePayment.setEnabled(true);
//                                            if (custype.equals("CS")) {
//                                                cvAdvancePayment.setAlpha(0.5f);
//                                                cvArCollection.setAlpha(0.5f);
//                                                cvAdvancePayment.setEnabled(false);
//                                                cvArCollection.setEnabled(false);
//                                            } else {
//
//                                                if (cusData.getIsAdvPayment().equals("Y")) {
//                                                    cvAdvancePayment.setAlpha(1.f);
//                                                    cvAdvancePayment.setEnabled(true);
//                                                } else {
//                                                    cvAdvancePayment.setAlpha(0.5f);
//                                                    cvAdvancePayment.setEnabled(false);
//                                                }
//                                                if (cusData.getIsAR().equals("Y")) {
//                                                    cvArCollection.setAlpha(1.f);
//                                                    cvArCollection.setEnabled(true);
//                                                } else {
//                                                    cvArCollection.setAlpha(0.5f);
//                                                    cvArCollection.setEnabled(false);
//                                                }
//                                            }
//
//                                            if (cusData.getCustCategoryType().equals("NC")) {
//                                                cvOrderRequest.setEnabled(false);
//                                                cvOrderRequest.setAlpha(0.5f);
//                                            } else {
//                                                if (cusData.getIsSalesOrder().equals("Y")) {
//                                                    cvOrderRequest.setEnabled(true);
//                                                    cvOrderRequest.setAlpha(1.0f);
//                                                } else {
//                                                    cvOrderRequest.setEnabled(false);
//                                                    cvOrderRequest.setAlpha(0.5f);
//                                                }
//                                            }
//                                        }
//                                        else {
//                                            cvStart.setAlpha(0.5f);
//
//
//                                            if (cusData.getIsSalesOrder().equals("Y")) {
//                                                cvOrderRequest.setEnabled(true);
//                                                cvOrderRequest.setAlpha(1.0f);
//                                            } else {
//                                                cvOrderRequest.setEnabled(false);
//                                                cvOrderRequest.setAlpha(0.5f);
//                                            }
//
//                                            //cvArCollection.setAlpha(1.f);
//                                            cvProfile.setAlpha(1.f);
//                                            cvExit.setAlpha(1.f);
//                                            //  cvInventory.setAlpha(1.f);
//                                            cvKPI.setAlpha(1.f);
//                                            //cvAdvancePayment.setAlpha(1.f);
//
//
//                                            if (cusData.getIsSalesJob().equals("Y")) {
//                                                cvSalesJob.setAlpha(1.f);
//                                                cvSalesJob.setEnabled(true);
//                                            } else {
//                                                cvSalesJob.setAlpha(0.5f);
//                                                cvSalesJob.setEnabled(false);
//                                            }
//
//                                            if (cusData.getIsMerchandising().equals("Y")) {
//                                                cvMerchandising.setEnabled(true);
//                                                cvMerchOthers.setEnabled(true);
//                                                cvMerchandising.setAlpha(1.f);
//                                                cvMerchOthers.setAlpha(1.f);
//                                            } else {
//                                                cvMerchandising.setEnabled(false);
//                                                cvMerchOthers.setEnabled(false);
//                                                cvMerchandising.setAlpha(0.5f);
//                                                cvMerchOthers.setAlpha(0.5f);
//                                            }
//
//
//                                            //cvArCollection.setEnabled(true);
//                                            cvProfile.setEnabled(true);
//                                            cvExit.setEnabled(true);
//                                            //  cvInventory.setEnabled(true);
//                                            cvKPI.setEnabled(true);
//                                            //cvAdvancePayment.setEnabled(true);
//                                            if (custype.equals("CS")) {
//                                                cvAdvancePayment.setAlpha(0.5f);
//                                                cvArCollection.setAlpha(0.5f);
//                                                cvAdvancePayment.setEnabled(false);
//                                                cvArCollection.setEnabled(false);
//                                            } else {
//                                                if (cusData.getIsAdvPayment().equals("Y")) {
//                                                    cvAdvancePayment.setAlpha(1.f);
//                                                    cvAdvancePayment.setEnabled(true);
//                                                } else {
//                                                    cvAdvancePayment.setAlpha(0.5f);
//                                                    cvAdvancePayment.setEnabled(false);
//                                                }
//                                                if (cusData.getIsAR().equals("Y")) {
//                                                    cvArCollection.setAlpha(1.f);
//                                                    cvArCollection.setEnabled(true);
//                                                } else {
//                                                    cvArCollection.setAlpha(0.5f);
//                                                    cvArCollection.setEnabled(false);
//                                                }
//                                            }
//
//                                            if (cusData.getCustCategoryType().equals("NC")) {
//                                                cvOrderRequest.setEnabled(false);
//                                                cvOrderRequest.setAlpha(0.5f);
//                                            } else {
//                                                if (cusData.getIsSalesOrder().equals("Y")) {
//                                                    cvOrderRequest.setEnabled(true);
//                                                    cvOrderRequest.setAlpha(1.0f);
//                                                } else {
//                                                    cvOrderRequest.setEnabled(false);
//                                                    cvOrderRequest.setAlpha(0.5f);
//                                                }
//                                            }
//                                        }

//                                        showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
//                                                "", "start", null);
                                    //    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

                                    } else {
                                        registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

                                    }

                                    CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
                                    if (status1.isConnected() != null) {
                                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                                        dataSynchronizing.callAllOfflineData();
                                    }
                                    else {

                                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();
                                    }
                                }
                                if (logFile != null) {
                                    logFile.generateHeadLineLog("Customer start");
                                    logFile.generateKeyValueLog("CustomerID", customer_id);
                                    logFile.generateKeyValueLog("CustomerName", customer_name);
                                    logFile.generateKeyValueLog("customer_arabic", customer_arabic);
                                    logFile.generateKeyValueLog("TransactionId", transaction_id);
                                    logFile.generateKeyValueLog("Total transaction", String.valueOf(transaction_count));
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
                        ManualStartConfirmNewFragment manualStartConfirmFragment = new ManualStartConfirmNewFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("customer_name", customer_name);
                        bundle.putString("radius", "");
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
    public void normalStart() {
        startPopUp();
    }

    public void manualStart() {
//        ManualStartReasonFragment manualStartReasonFragment = new ManualStartReasonFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("customer_id", customer_id);
//        bundle.putString("customer_name", customer_name);
//        bundle.putString("transaction_count", transaction_count);
//        manualStartReasonFragment.setArguments(bundle);
//        manualStartReasonFragment.show(getSupportFragmentManager(), "ManualStart");
        NoTransactionReasonCusNewFragment manualStartFragment = new NoTransactionReasonCusNewFragment();
        Bundle bundle = new Bundle();
        bundle.putString("customer_id", customer_id);
        bundle.putString("customer_name", customer_name);
        bundle.putString("customer_code", customer_code);
        bundle.putString("customer_arabic", customer_arabic);
        bundle.putString("transaction_count", transaction_count);
        bundle.putString("message", getResources().getString(R.string.Please_select_a_reason_for_manual_start));
        bundle.putString("reasonType", "M");
        bundle.putString("Type", "MS");
        bundle.putString("isSch", isCustomerScheduled);
        manualStartFragment.setArguments(bundle);
        manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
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
        try {
            if (geoData.getLatLong().length() > 0 && customerGeoCode.length() == 0 && isCustomerLocNeeded.equals("Y")) {
                CustomerTableAdapter.updateGeoCode(customer_id, geoData.getLatLong(), geoData.getAddress());
                customToastCall(getResources().getString(R.string.Customer_GeoCode_Updated), false, 2);
            }
        }
        catch (Exception e){
            CustomerTableAdapter.updateGeoCode(customer_id, "25.287918,55.368614", "Baghdad Street - Al Nahda - Al Nahda 2 - Dubai - United Arab Emirates");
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
//                    cvStart.setEnabled(false);
//                    cvStart.setAlpha(0.5f);
//                    cvExit.setEnabled(true);
//                    cvExit.setAlpha(1.f);
                    cvStart.setVisibility(View.GONE);
                    cvExit.setVisibility(View.VISIBLE);


                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(10).setVisible(true);
                    dynamicArrayLists.get(11).setVisible(true);
                    dynamicArrayLists.get(4).setVisible(false);
                    dynamicArrayLists.get(5).setVisible(false);
                    dynamicArrayLists.get(6).setVisible(false);
                    dynamicArrayLists.get(7).setVisible(false);
                    dynamicArrayLists.get(8).setVisible(false);
                    dynamicArrayLists.get(9).setVisible(false);
                    dynamicArrayLists.get(12).setVisible(false);

                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(10).setEnable(true);
                    dynamicArrayLists.get(11).setEnable(true);
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicArrayLists.get(5).setEnable(false);
                    dynamicArrayLists.get(6).setEnable(false);
                    dynamicArrayLists.get(7).setEnable(false);
                    dynamicArrayLists.get(8).setEnable(false);
                    dynamicArrayLists.get(9).setEnable(false);
                    dynamicArrayLists.get(12).setEnable(false);



//                cvOrderRequest.setEnabled(false);
//                cvOrderRequest.setAlpha(0.5f);
//                cvSalesJob.setEnabled(false);
//                cvSalesJob.setAlpha(0.5f);
//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);

//                cvKPI.setEnabled(false);
//                cvKPI.setAlpha(0.5f);
//                cvMerchandising.setAlpha(0.5f);
//                cvMerchOthers.setAlpha(0.5f);
//                cvMerchandising.setEnabled(false);
//                cvMerchOthers.setEnabled(false);


                    if (custype.equals("CS")) {
                        dynamicArrayLists.get(2).setVisible(false);
                        dynamicArrayLists.get(3).setVisible(false);

                        dynamicArrayLists.get(2).setEnable(false);
                        dynamicArrayLists.get(3).setEnable(false);

//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                    } else {
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                            if (cusData.getIsAR().equals("Y")) {
                                dynamicArrayLists.get(2).setVisible(true);
                                dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                            }}
                        else {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                            if (cusData.getIsAdvPayment().equals("Y")) {
                                dynamicArrayLists.get(3).setVisible(true);
                                dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                            }}
                        else {
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                        }


                    }

                    if (cusData.getCustCategoryType().equals("NC")) {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                    } else {
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                            if (cusData.getIsSalesOrder().equals("Y")) {
                                dynamicArrayLists.get(1).setVisible(true);
                                dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                        }
                        else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                        }

                    }


                }
                else {
//                    cvStart.setEnabled(false);
//                    cvStart.setAlpha(0.5f);
//                    cvExit.setEnabled(true);
//                    cvExit.setAlpha(1.f);
                    cvStart.setVisibility(View.GONE);
                    cvExit.setVisibility(View.VISIBLE);
                    //dynamicArrayLists.get(6).setEnable(true);
                    dynamicArrayLists.get(10).setVisible(true);
                    dynamicArrayLists.get(11).setVisible(true);
                    dynamicArrayLists.get(10).setEnable(true);
                    dynamicArrayLists.get(11).setEnable(true);

//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);
//                cvKPI.setEnabled(true);
//                cvKPI.setAlpha(1.f);
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                        if (cusData.getIsSalesOrder().equals("Y")) {
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(1).setEnable(true);

//                    cvOrderRequest.setAlpha(1.f);
//                    cvOrderRequest.setEnabled(true);
                        } else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setAlpha(0.5f);
//                    cvOrderRequest.setEnabled(false);
                        }}
                    else {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);}
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {


                        if (cusData.getIsSalesJob().equals("Y")) {
                            if(LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                dynamicArrayLists.get(0).setVisible(true);
                                dynamicArrayLists.get(0).setEnable(true);
                            }
                            else {
                                dynamicArrayLists.get(0).setVisible(false);
                                dynamicArrayLists.get(0).setEnable(false);
                            }

//                    cvSalesJob.setAlpha(1.f);
//                    cvSalesJob.setEnabled(true);
                        } else {
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(0).setEnable(false);

//                    cvSalesJob.setAlpha(0.5f);
//                    cvSalesJob.setEnabled(false);
                        }
                    }
                    else {
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(0).setEnable(false);
                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")) {

                        if (cusData.getIsMerchandising().equals("Y")) {
                            dynamicArrayLists.get(4).setVisible(true);
                            dynamicArrayLists.get(4).setEnable(true);
                            // dynamicArrayLists.get(5).setEnable(true);

                            //dynamicArrayLists.get(5).setVisible(true);
//                    cvMerchandising.setAlpha(1.f);
//                    cvMerchOthers.setAlpha(1.f);
//                    cvMerchandising.setEnabled(true);
//                    cvMerchOthers.setEnabled(true);
                        } else {
                            dynamicArrayLists.get(4).setVisible(false);
                            dynamicArrayLists.get(4).setEnable(false);
                        }
                        //dynamicArrayLists.get(5).setEnable(false);

                        //dynamicArrayLists.get(5).setVisible(false);
//                    cvMerchandising.setAlpha(0.5f);
//                    cvMerchOthers.setAlpha(0.5f);
//                    cvMerchandising.setEnabled(false);
//                    cvMerchOthers.setEnabled(false);

                    }
                    else {
                        dynamicArrayLists.get(4).setVisible(false);
                        dynamicArrayLists.get(4).setEnable(false);
                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y")) {

                        if (cusData.getIsActivityManagement().equals("Y")) {
                            dynamicArrayLists.get(5).setVisible(true);
                            dynamicArrayLists.get(5).setEnable(true);

                        } else {
                            dynamicArrayLists.get(5).setVisible(false);
                            dynamicArrayLists.get(5).setEnable(false);
                        }
                    }
                    else {
                        dynamicArrayLists.get(5).setVisible(false);
                        dynamicArrayLists.get(5).setEnable(false);
                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y")) {

                        if (cusData.getIsCustomerService().equals("Y")) {
                            dynamicArrayLists.get(6).setVisible(true);
                            dynamicArrayLists.get(6).setEnable(true);

                        } else {
                            dynamicArrayLists.get(6).setVisible(false);
                            dynamicArrayLists.get(6).setEnable(false);
                        }
                    }
                    else {
                        dynamicArrayLists.get(6).setVisible(false);
                        dynamicArrayLists.get(6).setEnable(false);
                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("7").equals("Y")) {

                        if (cusData.getIsFS().equals("Y")) {
                            dynamicArrayLists.get(7).setVisible(true);
                            dynamicArrayLists.get(7).setEnable(true);

                        }
                        else
                        {
                            dynamicArrayLists.get(7).setVisible(false);
                            dynamicArrayLists.get(7).setEnable(false);

                        }}
                    else {
                        dynamicArrayLists.get(7).setVisible(false);
                        dynamicArrayLists.get(7).setEnable(false);
                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("8").equals("Y")) {

                        if (cusData.getIs_coupon().equals("Y")) {
                            dynamicArrayLists.get(8).setVisible(true);
                            dynamicArrayLists.get(8).setEnable(true);

                        }
                        else
                        {
                            dynamicArrayLists.get(8).setVisible(false);
                            dynamicArrayLists.get(8).setEnable(false);

                        }
                    }
                    else
                    {
                        dynamicArrayLists.get(8).setVisible(false);
                        dynamicArrayLists.get(8).setEnable(false);

                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("9").equals("Y")) {

                        if (cusData.getEnableInsight().equals("Y")) {
                            dynamicArrayLists.get(9).setVisible(true);
                            dynamicArrayLists.get(9).setEnable(true);

                        }
                        else
                        {
                            dynamicArrayLists.get(9).setVisible(false);
                            dynamicArrayLists.get(9).setEnable(false);

                        }
                    }
                    else
                    {
                        dynamicArrayLists.get(9).setVisible(false);
                        dynamicArrayLists.get(9).setEnable(false);

                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("12").equals("Y")) {

                        if (cusData.getIs_BottleReturn().equals("Y")) {
                            dynamicArrayLists.get(12).setVisible(true);
                            dynamicArrayLists.get(12).setEnable(true);

                        }
                        else
                        {
                            dynamicArrayLists.get(12).setVisible(false);
                            dynamicArrayLists.get(12).setEnable(false);

                        }
                    }
                    else
                    {
                        dynamicArrayLists.get(12).setVisible(false);
                        dynamicArrayLists.get(12).setEnable(false);

                    }
                    if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {

                        if (cusData.getRcs_EnableAsset().equals("Y")) {
                            dynamicArrayLists.get(13).setVisible(true);
                            dynamicArrayLists.get(13).setEnable(true);

                        }
                        else
                        {
                            dynamicArrayLists.get(13).setVisible(false);
                            dynamicArrayLists.get(13).setEnable(false);

                        }
                    }
                    else
                    {
                        dynamicArrayLists.get(12).setVisible(false);
                        dynamicArrayLists.get(12).setEnable(false);

                    }
                    //cvArCollection.setAlpha(1.f);


                    //   cvInventory.setAlpha(1.f);

                    //cvAdvancePayment.setAlpha(1.f);



                    //cvArCollection.setEnabled(true);


//                cvInventory.setEnabled(true);

                    //cvAdvancePayment.setEnabled(true);
                    if (custype.equals("CS")) {
                        dynamicArrayLists.get(2).setVisible(false);
                        dynamicArrayLists.get(3).setVisible(false);
                        dynamicArrayLists.get(2).setEnable(false);
                        dynamicArrayLists.get(3).setEnable(false);

//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                    } else {
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                            if (cusData.getIsAR().equals("Y")) {
                                dynamicArrayLists.get(2).setVisible(true);
                                dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                            }}
                        else {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                            if (cusData.getIsAdvPayment().equals("Y")) {
                                dynamicArrayLists.get(3).setVisible(true);
                                dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                            }}
                        else {
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);

                        }

                    }


                    if (cusData.getCustCategoryType().equals("NC")) {
                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                    } else {
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                            if (cusData.getIsSalesOrder().equals("Y")) {
                                dynamicArrayLists.get(1).setVisible(true);
                                dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                        }
                        else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                        }


                    }
                }
                dynamicHomeAdaptor.updateList(filterByVisibility());
                RecentOrderDeliveryHeaderTableAdapter.updateOpentoNotDelivered(customer_id);
//                showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
//                        "", "start", null);



                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

                }
                CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
                if (status1.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                }
                else {

                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();
                }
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
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel, String key, String pass,ArrayList<ReasonModel> reasonModel2) {
        //  rl_on_call_layout.setVisibility(View.INVISIBLE);
        StartTime= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_SS);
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
        if (cusStartType.equals("G")) {
            model.setIsoutsidefence("Y");
        } else {
            model.setIsoutsidefence("N");
        }
        model.setSel_override_key(key);
        model.setSel_override_pass(pass);
        try {
            if (geoData.getLatLong().length() > 0 && customerGeoCode.length() == 0 && isCustomerLocNeeded.equals("Y")) {
                CustomerTableAdapter.updateGeoCode(customer_id, geoData.getLatLong(), geoData.getAddress());
                customToastCall("Customer GeoCode updated", false, 2);
            }
        }
        catch (Exception e){
            CustomerTableAdapter.updateGeoCode(customer_id, "25.287918,55.368614", "Baghdad Street - Al Nahda - Al Nahda 2 - Dubai - United Arab Emirates");
        }

        /// isCustomerScheduled if the customer is Scheduled or not
        if (isCustomerScheduled.equals("N")) {
            if (reasonModel.size() > 0) {
                model.setCus_start_reason_id(reasonModel.get(0).getId());
            } else {
                model.setCus_start_reason_id("");
            }
            //Commented by minsha 31-Mar-2024
//          model.setCus_unsch_start("Y");
            model.setCus_unsch_start("N");
        } else {
            model.setCus_start_reason_id("");
//          model.setCus_unsch_start("N");
            model.setCus_unsch_start("Y");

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

        if (isCustomerScheduled.equals("N") && startType.equals("UP")) {
            StartEndDayProcessSharedPref.setPkeyForNonSchStart("");
        }
        if (Pkey == 0 && StartEndDayProcessSharedPref.getPkeyForNonSchStart().length() == 0 && isCustomerScheduled.equals("N")) {
            if(!startType.equals("UP")) {
                Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);
            }
//            else {
//                Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);
//            }
            // tvlocaccuracy.setText(model.getGeo_loc_accuracy());

            if (isCustomerScheduled.equals("N")) {
                StartEndDayProcessSharedPref.setPkeyForNonSchStart(String.valueOf(Pkey));
            }
            switch (cusStartType) {
                case "M":
//                                            startPopUp();
//                                            break;
                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                        if (customersequence <= (lastvisitseq + 1)) {
                            startPopUp();
                            break;
                        } else {

                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("customer_name", customer_name);
                            bundle.putString("customer_code", customer_code);
                            bundle.putString("customer_arabic", customer_arabic);
                            bundle.putString("transaction_count", transaction_count);
                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                            bundle.putString("currseq", String.valueOf(customersequence));
                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                            bundle.putString("Type", "JP");
                            bundle.putString("transaction_id", transaction_id);
                            manualStartFragment.setArguments(bundle);
                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                            break;
                        }
                    }
                    else {
                        startPopUp();
                        break;
                    }
                case "B":
//                                            callBarcodeForStartCustomer();
//                                            break;
                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                        if (customersequence <= (lastvisitseq + 1)) {
                            callBarcodeForStartCustomer();
                            break;
                        } else {

                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("customer_name", customer_name);
                            bundle.putString("customer_code", customer_code);
                            bundle.putString("customer_arabic", customer_arabic);
                            bundle.putString("transaction_count", transaction_count);
                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                            bundle.putString("currseq", String.valueOf(customersequence));
                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                            bundle.putString("Type", "JP");
                            bundle.putString("transaction_id", transaction_id);
                            manualStartFragment.setArguments(bundle);
                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                            break;
                        }
                    }
                    else {
                        callBarcodeForStartCustomer();
                        break;
                    }
                case "G":
                    if(LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                        if (customersequence <= (lastvisitseq + 1)) {
                            compareGeoCodesForVerification();
                            break;
                        } else {

                            //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                            NoTransactionReasonForSequenceoverrideNew manualStartFragment = new NoTransactionReasonForSequenceoverrideNew();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("customer_name", customer_name);
                            bundle.putString("customer_code", customer_code);
                            bundle.putString("customer_arabic", customer_arabic);
                            bundle.putString("transaction_count", transaction_count);
                            bundle.putString("prevseq", String.valueOf(lastvisitseq));
                            bundle.putString("currseq", String.valueOf(customersequence));
                            bundle.putString("message", getResources().getString(R.string.Customer_sequence_order_is_changed));
                            bundle.putString("Type", "JP");
                            bundle.putString("transaction_id", transaction_id);
                            manualStartFragment.setArguments(bundle);
                            manualStartFragment.show(getSupportFragmentManager(), "ManualStart");
                            break;
                        }
                    }
                    else {
                        compareGeoCodesForVerification();
                        break;
                    }
            }
        }
        else if (Pkey > 0 && StartEndDayProcessSharedPref.getPkeyForNonSchStart().length() > 0 && isCustomerScheduled.equals("N")) {
            String reasonID = "";
            if (model.getCus_start_reason_id().isEmpty() || model.getCus_start_reason_id().length() == 0) {
                reasonID = "";
            }else {
                reasonID = reasonModel.get(0).getId();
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
//                        cvStart.setEnabled(false);
//                        cvStart.setAlpha(0.5f);
//                        cvExit.setEnabled(true);
//                        cvExit.setAlpha(1.f);
                        cvStart.setVisibility(View.GONE);
                        cvExit.setVisibility(View.VISIBLE);

                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(10).setVisible(true);
                        dynamicArrayLists.get(11).setVisible(true);
                        dynamicArrayLists.get(4).setVisible(false);
                        dynamicArrayLists.get(5).setVisible(false);
                        dynamicArrayLists.get(6).setVisible(false);
                        dynamicArrayLists.get(7).setVisible(false);
                        dynamicArrayLists.get(8).setVisible(false);
                        dynamicArrayLists.get(9).setVisible(false);
                        dynamicArrayLists.get(12).setVisible(false);

                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(0).setEnable(false);
                        dynamicArrayLists.get(10).setEnable(true);
                        dynamicArrayLists.get(11).setEnable(true);
                        dynamicArrayLists.get(4).setEnable(false);
                        dynamicArrayLists.get(5).setEnable(false);
                        dynamicArrayLists.get(6).setEnable(false);
                        dynamicArrayLists.get(7).setEnable(false);
                        dynamicArrayLists.get(8).setEnable(false);
                        dynamicArrayLists.get(9).setEnable(false);
                        dynamicArrayLists.get(12).setEnable(false);



//                cvOrderRequest.setEnabled(false);
//                cvOrderRequest.setAlpha(0.5f);
//                cvSalesJob.setEnabled(false);
//                cvSalesJob.setAlpha(0.5f);
//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);

//                cvKPI.setEnabled(false);
//                cvKPI.setAlpha(0.5f);
//                cvMerchandising.setAlpha(0.5f);
//                cvMerchOthers.setAlpha(0.5f);
//                cvMerchandising.setEnabled(false);
//                cvMerchOthers.setEnabled(false);


                        if (custype.equals("CS")) {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(3).setEnable(false);

//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                                if (cusData.getIsAR().equals("Y")) {
                                    dynamicArrayLists.get(2).setVisible(true);
                                    dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(2).setVisible(false);
                                    dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                                }}
                            else {
                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);
                            }
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                                if (cusData.getIsAdvPayment().equals("Y")) {
                                    dynamicArrayLists.get(3).setVisible(true);
                                    dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(3).setVisible(false);
                                    dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                                }}
                            else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);}


                        }

                        if (cusData.getCustCategoryType().equals("NC")) {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                if (cusData.getIsSalesOrder().equals("Y")) {
                                    dynamicArrayLists.get(1).setVisible(true);
                                    dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                                } else {
                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);
                                }
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                            }
                            else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }

                        }


                    }
                    else {
//                        cvStart.setEnabled(false);
//                        cvStart.setAlpha(0.5f);
//                        cvExit.setEnabled(true);
//                        cvExit.setAlpha(1.f);
                        cvStart.setVisibility(View.GONE);
                        cvExit.setVisibility(View.VISIBLE);
                        //dynamicArrayLists.get(6).setEnable(true);
                        dynamicArrayLists.get(10).setVisible(true);
                        dynamicArrayLists.get(11).setVisible(true);
                        dynamicArrayLists.get(10).setEnable(true);
                        dynamicArrayLists.get(11).setEnable(true);

//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);
//                cvKPI.setEnabled(true);
//                cvKPI.setAlpha(1.f);
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                            if (cusData.getIsSalesOrder().equals("Y")) {
                                dynamicArrayLists.get(1).setVisible(true);
                                dynamicArrayLists.get(1).setEnable(true);

//                    cvOrderRequest.setAlpha(1.f);
//                    cvOrderRequest.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
//                    cvOrderRequest.setAlpha(0.5f);
//                    cvOrderRequest.setEnabled(false);
                        }
                        else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {

                            if (cusData.getIsSalesJob().equals("Y")) {
                                if(LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                    dynamicArrayLists.get(0).setVisible(true);
                                    dynamicArrayLists.get(0).setEnable(true);
                                }
                                else {
                                    dynamicArrayLists.get(0).setVisible(false);
                                    dynamicArrayLists.get(0).setEnable(false);
                                }

//                    cvSalesJob.setAlpha(1.f);
//                    cvSalesJob.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(0).setVisible(false);
                                dynamicArrayLists.get(0).setEnable(false);

//                    cvSalesJob.setAlpha(0.5f);
//                    cvSalesJob.setEnabled(false);
                            }}
                        else {
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(0).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")) {

                            if (cusData.getIsMerchandising().equals("Y")) {
                                dynamicArrayLists.get(4).setVisible(true);
                                dynamicArrayLists.get(4).setEnable(true);
                                //dynamicArrayLists.get(5).setEnable(true);

                                //dynamicArrayLists.get(5).setVisible(true);
//                    cvMerchandising.setAlpha(1.f);
//                    cvMerchOthers.setAlpha(1.f);
//                    cvMerchandising.setEnabled(true);
//                    cvMerchOthers.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(4).setVisible(false);
                                dynamicArrayLists.get(4).setEnable(false);
                            }
                            // dynamicArrayLists.get(5).setEnable(false);

                            //dynamicArrayLists.get(5).setVisible(false);
//                    cvMerchandising.setAlpha(0.5f);
//                    cvMerchOthers.setAlpha(0.5f);
//                    cvMerchandising.setEnabled(false);
//                    cvMerchOthers.setEnabled(false);

                        }
                        else {
                            dynamicArrayLists.get(4).setVisible(false);
                            dynamicArrayLists.get(4).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y")) {

                            if (cusData.getIsActivityManagement().equals("Y")) {
                                dynamicArrayLists.get(5).setVisible(true);
                                dynamicArrayLists.get(5).setEnable(true);

                            } else {
                                dynamicArrayLists.get(5).setVisible(false);
                                dynamicArrayLists.get(5).setEnable(false);
                            }
                        }
                        else {
                            dynamicArrayLists.get(5).setVisible(false);
                            dynamicArrayLists.get(5).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y")) {

                            if (cusData.getIsCustomerService().equals("Y")) {
                                dynamicArrayLists.get(6).setVisible(true);
                                dynamicArrayLists.get(6).setEnable(true);

                            } else {
                                dynamicArrayLists.get(6).setVisible(false);
                                dynamicArrayLists.get(6).setEnable(false);
                            }
                        }
                        else {
                            dynamicArrayLists.get(6).setVisible(false);
                            dynamicArrayLists.get(6).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("7").equals("Y")) {

                            if (cusData.getIsFS().equals("Y")) {
                                dynamicArrayLists.get(7).setVisible(true);
                                dynamicArrayLists.get(7).setEnable(true);

                            } else {
                                dynamicArrayLists.get(7).setVisible(false);
                                dynamicArrayLists.get(7).setEnable(false);

                            }
                        }
                        else {
                            dynamicArrayLists.get(7).setVisible(false);
                            dynamicArrayLists.get(7).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("8").equals("Y")) {

                            if (cusData.getIs_coupon().equals("Y")) {
                                dynamicArrayLists.get(8).setVisible(true);
                                dynamicArrayLists.get(8).setEnable(true);

                            }
                            else
                            {
                                dynamicArrayLists.get(8).setVisible(false);
                                dynamicArrayLists.get(8).setEnable(false);

                            }
                        }
                        else
                        {
                            dynamicArrayLists.get(8).setVisible(false);
                            dynamicArrayLists.get(8).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("9").equals("Y")) {

                            if (cusData.getEnableInsight().equals("Y")) {
                                dynamicArrayLists.get(9).setVisible(true);
                                dynamicArrayLists.get(9).setEnable(true);

                            }
                            else
                            {
                                dynamicArrayLists.get(9).setVisible(false);
                                dynamicArrayLists.get(9).setEnable(false);

                            }
                        }
                        else
                        {
                            dynamicArrayLists.get(9).setVisible(false);
                            dynamicArrayLists.get(9).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("12").equals("Y")) {

                            if (cusData.getIs_BottleReturn().equals("Y")) {
                                dynamicArrayLists.get(12).setVisible(true);
                                dynamicArrayLists.get(12).setEnable(true);

                            }
                            else
                            {
                                dynamicArrayLists.get(12).setVisible(false);
                                dynamicArrayLists.get(12).setEnable(false);

                            }
                        }
                        else
                        {
                            dynamicArrayLists.get(12).setVisible(false);
                            dynamicArrayLists.get(12).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {

                            if (cusData.getRcs_EnableAsset().equals("Y")) {
                                dynamicArrayLists.get(13).setVisible(true);
                                dynamicArrayLists.get(13).setEnable(true);

                            }
                            else
                            {
                                dynamicArrayLists.get(13).setVisible(false);
                                dynamicArrayLists.get(13).setEnable(false);

                            }
                        }
                        else
                        {
                            dynamicArrayLists.get(13).setVisible(false);
                            dynamicArrayLists.get(13).setEnable(false);

                        }
                        //cvArCollection.setAlpha(1.f);


                        //   cvInventory.setAlpha(1.f);

                        //cvAdvancePayment.setAlpha(1.f);



                        //cvArCollection.setEnabled(true);


//                cvInventory.setEnabled(true);

                        //cvAdvancePayment.setEnabled(true);
                        if (custype.equals("CS")) {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(3).setEnable(false);

//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                                if (cusData.getIsAR().equals("Y")) {
                                    dynamicArrayLists.get(2).setVisible(true);
                                    dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(2).setVisible(false);
                                    dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                                }}
                            else {
                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);
                            }
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                                if (cusData.getIsAdvPayment().equals("Y")) {
                                    dynamicArrayLists.get(3).setVisible(true);
                                    dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(3).setVisible(false);
                                    dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                                }}
                            else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);}

                        }


                        if (cusData.getCustCategoryType().equals("NC")) {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                if (cusData.getIsSalesOrder().equals("Y")) {
                                    dynamicArrayLists.get(1).setVisible(true);
                                    dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                                } else {
                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);
                                }
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                            }
                            else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }

                        }
                    }
                    dynamicHomeAdaptor.updateList(filterByVisibility());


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
//                    showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
//                            "", "start", null);
                    // Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

                    }
                    CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
                    if (status1.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    }
                    else {

                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();
                    }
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
        else {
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
//                        cvStart.setEnabled(false);
//                        cvStart.setAlpha(0.5f);
//                        cvExit.setEnabled(true);
//                        cvExit.setAlpha(1.f);
                        cvStart.setVisibility(View.GONE);
                        cvExit.setVisibility(View.VISIBLE);


                        dynamicArrayLists.get(1).setVisible(false);
                        dynamicArrayLists.get(0).setVisible(false);
                        dynamicArrayLists.get(10).setVisible(true);
                        dynamicArrayLists.get(11).setVisible(true);
                        dynamicArrayLists.get(4).setVisible(false);
                        dynamicArrayLists.get(5).setVisible(false);
                        dynamicArrayLists.get(6).setVisible(false);
                        dynamicArrayLists.get(7).setVisible(false);
                        dynamicArrayLists.get(8).setVisible(false);
                        dynamicArrayLists.get(9).setVisible(false);
                        dynamicArrayLists.get(12).setVisible(false);

                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(0).setEnable(false);

                        dynamicArrayLists.get(10).setEnable(true);
                        dynamicArrayLists.get(11).setEnable(true);
                        dynamicArrayLists.get(4).setEnable(false);
                        dynamicArrayLists.get(5).setEnable(false);
                        dynamicArrayLists.get(6).setEnable(false);
                        dynamicArrayLists.get(7).setEnable(false);
                        dynamicArrayLists.get(8).setEnable(false);
                        dynamicArrayLists.get(9).setEnable(false);
                        dynamicArrayLists.get(12).setEnable(false);



//                cvOrderRequest.setEnabled(false);
//                cvOrderRequest.setAlpha(0.5f);
//                cvSalesJob.setEnabled(false);
//                cvSalesJob.setAlpha(0.5f);
//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);

//                cvKPI.setEnabled(false);
//                cvKPI.setAlpha(0.5f);
//                cvMerchandising.setAlpha(0.5f);
//                cvMerchOthers.setAlpha(0.5f);
//                cvMerchandising.setEnabled(false);
//                cvMerchOthers.setEnabled(false);


                        if (custype.equals("CS")) {

                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setVisible(false);

                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(3).setEnable(false);

//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                                if (cusData.getIsAR().equals("Y")) {
                                    dynamicArrayLists.get(2).setVisible(true);
                                    dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(2).setVisible(false);
                                    dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                                }}
                            else {
                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);

                            }
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                                if (cusData.getIsAdvPayment().equals("Y")) {
                                    dynamicArrayLists.get(3).setVisible(true);
                                    dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(3).setVisible(false);
                                    dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                                }
                            }
                            else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);
                            }

                        }

                        if (cusData.getCustCategoryType().equals("NC")) {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                if (cusData.getIsSalesOrder().equals("Y")) {
                                    dynamicArrayLists.get(1).setVisible(true);
                                    dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                                } else {
                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);
                                }
//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                            }
                            else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }

                        }


                    }
                    else {
//                        cvStart.setEnabled(false);
//                        cvStart.setAlpha(0.5f);
//                        cvExit.setEnabled(true);
//                        cvExit.setAlpha(1.f); Arya cust
                        //dynamicArrayLists.get(6).setEnable(true);
                        dynamicArrayLists.get(10).setVisible(true);
                        dynamicArrayLists.get(11).setVisible(true);
                        dynamicArrayLists.get(10).setEnable(true);
                        dynamicArrayLists.get(11).setEnable(true);

//                cvProfile.setEnabled(true);
//                cvProfile.setAlpha(1.f);
//                cvKPI.setEnabled(true);
//                cvKPI.setAlpha(1.f);
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                            if (cusData.getIsSalesOrder().equals("Y")) {
                                dynamicArrayLists.get(1).setVisible(true);
                                dynamicArrayLists.get(1).setEnable(true);

//                    cvOrderRequest.setAlpha(1.f);
//                    cvOrderRequest.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
//                    cvOrderRequest.setAlpha(0.5f);
//                    cvOrderRequest.setEnabled(false);
                        }
                        else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {


                            if (cusData.getIsSalesJob().equals("Y")) {
                                if(LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                    dynamicArrayLists.get(0).setVisible(true);
                                    dynamicArrayLists.get(0).setEnable(true);
                                }
                                else {
                                    dynamicArrayLists.get(0).setVisible(false);
                                    dynamicArrayLists.get(0).setEnable(false);
                                }

//                    cvSalesJob.setAlpha(1.f);
//                    cvSalesJob.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(0).setVisible(false);
                                dynamicArrayLists.get(0).setEnable(false);

//                    cvSalesJob.setAlpha(0.5f);
//                    cvSalesJob.setEnabled(false);
                            }}
                        else {
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(0).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("4").equals("Y")) {

                            if (cusData.getIsMerchandising().equals("Y")) {
                                dynamicArrayLists.get(4).setVisible(true);
                                dynamicArrayLists.get(4).setEnable(true);
                                //dynamicArrayLists.get(5).setEnable(true);

                                //dynamicArrayLists.get(5).setVisible(true);
//                    cvMerchandising.setAlpha(1.f);
//                    cvMerchOthers.setAlpha(1.f);
//                    cvMerchandising.setEnabled(true);
//                    cvMerchOthers.setEnabled(true);
                            } else {
                                dynamicArrayLists.get(4).setVisible(false);
                                dynamicArrayLists.get(4).setEnable(false);
                            }
                            //dynamicArrayLists.get(5).setEnable(false);

                            //dynamicArrayLists.get(5).setVisible(false);
//                    cvMerchandising.setAlpha(0.5f);
//                    cvMerchOthers.setAlpha(0.5f);
//                    cvMerchandising.setEnabled(false);
//                    cvMerchOthers.setEnabled(false);

                        }
                        else {
                            dynamicArrayLists.get(4).setVisible(false);
                            dynamicArrayLists.get(4).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("5").equals("Y")) {

                            if (cusData.getIsActivityManagement().equals("Y")) {
                                dynamicArrayLists.get(5).setVisible(true);
                                dynamicArrayLists.get(5).setEnable(true);

                            } else {
                                dynamicArrayLists.get(5).setVisible(false);
                                dynamicArrayLists.get(5).setEnable(false);
                            }
                        }
                        else {
                            dynamicArrayLists.get(5).setVisible(false);
                            dynamicArrayLists.get(5).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y")) {

                            if (cusData.getIsCustomerService().equals("Y")) {
                                dynamicArrayLists.get(6).setVisible(true);
                                dynamicArrayLists.get(6).setEnable(true);

                            } else {
                                dynamicArrayLists.get(6).setVisible(false);
                                dynamicArrayLists.get(6).setEnable(false);
                            }
                        }
                        else {
                            dynamicArrayLists.get(6).setVisible(false);
                            dynamicArrayLists.get(6).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("7").equals("Y")) {

                            if (cusData.getIsFS().equals("Y")) {
                                dynamicArrayLists.get(7).setVisible(true);
                                dynamicArrayLists.get(7).setEnable(true);

                            } else {
                                dynamicArrayLists.get(7).setVisible(false);
                                dynamicArrayLists.get(7).setEnable(false);

                            }
                        }
                        else {
                            dynamicArrayLists.get(7).setVisible(false);
                            dynamicArrayLists.get(7).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("8").equals("Y")) {

                            if (cusData.getIs_coupon().equals("Y")) {
                                dynamicArrayLists.get(8).setVisible(true);
                                dynamicArrayLists.get(8).setEnable(true);

                            } else {
                                dynamicArrayLists.get(8).setVisible(false);
                                dynamicArrayLists.get(8).setEnable(false);

                            }
                        }
                        else {
                            dynamicArrayLists.get(8).setVisible(false);
                            dynamicArrayLists.get(8).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("9").equals("Y")) {

                            if (cusData.getEnableInsight().equals("Y")) {
                                dynamicArrayLists.get(9).setVisible(true);
                                dynamicArrayLists.get(9).setEnable(true);

                            } else {
                                dynamicArrayLists.get(9).setVisible(false);
                                dynamicArrayLists.get(9).setEnable(false);

                            }
                        }
                        else {
                            dynamicArrayLists.get(9).setVisible(false);
                            dynamicArrayLists.get(9).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("12").equals("Y")) {

                            if (cusData.getIs_BottleReturn().equals("Y")) {
                                dynamicArrayLists.get(12).setVisible(true);
                                dynamicArrayLists.get(12).setEnable(true);

                            } else {
                                dynamicArrayLists.get(12).setVisible(false);
                                dynamicArrayLists.get(12).setEnable(false);

                            }
                        }
                        else {
                            dynamicArrayLists.get(12).setVisible(false);
                            dynamicArrayLists.get(12).setEnable(false);

                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("13").equals("Y")) {

                            if (cusData.getRcs_EnableAsset().equals("Y")) {
                                dynamicArrayLists.get(13).setVisible(true);
                                dynamicArrayLists.get(13).setEnable(true);

                            } else {
                                dynamicArrayLists.get(13).setVisible(false);
                                dynamicArrayLists.get(13).setEnable(false);

                            }
                        }
                        else {
                            dynamicArrayLists.get(13).setVisible(false);
                            dynamicArrayLists.get(13).setEnable(false);

                        }
                        //cvArCollection.setAlpha(1.f);


                        //   cvInventory.setAlpha(1.f);

                        //cvAdvancePayment.setAlpha(1.f);



                        //cvArCollection.setEnabled(true);


//                cvInventory.setEnabled(true);

                        //cvAdvancePayment.setEnabled(true);
                        if (custype.equals("CS")) {
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setVisible(false);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(3).setEnable(false);


//                    cvAdvancePayment.setAlpha(0.5f);
//                    cvArCollection.setAlpha(0.5f);
//                    cvAdvancePayment.setEnabled(false);
//                    cvArCollection.setEnabled(false);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("2").equals("Y")) {

                                if (cusData.getIsAR().equals("Y")) {
                                    dynamicArrayLists.get(2).setVisible(true);
                                    dynamicArrayLists.get(2).setEnable(true);

//                        cvArCollection.setAlpha(1.f);
//                        cvArCollection.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(2).setVisible(false);
                                    dynamicArrayLists.get(2).setEnable(false);

//                        cvArCollection.setAlpha(0.5f);
//                        cvArCollection.setEnabled(false);
                                }}
                            else {
                                dynamicArrayLists.get(2).setVisible(false);
                                dynamicArrayLists.get(2).setEnable(false);
                            }
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("3").equals("Y")) {

                                if (cusData.getIsAdvPayment().equals("Y")) {
                                    dynamicArrayLists.get(3).setVisible(true);
                                    dynamicArrayLists.get(3).setEnable(true);

//                        cvAdvancePayment.setAlpha(1.f);
//                        cvAdvancePayment.setEnabled(true);
                                } else {
                                    dynamicArrayLists.get(3).setVisible(false);
                                    dynamicArrayLists.get(3).setEnable(false);

//                        cvAdvancePayment.setAlpha(0.5f);
//                        cvAdvancePayment.setEnabled(false);
                                }
                            }
                            else {
                                dynamicArrayLists.get(3).setVisible(false);
                                dynamicArrayLists.get(3).setEnable(false);
                            }
                        }


                        if (cusData.getCustCategoryType().equals("NC")) {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);

//                    cvOrderRequest.setEnabled(false);
//                    cvOrderRequest.setAlpha(0.5f);
                        } else {
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("1").equals("Y")) {

                                if (cusData.getIsSalesOrder().equals("Y")) {
                                    dynamicArrayLists.get(1).setVisible(true);
                                    dynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
                                } else {
                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);

//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
                                }}
                            else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
                        }
                    }
                    dynamicHomeAdaptor.updateList(filterByVisibility());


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
//                    showAlertDialog("", getResources().getString(R.string.customer_startdone_successfully), getResources().getString(R.string.ok),
//                            "", "start", null);
//                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();

                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("customerStart"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("customerStart"));

                    }
                    CheckNetworkStatus status1 = new CheckNetworkStatus(getApplicationContext());
                    if (status1.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerStart", CustomerDetailNewActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    }
                    else {

                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_startdone_successfully), Toast.LENGTH_SHORT).show();
                    }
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
        cvStart.setVisibility(View.GONE);
        cvExit.setVisibility(View.VISIBLE);
        rl_start_Text.setVisibility(View.VISIBLE);
        tv_start_Text.setText(getResources().getString(R.string.visit_started_at)  +" "+ StartTime);
        setTimer();

    }

//    private void setTimer ()  {
//        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
//        Date startTimeOnly = null;
//        try {
//            startTimeOnly = sdf.parse(StartTime); // StartTime = "12:14:41"
//        } catch (ParseException e) {
//            e.printStackTrace();
//        }
//
//        Calendar nowCal = Calendar.getInstance();
//        Calendar startCal = Calendar.getInstance();
//
//// Assign today + parsed time
//        startCal.set(Calendar.HOUR_OF_DAY, startTimeOnly.getHours());
//        startCal.set(Calendar.MINUTE, startTimeOnly.getMinutes());
//        startCal.set(Calendar.SECOND, startTimeOnly.getSeconds());
//        startCal.set(Calendar.MILLISECOND, 0);
//
//// If the time is in the future (Example: past midnight case), then assume yesterday
//        if (startCal.after(nowCal)) {
//            startCal.add(Calendar.DAY_OF_MONTH, -1);
//        }
//
//        long startMillis = startCal.getTimeInMillis();
//
//        Handler handler = new Handler();
//        Runnable runnable = new Runnable() {
//            @Override
//            public void run() {
//                long now = System.currentTimeMillis();
//                long elapsedMillis = now - startMillis;
//
//                int seconds = (int) (elapsedMillis / 1000) % 60;
//                int minutes = (int) ((elapsedMillis / (1000 * 60)) % 60);
//                int hours = (int) ((elapsedMillis / (1000 * 60 * 60)));
//
//                tv_start_Text_Timer.setText(
//                        String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
//                );
//
//                handler.postDelayed(this, 1000);
//            }
//        };
//        handler.post(runnable);
//    }
private void setTimer() {
    // 1. Try to get the full YYYYMMDD HH:mm:ss string from DB
    String fullStartDateTime = CustomerVisitStatusTableAdapter.getStartDateTime(transaction_id);
    Date startDate = null;

    if (fullStartDateTime != null && !fullStartDateTime.isEmpty()) {
        SimpleDateFormat fullSdf = new SimpleDateFormat(DateTimeModel.YYYYMMDD_HH_MM_SS, Locale.US);
        try {
            startDate = fullSdf.parse(fullStartDateTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }
    // 2. Fallback to old logic if full datetime is missing
    if (startDate == null) {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        Date startTimeOnly = null;
        try {
            startTimeOnly = sdf.parse(StartTime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        if (startTimeOnly == null) return;
        Calendar nowCal = Calendar.getInstance();
        Calendar startCal = Calendar.getInstance();
        startCal.set(Calendar.HOUR_OF_DAY, startTimeOnly.getHours());
        startCal.set(Calendar.MINUTE, startTimeOnly.getMinutes());
        startCal.set(Calendar.SECOND, startTimeOnly.getSeconds());
        startCal.set(Calendar.MILLISECOND, 0);
        if (startCal.after(nowCal)) {
            startCal.add(Calendar.DAY_OF_MONTH, -1);
        }
        startDate = startCal.getTime();
    }
    final long startMillis = startDate.getTime();
    // 3. Update UI every second
    Handler handler = new Handler();
    Runnable runnable = new Runnable() {
        @Override
        public void run() {
            long now = System.currentTimeMillis();
            long elapsedMillis = now - startMillis;
            int seconds = (int) (elapsedMillis / 1000) % 60;
            int minutes = (int) ((elapsedMillis / (1000 * 60)) % 60);
            int hours = (int) ((elapsedMillis / (1000 * 60 * 60)));
            tv_start_Text_Timer.setText(
                    String.format(Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
            );
            handler.postDelayed(this, 1000);
        }
    };
    handler.post(runnable);
}
    @Override
    public void ExitSuccessful(String cus_id, String transaction_Id) {
    try {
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
            // cvStart.setAlpha(1.0f);
            cvStart.setVisibility(View.VISIBLE);
            cvExit.setVisibility(View.GONE);
            rl_start_Text.setVisibility(View.GONE);

            if (InvoiceHeaderTableAdapter.getInvoiceData() > 0) {
                if (status.isConnected() != null) {
                    insertVanStockPhp();
                } else {
//                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                            "", "exit", "");
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                }
            } else {
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerDetailNewActivity.this, "customerExit", CustomerDetailNewActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
//                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                            "", "exit", "");
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
//            CustomerVisitStatusTableAdapter.updateExitStatus(cus_id);
//            showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                    "", "exit");
//            rl_on_call_layout.setVisibility(View.VISIBLE);

        }
    }
    catch (Exception e){

    }

    }

    @Override
    public void RejectSuccessful(ArrayList<ReasonModel> reasonModel) {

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
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();


    }

    private String getVanStockItemsJson() {
//        DecimalFormat df = new DecimalFormat("0.00");
        // FIX: Pass DecimalFormatSymbols(Locale.US) to the constructor
        DecimalFormat df = new DecimalFormat("0.00", new DecimalFormatSymbols(Locale.US));
        df.setGroupingUsed(false);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {

            Double qty= Double.parseDouble(vanStock_list.get(i).getQuantity());
            String vanstock_qty=df.format(qty);

            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanstock_qty);
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getVanStockBatchJson() {
        String type;
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

        for (int i = 0; i < vanStock_list.size(); i++) {
            type = vanStock_list.get(i).getItemType();
            ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

            for (int j = 0; j < vanStockList.size(); j++) {
                BatchArrayList batch = vanStockList.get(j);
                String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                // Only add the batch if it hasn't been added before
                if (!uniqueBatches.contains(uniqueKey)) {
                    uniqueBatches.add(uniqueKey);
                    obj = new JSONObject();
                    try {
                        obj.put("vsb_Code", batch.getBatch_Code());
                        obj.put("vsb_Qty", batch.getLiQty());
                        obj.put("vsb_prd_ID", batch.getItemId());
                        obj.put("vsb_Date", batch.getBatch_Date());
                        obj.put("baseUom", batch.getBatch_Uom());
                        obj.put("vsn_Type", batch.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }
    private void setWidgetVisibility() {

        if(widgetSetting.contains("DE")){
            getDocumentData();
            ll_documentexpires_mustsell.setVisibility(View.VISIBLE);
            docExpires.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("MF")){
            getManifestSummaryData();
            ll_manifest_customers.setVisibility(View.VISIBLE);
            manifest.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("MS")){  //mustsell
            ll_documentexpires_mustsell.setVisibility(View.VISIBLE);
            mustsell.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("TC")){  //task
            ll_assigned_survey.setVisibility(View.VISIBLE);
            tasks_completed_widget.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("CO")){
            getCategoryOOSData();
            ll_categoryoos.setVisibility(View.VISIBLE);
            category_oos.setVisibility(View.VISIBLE);
        }
        //Survey
        if(widgetSetting.contains("AS")){  //AssignedSurvey
            ll_customer_survey.setVisibility(View.VISIBLE);
            ll_assigned_survey.setVisibility(View.VISIBLE);
            surveyLists.setVisibility(View.VISIBLE);
            AssignedSurvey.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("PR")){  //promotion
            ll_promotions_salesforecast.setVisibility(View.VISIBLE);
            active_promotions.setVisibility(View.VISIBLE);
            getPromotionData();

        }
        if(widgetSetting.contains("SF")){  //sales forcast
            ll_promotions_salesforecast.setVisibility(View.VISIBLE);
            sales_forcast.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("AI")){  //Asset Installed
            ll_asset_details.setVisibility(View.VISIBLE);
            asset_installed.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("AR")){  //Asset Return
            ll_asset_details.setVisibility(View.VISIBLE);
            asset_requests.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("RP")){  //Return Pending
            ll_asset_details.setVisibility(View.VISIBLE);
            return_pendings.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("QC")){  //Quotation convertion
            ll_order_quotation.setVisibility(View.VISIBLE);
            order_quotation.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("CL")){  //Collection
            ll_collection.setVisibility(View.VISIBLE);
            collection.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("PH")){  //previous History
            ll_previous_service_history.setVisibility(View.VISIBLE);
            previous_service_history.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("SJ")){  //previous History
            ll_scheduled_service_job.setVisibility(View.VISIBLE);
            scheduled_service_job.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("OST")){  //outstanding
            outstanding.setVisibility(View.VISIBLE);
            ll_outstanding_customers.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("PC")){  //Performance
            rl_performance_chart.setVisibility(View.VISIBLE);

        }
        if(widgetSetting.contains("UP")){  //UPSELL
            rl_upsell.setVisibility(View.VISIBLE);
            getUpsell();
        }
//        if (dynamicArrayLists.get(2).isVisible()) {
        if(widgetSetting.contains("DP")){ //Delivery pending order
            ll_dispatched_order_delivery.setVisibility(View.VISIBLE);
            pending_delivery.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("DO")){ //Dipatched order
            ll_dispatched_order_delivery.setVisibility(View.VISIBLE);
            dispatched_order.setVisibility(View.VISIBLE);
        }
        if(widgetSetting.contains("RS")){  //Returns scheduled
            ll_Return_schedule.setVisibility(View.VISIBLE);
            return_schedule.setVisibility(View.VISIBLE);
        }

//            // Now check widget setting
//            if (widgetSetting.contains("CL")) {
//                ll_collection.setVisibility(View.VISIBLE);
//                collection.setVisibility(View.VISIBLE);
//            } else {
//                ll_collection.setVisibility(View.GONE);
//                collection.setVisibility(View.GONE);
//            }

//        } else {
            // If card not visible → hide everything
//            ll_collection.setVisibility(View.GONE);
//            collection.setVisibility(View.GONE);
//        }
    }
    private void getCategoryOOSData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCategoryOOSReviewPHP)
                    .setTag(GetCategoryOOSReviewTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.GetCategoryOOSReviewKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getUpsell() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetUpsellDataPHP)
                    .setTag(GetUpsellDataTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.GetUpsellDataKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }


    }
    private void getCusData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCusDetailPHP)
                    .setTag(GetCusDetailTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.GetCusDetailKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(), customer_id,LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            tv_last_visit_date.setText(getResources().getString(R.string.No_internet_connection));
        }


    }
    private double parseDoubleSafe(String val) {
        if (val == null || val.trim().isEmpty()) return 0d;
        try {
            return Double.parseDouble(val.trim());
        } catch (Exception e) {
            return 0d;
        }
    }

}