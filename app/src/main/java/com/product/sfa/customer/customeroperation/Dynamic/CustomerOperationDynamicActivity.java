package com.product.sfa.customer.customeroperation.Dynamic;

import android.Manifest;
import android.annotation.TargetApi;
import android.app.DownloadManager;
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
import android.os.Environment;
import android.util.Base64;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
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
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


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
import com.product.sfa.Asset.AssetDynamicActivity;
import com.product.sfa.CustomerCreditLimitApprovalFragment;
import com.product.sfa.CustomerCreditLimitApprovalFragmentNew;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.ManualDownload;
import com.product.sfa.OverRideFragment;
import com.product.sfa.R;
import com.product.sfa.customer.NoTransactionReasonForSequenceoverride;
import com.product.sfa.customer.NoTransactionReasonForUnscheduledFragment;
import com.product.sfa.customer.customerlist.CustomerListActivity;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.NoTransactionReasonFragment;
import com.product.sfa.customer.customeroperation.Notification.NotificationAlertFragment;
import com.product.sfa.customer.customeroperation.advancepayment.AdvancePaymentHomeActivity;
import com.product.sfa.customer.customeroperation.arcollection.ArCollectionHomeActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.collection.CollectionActivity;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeActivity;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottleListActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;
import com.product.sfa.customer.customeroperation.inventory.selectitem.OutOfStockDBModel;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.ActivityManagementActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.CustomerService.CustomerServiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerEndDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartCancelListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartConfirmFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.customer.customeroperation.startexitprocess.UnScheduledApprovalFragment;
import com.product.sfa.fieldservice.dynamic.FieldServiceDynamicActivity;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.CaptureActivityPortrait;
import com.product.sfa.merchandising.home.MerchandisingHomeActivity;
import com.product.sfa.merchandising.home.merchandisingDynamic.MerchandisingHomeDynamicActivity;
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

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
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
import com.product.sfa.utils.volley.CustomVolleyRequest;

//import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

//import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderPHP;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderRequestKeys;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsOrderTag;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsPHP;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.FrequentlyBoughtItemsTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.NotificationCETag;
import static com.product.sfa.utils.volley.Constants.NotificationPHP;
import static com.product.sfa.utils.volley.Constants.NotificationRequestKeys;
import static com.product.sfa.utils.volley.Constants.NotificationTag;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalTag;
import static com.product.sfa.utils.volley.Constants.UpdateMasterDataNotificationTag;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogPHP;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogRequestKeys;
import static com.product.sfa.utils.volley.Constants.UploadDbAndLogTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;

//Toast.makeText(getApplicationContext(), getResources().getString(R.string.There_is_no_stock_available), Toast.LENGTH_SHORT).show();
public class CustomerOperationDynamicActivity extends AppCompact implements CustomerStartListener,
        CustomAlertDialog.OnAlertButtonClickListeners, ManualStartCancelListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ManualDownload.ManualDownloadComplete,DynamicListener, CreditapprovalListener {
    Button btnAlphabet;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private ArrayList<CustomerDataModel> cusList = new ArrayList<>();

    TextView tvlocaccuracy, tvCustomerCode, tvCustomerName, tv_title, tv_start, tv_exit, tvCollection, tvAr, tvProfile;
    ImageView iv_back, iv_Sync, ivCheckedSales, ivCheckedOrder, ivCheckedInventory, ivCheckedMerchandising, ivCheckedAR, ivCheckAdvancePayment, ivCheckedMerchandisingOthers;
    View albView, customerDetailView, geoLocation;
    CardView cvStart, cvExit, cvSalesJob, cvMerchandising, cvProfile, cvArCollection, cvOrderRequest, cvInventory, cvKPI, cvAdvancePayment,
            cvKPIs;
    String NewIspage;
    String manualandLogfileFlag = "N";
    String manualandUpdateFlag = "N";
    RelativeLayout rl_title, rl_on_call_layout, rlBack;
    SwitchCompat sw_on_call;
    String customer_id, customer_code, customer_name, transaction_count, transaction_id, transaction_id_backup, customer_arabic;
    String onCallEnabledAtLeastOnce = "N", mdnId = "";
    public ProgressBar progressBar;
    public ProgressBar progressBarLog;
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    private FusedLocationProviderClient client;
    private static CustomerOperationDynamicActivity activity;
    public static Boolean isTouched = false;
    private String isCustomerLocNeeded = "", customerGeoCode = "",
            cusStartType = "", customerCode = "", isCustomerScheduled = "", cusFencingRadius = "", custype = "";
    private LogFile logFile;
    String isHold, cust_enforce_cust_selection;
    private final int BARCODE_SCAN_REQUEST_CODE = 101;
    private int Pkey = 0;
    CustomerDataModel cusData;
    String exitCancel = "N";

    CardView cvMerchOthers, cvGeoLocation;
    String pKeyInVanToVan = "0";
    LanguageManager languageManager;
    Animation fadeInAnimation;

    boolean isDcMAnd = false, isOosMAnd = false, isIaMAnd = false, isIpMAnd = false, isIMAnd = false, isCcMAnd = false,
            isSMAnd = false, isAtMAnd = false, isCaMAnd = false, isDaMAnd = false, isTMAnd = false, isIcMAnd = false,
            isCuaMAnd=false, isCurMAnd=false, isSrrMAnd=false, isDisMAnd=false,isCnrMAnd=false,iscfocMAnd=false ;
    boolean isDcDone = false, isOosDone = false, isIaDone = false, isIpDone = false, isIDone = false, isCcDone = false,
            isSDone = false, isAtDone = false, isCaDone = false, isDaDone = false, isTDone = false, isIcDone = false,
            isCuaDone =false, isCurDone=false, isSrrDone=false, isDisDone=false, isCnrDone=false,isCfocDone=false;
    boolean isOosAvail = true, isIaAvail = true, isIpAvail = true, isIAvail = true,
            isSAvail = true, isAtAvail = true, isTAvail = true, isCcAvail = true, isCaAvail = true;


///////////////////////////////

    //1 - invoice
//2 - order request
//3 - Ar collection
//4 - Advance payment
//5 - merchadiseing
//6 - field service
//7 - Insights
//8 - customer profile
//9 - kpi
    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicHomeAdaptor dynamicHomeAdaptor;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();


    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();

    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new GridLayoutManager(this, 3) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
                lp.height = (getHeight() / getSpanCount()) - 40;
                lp.width = (getWidth() / getSpanCount()) - 30;
                return true;
            }
        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicHomeAdaptor = new DynamicHomeAdaptor(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }


    private ArrayList<DynamicArrayList> filterByVisibility() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }

    @Override
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {

                    int cusId = CusMapHeaderTableAdapter.IsItemExits(customer_id);
                    if (cusId == 0 && !(LoginSharedPref.getRouteType().equals("DL"))) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        SuggestedSalesReqTableAdapter.deleteSuggestedSalesReqItems();
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                    "", "start", null);
                        } else {
                            Intent intent = new Intent(CustomerOperationDynamicActivity.this, SalesJobHomeActivity.class);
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
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                    "", "start", null);
                        } else {
                            Intent intent = new Intent(CustomerOperationDynamicActivity.this, CollectionActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            startActivity(intent);
                        }
                    }
                }
                break;
                case "3": {

                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, ArCollectionHomeActivity.class);
                        //Intent intent = new Intent(CustomerOperationsActivity.this, ArCollectionActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                    }
                }
                break;
                case "4": {

                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, AdvancePaymentHomeActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        startActivity(intent);
                    }
                }
                break;
                case "5": {

                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        //Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingHomeActivity.class);
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingHomeDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", "customerOperation");
                        intent.putExtra("pageName", LoginSharedPref.getMerchTransName());

                        startActivity(intent);
                    }
                }
                break;
                case "6": {

                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        //Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingHomeActivity.class);
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, ActivityManagementActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", "customerOperation");
                        intent.putExtra("pageName", LoginSharedPref.getMerchTransName());

                        startActivity(intent);
                    }
                }
                break;
                case "7": {

                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        //Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingHomeActivity.class);
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerServiceActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", "customerOperation");
                        intent.putExtra("pageName", LoginSharedPref.getMerchTransName());
                        intent.putExtra("CusVisit", "CusOp");

                        startActivity(intent);
                    }
                }
                break;
//            case "6":{
//                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
//                            "", "start", null);
//                } else {
////                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingOthersHome.class);
//                   Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingOthersDynamicHome.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("fromPage", "customerOperation");
//                    startActivity(intent);
//                }
//            }
//            break;

                case "8": {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
//                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, FieldServiceActivity.class);
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, FieldServiceDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", "customerOperation");
                        intent.putExtra("customer_code", customerCode);
                        intent.putExtra("customer_name", customer_name);
                        intent.putExtra("transaction_count", transaction_count);
                        intent.putExtra("customer_arabic", customer_arabic);
                        startActivity(intent);
                    }
                }
                break;
                case "9": {
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerCouponHomeActivity.class);
                    // Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerProfileMerchandisingActivity.class);
                    //   Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerProfileActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);

                }
                break;
                case "10": {
//                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
//                            "", "start", null);
//                } else {
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPICusOpActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
//                }

                }
                break;
                case "11": {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        String RouteType = LoginSharedPref.getRouteType();
                        String isFreqBoughtEnabled = CustomerTableAdapter.getEnableCustomerFrequentlyBoughtItems(customer_id);
                        if (("Y").equals(isFreqBoughtEnabled)) {
                            if ("OR".equalsIgnoreCase(RouteType) || "OA".equalsIgnoreCase(RouteType) || "DL".equalsIgnoreCase(RouteType)) {
                                CustomerFrequentlyBoughtItemsOrder("CustomerStart");
                            } else {
                                CustomerFrequentlyBoughtItems("CustomerStart");
                            }
                        }
                    }
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, NewCustomerProfileActivity.class);
                    // Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerProfileMerchandisingActivity.class);
                    //   Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerProfileActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);

                }
                break;
                case "12": {
//                Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
//                startActivity(intent);
                    if (LoginSharedPref.getRouteType().equals("SL")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("frompage", "insideCustomer");
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("OR")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("frompage", "insideCustomer");
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("OA")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "insideCustomer");
                        intent.putExtra("customer_id", customer_id);
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("AR")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("frompage", "insideCustomer");
                        intent.putExtra("customer_id", customer_id);
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("MER")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("frompage", "insideCustomer");
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("FS")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("frompage", "insideCustomer");
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("DL")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("frompage", "insideCustomer");
                        startActivity(intent);
                    } else if (LoginSharedPref.getRouteType().equals("OD")) {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("frompage", "insideCustomer");
                        startActivity(intent);
                    }
                }
                break;
                case "13": {

                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, ReturnEmptyBottleListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);

                }
                break;
                case "14": {
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
//                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, FieldServiceActivity.class);
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, AssetDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", "customerOperation");
                        intent.putExtra("customer_code", customerCode);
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
///////////////////////////////////////////


    protected void onCreate(Bundle savedInstanceState) {
        {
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
            CustomerSurveyTableAdapter.init(this);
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
        }
        super.onCreate(savedInstanceState);
        activity = this;
        try {
            setContentView(R.layout.activity_customer_operation_dynamic);
            getIntentValues();
            cast();

            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            cust_enforce_cust_selection = cusData.getCus_enforce_customerselection();
            listeners();
            checkLocationPermission();
            setLocationListener();

            setDynamicRv();
            getCustomerARDataFromDB(customer_id);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            setInitData();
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
            initValuesToViews();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setInitData() {
        try {
            dynamicArrayLists.clear();
            String flag = "N";
            String str = LoginSharedPref.getMerchTransName();

            cusList = CustomerTransactionMasterTableAdapter.getSingleCustomerType();
            String[] name = new String[cusList.size()];
            for (int i = 0; i < cusList.size(); i++) {
                if (LoginSharedPref.getRouteType().equals("DL")) {
                    if (flag.equals("N")) {
                        name[0] = getResources().getString(R.string.delivery_and_return);
                        flag = "Y";
                        continue;
                    } else {
                        if (languageManager.getLang().equals("en")) {

                            name[i] = cusList.get(i).getTrn_Name();
                        } else {
                            name[i] = cusList.get(i).getTrn_arName();

                        }
                    }
                } else {
                    if (languageManager.getLang().equals("en")) {

                        name[i] = cusList.get(i).getTrn_Name();
                    } else {
                        name[i] = cusList.get(i).getTrn_arName();

                    }
                }
//            name[i] = cusList.get(i).getTrn_Name();
            }
//        String[] name = str.split(",");
//        String[] name = {"Invoice", "Order Request", "AR Collection", "Advance Payment", "Merchandising", "Field Service" ,"Customer Insights", "Customer Profile", "KPI"};
            String[] id = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14"};
            int[] img = {R.drawable.salesjob2, R.drawable.orderreq2, R.drawable.ar2, R.drawable.advance2, R.drawable.im_mer, R.drawable.am_mer, R.drawable.cs_mer,
                    R.drawable.fs, R.drawable.couponsss, R.drawable.kpi2, R.drawable.profile2, R.drawable.dashboard, R.drawable.bottles, R.drawable.asset};

            for (int i = 0; i < name.length; i++) {
                DynamicArrayList list = new DynamicArrayList();
                list.setDone(false);
                list.setEnable(false);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicArrayLists.add(list);
            }

            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            if (cusData.getCustCategoryType().equals("NC")) {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);

            } else {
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
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


        // initValuesToViews();
    }

    @Override
    public void onBackPressed() {
        try {
            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                showAlertDialog(
                        getResources().getString(R.string.alert),
                        getResources().getString(R.string.Do_you_want_to_return_to_the_customer_list),
                        getResources().getString(R.string.yes),
                        getResources().getString(R.string.no),"proceedWithBackAction", null);
            } else {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

        try {
            albView = findViewById(R.id.abl_customer_selection);
            iv_back = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rl_title = albView.findViewById(R.id.rl_title);
            rl_on_call_layout = albView.findViewById(R.id.rl_on_call_layout);


            sw_on_call = albView.findViewById(R.id.sw_on_call);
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
            progressBarLog = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            client = LocationServices.getFusedLocationProviderClient(this);
            if (logFile == null)
                logFile = new LogFile(this);
            new DismissKeyboard(this, findViewById(R.id.rl_new_customer_operations));
            cvKPIs = findViewById(R.id.cv_kpi_customer_operation);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void getNotificationData() {

        try {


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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    //    @RequiresApi(api = Build.VERSION_CODES.O)
    @TargetApi(Build.VERSION_CODES.O)
    private void getCusExpiry() {
        try {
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
//                    if (daysBetween < 0)
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Expiered), getResources().getString(R.string.ok),
//                                "", "CusStart", null);
//                    int days = (int) (Integer.parseInt(AlertDays)-daysBetween);
//                    if (days>=0)
//
//                     if (daysBetween > 0)
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.will_Expiered) +" " +daysBetween +" "+ getResources().getString(R.string.days), getResources().getString(R.string.ok),
//                                "", "CusStart", null);
//                    else
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Expire_today), getResources().getString(R.string.ok),
//                                "", "CusStart", null);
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
        try {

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
                        CustomerEndDialogFragment endDayDialog = new CustomerEndDialogFragment();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void CustomerStartCreditLimitExceed() {


            try{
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
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else
                {
    //                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
    //                        getResources().getString(R.string.ok),"", "");
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationDynamicActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationDynamicActivity.this)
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
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
    //                                            startPopUp();
    //                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
    //                                            callBarcodeForStartCustomer();
    //                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
            }
    }
    private void CustomerStart() {
        try {
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

            if (cusData.getRcs_CusType().equals("CR") && !LoginSharedPref.getRouteType().equals("DL")) {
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
                double availblegracelimit = creditamt - usedcreditlimit;
                if (availblegracelimit < 0)
                    availblegracelimit = 0;
                if (creditlimit < usedcreditlimit) {
                    String message = getResources().getString(R.string.customer_outstanding_amount_is) + " " + usedcreditlimit +
                            getResources().getString(R.string.which_has_been_exceeded) + " " + creditlimit + ".";

                    if (availblegracelimit > 0) {
                        message += getResources().getString(R.string.you_proceed_available_grace_limit_of) + " " + availblegracelimit + " " +
                                getResources().getString(R.string.available_out_of) + " " + graceamt;
                    }

                    message += checkMandatory()[1];

                    showAlertDialog(getResources().getString(R.string.alert),
                            message,
                            getResources().getString(R.string.proceed),
                            "",
                            "CreditLimitExceed",
                            null);

//                showAlertDialog(getResources().getString(R.string.alert),"Your current Outstanding amount is"+usedcreditlimit+"Your Credit Limit "+creditamt+"has been exceeded,you have a pending Grace Limit of"+availblegracelimit+"available out of "+graceamt + checkMandatory()[1], getResources().getString(R.string.ok),
//                        "", "CreditLimitExceed", null);
                } else {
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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerOperationDynamicActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(true)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerOperationDynamicActivity.this)
                                                    .show();
                                        } else {
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                    } else {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    }
                                } else {
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
            } else {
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
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationDynamicActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationDynamicActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                } else {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getResources().getString(R.string.Do_you_want_to_return_to_the_customer_list),
                            getResources().getString(R.string.yes),
                            getResources().getString(R.string.no),"proceedWithBackAction", null);
                } else {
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
            });


//        rlBack.setOnClickListener(view -> {
//            if (onCallEnabledAtLeastOnce.equals("Y")) {
//                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerExit", CustomerOperationDynamicActivity.activity);
//                    dataSynchronizing.callAllOfflineData();
//                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerListActivity.class);
//                    startActivity(intent);
//                    finish();
//                } else {
//                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//
//                }
//
//            } else {
//                Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerListActivity.class);
//                startActivity(intent);
//                finish();
//            }
//        });
            sw_on_call.setOnClickListener(v -> {
                toggleOnCallSwitch(sw_on_call.isChecked());

            });

            cvGeoLocation.setOnClickListener(v -> {
                tvlocaccuracy.setText("0.00");
                setLocationListener();

            });

            sw_on_call.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                    toggleOnCallSwitch(sw_on_call.isChecked());
                }
            });

            cvStart.setOnClickListener(view -> {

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
                } else {
                    if (progressBar.isShowing()) {
                        // progressBar.setCancelable(false);
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.dispatchedasset_continue), getResources().getString(R.string.ok),
                            "", "", null);
                }
            });
            cvOrderRequest.setOnClickListener(view -> {
                int cusId = CusMapHeaderTableAdapter.IsItemExits(customer_id);
                if (cusId == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    SuggestedOrderReqTableAdapter.deleteSuggestedOrderReqItems();
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, CollectionActivity.class);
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
                Intent intent = new Intent(CustomerOperationDynamicActivity.this, NewCustomerProfileActivity.class);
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
                if (cusId == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_Item_Mapping_for_this_customer), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    SuggestedSalesReqTableAdapter.deleteSuggestedSalesReqItems();
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", null);
                    } else {
                        Intent intent = new Intent(CustomerOperationDynamicActivity.this, SalesJobHomeActivity.class);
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
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, ArCollectionHomeActivity.class);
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
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingHomeActivity.class);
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
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingOthersHome.class);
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
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPICusOpActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }

            });

            cvAdvancePayment.setOnClickListener(view -> {
                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, AdvancePaymentHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
                }

            });
            cvKPIs.setOnClickListener(view -> {
                Intent intent = new Intent(CustomerOperationDynamicActivity.this, KPIsActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("frompage", "insideCustomer");
                startActivity(intent);
                //  }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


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
        try {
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
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok),"", "",null);
                if (isPage.contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationDynamicActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationDynamicActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                } else {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
                    if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                        if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                            new CustomAlertDialog.Builder()
                                    .with(CustomerOperationDynamicActivity.this)
                                    .setTitle(getResources().getString(R.string.alert))
                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                    .isCancelable(true)
                                    .setTag("CusStartEnd")
                                    .setListener(CustomerOperationDynamicActivity.this)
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
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                } else {
                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                        .with(CustomerOperationDynamicActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationDynamicActivity.this)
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
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                    if (LoginSharedPref.getEnableVantovan().equals("Y")) {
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
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
            }

        }
    };

    private void initValuesToViews() {
        try {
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
                    cvStart.setEnabled(false);
                    cvStart.setAlpha(0.5f);
                    cvExit.setEnabled(true);
                    cvExit.setAlpha(1.f);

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


                } else {
                    cvStart.setEnabled(false);
                    cvStart.setAlpha(0.5f);
                    cvExit.setEnabled(true);
                    cvExit.setAlpha(1.f);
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

                            if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                dynamicArrayLists.get(0).setVisible(true);
                                dynamicArrayLists.get(0).setEnable(true);
                            } else {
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


            } else {


                cvStart.setEnabled(true);
                cvStart.setAlpha(1.f);
                cvExit.setEnabled(false);
                cvExit.setAlpha(0.5f);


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

                        if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                            dynamicArrayLists.get(0).setVisible(true);
                            dynamicArrayLists.get(0).setEnable(false);
                        } else {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }






    private void toggleOnCallSwitch(boolean toggle) {
        try {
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
                                //cvSalesJob.setAlpha(1f);
                                //cvSalesJob.setEnabled(true);
//                            dynamicArrayLists.get(0).setVisible(true);
//                            dynamicArrayLists.get(0).setEnable(true);
                                if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                    dynamicArrayLists.get(0).setVisible(true);
                                    dynamicArrayLists.get(0).setEnable(true);
                                } else {
                                    dynamicArrayLists.get(0).setVisible(false);
                                    dynamicArrayLists.get(0).setEnable(false);
                                }
                                break;
                            case "OR":
                                // cvOrderRequest.setAlpha(1f);
                                //cvOrderRequest.setEnabled(true);


                                dynamicArrayLists.get(1).setVisible(true);
                                dynamicArrayLists.get(1).setEnable(true);

                                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                if (cusData.getCustCategoryType().equals("NC")) {
                                    //cvOrderRequest.setEnabled(false);
                                    //cvOrderRequest.setAlpha(0.5f);

                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);

                                } else {
                                    dynamicArrayLists.get(1).setVisible(true);
                                    dynamicArrayLists.get(1).setEnable(true);
//                                cvOrderRequest.setEnabled(true);
//                                cvOrderRequest.setAlpha(1.0f);
                                }
                                break;
                            case "AR":
                                if (custype.equals("CS")) {
                                    // cvAdvancePayment.setAlpha(0.5f);
                                    //cvArCollection.setAlpha(0.5f);
                                    //cvAdvancePayment.setEnabled(false);
                                    //cvArCollection.setEnabled(false);

                                    dynamicArrayLists.get(2).setVisible(true);
                                    dynamicArrayLists.get(2).setEnable(true);
                                } else {
                                    //cvAdvancePayment.setAlpha(1.f);
                                    //cvArCollection.setAlpha(1.f);
                                    //cvAdvancePayment.setEnabled(true);
                                    //cvArCollection.setEnabled(true);

                                    dynamicArrayLists.get(2).setVisible(false);
                                    dynamicArrayLists.get(2).setEnable(false);
                                }
                                //cvArCollection.setAlpha(1f);
                                //cvArCollection.setEnabled(true);
                                break;
                            case "AP":
                                //cvAdvancePayment.setAlpha(1f);
                                //cvAdvancePayment.setEnabled(true);
                                if (custype.equals("CS")) {
                                    //cvAdvancePayment.setAlpha(0.5f);
                                    //  cvArCollection.setAlpha(0.5f);
                                    //cvAdvancePayment.setEnabled(false);
                                    // cvArCollection.setEnabled(false);

                                    dynamicArrayLists.get(3).setVisible(false);
                                    dynamicArrayLists.get(3).setEnable(false);
                                } else {
                                    //cvAdvancePayment.setAlpha(1.f);
                                    //cvArCollection.setAlpha(1.f);
                                    //cvAdvancePayment.setEnabled(true);
                                    //cvArCollection.setEnabled(true);

                                    dynamicArrayLists.get(3).setVisible(true);
                                    dynamicArrayLists.get(3).setEnable(true);
                                }

                                break;
                            case "IN":
                                //  cvInventory.setAlpha(1f);
                                //  cvInventory.setEnabled(true);
                                break;
                            case "ME":
//                            cvMerchandising.setEnabled(true);
//                            cvMerchOthers.setEnabled(true);
//                            cvMerchandising.setAlpha(1f);
//                            cvMerchOthers.setAlpha(1f);
                                dynamicArrayLists.get(4).setVisible(true);
                                dynamicArrayLists.get(4).setEnable(true);
                                // dynamicArrayLists.get(5).setVisible(true);
                                // dynamicArrayLists.get(5).setEnable(true);

                                break;
                        }
                    }
                    cvStart.setAlpha(0.5f);
                    cvStart.setEnabled(false);
                    cvExit.setAlpha(0.5f);
                    cvExit.setEnabled(false);
                    //transaction_id = customer_id;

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    public void manualStart() {
        try {
            NoTransactionReasonFragment manualStartFragment = new NoTransactionReasonFragment();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public void unScheduledCusStart() {
        try {
            NoTransactionReasonForUnscheduledFragment manualStartFragment = new NoTransactionReasonForUnscheduledFragment();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


        //Approval for Unscheduled Customer

    }

    public void normalStart() {
        try {
            startPopUp();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public void compareGeoCodesForVerification() {
        try {
            setLocationListener();
            if (customerGeoCode == null || customerGeoCode.trim().isEmpty()) {
                // No Geo Code available

                ManualStartConfirmFragment manualStartConfirmFragment = new ManualStartConfirmFragment();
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
                } else {
                    // Handle invalid format (e.g., no comma or incorrect split)
                    ManualStartConfirmFragment manualStartConfirmFragment = new ManualStartConfirmFragment();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public void callBarcodeForStartCustomer() {
        if (isCustomerLocNeeded.equals("Y")) {
            if (cust_enforce_cust_selection.equals("Y")) {
                new CustomAlertDialog.Builder()
                        .with(CustomerOperationDynamicActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                getResources().getString(R.string.if_not_reach_customer_location))
                        .setPositiveButtonText(getResources().getString(R.string.Scan))
                        .setNegativeButtonText(getResources().getString(R.string.Override))
                        .isCancelable(true)
                        .setTag("BarCodeStart")
                        .setListener(CustomerOperationDynamicActivity.this)
                        .show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CustomerOperationDynamicActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                getResources().getString(R.string.if_not_reach_customer_location))
                        .setPositiveButtonText(getResources().getString(R.string.Scan))
                        .setNegativeButtonText(getResources().getString(R.string.Manual_Start))
                        .isCancelable(true)
                        .setTag("BarCodeStart")
                        .setListener(CustomerOperationDynamicActivity.this)
                        .show();
            }
        } else {
            if (cust_enforce_cust_selection.equals("Y")) {

                new CustomAlertDialog.Builder()
                        .with(CustomerOperationDynamicActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning))
                        .setPositiveButtonText(getResources().getString(R.string.Scan_Barcode))
                        .setNegativeButtonText(getResources().getString(R.string.Override))
                        .isCancelable(true)
                        .setTag("BarCode")
                        .setListener(CustomerOperationDynamicActivity.this)
                        .show();
            } else {
                new CustomAlertDialog.Builder()
                        .with(CustomerOperationDynamicActivity.this)
                        .setTitle(getResources().getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.Please_ensure_Customer_barcode_is_available_for_scanning))
                        .setPositiveButtonText(getResources().getString(R.string.Scan_Barcode))
                        .setNegativeButtonText(getResources().getString(R.string.Manual_Start))
                        .isCancelable(true)
                        .setTag("BarCode")
                        .setListener(CustomerOperationDynamicActivity.this)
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
        try {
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
                                                cvStart.setEnabled(false);
                                                cvStart.setAlpha(0.5f);
                                                cvExit.setEnabled(true);
                                                cvExit.setAlpha(1.f);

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
                                                        }
                                                    } else {
                                                        dynamicArrayLists.get(2).setVisible(false);
                                                        dynamicArrayLists.get(2).setEnable(false);
                                                    }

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
                                                    }
                                                } else {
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
                                                } else {
                                                    dynamicArrayLists.get(1).setVisible(false);
                                                    dynamicArrayLists.get(1).setEnable(false);
                                                }

                                            }


                                        } else {
                                            cvStart.setEnabled(false);
                                            cvStart.setAlpha(0.5f);
                                            cvExit.setEnabled(true);
                                            cvExit.setAlpha(1.f);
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
                                                }
                                            } else {
                                                dynamicArrayLists.get(1).setVisible(false);
                                                dynamicArrayLists.get(1).setEnable(false);
                                            }
                                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {

                                                if (cusData.getIsSalesJob().equals("Y")) {
                                                    if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                                        dynamicArrayLists.get(0).setVisible(true);
                                                        dynamicArrayLists.get(0).setEnable(true);
                                                    } else {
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
                                                } else {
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
                                                } else {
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
                                                    }
                                                } else {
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
                                            DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                                            dataSynchronizing.callAllOfflineData();
                                        } else {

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
                            ManualStartConfirmFragment manualStartConfirmFragment = new ManualStartConfirmFragment();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void startPopUp() {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
                .isCancelable(true)
                .show();
    }

    private void initiateStartCustomer() {
        try {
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
            } catch (Exception e) {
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
                        cvStart.setEnabled(false);
                        cvStart.setAlpha(0.5f);
                        cvExit.setEnabled(true);
                        cvExit.setAlpha(1.f);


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
                                }
                            } else {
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
                            } else {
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
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }

                        }


                    } else {
                        cvStart.setEnabled(false);
                        cvStart.setAlpha(0.5f);
                        cvExit.setEnabled(true);
                        cvExit.setAlpha(1.f);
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
                            }
                        } else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                        }
                        if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {


                            if (cusData.getIsSalesJob().equals("Y")) {
                                if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                    dynamicArrayLists.get(0).setVisible(true);
                                    dynamicArrayLists.get(0).setEnable(true);
                                } else {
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
                        } else {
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
                                }
                            } else {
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
                            } else {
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
                            } else {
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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                        dataSynchronizing.callAllOfflineData();
                    } else {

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    @Override
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel, String key, String pass,ArrayList<ReasonModel> reasonModel2) {
        try {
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
            } catch (Exception e) {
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
                if (!startType.equals("UP")) {
                    Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);
                } else {
                    Pkey = CustomerVisitStatusTableAdapter.insertCustomerStartVisit(model);
                }
                // tvlocaccuracy.setText(model.getGeo_loc_accuracy());

                if (isCustomerScheduled.equals("N")) {
                    StartEndDayProcessSharedPref.setPkeyForNonSchStart(String.valueOf(Pkey));
                }
                switch (cusStartType) {
                    case "M":
//                                            startPopUp();
//                                            break;
                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                            if (customersequence <= (lastvisitseq + 1)) {
                                startPopUp();
                                break;
                            } else {

                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                            if (customersequence <= (lastvisitseq + 1)) {
                                callBarcodeForStartCustomer();
                                break;
                            } else {

                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
            } else if (Pkey > 0 && StartEndDayProcessSharedPref.getPkeyForNonSchStart().length() > 0 && isCustomerScheduled.equals("N")) {
                String reasonID = "";
                if (model.getCus_start_reason_id().isEmpty() || model.getCus_start_reason_id().length() == 0) {
                    reasonID = "";
                } else {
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
                            cvStart.setEnabled(false);
                            cvStart.setAlpha(0.5f);
                            cvExit.setEnabled(true);
                            cvExit.setAlpha(1.f);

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
                                    }
                                } else {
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
                                } else {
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
                                } else {
                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);
                                }

                            }


                        } else {
                            cvStart.setEnabled(false);
                            cvStart.setAlpha(0.5f);
                            cvExit.setEnabled(true);
                            cvExit.setAlpha(1.f);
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
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {

                                if (cusData.getIsSalesJob().equals("Y")) {
                                    if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                        dynamicArrayLists.get(0).setVisible(true);
                                        dynamicArrayLists.get(0).setEnable(true);
                                    } else {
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
                                } else {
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
                                } else {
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
                                } else {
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
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        } else {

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
                            cvStart.setEnabled(false);
                            cvStart.setAlpha(0.5f);
                            cvExit.setEnabled(true);
                            cvExit.setAlpha(1.f);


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
                                    }
                                } else {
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
                                } else {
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
                                } else {
                                    dynamicArrayLists.get(1).setVisible(false);
                                    dynamicArrayLists.get(1).setEnable(false);
                                }

                            }


                        } else {
                            cvStart.setEnabled(false);
                            cvStart.setAlpha(0.5f);
                            cvExit.setEnabled(true);
                            cvExit.setAlpha(1.f);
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
                            } else {
                                dynamicArrayLists.get(1).setVisible(false);
                                dynamicArrayLists.get(1).setEnable(false);
                            }
                            if (CustomerTransactionMasterTableAdapter.getEnableStatusFromId("0").equals("Y")) {


                                if (cusData.getIsSalesJob().equals("Y")) {
                                    if (LoginSharedPref.getRouteType().equals("SL") || LoginSharedPref.getRouteType().equals("DL")) {
                                        dynamicArrayLists.get(0).setVisible(true);
                                        dynamicArrayLists.get(0).setEnable(true);
                                    } else {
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
                                } else {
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
                                } else {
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
                                    }
                                } else {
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
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerStart", CustomerOperationDynamicActivity.activity);
                            dataSynchronizing.callAllOfflineData();
                        } else {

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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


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
                cvStart.setAlpha(1.0f);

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
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerExit", CustomerOperationDynamicActivity.activity);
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void RejectSuccessful(ArrayList<ReasonModel> reasonModel) {

    }

    //    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void unScheduleData(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel) {
        try {
            OverRideFragment override = new OverRideFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", customer_id);
            bundle.putString("customer_code", customer_code);
            bundle.putString("customer_name", customer_name);
            bundle.putString("transaction_count", transaction_count);
            bundle.putString("start_type", "M");
            override.setArguments(bundle);
            override.show(getSupportFragmentManager(), "ManualStart");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    public void unScheduleDataApproval(String cus_id, String transaction_Id, String startType) {
        try {

            UnScheduledApprovalFragment newDialogFragment = new UnScheduledApprovalFragment();
            Bundle bundle1 = new Bundle();
            bundle1.putString("cusId", customer_id);
            bundle1.putString("transaction_count", transaction_count);
            newDialogFragment.setArguments(bundle1);
            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
            newDialogFragment.show(transaction, "New_Dialog_Fragment");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    @Override
    public void sequenceapprovalpage(String custid, String custcode, String cusname, String cusnamearb, String transcount, String trnid) {
        try {
            customer_id = custid;
            customer_code = custcode;
            customer_name = cusname;
            customer_arabic = cusnamearb;
            transaction_count = transcount;
            transaction_id = trnid;
            compareGeoCodesForVerification();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    //    @RequiresApi(api = Build.VERSION_CODES.O)
    @TargetApi(Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("exit")) {
                finish();
            } else if (String.valueOf(tag).equals("CusExpiry")) {
                if (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")) {

                } else {//If condition Added by Arya 30Ap24
                    getCusExpiry();
                }
            } else if (String.valueOf(tag).equals("CusStart")) {
                CustomerStart();
            } else if (String.valueOf(tag).equals("CreditLimitExceed")) {
                CustomerStartCreditLimitExceed();
            } else if (String.valueOf(tag).equals("CusExit")) {
                if (StartEndDayProcessSharedPref.getEnforceNotification().equals("Y")) {
                } else {//If condition Added by Arya 30Ap24
                    CustomerExit();
                }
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
                    ManualDownload manual = new ManualDownload(CustomerOperationDynamicActivity.this, String.valueOf(supplementaryValues), CustomerOperationDynamicActivity.activity);
                    manual.checkThenInsertMasterPHPTagsToDB();


                } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok),"", "");
                    if (String.valueOf(supplementaryValues).contains("customerStart")) {
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerOperationDynamicActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(true)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerOperationDynamicActivity.this)
                                                    .show();
                                        } else {
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                    } else {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    }
                                } else {
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                    } else {
                        CustomerVisitStatusTableAdapter.updateExitStatus(customer_id);
//                    showAlertDialog("", getResources().getString(R.string.customer_exitdone_successfully), getResources().getString(R.string.ok),
//                            "", "exit", null);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.customer_exitdone_successfully), Toast.LENGTH_SHORT).show();
                        finish();
                        //   rl_on_call_layout.setVisibility(View.VISIBLE);
                    }
                }
            } else if (String.valueOf(tag).equals("logfile")) {
                if (NewIspage.contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationDynamicActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationDynamicActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                } else {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).contains("geocode")) {
                normalStart();
            } else if (String.valueOf(tag).contains("BarCodeStart") || String.valueOf(tag).contains("BarCode")) {
                if (cust_enforce_cust_selection.equals("Y")) {
                    if (LoginSharedPref.getrot_OverrideOnline().equals("Y")) {
                        sendOverrideApproval(customer_id, "B", "", "");
                    } else {
                        OverRideFragment override = new OverRideFragment();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(CustomerOperationDynamicActivity.this)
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
                                    CustomerOperationDynamicActivity.this, 1000);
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
                    try {

                        String[] tempArray = customerGeoCode.split(",");
                        double longitude = Double.parseDouble(tempArray[1]);
                        double latitude = Double.parseDouble(tempArray[0]);


                        Location loc1 = new Location("");
                        loc1.setLatitude(latitude);
                        loc1.setLongitude(longitude);
                        float distance = location.distanceTo(loc1);
                        if (distance < 1000) {
                            // Show in meters
                            tvlocaccuracy.setText(String.format(Locale.US,getResources().getString(R.string.you_are)+" %.0f m "+getResources().getString(R.string.away_from_this_customer),distance));
                            tvlocaccuracy.setTextColor(getResources().getColor(R.color.green_4));

                        } else {
                            // Show in kilometers with 4 decimal places
                            float distanceInKm =distance/ 1000f;
                            tvlocaccuracy.setText(String.format(Locale.US,getResources().getString(R.string.you_are)+" %,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f km "+getResources().getString(R.string.away_from_this_customer),distanceInKm));
                            tvlocaccuracy.setTextColor(getResources().getColor(R.color.red_4));
                        }


                        //tvlocaccuracy.setText(String.valueOf(location.getAccuracy()));
                        //tvlocaccuracy.setText(String.valueOf(distance));

                    }
                    catch (Exception ex)
                    {
                        tvlocaccuracy.setText(getResources().getString(R.string.location_not_available));
                        tvlocaccuracy.setTextColor(getResources().getColor(R.color.grey_new));
                    }

                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude, String locaccuracy) {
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
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
        try {
            if (manualandUpdateFlag.equals("N")) {
                updateMasterdatanotification(mdnId, page);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    //    @RequiresApi(api = Build.VERSION_CODES.O)
    @TargetApi(Build.VERSION_CODES.O)
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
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

                        String value = CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        try {
                            if (value.equals("Y")) {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray resultArray = jsonObject.getJSONArray("result");
                                FrequentlyBoughtItemsTableAdapter.insertData(String.valueOf(resultArray));
                            } else {
                                FrequentlyBoughtItemsTableAdapter.deleteData();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        masterdatanotification(NewIspage);
                    } catch (Exception ex) {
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

                        String value = CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        try {
                            if (value.equals("Y")) {
                                JSONObject jsonObject = new JSONObject(response);
                                JSONArray resultArray = jsonObject.getJSONArray("result");
                                FrequentlyBoughtOrderItemsTableAdapter.insertData(String.valueOf(resultArray));
                            } else {
                                FrequentlyBoughtOrderItemsTableAdapter.deleteData();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        masterdatanotification(NewIspage);
                    } catch (Exception ex) {
                        logFile.generateHeadLineLog(ex.getLocalizedMessage());
                    }
                }
            }
            if (tag == Constants.masterDataNotificationTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login",null);


                    if (String.valueOf(supplementary).contains("customerStart")) {
                        if (isCustomerScheduled.equals("N")) {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    Log.d("journey plan seq", LoginSharedPref.getJourneyPlanSeq());
                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerOperationDynamicActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(true)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerOperationDynamicActivity.this)
                                                    .show();
                                        } else {
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                    } else {
                                        switch (cusStartType) {
                                            case "M":
//                                            startPopUp();
//                                            break;
                                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                    if (customersequence <= (lastvisitseq + 1)) {
                                                        startPopUp();
                                                        break;
                                                    } else {

                                                        //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                    if (customersequence <= (lastvisitseq + 1)) {
                                                        callBarcodeForStartCustomer();
                                                        break;
                                                    } else {

                                                        //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                    }
                                } else {
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                    } else if (res[0][3].contains("Y")) {
                        manualandLogfileFlag = "N";
                        mdnId = res[0][0];
                        if (String.valueOf(supplementary).contains("customerStart")) {

                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
                                    getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
                                    getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                        }


                    } else if (res[0][5].contains("Y")) {
                        manualandLogfileFlag = "N";
                        mdnId = res[0][0];
                        logFileUpload(String.valueOf(supplementary));


                    } else {
                        if (String.valueOf(supplementary).contains("customerStart")) {
                            if (isCustomerScheduled.equals("N")) {
                                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                    if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        unScheduledCusStart();
                                    }
                                }
                            } else {
                                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                    /// Checking if customer geo code is required
                                    if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                new CustomAlertDialog.Builder()
                                                        .with(CustomerOperationDynamicActivity.this)
                                                        .setTitle(getResources().getString(R.string.alert))
                                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                        .isCancelable(true)
                                                        .setTag("CusStartEnd")
                                                        .setListener(CustomerOperationDynamicActivity.this)
                                                        .show();
                                            } else {
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                        } else {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerOperationDynamicActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(true)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerOperationDynamicActivity.this)
                                                    .show();
                                        }
                                    } else {
                                        switch (cusStartType) {
                                            case "M":
//                                            startPopUp();
//                                            break;
                                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                    if (customersequence <= (lastvisitseq + 1)) {
                                                        startPopUp();
                                                        break;
                                                    } else {

                                                        //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                    if (customersequence <= (lastvisitseq + 1)) {
                                                        callBarcodeForStartCustomer();
                                                        break;
                                                    } else {

                                                        //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                } else {
                                    unScheduledCusStart();
                                }
                            }
                        } else {
                            if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                /// Checking if customer geo code is required
                                if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                    if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                        int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                        int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                        if (customersequence <= (lastvisitseq + 1)) {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerOperationDynamicActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(true)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerOperationDynamicActivity.this)
                                                    .show();
                                        } else {
                                            NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                    } else {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    }
                                } else {
                                    switch (cusStartType) {
                                        case "M":
//                                            startPopUp();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    startPopUp();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                            if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                if (customersequence <= (lastvisitseq + 1)) {
                                                    callBarcodeForStartCustomer();
                                                    break;
                                                } else {

                                                    //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                    NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                        if (manualandLogfileFlag.equals("Y")) {
                            if (String.valueOf(supplementary).contains("customerStart")) {

                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_start),
                                        getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.download_master_data_cs_exit),
                                        getResources().getString(R.string.manual_download), "", "manualDownload", String.valueOf(supplementary));
                            }

                        } else {
                            updateMasterdatanotification(mdnId, String.valueOf(supplementary));
                        }
                    } else {
                        Toast.makeText(this, getResources().getString(R.string.Log_file_upload_failed), Toast.LENGTH_SHORT).show();
                        if (manualandLogfileFlag.equals("Y")) {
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
                            DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerExit", CustomerOperationDynamicActivity.activity);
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
                    manualandUpdateFlag = "N";
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.UpdateMasterDataNotificationJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][1].contains("Success")) {
                        manualandUpdateFlag = "N";
                        if (String.valueOf(supplementary).contains("customerStart")) {
                            if (isCustomerScheduled.equals("N")) {
                                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                    if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        unScheduledCusStart();
                                    }
                                }
                            } else {
                                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                                    /// Checking if customer geo code is required
                                    if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                new CustomAlertDialog.Builder()
                                                        .with(CustomerOperationDynamicActivity.this)
                                                        .setTitle(getResources().getString(R.string.alert))
                                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                        .isCancelable(true)
                                                        .setTag("CusStartEnd")
                                                        .setListener(CustomerOperationDynamicActivity.this)
                                                        .show();
                                            } else {
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                        } else {
                                            new CustomAlertDialog.Builder()
                                                    .with(CustomerOperationDynamicActivity.this)
                                                    .setTitle(getResources().getString(R.string.alert))
                                                    .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                            getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                            getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                    .setPositiveButtonText(getResources().getString(R.string.ok))
                                                    .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                    .isCancelable(true)
                                                    .setTag("CusStartEnd")
                                                    .setListener(CustomerOperationDynamicActivity.this)
                                                    .show();
                                        }
                                    } else {
                                        switch (cusStartType) {
                                            case "M":
//                                            startPopUp();
//                                            break;
                                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                    if (customersequence <= (lastvisitseq + 1)) {
                                                        startPopUp();
                                                        break;
                                                    } else {

                                                        //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                                    if (customersequence <= (lastvisitseq + 1)) {
                                                        callBarcodeForStartCustomer();
                                                        break;
                                                    } else {

                                                        //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                    if (LoginSharedPref.getRouteType().equals("SL")) {
                        CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                    } else if (LoginSharedPref.getRouteType().equals("OA")) {
                        CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                    } else if (LoginSharedPref.getRouteType().equals("OR")) {
                        CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                    } else {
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
                            if (LoginSharedPref.getRouteType().equals("SL")) {
                                CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                            } else if (LoginSharedPref.getRouteType().equals("OA")) {
                                CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                            } else if (LoginSharedPref.getRouteType().equals("OR")) {
                                CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                            } else {
                                masterdatanotification(String.valueOf(supplementary));
                            }
                        } else {
                            progressBar.dismiss();
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                    getResources().getString(R.string.ok), "", "", null);
                        }

                    } else {
//                    masterdatanotification(String.valueOf(supplementary));
                        if (LoginSharedPref.getRouteType().equals("SL")) {
                            CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                        } else if (LoginSharedPref.getRouteType().equals("OA")) {
                            CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                        } else if (LoginSharedPref.getRouteType().equals("OR")) {
                            CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                        } else {
                            masterdatanotification(String.valueOf(supplementary));
                        }

                    }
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

                    try {

                        if (progressBar.isShowing()) {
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
                        }
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Notification), getResources().getString(R.string.ok),
//                            "", "CusExpiry", null);
                        else {
                            getCusExpiry();
                        }
                    } catch (Exception ex) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        getCusExpiry();
                    }
                }

            }
            if (tag.equals(NotificationCETag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    cvExit.setEnabled(true);
                    CustomerExit();
                } else {
                    cvExit.setEnabled(true);
                    if (progressBar.isShowing()) {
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
                    }
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Notification), getResources().getString(R.string.ok),
//                            "", "CusExit", null);
                    else {
                        CustomerExit();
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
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
            if (tag == transferInHeaderTag) {
//            masterdatanotification(String.valueOf(supplementary));
                if (LoginSharedPref.getRouteType().equals("SL")) {
                    CustomerFrequentlyBoughtItems(String.valueOf(supplementary));
                } else if (LoginSharedPref.getRouteType().equals("OA")) {
                    CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));

                } else if (LoginSharedPref.getRouteType().equals("OR")) {
                    CustomerFrequentlyBoughtItemsOrder(String.valueOf(supplementary));
                } else {
                    masterdatanotification(String.valueOf(supplementary));
                }
            }
            if (tag == Constants.masterDataNotificationTag) {
                if (NewIspage.contains("customerStart")) {
                    if (isCustomerScheduled.equals("N")) {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                new CustomAlertDialog.Builder()
                                        .with(CustomerOperationDynamicActivity.this)
                                        .setTitle(getResources().getString(R.string.alert))
                                        .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                        .setPositiveButtonText(getResources().getString(R.string.ok))
                                        .setNegativeButtonText(getResources().getString(R.string.cancel))
                                        .isCancelable(true)
                                        .setTag("CusStartEnd")
                                        .setListener(CustomerOperationDynamicActivity.this)
                                        .show();
                            } else {
                                unScheduledCusStart();
                            }
                        }
                    } else {
                        if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                            /// Checking if customer geo code is required
                            if ((isCustomerLocNeeded.isEmpty() || isCustomerLocNeeded.contains("Y")) && customerGeoCode.length() == 0) {
                                Log.d("journey plan sequence", LoginSharedPref.getJourneyPlanSeq());
                                if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                    int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                    int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                    if (customersequence <= (lastvisitseq + 1)) {
                                        new CustomAlertDialog.Builder()
                                                .with(CustomerOperationDynamicActivity.this)
                                                .setTitle(getResources().getString(R.string.alert))
                                                .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                        getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                        getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                                .setPositiveButtonText(getResources().getString(R.string.ok))
                                                .setNegativeButtonText(getResources().getString(R.string.cancel))
                                                .isCancelable(true)
                                                .setTag("CusStartEnd")
                                                .setListener(CustomerOperationDynamicActivity.this)
                                                .show();
                                    } else {
                                        NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                } else {
                                    new CustomAlertDialog.Builder()
                                            .with(CustomerOperationDynamicActivity.this)
                                            .setTitle(getResources().getString(R.string.alert))
                                            .setDescription(getResources().getString(R.string.Customer_Location_will_be_fetched) +
                                                    getResources().getString(R.string.Please_ensure_that_you_are_in_the_customer_location) +
                                                    getResources().getString(R.string.if_not_reach_customer_location_then_press_OK))
                                            .setPositiveButtonText(getResources().getString(R.string.ok))
                                            .setNegativeButtonText(getResources().getString(R.string.cancel))
                                            .isCancelable(true)
                                            .setTag("CusStartEnd")
                                            .setListener(CustomerOperationDynamicActivity.this)
                                            .show();
                                }
                            } else {
                                switch (cusStartType) {
                                    case "M":
//                                            startPopUp();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                startPopUp();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
//                                            callBarcodeForStartCustomer();
//                                            break;
                                        if (LoginSharedPref.getJourneyPlanSeq().equals("Y")) {
                                            int customersequence = CustomerSequenceTableAdapter.getSequenceno(customer_id);
                                            int lastvisitseq = CustomerSequenceTableAdapter.getlastvisited();
                                            if (customersequence <= (lastvisitseq + 1)) {
                                                callBarcodeForStartCustomer();
                                                break;
                                            } else {

                                                //listener.popupforseqoverride( model.getCus_ID(), model.getCus_Code(),model.getCus_Name(),model.getCusNameArabic(),model.getTransaction_count(),transcation_id,lastvisitseq,customersequence);
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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
                                                NoTransactionReasonForSequenceoverride manualStartFragment = new NoTransactionReasonForSequenceoverride();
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

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else if (tag == InsVanStockTag) {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else if (tag == UpdateMasterDataNotificationTag) {
                manualandUpdateFlag = "N";
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag, "");
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else if (String.valueOf(tag).equals(NotificationTag)) {
                manualandUpdateFlag = "N";
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.NotificationTag, "");
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            } else if (String.valueOf(tag).equals(UploadDbAndLogTag)) {
                manualandLogfileFlag = "N";
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Failed_to_upload_log_file),
                        getResources().getString(R.string.ok), "", "logfile", "");
                if (progressBarLog.isShowing()) {
                    progressBarLog.dismiss();
                }

            } else if (String.valueOf(tag).equals(OverrideOnlineApprovalTag)) {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", "");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.OverrideOnlineApprovalTag);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            } else if (String.valueOf(tag).equals(NotificationCETag)) {
//            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"","");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.NotificationCETag);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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
            if (iscfocMAnd && (value.contains("CFOC"))&& CustomerTransactionMasterTableAdapter.getEnableStatusFromId("6").equals("Y") && cusData.getIsCustomerService().equals("Y")) {
                if (!isCfocDone) {
                    msg = msg + "\n * Customer Foc";
                    mandatory = "N";
                }
            }}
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
//                case "AT":
//                    isAtMAnd = true;
//                    break;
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
                case "CFOC":
                    iscfocMAnd = true;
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
        try {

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
                isSrrDone = true;
            } else {
                isSrrDone = false;
            }

            //Dispute request
            float DisputeRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DSR");
            if (DisputeRequestCount > 0) {
                isDisDone = true;
            } else {
                isDisDone = false;
            }


            float CustomerFoccount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "CFOC");
            if (CustomerFoccount > 0) {
                isCfocDone = true;
            } else {
                isCfocDone = false;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }

    public void setMasterDataAvailable() {
        try {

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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



    public void insertVanStockPhp() {
        try {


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
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey), getVanStockBatchJson(), LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    //    @RequiresApi(api = Build.VERSION_CODES.O)
    @TargetApi(Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays) {

        boolean exceeded = false;
        //String sDate1="31/12/1998";
        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy");
        //Date date1=formatter1.parse(sDate1);
        if (item_list_AR.size() > 0) {
            Date dt;
            String invdate;
            for (int i = 0; i < item_list_AR.size(); i++) {
                invdate = item_list_AR.get(i).getDate();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy", Locale.US);
                LocalDate InvDate = LocalDate.parse(invdate, formatter);

                Date c = Calendar.getInstance().getTime();
                SimpleDateFormat df = new SimpleDateFormat("dd MMM yy", Locale.US);
                String curdate = df.format(c);
                LocalDate DateNow = LocalDate.parse(curdate, formatter);
                Period period = Period.between(InvDate, DateNow);
                int diff = period.getDays();
                if (credilitlimitdays < diff) {
                    exceeded = true;
                }
                String s = "";


            }
            //String strTotal = String.format("%.2f", total);
            return exceeded;
        } else {
            return exceeded;
        }
    }

    private double getTotalBalance() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
            }
            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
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


    private void getCustomerDataAR() {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        try {
            masterList.clear();
            masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
            masterListWithAllStatus.clear();
            masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(cusID);
            getCustomerDataAR();
            if (masterList.isEmpty()) {
                //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void showAlertDialogs(String title, String message, String positiveButtonText, String negativeButtonText) {
        AlertDialog.Builder builder = new AlertDialog.Builder(CustomerOperationDynamicActivity.this);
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
        try {
            if (onCallEnabledAtLeastOnce.equals("Y")) {
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    DataSynchronizing dataSynchronizing = new DataSynchronizing(CustomerOperationDynamicActivity.this, "customerExit", CustomerOperationDynamicActivity.activity);
                    dataSynchronizing.callAllOfflineData();
                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerListActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                }
            } else {
                Intent intent = new Intent(CustomerOperationDynamicActivity.this, CustomerListActivity.class);
                startActivity(intent);
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void Cancel() {
        exitCancel = "Y";
    }

    @Override
    public void overRideOnline(String cusId, String type,String radius,String currRadius) {
        try {
            sendOverrideApproval(cusId, type, radius, currRadius);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void SendCreditApproval(String cus_id, String overridetype) {

    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype) {

    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype,String ooa_id) {

    }

    @Override
    public void garceAlert(String cus_id, String key, String pass, String overridetype, String totalinvamtnew, String cuscreditdays, String creditlimitdays, String usedcreditlimit, String cuscreditlimit, String creditlimit, String orderamt,String  totalinvamttopaid) {

    }
}