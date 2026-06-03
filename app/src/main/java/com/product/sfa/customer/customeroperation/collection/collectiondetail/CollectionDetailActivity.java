
package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import androidx.appcompat.widget.PopupMenu;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.CustomerCreditLimitApprovalFragment;
import com.product.sfa.CustomerCreditLimitApprovalFragmentNew;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;

import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.collection.ImagePopUp;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailsListener;
import com.product.sfa.customer.customeroperation.collection.orderitemlist.OrderItemListActivity;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerItemListActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CreditapprovalListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.MustSellApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.MustSellListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditAlertFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.inventory.loadtransfer.details.ApprovalActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeActivity;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListNewActivity;
import com.product.sfa.promotion.promotionreview.PromotionReviewActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.ItemDataModel;
import com.product.sfa.utils.spinner.ItemUOMDataModel;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerOrderTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceChargesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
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
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

//import org.checkerframework.checker.nullness.qual.NonNull;
//import org.checkerframework.checker.nullness.qual.Nullable;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;

import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.InsFreeSampleApprovalKeys;
import static com.product.sfa.utils.volley.Constants.InsFreeSampleApprovalPHP;
import static com.product.sfa.utils.volley.Constants.InsFreeSampleApprovalTag;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostMustSellApprovalKeys;
import static com.product.sfa.utils.volley.Constants.PostMustSellApprovalPHP;
import static com.product.sfa.utils.volley.Constants.PostMustSellApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateDataKeys;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdatePHP;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateTag;


public class CollectionDetailActivity extends AppCompact implements CollectionDetailsListener, MustSellListener,CustomerCreditListener, ImagePopUp, CustomAlertDialogOld.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack , PriceChangeListener, CreditapprovalListener, CustomerStartListener {

    String TransID;
    String HeadID;
    String Returnid;

    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<ItemUOMDataModel> ItemUOM = new ArrayList<>();
    private ArrayList<ItemDataModel> Item = new ArrayList<>();

    private ArrayList<SalesOrderDetailsDataModel> item_list_new = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();

    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionListNew = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();

    boolean shouldHandleResultInResume = true;
    private ArrayList<RecentOrderHomeModel> recent_list = new ArrayList<>();
    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private ArrayList<CollectionReqDetailsDataModel> collection_details_must_sell = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot, ivMenu;
    Button btnProceed, btnQuotation,btnSendForApproval;
    RelativeLayout rl_title, rlFilterCollection, rlPdf, rlBack,rlItemSummary;
    CardView cvPdf;
    EditText etSearch;
    LinearLayout ll_fore_casted,ll_must_sell,li_FreqBoughtItem,ll_promotion;
    TextView tvActivityTitle, tvSubTotal, tvVat, tvTotalAmount, tvLineTotal, tvNoData, tvCurrency, tvTotalAmountValue,tvItemCount;
    View albView;
    private CollectionDetailAdapter collection_ItemsAdapter;
    private CollectionDetailDraftAdapter collection_draftItemsAdapter;
    public ProgressBar progressBar;
    public ProgressBar progressBarNew;
    String customer_id, transaction_id, isPage, collectionNumber = "", comments = "", headId, orderId, ordNumber, orderNumber,headIdRecent, payment_type;
    String clrID, typee,salID;;
    Handler handler = new Handler();
    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    String stvSubTotal, stvVat, stvTotalAmountValue;

    private Spinner categorySpinner, subCatSpinner;
    boolean userSelectCategory = false;
    boolean userSelectSubCategory = false;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    LanguageManager languageManager;

    private static CollectionDetailActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    //pagination
    LinearLayoutManager layoutManager;
    LinearLayoutManager layoutManager1;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    int mustsellitemcount = 0;
    String Type;
    int draftSize;
    ImageView  iv_forcaste,iv_must_sell,iv_promotion,ivFrqBoughtItems;
    TextView tv_must_sell, tv_forcaste;

    int mussellno=0;
    int acheivedno=0;
    int mustsellitemonlist=0;
    int Unselected_mus_sell=0;
    int Unselected_fore_cast=0;
    int Unselected_promotion = 0, Unselected_frequentlyBought =0;
    long CreditDaysBetween=0;
    String[] invdate_days;
    String[] credilimit_data;

    String isApproved="N",priceChangeId="",customerDataCalled="N";
    private String currentDocType = "O";
    private static final long UI_REFRESH_INTERVAL = 1 * 60 * 1000; // 2 minutes
    private Handler uiHandler = new Handler(Looper.getMainLooper());

    private final Runnable uiRefreshRunnable = new Runnable() {
        @Override
        public void run() {
            getcustomerdata(1, "normal");; // 🔥 re-read table
            uiHandler.postDelayed(this, UI_REFRESH_INTERVAL);
        }
    };


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            initTables();
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_collection_detail);
            mustsellitemcount = 0;
            getIntentValues();
            cast();
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            initValuesToViews();
            initCustomerRecyclerView("");
            listener();
            shouldHandleResultInResume = true;
            checkLocationPermission();
            setCategorySpinner();
            FGValueTempTableAdapter.deletePromoRangeData();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            client = LocationServices.getFusedLocationProviderClient(this);
            setLocationListener();
            getCustomerARDataFromDB(customer_id);
            if (isPage.equals("suggestedOrder")) {
                ll_fore_casted.setVisibility(View.VISIBLE);
            } else {
                ll_fore_casted.setVisibility(View.GONE);
            }
            ll_must_sell.setVisibility(View.VISIBLE);

            int mus_sell_is = CusMapHeaderTableAdapter.IsMustsellItemExits(customer_id);
            if (mus_sell_is == 0) {
                ll_must_sell.setVisibility(View.GONE);
            }
            int fore_cast_is = SuggestedOrderReqTableAdapter.IsForecastItemExits(customer_id);
            if (fore_cast_is == 0) {
                ll_fore_casted.setVisibility(View.GONE);
            }
            if (savedInstanceState != null) {
                currentDocType = savedInstanceState.getString("currentDocType", "O");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initTables() {
        try {
            ItemsUOMTableAdapter.init(this);
            CustomerOrderTypeTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            SuggestedOrderReqTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            PriceChangeTempOrderTableAdapter.init(this);
            PriceChangeApprovalOrderStatusTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            CollectionDetailTableAdapter.init(this);
            CollectionHeaderTableAdapter.init(this);
            LocationTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RecentOrdersTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            FilterTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            CusMapHeaderTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteTableAdapter.init(this);
            FGValueTableAdapter.init(this);
            FGValueTempTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    protected void onPause() {
        uiHandler.removeCallbacksAndMessages(null);
        super.onPause();
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            getcustomerdata(1, "normal");
            uiHandler.post(uiRefreshRunnable);
            String approvalNeeded = "N";
            if (!("freeSample".equals(isPage)) && isApproved.equals("N")) {
                //cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (CustomerTableAdapter.getPriceChangeFlagOrder(customer_id).equals("Y")) {
                    if (PriceChangeTempOrderTableAdapter.IsPriceChange() > 0) {
                        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
                        list = TemporaryOrderRequestTableAdapter.getDataForPriceChangeCheck();
                        for (int i = 0; i < list.size(); i++) {
                            if (PriceChangeTempOrderTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()) > 0) {
                                approvalNeeded = "Y";
                                break;
                            } else if (PriceChangeTempOrderTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()) > 0) {
                                approvalNeeded = "Y";
                                break;
                            } else {
                                approvalNeeded = "N";
                            }
                        }
                        if (approvalNeeded.equals("Y")) {
                            btnProceed.setVisibility(View.GONE);
                            btnQuotation.setVisibility(View.GONE);
                            btnSendForApproval.setVisibility(View.VISIBLE);
                        } else {
                            btnProceed.setVisibility(View.VISIBLE);
                            if (cusData.getEnableQuotation().equals("N")) {
                                if (!isPage.equals("freeSample"))
                                    btnQuotation.setVisibility(View.GONE);
                            } else {
                                if (!isPage.equals("freeSample"))
                                    btnQuotation.setVisibility(View.VISIBLE);
                            }
                            btnSendForApproval.setVisibility(View.GONE);
                        }

                    } else {
                        btnProceed.setVisibility(View.VISIBLE);
                        if (cusData.getEnableQuotation().equals("N")) {
                            if (!isPage.equals("freeSample"))
                                btnQuotation.setVisibility(View.GONE);
                        } else {
                            if (!isPage.equals("freeSample"))
                                btnQuotation.setVisibility(View.VISIBLE);
                        }
                        btnSendForApproval.setVisibility(View.GONE);
                    }

                } else {
                    btnProceed.setVisibility(View.VISIBLE);

                    if (cusData.getEnableQuotation().equals("N")) {
                        if (!isPage.equals("freeSample"))
                            btnQuotation.setVisibility(View.GONE);
                    } else {
                        if (!isPage.equals("freeSample"))
                            btnQuotation.setVisibility(View.VISIBLE);
                    }
                    btnSendForApproval.setVisibility(View.GONE);
                }
            }
            if ("freeSample".equals(isPage)) {
                tvActivityTitle.setText(getResources().getString(R.string.free_sample_order));
                btnQuotation.setVisibility(View.GONE);
                btnSendForApproval.setVisibility(View.GONE);
                btnProceed.setVisibility(View.VISIBLE);
                btnProceed.setText(R.string.proceed);
                if ("Y".equals(cusData.getRcs_EnableFreeSampleOrderApproval())) {
                    btnQuotation.setVisibility(View.GONE);
                    btnProceed.setVisibility(View.VISIBLE);
                    btnSendForApproval.setVisibility(View.GONE);
                    btnProceed.setText(R.string.send_for_approval);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onBackPressed() {
        try {
            FilterTableAdapter.clearAllFiltersForPage("collection");
            if (isPage.equals("newCollection")) {
                finish();
                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            isPage = getIntent().getStringExtra("isPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
            typee = getIntent().getStringExtra("typee");
            payment_type = getIntent().getStringExtra("payment_type");
            orderNumber = getIntent().getStringExtra("orderNumber");
//            if(!(isPage.equals("recent"))) {
//                transaction_id = getIntent().getStringExtra("transaction_id");
//            }
            if (isPage.equals("newCollection")) {
                clrID = getIntent().getStringExtra("clrID");
                collectionNumber = getIntent().getStringExtra("collectionNumber");
                comments = getIntent().getStringExtra("comments");
            } else if (isPage.equals("edit")) {
                headId = getIntent().getStringExtra("pkey");
                comments = getIntent().getStringExtra("comments");
            } else if (isPage.equals("draft")) {
                headId = getIntent().getStringExtra("pKey");
                comments = getIntent().getStringExtra("comments");
                collectionNumber = getIntent().getStringExtra("collectionNumber");
            } else if (isPage.equals("recent")) {
                orderId = getIntent().getStringExtra("orderId");
                ordNumber = getIntent().getStringExtra("ordNumber");
                headIdRecent = getIntent().getStringExtra("pkey");
            }
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
            }
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        isPage = savedInstanceState.getString("isPage");
        typee = savedInstanceState.getString("typee");
        payment_type = savedInstanceState.getString("payment_type");
        orderNumber = savedInstanceState.getString("orderNumber");
        if (isPage.equals("newCollection")) {
            clrID = savedInstanceState.getString("clrID");
            collectionNumber = savedInstanceState.getString("collectionNumber");
            comments = savedInstanceState.getString("comments");
        } else if (isPage.equals("edit")) {
            headId = savedInstanceState.getString("pkey");
        } else if (isPage.equals("draft")) {
            headId = getIntent().getStringExtra("pKey");
            comments = getIntent().getStringExtra("comments");
        } else if (isPage.equals("recent")) {
            orderId = savedInstanceState.getString("orderId");
            ordNumber = savedInstanceState.getString("ordNumber");
            headIdRecent = savedInstanceState.getString("pkey");
        }
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
        }

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("currentDocType", currentDocType);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("typee", typee);
        outState.putString("payment_type", payment_type);
        outState.putString("orderNumber", orderNumber);
        if (isPage.equals("newCollection")) {
            outState.putString("clrID", clrID);
            outState.putString("collectionNumber", collectionNumber);
            outState.putString("comments", comments);
        } else if (isPage.equals("edit")) {
            outState.putString("pkey", headId);
        } else if (isPage.equals("draft")) {
            outState.putString("pKey", headId);
        } else if (isPage.equals("recent")) {
            outState.putString("orderId", orderId);
            outState.putString("ordNumber", ordNumber);
            outState.putString("pkey", headIdRecent);
        }
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
        }

    }

    private void getcustomerdata(int count, String type) {
        try {
            String catID = "0", sub_catID = "0";

            if (categoryList != null && !categoryList.isEmpty() &&
                    categorySpinner.getSelectedItemPosition() >= 0 &&
                    categorySpinner.getSelectedItemPosition() < categoryList.size()) {

                catID = categoryList.get(categorySpinner.getSelectedItemPosition()).getId();
            }

            if (subCatList != null && !subCatList.isEmpty() &&
                    subCatSpinner.getSelectedItemPosition() >= 0 &&
                    subCatSpinner.getSelectedItemPosition() < subCatList.size()) {

                sub_catID = subCatList.get(subCatSpinner.getSelectedItemPosition()).getId();
            }

            customerDataCalled = "Y";
            if (isPage.equals("addNew")) {
                getCustomerDataAddNew(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

            } else if (isPage.equals("OOS")) {
                getCustomerDataOOS(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

            } else if (isPage.equals("suggestedOrder")) {
                getCustomerItemsSuggestedFilter(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else if (isPage.equals("newCollection")) {
                getNewCollectionDetailData();
            } else if (isPage.equals("recent")) {
                getRecentOrdersFilter(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else if (isPage.equals("newedit")) {
                getEditOrderRequestData(count, "normal", catID, sub_catID, etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else if (isPage.equals("draft")) {
                getDraftCollectionData(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else if (isPage.equals("freeSample")) {
                getCustomerDataAddNew(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else {
                getEditCollectionData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getEditCollectionData() {
        try {
            collection_details.clear();
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list.clear();
            list = NewCollectionDetailTableAdapter.getNewCollectionDetails(String.valueOf(headId), customer_id);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                } else {
                    model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                }

                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());

                if (list.get(i).getPiecePrice().equals("")) {
                    model.setPiecePrice("0");
                } else {
                    model.setPiecePrice(list.get(i).getPiecePrice());

                }

                if (list.get(i).getCasePrice().equals("")) {
                    model.setPiecePrice("0");
                } else {
                    model.setCasePrice(list.get(i).getCasePrice());

                }
                model.setCasePrice(list.get(i).getCasePrice());
//            model.setPiecePrice(list.get(i).getPiecePrice());
                model.setUpc(list.get(i).getUpc());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                model.setIsVatEnabled(enabled);
                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
                collection_details.add(model);
            }

            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);

            for (int i = 0; i < item_list.size(); i++) {
                if (!checkIdExits(item_list.get(i).getPrd_id())) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    model.setItm_name(item_list.get(i).getItm_name());
                    model.setPrdCode(item_list.get(i).getPrd_code());
                    model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                    model.setIsVatEnabled(item_list.get(i).getIsVat());
                    //  }
                    if (item_list.get(i).getIsVat().equals("Y")) {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    //model.setVatPercent(item_list.get(i).getVatPerc());
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                    model.setCld_itm_id(item_list.get(i).getPrd_id());
                    model.setCasePrice(item_list.get(i).getCasePrice());


                    if (item_list.get(i).getPiecePrice().equals("")) {
                        model.setPiecePrice("0");
                    } else {
                        model.setPiecePrice(item_list.get(i).getPiecePrice());

                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setUpc(item_list.get(i).getItm_upc());
                    model.setCatId(item_list.get(i).getCatID());
                    model.setSubCatID(item_list.get(i).getSubCatID());
                    collection_details.add(model);
                }
            }
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getDraftCollectionData(String catId, String subCatId, String prdName, int count, String type,int isMustSell, int isPromotion, int isFrequentlyBought){
        try {
            String query = "", query1 = "", query2 = "", query3 = "";
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount = 0;
            }
//            if (subCatId.equals("")) {
//                subCatId = "0";
//            }
//            if (catId.equals("")) {
//                catId = "0";
//            }
//            if(isMustSell==1){
//                query1 = " and ot.IsMustSellItem='Y' ";
//                query2 = " and b.IsMustSellItem='Y' ";
//
//            }
//            // query = "c.cus_id in (" + customer_id + ")";
//            if (!prdName.equals("")) {
//                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//            }
//            if (!catId.equals("0")) {
//                query = query + " and a.prd_cat_id = " + catId;
//            }
//            if (Integer.parseInt(subCatId) > 0) {
//                query = query + " and a.prd_sct_id = " + subCatId;
//            }

            if (subCatId.equals("")) subCatId = "0";
            if (catId.equals("")) catId = "0";

            // ✅ Must Sell filter
            // ✅ Must Sell filter
            if (isMustSell == 1) {
                query1 += " AND (UPPER(IFNULL(md.IsMustSellItem,'N'))='Y' OR IFNULL(md.IsMustSellItem,'0')='1') ";
                query2 += " AND (UPPER(IFNULL(b.IsMustSellItem,'N'))='Y' OR IFNULL(b.IsMustSellItem,'0')='1') ";
                query3 += " "; // no IsMustSellItem column in ot
            }
            // ✅ Promotion filter (fix: check numeric '0' or null)
            if (isPromotion == 1) {
                query1 += " AND IFNULL(Ispromotion,'0') <> '0' ";
                query2 += " AND IFNULL(Ispromotion,'0') <> '0' ";
                query3 += " AND IFNULL(Ispromotion,'0') <> '0' ";
            }

            // ✅ Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query1 += " AND IFNULL(IsFrequentlyBought,'0') = '1' ";
                query2 += " AND IFNULL(IsFrequentlyBought,'0') = '1' ";
                query3 += " AND IFNULL(IsFrequentlyBought,'0') = '1' ";
            }

            if (!prdName.equals("")) {
                query += " AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%') ";
            }

            if (!catId.equals("0")) {
                query += " AND a.prd_cat_id = " + catId;
            }

            if (Integer.parseInt(subCatId) > 0) {
                query += " AND a.prd_sct_id = " + subCatId;
            }

//            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinner(count, query, customer_id);
//            for (int i = 0; i < item_list.size(); i++) {
//                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
//                if (languageManager.getLang().equals("en")) {
//                    model.setItm_name(item_list.get(i).getPrd_Name());
//                } else {
//                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
//                }
//                model.setPrdCode(item_list.get(i).getPrd_code());
//                model.setIsVatEnabled(item_list.get(i).getIsVat());
//                // }
//                if (item_list.get(i).getIsVat().equals("Y")) {
//                    model.setVatPercent(item_list.get(i).getVatPerc());
//                } else {
//                    model.setVatPercent("0.00");
//                }
//                model.setCaseQty(item_list.get(i).getH_uom_Qty());
//                model.setPieceQty(item_list.get(i).getL_uom_Qty());
//                model.setCld_itm_id(item_list.get(i).getPrd_ID());
//                model.setUpc(item_list.get(i).getPrd_upc());
//                model.setCatId(item_list.get(i).getPrd_cat_id());
//                model.setSubCatID(item_list.get(i).getPrd_sct_id());
//                model.setSortOrder(0);
//                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
//                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
//                {
//                    model.setPriceChangeStatus("");
//                }
//                else {
//                    model.setPriceChangeStatus(priceChangeStatus);
//                }
//
//                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
//                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
//                        model.setIsPriceChange("Y");
//                    }
//                    else {
//                        model.setIsPriceChange("N");
//                    }
//                    if(priceChangeStatus.equals("R")){
//                        model.setCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getPrd_ID(),item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                        model.setPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id(), customer_id, payment_type));
//                        //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
//                    }
//                    else {
//                        //model.setUomList(PriceChangeTempOrderTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
//                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(),item_list.get(i).getH_uom_id()));
//                        model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id()));
//                    }
//                }
//                else {
//                    model.setIsPriceChange("N");
//                    model.setCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getPrd_ID(),item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                    model.setPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id(), customer_id, payment_type));
//                    //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
//                }
//                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
//                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
////                model.setCasePrice(item_list.get(i).getCasePrice());
////                model.setPiecePrice(item_list.get(i).getPiecePrice());
////                model.setLowerUpc(item_list.get(i).getL_uom_upc());
////                model.setHigherUpc(item_list.get(i).getH_uom_upc());
//                model.sethUomName(ItemsUOMTableAdapter.getSingleUomName(item_list.get(i).getH_uom_id()));
//                model.setlUomName(ItemsUOMTableAdapter.getSingleUomName(item_list.get(i).getL_uom_id()));
//                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getPrd_ID(),item_list.get(i).getL_uom_id()));
//                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list.get(i).getPrd_ID(),item_list.get(i).getH_uom_id()));
//                model.setItmImage(item_list.get(i).getPrd_Image());
//                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
//                model.setIs_promotion(item_list.get(i).getIs_promotion());
//                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
//                    mustsellitemcount = mustsellitemcount + 1;
//                }
//                model.setIndex(i);
//                collection_details.add(model);
//            }
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list = NewCollectionDetailTableAdapter.getNewRecentOrderData(String.valueOf(headId), count, query, customer_id, payment_type, query3, query2, query1);
            tvItemCount.setText(String.valueOf(NewCollectionDetailTableAdapter.getNewRecentOrderDataCount(String.valueOf(headId), count, query, customer_id, payment_type, query3, query2, query1)));

            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                    model.setPrd_long_Desc(list.get(i).getPrd_long_Desc());
                } else {
                    model.setItm_name(list.get(i).getPrd_nameArabic());
                    model.setPrd_long_Desc(list.get(i).getPrd_nameArabicdesc());
                }
                model.setPrdCode(list.get(i).getPrdCode());
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                if (list.get(i).getIsVatEnabled().equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                } else {
                    model.setVatPercent("0.00");
                }
                model.setSortOrder(list.get(i).getSortOrder());
                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
//
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }
                if (PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0) {
                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));
                        try {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedLowerUom()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));

                        }

                    }
                } else {
                    model.setIsPriceChange("N");
//                    if (list.get(i).getPiecePrice().equals("")) {
//                        model.setPiecePrice("0");
//                    } else {
//                        model.setPiecePrice(list.get(i).getPiecePrice());
//
//                    }
//
//                    if (list.get(i).getCasePrice().equals("")) {
//                        model.setPiecePrice("0");
//                    } else {
//                        model.setCasePrice(list.get(i).getCasePrice());
//
//                    }
                    if ("".equals(list.get(i).getPiecePrice())) {
                        model.setPiecePrice("0");
                    } else {
                        model.setPiecePrice(list.get(i).getPiecePrice());
                    }

                    if ("".equals(list.get(i).getCasePrice())) {
                        model.setCasePrice("0");
                    } else {
                        model.setCasePrice(list.get(i).getCasePrice());
                    }
//                    model.setCasePrice(list.get(i).getCasePrice());
//                    model.setPiecePrice(list.get(i).getPiecePrice());
                }

                model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
//                model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());

                model.sethUomName(list.get(i).getH_uom_name());
//                model.setlUomName(list.get(i).getL_uom_name());
//                model.setLowerUpc(list.get(i).getLowerUpc());
                model.setHigherUpc(list.get(i).getHigherUpc());
                if (list.get(i).getH_uom_name().equals(list.get(i).getL_uom_name())) {
                    model.setSelectedLowerUom("0");
                    model.setLowerUpc("0");
                    model.setPiecePrice("0");
                    model.setlUomName("0");
                } else {
                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getLowerUpc());
                }
                model.setIs_promotion(list.get(i).getIs_promotion());
                model.setIndex(i);
                model.setItmImage(list.get(i).getItmImage());
                model.setWeighingItem(list.get(i).getWeighingItem());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                collection_details.add(model);
            }
//            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
//            list.clear();
//            list = NewCollectionDetailTableAdapter.getNewCollectionDetails(String.valueOf(headId), customer_id);
//            draftSize = list.size();
//            for (int i = 0; i < list.size(); i++) {
//                for (int j = 0; j < collection_details.size(); j++) {
//                    if (list.get(i).getCld_itm_id().equals(collection_details.get(i).getCld_itm_id())) {
//                        collection_details.get(i).setCaseQty(list.get(i).getCaseQty());
//                        collection_details.get(i).setPieceQty(list.get(i).getPieceQty());
//                    }
//
//                }
//            }
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
            //   setCategorySpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private Boolean checkIdExits(String id) {
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getCld_itm_id().equals(id)) {
                return true;
            }
        }
        return false;
//        for (int i = 0; i < collection_details.size(); i++) {
//            if (collection_details.get(i).getCld_itm_id().equals(id)) {
//                return true;
//            }
//        }
//        return false;
    }
    private void getCustomerDataAddNew(String catId, String subCatId, String prdName, int count, String type,int mustSellFlag,int isPromotion,int isFrequentlyBought) {
        try {
            String priceChangeStatus = "";
            String query = "";
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount = 0;
            }
//            if (subCatId.equals("")) {
//                subCatId = "0";
//            }
//            if (catId.equals("")) {
//                catId = "0";
//            }
//            if(mustSellFlag==1){
//                query = "b.IsMustSellItem='Y' and c.cus_id in (" + customer_id + ")";
//            }
//            else {
//                query = "c.cus_id in (" + customer_id + ")";
//            }
//            if (!prdName.equals("")) {
//                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//            }
//            if (!catId.equals("0")) {
//                query = query + " and a.prd_cat_id = " + catId;
//            }
//            if (Integer.parseInt(subCatId) > 0) {
//                query = query + " and a.prd_sct_id = " + subCatId;
//            }

            if (subCatId.equals("")) subCatId = "0";
            if (catId.equals("")) catId = "0";

// Base customer filter
            query = "c.cus_id in (" + customer_id + ")";

// MustSell filter
            if (mustSellFlag == 1) {
                query += " AND b.IsMustSellItem = 'Y'";
            }

// Promotion filter
            if (isPromotion == 1) {
                // because Ispromotion is '0' or product id in the SQL
                query += " AND Ispromotion <> '0'";
            }

// Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query += " AND IsFrequentlyBought = '1'";
            }

// Product name search
            if (!prdName.equals("")) {
                query += " AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }

// Category and Subcategory
            if (!catId.equals("0")) {
                query += " AND a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query += " AND a.prd_sct_id = " + subCatId;
            }

            //item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinner(count, query, customer_id);
            item_list = RouteItemsTableAdapter.getAllItemNewOrder1(count, query, customer_id, payment_type);

//            RouteDataResult result = RouteItemsTableAdapter.getAllItemNewOrder1(count, query, customer_id, payment_type);
//            item_list.addAll(result.routeItems);
            tvItemCount.setText(String.valueOf(RouteItemsTableAdapter.getAllItemNewOrderCount(count, query, customer_id, payment_type)));
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                // }
                if (item_list.get(i).getIsVat().equals("Y")) {
                    if (isPage.equals("freeSample")) {
                        model.setVatPercent("0.00");
                    } else {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    }
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                model.setSortOrder(0);
                priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }
                if (PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0) {
                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                        try {


                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                }

                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                // model.setSelectedLowerUom(item_list.get(i).getL_uom_id());

                model.sethUomName(item_list.get(i).getH_uom_name());
                //model.setlUomName(item_list.get(i).getL_uom_name());

                // model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());

                if (model.getPiecePrice() == null) {
                    model.setPiecePrice("0.00");
                }
                if(item_list.get(i).getL_uom_name() != null) {
                    if (item_list.get(i).getH_uom_name().equals(item_list.get(i).getL_uom_name())) {
                        model.setSelectedLowerUom("0");
                        model.setLowerUpc("0");
                        model.setPiecePrice("0");
                        model.setlUomName("0");
                    } else {
                        model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                        model.setLowerUpc(item_list.get(i).getL_uom_upc());
                        model.setlUomName(item_list.get(i).getL_uom_name());
                    }
                }

                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setWeighingItem(item_list.get(i).getWeighingItem());
                model.setHigherSpclPriceId(item_list.get(i).getH_prh_id());
                model.setLowerSpclPriceId(item_list.get(i).getL_prh_id());
                model.setRcs_EnableFrequentlyBoughtItems(item_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                model.setBaseUom(item_list.get(i).getBaseUom());
                model.setStockQty(item_list.get(i).getStockQty());
                model.setIndex(i);
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                collection_details.add(model);
            }
            collection_ItemsAdapter.notifyDataSetChanged();

            priceCalculation();
            if (progressBarNew.isShowing()) {
                progressBarNew.dismiss();
            }
            if (collection_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }

        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void getCustomerDataOOS(String catId, String subCatId, String prdName, int count, String type,int mustSellFlag,int isPromotion,int isFrequentlyBought) {
        try {
            String priceChangeStatus = "";
            String query = "";
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount = 0;
            }
//            if (subCatId.equals("")) {
//                subCatId = "0";
//            }
//            if (catId.equals("")) {
//                catId = "0";
//            }
//            if(mustSellFlag==1){
//                query = "b.IsMustSellItem='Y' and c.cus_id in (" + customer_id + ")";
//            }
//            else {
//                query = "c.cus_id in (" + customer_id + ")";
//            }
//            if (!prdName.equals("")) {
//                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//            }
//            if (!catId.equals("0")) {
//                query = query + " and a.prd_cat_id = " + catId;
//            }
//            if (Integer.parseInt(subCatId) > 0) {
//                query = query + " and a.prd_sct_id = " + subCatId;
//            }

            if (subCatId.equals("")) subCatId = "0";
            if (catId.equals("")) catId = "0";

// Base customer filter
            query = "c.cus_id in (" + customer_id + ")";

// MustSell filter
            if (mustSellFlag == 1) {
                query += " AND b.IsMustSellItem = 'Y'";
            }

// Promotion filter
            if (isPromotion == 1) {
                // because Ispromotion is '0' or product id in the SQL
                query += " AND Ispromotion <> '0'";
            }

// Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query += " AND IsFrequentlyBought = '1'";
            }

// Product name search
            if (!prdName.equals("")) {
                query += " AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }

// Category and Subcategory
            if (!catId.equals("0")) {
                query += " AND a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query += " AND a.prd_sct_id = " + subCatId;
            }

            //item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinner(count, query, customer_id);
            item_list = RouteItemsTableAdapter.getAllItemNewOrderOOS(count, query, customer_id, payment_type);

//            RouteDataResult result = RouteItemsTableAdapter.getAllItemNewOrder1(count, query, customer_id, payment_type);
//            item_list.addAll(result.routeItems);
            tvItemCount.setText(String.valueOf(RouteItemsTableAdapter.getAllItemNewOrderCountOOS(count, query, customer_id, payment_type)));
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                // }
                if (item_list.get(i).getIsVat().equals("Y")) {
                    if (isPage.equals("freeSample")) {
                        model.setVatPercent("0.00");
                    } else {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    }
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                model.setOos_item(item_list.get(i).getOos_item());
                model.setSortOrder(0);
                priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }
                if (PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0) {
                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                        try {


                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                }

                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                // model.setSelectedLowerUom(item_list.get(i).getL_uom_id());

                model.sethUomName(item_list.get(i).getH_uom_name());
                //model.setlUomName(item_list.get(i).getL_uom_name());

                // model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());

                if (model.getPiecePrice() == null) {
                    model.setPiecePrice("0.00");
                }
                if (item_list.get(i).getH_uom_name().equals(item_list.get(i).getL_uom_name())) {
                    model.setSelectedLowerUom("0");
                    model.setLowerUpc("0");
                    model.setPiecePrice("0");
                    model.setlUomName("0");
                } else {
                    model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    model.setLowerUpc(item_list.get(i).getL_uom_upc());
                    model.setlUomName(item_list.get(i).getL_uom_name());
                }

                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setWeighingItem(item_list.get(i).getWeighingItem());
                model.setRcs_EnableFrequentlyBoughtItems(item_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                model.setIndex(i);
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                collection_details.add(model);
            }
            collection_ItemsAdapter.notifyDataSetChanged();

            priceCalculation();
            if (progressBarNew.isShowing()) {
                progressBarNew.dismiss();
            }
            if (collection_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }

        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void getCustomerDataAddNewMustell(String catId, String subCatId, String prdName, int count, String type) {
        try {
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount=0;
            }
            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            String query = "c.cus_id in (" + customer_id + ")";
            if (!prdName.equals("")) {
                query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = " + subCatId;
            }

            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinner_must_sell(count, query, customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                // }
                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                model.setSortOrder(0);
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                {
                    model.setPriceChangeStatus("");
                }
                else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                        model.setIsPriceChange("Y");
                    }
                    else {
                        model.setIsPriceChange("N");
                    }
                    if(priceChangeStatus.equals("R")){
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                    }
                    else {
                        model.setUomList(PriceChangeTempOrderTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                    }
                }
                else {
                    model.setIsPriceChange("N");
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                }


                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                if (item_list.get(i).getPiecePrice().equals("")) {
                    model.setPiecePrice("0");
                } else {
                    model.setPiecePrice(item_list.get(i).getPiecePrice());

                }

                if (item_list.get(i).getCasePrice().equals("")) {
                    model.setPiecePrice("0");
                } else {
                    model.setCasePrice(item_list.get(i).getCasePrice());

                }
//                model.setCasePrice(item_list.get(i).getCasePrice());
//                model.setPiecePrice(item_list.get(i).getPiecePrice());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setIndex(i);
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                collection_details.add(model);
            }

            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (collection_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            collection_ItemsAdapter.updateList(collection_details);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getRecentOrdersFilter(String catId, String subCatId, String prdName, int count, String type,int isMustSell, int isPromotion, int isFrequentlyBought){
        try {
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "",query1="",query2="",query3="";

            if (subCatId.equals("")) subCatId = "0";
            if (catId.equals("")) catId = "0";

            // ✅ Must Sell filter
        if ("PV".equals(typee)) {
            if (isMustSell == 1) {
                query1 += " AND (UPPER(IFNULL(cm.IsMustSellItem,'N'))='Y' OR IFNULL(cm.IsMustSellItem,'0')='1') ";
                query2 += " AND (UPPER(IFNULL(b.IsMustSellItem,'N'))='Y' OR IFNULL(b.IsMustSellItem,'0')='1') ";
                query3 += " "; // no IsMustSellItem column in ot
            }
        }else {
            if (isMustSell == 1) {
                query1 += " AND (UPPER(IFNULL(md.IsMustSellItem,'N'))='Y' OR IFNULL(md.IsMustSellItem,'0')='1') ";
                query2 += " AND (UPPER(IFNULL(b.IsMustSellItem,'N'))='Y' OR IFNULL(b.IsMustSellItem,'0')='1') ";
                query3 += " "; // no IsMustSellItem column in ot
            }
        }

            // ✅ Promotion filter (fix: check numeric '0' or null)
            if (isPromotion == 1) {
                query1 += " AND IFNULL(Ispromotion,'0') <> '0' ";
                query2 += " AND IFNULL(Ispromotion,'0') <> '0' ";
                query3 += " AND IFNULL(Ispromotion,'0') <> '0' ";
            }

            // ✅ Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query1 += " AND IFNULL(IsFrequentlyBought,'0') = '1' ";
                query2 += " AND IFNULL(IsFrequentlyBought,'0') = '1' ";
                query3 += " AND IFNULL(IsFrequentlyBought,'0') = '1' ";
            }

            if (!prdName.equals("")) {
                query += " AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%') ";
            }

            if (!catId.equals("0")) {
                query += " AND a.prd_cat_id = " + catId;
            }

            if (Integer.parseInt(subCatId) > 0) {
                query += " AND a.prd_sct_id = " + subCatId;
            }


        if ("PV".equals(typee)) {
                recent_list = RecentOrdersTableAdapter.getRecentOrderItemsNew(ordNumber, count, query, customer_id,payment_type, query3, query2, query1);
                tvItemCount.setText(String.valueOf(RecentOrdersTableAdapter.getRecentOrderItemsNewCount(ordNumber, count, query, customer_id,payment_type, query3, query2, query1)));

                for (int i = 0; i < recent_list.size(); i++) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(recent_list.get(i).getItm_name());
                        model.setPrd_long_Desc(recent_list.get(i).getPrd_item_long_desc());
                    } else {
                        model.setItm_name(recent_list.get(i).getPrdArabicName());
                        model.setPrd_long_Desc(recent_list.get(i).getItm_DescArabic());
                    }
                    model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                    model.setPrdCode(recent_list.get(i).getPrdcode());
                    model.setCaseQty(recent_list.get(i).getCaseQty());
                    model.setPieceQty(recent_list.get(i).getPieceQty());
                    model.setIsVatEnabled(recent_list.get(i).getIsVatEnabled());
                    if (recent_list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(i).getCld_itm_id()));
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setSortOrder(recent_list.get(i).getSortOrder());
                    model.setCatId(recent_list.get(i).getCatID());
                    model.setSubCatID(recent_list.get(i).getSubCatId());
                    String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(recent_list.get(i).getCld_itm_id());
                    if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                    {
                        model.setPriceChangeStatus("");
                    }
                    else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }
                    if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(recent_list.get(i).getCld_itm_id()) > 0){
                        if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                            model.setIsPriceChange("Y");
                        }
                        else {
                            model.setIsPriceChange("N");
                        }
                        if(priceChangeStatus.equals("R")){
                            model.setCasePrice(recent_list.get(i).getCasePrice());
                            model.setPiecePrice(recent_list.get(i).getPiecePrice());
                        }
                        else {
                            model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(recent_list.get(i).getCld_itm_id(),recent_list.get(i).gethUomId()));
                            try
                            {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(recent_list.get(i).getCld_itm_id(),recent_list.get(i).getlUomId()));
                            }
                            catch (Exception ex)
                            {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(recent_list.get(i).getCld_itm_id(),recent_list.get(i).gethUomId()));

                            }
                        }
                    }
                    else {
                        model.setIsPriceChange("N");
                        model.setCasePrice(recent_list.get(i).getCasePrice());
                        model.setPiecePrice(recent_list.get(i).getPiecePrice());
                    }

                    model.setSelectedHigherUom(recent_list.get(i).gethUomId());
//                    model.setSelectedLowerUom(recent_list.get(i).getlUomId());
                    model.sethUomName(recent_list.get(i).getH_uom_name());
//                    model.setlUomName(recent_list.get(i).getL_uom_name());
//                    model.setLowerUpc(recent_list.get(i).getL_uom_upc());
                    model.setHigherUpc(recent_list.get(i).getH_uom_upc());
                    if(recent_list.get(i).getH_uom_name().equals(recent_list.get(i).getL_uom_name())){
                        model.setSelectedLowerUom("0");
                        model.setLowerUpc("0");
                        model.setPiecePrice("0");
                        model.setlUomName("0");
                    }
                    else {
                        model.setSelectedLowerUom(recent_list.get(i).getlUomId());
                        model.setlUomName(recent_list.get(i).getL_uom_name());
                        model.setLowerUpc(recent_list.get(i).getL_uom_upc());
                    }

                    model.setIndex(i);
                    model.setItmImage(recent_list.get(i).getPrd_Image());
                    model.setIs_mus_sell_item(recent_list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(recent_list.get(i).getIs_promotion());
                    model.setWeighingItem(recent_list.get(i).getWeighingItem());
                    model.setRcs_EnableFrequentlyBoughtItems(recent_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                    if (recent_list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    collection_details.add(model);
                }
            }
        else {
                ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
                //list = NewCollectionDetailTableAdapter.getNewCollectionDetailsFilter(headIdRecent, count, query, customer_id);
                list = NewCollectionDetailTableAdapter.getNewRecentOrderData(headIdRecent, count, query, customer_id, payment_type, query3, query2, query1);
                tvItemCount.setText(String.valueOf(NewCollectionDetailTableAdapter.getNewRecentOrderDataCount(headIdRecent, count, query, customer_id, payment_type, query3, query2, query1)));
                for (int i = 0; i < list.size(); i++) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                        model.setPrd_long_Desc(list.get(i).getPrd_long_Desc());
                    } else {
                        model.setItm_name(list.get(i).getPrd_nameArabic());
                        model.setPrd_long_Desc(list.get(i).getPrd_nameArabicdesc());
                    }
                    model.setPrdCode(list.get(i).getPrdCode());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setSortOrder(list.get(i).getSortOrder());
                    model.setCatId(list.get(i).getCatId());
                    model.setSubCatID(list.get(i).getSubCatID());
//
                    String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                    {
                        model.setPriceChangeStatus("");
                    }
                    else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }
                    if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0){
                        if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                            model.setIsPriceChange("Y");
                        }
                        else {
                            model.setIsPriceChange("N");
                        }
                        if(priceChangeStatus.equals("R")){
                            model.setCasePrice(list.get(i).getCasePrice());
                            model.setPiecePrice(list.get(i).getPiecePrice());
                        }
                        else {
                            model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getSelectedHigherUom()));
                            try
                            {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getSelectedLowerUom()));
                            }
                            catch (Exception ex)
                            {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getSelectedHigherUom()));

                            }

                        }
                    }
                    else {
                        model.setIsPriceChange("N");
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                    }

                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
//                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());

                    model.sethUomName(list.get(i).getH_uom_name());
//                    model.setlUomName(list.get(i).getL_uom_name());
//                    model.setLowerUpc(list.get(i).getLowerUpc());
                    model.setHigherUpc(list.get(i).getHigherUpc());
                    if(list.get(i).getH_uom_name().equals(list.get(i).getL_uom_name())){
                        model.setSelectedLowerUom("0");
                        model.setLowerUpc("0");
                        model.setPiecePrice("0");
                        model.setlUomName("0");
                    }
                    else {
                        model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                        model.setlUomName(list.get(i).getL_uom_name());
                        model.setLowerUpc(list.get(i).getLowerUpc());
                    }
                    model.setIs_promotion(list.get(i).getIs_promotion());
                    model.setIndex(i);
                    model.setItmImage(list.get(i).getItmImage());
                    model.setWeighingItem(list.get(i).getWeighingItem());
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    collection_details.add(model);
                }
            }
            collection_ItemsAdapter.updateList(collection_details);
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void getRecentOrdersFilter_must_sell(String catId, String subCatId, String prdName, int count, String type) {
        try {


            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            if (!prdName.equals("")) {
                query = query + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {

                query = query + " and a.prd_sct_id = " + subCatId;

            }
            if ("PV".equals(typee)) {
                recent_list = RecentOrdersTableAdapter.getRecentOrderItemsFilter_must_sell(ordNumber, count, query, customer_id);
                for (int i = 0; i < recent_list.size(); i++) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(recent_list.get(i).getItm_name());
                        model.setPrd_long_Desc(recent_list.get(i).getPrd_item_long_desc());
                    } else {
                        model.setItm_name(recent_list.get(i).getPrdArabicName());
                        model.setPrd_long_Desc(recent_list.get(i).getItm_DescArabic());
                    }
                    model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                    model.setPrdCode(recent_list.get(i).getPrdcode());
                    model.setCaseQty(recent_list.get(i).getCaseQty());
                    model.setPieceQty(recent_list.get(i).getPieceQty());
                    model.setIsVatEnabled(recent_list.get(i).getIsVatEnabled());
                    if (recent_list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(i).getCld_itm_id()));
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setSortOrder(recent_list.get(i).getSortOrder());
                    model.setCatId(recent_list.get(i).getCatID());
                    model.setSubCatID(recent_list.get(i).getSubCatId());
                    String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                    if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                    {
                        model.setPriceChangeStatus("");
                    }
                    else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }

                    if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                        if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                            model.setIsPriceChange("Y");
                        }
                        else {
                            model.setIsPriceChange("N");
                        }
                        if(priceChangeStatus.equals("R")){
                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                        }
                        else {
                            model.setUomList(PriceChangeTempOrderTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                        }
                    }
                    else {
                        model.setIsPriceChange("N");
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                    }

                    model.setSelectedHigherUom(recent_list.get(i).gethUomId());
                    model.setSelectedLowerUom(recent_list.get(i).getlUomId());
                    model.setCasePrice(recent_list.get(i).getCasePrice());
                    if(recent_list.get(i).getCasePrice().equals("")) {
                        model.setCasePrice("0");
                    }else{
                        model.setCasePrice(recent_list.get(i).getCasePrice());

                    }
                    if(recent_list.get(i).getPiecePrice().equals("")) {
                        model.setPiecePrice("0");
                    }else{
                        model.setPiecePrice(recent_list.get(i).getPiecePrice());

                    }
                    model.setLowerUpc(recent_list.get(i).getL_uom_upc());
                    model.setHigherUpc(recent_list.get(i).getH_uom_upc());
                    model.setIndex(i);
                    model.setItmImage(recent_list.get(i).getPrd_Image());
                    model.setIs_mus_sell_item(recent_list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(recent_list.get(i).getIs_promotion());
                    if (recent_list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    collection_details.add(model);
                }
            } else {
                ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();

                list = NewCollectionDetailTableAdapter.getNewCollectionDetailsFilter_Must_sell(headIdRecent, count, query, customer_id);
                for (int i = 0; i < list.size(); i++) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                        model.setPrd_long_Desc(list.get(i).getPrd_long_Desc());
                    } else {
                        model.setItm_name(list.get(i).getPrd_nameArabic());
                        model.setPrd_long_Desc(list.get(i).getPrd_nameArabicdesc());
                    }
                    model.setPrdCode(list.get(i).getPrdCode());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setSortOrder(list.get(i).getSortOrder());
                    model.setCatId(list.get(i).getCatId());
                    model.setSubCatID(list.get(i).getSubCatID());
                    String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                    if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                    {
                        model.setPriceChangeStatus("");
                    }
                    else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }

                    if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                        if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                            model.setIsPriceChange("Y");
                        }
                        else {
                            model.setIsPriceChange("N");
                        }
                        if(priceChangeStatus.equals("R")){
                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                        }
                        else {
                            model.setUomList(PriceChangeTempOrderTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                        }
                    }
                    else {
                        model.setIsPriceChange("N");
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                    }

                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                    if(list.get(i).getCasePrice().equals("")) {
                        model.setCasePrice("0");
                    }else{
                        model.setCasePrice(list.get(i).getCasePrice());

                    }
                    if(list.get(i).getPiecePrice().equals("")) {
                        model.setPiecePrice("0");
                    }else{
                        model.setPiecePrice(list.get(i).getPiecePrice());

                    }
//                    model.setCasePrice(list.get(i).getCasePrice());
//                    model.setPiecePrice(list.get(i).getPiecePrice());
                    model.setLowerUpc(list.get(i).getLowerUpc());
                    model.setHigherUpc(list.get(i).getHigherUpc());
                    model.setIndex(i);
                    model.setItmImage(list.get(i).getItmImage());
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    collection_details.add(model);
                }
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.updateList(collection_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void getCustomerItemsSuggestedFilter(String catId, String subCatId, String prdName, int count, String type,int isMustSell, int isPromotion,
                                                 int isFrequentlyBought) {

        try {
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "",query1="",query2="";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
//            if(isMustSell==1){
//                query1=" and cm.IsMustSellItem='Y' ";
//                query2=" and  b.IsMustSellItem='Y' ";
//            }
//            if (!prdName.equals("")) {
//                query = query + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
//            }
//            if (!catId.equals("0")) {
//                query = query + " and a.prd_cat_id = " + catId;
//            }
//            if (Integer.parseInt(subCatId) > 0) {
//                query = query + " and a.prd_sct_id = " + subCatId;
//            }

// Must Sell
            if (isMustSell == 1) {
                query1 += " AND IFNULL(cm.IsMustSellItem, 'N') = 'Y' ";
                query2 += " AND IFNULL(b.IsMustSellItem, 'N') = 'Y' ";
            }

// Promotion
            if (isPromotion == 1) {
                query1 += " AND IFNULL(promotion, '0') != '0' ";
                query2 += " AND IFNULL(promotion, '0') != '0' ";
            }

// Frequently Bought
            if (isFrequentlyBought == 1) {
                query1 += " AND a.prd_id IN (SELECT prd_ID FROM tb_Frequently_Bought_Items_Order WHERE cus_ID = " + customer_id + ") ";
                query2 += " AND a.prd_id IN (SELECT prd_ID FROM tb_Frequently_Bought_Items_Order WHERE cus_ID = " + customer_id + ") ";
            }

// Product name
            if (!prdName.equals("")) {
                query += " AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%') ";
            }

// Category filter
            if (!catId.equals("0")) {
                query += " AND a.prd_cat_id = " + catId;
            }

// Sub-category filter
            if (Integer.parseInt(subCatId) > 0) {
                query += " AND a.prd_sct_id = " + subCatId;
            }
            //item_list = SuggestedOrderReqTableAdapter.getSuggestedOrderItems(count, query, customer_id);
            item_list = SuggestedOrderReqTableAdapter.getSuggestedOrderItemsNew(count, query, customer_id,payment_type,query1,query2);
            tvItemCount.setText(String.valueOf(SuggestedOrderReqTableAdapter.getSuggestedOrderItemsNewCount(count, query, customer_id,payment_type,query1,query2)));

            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_nameArabicdesc());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                //}
                if (item_list.get(i).getVatPerc().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                {
                    model.setPriceChangeStatus("");
                }
                else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                        model.setIsPriceChange("Y");
                    }
                    else {
                        model.setIsPriceChange("N");
                    }
                    if(priceChangeStatus.equals("R")){
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    }
                    else {
                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                        try {


                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
                        }
                        catch (Exception ex)
                        {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));

                        }
                    }
                }
                else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                }

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                if(item_list.get(i).getH_uom_name().equals(item_list.get(i).getL_uom_name())){
                    model.setSelectedLowerUom("0");
                    model.setLowerUpc("0");
                    model.setPiecePrice("0");
                    model.setlUomName("0");
                }
                else {
                    model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    model.setLowerUpc(item_list.get(i).getL_uom_upc());
                    model.setlUomName(item_list.get(i).getL_uom_name());
                }
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                //model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSortOrder(item_list.get(i).getSortorder());
               // model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.sethUomName(item_list.get(i).getH_uom_name());
               // model.setlUomName(item_list.get(i).getL_uom_name());
                model.setIndex(i);
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setWeighingItem(item_list.get(i).getWeighingItem());
                model.setRcs_EnableFrequentlyBoughtItems(item_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                collection_details.add(model);

            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            collection_ItemsAdapter.updateList(collection_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getCustomerItemsSuggestedFilter_fore_cast(String catId, String subCatId, String prdName, int count, String type) {

        try {
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            if (!prdName.equals("")) {
                query = query + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = " + subCatId;
            }

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            item_list = SuggestedOrderReqTableAdapter.getSuggestedOrderItems_fore_cast(count, query, customer_id,payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_nameArabicdesc());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                //}
                if (item_list.get(i).getVatPerc().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                {
                    model.setPriceChangeStatus("");
                }
                else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                        model.setIsPriceChange("Y");
                    }
                    else {
                        model.setIsPriceChange("N");
                    }
                    if(priceChangeStatus.equals("R")){
//                        model.setCasePrice(item_list.get(i).getCasePrice());
//                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                        if(item_list.get(i).getCasePrice().equals("")) {
                            model.setCasePrice("0");
                        }else{
                            model.setCasePrice(item_list.get(i).getCasePrice());

                        }
                        if(item_list.get(i).getPiecePrice().equals("")) {
                            model.setPiecePrice("0");
                        }else{
                            model.setPiecePrice(item_list.get(i).getPiecePrice());

                        }
                    }
                    else {
                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                        try {


                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
                        }
                        catch (Exception ex)
                        {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));

                        }
                    }
                }
                else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                }

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSortOrder(item_list.get(i).getSortorder());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setIndex(i);
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                collection_details.add(model);

            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            collection_ItemsAdapter.updateList(collection_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getCustomerItemsSuggestedFilter_Must_sell(String catId, String subCatId, String prdName, int count, String type) {

        try {
            if (type.equals("normal")) {
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            if (!prdName.equals("")) {
                query = query + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = " + subCatId;
            }

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            item_list = SuggestedOrderReqTableAdapter.getSuggestedOrderItems_must_sell(count, query, customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_nameArabicdesc());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                //}
                if (item_list.get(i).getVatPerc().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                {
                    model.setPriceChangeStatus("");
                }
                else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                        model.setIsPriceChange("Y");
                    }
                    else {
                        model.setIsPriceChange("N");
                    }
                    if(priceChangeStatus.equals("R")){
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                    }
                    else {
                        model.setUomList(PriceChangeTempOrderTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                    }
                }
                else {
                    model.setIsPriceChange("N");
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                }

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSortOrder(item_list.get(i).getSortorder());
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setIndex(i);
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                collection_details.add(model);

            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            collection_ItemsAdapter.updateList(collection_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getEditOrderRequestData(int count,String type,String catId,String subCatId,String prdName,int isMustSell, int isPromotion, int isFrequentlyBought){
        try {
            if(type.equals("normal")){
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "",query2="",query3="";

            if(subCatId.equals("")){
                subCatId = "0";
            }
            if(catId.equals("")){
                catId = "0";
            }
//            if(isMustSell==1){
//                query2 = " and ot.IsMustSellItem='Y' ";
//                query3 = " and b.IsMustSellItem='Y' ";
//            }
//            if(!prdName.equals("")){
//                query = query + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
//            }
//            if (!catId.equals("0")) {
//                query = query + " and a.prd_cat_id = " + catId;
//            }
//            if (Integer.parseInt(subCatId) > 0) {
//
//                query = query + " and a.prd_sct_id = " + subCatId;
//
//            }
            // ✅ MustSell filter
            if (isMustSell == 1) {
                query2 += " AND ot.IsMustSellItem='Y' ";
                query3 += " AND b.IsMustSellItem='Y' ";
            }

            // ✅ Promotion filter
            if (isPromotion == 1) {
                query2 += " AND ifnull(promotion,'0') != '0' ";
                query3 += " AND ifnull(promotion,'0') != '0' ";
            }

            // ✅ Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query2 += " AND ot.IsFrequentlyBought='1' ";
                query3 += " AND b.IsFrequentlyBought='1' ";
            }

            // ✅ Product Name filter
            if (!prdName.equals("")) {
                query += " AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }

            // ✅ Category filter
            if (!catId.equals("0")) {
                query += " AND a.prd_cat_id = " + catId;
            }

            // ✅ Sub-category filter
            if (Integer.parseInt(subCatId) > 0) {
                query += " AND a.prd_sct_id = " + subCatId;
            }

            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            // list = SalesOrderDetailTableAdapter.getNewOrderRequestData(String.valueOf(transaction_id),customer_id,count,query);
            list = SalesOrderDetailTableAdapter.getOrderRequestEditData(String.valueOf(transaction_id),customer_id,count,query,payment_type,query2,query3);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if(languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                }else {
                    model.setItm_name(list.get(i).getPrdNameArabic());
                }
                model.setPrdCode(list.get(i).getPrdCode());
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                model.setCatId(list.get(i).getCatId());
                if(list.get(i).getIsVatEnabled().equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                model.setSortOrder(Integer.parseInt("0"));
                model.setSubCatID(list.get(i).getSubCatId());
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                {
                    model.setPriceChangeStatus("");
                }
                else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0){
                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                        model.setIsPriceChange("Y");
                    }
                    else {
                        model.setIsPriceChange("N");
                    }
                    if(priceChangeStatus.equals("R")){
                        model.setCasePrice(list.get(i).getH_uom_price());
                        model.setPiecePrice(list.get(i).getL_uom_price());
                    }
                    else {
                        model.setCasePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id()));
                        try
                        {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id()));
                        }
                        catch (Exception ex)
                        {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id()));

                        }
                    }
                }
                else {
                    model.setIsPriceChange("N");
                    if ("".equals(list.get(i).getH_uom_price()))
                    {
                        model.setCasePrice("0");

                    }else{
                        model.setCasePrice(list.get(i).getH_uom_price());
                    }
                    if ("".equals(list.get(i).getL_uom_price()))
                    {
                        model.setPiecePrice("0");

                    }else{
                        model.setPiecePrice(list.get(i).getL_uom_price());
                    }
//                    model.setCasePrice(list.get(i).getH_uom_price());
//                    model.setPiecePrice(list.get(i).getL_uom_price());
                }

                model.setSelectedHigherUom(list.get(i).getH_uom_id());
//                model.setSelectedLowerUom(list.get(i).getL_uom_id());

               // model.setLowerUpc(list.get(i).getH_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                model.sethUomName(list.get(i).getH_uom_name());
//                model.setlUomName(list.get(i).getL_uom_name());
                if(list.get(i).getH_uom_name().equals(list.get(i).getL_uom_name())){
                    model.setSelectedLowerUom("0");
                    model.setLowerUpc("0");
                    model.setPiecePrice("0");
                    model.setlUomName("0");
                }
                else {
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                }
                model.setItmImage(list.get(i).getPrdImage());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(list.get(i).getIs_promotion());
                model.setWeighingItem(list.get(i).getWeighingItem());
                model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                model.setIndex(i);
                if(list.get(i).getIs_mus_sell_item().equals("Y"))
                {
                    mustsellitemcount=mustsellitemcount+1;
                }
                collection_details.add(model);

            }

            SalesOrderDetailTableAdapter.deletetrxndetail();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();

            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getEditOrderRequestData_Must_sell(int count,String type,String catId,String subCatId,String prdName){
        try {
            if(type.equals("normal")){
                collection_details.clear();
                mustsellitemcount=0;
            }
            String query = "";

            if(subCatId.equals("")){
                subCatId = "0";
            }
            if(catId.equals("")){
                catId = "0";
            }
            if(!prdName.equals("")){
                query = query + " and (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {

                query = query + " and a.prd_sct_id = " + subCatId;

            }

            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = SalesOrderDetailTableAdapter.getNewOrderRequestData_Must_sell(String.valueOf(transaction_id),customer_id,count,query);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if(languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                }else {
                    model.setItm_name(list.get(i).getPrdNameArabic());
                }
                model.setPrdCode(list.get(i).getPrdCode());
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                model.setCatId(list.get(i).getCatId());
                if(list.get(i).getIsVatEnabled().equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                model.setSortOrder(Integer.parseInt("0"));
                model.setSubCatID(list.get(i).getSubCatId());
                String priceChangeStatus = PriceChangeApprovalOrderStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                {
                    model.setPriceChangeStatus("");
                }
                else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0){
                    if(priceChangeStatus.equals("R") || priceChangeStatus.equals("A")){
                        model.setIsPriceChange("Y");
                    }
                    else {
                        model.setIsPriceChange("N");
                    }
                    if(priceChangeStatus.equals("R")){
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                    }
                    else {
                        model.setUomList(PriceChangeTempOrderTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                    }
                }
                else {
                    model.setIsPriceChange("N");
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), customer_id, payment_type));
                }

                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                if(list.get(i).getH_uom_price().equals(""))
                {
                    model.setCasePrice("0");

                }else{
                    model.setCasePrice(list.get(i).getH_uom_price());
                }
                if(list.get(i).getL_uom_price().equals(""))
                {
                    model.setPiecePrice("0");

                }else{
                    model.setPiecePrice(list.get(i).getH_uom_price());
                }
//                model.setCasePrice(list.get(i).getH_uom_price());
//                model.setPiecePrice(list.get(i).getL_uom_price());
                model.setLowerUpc(list.get(i).getH_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                model.setItmImage(list.get(i).getPrdImage());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(list.get(i).getIs_promotion());
                model.setIndex(i);
                if(list.get(i).getIs_mus_sell_item().equals("Y"))
                {
                    mustsellitemcount=mustsellitemcount+1;
                }
                collection_details.add(model);

            }

            SalesOrderDetailTableAdapter.deletetrxndetail();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            String casePrice = "0.00", piecePrice = "0.00";
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (PriceChangeTempOrderTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        ArrayList<SpinnerDataModelUOM> uomList1 = PriceChangeTempOrderTableAdapter.getNewPriceList(list.get(i).getCld_itm_id());
//                        casePrice =PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id());
//                        piecePrice =PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id());
                        if (uomList1.size() >= 2) {
                            casePrice = uomList1.get(0).getPrice();
                            piecePrice = uomList1.get(1).getPrice();
                        } else {
                            casePrice = uomList1.get(0).getPrice();
                        }
                    } else {
                        if (list.size() >= 2) {
                            casePrice = list.get(i).getH_uom_price();
                            piecePrice = list.get(i).getL_uom_price();
                        } else {
                            casePrice = list.get(i).getH_uom_price();
                            piecePrice = list.get(i).getL_uom_price();

                        }
                    }
                    double lineTotal = 0.00;
                    try {
                        //lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
                        //        (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()));
//                     lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
//                            (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()))) + "");
                        lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(casePrice)) +
                                (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(piecePrice))) + "");

                    } catch (Exception ex) {

                    }
                    subTotal = subTotal + lineTotal;
                    if (isPage.equals("freeSample"))
                        subTotal = 0;

                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = 0.00;
                        try {
                            // vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                            vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal));

                            if (isPage.equals("freeSample"))
                                vat = 0;

                        } catch (Exception ex) {

                        }
                        vatPercent = vatPercent + vat;
                    }
                }
            }
//        else {
//            for (int i = 0; i < collection_details.size(); i++) {
//                double lineTotal = 0.00;
//                try {
//
//
//                    //lineTotal = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
//                    //        (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));
//
//                     lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
//                            (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
//                                    (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()))));
//
//                } catch (Exception ex) {
//
//                }
//                //double lineTotal = 0.00;
//
//                subTotal = subTotal + lineTotal;
//                if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
//                    double vat = 0.00;
//                    try {
//
//
//                        //vat = (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal;
//                         vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
//                                (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal) );
//                    } catch (Exception ex) {
//
//                    }
//
//
//                    vatPercent = vatPercent + vat;
//                }
////            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
//            }
////
//        }


            if (isPage.equals("freeSample")) {
                tvSubTotal.setText("0.00");
                stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
                tvVat.setText("0.00");
                stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                tvTotalAmount.setText("0.00");
                tvTotalAmountValue.setText("0.00");
                stvTotalAmountValue = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

            } else {
                tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
                stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//        tvSubTotal.setText(newVal);
                tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
                // stvTotalAmount=(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subTotal + vatPercent) + " ");
                tvTotalAmountValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
                stvTotalAmountValue = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            ivSearch = findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            ll_must_sell = findViewById(R.id.ll_must_sell);
            ll_fore_casted = findViewById(R.id.ll_fore_casted);
            li_FreqBoughtItem = findViewById(R.id.ll_freq_bought_items);
            ll_promotion = findViewById(R.id.ll_promotion);
            iv_promotion = findViewById(R.id.iv_promotion);
            ivFrqBoughtItems = findViewById(R.id.iv_freq_bought_items);
            btnProceed = findViewById(R.id.btn_proceed_collection_detail);
            btnQuotation = findViewById(R.id.btn_Quotation_collection_detail);
            btnSendForApproval = findViewById(R.id.btn_send_for_approval_sales);
            ivFilter = findViewById(R.id.iv_filter_collection_detail);
            ivDot = findViewById(R.id.iv_greendot_collection_detail);
            rl_title = albView.findViewById(R.id.rl_title);
            tvSubTotal = findViewById(R.id.tv_sub_total_val_collection_detail);
            tvLineTotal = findViewById(R.id.tv_line_total);
            tvVat = findViewById(R.id.tv_vat_val_collection_Detail);
            tvTotalAmount = findViewById(R.id.tv_total_val_collection_detail);
            tvTotalAmountValue = findViewById(R.id.tv_total_value_collection_detail);
            tvNoData = findViewById(R.id.tv_nodata_collection_detail);
            rlFilterCollection = findViewById(R.id.rl_filter_collection_detail);
            iv_forcaste = findViewById(R.id.iv_forcaste);
            iv_must_sell = findViewById(R.id.iv_must_sell);
            tv_must_sell = findViewById(R.id.tv_must_sell);
            tv_forcaste = findViewById(R.id.tv_forcaste);
            rlItemSummary = findViewById(R.id.rl_items);
            tvItemCount = findViewById(R.id.tv_item_count);
            orderTypeList = new ArrayList<>();
            itemList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            progressBarNew = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.const_collection_details));
            if (logFile == null)
                logFile = new LogFile(this);

            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void setCategorySpinner() {
        try {
            categoryList = new ArrayList<>();
            ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_category));
            categoryList.add(dataModel);
            for (int i = 0; i < cateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(cateList.get(i).getName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(cateList.get(i).getCatArabicName());
                }
                categoryList.add(data);
            }

            categoryAdapter = new SpinnerAdapter(CollectionDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void setsubCatSpinner() {
        try {
            subCatList = new ArrayList<>();
            ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_Subcategory));
            subCatList.add(dataModel);
            for (int i = 0; i < subCateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(subCateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(subCateList.get(i).getName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(subCateList.get(i).getSubArabicName());
                }
                subCatList.add(data);
            }

            subCatAdapter = new SpinnerAdapter(CollectionDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void initValuesToViews() {
        try {

            ivMenu.setVisibility(View.VISIBLE);

            if (isPage.equals("addNew") || isPage.equals("OOS") || isPage.equals("edit") || isPage.equals("newedit") || isPage.equals("recent") || isPage.equals("suggestedOrder")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                btnProceed.setVisibility(View.VISIBLE);
                if (cusData.getEnableQuotation().equals("N")) {
                    if (!isPage.equals("freeSample"))
                        btnQuotation.setVisibility(View.GONE);
                } else {
                    if (!isPage.equals("freeSample"))
                        btnQuotation.setVisibility(View.VISIBLE);
                }

            } else if (isPage.equals("newCollection")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.GONE);
                btnQuotation.setVisibility(View.GONE);

            } else if (isPage.equals("draft")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                //  ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.VISIBLE);
                if (cusData.getEnableQuotation().equals("N")) {
                    btnQuotation.setVisibility(View.GONE);
                } else {
                    btnQuotation.setVisibility(View.VISIBLE);
                }

            } else if ("freeSample".equals(isPage)) {
                tvActivityTitle.setText(getResources().getString(R.string.free_sample_order));
                btnQuotation.setVisibility(View.GONE);
                btnProceed.setVisibility(View.VISIBLE);
                btnProceed.setText(R.string.proceed);
                if ("Y".equals(cusData.getRcs_EnableFreeSampleOrderApproval())) {
                    btnQuotation.setVisibility(View.GONE);
                    btnProceed.setVisibility(View.VISIBLE);
                    btnSendForApproval.setVisibility(View.GONE);
                    btnProceed.setText(R.string.send_for_approval);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initCustomerRecyclerView(String isApproved) {
        try {
            rvItems = findViewById(R.id.rv_items);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            collection_ItemsAdapter = new CollectionDetailAdapter(this, collection_details, isPage, isApproved, payment_type, customer_id);
            rvItems.setAdapter(collection_ItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void clearDataAR() {
        item_list_AR.clear();
    }


    private boolean must_sell_item_condition(int no) {
        boolean allow=true;
        mussellno=no;
        acheivedno=0;
        mustsellitemonlist=0;
        collection_details_must_sell.clear();
        collection_details_must_sell = TemporaryOrderRequestTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);
        ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
        for (int i = 0; i < collection_details_must_sell.size(); i++) {
//
            if (!((collection_details_must_sell.get(i).getCaseQty().equals("0")) & (collection_details_must_sell.get(i).getPieceQty().equals("0")))) {
                if(collection_details_must_sell.get(i).getIs_mus_sell_item().equals("Y"))
                {
                    acheivedno=acheivedno+1;
                }

            }

        }
        if(no==0)
        {
            if(mustsellitemcount>0)
            {
                if(acheivedno!=mustsellitemcount)
                {
                    allow=false;
                }
                else
                {
                    allow=true;
                }
            }
            else
            {
                allow=true;
            }
        }
        else
        {
            if(acheivedno<no)
            {
                allow=false;
            }
            else
            {
                allow=true;
            }
        }
        return allow;
    }
    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {
                if (isPage.equals("newCollection")) {
                    FilterTableAdapter.clearAllFiltersForPage("collection");
                    TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                    PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                    finish();
                } else if (isPage.equals("addNew")) {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    }
                } else {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    }
                }

            });

            btnProceed.setOnClickListener(view -> {
                currentDocType = "O";

                int freqItem_item_count = RouteItemsTableAdapter.getFreqItemCountOrder1(customer_id);
                int freqBoughtItem_item_count = RouteItemsTableAdapter.getFreqItemCountOrder(customer_id);

                etSearch.requestFocus();
                if (etSearch.getText().toString().trim().length() > 0 || categorySpinner.getSelectedItemPosition() > 0) {
                    setCategorySpinner();
                    etSearch.setText("");
                    i = 1;
                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        if (cusData.getRcs_EnableFreeSampleOrderApproval().equals("Y")) {
                            getFreeSampleApprovalPhp();
                        } else {
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        }
                    }
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_remove_all_filters), getResources().getString(R.string.ok), "", "");
                    return;
                }

                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else {


                    String itemid = "0";
//                if(cusData.getEnable_instant_delivery().equals("Y")) {
//                    itemid = isStockexist();
//                }
                    if (itemid.equals("0")) {

                        boolean minvalueallowed = true;
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (Double.parseDouble(cusData.getOrderMinValue()) == 0.00) {
                            minvalueallowed = false;
                        } else {
                            minvalueallowed = true;
                        }
                        String number = stvTotalAmountValue.trim();
                        double orderamt = Double.parseDouble(number);
                        if (Double.parseDouble(cusData.getOrderMinValue()) > orderamt && minvalueallowed && !isPage.equals("freeSample")) {

                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Minimum_Order_value_doesnot_achived) + " (" + cusData.getOrderMinValue() + ")", getResources().getString(R.string.ok), "", "");

                        } else {

                            if (must_sell_item_condition(Integer.parseInt(cusData.getRcs_no_must_sell_itm()))) {

                                if (freqCount(freqItem_item_count)) {
                                    if (freqBoughtItem_item_count == freqItem_item_count) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.suggested_items_available), getResources().getString(R.string.some_frequently_bought_items_are_not_included_in_your_invoice), getResources().getString(R.string.continue_without), getResources().getString(R.string.add_items), "proceed");
                                    }
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                                }

                            } else {

//
                                int totno = 0;
                                if (Integer.parseInt(cusData.getRcs_no_must_sell_itm()) == 0) {
                                    totno = mustsellitemcount;
                                } else {
                                    totno = Integer.parseInt(cusData.getRcs_no_must_sell_itm());
                                }
                                //  showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(acheivedno) + " out of " + String.valueOf(totno) + " must sell items selected..", getResources().getString(R.string.ok), "", "");
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(acheivedno) + getResources().getString(R.string.out_of) + String.valueOf(totno) + getResources().getString(R.string.must_sell_items_selected), getResources().getString(R.string.Send_approval), getResources().getString(R.string.cancel), "MustSellApproval");

                            }
                        }
                    }
//                else
//                {
//                    String qty=RecentOrderDeliveryDetailTableAdapter.Gterresvqty(itemid);
//                    String itemname=RouteItemsTableAdapter.getSingleItemName(itemid);
//                    showAlertDialog(getResources().getString(R.string.alert), "Sufficient stock for this item ("+itemname+") is "+qty+"", getResources().getString(R.string.ok), "", "");
//                }
                }


            });

            btnSendForApproval.setOnClickListener(v -> {
                etSearch.requestFocus();
                if (etSearch.getText().toString().trim().length() > 0 || categorySpinner.getSelectedItemPosition() > 0) {
                    setCategorySpinner();
                    etSearch.setText("");
                    i = 1;
                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_remove_all_filters), getResources().getString(R.string.ok), "", "");
                    return;
                }


                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else {


                    boolean minvalueallowed = true;
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (Double.parseDouble(cusData.getOrderMinValue()) == 0.00) {
                        minvalueallowed = false;
                    } else {
                        minvalueallowed = true;
                    }
                    String number = stvTotalAmountValue.trim();
                    double orderamt = Double.parseDouble(number);
                    if (Double.parseDouble(cusData.getOrderMinValue()) > orderamt && minvalueallowed) {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Minimum_Order_value_doesnot_achived) + " (" + cusData.getOrderMinValue() + ")", getResources().getString(R.string.ok), "", "");


                    } else {

                        if (must_sell_item_condition(Integer.parseInt(cusData.getRcs_no_must_sell_itm()))) {
                            if (Unselected_mus_sell == 1) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_remove_all_filters_must_sell), getResources().getString(R.string.ok), "", "");
                            } else if (!isDataChangeForApproval()) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_approval), getResources().getString(R.string.ok), "", "");
                            } else if (!isDataChangeInPriceChange()) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_for_price_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "priceChangeApproval");
                            } else {
                                sendPriceChangeApprovalPhp();
                            }
                            //   showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                        } else {
                            int totno = 0;
                            if (Integer.parseInt(cusData.getRcs_no_must_sell_itm()) == 0) {
                                totno = mustsellitemcount;
                            } else {
                                totno = Integer.parseInt(cusData.getRcs_no_must_sell_itm());
                            }
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(acheivedno) + getResources().getString(R.string.out_of) + String.valueOf(totno) + getResources().getString(R.string.must_sell_items_selected_only), getResources().getString(R.string.ok), getResources().getString(R.string.Cancel), "");
                            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(acheivedno) + " out of " + String.valueOf(totno) + " must sell items selected.., You need Approval to continue", getResources().getString(R.string.Send_approval), "", "MustSellApproval");

                        }
                    }
                }

            });
            btnQuotation.setOnClickListener(view -> {
                currentDocType = "D";

                etSearch.requestFocus();
                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else {

                    boolean minvalueallowed = true;
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (Double.parseDouble(cusData.getOrderMinValue()) == 0.00) {
                        minvalueallowed = false;
                    } else {
                        minvalueallowed = true;
                    }
                    String number = stvTotalAmountValue.trim();
                    double orderamt = Double.parseDouble(number);
                    if (Double.parseDouble(cusData.getOrderMinValue()) > orderamt && minvalueallowed) {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Minimum_Order_value_doesnot_achived) + " (" + cusData.getOrderMinValue() + ")", getResources().getString(R.string.ok), "", "");


                    } else {

                        if (must_sell_item_condition(Integer.parseInt(cusData.getRcs_no_must_sell_itm()))) {
                            currentDocType = "D";
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed_Draft");
                        } else {
                            int totno = 0;
                            if (Integer.parseInt(cusData.getRcs_no_must_sell_itm()) == 0) {
                                totno = mustsellitemcount;
                            } else {
                                totno = Integer.parseInt(cusData.getRcs_no_must_sell_itm());
                            }
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(acheivedno) + getResources().getString(R.string.out_of) + String.valueOf(totno) + getResources().getString(R.string.must_sell_items_selected_only), getResources().getString(R.string.ok), getResources().getString(R.string.cancel), "");

                        }
                    }
                }

            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);

                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
//                    if (isPage.equals("addNew")) {
//                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("newedit")){
//                        getEditOrderRequestData(1,"normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString());
//                    }
//                    else if (isPage.equals("recent")) {
//                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("suggestedOrder")){
//                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("draft")){
//                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }


                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        rvItems.scrollToPosition(0);

//                    if (isPage.equals("addNew")) {
//                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("newedit")){
//                        getEditOrderRequestData(1,"normal",categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString());
//                    }
//                    else if (isPage.equals("recent")) {
//                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if (isPage.equals("suggestedOrder")){
//                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("draft")){
//                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }

                    }

                }

            });
            etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if (actionId == EditorInfo.IME_ACTION_DONE) {
                        if (etSearch.getText().length() > 0) {
                            ivClear.setVisibility(View.VISIBLE);
                            if (isPage.equals("addNew")) {
                                getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("OOS")) {
                                getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("newedit")) {
                                getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("recent")) {
                                getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("suggestedOrder")) {
                                if (Unselected_fore_cast == 1) {
                                    getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                                } else {
                                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            } else if (isPage.equals("draft")) {
                                getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }


                        } else {
                            ivClear.setVisibility(View.INVISIBLE);
                            rvItems.scrollToPosition(0);

                            if (isPage.equals("addNew")) {
                                getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("OOS")) {
                                getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("newedit")) {
                                getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("recent")) {
                                getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("suggestedOrder")) {
                                if (Unselected_fore_cast == 1) {
                                    getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                                } else {
                                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            } else if (isPage.equals("draft")) {
                                getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }

                        }
                        return true; // Return true to indicate you have handled the action
                    }
                    return false; // Return false if you have not handled the action
                }
            });
            ll_fore_casted.setOnClickListener(view -> {
                if (Unselected_fore_cast == 0) {
                    if (isPage.equals("suggestedOrder")) {
                        iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                        Unselected_fore_cast = 1;
                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                        Unselected_mus_sell = 0;
                    }
                } else {
                    if (isPage.equals("suggestedOrder")) {
                        iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                        Unselected_fore_cast = 0;
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                    }
                }
            });
            ll_must_sell.setOnClickListener(view -> {
                if (Unselected_mus_sell == 0) {
                    iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected_mus_sell = 1;
                    if (isPage.equals("addNew")) {
                        //getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        //getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        //getEditOrderRequestData_Must_sell(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        //getRecentOrdersFilter_must_sell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                    iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_fore_cast = 0;

                } else {
                    iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_mus_sell = 0;
                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                }
            });
            li_FreqBoughtItem.setOnClickListener(view -> {
                if (Unselected_frequentlyBought == 0) {
                    ivFrqBoughtItems.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected_frequentlyBought = 1;
                    if (isPage.equals("addNew")) {
                        //getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        //getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        //getEditOrderRequestData_Must_sell(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        //getRecentOrdersFilter_must_sell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                    iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_fore_cast = 0;

                } else {
                    ivFrqBoughtItems.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_frequentlyBought = 0;
                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                }

            });

            ll_promotion.setOnClickListener(view -> {
                if (Unselected_promotion == 0) {
                    iv_promotion.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected_promotion = 1;
                    if (isPage.equals("addNew")) {
                        //getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        //getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        //getEditOrderRequestData_Must_sell(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        //getRecentOrdersFilter_must_sell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                    iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_fore_cast = 0;

                } else {
                    iv_promotion.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_promotion = 0;
                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("OOS")) {
                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("draft")) {
                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("freeSample")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
                i = 1;
                if (isPage.equals("addNew")) {
                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                } else if (isPage.equals("OOS")) {
                    getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                } else if (isPage.equals("newedit")) {
                    getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                } else if (isPage.equals("recent")) {
                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                } else if (isPage.equals("suggestedOrder")) {
                    if (Unselected_fore_cast == 1) {
                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                    } else {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                } else if (isPage.equals("draft")) {
                    getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                }


            });
            ivFilter.setOnClickListener(v -> {
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "collection");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
            categorySpinner.setOnTouchListener((v, event) -> {
                userSelectCategory = true;
                return false;
            });
            subCatSpinner.setOnTouchListener((v, event) -> {
                userSelectSubCategory = true;
                return false;
            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    setsubCatSpinner();
                    if (userSelectCategory) {
                        if (isPage.equals("addNew")) {
                            getCustomerDataAddNew(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("OOS")) {
                            getCustomerDataOOS(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("newedit")) {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("recent")) {
                            getRecentOrdersFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("suggestedOrder")) {
                            if (Unselected_fore_cast == 1) {
                                getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                            } else {
                                getCustomerItemsSuggestedFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }
                        } else if (isPage.equals("draft")) {
                            getDraftCollectionData(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        }
                        userSelectCategory = false;
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (userSelectSubCategory) {
                        if (isPage.equals("addNew")) {
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("OOS")) {
                            getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("newedit")) {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("recent")) {
                            getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("suggestedOrder")) {
                            if (Unselected_fore_cast == 1) {
                                getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                            } else {
                                getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }
                        } else if (isPage.equals("draft")) {
                            getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        }
                        userSelectSubCategory = false;
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            //Pagination process
            rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                    // Check if the last item is visible
                    int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    int itemCount = layoutManager.getItemCount();
                    if (lastVisibleItemPosition == itemCount - 1) {
                        // End of list is reached
                        // Perform the desired action here
                        if (etSearch.getText().toString().length() <= 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                if (isPage.equals("addNew")) {
//                                if (Unselected_mus_sell == 0) {
                                    if (subCatList == null) {
                                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    } else {
                                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
//                                } else {
//                                    getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
//
//                                }
                                } else if (isPage.equals("OOS")) {
//                                if (Unselected_mus_sell == 0) {
                                    if (subCatList == null) {
                                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "0", "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    } else {
                                        getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
//                                } else {
//                                    getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
//
//                                }
                                } else if (isPage.equals("newedit")) {
                                    if (subCatList == null) {
                                        getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", "", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    } else {
                                        getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                                    }
                                } else if (isPage.equals("recent")) {
                                    if (subCatList == null) {
                                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    } else {
                                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                                    }

                                } else if (isPage.equals("suggestedOrder")) {
                                    if (Unselected_fore_cast == 1) {
                                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
                                    } else {
                                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
                                } else if (isPage.equals("draft")) {
                                    if (subCatList == null) {
                                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    } else {
                                        getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                                    }
                                }
                            }
                        } else if (etSearch.getText().toString().length() > 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                if (isPage.equals("addNew")) {
//                                if (Unselected_mus_sell == 0) {
                                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
//                                } else {
//                                    getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
//
//                                }
                                } else if (isPage.equals("OOS")) {
//                                if (Unselected_mus_sell == 0) {
                                    getCustomerDataOOS(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
//                                } else {
//                                    getCustomerDataAddNewMustell(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
//
//                                }
                                } else if (isPage.equals("newedit")) {
                                    getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                } else if (isPage.equals("recent")) {
                                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                } else if (isPage.equals("suggestedOrder")) {
                                    if (Unselected_fore_cast == 1) {
                                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                    } else {
                                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
                                } else if (isPage.equals("draft")) {
                                    getDraftCollectionData(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            }
                        }
                    }

                }

                public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                    super.onScrollStateChanged(recyclerView, newState);
                    switch (newState) {
                        case RecyclerView.SCROLL_STATE_IDLE:
                            //The RecyclerView is not scrolling
                            btnProceed.setAlpha(1.0f);
                            btnProceed.setEnabled(true);
                            btnQuotation.setAlpha(1.0f);
                            btnQuotation.setEnabled(true);
                            btnSendForApproval.setAlpha(1.0f);
                            btnSendForApproval.setEnabled(true);
                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btnProceed.setAlpha(0.5f);
                            btnProceed.setEnabled(false);
                            btnQuotation.setAlpha(0.5f);
                            btnQuotation.setEnabled(false);
                            btnSendForApproval.setAlpha(0.5f);
                            btnSendForApproval.setEnabled(false);
                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btnProceed.setAlpha(0.5f);
                            btnProceed.setEnabled(false);
                            btnQuotation.setAlpha(0.5f);
                            btnQuotation.setEnabled(false);
                            btnSendForApproval.setAlpha(0.5f);
                            btnSendForApproval.setEnabled(false);
                            break;
                    }
                }
            });

            rlItemSummary.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent intent = new Intent(CollectionDetailActivity.this, OrderItemListActivity.class);
                    startActivity(intent);
                }
            });
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);

                menuObject.inflate(R.menu.eligeblepromotion);
                Menu menu = menuObject.getMenu();

                menu.findItem(R.id.delivery_note_no).setVisible(false);
                menu.findItem(R.id.delivery_note_lpo).setVisible(false);
                menu.findItem(R.id.delivery_note_cancel).setVisible(false);

                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delivery_note_cancel);
                menuItem.setVisible(false);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.eli_prtn:

                                Intent intent = new Intent(CollectionDetailActivity.this, PromotionListNewActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                startActivity(intent);

                                return true;
                            case R.id.cus_itemlist:

                                Intent intent1 = new Intent(CollectionDetailActivity.this, CustomerItemListActivity.class);
                                intent1.putExtra("customer_id", customer_id);
                                intent1.putExtra("transaction_id", transaction_id);
                                //intent1.putExtra("page", "OR");
                                startActivity(intent1);

                                return true;
                            case R.id.cus_profile:

                                Intent intent2 = new Intent(CollectionDetailActivity.this, NewCustomerProfileActivity.class);
//                                Intent intent2 = new Intent(CollectionDetailActivity.this, CustomerProfileActivity.class);
                                intent2.putExtra("customer_id", customer_id);
                                intent2.putExtra("transaction_id", transaction_id);
                                //intent2.putExtra("page", "OR");
                                startActivity(intent2);

                                return true;
                            case R.id.kpi:

                                Intent intent3 = new Intent(CollectionDetailActivity.this, KPIsActivity.class);
                                intent3.putExtra("customer_id", customer_id);
                                intent3.putExtra("transaction_id", transaction_id);
                                intent3.putExtra("frompage", "inside_customer");
                                //intent3.putExtra("page", "OR");
                                startActivity(intent3);

                                return true;
                            case R.id.insights:

                                Intent intent4 = new Intent(CollectionDetailActivity.this, KPICusOpActivity.class);
                                intent4.putExtra("customer_id", customer_id);
                                intent4.putExtra("transaction_id", transaction_id);
                                //intent4.putExtra("page", "OR");
                                startActivity(intent4);

                                return true;

                        }
                        return true;
                    }
                });
                menuObject.show();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private boolean freqCount(int frqBought_item_count) {
        boolean allow = true;

        if (frqBought_item_count <= 0) {
            allow = false;
        } else {
            allow = true;
        }
        return allow;
    }

    private void getFreeSampleApprovalPhp() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        if (cseID.length() == 0) {
            cseID = "0";
        }
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + InsFreeSampleApprovalPHP)
                    .setTag(InsFreeSampleApprovalTag)
                    .setKeys(InsFreeSampleApprovalKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId(),customer_id,orderNumber,StartEndDayProcessSharedPref.getUdpId(),getFreeSampleApprovalJson(),LoginSharedPref.getRotCompanyCode(),cseID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", InsFreeSampleApprovalTag);
        }

    }

    private String getFreeSampleApprovalJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();

        for (int i = 0; i < list.size(); i++) {
            if(Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty())>0) {
                obj = new JSONObject();
                try {
                    obj.put("PrdID", list.get(i).getCld_itm_id());
                    obj.put("HigherQty", list.get(i).getH_uom_qty());
                    obj.put("HigherUOM", list.get(i).getH_uom_id());
                    obj.put("LowerQty", list.get(i).getL_uom_qty());
                    obj.put("LowerUOM", list.get(i).getL_uom_id());


                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray1.put(obj);
            }
        }

        return String.valueOf(jsonArray1);

    }


    public Boolean isDataChangeInPriceChange() {
        String changeFlag = "N";
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
//
        for (int i = 0; i < list.size(); i++) {
            if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id())>0) {
                if(PriceChangeTempOrderTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id())>0) {
                    if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0) {
                        changeFlag = "Y";
                    } else {
                        changeFlag = "N";
                        break;

                    }
                }
                if(PriceChangeTempOrderTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id())>0){
                    if (Double.parseDouble(list.get(i).getL_uom_qty()) > 0) {
                        changeFlag = "Y";

                    } else {
                        changeFlag = "N";
                        break;

                    }
                }
            }
            else {
                if (!((list.get(i).getH_uom_qty().equals("0")) & (list.get(i).getL_uom_qty().equals("0")))) {
                    changeFlag = "Y";
                }
            }
        }
        if(changeFlag.equals("Y")){
            return  true;
        }
        else {
            return false;
        }
    }
    public Boolean isDataChangeForApproval() {
        String changeFlag = "N";
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
//        for (int i = 0; i < collection_details.size(); i++) {
//            if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(collection_details.get(i).getCld_itm_id())>0) {
//                if(PriceChangeTempOrderTableAdapter.IsUomExist(collection_details.get(i).getCld_itm_id(),collection_details.get(i).getSelectedHigherUom())>0) {
//                    if (Double.parseDouble(collection_details.get(i).getCaseQty()) > 0) {
//                        changeFlag = "Y";
//                        break;
//                    } else {
//                        changeFlag = "N";
//
//                    }
//                }
//                else if(PriceChangeTempOrderTableAdapter.IsUomExist(collection_details.get(i).getCld_itm_id(),collection_details.get(i).getSelectedLowerUom())>0){
//                    if (Double.parseDouble(collection_details.get(i).getPieceQty()) > 0) {
//                        changeFlag = "Y";
//                        break;
//                    } else {
//                        changeFlag = "N";
//
//                    }
//                }
//            }
//            else {
//                changeFlag = "N";
//            }
//        }
        for (int i = 0; i < list.size(); i++) {
            if(PriceChangeTempOrderTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id())>0) {
                if(PriceChangeTempOrderTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id())>0) {
                    if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0) {
                        changeFlag = "Y";
                        break;
                    } else {
                        changeFlag = "N";

                    }
                }
                else if(PriceChangeTempOrderTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id())>0){
                    if (Double.parseDouble(list.get(i).getL_uom_qty()) > 0) {
                        changeFlag = "Y";
                        break;
                    } else {
                        changeFlag = "N";

                    }
                }
            }
            else {
                changeFlag = "N";
            }
        }
        if(changeFlag.equals("Y")){
            return  true;
        }
        else {
            return false;
        }
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatID())) {
                    list.add(model);
                }
            }
        }
        collection_ItemsAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }

    }
    @Override
    public void PlusPressed(int pos) {
//        reloadData(pos);
        try {
            int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(collection_details.get(pos).getCld_itm_id());

            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(collection_details.get(pos).getCaseQty());
                list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedLowerUom()));
                list.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(collection_details.get(pos).getCld_itm_id(), collection_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(collection_details.get(pos).getCld_itm_id(), collection_details.get(pos).getSelectedLowerUom()));
                //list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                //list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                list.setHigherSpclPriceId(collection_details.get(pos).getHigherSpclPriceId());
                list.setLowerSpclPriceId(collection_details.get(pos).getLowerSpclPriceId());
                model.add(list);
                TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);
                priceCalculation();
            } else if (Double.parseDouble(collection_details.get(pos).getCaseQty()) > 0 || Double.parseDouble(collection_details.get(pos).getPieceQty()) > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(collection_details.get(pos).getCaseQty());
                list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedLowerUom()));
                list.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(collection_details.get(pos).getCld_itm_id(), collection_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(collection_details.get(pos).getCld_itm_id(), collection_details.get(pos).getSelectedLowerUom()));

                // list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                // list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                list.setHigherSpclPriceId(collection_details.get(pos).getHigherSpclPriceId());
                list.setLowerSpclPriceId(collection_details.get(pos).getLowerSpclPriceId());
                model.add(list);
                TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);
                priceCalculation();

            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void reloadData(int pos) {
        collection_ItemsAdapter.notifyItemChanged(pos);
    }


    @Override
    public void SaveData(String Comment, String isPage,String date,String pkey) {
        try {


            String header_id = String.valueOf(SalesOrderHeaderTableAdapter.GetSalesHeaderID());
            String draftcollectionnumber = "";
            if (isPage.equals("draft")) {
                draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey));
                NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));
                //NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(pkey));
            }
            int pKey = 0;
            SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
            SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
            item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
            CustomerDataModel cusData;
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CustomerpaymentType = cusData.getRcs_CusType();
            String TotalOrderAmount = "";
            String paytype = "";
            CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
                if (isPage.equals("draft")) {
                    chmodel.setClr_collection_number(draftcollectionnumber);
                } else {
                    chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
                }
                chmodel.setCus_id(item_header_list.get(i).getCus_id());
                chmodel.setOty_id(item_header_list.get(i).getOty_id());
                chmodel.setOrd_room_no(item_header_list.get(i).getOrd_room_no());
                chmodel.setOrd_coll_remarks(item_header_list.get(i).getOrd_coll_remarks());
                chmodel.setClr_id(item_header_list.get(i).getClr_id());
                chmodel.setRot_ID(item_header_list.get(i).getRot_ID());
                chmodel.setExpectedDate(item_header_list.get(i).getExpectedDate());
                chmodel.setUser_id(item_header_list.get(i).getUser_id());
                chmodel.setVoidFlag(item_header_list.get(i).getVoidFlag());
                chmodel.setMode(item_header_list.get(i).getMode());
                chmodel.setGeoCode(item_header_list.get(i).getGeoCode());
                chmodel.setGeoName(item_header_list.get(i).getGeoName());
                chmodel.setVat(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getVat())));
                chmodel.setSubTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
                chmodel.setTotalAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
                TotalOrderAmount = item_header_list.get(i).getTotalAmount();
                if (isPage.equals("freeSample")) {
                    chmodel.setVat("0");
                    chmodel.setSubTotal("0");
                    chmodel.setTotalAmount("0");

                }
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytype = item_header_list.get(i).getPayment_type();
                chmodel.setCreate_date_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                chmodel.setCollection_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
                chmodel.setCollection_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
                chmodel.setUpdate_status("N");
                chmodel.setCreate_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                chmodel.setCreated_by(LoginSharedPref.getUsrId());
                chmodel.setStatus("Y");
                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setType(item_header_list.get(i).getType());
                chmodel.setOoa_id(item_header_list.get(i).getOoa_id());
                chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
                chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                chmodel.setLpoNumber("");
                // chmodel.setMustSellId("0");

            }
            pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);


            RouteTableAdapter.UpdateOrdSequence();
            if (pKey > 0) {
                NewCollectionHeaderTableAdapter.Remove(pkey);
                ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
                long headerkey = SalesOrderHeaderTableAdapter.GetSalesHeaderID(header_id);
                item_list_new.clear();
                item_list_new = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
                Double grandtotalline = 0.0;
                Double grandvatline = 0.0;
                for (int i = 0; i < item_list_new.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list_new.get(i).getCld_itm_id());
                    list.setCasePrice(item_list_new.get(i).getH_uom_price());
                    if (isPage.equals("freeSample")) {
                        list.setType("FG");
                    } else {
                        list.setType("OR");
                    }
                    list.setPiecePrice(item_list_new.get(i).getL_uom_price());
                    list.setCaseQty(item_list_new.get(i).getH_uom_qty());
                    list.setPieceQty(item_list_new.get(i).getL_uom_qty());
                    //list.setLineTotal(item_list_new.get(i).getLineTotal());
                    Double totalline = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                            (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));


                    grandtotalline = grandtotalline + totalline;
                    //list.setLineTotal(collection_details.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));


                    list.setOdd_TotalQty(item_list_new.get(i).getOdd_TotalQty());
                    String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                    if (enabled.equals("Y")) {
                        list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, item_list_new.get(i).getCld_itm_id()));

                    } else {
                        list.setVatPercent("0.00");
                    }

                    double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline));
                    grandvatline = grandvatline + vatline;

                    // list.setVatPercent(item_list_new.get(i).getVatPercent());
                    list.setDiscount(0.00);
                    list.setSelectedHigherUom(item_list_new.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list_new.get(i).getL_uom_id());
                    list.setHigherUpc(item_list_new.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list_new.get(i).getL_uom_upc());
                    list.setHigherSpclPriceId(item_list_new.get(i).getHigherSpclPriceId());
                    list.setLowerSpclPriceId(item_list_new.get(i).getLowerSpclPriceId());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getH_uom_id()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getL_uom_id()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getH_uom_id(), customer_id, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getL_uom_id(), customer_id, payment_type));
                    model.add(list);
                }


                NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

                String subt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandtotalline) + " ");
                String vatt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline) + " ");
                String totalt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline + grandtotalline) + " ");
                if (isPage.equals("freeSample")) {
                    subt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0) + " ");
                    vatt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0) + " ");
                    totalt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0) + " ");

                }

                NewCollectionHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt), Double.parseDouble(subt), Double.parseDouble(totalt));


//
                if (paytype.equals("CR")) {
                    if (isPage.equals("draft")) {
                        CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    } else {
                        CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    }
                }

                SalesOrderHeaderTableAdapter.deletetrxnhdr();
                SalesOrderDetailTableAdapter.deletetrxndetail();
                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();
                //Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_share))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag("share")
                            .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                    // finish();
                } else {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_Print))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag("share")
                            .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }


    public ArrayList<CollectionReqDetailsDataModel> filter(String searchKey) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (model.getPrdCode().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey)){ // || model.getPrd_nameArabic().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    private void getCustomerDataAR() {
        try {
            clearDataAR();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNo(masterList.get(i).getInvNumber());
                model.setInvAmount(masterList.get(i).getInvTotalAmt());
                model.setBalAmount(masterList.get(i).getInvBalance());
                model.setPdcamount(masterList.get(i).getPdcAmount());
                model.setAllocatedAmount("0");
                model.setDate(masterList.get(i).getDate());
                model.setOid_InvoiceDueDate(masterList.get(i).getOid_InvoiceDueDate());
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
                model.setOid_InvoiceDueDate(masterListWithAllStatus.get(i).getOid_InvoiceDueDate());
                item_list_ARWithAllStatus.add(model);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays) {

        boolean exceeded = false;
        //String sDate1="31/12/1998";
        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy");
        //Date date1=formatter1.parse(sDate1);
        if (item_list_AR.size() > 0) {
            Date dt;
            String invid,date;
            String invdate = "";
            for (int i = 0; i < item_list_AR.size(); i++) {
                if(cusData.getCsh_DueDateSettings().equals("INV")) {
                    date = item_list_AR.get(i).getDate();
                }
                else
                {
                    if(item_list_AR.get(i).getOid_InvoiceDueDate().equals(""))
                    {
                        date = item_list_AR.get(i).getDate();
                    }
                    else {
                        // Input format
                        SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
                        // Output format
                        SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yy");
                        try {
                            //date = item_list_AR.get(i).getOid_InvoiceDueDate();
                            Date date1 = inputFormat.parse(item_list_AR.get(i).getOid_InvoiceDueDate());
                            String formattedDate = outputFormat.format(date1);
                            System.out.println(formattedDate);  // Output: 17 Jun 25
                            date = formattedDate;
                        } catch (ParseException e) {
                            e.printStackTrace();
                            date = item_list_AR.get(i).getDate();
                        }

                    }
                }
                invid = item_list_AR.get(i).getInvoiceID();

                DateTimeModel model1 = new DateTimeModel();
                model1.setValue(date);
                model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                model1.setToFormat("dd MMM yyyy");
                invdate = invdate + DateTimeUtils.parseTwoDateFormats(model1);


                SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                Date date1 = null;
                try {
                    date1 = sdf.parse(invdate);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
                Date date2 = Calendar.getInstance().getTime(); // Get the current date

                // Calculate the difference in days
                long differencedays = date2.getTime() - date1.getTime();
                long daysBetween = TimeUnit.DAYS.convert(differencedays, TimeUnit.MILLISECONDS);
                if(i==0) {
                    CreditDaysBetween = daysBetween;
                }
                if (credilitlimitdays < daysBetween) {
                    exceeded = true;
                }
            }
            return exceeded;

        }
        return exceeded;

    }

//    private boolean CheckDueDays(long credilitlimitdays) {
//
//        boolean exceeded = false;
//        //String sDate1="31/12/1998";
//        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy",Locale.US);
//        //Date date1=formatter1.parse(sDate1);
//        if (item_list_AR.size() > 0) {
//            Date dt;
//            String invdate;
//            for (int i = 0; i < item_list_AR.size(); i++) {
//                invdate = item_list_AR.get(i).getDate();
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy", Locale.US);
//                LocalDate InvDate = LocalDate.parse(invdate, formatter);
//
//                Date c = Calendar.getInstance().getTime();
//                SimpleDateFormat df = new SimpleDateFormat("dd MMM yy", Locale.US);
//                String curdate = df.format(c);
//                LocalDate DateNow = LocalDate.parse(curdate, formatter);
//                Period period = Period.between(InvDate, DateNow);
//                int diff = period.getDays();
//                if (credilitlimitdays < diff) {
//                    exceeded = true;
//                }
//                String s = "";
//
//
//            }
//            //String strTotal = String.format("%.2f", total);
//            return exceeded;
//        } else {
//            return exceeded;
//        }
//    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void mustSellApproval(String Status,String TransId,String msa_ID) {
        try {
            TransID = TransId;
            SalesOrderHeaderTableAdapter.updateMSA_ID(msa_ID);
            if (Status.equals("A")) {
                btnProceed.setVisibility(View.INVISIBLE);

                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                double usedcreditlimit = 0;//
                String number = stvTotalAmountValue.trim();
                double orderamt = Double.parseDouble(number);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                usedcreditlimit = getTotalBalance();
                double pdcamount = getTotalBalancepdc();
                usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();


                if (payment_type.equals("CR") || payment_type.equals("TC")) {
                    if (CheckDueDays(creditlimitdays)) {
                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditDays");
                        bundle.putString("orderType", currentDocType);
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }

                    if (creditlimit < usedcreditlimit + orderamt) {
                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditLimit");
                        bundle.putString("orderType", currentDocType);
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }
                }

                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                progressBar.setCancelable(false);
                progressBar.show();
                long pKey = 0;
                SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
                chmodel.setTransaction_id(transaction_id);

                chmodel.setCus_id(customer_id);
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setOrd_coll_remarks("");//Comment
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setSubTotal(stvSubTotal.trim());
                chmodel.setVat(stvVat.trim());
                chmodel.setTotalAmount(stvTotalAmountValue.trim());
                chmodel.setType(currentDocType);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                chmodel.setMsa_id(msa_ID);
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                chmodel.setPayment_type(payment_type);
                if ((isPage.equals("edit")) || (isPage.equals("draft"))) {
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                }
                pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);

                if (pKey > 0) {
                    collection_details.clear();
                    collection_details = TemporaryOrderRequestTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);
                    ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
                    Double grandtotalline = 0.0;
                    Double grandvatline = 0.0;

                    for (int i = 0; i < collection_details.size(); i++) {
                        if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                            list.setCld_clr_id(String.valueOf(pKey));
                            list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                            list.setH_uom_price(collection_details.get(i).getCasePrice());
                            list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                            list.setH_uom_qty(collection_details.get(i).getCaseQty());
                            list.setL_uom_qty(collection_details.get(i).getPieceQty());
                            list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                            list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                            list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                            list.setL_uom_upc(collection_details.get(i).getLowerUpc());

                            Double totalline = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                                    (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));


                            grandtotalline = grandtotalline + totalline;
                            //list.setLineTotal(collection_details.get(i).getLineTotal());
                            list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));


                            list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                            list.setCatId(collection_details.get(i).getCatId());
                            list.setSubCatId(collection_details.get(i).getSubCatID());
                            list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                            list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                            list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom(), customer_id, payment_type));
                            list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom(), customer_id, payment_type));
                            list.setDiscount(0.00);
                            if (isPage.equals("freeSample")) {
                                list.setType("FG");
                            } else {
                                list.setType("OR");
                            }
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                            if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                            } else {
                                list.setVatPercent("0.00");
                            }

                            double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline));
                            grandvatline = grandvatline + vatline;


//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                            list.setUpc(collection_details.get(i).getUpc());
                            list.setHigherSpclPriceId(collection_details.get(i).getHigherSpclPriceId());
                            list.setLowerSpclPriceId(collection_details.get(i).getLowerSpclPriceId());
                            model.add(list);
                        }
                    }
                    SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);

                    String subt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandtotalline) + " ");
                    String vatt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline) + " ");
                    String totalt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline + grandtotalline) + " ");

                    SalesOrderHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt), Double.parseDouble(subt), Double.parseDouble(totalt));
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Order Request data");
                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                        logFile.generateKeyValueLog("Remark", "");//Comment
                        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                        logFile.generateKeyValueLog("Vat", stvVat.trim());
                        logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < collection_details.size(); i++) {
                            if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                                String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                        collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                        collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                                logFile.generateValueLog(value);
                            }
                        }
                    }

                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();


                    //getPromotiondata();
                    if (cusData.getIs_order_promo().toString().equals("Y")) {
                        getPromotiondata();
                        if (pomotionList.size() > 0) {
//                        Intent intent = new Intent(CollectionDetailActivity.this, PromotionListActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        intent.putExtra("header_id", String.valueOf(pKey));
//                        intent.putExtra("payment_type", payment_type);
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("routeType", "OR");
//                        intent.putExtra("transaction_id", transaction_id);
//                        intent.putExtra("Type", "O");
//                        intent.putExtra("pKey", headId);
//                        intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
//                        if (isPage.equals("edit")) {
//                            Log.d("rem", comments);
//                            intent.putExtra("remarks", comments);
//                        }
//                        startActivity(intent);
//                        finish();

                            Intent intent = new Intent(CollectionDetailActivity.this, PromotionReviewActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("isPage", isPage);
                            //intent.putExtra("comments", comments);
                            if (isPage.equals("edit")) {
                                Log.d("rem", comments);
                                intent.putExtra("comments", comments);
                            }
                            intent.putExtra("routeType", "OR");
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("Type", currentDocType);
                            if (isPage.equals("recent")) {
                                intent.putExtra("ordNumber",ordNumber);
                            } else {
                                intent.putExtra("orderNumber",orderNumber);
                            }
                            startActivity(intent);
                            finish();

                        } else {


                            Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("Type", currentDocType);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("collectionNumber", "");
                            if (isPage.equals("edit")) {
                                intent.putExtra("remarks", comments);
                            }
                            intent.putExtra("List", "0");
                            startActivity(intent);
                            finish();
                        }
                    } else {
                        Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("pKey", headId);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("Type", currentDocType);
                        intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("collectionNumber", "");
                        if (isPage.equals("edit")) {
                            intent.putExtra("remarks", comments);
                        }
                        intent.putExtra("List", "0");
                        startActivity(intent);
                        finish();
//                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("isPage", isPage);
//                    if (isPage.equals("edit")) {
//                        //Log.d("rem", comments);
//                        bundle.putString("remarks", comments);
//                    }
//                    bundle.putString("List", "NP");//No promotion
//                    confirmDialog.setArguments(bundle);
//                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


                    }
                }

                progressBar.dismiss();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private double getTotalBalance() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    private double getTotalBalancepdc() {
        if (item_list_ARWithAllStatus.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
                total =  Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }

    private double getTotalOrderAmt() {

        double total = 0.0;
        // total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total= CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);

        String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
        return Double.parseDouble(strTotal);

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                FilterTableAdapter.clearAllFiltersForPage("collection");
                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                SalesOrderHeaderTableAdapter.updatePCH_ID("");
                SalesOrderHeaderTableAdapter.updateMSA_ID("");
                finish();
            }
            if (String.valueOf(tag).equals("share")) {
                String[] sup = (String[]) supplementaryValues;
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    Intent intent = new Intent(CollectionDetailActivity.this, PdfCreatorActivity.class);
                    intent.putExtra("pkey", sup[0]);
                    intent.putExtra("custid", sup[1]);
                    intent.putExtra("pageFlag", "orderRequest");
                    startActivity(intent);
                    Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    printerlist.clear();
                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                    if (printerlist.size() == 1) {
//
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                getResources().getString(R.string.ok), "", "norpprinter");

                    }


                }
            }
            if (String.valueOf(tag).equals("norpprinter")) {
                finish();
            } else if (String.valueOf(tag).equals("proceed")) {
                currentDocType = "O";

                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
                double usedcreditlimit = 0;//
                String number = stvTotalAmountValue.trim();
                double orderamt = Double.parseDouble(number);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                long gracelimitdays = Long.parseLong(cusData.getRcs_Grace_days());
                long cuscreditdays = creditlimitdays - gracelimitdays;
                double cuscreditlimit = creditlimit - gracelimit;
                usedcreditlimit = getTotalBalance();
                double pdcamount = getTotalBalancepdc();
                usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();

                if (!isPage.equals("freeSample")) {
                    if (payment_type.equals("CR") || payment_type.equals("TC")) {
                  /*  if (CheckDueDays(cuscreditdays)) {
                        long pending=creditlimitdays - CreditDaysBetween;
                        if (CreditDaysBetween > cuscreditdays && creditlimitdays - CreditDaysBetween > 0) {
                            String message = "Your Credit Days " + cuscreditdays +
                                    "  Exceeded  .Your have pending   " +pending + "   in Grace Days";

//                                                    showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                            CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("feature_name", "CreditDays");
                            bundle.putString("message", message);
                            creditDialog.setArguments(bundle);
                            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            return;

                        }
                    }


                    if(usedcreditlimit>cuscreditlimit && creditlimit-usedcreditlimit>0){
                        double pending=creditlimit-usedcreditlimit;
                        String message = getResources().getString(R.string.Your_Credit_Limit) + cuscreditlimit +
                                getResources().getString(R.string.Exceeded_Your_have_pending) +pending + "   in Grace Limit";

                        // showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                        CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditLimit");
                        bundle.putString("message", message);
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }

                    CMNTED BY ARYA*/

//                    if (CheckDueDays(creditlimitdays)) {
//                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
//                        Bundle bundle = new Bundle();
//                        bundle.putString("customer_id", customer_id);
//                        bundle.putString("feature_name", "CreditDays");
//                        bundle.putString("orderType", "O");
//                        creditDialog.setArguments(bundle);
//                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                        return;
//                    }
//
//
//                    if (creditlimit < usedcreditlimit + orderamt) {
//                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
//                        Bundle bundle = new Bundle();
//                        bundle.putString("customer_id", customer_id);
//                        bundle.putString("feature_name", "CreditLimit");
//                        bundle.putString("orderType", "O");
//                        creditDialog.setArguments(bundle);
//                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                        return;
//                    }


                        String appOverride = ApprovalOverRide(cuscreditdays, creditlimitdays, usedcreditlimit, cuscreditlimit, creditlimit, orderamt);
                        if (!appOverride.equals("")) {
                            CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("feature_name", appOverride);
                            bundle.putString("orderType", currentDocType);
                            creditDialog.setArguments(bundle);
                            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            return;
                        }
                    }
                }

                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                progressBar.setCancelable(false);
                progressBar.show();
                long pKey = 0;
                SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
                chmodel.setTransaction_id(transaction_id);

                chmodel.setCus_id(customer_id);
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setOrd_coll_remarks("");//Comment
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setSubTotal(stvSubTotal.trim());
                chmodel.setVat(stvVat.trim());
                chmodel.setTotalAmount(stvTotalAmountValue.trim());
                chmodel.setType(currentDocType);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                chmodel.setPayment_type(payment_type);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                if ((isPage.equals("edit")) || (isPage.equals("draft"))) {
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                }
                pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);
                HeadID = String.valueOf(pKey);
                if (pKey > 0) {
                    collection_details.clear();
                    collection_details = TemporaryOrderRequestTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);
                    ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
                    Double grandtotalline = 0.0;
                    Double grandvatline = 0.0;

                    for (int i = 0; i < collection_details.size(); i++) {
                        if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                            list.setCld_clr_id(String.valueOf(pKey));
                            list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                            list.setH_uom_price(collection_details.get(i).getCasePrice());
                            list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                            list.setH_uom_qty(collection_details.get(i).getCaseQty());
                            list.setL_uom_qty(collection_details.get(i).getPieceQty());
                            list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                            list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                            list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                            list.setL_uom_upc(collection_details.get(i).getLowerUpc());
                            String caseQty = collection_details.get(i).getCaseQty();
                            String pieceQty = collection_details.get(i).getPieceQty();
                            String casePrice = collection_details.get(i).getCasePrice();
                            String piecePrice = collection_details.get(i).getPiecePrice();
                            if (caseQty == null || caseQty.trim().isEmpty()) caseQty = "0";
                            if (pieceQty == null || pieceQty.trim().isEmpty()) pieceQty = "0";
                            if (casePrice == null || casePrice.trim().isEmpty()) casePrice = "0";
                            if (piecePrice == null || piecePrice.trim().isEmpty()) piecePrice = "0";

                            Double totalline = (Double.parseDouble(caseQty) * Double.parseDouble(casePrice)) +
                                    (Double.parseDouble(pieceQty) * Double.parseDouble(piecePrice));


                            grandtotalline = grandtotalline + totalline;
                            //list.setLineTotal(collection_details.get(i).getLineTotal());
                            list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));


                            int orderedQty = 0;
                            try {
                                orderedQty = ((Integer.parseInt(collection_details.get(i).getHigherUpc()) * Integer.parseInt(collection_details.get(i).getCaseQty())) + (Integer.parseInt(collection_details.get(i).getLowerUpc()) * Integer.parseInt(collection_details.get(i).getPieceQty())));
                            } catch (Exception ex) {
                            }
                            list.setOdd_TotalQty(String.valueOf(orderedQty));
//                        list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                            list.setCatId(collection_details.get(i).getCatId());
                            list.setSubCatId(collection_details.get(i).getSubCatID());
                            list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                            list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                            list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom(), customer_id, payment_type));
                            list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom(), customer_id, payment_type));
                            list.setDiscount(0.00);
                            if (isPage.equals("freeSample")) {
                                list.setType("FG");
                            } else {
                                list.setType("OR");
                            }
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                            if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                            } else {
                                list.setVatPercent("0.00");
                            }

                            double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline));
                            grandvatline = grandvatline + vatline;


//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                            list.setUpc(collection_details.get(i).getUpc());
                            list.setHigherSpclPriceId(collection_details.get(i).getHigherSpclPriceId());
                            list.setLowerSpclPriceId(collection_details.get(i).getLowerSpclPriceId());
                            model.add(list);
                        }
                    }
                    SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);

                    String subt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandtotalline) + " ");
                    String vatt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline) + " ");
                    String totalt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline + grandtotalline) + " ");

                    SalesOrderHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt), Double.parseDouble(subt), Double.parseDouble(totalt));
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Order Request data");
                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                        logFile.generateKeyValueLog("Remark", "");//Comment
                        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                        logFile.generateKeyValueLog("Vat", stvVat.trim());
                        logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < collection_details.size(); i++) {
                            if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                                String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                        collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                        collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                                logFile.generateValueLog(value);
                            }
                        }
                    }

                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();

                    if (isPage.equals("freeSample")) {
                        if (cusData.getRcs_EnableFreeSampleOrderApproval().equals("Y")) {
                            getFreeSampleApprovalPhp();
                        } else {
                            Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("Type", "O");
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("collectionNumber", "");
                            if (isPage.equals("edit")) {
                                intent.putExtra("remarks", comments);
                            }
                            intent.putExtra("List", "0");
                            startActivity(intent);
                            finish();
                        }
                    }
                    //getPromotiondata();
                    else if (cusData.getIs_order_promo().toString().equals("Y")) {
                        getPromotiondata();
                        if (pomotionList.size() > 0) {
//                        Intent intent = new Intent(CollectionDetailActivity.this, PromotionListActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        intent.putExtra("header_id", String.valueOf(pKey));
//                        intent.putExtra("payment_type", payment_type);
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("routeType", "OR");
//                        intent.putExtra("transaction_id", transaction_id);
//                        intent.putExtra("Type", "O");
//                        intent.putExtra("pKey", headId);
//                        intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
//                        if (isPage.equals("edit")) {
//                            Log.d("rem", comments);
//                            intent.putExtra("remarks", comments);
//                        }
//                        startActivity(intent);
//                        finish();

                            Intent intent = new Intent(CollectionDetailActivity.this, PromotionReviewActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("isPage", isPage);
                            //intent.putExtra("comments", comments);
                            if (isPage.equals("edit")) {
                                Log.d("rem", comments);
                                intent.putExtra("comments", comments);
                            }
                            intent.putExtra("routeType", "OR");
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("Type", "O");
                            if (isPage.equals("recent")) {
                                intent.putExtra("ordNumber",ordNumber);
                            } else {
                                intent.putExtra("orderNumber",orderNumber);
                            }
                            startActivity(intent);
                            finish();

                        } else {


                            Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("Type", "O");
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("collectionNumber", "");
                            if (isPage.equals("edit")) {
                                intent.putExtra("remarks", comments);
                            }
                            intent.putExtra("List", "0");
                            startActivity(intent);
                            finish();
                        }
                    } else {
                        Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("pKey", headId);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("Type", "O");
                        intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("collectionNumber", "");
                        if (isPage.equals("edit")) {
                            intent.putExtra("remarks", comments);
                        }
                        intent.putExtra("List", "0");
                        startActivity(intent);
                        finish();
//                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("isPage", isPage);
//                    if (isPage.equals("edit")) {
//                        //Log.d("rem", comments);
//                        bundle.putString("remarks", comments);
//                    }
//                    bundle.putString("List", "NP");//No promotion
//                    confirmDialog.setArguments(bundle);
//                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


                    }
                }

                progressBar.dismiss();
            } else if (String.valueOf(tag).equals("proceed_Draft")) {
                currentDocType = "D";
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                double usedcreditlimit = 0;//
                String number = stvTotalAmountValue.trim();
                double orderamt = Double.parseDouble(number);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                usedcreditlimit = getTotalBalance();
                double pdcamount = getTotalBalancepdc();
                usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
                double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
                double cuscreditlimit = creditlimit - gracelimit;
                long gracelimitdays = Long.parseLong(cusData.getRcs_Grace_days());
                long cuscreditdays = creditlimitdays - gracelimitdays;

                if (payment_type.equals("CR") || payment_type.equals("TC")) {
                    if (CheckDueDays(cuscreditdays)) {
                        long pending = creditlimitdays - CreditDaysBetween;
                        if (CreditDaysBetween > cuscreditdays && creditlimitdays - CreditDaysBetween > 0) {
                            String message = "Your Credit Days " + cuscreditdays +
                                    "  Exceeded  .Your have pending   " + pending + "   in Grace Days";

//                                                    showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                            CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("feature_name", "CreditDays");
                            bundle.putString("message", message);
                            creditDialog.setArguments(bundle);
                            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                            return;

                        }
                    }
                    if (CheckDueDays(creditlimitdays)) {
                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditDays");
                        bundle.putString("orderType", currentDocType);
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }
                    if (usedcreditlimit > cuscreditlimit && creditlimit - usedcreditlimit > 0) {
                        double pending = creditlimit - usedcreditlimit;
                        String message = "Your Credit Limit " + cuscreditlimit +
                                "  Exceeded  .Your have pending   " + pending + "   in Grace Limit";

                        // showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                        CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditLimit");
                        bundle.putString("message", message);
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }


                    if (creditlimit < usedcreditlimit + orderamt) {
                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditLimit");
                        bundle.putString("orderType", currentDocType);
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }
                }
                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                progressBar.setCancelable(false);
                progressBar.show();
                long pKey = 0;
                SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
                chmodel.setTransaction_id(transaction_id);

                chmodel.setCus_id(customer_id);
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setOrd_coll_remarks("");//Comment
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setSubTotal(stvSubTotal.trim());
                chmodel.setVat(stvVat.trim());
                chmodel.setTotalAmount(stvTotalAmountValue.trim());
                chmodel.setType("D");
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                chmodel.setPayment_type(payment_type);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                if ((isPage.equals("edit")) || (isPage.equals("draft"))) {
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                }
                pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);

                if (pKey > 0) {
                    ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
                    Double grandtotalline = 0.0;
                    Double grandvatline = 0.0;
                    for (int i = 0; i < collection_details.size(); i++) {
                        if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                            list.setCld_clr_id(String.valueOf(pKey));
                            list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                            list.setH_uom_price(collection_details.get(i).getCasePrice());
                            list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                            list.setH_uom_qty(collection_details.get(i).getCaseQty());
                            list.setL_uom_qty(collection_details.get(i).getPieceQty());
                            list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                            list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                            list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                            list.setL_uom_upc(collection_details.get(i).getLowerUpc());

                            Double totalline = (safeParseDouble(collection_details.get(i).getCaseQty()) * safeParseDouble(collection_details.get(i).getCasePrice())) +
                                    (safeParseDouble(collection_details.get(i).getPieceQty()) * safeParseDouble(collection_details.get(i).getPiecePrice()));


                            grandtotalline = grandtotalline + totalline;
                            //list.setLineTotal(collection_details.get(i).getLineTotal());
                            list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));


                            //list.setLineTotal(collection_details.get(i).getLineTotal());
                            list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                            list.setCatId(collection_details.get(i).getCatId());
                            list.setSubCatId(collection_details.get(i).getSubCatID());
                            list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                            list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                            list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom(), customer_id, payment_type));
                            list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom(), customer_id, payment_type));
                            list.setDiscount(0.00);
                            if (isPage.equals("freeSample")) {
                                list.setType("FG");
                            } else {
                                list.setType("OR");
                            }
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                            if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                            } else {
                                list.setVatPercent("0.00");
                            }
                            double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline));
                            grandvatline = grandvatline + vatline;
//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                            list.setUpc(collection_details.get(i).getUpc());
                            model.add(list);
                        }
                    }
                    SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
                    String subt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandtotalline) + " ");
                    String vatt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline) + " ");
                    String totalt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline + grandtotalline) + " ");

                    SalesOrderHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt), Double.parseDouble(subt), Double.parseDouble(totalt));

                    if (logFile != null) {
                        logFile.generateHeadLineLog("Order Request data");
                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
                        logFile.generateKeyValueLog("Remark", "");//Comment
                        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                        logFile.generateKeyValueLog("Vat", stvVat.trim());
                        logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < collection_details.size(); i++) {
                            if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                                String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                        collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                        collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                                logFile.generateValueLog(value);
                            }
                        }
                    }

                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();


                    //getPromotiondata();
                    if (cusData.getIs_order_promo().toString().equals("Y")) {
//                    Intent intent = new Intent(CollectionDetailActivity.this, PromotionListActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("header_id", String.valueOf(pKey));
//                    intent.putExtra("payment_type", payment_type);
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("routeType", "OR");
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("Type", "D");
//                    intent.putExtra("pKey", headId);
//                    intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
//                    if (isPage.equals("edit")) {
//                        Log.d("rem", comments);
//                        intent.putExtra("remarks", comments);
//                    }
//                    startActivity(intent);
//                    finish();
                        getPromotiondata();
                        if (pomotionList.size() > 0) {
                            Intent intent = new Intent(CollectionDetailActivity.this, PromotionReviewActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("isPage", isPage);
                            //intent.putExtra("comments", comments);
                            if (isPage.equals("edit")) {
                                Log.d("rem", comments);
                                intent.putExtra("comments", comments);
                            }
                            intent.putExtra("routeType", "OR");
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("Type", currentDocType);
                            if (isPage.equals("recent")) {
                                intent.putExtra("ordNumber",ordNumber);
                            } else {
                                intent.putExtra("orderNumber",orderNumber);
                            }
                            startActivity(intent);
                            finish();
                        } else {
                            Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("pKey", headId);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("Type", currentDocType);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("collectionNumber", "");
                            if (isPage.equals("edit")) {
                                intent.putExtra("remarks", comments);
                            }
                            intent.putExtra("List", "0");
                            startActivity(intent);
                            finish();
                        }

                    } else {
                        ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("isPage", isPage);
                        if (isPage.equals("edit")) {
                            //Log.d("rem", comments);
                            bundle.putString("remarks", comments);
                        }
                        bundle.putString("List", "NP");//No promotion
                        confirmDialog.setArguments(bundle);
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


                    }
                }

                progressBar.dismiss();
            } else if (String.valueOf(tag).equals("priceChangeApproval")) {
                sendPriceChangeApprovalPhp();
            } else if (String.valueOf(tag).equals("MustSellApproval")) {
                sendMustSellApprovalPhp();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void sendMustSellApprovalPhp() {

//        String priceChangeSeq=CustomerTableAdapter.getSingleCustomerShortName(customer_id)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
        String creditlimit ="";
        String priceReqNumber = RouteTableAdapter.GetPriceChangeSequence();
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        if (cseID.length() == 0) {
            cseID = "0";
        }

        priceChangeId = "MST_"+LoginSharedPref.getRouteCode() + "_" +customer_id+ "_" +DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + PostMustSellApprovalPHP)
                    .setTag(PostMustSellApprovalTag)
                    .setKeys(PostMustSellApprovalKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),"P",getMustSellApprovalJson(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"","OR",customer_id,"[]",LoginSharedPref.getRotCompanyCode(),cseID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", PostMustSellApprovalTag);
        }
    }


    private String getMustSellApprovalJson() {
        //{ItemId , HigherUOM, HigherQty , stdHprice, chngdHprice ,LowerUOM, LowerQty ,stdLprice,chngdLprice,ReasonId}
        // ArrayList<SpinnerDataModelUOM> data = PriceChangeTempTableAdapter.getPriceChangeDataForApproval();
        String hLimit="",lLimit="";
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();

        for (int i = 0; i < list.size(); i++) {
            if(Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty())>0) {
                obj = new JSONObject();
                try {
                    obj.put("ItemId", list.get(i).getCld_itm_id());
                    obj.put("HigherUOM", list.get(i).getH_uom_id());
                    obj.put("HigherQty", list.get(i).getH_uom_qty());
//                        obj.put("stdHprice", list.get(i).getH_uom_price());
//                        obj.put("chngdHprice", "");
                    obj.put("LowerUOM", list.get(i).getL_uom_id());
                    obj.put("LowerQty", list.get(i).getL_uom_qty());
                    obj.put("IsMustSell", list.get(i).getIs_mus_sell_item());


                } catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                }
                jsonArray1.put(obj);
            }
        }

        return String.valueOf(jsonArray1);
//
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {

        } else if (String.valueOf(tag).equals("proceed")) {

        }
        else if (String.valueOf(tag).equals("proceed_Draft")) {

        }

        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        }
        if (String.valueOf(tag).equals("frqBoughtItem")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
        }
    }

    public void getNewCollectionDetailData() {
        try {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list = NewCollectionDetailTableAdapter.getNewCollectionDetails(clrID, customer_id);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                } else {
                    model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));

                }
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());

                if (isNullOrEmpty(list.get(i).getCasePrice())) {
                    model.setCasePrice("0");

                } else {
                    model.setCasePrice(list.get(i).getCasePrice());
                }
                if (isNullOrEmpty(list.get(i).getPiecePrice())) {
                    model.setPiecePrice("0");

                } else {
                    model.setPiecePrice(list.get(i).getPiecePrice());
                }

//            model.setCasePrice(list.get(i).getCasePrice());
//            model.setPiecePrice(list.get(i).getPiecePrice());
                model.setUpc(list.get(i).getUpc());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                model.setIsVatEnabled(enabled);
                if (enabled.equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                } else {
                    model.setVatPercent("0.00");
                }
                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
                collection_details.add(model);
            }
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private double parseToDouble(String value) {
        try {
            if (value == null || value.trim().isEmpty()) {
                return 0;
            }
            return Double.parseDouble(value.trim());
        } catch (Exception e) {
            return 0;
        }
    }
    public Boolean isDataChangeInAddNew() {
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
        if(list.size()>0) {
            for (int i = 0; i < list.size(); i++) {
//                if (!((list.get(i).getH_uom_qty().equals("0")) & (list.get(i).getL_uom_qty().equals("0")))) {
//                    return true;
//                }
                double hQty = parseToDouble(list.get(i).getH_uom_qty());
                double lQty = parseToDouble(list.get(i).getL_uom_qty());

                if (!(hQty == 0 && lQty == 0)) {
                    return true;
                }
            }
            return false;
        }
        else {
            for (int i = 0; i < collection_details.size(); i++) {
//                if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
//                    return true;
//                }
                double caseQty = parseToDouble(collection_details.get(i).getCaseQty());
                double pieceQty = parseToDouble(collection_details.get(i).getPieceQty());

                if (!(caseQty == 0 && pieceQty == 0)) {
                    return true;
                }
            }
            return false;
        }
    }

    public String isStockexist() {
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        String itemid="0";
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
        if(list.size()>0) {
            for (int i = 0; i < list.size(); i++) {
                if (!((list.get(i).getH_uom_qty().equals("0")) & (list.get(i).getL_uom_qty().equals("0")))) {
                    String reserveqty=RecentOrderDeliveryDetailTableAdapter.Gterresvqty(list.get(i).getCld_itm_id());
                    if(Integer.parseInt(list.get(i).getH_uom_qty())>Integer.parseInt(reserveqty)) {
                        return list.get(i).getCld_itm_id();
                    }
                }
            }
            return "0";
        }
        else {
            for (int i = 0; i < collection_details.size(); i++) {
                if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                    String reserveqty=RecentOrderDeliveryDetailTableAdapter.Gterresvqty(list.get(i).getCld_itm_id());
                    if(Integer.parseInt(list.get(i).getH_uom_qty())>Integer.parseInt(reserveqty)) {
                        return list.get(i).getCld_itm_id();
                    }
                    return "0";
                }
            }
            return "0";
        }
    }
    public Boolean isDataChangeInCollection() {
        for (int i = 0; i < collection_details.size(); i++) {
            if (!collection_details.get(i).getCaseQty().equals(collection_details.get(i).getReqQty())) {
                return true;
            }
        }
        return false;
    }

    // TODO:: Location Functions Starts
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

    private void displayNeverAskAgainDialog(String permissionName) {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
        builder.setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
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
        builder.setNegativeButton(getResources().getString(R.string.cancel), null);
        builder.show();
    }

    // TODO:: Calling this Function will update the location to db
    @SuppressLint("MissingPermission")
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
                    fetchAddress(lat, longi,String.valueOf(location.getAccuracy()));
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Loggable.d(msg);
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(this, Locale.getDefault());
        // Toast r = Toast.makeText(this, msg, Toast.LENGTH_LONG);
        // r.show();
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
            Loggable.d("locationservice", "knownName : " + knownName
                    + "\n address : " + URLEncoder.encode(address, "UTF-8")
                    + "\n city : " + city
                    + "\n state : " + state
                    + "\n country : " + country
                    + "\n postalCode : " + postalCode);
            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setAddress(fullAddress);
            data.setLocacuracy(locaccuracy);
            LocationTableAdapter.updateGeoLocation(data);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(CollectionDetailActivity.this)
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
                        setLocationListener();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    CollectionDetailActivity.this, 1000);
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
    // TODO:: Loc Functions ends here

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < collection_details.size(); i++) {
                CollectionReqDetailsDataModel model = collection_details.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatID())) {
                    list.add(model);
                }
            }
            collection_ItemsAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            collection_ItemsAdapter.updateList(collection_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(collection_details.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void ContinueCollectionDetail(String cus_id,String key,String pass,String overridetype,String orderType,String overidetypenew) {
        try {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
            double usedcreditlimit = 0;//
            double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
            double cuscreditlimit = creditlimit - gracelimit;
            String number = stvTotalAmountValue.trim();
            double orderamt = Double.parseDouble(number);
            usedcreditlimit = getTotalBalance();
            double usedordercreditlimit = Double.parseDouble(cusData.getUsed_order_credit_amt());
            double pdcamount = getTotalBalancepdc();
            usedcreditlimit = usedcreditlimit + usedordercreditlimit + pdcamount;


            if (!isPage.equals("freeSample")) {
           /* if (overridetype.equals("CreditDays")) {
         /*   if (overridetype.equals("CreditDays")) {


                SalesOrderHeaderTableAdapter.updateCreditDaysOverrideData(key, pass, overridetype);
                if(usedcreditlimit>cuscreditlimit && creditlimit-usedcreditlimit>0){
                    double pending=creditlimit-usedcreditlimit;
                    String message = "Your Credit Limit " + cuscreditlimit +
                            "  Exceeded  .Your have pending   " +pending + "   in Grace Limit";

                    // showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                    CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("message", message);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }


                if (creditlimit < usedcreditlimit + orderamt) {
                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("orderType", orderType);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }

            } cmted byARYA*/
            }


            SalesOrderHeaderTableAdapter.updateCreditlimitOverrideData(key, pass, overidetypenew,"");


            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            long pKey = 0;
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
            chmodel.setTransaction_id(transaction_id);

            chmodel.setCus_id(customer_id);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            chmodel.setOrd_coll_remarks("");//Comment
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            chmodel.setSubTotal(stvSubTotal.trim());
            chmodel.setVat(stvVat.trim());
            chmodel.setTotalAmount(stvTotalAmountValue.trim());
            chmodel.setPayment_type(payment_type);
            chmodel.setType(orderType);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            if ((isPage.equals("edit")) || (isPage.equals("draft"))) {
                SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
            }
            chmodel.setMustSellId(LoginSharedPref.getMustSellId());
            pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);

            if (pKey > 0) {
                collection_details.clear();
                collection_details = TemporaryOrderRequestTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);
                ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
                Double grandtotalline = 0.0;
                Double grandvatline = 0.0;
                for (int i = 0; i < collection_details.size(); i++) {
                    if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                        SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                        list.setCld_clr_id(String.valueOf(pKey));
                        list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                        list.setH_uom_price(collection_details.get(i).getCasePrice());
                        list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                        list.setH_uom_qty(collection_details.get(i).getCaseQty());
                        list.setL_uom_qty(collection_details.get(i).getPieceQty());
                        list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                        list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                        list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                        list.setL_uom_upc(collection_details.get(i).getLowerUpc());

                        Double totalline = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                                (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));


                        grandtotalline = grandtotalline + totalline;
                        //list.setLineTotal(collection_details.get(i).getLineTotal());
                        list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));


                        //list.setLineTotal(collection_details.get(i).getLineTotal());
                        list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                        list.setCatId(collection_details.get(i).getCatId());
                        list.setSubCatId(collection_details.get(i).getSubCatID());
                        list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                        list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                        list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom(), customer_id, payment_type));
                        list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom(), customer_id, payment_type));
                        list.setDiscount(0.00);
                        if (isPage.equals("freeSample")) {
                            list.setType("FG");
                        } else {
                            list.setType("OR");
                        }
                        //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                        if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                            list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                        } else {
                            list.setVatPercent("0.00");
                        }
                        double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline));
                        grandvatline = grandvatline + vatline;
//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                        list.setUpc(collection_details.get(i).getUpc());
                        list.setHigherSpclPriceId(collection_details.get(i).getHigherSpclPriceId());
                        list.setLowerSpclPriceId(collection_details.get(i).getLowerSpclPriceId());
                        model.add(list);
                    }
                }
                SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
                String subt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandtotalline) + " ");
                String vatt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline) + " ");
                String totalt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", grandvatline + grandtotalline) + " ");

                SalesOrderHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt), Double.parseDouble(subt), Double.parseDouble(totalt));

                if (logFile != null) {
                    logFile.generateHeadLineLog("Order Request data");
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                    logFile.generateKeyValueLog("Remark", "");//Comment
                    logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                    logFile.generateKeyValueLog("Vat", stvVat.trim());
                    logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                    logFile.generateValueLog(head);
                    for (int i = 0; i < collection_details.size(); i++) {
                        if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                            String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                    collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                    collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                            logFile.generateValueLog(value);
                        }
                    }
                }

                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();


                //getPromotiondata();
                if (cusData.getIs_order_promo().toString().equals("Y")) {
//                Intent intent = new Intent(CollectionDetailActivity.this, PromotionListActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("header_id", String.valueOf(pKey));
//                intent.putExtra("payment_type", payment_type);
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("routeType", "OR");
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("Type", "O");
//                intent.putExtra("pKey", headId);
//                intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
//                if (isPage.equals("edit")) {
//                    Log.d("rem", comments);
//                    intent.putExtra("remarks", comments);
//                }
//                startActivity(intent);
//                finish();
                    getPromotiondata();
                    if (pomotionList.size() > 0) {
                        Intent intent = new Intent(CollectionDetailActivity.this, PromotionReviewActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("isPage", isPage);
                        //intent.putExtra("comments", comments);
                        if (isPage.equals("edit")) {
                            Log.d("rem", comments);
                            intent.putExtra("comments", comments);
                        }
                        intent.putExtra("routeType", "OR");
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("salID", salID);
                        intent.putExtra("headIdRecent", headIdRecent);
                        intent.putExtra("pKey", headId);
                        intent.putExtra("Type", orderType);
                        if (isPage.equals("recent")) {
                            intent.putExtra("ordNumber",ordNumber);
                        } else {
                            intent.putExtra("orderNumber",orderNumber);
                        }
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("pKey", headId);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("Type", orderType);
                        intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("collectionNumber", "");
                        if (isPage.equals("edit")) {
                            intent.putExtra("remarks", comments);
                        }
                        intent.putExtra("List", "0");
                        startActivity(intent);
                        finish();
                    }
                } else {
                    Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", headId);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", orderType);
                    intent.putExtra("header_id", String.valueOf(pKey));
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    startActivity(intent);
                    finish();


                }
//            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
//            for (int i = 0; i < collection_details.size(); i++) {
//                if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
//                    SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
//                    list.setCld_clr_id(String.valueOf(pKey));
//                    list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
////                    list.setPrice(collection_details.get(i).getPrice());
//                    list.setH_uom_price(collection_details.get(i).getCasePrice());
//                    list.setL_uom_price(collection_details.get(i).getPiecePrice());
////                    list.setQty(collection_details.get(i).getQty());
//                    list.setH_uom_qty(collection_details.get(i).getCaseQty());
//                    list.setL_uom_qty(collection_details.get(i).getPieceQty());
//                    list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
//                    list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
//                    list.setH_uom_upc(collection_details.get(i).getHigherUpc());
//                    list.setL_uom_upc(collection_details.get(i).getLowerUpc());
//                    list.setLineTotal(collection_details.get(i).getLineTotal());
//                    list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
//                    list.setCatId(collection_details.get(i).getCatId());
//                    list.setSubCatId(collection_details.get(i).getSubCatID());
//                    list.setDiscount(0.00);
//                    list.setType("OR");
//                    //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
//                    if(collection_details.get(i).getIsVatEnabled().equals("Y")) {
//                        list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,collection_details.get(i).getCld_itm_id()));
//                    }
//                    else
//                    {
//                        list.setVatPercent("0.00");
//                    }
//                    //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,collection_details.get(i).getCld_itm_id()));
//
//                    Log.d("lineTotal",collection_details.get(i).getLineTotal());
//                    list.setUpc(collection_details.get(i).getUpc());
//                    model.add(list);
//                }
//            }
//            SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
//            if(logFile != null) {
//                logFile.generateHeadLineLog("Order Request data");
//                logFile.generateKeyValueLog("CustomerID", customer_id);
//                logFile.generateKeyValueLog("TransactionID", transaction_id);
//                logFile.generateKeyValueLog("Remark", "");//Comment
//                logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
//                logFile.generateKeyValueLog("Vat", stvVat.trim());
//                logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
//                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
//                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
//                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
//                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
//                logFile.generateKeyValueLog("Status", "success");
//
//                String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty" ;
//                logFile.generateValueLog(head);
//                for (int i = 0; i < collection_details.size(); i++) {
//                    if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
//                        String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
//                                collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
//                                collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
//                        logFile.generateValueLog(value);
//                    }
//                }
//            }
//
//            AssignmentQtyTableAdapter.deletetempAssignmentData();
//            LineItemDiscTableAdapter.deletePromoRangeData();
//
//            //getPromotiondata();
//            if(cusData.getIs_order_promo().toString().equals("Y")) {
//                Intent intent = new Intent(CollectionDetailActivity.this, PromotionListActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("header_id", String.valueOf(pKey));
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("routeType", "OR");
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("payment_type", payment_type);
//                intent.putExtra("Type", "O");
//                intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
//                if (isPage.equals("edit")) {
//                    Log.d("rem", comments);
//                    intent.putExtra("remarks", comments);
//                }
//                startActivity(intent);
//                finish();
//            }
//            else {
//                ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("isPage", isPage);
//                if (isPage.equals("edit")) {
//                    //Log.d("rem", comments);
//                    bundle.putString("remarks", comments);
//                }
//                bundle.putString("List", "NP");  //NO PROMOTION
//                confirmDialog.setArguments(bundle);
//                confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
//
//            }
            }
            progressBar.dismiss();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    @Override
    public void callPopup(int pos) {
        try {
            Intent intent = new Intent(this, PriceChangeActivity.class);
            intent.putExtra("itemId", collection_details.get(pos).getCld_itm_id());
            intent.putExtra("itemCode", collection_details.get(pos).getPrdCode());
            intent.putExtra("item_image", collection_details.get(pos).getItmImage());
            intent.putExtra("itemName", collection_details.get(pos).getItm_name());
            intent.putExtra("cusId", customer_id);
            intent.putExtra("payType", payment_type);
            intent.putExtra("higherPrice", collection_details.get(pos).getCasePrice());
            intent.putExtra("lowerPrice", collection_details.get(pos).getPiecePrice());
            intent.putExtra("fromPage", "order");
            intent.putExtra("isApproved", collection_details.get(pos).getPriceChangeStatus());
            intent.putExtra("caseQty", collection_details.get(pos).getCaseQty());
            intent.putExtra("pieceQty", collection_details.get(pos).getPieceQty());
            intent.putExtra("higherUom", collection_details.get(pos).getSelectedHigherUom());
            intent.putExtra("lowerUom", collection_details.get(pos).getSelectedLowerUom());
            intent.putExtra("catID", categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
            intent.putExtra("sub_catID", subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
            intent.putExtra("etSearch", etSearch.getText().toString());
            this.startActivity(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void sendPriceChangeApprovalPhp() {
        try {
            String orderNo = "";
            String priceReqNumber = RouteTableAdapter.GetPriceChangeSequence();
            String creditlimit = "";
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            creditlimit = cusData.getRcs_TotalCreditLimit();
            BigDecimal amount = new BigDecimal(creditlimit);
            String result_credit = amount.toPlainString();

            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            priceChangeId = "PCS_" + LoginSharedPref.getRouteCode() + "_" + priceReqNumber;
            if (isPage.equals("recent")) {
                orderNo = ordNumber;
            } else {
                orderNo = orderNumber;
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + PostPriceUpdatePHP)
                        .setTag(PostPriceUpdateTag)
                        .setKeys(PostPriceUpdateDataKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId(), priceChangeId, getPriceChangeApprovalJson(), orderNo, result_credit, LoginSharedPref.getRotCompanyCode(),cseID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", PostPriceUpdateTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private String getPriceChangeApprovalJson() {
        String hLimit="",lLimit="";
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
//        for (int i = 0; i < collection_details.size(); i++) {
//            if(Double.parseDouble(collection_details.get(i).getCaseQty()) > 0 || Double.parseDouble(collection_details.get(i).getPieceQty())>0) {
//                obj = new JSONObject();
//                try {
//                    hLimit = RouteItemsTableAdapter.getPrdHigherPercent(collection_details.get(i).getCld_itm_id());
//                    lLimit = RouteItemsTableAdapter.getPrdLowerPercent(collection_details.get(i).getCld_itm_id());
//
//                    if (PriceChangeTempOrderTableAdapter.IsItemExistsInDb(collection_details.get(i).getCld_itm_id()) > 0) {
//                        String changedHigherprice, changedLowerPrice = "";
//                        String stdHprice = PriceChangeTempOrderTableAdapter.getSellingPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom());
//                        String chngdHprice = PriceChangeTempOrderTableAdapter.getNewPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom());
//                        String stdLprice = PriceChangeTempOrderTableAdapter.getSellingPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom());
//                        String chngdLprice = PriceChangeTempOrderTableAdapter.getNewPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom());
//                        if (stdHprice.equals(chngdHprice) || Double.parseDouble(collection_details.get(i).getCaseQty()) <=0) {
//                            changedHigherprice = "";
//                        } else {
//                            changedHigherprice = chngdHprice;
//                        }
//                        if (stdLprice.equals(chngdLprice) || Double.parseDouble(collection_details.get(i).getPieceQty())<=0) {
//                            changedLowerPrice = "";
//                        } else {
//                            changedLowerPrice = chngdLprice;
//                        }
//                        obj.put("ItemId", collection_details.get(i).getCld_itm_id());
//                        obj.put("HigherUOM", collection_details.get(i).getSelectedHigherUom());
//                        obj.put("HigherQty", collection_details.get(i).getCaseQty());
//                        obj.put("stdHprice", stdHprice);
//                        obj.put("chngdHprice", changedHigherprice);
//                        obj.put("LowerUOM", collection_details.get(i).getSelectedLowerUom());
//                        obj.put("LowerQty", collection_details.get(i).getPieceQty());
//                        obj.put("stdLprice", stdLprice);
//                        obj.put("chngdLprice", changedLowerPrice);
//                        obj.put("ReasonId", "");
//                        obj.put("Flag", "Y");
//                        obj.put("HigherLimitPercent", hLimit);
//                        obj.put("LowerLimtPercent", lLimit);
//                    } else {
//                        obj.put("ItemId", collection_details.get(i).getCld_itm_id());
//                        obj.put("HigherUOM", collection_details.get(i).getSelectedHigherUom());
//                        obj.put("HigherQty", collection_details.get(i).getCaseQty());
//                        obj.put("stdHprice", collection_details.get(i).getCasePrice());
//                        obj.put("chngdHprice", "");
//                        obj.put("LowerUOM", collection_details.get(i).getSelectedLowerUom());
//                        obj.put("LowerQty", collection_details.get(i).getPieceQty());
//                        obj.put("stdLprice", collection_details.get(i).getCasePrice());
//                        obj.put("chngdLprice", "");
//                        obj.put("ReasonId", "");
//                        obj.put("Flag", "N");
//                        obj.put("HigherLimitPercent", hLimit);
//                        obj.put("LowerLimtPercent", lLimit);
//                    }
//
//
//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
//                jsonArray1.put(obj);
//            }
//        }
        for (int i = 0; i < list.size(); i++) {
            if(Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty())>0) {
                obj = new JSONObject();
                try {
                    hLimit = RouteItemsTableAdapter.getPrdHigherPercent(list.get(i).getCld_itm_id());
                    lLimit = RouteItemsTableAdapter.getPrdLowerPercent(list.get(i).getCld_itm_id());

                    if (PriceChangeTempOrderTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        String changedHigherprice, changedLowerPrice = "";
                        String stdHprice = PriceChangeTempOrderTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                        String chngdHprice = PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                        String stdLprice = PriceChangeTempOrderTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                        String chngdLprice = PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                        if (stdHprice.equals(chngdHprice) || Double.parseDouble(list.get(i).getH_uom_qty()) <=0) {
                            changedHigherprice = "";
                        } else {
                            changedHigherprice = chngdHprice;
                        }
                        if (stdLprice.equals(chngdLprice) || Double.parseDouble(list.get(i).getL_uom_qty())<=0) {
                            changedLowerPrice = "";
                        } else {
                            changedLowerPrice = chngdLprice;
                        }
                        obj.put("ItemId", list.get(i).getCld_itm_id());
                        obj.put("HigherUOM", list.get(i).getH_uom_id());
                        obj.put("HigherQty", list.get(i).getH_uom_qty());
                        obj.put("stdHprice", stdHprice);
                        obj.put("chngdHprice", changedHigherprice);
                        obj.put("LowerUOM", list.get(i).getL_uom_id());
                        obj.put("LowerQty", list.get(i).getL_uom_qty());
                        obj.put("stdLprice", stdLprice);
                        obj.put("chngdLprice", changedLowerPrice);
                        obj.put("ReasonId", "");
                        obj.put("Flag", "Y");
                        obj.put("HigherLimitPercent", hLimit);
                        obj.put("LowerLimtPercent", lLimit);
                    } else {
                        obj.put("ItemId", list.get(i).getCld_itm_id());
                        obj.put("HigherUOM", list.get(i).getH_uom_id());
                        obj.put("HigherQty", list.get(i).getH_uom_qty());
                        obj.put("stdHprice", list.get(i).getH_uom_price());
                        obj.put("chngdHprice", "");
                        obj.put("LowerUOM", list.get(i).getL_uom_id());
                        obj.put("LowerQty", list.get(i).getL_uom_qty());
                        obj.put("stdLprice", list.get(i).getL_uom_price());
                        obj.put("chngdLprice", "");
                        obj.put("ReasonId", "");
                        obj.put("Flag", "N");
                        obj.put("HigherLimitPercent", hLimit);
                        obj.put("LowerLimtPercent", lLimit);
                    }


                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray1.put(obj);
            }
        }

        return String.valueOf(jsonArray1);
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.PostPriceUpdateTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PostPriceUpdateJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("success")) {
//
                                PriceChangeOrderApprovalFragment newDialogFragment = new PriceChangeOrderApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("cusId", customer_id);
                                bundle1.putString("priceChangeId", res[0][2]);
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "priceChangeApproval");
                            }

                        }

                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PostPriceUpdatePHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            } else if (tag == PostMustSellApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PostMustSellApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
//                            saveApprovalData();
//                            btnSendForApproval.setVisibility(View.GONE);
//                            btnProceed.setVisibility(View.GONE);
//                            rlRefresh.setVisibility(View.VISIBLE);
//                            isApproved = "P";
//                            initCustomerRecyclerView();
                                TransID = res[0][2];
                                LoginSharedPref.setMustSellId(res[0][2]);
                                MustSellApprovalFragment newDialogFragment = new MustSellApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("cusId", customer_id);
                                bundle1.putString("priceChangeId", res[0][2]);
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "Approval");
                            }

                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PostMustSellApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            } else if (tag == Constants.GetProductApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetProductApprovalStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            for (int i = 0; i < collection_details.size(); i++) {
                                if (collection_details.get(i).getCld_itm_id().equals(res[i][0])) {
                                    collection_details.get(i).setPriceChangeStatus(res[i][1]);
                                }

                            }
                            collection_ItemsAdapter.notifyDataSetChanged();
                            for (int i = 0; i < collection_details.size(); i++) {
                                if (!res[i][1].equals("")) {
                                    btnProceed.setVisibility(View.VISIBLE);
                                    //   rlRefresh.setVisibility(View.GONE);
                                    if (res[i][1].equals("R")) {
                                        isApproved = "R";
                                    } else {
                                        isApproved = "A";
                                    }
//
                                    RouteTableAdapter.UpdatePriceChangeSequence();
                                    break;
                                } else {
                                    isApproved = "N";
                                    btnProceed.setVisibility(View.GONE);

                                }
                            }

//
                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][1]);
                                model.setItemId(res[i][0]);
                                model.setPch_ID(res[i][6]);
                                model.setReqId(priceChangeId);
                                approvalList.add(model);
                            }
                            PriceChangeApprovalOrderStatusTableAdapter.insertAllApprovalData(approvalList);

                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetProductApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            } else if (tag == InsFreeSampleApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsFreeSampleApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                Returnid = res[0][3];
                                Intent intent = new Intent(this, FreeSampleApprovalActivity.class);
                                intent.putExtra("Returnid", Returnid);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("pKey", headId);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("Type", currentDocType);
                                intent.putExtra("header_id", HeadID);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("collectionNumber", "");
                                if (isPage.equals("edit")) {
                                    intent.putExtra("remarks", comments);
                                }
                                intent.putExtra("List", "0");
                                startActivity(intent);
                                finish();


                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "Approval");
                            }

                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsFreeSampleApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            } else if (tag == OverrideOnlineApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Approval_Not_Send_Successfully), getResources().getString(R.string.ok), "", "login");
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OverrideOnlineApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }

                                CustomerCreditLimitApprovalFragmentNew creditApprovalDialog = new CustomerCreditLimitApprovalFragmentNew();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("headerId", res[0][3]);
                                bundle.putString("OverrideType", String.valueOf(supplementary));
                                creditApprovalDialog.setArguments(bundle);
                                creditApprovalDialog.show(getSupportFragmentManager(), "CreditLimitApproval");

                                return;


                            } else {
                                showAlertDialog(res[0][1], res[0][2],
                                        "OK", "", "Approval");
                            }

                        } else {
                            showAlertDialog("Error", "An error occurred while Sending Data to Backend.", "OK", "", OverrideOnlineApprovalTag);
                        }
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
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
            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(PostPriceUpdateTag)) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostPriceUpdateTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Ok), "", "PostPriceUpdateTag");
        }
    }


    private void getPromotiondata() {
        try {

            pomotionList.clear();
            if (cusData.getIs_order_promo().toString().equals("N")) {   //routeType.equals("OR") &&
            } else {
                pomotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));
                for (int i = 0; i < pomotionList.size(); i++) {
                    String prmID = pomotionList.get(i).getPrmId();
                    String promoQual = pomotionList.get(i).getPromoQualID();
                    String promoAssign = pomotionList.get(i).getPromoAssignID();
                    PromoQualList.clear();
//                if(routeType.equals("OR")) {
                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemOrder(customer_id, promoQual));
//                }
//                else
//                {
//                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id,promoQual));
//                }
                    pomotionList.get(i).setPromoQualification(PromoQualList);
                    PromoAssignList.clear();
//                if(routeType.equals("OR")) {
                    PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemOrder(customer_id, promoQual));
//                }
//                else
//                {
//                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id,promoQual));
//                }
                    pomotionList.get(i).setPromoAssignment(PromoAssignList);
                    PromoRangeList.clear();
                    PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                    pomotionList.get(i).setPromoRange(PromoRangeList);

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void finishPriceChange(String pch_id) {
        SalesOrderHeaderTableAdapter.updatePCH_ID(pch_id);
        getcustomerdata(1,"normal");
        btnProceed.setVisibility(View.VISIBLE);
        if (cusData.getEnableQuotation().equals("N")){
            if(!isPage.equals("freeSample"))
                btnQuotation.setVisibility(View.GONE);}
        else{
            if(!isPage.equals("freeSample"))
                btnQuotation.setVisibility(View.VISIBLE);
        }
        btnSendForApproval.setVisibility(View.GONE);
        initCustomerRecyclerView("approved");

    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    try {

                        String Huom, HuomVal, Luom, LuomVal, reasonId;
                        String Index;
                        Huom = data.getStringExtra("Huom");
                        HuomVal = data.getStringExtra("HuomVal");
                        Luom = data.getStringExtra("Luom");
                        LuomVal = data.getStringExtra("LuomVal");
                        Index = data.getStringExtra("Index");
                        confirmData(Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index));
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
            } else {
                if (resultCode == RESULT_OK) {
                    try {

                        String Huom, HuomVal, Luom, LuomVal, reasonId;
                        String Index;
                        Huom = data.getStringExtra("Huom");
                        HuomVal = data.getStringExtra("HuomVal");
                        Luom = data.getStringExtra("Luom");
                        LuomVal = data.getStringExtra("LuomVal");
                        Index = data.getStringExtra("Index");
                        //  reasonId = data.getStringExtra("reasonId");
                        confirmData(Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index));
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void confirmData(String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
        try {
            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
            list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
            //list.setH_uom_price(collection_details.get(pos).getCasePrice());
            //list.setL_uom_price(collection_details.get(pos).getPiecePrice());
            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUOMPrice(collection_details.get(pos).getCld_itm_id(), LoadInHUom));
            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUOMPrice(collection_details.get(pos).getCld_itm_id(), LoadInLUom));
            list.setH_uom_qty(LoadInHQty);
            list.setL_uom_qty(LoadInLQty);
            list.setH_uom_id(LoadInHUom);
            list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInHUom));
            list.setL_uom_id(LoadInLUom);
            list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInLUom));

            list.setH_uom_upc(RouteItemsSelUOMTableAdapter.getPrdUomUpc(collection_details.get(pos).getCld_itm_id(), LoadInHUom));
            list.setL_uom_upc(RouteItemsSelUOMTableAdapter.getPrdUomUpc(collection_details.get(pos).getCld_itm_id(), LoadInLUom));
            list.setLineTotal(collection_details.get(pos).getLineTotal());
            list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
            list.setCatId(collection_details.get(pos).getCatId());
            list.setSubCatId(collection_details.get(pos).getSubCatID());
            list.setDiscount(0.00);
            list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
            if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

            } else {
                list.setVatPercent("0.00");
            }
            //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
            list.setUpc(collection_details.get(pos).getUpc());
            list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
            model.add(list);
            TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    @Override
    public void SendCreditApproval(String cus_id, String overridetype) {
        String type="";
        if(overridetype.equals("CreditLimit"))
            type="Credit Limit Amount";
        else if(overridetype.equals("CreditDays"))
            type="Credit Days";
        else if(overridetype.equals("Invoice Count"))
            type="Invoice Count";
        else if(overridetype.equals("CreditDays, CreditLimit"))
            type="Credit Limit Amount & Credit Days";
        else if(overridetype.equals("Invoice Count, CreditDays, CreditLimit"))
            type="Credit Limit Amount,Credit Days & Invoice Count";
        else if(overridetype.equals("Invoice Count, CreditDays"))
            type="Credit Days & Invoice Count";
        else if(overridetype.equals("Invoice Count, CreditLimit"))
            type="Credit Limit Amount & Invoice Count";



        String creditdays="";
        String tot="";
        credilimit_data = new String[3]; // Three elements as required
        invdate_days = new String[3]; // Three elements as required
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        double usedcreditlimit = 0;
        usedcreditlimit = getTotalBalance();
        double pdcamount = getTotalBalancepdc();
        usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
        String usedcrlimit = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", usedcreditlimit);
        if (cusData.getRcs_CreditDays() != null) {
            creditdays = cusData.getRcs_CreditDays();
        }
        String creditAmountStr = cusData.getRcs_TotalCreditLimit();
        double  creditamt = Double.parseDouble(creditAmountStr);
        double availablelimit=creditamt-usedcreditlimit;
        if(availablelimit<0)
            availablelimit=0;

        if(overridetype.equals("CreditLimit")){
            Double totalinvamt = Double.parseDouble(stvTotalAmountValue.trim());
            tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
            credilimit_data[1]=tot;
        }

        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        SalesOrderHeaderTableAdapter.updateCreditlimitOverrideData("", "", overridetype,"");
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
                    .setValues(new String[]{cseID, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), cus_id, type,tot, String.valueOf(availablelimit),creditAmountStr,usedcrlimit,creditdays,LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setSupplementary(type)
                    .setLogfile(true)
                    .start();
        } else {
            // Handle no internet connection
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", OverrideOnlineApprovalTag);
        }


    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype) {

        if(overridetype.equals("Credit Days"))
            overridetype="CreditDays";

        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        double creditlimit=Double.parseDouble(cusData.getRcs_TotalCreditLimit());
        double usedcreditlimit=0;//
        double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
        double cuscreditlimit = creditlimit-gracelimit;
        String number  = stvTotalAmountValue.trim();
        double orderamt=Double.parseDouble(number);
        usedcreditlimit=getTotalBalance();
        double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
        double pdcamount=getTotalBalancepdc();
        usedcreditlimit=usedcreditlimit+usedordercreditlimit+pdcamount;


        if(!isPage.equals("freeSample")) {
            if (overridetype.equals("CreditDays")) {


                SalesOrderHeaderTableAdapter.updateCreditDaysOverrideData(key, pass, overridetype,"");
                if(usedcreditlimit>cuscreditlimit && creditlimit-usedcreditlimit>0){
                    double pending=creditlimit-usedcreditlimit;
                    String message = "Your Credit Limit " + cuscreditlimit +
                            "  Exceeded  .Your have pending   " +pending + "   in Grace Limit";

                    // showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                    CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("message", message);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }


                if (creditlimit < usedcreditlimit + orderamt) {
                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("orderType", currentDocType);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }

            }
        }

        else
        {
            SalesOrderHeaderTableAdapter.updateCreditlimitOverrideData(key,pass,overridetype,"");
        }


        checkLocationPermission();
        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

        progressBar.setCancelable(false);
        progressBar.show();
        long pKey = 0;
        SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
        chmodel.setTransaction_id(transaction_id);

        chmodel.setCus_id(customer_id);
        chmodel.setGeoCode(geoData.getLatLong());
        chmodel.setGeoName(geoData.getAddress());
        chmodel.setOrd_coll_remarks("");//Comment
        chmodel.setGeoCode(geoData.getLatLong());
        chmodel.setGeoName(geoData.getAddress());
        chmodel.setSubTotal(stvSubTotal.trim());
        chmodel.setVat(stvVat.trim());
        chmodel.setTotalAmount(stvTotalAmountValue.trim());
        chmodel.setPayment_type(payment_type);
        chmodel.setType(currentDocType);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            chmodel.setMode(Variables.ONLINE);
        } else {
            chmodel.setMode(Variables.OFFLINE);
        }
        if ((isPage.equals("edit"))||(isPage.equals("draft"))){
            SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
            SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
        }
        chmodel.setMustSellId(LoginSharedPref.getMustSellId());
        pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);

        if (pKey > 0) {
            collection_details.clear();
            collection_details = TemporaryOrderRequestTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);
            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            Double grandtotalline =0.0;
            Double grandvatline =0.0;
            for (int i = 0; i < collection_details.size(); i++) {
                if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                    SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                    if (isNullOrEmpty(collection_details.get(i).getCasePrice())) {
                        collection_details.get(i).setCasePrice("0");
                    }
                    if (isNullOrEmpty(collection_details.get(i).getPiecePrice())) {
                        collection_details.get(i).setPiecePrice("0");
                    }

                    list.setH_uom_price(collection_details.get(i).getCasePrice());
                    list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                    list.setH_uom_qty(collection_details.get(i).getCaseQty());
                    list.setL_uom_qty(collection_details.get(i).getPieceQty());
                    list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                    list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                    list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                    list.setL_uom_upc(collection_details.get(i).getLowerUpc());

                    Double totalline = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                            (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));



                    grandtotalline=grandtotalline+totalline;
                    //list.setLineTotal(collection_details.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));



                    //list.setLineTotal(collection_details.get(i).getLineTotal());
                    list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                    list.setCatId(collection_details.get(i).getCatId());
                    list.setSubCatId(collection_details.get(i).getSubCatID());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(),collection_details.get(i).getSelectedHigherUom(), customer_id, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(),collection_details.get(i).getSelectedLowerUom(), customer_id, payment_type));
                    list.setDiscount(0.00);
                    if(isPage.equals("freeSample")){
                        list.setType("FG");}else{list.setType("OR");}
                    //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                    if(collection_details.get(i).getIsVatEnabled().equals("Y")) {
                        list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                    }
                    else
                    {
                        list.setVatPercent("0.00");
                    }
                    double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline) );
                    grandvatline = grandvatline + vatline;
//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                    list.setUpc(collection_details.get(i).getUpc());
                    list.setHigherSpclPriceId(collection_details.get(i).getHigherSpclPriceId());
                    list.setLowerSpclPriceId(collection_details.get(i).getLowerSpclPriceId());
                    model.add(list);
                }
            }
            SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
            String subt=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotalline) + " ");
            String vatt=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandvatline) + " ");
            String totalt=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandvatline+grandtotalline) + " ");

            SalesOrderHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt),Double.parseDouble(subt),Double.parseDouble(totalt));

            if(logFile != null) {
                logFile.generateHeadLineLog("Order Request data");
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                logFile.generateKeyValueLog("Remark", "");//Comment
                logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                logFile.generateKeyValueLog("Vat", stvVat.trim());
                logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty" ;
                logFile.generateValueLog(head);
                for (int i = 0; i < collection_details.size(); i++) {
                    if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                        String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                        logFile.generateValueLog(value);
                    }
                }
            }

            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();


            if(cusData.getIs_order_promo().toString().equals("Y")) {

                getPromotiondata();
                if(pomotionList.size()>0) {
                    Intent intent = new Intent(CollectionDetailActivity.this, PromotionReviewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("header_id", String.valueOf(pKey));
                    intent.putExtra("isPage", isPage);
                    //intent.putExtra("comments", comments);
                    if (isPage.equals("edit")) {
                        Log.d("rem", comments);
                        intent.putExtra("comments", comments);
                    }
                    intent.putExtra("routeType", "OR");
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("pKey", headId);
                    intent.putExtra("Type",currentDocType);
                    if (isPage.equals("recent")) {
                        intent.putExtra("ordNumber",ordNumber);
                    } else {
                        intent.putExtra("orderNumber",orderNumber);
                    }

                    startActivity(intent);
                    finish();
                }
                else
                {
                    Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", headId);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", currentDocType);
                    intent.putExtra("header_id", String.valueOf(pKey));
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    startActivity(intent);
                    finish();
                }
            }
            else {
                Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                intent.putExtra("customer_id", customer_id);
                intent.putExtra("pKey", headId);
                intent.putExtra("isPage", isPage);
//                intent.putExtra("Type", orderType);
                intent.putExtra("Type", currentDocType);

                intent.putExtra("header_id", String.valueOf(pKey));
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("collectionNumber", "");
                if (isPage.equals("edit")) {
                    intent.putExtra("remarks", comments);
                }
                intent.putExtra("List", "0");
                startActivity(intent);
                finish();


            }

        }
        progressBar.dismiss();

    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype,String ooa_id)
    {
        if(overridetype.equals("Credit Days"))
            overridetype="CreditDays";


        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        double creditlimit=Double.parseDouble(cusData.getRcs_TotalCreditLimit());
        double usedcreditlimit=0;//
        double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
        double cuscreditlimit = creditlimit-gracelimit;
        String number  = stvTotalAmountValue.trim();
        double orderamt=Double.parseDouble(number);
        usedcreditlimit=getTotalBalance();
        double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
        double pdcamount=getTotalBalancepdc();
        usedcreditlimit=usedcreditlimit+usedordercreditlimit+pdcamount;


        if(!isPage.equals("freeSample")) {
            if (overridetype.equals("CreditDays")) {


                SalesOrderHeaderTableAdapter.updateCreditDaysOverrideData(key, pass, overridetype,ooa_id);
                if(usedcreditlimit>cuscreditlimit && creditlimit-usedcreditlimit>0){
                    double pending=creditlimit-usedcreditlimit;
                    String message = "Your Credit Limit " + cuscreditlimit +
                            "  Exceeded  .Your have pending   " +pending + "   in Grace Limit";

                    // showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
                    CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("message", message);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }


                if (creditlimit < usedcreditlimit + orderamt) {
                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("orderType", currentDocType);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }

            }
        }

        else
        {
            SalesOrderHeaderTableAdapter.updateCreditlimitOverrideData(key,pass,overridetype,ooa_id);
        }


        checkLocationPermission();
        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

        progressBar.setCancelable(false);
        progressBar.show();
        long pKey = 0;
        SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
        chmodel.setTransaction_id(transaction_id);

        chmodel.setCus_id(customer_id);
        chmodel.setGeoCode(geoData.getLatLong());
        chmodel.setGeoName(geoData.getAddress());
        chmodel.setOrd_coll_remarks("");//Comment
        chmodel.setGeoCode(geoData.getLatLong());
        chmodel.setGeoName(geoData.getAddress());
        chmodel.setSubTotal(stvSubTotal.trim());
        chmodel.setVat(stvVat.trim());
        chmodel.setTotalAmount(stvTotalAmountValue.trim());
        chmodel.setPayment_type(payment_type);
        chmodel.setType(currentDocType);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            chmodel.setMode(Variables.ONLINE);
        } else {
            chmodel.setMode(Variables.OFFLINE);
        }
        if ((isPage.equals("edit"))||(isPage.equals("draft"))){
            SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
            SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
        }
        chmodel.setMustSellId(LoginSharedPref.getMustSellId());
        chmodel.setOoa_id(ooa_id);
        pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);

        if (pKey > 0) {
            collection_details.clear();
            collection_details = TemporaryOrderRequestTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);
            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            Double grandtotalline =0.0;
            Double grandvatline =0.0;
            for (int i = 0; i < collection_details.size(); i++) {
                if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                    SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());

                    if (isNullOrEmpty(collection_details.get(i).getCasePrice())) {
                        collection_details.get(i).setCasePrice("0");
                    }

                    if (isNullOrEmpty(collection_details.get(i).getPiecePrice())) {
                        collection_details.get(i).setPiecePrice("0");
                    }
                    list.setH_uom_price(collection_details.get(i).getCasePrice());
                    list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                    list.setH_uom_qty(collection_details.get(i).getCaseQty());
                    list.setL_uom_qty(collection_details.get(i).getPieceQty());
                    list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                    list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                    list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                    list.setL_uom_upc(collection_details.get(i).getLowerUpc());

                    Double totalline = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                            (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));



                    grandtotalline=grandtotalline+totalline;
                    //list.setLineTotal(collection_details.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));



                    //list.setLineTotal(collection_details.get(i).getLineTotal());
                    list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                    list.setCatId(collection_details.get(i).getCatId());
                    list.setSubCatId(collection_details.get(i).getSubCatID());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(),collection_details.get(i).getSelectedHigherUom(), customer_id, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(collection_details.get(i).getCld_itm_id(),collection_details.get(i).getSelectedLowerUom(), customer_id, payment_type));
                    list.setDiscount(0.00);
                    if(isPage.equals("freeSample")){
                        list.setType("FG");}else{list.setType("OR");}
                    //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                    if(collection_details.get(i).getIsVatEnabled().equals("Y")) {
                        list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                    }
                    else
                    {
                        list.setVatPercent("0.00");
                    }
                    double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * totalline) );
                    grandvatline = grandvatline + vatline;
//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                    list.setUpc(collection_details.get(i).getUpc());
                    list.setHigherSpclPriceId(collection_details.get(i).getHigherSpclPriceId());
                    list.setLowerSpclPriceId(collection_details.get(i).getLowerSpclPriceId());
                    model.add(list);
                }
            }
            SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
            String subt=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandtotalline) + " ");
            String vatt=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandvatline) + " ");
            String totalt=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", grandvatline+grandtotalline) + " ");

            SalesOrderHeaderTableAdapter.updateHeaderAmount(Double.parseDouble(vatt),Double.parseDouble(subt),Double.parseDouble(totalt));

            if(logFile != null) {
                logFile.generateHeadLineLog("Order Request data");
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                logFile.generateKeyValueLog("Remark", "");//Comment
                logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                logFile.generateKeyValueLog("Vat", stvVat.trim());
                logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty" ;
                logFile.generateValueLog(head);
                for (int i = 0; i < collection_details.size(); i++) {
                    if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                        String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                        logFile.generateValueLog(value);
                    }
                }
            }

            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();


            if(cusData.getIs_order_promo().toString().equals("Y")) {

                getPromotiondata();
                if(pomotionList.size()>0) {
                    Intent intent = new Intent(CollectionDetailActivity.this, PromotionReviewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("header_id", String.valueOf(pKey));
                    intent.putExtra("isPage", isPage);
                    //intent.putExtra("comments", comments);
                    if (isPage.equals("edit")) {
                        Log.d("rem", comments);
                        intent.putExtra("comments", comments);
                    }
                    intent.putExtra("routeType", "OR");
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("pKey", headId);
                    intent.putExtra("Type",currentDocType);

                    if (isPage.equals("recent")) {
                        intent.putExtra("ordNumber",ordNumber);
                    } else {
                        intent.putExtra("orderNumber",orderNumber);
                    }

                    startActivity(intent);
                    finish();
                }
                else
                {
                    Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", headId);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", currentDocType);
                    intent.putExtra("header_id", String.valueOf(pKey));
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    startActivity(intent);
                    finish();
                }
            }
            else {
                Intent intent = new Intent(CollectionDetailActivity.this, CollectionSummaryActivity.class);

                intent.putExtra("customer_id", customer_id);
                intent.putExtra("pKey", headId);
                intent.putExtra("isPage", isPage);
//                intent.putExtra("Type", orderType);
                intent.putExtra("Type", currentDocType);

                intent.putExtra("header_id", String.valueOf(pKey));
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("collectionNumber", "");

                if (isPage.equals("edit")) {
                    intent.putExtra("remarks", comments);
                }
                intent.putExtra("List", "0");
                startActivity(intent);
                finish();


            }

        }
        progressBar.dismiss();

    }

    @Override
    public void garceAlert(String cus_id, String key, String pass, String overridetype, String totalinvamtnew, String cuscreditdays, String creditlimitdays, String usedcreditlimit, String cuscreditlimit, String creditlimit, String orderamt,String  totalinvamttopaid) {

    }

    @Override
    public void StartSuccessful(String cus_id, String transaction_Id, String startType, ArrayList<ReasonModel> reasonModel, String key, String pass,ArrayList<ReasonModel> reasonModel2) {

    }

    @Override
    public void ExitSuccessful(String cus_id, String transaction_Id) {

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

    public String ApprovalOverRide( long cuscreditdays, long creditlimitdays, double usedcreditlimit, double cuscreditlimit, double creditlimit, double orderamt) {
        String apprVariables ="";

        if (CheckDueDays(creditlimitdays)) {

            if (!apprVariables.isEmpty()) apprVariables += ", ";
            apprVariables += "CreditDays";


        }


        if (creditlimit < usedcreditlimit + orderamt) {
            if (!apprVariables.isEmpty()) apprVariables += ", ";
            apprVariables += "CreditLimit";

        }




        return apprVariables;
    }
    public static boolean isNullOrEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }
    private double safeParseDouble(String value) {
        if (value == null) return 0.0;
        value = value.trim();
        if (value.isEmpty() || value.equals(".")) return 0.0;
        return Double.parseDouble(value);
    }
}