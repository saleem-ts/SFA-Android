package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import androidx.appcompat.widget.PopupMenu;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.product.sfa.customer.customeroperation.customerprofile.NewCustomerProfileActivity;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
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
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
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

import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;

import com.product.sfa.customer.customeroperation.customerprofile.CustomerItemListActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryCommentDialogFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.SalesItemListActivity;

import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.promotionreview.PromotionReviewActivity;
import com.product.sfa.promotion.PromotionListNewActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempSerialSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedSalesReqTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.RouteDataResult;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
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

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.GetMustSellApprovalStatusKeys;
import static com.product.sfa.utils.volley.Constants.GetMustSellApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetMustSellApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.PostMustSellApprovalKeys;
import static com.product.sfa.utils.volley.Constants.PostMustSellApprovalPHP;
import static com.product.sfa.utils.volley.Constants.PostMustSellApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateDataKeys;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdatePHP;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateTag;
public class SalesActivity extends AppCompact implements SalesListener,MustSellListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,PriceChangeListener,
        CustomAlertDialogOld.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();

    public ProgressBar progressBar, progressBarNew;
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot, ivMenu;
    Button btnProceed, btnSendForApproval;
    RelativeLayout rl_title, rlFilterCollection, rlFooter, rlBack, rlRefresh, rlItemSummary;
    EditText etSearch;
    int mustsellitemcount = 0;
    int acheivedno = 0;
    double saleAmt;
    boolean qtychanged = false;
    boolean userSelectCategory = false;
    boolean userSelectSubCategory = false;
    String pKey = "0", ZeroQtyItemName = "";
    String priceChangeId = "";
    LinearLayout liDivider;
    TextView tv_Count,tvActivityTitle, tvSubTotal, tvVat, tvTotalAmount, tvLineTotal, tvNoData, tvOrdQtyLabel, tvPriceOD, tvQtyOD, tvPriceLabel, tvQtyLabel;
    View albView;
    String Type, customer_id, transaction_id, isPage = "", collectionNumber = "", comments = "", headId, dlnId, delNo, headIdRecent, salID, payment_type;
    String clrID, recentType = "", isApproved = "N", batchCaseQty = "", batchPieceQty = "", batchHuom = "", batchLuom = "", batchIndex = "";
    ;
    Handler handler = new Handler();
    CustomerDataModel cusData;
    LinearLayout ll_must_sell, ll_fore_casted,li_FreqBoughtItem,ll_promotion;
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();

    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details_must_sell = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> temp_sales_details = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_detailsFG = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> sales_header = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    private SalesAdapter salesItemsAdapter;
    private FusedLocationProviderClient client;
    private LogFile logFile;
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    //filter
//    DrawerLayout dl_filter;
//    View filter_layout;
//    ImageView ivFilterClose;
//    RecyclerView rvFilterByCategory;
//    String flag = "0";
//    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
//    private ArrayList<CategoryDataModel> cat_list = new ArrayList<>();
//    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
//    private ArrayList<SubCategoryDataModel> subCat_list = new ArrayList<>();
//    private FilterByCategoryAdapter filterByCategoryAdapter;
//    TextView tvClearAll, tvApplyFilter;

    String stvSubTotal, stvVat, stvTotalAmount,mustSellApprovalStatus="";
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    ImageView iv_forcaste, iv_must_sell,ivFrqBoughtItems,iv_promotion;
    TextView tv_must_sell, tv_forcaste;
    int Unselected_mus_sell = 0;
    int Unselected_fore_cast = 0;
    int Unselected_promotion = 0, Unselected_frequentlyBought =0;

    String TransID = "";
    String allocation = "Y";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            CustomerItemsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            SuggestedSalesReqTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            StockTableAdapter.init(this);
            LocationTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RecentOrdersTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RecentSalesTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            RouteTableAdapter.init(this);
            PriceChangeApprovalStatusTableAdapter.init(this);
            CusMapHeaderTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            SalesBatchTableAdapter.init(this);
            TemporarySalesBatchTableAdapter.init(this);
            FreeGoodTempBatchAdapter.init(this);
            FreeGoodTempPromoTableAdapter.init(this);
            PriceChangeTempOrderTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            FGValueTempTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            TemporarySalesBatchTableAdapter.deleteBatchTable();
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_sales);

            getIntentValues();
            cast();

            initValuesToViews();
            initCustomerRecyclerView("");
            setCategorySpinner();
            FGValueTempTableAdapter.deletePromoRangeData();
//        getCustomerARDataFromDB(customer_id);
//        getCategoryData();
//        getSubCategoryData();
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                listener();
            }
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
            setLocationListener();
            if (isPage.equals("orderDelivery")) {
                ll_fore_casted.setVisibility(View.GONE);
                ll_must_sell.setVisibility(View.GONE);
            } else {
                if (isPage.equals("suggestedSales")) {
                    ll_fore_casted.setVisibility(View.VISIBLE);
                } else {
                    ll_fore_casted.setVisibility(View.GONE);
                }
                ll_must_sell.setVisibility(View.VISIBLE);
            }

            int mus_sell_is = CusMapHeaderTableAdapter.IsMustsellItemExits(customer_id);
            if (mus_sell_is == 0) {
                ll_must_sell.setVisibility(View.GONE);
            }
            int fore_cast_is = SuggestedSalesReqTableAdapter.IsForecastItemExits(customer_id);
            if (fore_cast_is == 0) {
                ll_fore_casted.setVisibility(View.GONE);
            }

            String value =CustomerTableAdapter.getFrequentlyBoughtitems(customer_id);

            if(value.equals("Y")){
                li_FreqBoughtItem.setVisibility(View.VISIBLE);
            }else {
                li_FreqBoughtItem.setVisibility(View.GONE);
            }

            int prmoValue =PromotionTableAdapter.getPromotionCountByCustomerId(customer_id);

            if(prmoValue > 0){
                ll_promotion.setVisibility(View.VISIBLE);
            }else {
                ll_promotion.setVisibility(View.GONE);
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
    protected void onResume() {
        super.onResume();
        try {
            getcustomerdata(1, "normal");
            String approvalNeeded = "N";
            if (isApproved.equals("N")) {
//                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (CustomerTableAdapter.getPriceChangeFlag(customer_id).equals("Y")) {
                    if (PriceChangeTempTableAdapter.IsPriceChange() > 0) {
                        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                        list = TemporarySalesRequestTableAdapter.getDataForPriceChangeCheck();
                        for (int i = 0; i < list.size(); i++) {
                            if (PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()) > 0) {
                                approvalNeeded = "Y";
                                break;
                            } else if (PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()) > 0) {
                                approvalNeeded = "Y";
                                break;
                            } else {
                                approvalNeeded = "N";
                            }
                        }

                        if (approvalNeeded.equals("Y")) {
                            btnProceed.setVisibility(View.GONE);
                            btnSendForApproval.setVisibility(View.VISIBLE);
                        } else {
                            btnProceed.setVisibility(View.VISIBLE);
                            btnSendForApproval.setVisibility(View.GONE);
                        }

                    } else {
                        btnProceed.setVisibility(View.VISIBLE);
                        btnSendForApproval.setVisibility(View.GONE);
                    }
                } else {
                    btnProceed.setVisibility(View.VISIBLE);
                    btnSendForApproval.setVisibility(View.GONE);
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
            FilterTableAdapter.clearAllFiltersForPage("sales");
            if (PriceChangeApprovalStatusTableAdapter.IsPriceChangeApproved() > 0) {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change_approval), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                }
            } else if (PriceChangeTempTableAdapter.IsPriceChangeApproved() > 0) {
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (cusData.getRcs_enable_price_change().equals("Y")) {
//                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                } else {
                    if (isDataChangeInAddNew()) {
//                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                        }
                    } else {
//                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                        }
                    }
                }
            } else if (isDataChangeInAddNew()) {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                }
            } else {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//        if (isDataChangeInAddNew()) {
//            if (languageManager.getLang().equals("en")) {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_you_want_to_discard_changes_sales), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_you_want_to_discard_changes_sales), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//            }
//        } else {
//            if (languageManager.getLang().equals("en")) {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//            }
//        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            isPage = getIntent().getStringExtra("isPage");
            payment_type = getIntent().getStringExtra("payment_type");
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
                headIdRecent = getIntent().getStringExtra("headIdRecent");
                recentType = getIntent().getStringExtra("recent_type");
            }
            Type = getIntent().getStringExtra("Type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        isPage = savedInstanceState.getString("isPage");
        payment_type = savedInstanceState.getString("payment_type");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
            headIdRecent = savedInstanceState.getString("headIdRecent");
            recentType = savedInstanceState.getString("recent_type");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("payment_type", payment_type);
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
            outState.putString("headIdRecent", headIdRecent);
            outState.putString("recent_type", recentType);
        }
    }

    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(SalesActivity.this, categoryList);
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
            subCatList.clear();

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

            subCatAdapter = new SpinnerAdapter(SalesActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private boolean getOrderDeliveryQtychange() {
        try {

            recent_list.clear();
            recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsWithoutStock(salID);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        if (sales_details.size() != recent_list.size()) {
            return true;
        }
        for (int i = 0; i < recent_list.size(); i++) {
            for (int j = 0; j < sales_details.size(); j++) {
                if (sales_details.get(j).getCld_itm_id().equals(recent_list.get(i).getCld_itm_id())) {
                    String hupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                    String lupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                    String csqty = recent_list.get(i).getCaseQty();
                    String pcqty = recent_list.get(i).getPieceQty();

                    int total = Integer.parseInt(hupc) * Integer.parseInt(csqty) + Integer.parseInt(lupc) * Integer.parseInt(pcqty);
                    String newcsqty = sales_details.get(i).getCaseQty();
                    String newpcqty = sales_details.get(i).getPieceQty();
                    String newhupc = RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedHigherUom());
                    String newlupc = RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedLowerUom());
                    int newtotal = Integer.parseInt(newhupc) * Integer.parseInt(newcsqty) + Integer.parseInt(newlupc) * Integer.parseInt(newpcqty);

                    if (newtotal != total) {
                        return true;
                    }
//                    if (!newcsqty.equals(csqty) || !newpcqty.equals(pcqty)) {
//                        return true;
//                    }

                }
            }
        }

        return false;
    }


    private void AddOrderDeliveryDataFG(long headerkey) {
        try {
            recent_list.clear();
            sales_detailsFG.clear();
            SalesTransactionDetailTableAdapter.deleteCollectionForFG(headerkey);
            recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsFG(salID);
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
            for (int i = 0; i < recent_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setCld_clr_id(String.valueOf(headerkey));
                model.setItm_code(recent_list.get(i).getItm_code());
                model.setItm_name(recent_list.get(i).getItm_name());
                model.setItm_name_arabic(recent_list.get(i).getItmNameArabic());
                model.setCaseQty(recent_list.get(i).getSale_h_uom_qty());
                model.setPieceQty(recent_list.get(i).getSale_l_uom_qty());
                model.setH_uom_qty(recent_list.get(i).getSale_h_uom_qty());
                model.setL_uom_qty(recent_list.get(i).getSale_l_uom_qty());
                model.setTransactionType("FG");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setUpc(recent_list.get(i).getUpc());
                String enabled = recent_list.get(i).getIsVat();
                //if (enabled.equals("")) {
                //    model.setIsVatEnabled("Y");
                //} else {
                model.setIsVatEnabled(enabled);
                //}
                int upc = 1;
                int qty = Integer.parseInt(recent_list.get(i).getStockquantity());
                int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(recent_list.get(i).getCld_itm_id(), "'FC','FG'"));
                qty = qty - saleqty;


//            higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(recent_list.get(i).getCld_itm_id(), qty);
//            String HigherUOMname = higheruomlist.get(0).getUomName();
//            higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//            int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//            loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(recent_list.get(i).getCld_itm_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//            String LowerUOMname = loweruomlist.get(0).getUomName();
//            loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//            int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(recent_list.get(i).getCld_itm_id()));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];


                model.setCaseVanStock(String.valueOf(higheruomqty));
                model.setPieceVanStock(String.valueOf(hloweruomqty));
                model.setH_uom_id(recent_list.get(i).getSale_h_uom_id());
                model.setL_uom_id(recent_list.get(i).getSale_l_uom_id());
                model.setTotalpcs(String.valueOf(qty));
                model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                model.setCatID(recent_list.get(i).getCatID());
                model.setSubCatID(recent_list.get(i).getSubCatId());
                model.setSpec(RouteItemsTableAdapter.getSpec(recent_list.get(i).getCld_itm_id()));

                model.setSortOrder(Integer.parseInt("0"));
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salID, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id(), recent_list.get(i).getSale_l_uom_id(), payment_type, recent_list.get(i).getSalCusId()));
                model.setSelectedHigherUom(recent_list.get(i).getSale_h_uom_qty());
                model.setSelectedLowerUom(recent_list.get(i).getSale_l_uom_qty());
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id()));
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_l_uom_id()));
                model.setLineTotal("0.00");
                model.setVatPercent("0.00");
                model.setH_uom_price("0.00");
                model.setL_uom_price("0.00");
                String hupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                String lupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                String hqty = recent_list.get(i).getCaseQty();
                String lqty = recent_list.get(i).getPieceQty();
                int tot = Integer.parseInt(hupc) * Integer.parseInt(hqty) +
                        Integer.parseInt(lupc) * Integer.parseInt(lqty);
                model.setOdd_TotalQty(String.valueOf(tot));
                model.setElgretcaseQty("0");
                model.setElgretpieceQty("0");

                model.setTotalpcs(String.valueOf(qty));
                model.setVatPercent("0.00");
                model.setDiscount_od(recent_list.get(i).getDiscount_od());
                model.setSubtotal_od(recent_list.get(i).getSubtotal_od());
                model.setVatamount_od(recent_list.get(i).getVatamount_od());
                model.setIsPriceChange("N");
                model.setRet_Invoice_No("0");
                sales_detailsFG.add(model);
            }

            SalesTransactionDetailTableAdapter.insertAllSalesDetails(sales_detailsFG);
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
                sales_details.clear();
                mustsellitemcount = 0;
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


//        recent_list.clear();
            //recent_list = RecentSalesTableAdapter.getRecentSalesItemsNew(salID, customer_id);
//        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
//        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
//        int higheruom = 1;
//        int loweruom = 1;
//
//        ArrayList<SalesDetailDataModel> modelTempNew = new ArrayList<>();
//        for (int j = 0; j < recent_list.size(); j++) {
//            SalesDetailDataModel listSales = new SalesDetailDataModel();
//            listSales.setCld_itm_id(recent_list.get(j).getCld_itm_id());
//            listSales.setTransactionType("SL");
//            listSales.setH_uom_price(recent_list.get(j).getCasePrice());
//            listSales.setL_uom_price(recent_list.get(j).getPiecePrice());
//            listSales.setH_uom_qty(recent_list.get(j).getCaseQty());
//            listSales.setL_uom_qty(recent_list.get(j).getPieceQty());
//            listSales.setH_uom_id(recent_list.get(j).getH_uom_id());
//            listSales.setL_uom_id(recent_list.get(j).getL_uom_id());
//            listSales.setH_uom_upc(recent_list.get(j).getH_uom_upc());
//            listSales.setL_uom_upc(recent_list.get(j).getL_uom_upc());
//            listSales.setCatID(recent_list.get(j).getCatID());
//            listSales.setSubCatID(recent_list.get(j).getSubCatId());
//            listSales.setDiscount("0.00");
//            listSales.setOdd_TotalQty("0");
//            listSales.setPrd_image(recent_list.get(j).getPrd_image());
//            listSales.setIsVatEnabled(recent_list.get(j).getIsVat());
//            if(recent_list.get(j).getIsVat().equals("Y")) {
//                listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(j).getCld_itm_id()));
//            }
//            else
//            {
//                listSales.setVatPercent("0.00");
//            }
//            //listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(j).getCld_itm_id()));
//            //listSales.setUpc(recent_list.get(j).getUpc());
//            modelTempNew.add(listSales);
//        }
            //  TemporarySalesRequestTableAdapter.insertAllTempSalesRequest(modelTempNew);
            if (recentType.equals("PV")) {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                //    mustsellitemcount=0;
                list = SalesTransactionDetailTableAdapter.getNewCollectionDetailsFilter_must_sell(salID, count, query, customer_id);//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(list.get(i).getItm_name());
                            // model.setPrd_long_Desc(list.get(i).getpr());
                        } else {
                            model.setItm_name(list.get(i).getItm_name_arabic());
                            //model.setPrd_long_Desc(list.get(i).getPrd_nameArabicdesc());
                        }

                        int qty = Integer.parseInt(list.get(i).getStockqty());
                        int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                        qty = qty - saleqty;
//                    int hupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));
//                    int lupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getSelectedLowerUom()));
//                    int hqty = Integer.parseInt(list.get(i).getCaseQty());
//                    int lqty = Integer.parseInt(list.get(i).getPieceQty());
//                    qty = qty - (hqty * hupc + lqty * lupc);
                        if (qty < 0) {
                            qty = 0;
                        }
                        model.setTotalpcs(String.valueOf(qty));
                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));
                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                        int higheruomqty = Integer.parseInt(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTrans_type("SL");
                        model.setItm_code(list.get(i).getItm_code());
                        model.setPrd_image(list.get(i).getPrd_image());
                        model.setCaseQty(list.get(i).getCaseQty());
                        model.setPieceQty(list.get(i).getPieceQty());
                        model.setCsdelive(list.get(i).getCaseQty());
                        model.setPcdelive(list.get(i).getPieceQty());
                        model.setCld_itm_id(list.get(i).getCld_itm_id());
                        model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                        if (list.get(i).getIsVatEnabled().equals("Y")) {
                            model.setVatPercent(list.get(i).getVatPercent());
                        } else {
                            model.setVatPercent("0.00");
                        }
                        //model.setVatPercent(list.get(i).getVatPercent());
                        model.setSortOrder(list.get(i).getSortOrder());
                        model.setCatID(list.get(i).getCatID());
                        model.setSubCatID(list.get(i).getSubCatID());
                        String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                        if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                            model.setPriceChangeStatus("");
                        } else {
                            model.setPriceChangeStatus(priceChangeStatus);
                        }
                        if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                            model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                        } else {
                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                        }

                        model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                        model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                        model.setLowerUpc(list.get(i).getLowerUpc());
                        model.setHigherUpc(list.get(i).getHigherUpc());
                        model.setIndex(i);
                        model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                        model.setIs_promotion(list.get(i).getIs_promotion());
                        if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                            mustsellitemcount = mustsellitemcount + 1;
                        }
                        if (qty > 0) {
                            sales_details.add(model);
                        }
                    }
                }
            } else {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                // mustsellitemcount=0;
                list = RecentSalesTableAdapter.getRecentSalesItemsNew_must_sell(salID, customer_id, count, query);//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(list.get(i).getItm_name());
                            // model.setPrd_long_Desc(list.get(i).getpr());
                        } else {
                            model.setItm_name(list.get(i).getItm_name_arabic());
                            //model.setPrd_long_Desc(list.get(i).getPrd_nameArabicdesc());
                        }

                        int qty = Integer.parseInt(list.get(i).getStockqty());
                        int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                        qty = qty - saleqty;
//                    int hupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));
//                    int lupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getSelectedLowerUom()));
//                    int hqty = Integer.parseInt(list.get(i).getCaseQty());
//                    int lqty = Integer.parseInt(list.get(i).getPieceQty());
//                    qty = qty - (hqty * hupc + lqty * lupc);
                        if (qty < 0) {
                            qty = 0;
                        }
                        model.setTotalpcs(String.valueOf(qty));
                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));
                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                        int higheruomqty = Integer.parseInt(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTrans_type("SL");
                        model.setItm_code(list.get(i).getItm_code());
                        model.setPrd_image(list.get(i).getPrd_image());
                        model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                        model.setCaseQty(list.get(i).getCaseQty());
                        model.setPieceQty(list.get(i).getPieceQty());
                        model.setCsdelive(list.get(i).getCaseQty());
                        model.setPcdelive(list.get(i).getPieceQty());
                        model.setCld_itm_id(list.get(i).getCld_itm_id());
                        model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                        if (list.get(i).getIsVatEnabled().equals("Y")) {
                            model.setVatPercent(list.get(i).getVatPercent());
                        } else {
                            model.setVatPercent("0.00");
                        }
                        //model.setVatPercent(list.get(i).getVatPercent());
                        model.setSortOrder(list.get(i).getSortOrder());
                        model.setCatID(list.get(i).getCatID());
                        model.setSubCatID(list.get(i).getSubCatID());
                        if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                            model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                        } else {
                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                        }

                        model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                        model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                        model.setLowerUpc(list.get(i).getLowerUpc());
                        model.setHigherUpc(list.get(i).getHigherUpc());
                        model.setIndex(i);
                        model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                        model.setIs_promotion(list.get(i).getIs_promotion());
                        if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                            mustsellitemcount = mustsellitemcount + 1;
                        }
                        if (qty > 0) {
                            sales_details.add(model);
                        }
                    }
                }
//            recent_list.clear();
//            recent_list = RecentSalesTableAdapter.getRecentSalesItemsNew(salID, customer_id);
//            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
//            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
//            int higheruom = 1;
//            int loweruom = 1;
//
//            ArrayList<SalesDetailDataModel> modelTempNew = new ArrayList<>();
//            for (int j = 0; j < recent_list.size(); j++) {
//                SalesDetailDataModel listSales = new SalesDetailDataModel();
//                listSales.setCld_itm_id(recent_list.get(j).getCld_itm_id());
//                listSales.setTransactionType("SL");
//                listSales.setH_uom_price(recent_list.get(j).getCasePrice());
//                listSales.setL_uom_price(recent_list.get(j).getPiecePrice());
//                listSales.setH_uom_qty(recent_list.get(j).getCaseQty());
//                listSales.setL_uom_qty(recent_list.get(j).getPieceQty());
//                listSales.setH_uom_id(recent_list.get(j).getH_uom_id());
//                listSales.setL_uom_id(recent_list.get(j).getL_uom_id());
//                listSales.setH_uom_upc(recent_list.get(j).getH_uom_upc());
//                listSales.setL_uom_upc(recent_list.get(j).getL_uom_upc());
//                listSales.setCatID(recent_list.get(j).getCatID());
//                listSales.setSubCatID(recent_list.get(j).getSubCatId());
//                listSales.setDiscount("0.00");
//                listSales.setOdd_TotalQty("0");
//                listSales.setPrd_image(recent_list.get(j).getPrd_image());
//                listSales.setIsVatEnabled(recent_list.get(j).getIsVat());
//                if(recent_list.get(j).getIsVat().equals("Y")) {
//                    listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(j).getCld_itm_id()));
//                }
//                else
//                {
//                    listSales.setVatPercent("0.00");
//                }
//                //listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(j).getCld_itm_id()));
//                //listSales.setUpc(recent_list.get(j).getUpc());
//                modelTempNew.add(listSales);
//            }
            }


            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            //collection_ItemsAdapter.notifyDataSetChanged();
            salesItemsAdapter.updateList(sales_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getRecentOrdersFilter(String catId, String subCatId, String prdName, int count, String type, int isMustSell ,int isPromotion, int isFrequentlyBought) {
        try {
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            String query = "", query2 = "", query3 = "", query4 = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
//            if (isMustSell == 1) {
//                query2 = " and ot.IsMustSellItem='Y' ";
//                query3 = " and b.IsMustSellItem='Y' ";
//                query4 = " and c.IsMustSellItem='Y' ";
//            }
            // Must Sell filter
            if (isMustSell == 1) {
                query2 += " AND ot.IsMustSellItem='Y' ";
                query3 += " AND b.IsMustSellItem='Y' ";
                query4 += " AND c.IsMustSellItem='Y' ";
            }

// Promotion filter
            if (isPromotion == 1) {
                query2 += " AND IFNULL(promotion,'0') <> '0' ";
                query3 += " AND IFNULL(promotion,'0') <> '0' ";
            }

// Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query2 += " AND IsFrequentlyBought='1' ";
                query3 += " AND IsFrequentlyBought='1' ";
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
            if (recentType.equals("PV")) {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                //list = SalesTransactionDetailTableAdapter.getNewCollectionDetailsFilter(salID, count, query, customer_id);//headIdRecent
                list = SalesTransactionDetailTableAdapter.getNewCollectionDetailsNew(salID, count, query, customer_id, payment_type, query2, query3);//headIdRecent
                tv_Count.setText(String.valueOf(SalesTransactionDetailTableAdapter.getNewCollectionDetailsNewCount(salID, count, query, customer_id, payment_type, query2, query3)));//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }
                    model.setItmId(list.get(i).getCld_itm_id());
                    model.setCaseVanStock(list.get(i).getH_van_stock());
                    model.setPieceVanStock(list.get(i).getL_van_stock());
                    model.setHuomname(list.get(i).getH_uom_name());
                    model.setLuomname(list.get(i).getL_uom_name());
                    model.setTotalpcs(list.get(i).getStockqty());
                    model.setTrans_type("SL");
                    model.setItm_code(list.get(i).getItm_code());
                    model.setPrd_image(list.get(i).getPrd_image());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setCsdelive(list.get(i).getCaseQty());
                    model.setPcdelive(list.get(i).getPieceQty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());


                    model.setCaseQty(list.get(i).getH_uom_Qty());
                    model.setPieceQty(list.get(i).getL_uom_Qty());
                    model.setCsdelive(list.get(i).getH_uom_Qty());
                    model.setPcdelive(list.get(i).getL_uom_Qty());
//                    model.setCaseVanStock(list.get(i).getH_van_stock());
//                    model.setPieceVanStock(list.get(i).getL_van_stock());
                    if (list.get(i).getWeighingItem().equals("Y")) {
                        model.setCaseVanStock(list.get(i).getH_van_stock());
                        model.setPieceVanStock(list.get(i).getL_van_stock());
                    } else {
                        if (Double.parseDouble(list.get(i).getH_van_stock()) > 0) {
                            model.setCaseVanStock(list.get(i).getH_van_stock().split("\\.")[0]);
                        } else {
                            model.setCaseVanStock(list.get(i).getH_van_stock());
                        }
                        if (Double.parseDouble(list.get(i).getL_van_stock()) > 0) {
                            model.setPieceVanStock(list.get(i).getL_van_stock().split("\\.")[0]);
                        } else {
                            model.setPieceVanStock(list.get(i).getL_van_stock());
                        }
                    }
                    model.setHuomname(list.get(i).getH_van_uom_name());
                    model.setLuomname(list.get(i).getL_van_uom_name());
                    model.sethUomName(list.get(i).getH_uom_name());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());
                    model.setL_van_upc(list.get(i).getL_van_Upc());
                    model.setH_van_upc(list.get(i).getH_van_Upc());

                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setSortOrder(list.get(i).getSortOrder());
                    model.setCatID(list.get(i).getCatID());
                    model.setSubCatID(list.get(i).getSubCatID());
                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                    model.sethUomName(list.get(i).getH_uom_name());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());
                    model.setIndex(i);
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(list.get(i).getIs_promotion());
                    model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }

                    if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0) {
                        if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                            model.setIsPriceChange("Y");
                        } else {
                            model.setIsPriceChange("N");
                        }
                        if (priceChangeStatus.equals("R")) {
                            model.setCasePrice(list.get(i).getCasePrice());
                            model.setPiecePrice(list.get(i).getPiecePrice());
                        } else {
                            model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));
                            try {
                                model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedLowerUom()));
                            } catch (Exception ex) {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));

                            }
                        }
                    } else {
                        model.setIsPriceChange("N");
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                    }

                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    model.setWeighing_item(list.get(i).getWeighingItem());
                    try {
                        boolean isQtyEntered = false;

                        if ("Y".equalsIgnoreCase(model.getWeighing_item())) {

                            // ✅ Decimal qty for weighing items
                            double cs = toDouble(model.getCaseQty());
                            double pc = toDouble(model.getPieceQty());

                            isQtyEntered = (cs > 0 || pc > 0);

                        } else {

                            // ✅ Integer qty for normal items
                            int cs = (int) toDouble(model.getCaseQty());
                            int pc = (int) toDouble(model.getPieceQty());

                            isQtyEntered = (cs > 0 || pc > 0);
                        }

                        int batchcount =
                                StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                        boolean isSpecEnabled =
                                "Y".equalsIgnoreCase(model.getSpec());

                        boolean isAutoAllocationAllowed =
                                LoginSharedPref.getRotBatchautoallocation().equals("M")
                                        || (LoginSharedPref.getRotBatchautoallocation().equals("S")
                                        && batchcount == 1);

                        // ✅ FINAL CHECK
                        if (isQtyEntered && isSpecEnabled && isAutoAllocationAllowed && allocation.equals("Y")) {
                            allocateBatchForItem(i, model);
                        }
                    } catch (Exception ignored) {}

                    sales_details.add(model);
                }
            } else {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                //list = RecentSalesTableAdapter.getRecentSalesItemsNew(salID,customer_id,count,query);//headIdRecent
                list = RecentSalesTableAdapter.getRecentSalesDataNew(salID, customer_id, count, query, payment_type, query4, query3);//headIdRecent
                tv_Count.setText(String.valueOf(RecentSalesTableAdapter.getRecentSalesDataNewCount(salID, customer_id, count, query, payment_type, query4, query3)));//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }
//                    model.setCaseVanStock(list.get(i).getH_van_stock());
//                    model.setPieceVanStock(list.get(i).getL_van_stock());
                    if (list.get(i).getWeighingItem().equals("Y")) {
                        model.setCaseVanStock(list.get(i).getH_van_stock());
                        model.setPieceVanStock(list.get(i).getL_van_stock());
                    } else {
                        if (Double.parseDouble(list.get(i).getH_van_stock()) > 0) {
                            model.setCaseVanStock(list.get(i).getH_van_stock().split("\\.")[0]);
                        } else {
                            model.setCaseVanStock(list.get(i).getH_van_stock());
                        }
                        if (Double.parseDouble(list.get(i).getL_van_stock()) > 0) {
                            model.setPieceVanStock(list.get(i).getL_van_stock().split("\\.")[0]);
                        } else {
                            model.setPieceVanStock(list.get(i).getL_van_stock());
                        }
                    }
                    model.setHuomname(list.get(i).getH_uom_name());
                    model.setLuomname(list.get(i).getL_uom_name());
                    model.setTotalpcs(list.get(i).getStockqty());
                    model.setTrans_type("SL");
                    model.setItm_code(list.get(i).getItm_code());
                    model.setPrd_image(list.get(i).getPrd_image());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setCsdelive(list.get(i).getCaseQty());
                    model.setPcdelive(list.get(i).getPieceQty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    model.setSortOrder(list.get(i).getSortOrder());
                    model.setCatID(list.get(i).getCatID());
                    model.setSubCatID(list.get(i).getSubCatID());

                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                    model.sethUomName(list.get(i).getH_uom_name());
                    model.setlUomName(list.get(i).getL_uom_name());

                    model.setLowerUpc(list.get(i).getLowerUpc());
                    model.setHigherUpc(list.get(i).getHigherUpc());
                    model.setLowerUpc(list.get(i).getLowerUpc());
                    model.setHigherUpc(list.get(i).getHigherUpc());
                    model.setIndex(i);
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(list.get(i).getIs_promotion());
                    model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }

                    if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0) {
                        if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                            model.setIsPriceChange("Y");
                        } else {
                            model.setIsPriceChange("N");
                        }
                        if (priceChangeStatus.equals("R")) {
                            model.setCasePrice(list.get(i).getCasePrice());
                            model.setPiecePrice(list.get(i).getPiecePrice());
                        } else {
                            model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));
                            try {
                                model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedLowerUom()));
                            } catch (Exception ex) {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));

                            }
                        }
                    } else {
                        model.setIsPriceChange("N");
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                    }
                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    model.setWeighing_item(list.get(i).getWeighingItem());
//                    if(Integer.parseInt(list.get(i).getStockqty()) > 0) {

                    try {
                        boolean isQtyEntered = false;

                        if ("Y".equalsIgnoreCase(model.getWeighing_item())) {

                            // ✅ Decimal qty for weighing items
                            double cs = toDouble(model.getCaseQty());
                            double pc = toDouble(model.getPieceQty());

                            isQtyEntered = (cs > 0 || pc > 0);

                        } else {

                            // ✅ Integer qty for normal items
                            int cs = (int) toDouble(model.getCaseQty());
                            int pc = (int) toDouble(model.getPieceQty());

                            isQtyEntered = (cs > 0 || pc > 0);
                        }

                        int batchcount =
                                StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                        boolean isSpecEnabled =
                                "Y".equalsIgnoreCase(model.getSpec());

                        boolean isAutoAllocationAllowed =
                                LoginSharedPref.getRotBatchautoallocation().equals("M")
                                        || (LoginSharedPref.getRotBatchautoallocation().equals("S")
                                        && batchcount == 1);

                        // ✅ FINAL CHECK
                        if (isQtyEntered && isSpecEnabled && isAutoAllocationAllowed && allocation.equals("Y")) {
                            allocateBatchForItem(i, model);
                        }
                    } catch (Exception ignored) {}

                    sales_details.add(model);
//                    }
//                }
                }
            }


            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            salesItemsAdapter.updateList(sales_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getOffTakeSalesFilter(String catId, String subCatId, String prdName, int count, String type, int isMustSell ,int isPromotion, int isFrequentlyBought) {
        try {
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            String query = "", query2 = "", query3 = "", query4 = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
//            if (isMustSell == 1) {
//                query2 = " and ot.IsMustSellItem='Y' ";
//                query3 = " and b.IsMustSellItem='Y' ";
//                query4 = " and c.IsMustSellItem='Y' ";
//            }
            // Must Sell filter
            if (isMustSell == 1) {
                query2 += " AND ot.IsMustSellItem='Y' ";
                query3 += " AND b.IsMustSellItem='Y' ";
                query4 += " AND c.IsMustSellItem='Y' ";
            }

// Promotion filter
            if (isPromotion == 1) {
                query2 += " AND IFNULL(promotion,'0') <> '0' ";
                query3 += " AND IFNULL(promotion,'0') <> '0' ";
            }

// Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query2 += " AND IsFrequentlyBought='1' ";
                query3 += " AND IsFrequentlyBought='1' ";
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

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            //list = SalesTransactionDetailTableAdapter.getNewCollectionDetailsFilter(salID, count, query, customer_id);//headIdRecent
            list = SalesTransactionDetailTableAdapter.getNewCollectionDetailsNewOfftake("0", count, query, customer_id, payment_type, query2, query3);//headIdRecent
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getItm_name_arabic());
                }
                model.setItmId(list.get(i).getCld_itm_id());

                model.setTotal_qty_new(list.get(i).getTotal_qty_new());
                model.setLastvisitsalesqty(list.get(i).getLastvisitsalesqty());
                model.setOfftakesaleqty(list.get(i).getOfftakesaleqty());

                if(list.get(i).getTotal_qty_new().equals("0"))
                {
                    //

                    if(list.get(i).getWeighingItem().equals("N"))
                    {
                        int finaltotalqty=0;
                        finaltotalqty= Integer.parseInt(list.get(i).getLastvisitsalesqty())-Integer.parseInt(list.get(i).getOfftakesaleqty());
                        if(finaltotalqty<=0)
                        {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                            model.setCsdelive("0");
                            model.setPcdelive("0");
                            model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                            model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                            model.sethUomName(list.get(i).getH_uom_name());
                            model.setlUomName(list.get(i).getL_uom_name());
                            model.setLowerUpc(list.get(i).getL_uom_upc());
                            model.setHigherUpc(list.get(i).getH_uom_upc());
                        }
                        else
                        {

                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(finaltotalqty));
                            int higheruomqty = Integer.parseInt(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];
                            String HigherUOMID = returnArrayH[0];

                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];
                            String LowerUOMID = returnArrayL[0];

                            model.setSelectedHigherUom(list.get(i).getH_uom_id());
                            model.setSelectedLowerUom(list.get(i).getL_uom_id());
                            model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(),HigherUOMID));
                            model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), LowerUOMID));

                            model.sethUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(),HigherUOMID));
                            model.setlUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), LowerUOMID));

                            model.setCaseQty(String.valueOf(higheruomqty));
                            model.setPieceQty(String.valueOf(hloweruomqty));
                            model.setCsdelive(String.valueOf(higheruomqty));
                            model.setPcdelive(String.valueOf(hloweruomqty));
                            model.setSelectedHigherUom(HigherUOMID);
                            model.setSelectedLowerUom(LowerUOMID);
                            //model.sethUomName(HigherUOMname);
                            //model.setlUomName(LowerUOMname);
                            //model.setLowerUpc(list.get(i).getL_uom_upc());
                            //model.setHigherUpc(list.get(i).getH_uom_upc());

//                            int hqty=0;
//                            //int hreminder=0;
//                            try {
//                                hqty = finaltotalqty / Integer.parseInt(list.get(i).getH_uom_upc());
//                                //hreminder=finaltotalqty % Integer.parseInt(list.get(i).getH_uom_upc());
//
//                            }
//                            catch (Exception ex) {
//
//                            }
//                            int lqty=0;
//                            try {
//                                 lqty=finaltotalqty%Integer.parseInt(list.get(i).getL_uom_upc());
//                            }
//                            catch (Exception ex) {
//
//                            }

//                            model.setCaseQty(String.valueOf(hqty));
//                            model.setPieceQty(String.valueOf(lqty));
//                            model.setCsdelive(String.valueOf(hqty));
//                            model.setPcdelive(String.valueOf(lqty));
//                            model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
//                            model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
//                            model.sethUomName(list.get(i).getH_uom_name());
//                            model.setlUomName(list.get(i).getL_uom_name());
//                            model.setLowerUpc(list.get(i).getL_uom_upc());
//                            model.setHigherUpc(list.get(i).getH_uom_upc());
                        }
                    }
                    else
                    {
                        double finaltotalqty=0;
                        finaltotalqty= Double.parseDouble(list.get(i).getLastvisitsalesqty())-Double.parseDouble(list.get(i).getOfftakesaleqty());
                        if(finaltotalqty<=0)
                        {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                            model.setCsdelive("0");
                            model.setPcdelive("0");
                            model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                            model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                            model.sethUomName(list.get(i).getH_uom_name());
                            model.setlUomName(list.get(i).getL_uom_name());
                            model.setLowerUpc(list.get(i).getL_uom_upc());
                            model.setHigherUpc(list.get(i).getH_uom_upc());
                        }
                        else
                        {

                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                            String[] returnArrayH = getQtyDistributionDB(uomList, String.valueOf(finaltotalqty));
                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];
                            String HigherUOMID = returnArrayH[0];

                            String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
                            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];
                            String LowerUOMID = returnArrayL[0];




                            model.setSelectedHigherUom(list.get(i).getH_uom_id());
                            model.setSelectedLowerUom(list.get(i).getL_uom_id());
                            model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(),HigherUOMID));
                            model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), LowerUOMID));

                            model.sethUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(),HigherUOMID));
                            model.setlUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), LowerUOMID));

                            model.setCaseQty(String.valueOf(higheruomqty));
                            model.setPieceQty(String.valueOf(hloweruomqty));
                            model.setCsdelive(String.valueOf(higheruomqty));
                            model.setPcdelive(String.valueOf(hloweruomqty));
                            model.setSelectedHigherUom(HigherUOMID);
                            model.setSelectedLowerUom(LowerUOMID);
                            //model.sethUomName(HigherUOMname);
                            //model.setlUomName(LowerUOMname);
                            //model.setLowerUpc(list.get(i).getL_uom_upc());
                            //model.setHigherUpc(list.get(i).getH_uom_upc());

//                            int hqty=0;
//                            //int hreminder=0;
//                            try {
//                                hqty = finaltotalqty / Integer.parseInt(list.get(i).getH_uom_upc());
//                                //hreminder=finaltotalqty % Integer.parseInt(list.get(i).getH_uom_upc());
//
//                            }
//                            catch (Exception ex) {
//
//                            }
//                            int lqty=0;
//                            try {
//                                 lqty=finaltotalqty%Integer.parseInt(list.get(i).getL_uom_upc());
//                            }
//                            catch (Exception ex) {
//
//                            }

//                            model.setCaseQty(String.valueOf(hqty));
//                            model.setPieceQty(String.valueOf(lqty));
//                            model.setCsdelive(String.valueOf(hqty));
//                            model.setPcdelive(String.valueOf(lqty));
//                            model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
//                            model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
//                            model.sethUomName(list.get(i).getH_uom_name());
//                            model.setlUomName(list.get(i).getL_uom_name());
//                            model.setLowerUpc(list.get(i).getL_uom_upc());
//                            model.setHigherUpc(list.get(i).getH_uom_upc());
                        }
                    }


                }
                else
                {
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setCsdelive(list.get(i).getCaseQty());
                    model.setPcdelive(list.get(i).getPieceQty());
                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                    model.sethUomName(list.get(i).getH_uom_name());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());
                }

                model.setCaseVanStock(list.get(i).getH_van_stock());
                model.setPieceVanStock(list.get(i).getL_van_stock());
                model.setHuomname(list.get(i).getH_uom_name());
                model.setLuomname(list.get(i).getL_uom_name());
                model.setTotalpcs(list.get(i).getStockqty());
                model.setTrans_type("SL");
                model.setItm_code(list.get(i).getItm_code());
                model.setPrd_image(list.get(i).getPrd_image());

                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                model.setIsVatEnabled(list.get(i).getIsVatEnabled());


//                    model.setCaseQty(list.get(i).getH_uom_Qty());
//                    model.setPieceQty(list.get(i).getL_uom_Qty());
//                    model.setCsdelive(list.get(i).getH_uom_Qty());
//                    model.setPcdelive(list.get(i).getL_uom_Qty());
//                    model.setCaseVanStock(list.get(i).getH_van_stock());
//                    model.setPieceVanStock(list.get(i).getL_van_stock());
                if(list.get(i).getWeighingItem().equals("Y")){
                    model.setCaseVanStock(list.get(i).getH_van_stock());
                    model.setPieceVanStock(list.get(i).getL_van_stock());
                }
                else {
                    if(Double.parseDouble(list.get(i).getH_van_stock())>0){
                        model.setCaseVanStock(list.get(i).getH_van_stock().split("\\.")[0]);
                    }
                    else {
                        model.setCaseVanStock(list.get(i).getH_van_stock());
                    }
                    if(Double.parseDouble(list.get(i).getL_van_stock())>0){
                        model.setPieceVanStock(list.get(i).getL_van_stock().split("\\.")[0]);
                    }
                    else {
                        model.setPieceVanStock(list.get(i).getL_van_stock());
                    }
                }
                model.setHuomname(list.get(i).getH_van_uom_name());
                model.setLuomname(list.get(i).getL_van_uom_name());
//                    model.sethUomName(list.get(i).getH_uom_name());
//                    model.setlUomName(list.get(i).getL_uom_name());
//                    model.setLowerUpc(list.get(i).getL_uom_upc());
//                    model.setHigherUpc(list.get(i).getH_uom_upc());
                model.setL_van_upc(list.get(i).getL_van_Upc());
                model.setH_van_upc(list.get(i).getH_van_Upc());

                if (list.get(i).getIsVatEnabled().equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                } else {
                    model.setVatPercent("0.00");
                }
                model.setSortOrder(list.get(i).getSortOrder());
                model.setCatID(list.get(i).getCatID());
                model.setSubCatID(list.get(i).getSubCatID());
//                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
//                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
//                    model.sethUomName(list.get(i).getH_uom_name());
//                    model.setlUomName(list.get(i).getL_uom_name());
//                    model.setLowerUpc(list.get(i).getL_uom_upc());
//                    model.setHigherUpc(list.get(i).getH_uom_upc());
                model.setIndex(i);
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(list.get(i).getIs_promotion());
                model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0) {
                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(list.get(i).getCasePrice());
                        model.setPiecePrice(list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));
                        try {
                            model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedLowerUom()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getSelectedHigherUom()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(list.get(i).getCasePrice());
                    model.setPiecePrice(list.get(i).getPiecePrice());
                }

                if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                model.setWeighing_item(list.get(i).getWeighingItem());
                try {
                    boolean isQtyEntered = false;

                    if ("Y".equalsIgnoreCase(model.getWeighing_item())) {

                        // ✅ Decimal qty for weighing items
                        double cs = toDouble(model.getCaseQty());
                        double pc = toDouble(model.getPieceQty());

                        isQtyEntered = (cs > 0 || pc > 0);

                    } else {

                        // ✅ Integer qty for normal items
                        int cs = (int) toDouble(model.getCaseQty());
                        int pc = (int) toDouble(model.getPieceQty());

                        isQtyEntered = (cs > 0 || pc > 0);
                    }

                    int batchcount =
                            StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                    boolean isSpecEnabled =
                            "Y".equalsIgnoreCase(model.getSpec());

                    boolean isAutoAllocationAllowed =
                            LoginSharedPref.getRotBatchautoallocation().equals("M")
                                    || (LoginSharedPref.getRotBatchautoallocation().equals("S")
                                    && batchcount == 1);

                    // ✅ FINAL CHECK
                    if (isQtyEntered && isSpecEnabled && isAutoAllocationAllowed && allocation.equals("Y")) {
                        allocateBatchForItem(i, model);
                    }
                } catch (Exception ignored) {}
                sales_details.add(model);
            }



            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            salesItemsAdapter.updateList(sales_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getOrderDeliveryDataFilter(String catId, String subCatId, String prdName, int count, String type) {
        try {
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            } else if (!(sales_details.size() >= 50)) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
            if (!prdName.equals("")) {
                query = query + " and (b.prd_name LIKE '%" + prdName + "%' OR b.prd_code LIKE '%" + prdName + "%')";
            }
            if (!catId.equals("0")) {
                query = query + " and b.prd_cat_id = " + catId;
            }
            if (Integer.parseInt(subCatId) > 0) {

                query = query + " and b.prd_sct_id = " + subCatId;

            }


            recent_list.clear();
            recent_list = RecentOrderDeliveryDetailTableAdapter.getDeliverySalesItems(salID);
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;

            ArrayList<SalesDetailDataModel> modelTempNew = new ArrayList<>();
            for (int j = 0; j < recent_list.size(); j++) {
                SalesDetailDataModel listSales = new SalesDetailDataModel();
                listSales.setCld_itm_id(recent_list.get(j).getCld_itm_id());
                listSales.setH_uom_price(recent_list.get(j).getCasePrice());
                listSales.setL_uom_price(recent_list.get(j).getPiecePrice());

                listSales.setH_uom_qty(recent_list.get(j).getCaseQty());
                listSales.setL_uom_qty(recent_list.get(j).getPieceQty());

                //listSales.setHigherSpclPriceId(recent_list.get(j).getH());
                //listSales.setLowerSpclPriceId(recent_list.get(j).getL_uom_id());
                listSales.setH_uom_id(recent_list.get(j).getH_uom_id());
                listSales.setL_uom_id(recent_list.get(j).getL_uom_id());
                listSales.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(recent_list.get(j).getH_uom_id()));
                listSales.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(recent_list.get(j).getH_uom_id()));

                listSales.setH_uom_upc(recent_list.get(j).getH_uom_upc());
                listSales.setL_uom_upc(recent_list.get(j).getL_uom_upc());
                listSales.setCatID(recent_list.get(j).getCatID());
                listSales.setSubCatID(recent_list.get(j).getSubCatId());
                listSales.setPrd_image(recent_list.get(j).getPrd_image());
                listSales.setSpec(RouteItemsTableAdapter.getSpec(recent_list.get(j).getCld_itm_id()));
                listSales.setTransactionType("SL");
                listSales.setDiscount("0.00");
                listSales.setOdd_TotalQty("0");
                listSales.setIsVatEnabled(recent_list.get(j).getIsVat());
                if (recent_list.get(j).getIsVat().equals("Y")) {
                    listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(j).getCld_itm_id()));
                } else {
                    listSales.setVatPercent("0.00");
                }
                listSales.setIs_mus_sell_item(recent_list.get(j).getIs_mus_sell_item());
                //listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(j).getCld_itm_id()));
                //listSales.setUpc(recent_list.get(j).getUpc());
                modelTempNew.add(listSales);
            }
            TemporarySalesRequestTableAdapter.insertAllTempSalesRequest(modelTempNew);
            ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
            list = SalesTransactionDetailTableAdapter.getDeliverySalesItemsFilter(salID, count, query);//headIdRecent
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItmId(list.get(i).getCld_itm_id());
                model.setItm_code(list.get(i).getItm_code());
                model.setItm_name(list.get(i).getItm_name());
                model.setItm_name_arabic(list.get(i).getItmNameArabic());
                model.setCaseQty(list.get(i).getSale_h_uom_qty());
                model.setPieceQty(list.get(i).getSale_l_uom_qty());
                if (list.get(i).getStockquantity().equals("0")) {
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                } else {
                    model.setCaseQty(list.get(i).getSale_h_uom_qty());
                    model.setPieceQty(list.get(i).getSale_l_uom_qty());
                }
                model.setCsdelive(list.get(i).getSale_h_uom_qty());
                model.setPcdelive(list.get(i).getSale_l_uom_qty());
                model.setTrans_type("SL");
                model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                model.setUpc(list.get(i).getUpc());
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                String enabled = list.get(i).getIsVat();
//            if (enabled.equals("")) {
//                model.setIsVatEnabled("Y");
//            } else {
                model.setIsVatEnabled(enabled);
                //  }
                int upc = 1;
                int qty = Integer.parseInt(list.get(i).getStockquantity());
                int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                qty = qty - saleqty;

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];


                model.setCaseVanStock(String.valueOf(higheruomqty));
                model.setPieceVanStock(String.valueOf(hloweruomqty));
                model.setHuomname(HigherUOMname);
                model.setLuomname(LowerUOMname);
                model.setTotalpcs(String.valueOf(qty));
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setCatID(list.get(i).getCatID());
                model.setSubCatID(list.get(i).getSubCatId());
                model.setPrd_image(list.get(i).getPrd_image());

                model.setSortOrder(Integer.parseInt("0"));
                if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                } else {
                    if (list.get(i).getH_uom_id().equals("0")) {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salID, list.get(i).getCld_itm_id(), list.get(i).getH_uom_id(), "0", payment_type, list.get(i).getSalCusId()));
                    } else {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salID, list.get(i).getCld_itm_id(), list.get(i).getH_uom_id(), list.get(i).getL_uom_id(), payment_type, list.get(i).getSalCusId()));

                    }
                }

                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                if (enabled.equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                } else {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(list.get(i).getVatPercent());
                model.setDiscount_od(list.get(i).getDiscount_od());
                model.setSubtotal_od(list.get(i).getSubtotal_od());
                model.setVatamount_od(list.get(i).getVatamount_od());
                model.setIs_mus_sell_item("N");
                model.setIs_promotion("0");
                model.setIndex(i);
                if (PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
                }
                model.setIsPriceChange("N");
                sales_details.add(model);
            }
            // etSearch.setText("");
            // ivClear.setVisibility(View.INVISIBLE);
            salesItemsAdapter.updateList(sales_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            priceCalculation_OD();

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getOrderDeliveryData() {
        try {
            sales_details.clear();
            recent_list.clear();
            recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItems(salID);
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
            for (int i = 0; i < recent_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItmId(recent_list.get(i).getCld_itm_id());
                model.setItm_code(recent_list.get(i).getItm_code());
                model.setItm_name(recent_list.get(i).getItm_name());
                model.setItm_name_arabic(recent_list.get(i).getItmNameArabic());
                model.setCaseQty(recent_list.get(i).getSale_h_uom_qty());
                model.setPieceQty(recent_list.get(i).getSale_l_uom_qty());
                model.setCsdelive(recent_list.get(i).getSale_h_uom_qty());
                model.setPcdelive(recent_list.get(i).getSale_l_uom_qty());
                model.setTrans_type("SL");
                model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id()));
                model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_l_uom_id()));
                model.setUpc(recent_list.get(i).getUpc());
                String enabled = recent_list.get(i).getIsVat();
//            if (enabled.equals("")) {
//                model.setIsVatEnabled("Y");
//            } else {
                model.setIsVatEnabled(enabled);
                // }
                int upc = 1;
                int qty = Integer.parseInt(recent_list.get(i).getStockquantity());
                int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(recent_list.get(i).getCld_itm_id(), "'FC','FG'"));
                qty = qty - saleqty;


//            higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(recent_list.get(i).getCld_itm_id(), qty);
//            String HigherUOMname = higheruomlist.get(0).getUomName();
//            higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//            int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//            loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(recent_list.get(i).getCld_itm_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//            String LowerUOMname = loweruomlist.get(0).getUomName();
//            loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//            int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());


                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(recent_list.get(i).getCld_itm_id()));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];


                model.setCaseVanStock(String.valueOf(higheruomqty));
                model.setPieceVanStock(String.valueOf(hloweruomqty));
                model.setHuomname(HigherUOMname);
                model.setLuomname(LowerUOMname);
                model.setTotalpcs(String.valueOf(qty));
                model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                model.setCatID(recent_list.get(i).getCatID());
                model.setSubCatID(recent_list.get(i).getSubCatId());

                model.setSortOrder(Integer.parseInt("0"));
                if (recent_list.get(i).getSale_l_uom_id().equals("0")) {

                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salID, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id(), "0", payment_type, recent_list.get(i).getSalCusId()));

                } else {
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salID, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id(), recent_list.get(i).getSale_l_uom_id(), payment_type, recent_list.get(i).getSalCusId()));

                }
                model.setSelectedHigherUom(recent_list.get(i).getSale_h_uom_id());
                model.setSelectedLowerUom(recent_list.get(i).getSale_l_uom_id());
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id()));
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_l_uom_id()));
                if (enabled.equals("Y")) {
                    model.setVatPercent(recent_list.get(i).getVatPercent());
                } else {
                    model.setVatPercent("0.00");
                }

                model.setDiscount_od(recent_list.get(i).getDiscount_od());
                model.setSubtotal_od(recent_list.get(i).getSubtotal_od());
                model.setVatamount_od(recent_list.get(i).getVatamount_od());
                sales_details.add(model);
            }

            for (int i = 0; i < sales_details.size(); i++) {
                sales_details.get(i).setIndex(i);
            }
            etSearch.setText("");
            ivClear.setVisibility(View.INVISIBLE);
            priceCalculation_OD();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }
    private String[] getQtyDistributionDB(ArrayList< SpinnerDataModelUOM > uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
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
            pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
            if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                //getRecentData();
                getRecentOrdersFilter(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else if (isPage.equals("orderDelivery")) {

                if (Integer.parseInt(pKey) > 0) {
                    //getNewItems();
                    getEditOrderRequestData_order_delivery(count, "normal", catID, sub_catID, etSearch.getText().toString());
                } else {
                    //getOrderDeliveryData();
                    getOrderDeliveryDataFilter(catID, sub_catID, etSearch.getText().toString(), 1, "normal");
                }
            } else if (Integer.parseInt(pKey) > 0) {
                //getNewItems();
                SalesBatchTableAdapter.UpdateIsCheckedStatus("S", "Y", "FG");
                getEditOrderRequestData(count, "normal", catID, sub_catID, etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);
            } else if (isPage.equals("suggestedSales")) {
                // getCustomerItemsSuggested();
                getCustomerItemsSuggestedFilter(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else if (isPage.equals("offTakeSales")) {
                // getCustomerItemsSuggested();
                getOffTakeSalesFilter(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            } else {
                //getCustomerItems();
                getCustomerDataAddNew(catID, sub_catID, etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }




    private Boolean checkIdExits(String id) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        try {
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getCld_itm_id().equals(id)) {
                return true;
            }
        }
        return false;

//        for (int i = 0; i < sales_details.size(); i++) {
//            if (sales_details.get(i).getCld_itm_id().equals(id)) {
//                return true;
//            }
//        }
//        return false;
    }


    private void getCustomerDataAddNew(String catId, String subCatId, String prdName, int count, String type, int isMustSell,int isPromotion,int isFrequentlyBought) {
        try {
            progressBarNew.setCancelable(false);
            if (!progressBarNew.isShowing()) {
                progressBarNew.show();
            }
//            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

//        if (isMustSell == 1) {
//            query = " b.IsMustSellItem='Y' and c.cus_id in (" + customer_id + ") ";
//        } else {
//            query = "c.cus_id in (" + customer_id + ")";
//        }
//        if (!prdName.equals("")) {
//            query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//        }
//        if (!catId.equals("0")) {
//            query = query + " and a.prd_cat_id = " + catId;
//        }
//        if (Integer.parseInt(subCatId) > 0) {
//            query = query + " and a.prd_sct_id = " + subCatId;
//        }
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("c.cus_id in (" + customer_id + ")");

// ✅ MustSell condition
            if (isMustSell == 1) {
                queryBuilder.append(" AND b.IsMustSellItem='Y'");
            }

// ✅ Promotion condition
            if (isPromotion == 1) {
                queryBuilder.append(" AND PRM.promotion = a.prd_id");
            }

// ✅ FrequentlyBought condition
            if (isFrequentlyBought == 1) {
                queryBuilder.append(" AND d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL");
            }

// ✅ Search filter
            if (!prdName.equals("")) {
                queryBuilder.append(" AND (a.prd_name LIKE '%" + prdName + "%' OR a.prd_code LIKE '%" + prdName + "%')");
            }

// ✅ Category filter
            if (!catId.equals("0")) {
                queryBuilder.append(" AND a.prd_cat_id = " + catId);
            }

// ✅ Subcategory filter
            if (Integer.parseInt(subCatId) > 0) {
                queryBuilder.append(" AND a.prd_sct_id = " + subCatId);
            }

            String query = queryBuilder.toString();
            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllDataNew(count, query, customer_id, payment_type);
            int totalCount = RouteItemsTableAdapter.getAllDataNewCount(count, query, customer_id, payment_type);
            tv_Count.setText((String.valueOf(totalCount)));


            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getItm_name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());

                model.setItmId(item_list.get(i).getPrd_id());
                model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());
                model.setTrans_type("SL");
                String enabled = item_list.get(i).getIsVat();
                model.setIsVatEnabled(enabled);
                if (enabled.equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }

//                model.setCaseQty("0");
//                model.setPieceQty("0");
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());
                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    model.setPieceVanStock(item_list.get(i).getL_van_stock());
                } else {
                    if (Double.parseDouble(item_list.get(i).getH_van_stock()) > 0) {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock().split("\\.")[0]);
                    } else {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    }
                    if (Double.parseDouble(item_list.get(i).getL_van_stock()) > 0) {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock().split("\\.")[0]);
                    } else {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock());
                    }
                }
                model.setHuomname(item_list.get(i).getH_van_uom_name());
                model.setLuomname(item_list.get(i).getL_van_uom_name());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setL_van_upc(item_list.get(i).getL_van_Upc());
                model.setH_van_upc(item_list.get(i).getH_van_Upc());
                model.setTotalpcs(item_list.get(i).getStockquantity());

                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());

                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc("0");

                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setPrd_image(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setRcs_EnableFrequentlyBoughtItems(item_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                // model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_id()));
                model.setSpec(item_list.get(i).getSpec());
                if (model.gethUomName().equals(model.getlUomName())) {
                    model.setlUomName("");
                    model.setLowerUpc("0");
                    model.setPieceQty("0");
                }
                String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_id());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_id()) > 0) {

                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_id(), item_list.get(i).getH_uom_id()));
                        try {
                            model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_id(), item_list.get(i).getL_uom_id()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_id(), item_list.get(i).getH_uom_id()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");

                    model.setCasePrice(item_list.get(i).getCasePrice());
                    if (item_list.get(i).getCasePrice() == (null)) {
                        model.setCasePrice("0");
                    }
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                    if (item_list.get(i).getPiecePrice() == (null)) {
                        model.setPiecePrice("0");
                    }
                }
                model.setWeighing_item(item_list.get(i).getWeighingItem());
                model.setHigherSpclPriceId(item_list.get(i).getH_prh_id());
                model.setLowerSpclPriceId(item_list.get(i).getL_prh_id());
                model.setIndex(i);
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                sales_details.add(model);
            }

            if (sales_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            // salesItemsAdapter.updateList(sales_details);
            salesItemsAdapter.notifyDataSetChanged();
            priceCalculation();
            if (progressBarNew.isShowing()) {
                progressBarNew.dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getCustomerDataAddNewOfftakeSales(String catId, String subCatId, String prdName, int count, String type, int isMustSell,int isPromotion,int isFrequentlyBought) {
        try {
            progressBarNew.setCancelable(false);
            if (!progressBarNew.isShowing()) {
                progressBarNew.show();
            }
//            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

//        if (isMustSell == 1) {
//            query = " b.IsMustSellItem='Y' and c.cus_id in (" + customer_id + ") ";
//        } else {
//            query = "c.cus_id in (" + customer_id + ")";
//        }
//        if (!prdName.equals("")) {
//            query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
//        }
//        if (!catId.equals("0")) {
//            query = query + " and a.prd_cat_id = " + catId;
//        }
//        if (Integer.parseInt(subCatId) > 0) {
//            query = query + " and a.prd_sct_id = " + subCatId;
//        }
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            StringBuilder queryBuilder = new StringBuilder();
            queryBuilder.append("c.cus_id in (" + customer_id + ")");

// ✅ MustSell condition
            if (isMustSell == 1) {
                queryBuilder.append(" AND b.IsMustSellItem='Y'");
            }

// ✅ Promotion condition
            if (isPromotion == 1) {
                queryBuilder.append(" AND PRM.promotion = a.prd_id");
            }

// ✅ FrequentlyBought condition
            if (isFrequentlyBought == 1) {
                queryBuilder.append(" AND d.rcs_EnableFrequentlyBoughtItems='Y' AND FREQ.prd_ID IS NOT NULL");
            }

// ✅ Search filter
            if (!prdName.equals("")) {
                queryBuilder.append(" AND (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')");
            }

// ✅ Category filter
            if (!catId.equals("0")) {
                queryBuilder.append(" AND a.prd_cat_id = " + catId);
            }

// ✅ Subcategory filter
            if (Integer.parseInt(subCatId) > 0) {
                queryBuilder.append(" AND a.prd_sct_id = " + subCatId);
            }

            String query = queryBuilder.toString();
//            item_list.clear();
//            item_list = RouteItemsTableAdapter.getAllDataNew(count, query, customer_id, payment_type);
            RouteDataResult result = RouteItemsTableAdapter.getAllDataNewOfftakesales(count, query, customer_id, payment_type);

            item_list.clear();
            item_list.addAll(result.routeItems);
//        tv_Count.setText((result.totalCount));//
            //   tv_Count.setText(String.valueOf(result.totalCount));


            //   int totalCount = result.totalCount;
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getItm_name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());

                model.setItmId(item_list.get(i).getPrd_id());
                model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());
                model.setTrans_type("SL");
                String enabled = item_list.get(i).getIsVat();
                model.setIsVatEnabled(enabled);
                if (enabled.equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }

//                model.setCaseQty("0");
//                model.setPieceQty("0");
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());
                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    model.setPieceVanStock(item_list.get(i).getL_van_stock());
                } else {
                    if (Double.parseDouble(item_list.get(i).getH_van_stock()) > 0) {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock().split("\\.")[0]);
                    } else {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    }
                    if (Double.parseDouble(item_list.get(i).getL_van_stock()) > 0) {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock().split("\\.")[0]);
                    } else {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock());
                    }
                }
                model.setHuomname(item_list.get(i).getH_van_uom_name());
                model.setLuomname(item_list.get(i).getL_van_uom_name());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setL_van_upc(item_list.get(i).getL_van_Upc());
                model.setH_van_upc(item_list.get(i).getH_van_Upc());
                model.setTotalpcs(item_list.get(i).getStockquantity());

                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());

                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc("0");

                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setPrd_image(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setRcs_EnableFrequentlyBoughtItems(item_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                // model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_id()));
                model.setSpec(item_list.get(i).getSpec());
                if (model.gethUomName().equals(model.getlUomName())) {
                    model.setlUomName("");
                    model.setLowerUpc("0");
                    model.setPieceQty("0");
                }
                String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_id());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_id()) > 0) {

                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_id(), item_list.get(i).getH_uom_id()));
                        try {
                            model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_id(), item_list.get(i).getL_uom_id()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_id(), item_list.get(i).getH_uom_id()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");

                    model.setCasePrice(item_list.get(i).getCasePrice());
                    if (item_list.get(i).getCasePrice() == (null)) {
                        model.setCasePrice("0");
                    }
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                    if (item_list.get(i).getPiecePrice() == (null)) {
                        model.setPiecePrice("0");
                    }
                }
                model.setWeighing_item(item_list.get(i).getWeighingItem());
                model.setIndex(i);
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                sales_details.add(model);
            }

            if (sales_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            // salesItemsAdapter.updateList(sales_details);
            salesItemsAdapter.notifyDataSetChanged();
            priceCalculation();
            if (progressBarNew.isShowing()) {
                progressBarNew.dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getCustomerDataAddNewMustell(String catId, String subCatId, String prdName, int count, String type) {
        try {

            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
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
            //item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinner(count,query);
            item_list.clear();
            // mustsellitemcount=0;
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeSalesForSpinnerMustell(count, query, customer_id);//customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                qty = qty - saleqty;
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getItm_name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());

                model.setItmId(item_list.get(i).getPrd_id());
                model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());

                model.setTrans_type("SL");
                String enabled = item_list.get(i).getIsVat();
//            if (enabled.equals("")) {
//                model.setIsVatEnabled("Y");
//            } else {
                model.setIsVatEnabled(enabled);
                // }
                if (enabled.equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(item_list.get(i).getVatPerc());

                model.setCaseQty("0");
                model.setPieceQty("0");

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());
                //model.setCatId(item_list.get(i).getPrd_cat_id());
                //model.setSubCatID(item_list.get(i).getPrd_sct_id());

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];


                model.setCaseVanStock(String.valueOf(higheruomqty));
                model.setPieceVanStock(String.valueOf(hloweruomqty));
                model.setHuomname(HigherUOMname);
                model.setLuomname(LowerUOMname);
                model.setTotalpcs(String.valueOf(qty));


                model.setCld_itm_id(item_list.get(i).getPrd_id());
                //model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());

                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(String.valueOf("0"));
                String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_id());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }
                if (PriceChangeTempTableAdapter.IsItemExistsInDb(item_list.get(i).getPrd_id()) > 0) {
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(item_list.get(i).getPrd_id()));
                } else {
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));
                }


                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setPiecePrice(item_list.get(i).getPiecePrice());
                model.setLowerUpc(item_list.get(i).getH_uom_upc());
                model.setHigherUpc(item_list.get(i).getL_uom_upc());
                model.setPrd_image(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setIndex(i);
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                sales_details.add(model);
            }

            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (sales_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            salesItemsAdapter.updateList(sales_details);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void allocateBatchForItem(int position, SalesDetailDataModel model) {
        try {

            boolean hasQty = false;

            int caseQtyInt = 0;
            int pieceQtyInt = 0;

            double caseQtyDb = 0;
            double pieceQtyDb = 0;

            if ("Y".equalsIgnoreCase(model.getWeighing_item())) {

                // ✅ weighing items (decimal)
                caseQtyDb = toDouble(model.getCaseQty());
                pieceQtyDb = toDouble(model.getPieceQty());

                hasQty = (Math.abs(caseQtyDb) > 0.0001 ||
                        Math.abs(pieceQtyDb) > 0.0001);

            } else {

                // ✅ normal items (integer)
                caseQtyInt = (int) toDouble(model.getCaseQty());
                pieceQtyInt = (int) toDouble(model.getPieceQty());

                hasQty = (caseQtyInt > 0 || pieceQtyInt > 0);
            }

            // ❌ nothing entered → stop allocation
            if (!hasQty) {
                return;
            }
            ArrayList<BatchArrayList> modelBatch =
                    StockBatchTableAdapter.getAllBatchDataForSales(model.getItmId(), "Y");

            int orderedQty = 0;
            double orderedQtyDb = 0;

            if (model.getWeighing_item().equals("Y")) {

                orderedQtyDb =
                        (Double.parseDouble(model.getHigherUpc()) * caseQtyDb)
                                + (Double.parseDouble(model.getLowerUpc()) * pieceQtyDb);

            } else {

                orderedQty =
                        (Integer.parseInt(model.getHigherUpc()) * caseQtyInt)
                                + (Integer.parseInt(model.getLowerUpc()) * pieceQtyInt);
            }

            int valToAllocate = orderedQty;
            double valToAllocateDb = orderedQtyDb;

            ArrayList<BatchArrayList> batch_list = new ArrayList<>();

            for (BatchArrayList batch : modelBatch) {

                BatchArrayList data = new BatchArrayList();

                data.setBatch_Code(batch.getBatch_Code());
                data.setBatch_Date(batch.getBatch_Date());
                data.setBatchUomId(batch.getBatch_Uom());
                data.setBatch_Uom(batch.getBatch_Uom().isEmpty() ? RouteItemsTableAdapter.getBaseUom(model.getItmId()) : ItemsUOMTableAdapter.getSingleUomName(batch.getBatch_Uom()));
                data.setDspSerialId(batch.getDspSerialId());
                data.setDspDetailId(batch.getDspDetailId());
                data.setItemId(model.getItmId());
                data.setTransType("SL");
                data.setSpec("Y");


                if (model.getWeighing_item().equals("Y")) {

                    double sysQty = toDouble(batch.getLiQty());
                    double allocatedQty = 0;

                    if (valToAllocateDb > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocateDb);
                        valToAllocateDb -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));
                    data.setSysQty(String.valueOf(sysQty));

                } else {

                    int sysQty = (int) toDouble(batch.getLiQty());
                    int allocatedQty = 0;

                    if (valToAllocate > 0 && sysQty > 0) {
                        allocatedQty = Math.min(sysQty, valToAllocate);
                        valToAllocate -= allocatedQty;
                    }

                    data.setLiQty(String.valueOf(allocatedQty));
                    data.setSysQty(String.valueOf(sysQty));
                }

                data.setAdjQty("0");
                batch_list.add(data);
            }

            SalesBatchTableAdapter.insertAllBatchData(batch_list);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void getCustomerItemsSuggestedFilter(String catId, String subCatId, String prdName, int count, String type, int isMustSell, int isPromotion, int isFrequentlyBought) {
        try {
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            String query = "", query2 = "", query3 = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
//        if (isMustSell == 1) {
//            query2 = " and ot.IsMustSellItem='Y' ";
//            query3 = " and b.IsMustSellItem='Y' ";
//        }
            // ✅ MustSell filter
            if (isMustSell == 1) {
                query2 += " AND ot.IsMustSellItem='Y' ";
                query3 += " AND b.IsMustSellItem='Y' ";
            }

            // ✅ Promotion filter
            if (isPromotion == 1) {
                query2 += " AND Ispromotion <> '0' ";
                query3 += " AND Ispromotion <> '0' ";
            }

// ✅ Frequently Bought filter
            if (isFrequentlyBought == 1) {
                query2 += " AND IsFrequentlyBought='1' ";
                query3 += " AND IsFrequentlyBought='1' ";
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
            //   item_list = SuggestedSalesReqTableAdapter.getSuggestedOrderItems(count, query, customer_id);
            item_list = SuggestedSalesReqTableAdapter.getSuggestedOrderItemsNew(count, query, customer_id, payment_type, query2, query3);
            tv_Count.setText(String.valueOf(SuggestedSalesReqTableAdapter.getSuggestedOrderItemsNewCount(count, query, customer_id, payment_type, query2, query3)));

            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
//            int qty = Integer.parseInt(item_list.get(i).getStockquantity());
//            int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
//            qty = qty - saleqty;
//            if (qty > 0) {
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());
                model.setIsVatEnabled(item_list.get(i).getIsVat());

                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }

                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setItmId(item_list.get(i).getPrd_ID());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                model.setPrd_image(item_list.get(i).getPrd_Image());


                model.setTotalpcs(item_list.get(i).getStockquantity());
//            model.setCaseVanStock(item_list.get(i).getH_van_stock());
//            model.setPieceVanStock(item_list.get(i).getL_van_stock());
                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    model.setPieceVanStock(item_list.get(i).getL_van_stock());
                } else {
                    if (Double.parseDouble(item_list.get(i).getH_van_stock()) > 0) {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock().split("\\.")[0]);
                    } else {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    }
                    if (Double.parseDouble(item_list.get(i).getL_van_stock()) > 0) {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock().split("\\.")[0]);
                    } else {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock());
                    }
                }
                model.setHuomname(item_list.get(i).getH_uom_name());
                model.setLuomname(item_list.get(i).getL_uom_name());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setTrans_type("SL");
//

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSortOrder(item_list.get(i).getSortorder());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                model.setRcs_EnableFrequentlyBoughtItems(item_list.get(i).getRcs_EnableFrequentlyBoughtItems());
                model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_ID()));
                String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0) {
                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                        try {
                            model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                }
//                if(PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID()).equals(""))
//                {
//                    model.setPriceChangeStatus("");
//                }
//                else {
//                    model.setPriceChangeStatus(PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID()));
//                }
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                model.setWeighing_item(item_list.get(i).getWeighingItem());
                model.setIndex(i);
                try {
                    boolean isQtyEntered = false;

                    if ("Y".equalsIgnoreCase(model.getWeighing_item())) {

                        // ✅ Decimal qty for weighing items
                        double cs = toDouble(model.getCaseQty());
                        double pc = toDouble(model.getPieceQty());

                        isQtyEntered = (cs > 0 || pc > 0);

                    } else {

                        // ✅ Integer qty for normal items
                        int cs = (int) toDouble(model.getCaseQty());
                        int pc = (int) toDouble(model.getPieceQty());

                        isQtyEntered = (cs > 0 || pc > 0);
                    }

                    int batchcount =
                            StockBatchTableAdapter.getBatchCount(model.getItmId(), "Y");

                    boolean isSpecEnabled =
                            "Y".equalsIgnoreCase(model.getSpec());

                    boolean isAutoAllocationAllowed =
                            LoginSharedPref.getRotBatchautoallocation().equals("M")
                                    || (LoginSharedPref.getRotBatchautoallocation().equals("S")
                                    && batchcount == 1);

                    // ✅ FINAL CHECK
                    if (isQtyEntered && isSpecEnabled && isAutoAllocationAllowed && allocation.equals("Y")) {
                        allocateBatchForItem(i, model);
                    }
                } catch (Exception ignored) {}

                sales_details.add(model);

//            }
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            salesItemsAdapter.notifyDataSetChanged();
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
                sales_details.clear();
                mustsellitemcount = 0;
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
            item_list = SuggestedSalesReqTableAdapter.getSuggestedOrderItems_fore_cast(count, query, customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());
                model.setIsVatEnabled(item_list.get(i).getIsVat());

                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }

                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setItmId(item_list.get(i).getPrd_ID());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                model.setPrd_image(item_list.get(i).getPrd_Image());
                model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_ID()));


                model.setTotalpcs(item_list.get(i).getStockquantity());
                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    model.setPieceVanStock(item_list.get(i).getL_van_stock());
                } else {
                    if (Double.parseDouble(item_list.get(i).getH_van_stock()) > 0) {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock().split("\\.")[0]);
                    } else {
                        model.setCaseVanStock(item_list.get(i).getH_van_stock());
                    }
                    if (Double.parseDouble(item_list.get(i).getL_van_stock()) > 0) {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock().split("\\.")[0]);
                    } else {
                        model.setPieceVanStock(item_list.get(i).getL_van_stock());
                    }
                }
                model.setHuomname(item_list.get(i).getH_uom_name());
                model.setLuomname(item_list.get(i).getL_uom_name());
                model.sethUomName(item_list.get(i).getH_uom_name());
                model.setlUomName(item_list.get(i).getL_uom_name());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setTrans_type("SL");
//

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSortOrder(item_list.get(i).getSortorder());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIs_promotion(item_list.get(i).getIs_promotion());
                String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_ID());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setPriceChangeStatus("");
                } else {
                    model.setPriceChangeStatus(priceChangeStatus);
                }

                if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(item_list.get(i).getPrd_ID()) > 0) {
                    if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                        model.setIsPriceChange("Y");
                    } else {
                        model.setIsPriceChange("N");
                    }
                    if (priceChangeStatus.equals("R")) {
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        model.setPiecePrice(item_list.get(i).getPiecePrice());
                    } else {
                        model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));
                        try {
                            model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getL_uom_id()));
                        } catch (Exception ex) {
                            model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(item_list.get(i).getPrd_ID(), item_list.get(i).getH_uom_id()));

                        }
                    }
                } else {
                    model.setIsPriceChange("N");
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                }
                model.setWeighing_item(item_list.get(i).getWeighingItem());
                if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                    mustsellitemcount = mustsellitemcount + 1;
                }
                model.setIndex(i);
                sales_details.add(model);
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            salesItemsAdapter.updateList(sales_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getCustomerItemsSuggestedFilter_MustSell(String catId, String subCatId, String prdName, int count, String type) {
        try {

            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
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
            item_list = SuggestedSalesReqTableAdapter.getSuggestedOrderItems_Mustell(count, query, customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                qty = qty - saleqty;
                if (qty > 0) {
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(item_list.get(i).getPrd_Name());
                        //model.setItmitem_list.get(i).getPrd_item_long_desc());
                    } else {
                        model.setItm_name(item_list.get(i).getPrd_nameArabic());
                        //model.setPrd_long_Desc(item_list.get(i).getPrd_nameArabicdesc());
                    }
                    model.setItm_code(item_list.get(i).getPrd_code());
//                if (item_list.get(i).getIsVat().equals("")) {
//                    model.setIsVatEnabled("Y");
//                } else {
                    model.setIsVatEnabled(item_list.get(i).getIsVat());
                    // }
                    if (item_list.get(i).getIsVat().equals("Y")) {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    } else {
                        model.setVatPercent("0.00");
                    }

                    model.setCld_itm_id(item_list.get(i).getPrd_ID());
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setUpc(item_list.get(i).getPrd_upc());
                    model.setCatID(item_list.get(i).getCatID());
                    model.setSubCatID(item_list.get(i).getSubCatID());
                    model.setPrd_image(item_list.get(i).getPrd_Image());

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_ID()));
                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];

                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));
                    model.setTrans_type("SL");
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(item_list.get(i).getPrd_id());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }
                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(item_list.get(i).getPrd_ID()) > 0) {
                        model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                    } else {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), item_list.get(i).getRcs_cus_ID(), payment_type));
                    }


                    model.setCaseQty(item_list.get(i).getH_uom_Qty());
                    model.setPieceQty(item_list.get(i).getL_uom_Qty());
                    model.setCsdelive(item_list.get(i).getH_uom_Qty());
                    model.setPcdelive(item_list.get(i).getL_uom_Qty());
                    model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    model.setSortOrder(item_list.get(i).getSortorder());
                    model.setCasePrice("0.00");
                    model.setPiecePrice("0.00");
                    model.setLowerUpc("0");
                    model.setHigherUpc("0");
                    model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(item_list.get(i).getIs_promotion());
                    if (item_list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    model.setIndex(i);
                    sales_details.add(model);

                }
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            salesItemsAdapter.updateList(sales_details);
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getEditOrderRequestData(int count, String type, String catId, String subCatId, String prdName, int isMustSell,int isFrequentlyBought, int isPromotion) {
        try {
            sales_details.clear();
            mustsellitemcount = 0;
            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
            }
            String query = "", query2 = "", query3 = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }
//            if (isMustSell == 1) {
//                query2 = " and ot.IsMustSellItem='Y' ";
//                query3 = " and b.IsMustSellItem='Y' ";
//            }
            // must sell filter
            if (isMustSell == 1) {
                query2 += " and ot.IsMustSellItem='Y' ";
                query3 += " and b.IsMustSellItem='Y' ";
            }

// promotion filter
            if (isPromotion == 1) {
                query2 += " and Ispromotion <> '0' ";
                query3 += " and Ispromotion <> '0' ";
            }

// frequently bought filter
            if (isFrequentlyBought == 1) {
                query2 += " and IsFrequentlyBought = '1' ";
                query3 += " and IsFrequentlyBought = '1' ";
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
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            //list = SalesTransactionDetailTableAdapter.getNewOrderRequestData(String.valueOf(transaction_id),customer_id,count,query);
            list = SalesTransactionDetailTableAdapter.getNewEditData(String.valueOf(transaction_id), customer_id, count, query, payment_type, query2, query3);
            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    model.setTrans_type("SL");
                    if(list.get(i).getWeighingItem().equals("Y")){
                        model.setCaseVanStock(list.get(i).getH_van_stock());
                        model.setPieceVanStock(list.get(i).getL_van_stock());
                    }
                    else {
                        if(Double.parseDouble(list.get(i).getH_van_stock())>0){
                            model.setCaseVanStock(list.get(i).getH_van_stock().split("\\.")[0]);
                        }
                        else {
                            model.setCaseVanStock(list.get(i).getH_van_stock());
                        }
                        if(Double.parseDouble(list.get(i).getL_van_stock())>0){
                            model.setPieceVanStock(list.get(i).getL_van_stock().split("\\.")[0]);
                        }
                        else {
                            model.setPieceVanStock(list.get(i).getL_van_stock());
                        }
                    }
                    model.setHuomname(list.get(i).getH_uom_name());
                    model.setLuomname(list.get(i).getL_uom_name());
                    model.setTotalpcs(list.get(i).getStockqty());
                    String enabled = list.get(i).getIsVatEnabled();
                    if (enabled.equals("")) {
                        model.setIsVatEnabled("Y");
                    } else {
                        model.setIsVatEnabled(enabled);
                    }
                    model.setItm_code(list.get(i).getItm_code());
                    model.setPrd_image(list.get(i).getPrd_image());
                    model.setCaseQty(list.get(i).getH_uom_qty());
                    model.setPieceQty(list.get(i).getL_uom_qty());
                    model.setCsdelive(list.get(i).getH_uom_qty());
                    model.setPcdelive(list.get(i).getL_uom_qty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    model.setCatID(list.get(i).getCatID());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setSubCatID(list.get(i).getSubCatID());
                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.sethUomName(list.get(i).getH_uom_name());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());


                    // model.setCaseQty(list.get(i).getH_uom_Qty());
                    // model.setPieceQty(list.get(i).getL_uom_Qty());
                    //model.setCsdelive(list.get(i).getH_uom_Qty());
                    //model.setPcdelive(list.get(i).getL_uom_Qty());
                    model.setHuomname(list.get(i).getH_van_uom_name());
                    model.setLuomname(list.get(i).getL_van_uom_name());
                    model.sethUomName(list.get(i).getH_uom_name());
                    model.setlUomName(list.get(i).getL_uom_name());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());
                    model.setL_van_upc(list.get(i).getL_van_Upc());
                    model.setH_van_upc(list.get(i).getH_van_Upc());



                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(list.get(i).getIs_promotion());
                    model.setRcs_EnableFrequentlyBoughtItems(list.get(i).getRcs_EnableFrequentlyBoughtItems());
                    model.setIndex(i);
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }

                    if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id()) > 0) {
                        if (priceChangeStatus.equals("R") || priceChangeStatus.equals("A")) {
                            model.setIsPriceChange("Y");
                        } else {
                            model.setIsPriceChange("N");
                        }
                        if (priceChangeStatus.equals("R")) {
                            model.setCasePrice(list.get(i).getH_uom_price());
                            model.setPiecePrice(list.get(i).getL_uom_price());
                        } else {
                            model.setCasePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                            try {
                                model.setPiecePrice(PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                            } catch (Exception ex) {
                                model.setPiecePrice(PriceChangeTempOrderTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));

                            }
                        }
                    } else {
                        model.setIsPriceChange("N");
                        model.setCasePrice(list.get(i).getH_uom_price());
                        model.setPiecePrice(list.get(i).getL_uom_price());
                    }
                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    model.setWeighing_item(list.get(i).getWeighingItem());
                    sales_details.add(model);
                }
            }
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            salesItemsAdapter.notifyDataSetChanged();
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getEditOrderRequestData_order_delivery(int count, String type, String catId, String subCatId, String prdName) {
        try {


            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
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


            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            //  mustsellitemcount=0;
            list = SalesTransactionDetailTableAdapter.getNewOrderRequestData_order_delivery(String.valueOf(transaction_id), customer_id, count, query);
            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    //model.setItm_code(list.get(i).getItm_code());

                    int qty = Integer.parseInt(list.get(i).getStockqty());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;


                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];

                    model.setTrans_type("SL");

                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));

                    String enabled = list.get(i).getIsVatEnabled();
                    if (enabled.equals("")) {
                        model.setIsVatEnabled("Y");
                    } else {
                        model.setIsVatEnabled(enabled);
                    }

                    model.setItm_code(list.get(i).getItm_code());
                    model.setPrd_image(list.get(i).getPrd_image());
                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                    if (list.get(i).getStockqty().equals("0")) {
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                    } else {
                        model.setCaseQty(list.get(i).getH_uom_qty());
                        model.setPieceQty(list.get(i).getL_uom_qty());
                    }

                    model.setCsdelive(list.get(i).getH_uom_qty());
                    model.setPcdelive(list.get(i).getL_uom_qty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    model.setCatID(list.get(i).getCatID());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setSubCatID(list.get(i).getSubCatID());
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }
                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                    } else {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                    }

                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setCasePrice(list.get(i).getH_uom_price());
                    model.setPiecePrice(list.get(i).getL_uom_price());
                    model.setLowerUpc(list.get(i).getH_uom_upc());
                    model.setHigherUpc(list.get(i).getL_uom_upc());
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(list.get(i).getIs_promotion());
                    model.setIndex(i);
                    if (PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
                    }
                    model.setIsPriceChange("N");
                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    sales_details.add(model);
                }

            }

            //SalesTransactionDetailTableAdapter.deletetrxndetail();
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            salesItemsAdapter.notifyDataSetChanged();
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getEditOrderRequestData_must_sell(int count, String type, String catId, String subCatId, String prdName) {
        try {


            if (type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount = 0;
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


            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            //  mustsellitemcount=0;
            list = SalesTransactionDetailTableAdapter.getNewOrderRequestData_mustell(String.valueOf(transaction_id), customer_id, count, query);
            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    //model.setItm_code(list.get(i).getItm_code());

                    int qty = Integer.parseInt(list.get(i).getStockqty());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;


                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];

                    model.setTrans_type("SL");

                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));

                    String enabled = list.get(i).getIsVatEnabled();
                    if (enabled.equals("")) {
                        model.setIsVatEnabled("Y");
                    } else {
                        model.setIsVatEnabled(enabled);
                    }

                    model.setItm_code(list.get(i).getItm_code());
                    model.setPrd_image(list.get(i).getPrd_image());
                    model.setCaseQty(list.get(i).getH_uom_qty());
                    model.setPieceQty(list.get(i).getL_uom_qty());
                    model.setCsdelive(list.get(i).getH_uom_qty());
                    model.setPcdelive(list.get(i).getL_uom_qty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    model.setCatID(list.get(i).getCatID());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setSubCatID(list.get(i).getSubCatID());
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                        model.setPriceChangeStatus("");
                    } else {
                        model.setPriceChangeStatus(priceChangeStatus);
                    }
                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                    } else {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                    }

                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setCasePrice(list.get(i).getH_uom_price());
                    model.setPiecePrice(list.get(i).getL_uom_price());
                    model.setLowerUpc(list.get(i).getH_uom_upc());
                    model.setHigherUpc(list.get(i).getL_uom_upc());
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    model.setIs_promotion(list.get(i).getIs_promotion());
                    model.setIndex(i);
                    if (list.get(i).getIs_mus_sell_item().equals("Y")) {
                        mustsellitemcount = mustsellitemcount + 1;
                    }
                    sales_details.add(model);
                }

            }

            //SalesTransactionDetailTableAdapter.deletetrxndetail();
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
            SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            salesItemsAdapter.notifyDataSetChanged();
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void getNewItems() {
        try {
            sales_details.clear();
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = SalesTransactionDetailTableAdapter.getSalesDetails(pKey, "SL");
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItmId(list.get(i).getCld_itm_id());
                model.setItm_code(list.get(i).getItm_code());
                model.setItm_name(list.get(i).getItm_name());
                model.setItm_name_arabic(list.get(i).getItm_name_arabic());
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setCsdelive(list.get(i).getH_uom_qty());
                model.setPcdelive(list.get(i).getL_uom_qty());
                model.setTrans_type("SL");
                model.setCasePrice(list.get(i).getH_uom_price());
                model.setPiecePrice(list.get(i).getL_uom_price());
                model.setUpc(list.get(i).getUpc());
                String enabled = list.get(i).getIsVatEnabled();
//            if (enabled.equals("")) {
//                model.setIsVatEnabled("Y");
//            } else {
                model.setIsVatEnabled(enabled);
                //  }
                int upc = 1;
                int qty = Integer.parseInt(list.get(i).getStockqty());
                int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                qty = qty - saleqty;

//            higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(list.get(i).getCld_itm_id(), qty);
//            String HigherUOMname = higheruomlist.get(0).getUomName();
//            higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//            int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//            loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(list.get(i).getCld_itm_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//            String LowerUOMname = loweruomlist.get(0).getUomName();
//            loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//            int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());


                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String HigherUOMname = returnArrayH[3];

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String LowerUOMname = returnArrayL[3];


                model.setCaseVanStock(String.valueOf(higheruomqty));
                model.setPieceVanStock(String.valueOf(hloweruomqty));
                model.setHuomname(HigherUOMname);
                model.setLuomname(LowerUOMname);
                model.setTotalpcs(String.valueOf(qty));
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setCatID(list.get(i).getCatID());
                model.setSubCatID(list.get(i).getSubCatID());

                model.setSortOrder(Integer.parseInt("0"));
                // model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(list.get(i).getCld_itm_id(), customer_id, payment_type));

                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setLowerUpc(list.get(i).getL_uom_upc());
                model.setHigherUpc(list.get(i).getH_uom_upc());
                if (enabled.equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                } else {
                    model.setVatPercent("0.00");
                }

                sales_details.add(model);
            }

            if (!isPage.equals("orderDelivery")) {
                item_list.clear();
                item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);
                for (int i = 0; i < item_list.size(); i++) {
                    if (!checkIdExits(item_list.get(i).getPrd_id())) {

                        int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                        int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                        qty = qty - saleqty;
                        //if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0) {
                        if (qty > 0) {
                            SalesDetailDataModel model = new SalesDetailDataModel();
                            //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getPrd_id()));
                            model.setItm_name(item_list.get(i).getItm_name());
                            model.setItm_code(item_list.get(i).getPrd_code());
                            model.setItmId(item_list.get(i).getPrd_id());
                            model.setTrans_type("SL");
                            model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());
                            //String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                            String enabled = item_list.get(i).getIsVat();
//                        if (enabled.equals("")) {
//                            model.setIsVatEnabled("Y");
//                        } else {
                            model.setIsVatEnabled(enabled);
                            //}
                            //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,item_list.get(i).getPrd_id()));
                            if (enabled.equals("Y")) {
                                model.setVatPercent(item_list.get(i).getVatPerc());
                            } else {
                                model.setVatPercent("0.00");
                            }

                            model.setCaseQty("0");
                            model.setPieceQty("0");
                            model.setCsdelive("0");
                            model.setPcdelive("0");
                            int upc = 1;
                            //int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                            //int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "SL,FC,FG"));
                            //qty=qty-saleqty;


//                    higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
//                    String HigherUOMname = higheruomlist.get(0).getUomName();
//                    higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//                    int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//                    loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//                    String LowerUOMname = loweruomlist.get(0).getUomName();
//                    loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//                    int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());


                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                            int higheruomqty = Integer.parseInt(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];

                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];

                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);
                            model.setTotalpcs(String.valueOf(qty));
                            model.setCld_itm_id(item_list.get(i).getPrd_id());
                            model.setCatID(item_list.get(i).getCatID());
                            model.setSubCatID(item_list.get(i).getSubCatID());

                            model.setSortOrder(Integer.parseInt("0"));
                            model.setUpc(String.valueOf(upc));
                            //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), customer_id, payment_type));

                            model.setSelectedHigherUom("0");
                            model.setSelectedLowerUom("0");
                            model.setCasePrice("0.00");
                            model.setPiecePrice("0.00");
                            model.setLowerUpc("0");
                            model.setHigherUpc("0");
                            sales_details.add(model);
                        }
                    }
                }
            }


            for (int i = 0; i < sales_details.size(); i++) {
                sales_details.get(i).setIndex(i);
            }
            etSearch.setText("");
            ivClear.setVisibility(View.INVISIBLE);
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getCustomerItemsSuggested() {
        try {
            sales_details.clear();
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
//        item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);
            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeSalesWithSuggrested(customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                qty = qty - saleqty;
                //if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0) {
                if (qty > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getPrd_id()));
                    model.setItm_code(item_list.get(i).getPrd_code());
                    model.setItmId(item_list.get(i).getPrd_id());
                    model.setItm_name(item_list.get(i).getItm_name());
                    model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());
                    model.setTrans_type("SL");
                    //String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                    String enabled = item_list.get(i).getIsVat();
//                if (enabled.equals("")) {
//                    model.setIsVatEnabled("Y");
//                } else {
                    model.setIsVatEnabled(enabled);
                    //}
                    //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,item_list.get(i).getPrd_id()));
                    if (enabled.equals("Y")) {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    } else {
                        model.setVatPercent("0.00");
                    }


//int upc=Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getPrd_id()));
                    int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
//int qty=Integer.parseInt(StockTableAdapter.getFinalQty(item_list.get(i).getPrd_id()));
                    //int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    //int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "SL,FC,FG"));
                    //qty=qty-saleqty;

//                higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
//                String HigherUOMname = higheruomlist.get(0).getUomName();
//                higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//                int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//                loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//                String LowerUOMname = loweruomlist.get(0).getUomName();
//                loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//                int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];


                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));
                    model.setCld_itm_id(item_list.get(i).getPrd_id());
                    model.setCatID(item_list.get(i).getCatID());
                    model.setSubCatID(item_list.get(i).getSubCatID());
                    //model.setCasePrice(CustomerItemsTableAdapter.getItemCasePrice(customer_id,item_list.get(i).getPrd_id()));
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    //if (CustomerItemsTableAdapter.getItemPiecePrice(customer_id,item_list.get(i).getPrd_id()).equals("")) {
//                if (item_list.get(i).getPiecePrice().equals("")) {
//                    model.setPiecePrice("0");
//                } else {
//                    // model.setPiecePrice(CustomerItemsTableAdapter.getItemPiecePrice(customer_id,item_list.get(i).getPrd_id()));
//                    model.setPiecePrice(item_list.get(i).getPiecePrice());
//
//                }
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setUpc(String.valueOf(upc));
                    //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));

                    String H_Qty = SuggestedSalesReqTableAdapter.getHUomQty(item_list.get(i).getPrd_id());
                    String L_Qty = SuggestedSalesReqTableAdapter.getLUomQty(item_list.get(i).getPrd_id());
                    String H_Uom = SuggestedSalesReqTableAdapter.getHUom(item_list.get(i).getPrd_id());
                    String L_Uom = SuggestedSalesReqTableAdapter.getLUom(item_list.get(i).getPrd_id());
                    model.setCaseQty(H_Qty);
                    model.setPieceQty(L_Qty);
                    model.setCsdelive(H_Qty);
                    model.setPcdelive(L_Qty);
                    model.setSelectedHigherUom(H_Uom);
                    model.setSelectedLowerUom(L_Uom);
//                model.setCaseQty("0");
//                model.setPieceQty("0");
//                model.setSelectedHigherUom("0");
//                model.setSelectedLowerUom("0");
                    model.setCasePrice("0.00");
                    model.setPiecePrice("0.00");
                    model.setLowerUpc("0");
                    model.setHigherUpc("0");
                    sales_details.add(model);
                }
            }
            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeSales(customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                if (!checkIdExits(item_list.get(i).getPrd_id())) {
                    int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                    qty = qty - saleqty;
                    //if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0) {
                    if (qty > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getPrd_id()));
                        model.setItm_code(item_list.get(i).getPrd_code());
                        model.setItmId(item_list.get(i).getPrd_id());
                        model.setItm_name(item_list.get(i).getItm_name());
                        model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());
                        model.setTrans_type("SL");
                        //String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                        String enabled = item_list.get(i).getIsVat();
//                    if (enabled.equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                        model.setIsVatEnabled(enabled);
                        // }
                        //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,item_list.get(i).getPrd_id()));
                        if (enabled.equals("Y")) {
                            model.setVatPercent(item_list.get(i).getVatPerc());
                        } else {
                            model.setVatPercent("0.00");
                        }
                        //model.setVatPercent(item_list.get(i).getVatPerc());
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                        model.setCsdelive("0");
                        model.setPcdelive("0");
//int upc=Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_list.get(i).getPrd_id()));
                        int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
//int qty=Integer.parseInt(StockTableAdapter.getFinalQty(item_list.get(i).getPrd_id()));
                        //int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                        //int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "SL,FC,FG"));
                        //qty=qty-saleqty;


//                    higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
//                    String HigherUOMname = higheruomlist.get(0).getUomName();
//                    higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//                    int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//                    loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//                    String LowerUOMname = loweruomlist.get(0).getUomName();
//                    loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//                    int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());

                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                        int higheruomqty = Integer.parseInt(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                        model.setCld_itm_id(item_list.get(i).getPrd_id());
                        model.setCatID(item_list.get(i).getCatID());
                        model.setSubCatID(item_list.get(i).getSubCatID());
                        //model.setCasePrice(CustomerItemsTableAdapter.getItemCasePrice(customer_id,item_list.get(i).getPrd_id()));
                        model.setCasePrice(item_list.get(i).getCasePrice());
                        //if (CustomerItemsTableAdapter.getItemPiecePrice(customer_id,item_list.get(i).getPrd_id()).equals("")) {
//                if (item_list.get(i).getPiecePrice().equals("")) {
//                    model.setPiecePrice("0");
//                } else {
//                    // model.setPiecePrice(CustomerItemsTableAdapter.getItemPiecePrice(customer_id,item_list.get(i).getPrd_id()));
//                    model.setPiecePrice(item_list.get(i).getPiecePrice());
//
//                }
                        model.setSortOrder(Integer.parseInt("0"));
                        model.setUpc(String.valueOf(upc));
                        //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));
                        model.setSelectedHigherUom("0");
                        model.setSelectedLowerUom("0");
                        model.setCasePrice("0.00");
                        model.setPiecePrice("0.00");
                        model.setLowerUpc("0");
                        model.setHigherUpc("0");
                        sales_details.add(model);
                    }
                }
            }
            for (int i = 0; i < sales_details.size(); i++) {
                sales_details.get(i).setIndex(i);
            }
            etSearch.setText("");
            ivClear.setVisibility(View.INVISIBLE);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            setCategorySpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

//    private void priceCalculation() {
//        double subTotal = 0.00;
//        double vatPercent = 0.00;
//        String casePrice = "0.00", piecePrice = "0.00";
//        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
//        list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
//        if (list.size() > 0) {
//            for (int i = 0; i < list.size(); i++) {
//                if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
//                    ArrayList<SpinnerDataModelUOM> uomList1 = PriceChangeTempTableAdapter.getNewPriceList(list.get(i).getCld_itm_id());
////                        casePrice =PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id());
////                        piecePrice =PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id());
//                    if (uomList1.size() >= 2) {
//                        casePrice = uomList1.get(0).getPrice();
//                        piecePrice = uomList1.get(1).getPrice();
//                    } else {
//                        casePrice = uomList1.get(0).getPrice();
//                        piecePrice = "0";
//                    }
//                } else {
//                    casePrice = list.get(i).getH_uom_price();
//                    piecePrice = list.get(i).getL_uom_price();
//                }
//                double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(casePrice)) +
//                        (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(piecePrice))) + "");
//
//                subTotal = subTotal + lineTotal;
//                if (list.get(i).getIsVatEnabled().equals("Y")) {
//                    double vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
//                            (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal));
//                    vatPercent = vatPercent + vat;
//                }
//            }
//        }
//        tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//        stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//        tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
//        stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
//        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
//        stvTotalAmount = (StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
//
//    }

    private double toDouble(String value) {
        if (value == null || value.trim().isEmpty()) return 0.0;

        // Remove commas, currency symbols, and trim spaces
        value = value.replace(",", "")        // remove thousands separator
                .replaceAll("[^0-9.\\-]", "")  // remove any non-digit except dot and minus
                .trim();

        if (value.isEmpty()) return 0.0;

        return Double.parseDouble(value);
    }
    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            String casePrice = "0.00", piecePrice = "0.00";
            String HPrice = "0.00", LpiecePrice = "0.00";
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        ArrayList<SpinnerDataModelUOM> uomList1 = PriceChangeTempTableAdapter.getNewPriceList(list.get(i).getCld_itm_id());
                        HPrice = PriceChangeTempTableAdapter.getNewPriceSB(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                        LpiecePrice = PriceChangeTempTableAdapter.getNewPriceSB(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                        if (uomList1.size() >= 2) {
//                        casePrice = uomList1.get(0).getPrice();
//                        piecePrice = uomList1.get(1).getPrice();
                            casePrice = HPrice;
                            piecePrice = LpiecePrice;
                        } else {
//                        casePrice = uomList1.get(0).getPrice();
//                        piecePrice = "0";
                            casePrice = HPrice;
                            piecePrice = "0";
                        }
                    } else {
                        casePrice = list.get(i).getH_uom_price();
                        piecePrice = list.get(i).getL_uom_price();
                    }

                    double hQty = toDouble(list.get(i).getH_uom_qty());
                    double lQty = toDouble(list.get(i).getL_uom_qty());
                    double cPrice = toDouble(casePrice);
                    double pPrice = toDouble(piecePrice);

                    double total = (hQty * cPrice) + (lQty * pPrice);

                    double lineTotal = Double.parseDouble(
                            String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total)
                    );
//                double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(casePrice)) +
//                        (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(piecePrice))) + "");

                    subTotal = subTotal + lineTotal;
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal));
                        vatPercent = vatPercent + vat;
                    }
                }
            }
            tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvTotalAmount = (StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void priceCalculation_OD() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            double discount = 0.00;

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    double lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
                            (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()));
                    subTotal = subTotal + lineTotal;
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                        vatPercent = vatPercent + vat;
                    }
                    //discount = discount + Double.parseDouble(list.get(i).getDiscount_od());
                }
            } else {
                for (int i = 0; i < sales_details.size(); i++) {
                    subTotal = subTotal + Double.parseDouble(sales_details.get(i).getSubtotal_od());
                    vatPercent = vatPercent + Double.parseDouble(sales_details.get(i).getVatamount_od());
                    discount = discount + Double.parseDouble(sales_details.get(i).getDiscount_od());
                }
            }
            tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvTotalAmount = (StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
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
            ivMenu = albView.findViewById(R.id.iv_menu);

            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_sales);
            etSearch = findViewById(R.id.et_search_sales);
            ivClear = findViewById(R.id.iv_clear_sales);
            btnProceed = findViewById(R.id.btn_proceed_sales);
            ivFilter = findViewById(R.id.iv_filter_sales);
            ivDot = findViewById(R.id.iv_greendot_sales);
            rl_title = albView.findViewById(R.id.rl_title);
            tv_Count = findViewById(R.id.tv_Count);
            tvSubTotal = findViewById(R.id.tv_sub_total_val_sales);
            tvVat = findViewById(R.id.tv_vat_val_sales);
            tvTotalAmount = findViewById(R.id.tv_total_val_sales);
            tvNoData = findViewById(R.id.tv_nodata_sales);
            tvOrdQtyLabel = findViewById(R.id.ord_qty);
            tvPriceOD = findViewById(R.id.priceOD);
            tvQtyOD = findViewById(R.id.rec_qty1);
            tvPriceLabel = findViewById(R.id.price);
            tvQtyLabel = findViewById(R.id.rec_qty);
            rlFilterCollection = findViewById(R.id.rl_filter_collection_detail);
            rlFooter = findViewById(R.id.rl_total_sales);
            liDivider = findViewById(R.id.lin_divider1);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            iv_forcaste = findViewById(R.id.iv_forcaste);
            iv_must_sell = findViewById(R.id.iv_must_sell);
            ivFrqBoughtItems = findViewById(R.id.iv_freq_bought_items);
            tv_must_sell = findViewById(R.id.tv_must_sell);
            tv_forcaste = findViewById(R.id.tv_forcaste);
            ll_must_sell = findViewById(R.id.ll_must_sell);
            ll_fore_casted = findViewById(R.id.ll_fore_casted);
            li_FreqBoughtItem = findViewById(R.id.ll_freq_bought_items);
            ll_promotion = findViewById(R.id.ll_promotion);
            iv_promotion = findViewById(R.id.iv_promotion);
            btnSendForApproval = findViewById(R.id.btn_send_for_approval_sales);
            rlRefresh = findViewById(R.id.rl_refresh_sales);
            rlItemSummary = findViewById(R.id.rl_items);

            orderTypeList = new ArrayList<>();
            itemList = new ArrayList<>();
            subCatList = new ArrayList<>();
            categoryList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            progressBarNew = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            new DismissKeyboard(this, findViewById(R.id.layout_sales));
            if (logFile == null)
                logFile = new LogFile(this);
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

            tvActivityTitle.setText(getText(R.string.sales));
            btnProceed.setVisibility(View.VISIBLE);
            tvOrdQtyLabel.setVisibility(View.GONE);
            tvPriceOD.setVisibility(View.GONE);
            tvQtyOD.setVisibility(View.GONE);
            tvPriceLabel.setVisibility(View.VISIBLE);
            tvQtyLabel.setVisibility(View.VISIBLE);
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
            rvItems = findViewById(R.id.rv_items_sales);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            //rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            //  setCustomerLayoutManager();
            salesItemsAdapter = new SalesAdapter(this, sales_details, isPage, isApproved, customer_id, payment_type);
//        collection_ItemsAdapter = new CollectionDetailAdapter(collection_details, isPage);
            rvItems.setAdapter(salesItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

  /*  private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }*/


    private void clearData() {
        sales_details.clear();
        salesItemsAdapter.notifyDataSetChanged();
    }

    private void clearDataAR() {
        item_list_AR.clear();
    }

    private boolean must_sell_item_condition(int no, int must_sell_with_van_with_qty, int must_sell_with_van_without_qty, int mustsell_with_vanstk, int must_sell_item_count) {
        boolean allow = true;
        int mussellno = no;
        acheivedno = 0;
        int mustsellitemonlist = 0;
        int vanstockwithmustsell = 0;
        try {
            if (isPage.equals("orderDelivery")) {
                return allow;
            }
//        sales_details_must_sell.clear();
//        sales_details_must_sell = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();//customer_id, payment_type);
//        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//        for (int i = 0; i < sales_details_must_sell.size(); i++) {
//            if (!((sales_details_must_sell.get(i).getCaseQty().equals("0")) & (sales_details_must_sell.get(i).getPieceQty().equals("0")))) {
//                if(sales_details_must_sell.get(i).getIs_mus_sell_item().equals("Y"))
//                {
//                    acheivedno=acheivedno+1;
//                    vanstockwithmustsell=vanstockwithmustsell+1;
//                }
//
//            }
//            else {
//
//                if(sales_details_must_sell.get(i).getIs_mus_sell_item().equals("Y"))
//                {
//                    vanstockwithmustsell=vanstockwithmustsell+1;
//                }
//
//            }
//
//        }
            if (no == 0) {
                if (must_sell_item_count > 0) {
                    if (must_sell_with_van_with_qty != mustsell_with_vanstk) {
                        allow = false;
                    } else {
                        allow = true;
                    }
                } else {
                    allow = true;
                }
            } else {
                if (must_sell_with_van_with_qty < no) {
                    if (must_sell_with_van_with_qty != mustsell_with_vanstk) {
                        allow = false;
                    } else {
                        allow = true;
                    }
                } else {
                    allow = true;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        return allow;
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

//    @RequiresApi(api = Build.VERSION_CODES.O)

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {
                if (PriceChangeApprovalStatusTableAdapter.IsPriceChangeApproved() > 0) {
//                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change_approval), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                } else if (PriceChangeTempTableAdapter.IsPriceChangeApproved() > 0) {
                    //  cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (CustomerTableAdapter.getPriceChangeFlag(customer_id).equals("Y")) {
//                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                        } else {
//                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.exit_while_price_change), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                        }
                    } else {
                        if (isDataChangeInAddNew()) {
//                            if (languageManager.getLang().equals("en")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                            }
                        } else {
//                            if (languageManager.getLang().equals("en")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                            } else {
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                            }
                        }
                    }
                } else if (isDataChangeInAddNew()) {
//                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes_It_will_remove_the_entered_item_qty), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                } else {
//                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                }

            });

            btnProceed.setOnClickListener(view -> {
                etSearch.requestFocus();

                if (etSearch.getText().toString().trim().length() > 0 || categorySpinner.getSelectedItemPosition() > 0) {
                    setCategorySpinner();
                    etSearch.setText("");
                    i = 1;
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        } else {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                        }
                    } else if (isPage.equals("recentSales")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("orderDelivery")) {
                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("offTakeSales")) {
                        getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                    } else {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_remove_all_filters), getResources().getString(R.string.ok), "", "");
                    return;
                }
                ////////////

                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                int freqItem_item_count = RouteItemsTableAdapter.getFreqItemCount1(customer_id);
                int freqBoughtItem_item_count = RouteItemsTableAdapter.getFreqItemCount(customer_id);

                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else if (checkZeroPricing()) {
                    showAlertDialog(getResources().getString(R.string.alert), ZeroQtyItemName + getResources().getString(R.string.Item_price_is_zero_unable_to_proceed_with_a_zero_price), getResources().getString(R.string.ok), "", "");
                } else if (!checkWithVanStock() && !isPage.equals("orderDelivery")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock), getResources().getString(R.string.ok), "", "");
                } else if (!isBatchDataSelected() && "recentSales".equals(isPage)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.pls_select_batch_and_serial_detail), getResources().getString(R.string.ok), "", "");
                } else if (!isBatchDataSelected() && "suggestedSales".equals(isPage)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.pls_select_batch_and_serial_detail), getResources().getString(R.string.ok), "", "");
                } else if (!isBatchDataSelected() && "offTakeSales".equals(isPage)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.pls_select_batch_and_serial_detail), getResources().getString(R.string.ok), "", "");
                }
                else if(!getCalculatedBatchNew().equals("Y")){
                    BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("isPage", "delivery");
                    bundle.putString("itemId", getCalculatedBatchNew());
                    bundle.putString("isIssue", "finalQtyIssue");
                    undoDialogFragment.setArguments(bundle);
                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
                }
                else {
//                if (languageManager.getLang().equals("en")) {


                    int mustsell_with_vanstk_with_qty = RouteItemsTableAdapter.getmustsell_with_vanstk_with_qty(customer_id);
                    int mustsell_with_vanstk_without_qty = RouteItemsTableAdapter.getmustsell_with_vanstk_without_qty(customer_id);
                    int mustsell_with_vanstk = RouteItemsTableAdapter.getmustsell_with_vanstk(customer_id);
                    int mustsell_item_count = RouteItemsTableAdapter.getmustsell_item_count(customer_id);
                    if (must_sell_item_condition(Integer.parseInt(cusData.getRcs_no_must_sell_itm()), mustsell_with_vanstk_with_qty, mustsell_with_vanstk_without_qty, mustsell_with_vanstk, mustsell_item_count)) {
                        if (freqCount(freqItem_item_count)) {
                            if (freqBoughtItem_item_count == freqItem_item_count) {
                                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                            } else {
                                showAlertDialog(getResources().getString(R.string.suggested_items_available), getResources().getString(R.string.some_frequently_bought_items_are_not_included_in_your_invoice), getResources().getString(R.string.continue_without), getResources().getString(R.string.add_items), "proceed");
                            }
                        } else {
                            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                        }
                    } else {
                        if (mustSellApprovalStatus.equals("A")) {
                            if (freqCount(freqItem_item_count)) {
                                if (freqBoughtItem_item_count == freqItem_item_count) {
                                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                                } else {
                                    showAlertDialog(getResources().getString(R.string.suggested_items_available), getResources().getString(R.string.some_frequently_bought_items_are_not_included_in_your_invoice), getResources().getString(R.string.continue_without), getResources().getString(R.string.add_items), "proceed");
                                }
                            } else {
                                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                            }
                        } else {
                            if (cusData.getRcs_IsMustSellApproval().equals("Y"))
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + getResources().getString(R.string.out_of) + String.valueOf(mustsell_with_vanstk) + getResources().getString(R.string.must_sell_items_selected), getResources().getString(R.string.Send_approval), getResources().getString(R.string.Cancel), "MustSellApproval");
                            else
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + getResources().getString(R.string.out_of) + String.valueOf(mustsell_with_vanstk) + getResources().getString(R.string.must_sell_items_selected_only), getResources().getString(R.string.ok), "", "");
                        }
                    }

//                }
                    ///
//                else {
////                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "proceedA");
//                    int mustsell_with_vanstk_with_qty = RouteItemsTableAdapter.getmustsell_with_vanstk_with_qty(customer_id);
//                    int mustsell_with_vanstk_without_qty = RouteItemsTableAdapter.getmustsell_with_vanstk_without_qty(customer_id);
//                    int mustsell_with_vanstk = RouteItemsTableAdapter.getmustsell_with_vanstk(customer_id);
//                    int mustsell_item_count = RouteItemsTableAdapter.getmustsell_item_count(customer_id);
//                    if (must_sell_item_condition(Integer.parseInt(cusData.getRcs_no_must_sell_itm()), mustsell_with_vanstk_with_qty, mustsell_with_vanstk_without_qty, mustsell_with_vanstk, mustsell_item_count)) {
//                        if(freqCount(freqItem_item_count)) {
//                            if (freqBoughtItem_item_count == freqItem_item_count) {
//                                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceedA");
//                            }else {
//                                showAlertDialog(getResources().getString(R.string.suggested_items_available), getResources().getString(R.string.some_frequently_bought_items_are_not_included_in_your_invoice),getResources().getString(R.string.add_items),getResources().getString(R.string.continue_without),"proceedA");
//                            }
//                        }else {
//                            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceedA");
//                        }
//                    }
//
//                    else {
//                        if (mustSellApprovalStatus.equals("A"))
//                        {
//                            if(freqCount(freqItem_item_count)) {
//                                if (freqBoughtItem_item_count == freqItem_item_count) {
//                                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceedA");
//                                }else {
//                                    showAlertDialog(getResources().getString(R.string.suggested_items_available), getResources().getString(R.string.some_frequently_bought_items_are_not_included_in_your_invoice),getResources().getString(R.string.add_items),getResources().getString(R.string.continue_without),"proceedA");
//                                }
//                            }else {
//                                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceedA");
//                            }
//                        }
//                        else {
//                            if (cusData.getRcs_IsMustSellApproval().equals("Y"))
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + getResources().getString(R.string.out_of) + String.valueOf(mustsell_with_vanstk) + getResources().getString(R.string.must_sell_items_selected), getResources().getString(R.string.Send_approval), getResources().getString(R.string.Cancel), "MustSellApproval");
//                            else
//                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + getResources().getString(R.string.out_of) + String.valueOf(mustsell_with_vanstk) + getResources().getString(R.string.must_sell_items_selected_only), getResources().getString(R.string.ok), "", "");
//                        }
//                    }
//
//                }
                }
//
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


                    } else {
                        ivClear.setVisibility(View.INVISIBLE);

                        rvItems.scrollToPosition(0);
//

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
                        //salesItemsAdapter.updateList(filter(editable.toString().toLowerCase()));
//
//                         pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
//                    if (Integer.parseInt(pKey) > 0) {
//                        if(isPage.equals("orderDelivery")) {
//                            getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
//                        }
//                        else
//                        {
//                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
//
//                        }
//                    }
//                    else if (isPage.equals("recentSales")) {
//                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("suggestedSales")){
//                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//                    else if(isPage.equals("orderDelivery")){
//                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }
//
//                    else {
//                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),etSearch.getText().toString(),1,"normal");
//                    }


                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        //salesItemsAdapter.updateList(sales_details);
//                    rvItems.scrollToPosition(0);
//                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
//                    if (Integer.parseInt(pKey) > 0) {
//                        if (categoryList.size() > 0 && subCatList.size() > 0) {
//                            if(isPage.equals("orderDelivery")) {
//                                getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
//                            }
//                            else
//                            {
//                                getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
//
//                            }
//                        }
//                    }
//                    else if (isPage.equals("recentSales")) {
//                        if (categoryList.size() > 0 && subCatList.size() > 0) {
//                            getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
//                        }
//                    }
//                    else if (isPage.equals("suggestedSales")) {
//                        if (categoryList.size() > 0 && subCatList.size() > 0) {
//                            getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
//                        }
//                    }
//                    else if(isPage.equals("orderDelivery")) {
//                        if (categoryList.size() > 0 && subCatList.size() > 0) {
//                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
//                        }
//                    }
//                   else {
//                        if (categoryList.size() > 0 && subCatList.size() > 0) {
//                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
//                        }
//                    }
//
                    }

                }

            });
            etSearch.setOnEditorActionListener(new TextView.OnEditorActionListener() {
                @Override
                public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
                    if (actionId == EditorInfo.IME_ACTION_DONE) {
                        if (etSearch.getText().length() > 0) {
                            ivClear.setVisibility(View.VISIBLE);


                            pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                            if (Integer.parseInt(pKey) > 0) {
                                if (isPage.equals("orderDelivery")) {
                                    getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                                } else {
                                    getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                                }
                            } else if (isPage.equals("recentSales")) {
                                getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else if (isPage.equals("suggestedSales")) {
                                if (Unselected_fore_cast == 1) {
                                    getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                                } else {
                                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            } else if (isPage.equals("orderDelivery")) {
                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                            } else if (isPage.equals("offTakesSales")) {
                                getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            } else {
                                getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }


                        } else {
                            ivClear.setVisibility(View.INVISIBLE);
                            //salesItemsAdapter.updateList(sales_details);
                            rvItems.scrollToPosition(0);
                            pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                            if (Integer.parseInt(pKey) > 0) {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    if (isPage.equals("orderDelivery")) {
                                        getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                                    } else {
                                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                                    }
                                }
                            } else if (isPage.equals("recentSales")) {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            } else if (isPage.equals("suggestedSales")) {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    if (Unselected_fore_cast == 1) {
                                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                                    } else {
                                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
                                }
                            } else if (isPage.equals("orderDelivery")) {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                                }
                            } else if (isPage.equals("offTakesSales")) {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            } else {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                }
                            }

                        }
                        return true; // Return true to indicate you have handled the action
                    }
                    return false; // Return false if you have not handled the action
                }
            });

            ll_fore_casted.setOnClickListener(view -> {
                if (Unselected_fore_cast == 0) {
                    if (isPage.equals("suggestedSales")) {
                        iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                        Unselected_fore_cast = 1;
                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                        iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                        Unselected_mus_sell = 0;
                    }
                } else {
                    if (isPage.equals("suggestedSales")) {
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
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        // getRecentOrdersFilter_must_sell("", "","", 1, "normal");
                        getRecentOrdersFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
//                        getEditOrderRequestData_must_sell(1, "normal", "", "", "");
                            getEditOrderRequestData(1, "normal", "", "", "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                        }
                    } else if (isPage.equals("suggestedSales")) {
                        // getCustomerItemsSuggestedFilter_MustSell("", "","", 1, "normal");
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("offTakesSales")) {
                        getOffTakeSalesFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        //getCustomerDataAddNewMustell("", "","", 1, "normal");
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        //getCustomerDataAddNewMustell("", "","", 1, "normal");
                    }
                    iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_fore_cast = 0;

                } else {
                    Unselected_mus_sell = 0;
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        getRecentOrdersFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData(1, "normal", "", "", "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);
                        }
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("offTakeSales")) {
                        getOffTakeSalesFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                    iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));


                }
            });

            li_FreqBoughtItem.setOnClickListener(view -> {
                if (Unselected_frequentlyBought == 0) {
                    ivFrqBoughtItems.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected_frequentlyBought = 1;
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        // getRecentOrdersFilter_must_sell("", "","", 1, "normal");
                        getRecentOrdersFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData(1, "normal", "", "", "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                        }
                    } else if (isPage.equals("suggestedSales")) {
                        // getCustomerItemsSuggestedFilter_MustSell("", "","", 1, "normal");
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("offTakeSales")) {
                        getOffTakeSalesFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        //getCustomerDataAddNewMustell("", "","", 1, "normal");
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        //getCustomerDataAddNewMustell("", "","", 1, "normal");
                    }
                } else {
                    Unselected_frequentlyBought = 0;
                    ivFrqBoughtItems.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        getRecentOrdersFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData(1, "normal", "", "", "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);
                        }
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("offTakeSales")) {
                        getOffTakeSalesFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                }

            });

            ll_promotion.setOnClickListener(view -> {
                if (Unselected_promotion == 0) {
                    iv_promotion.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected_promotion = 1;
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        // getRecentOrdersFilter_must_sell("", "","", 1, "normal");
                        getRecentOrdersFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData(1, "normal", "", "", "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                        }
                    } else if (isPage.equals("suggestedSales")) {
                        // getCustomerItemsSuggestedFilter_MustSell("", "","", 1, "normal");
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("offTakeSales")) {
                        getOffTakeSalesFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        //getCustomerDataAddNewMustell("", "","", 1, "normal");
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        //getCustomerDataAddNewMustell("", "","", 1, "normal");
                    }
                } else {
                    Unselected_promotion = 0;
                    iv_promotion.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        getRecentOrdersFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData(1, "normal", "", "", "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);
                        }
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else if (isPage.equals("offTakeSales")) {
                        getOffTakeSalesFilter("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                }

            });
            ivClear.setOnClickListener(view ->

            {
                etSearch.setText("");
                i = 1;
                pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                if (Integer.parseInt(pKey) > 0) {
                    if (isPage.equals("orderDelivery")) {
                        getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                    } else {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                    }
                } else if (isPage.equals("recentSales")) {
                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                } else if (isPage.equals("suggestedSales")) {
                    if (Unselected_fore_cast == 1) {
                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                    } else {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                    }
                } else if (isPage.equals("orderDelivery")) {
                    getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("offTakeSales")) {
                    getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                } else {
                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                }

            });

            //filter
//        ivFilter.setOnClickListener(v -> {
//            //dl_filter.openDrawer(GravityCompat.END);
//            Intent intent = new Intent(this, FilterActivity.class);
//            intent.putExtra("fromPage", "sales");
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            startActivity(intent);
//
//        });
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

                    //spinnerFilter(categoryList.get(position).getId(), "");
                    if (userSelectCategory) {
                        pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                        if (Integer.parseInt(pKey) > 0) {
                            if (isPage.equals("orderDelivery")) {
                                getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString());
                            } else {
                                getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                            }
                        } else if (isPage.equals("recentSales")) {
                            getRecentOrdersFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("suggestedSales")) {
                            if (Unselected_fore_cast == 1) {
                                getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                            } else {
                                getCustomerItemsSuggestedFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }
                        } else if (isPage.equals("orderDelivery")) {
                            getOrderDeliveryDataFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("offTakeSales")) {
                            getOffTakeSalesFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else {
                            getCustomerDataAddNew(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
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
                    //spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                    if (userSelectSubCategory) {
                        pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                        if (Integer.parseInt(pKey) > 0) {
                            if (isPage.equals("orderDelivery")) {

                                getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                            } else {
                                getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                            }
                        } else if (isPage.equals("recentSales")) {
                            getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else if (isPage.equals("suggestedSales")) {
                            if (Unselected_fore_cast == 1) {
                                getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                            } else {
                                getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                            }
                        } else if (isPage.equals("orderDelivery")) {
                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("offTakeSales")) {
                            getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                        } else {
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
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

                                pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                                if (Integer.parseInt(pKey) > 0) {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        if (isPage.equals("orderDelivery")) {

                                            getEditOrderRequestData_order_delivery(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "");
                                        } else {
                                            getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                                        }
                                    }
                                } else if (isPage.equals("recentSales")) {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
                                } else if (isPage.equals("suggestedSales")) {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        if (Unselected_fore_cast == 1) {
                                            getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
                                        } else {
                                            getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                        }
                                    }
                                } else if (isPage.equals("orderDelivery")) {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");

                                    }
                                } else if (isPage.equals("offTakeSales")) {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                                    }
                                } else {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);

                                    }
                                }
                            }
                        } else if (etSearch.getText().toString().length() > 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                                if (Integer.parseInt(pKey) > 0) {
                                    if (isPage.equals("orderDelivery")) {

                                        getEditOrderRequestData_order_delivery(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                                    } else {
                                        getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), Unselected_mus_sell, Unselected_frequentlyBought, Unselected_promotion);

                                    }
                                } else if (isPage.equals("recentSales")) {
                                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                } else if (isPage.equals("suggestedSales")) {
                                    if (Unselected_fore_cast == 1) {
                                        getCustomerItemsSuggestedFilter_fore_cast(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                    } else {
                                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                    }
                                } else if (isPage.equals("orderDelivery")) {
                                    getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                } else if (isPage.equals("offTakeSales")) {
                                    getOffTakeSalesFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
                                } else {
                                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll", Unselected_mus_sell, Unselected_promotion, Unselected_frequentlyBought);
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
                            btnSendForApproval.setAlpha(1.0f);
                            btnSendForApproval.setEnabled(true);
                            break;
                        case RecyclerView.SCROLL_STATE_DRAGGING:
                            //Scrolling now
                            btnProceed.setAlpha(0.5f);
                            btnProceed.setEnabled(false);
                            btnSendForApproval.setAlpha(0.5f);
                            btnSendForApproval.setEnabled(false);
                            break;
                        case RecyclerView.SCROLL_STATE_SETTLING:
                            //Scroll Settling
                            btnProceed.setAlpha(0.5f);
                            btnProceed.setEnabled(false);
                            btnSendForApproval.setAlpha(0.5f);
                            btnSendForApproval.setEnabled(false);
                            break;
                    }
                }
            });
            btnSendForApproval.setOnClickListener(v -> {

                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                int mustsell_with_vanstk_with_qty = RouteItemsTableAdapter.getmustsell_with_vanstk_with_qty(customer_id);
                int mustsell_with_vanstk_without_qty = RouteItemsTableAdapter.getmustsell_with_vanstk_without_qty(customer_id);
                int mustsell_with_vanstk = RouteItemsTableAdapter.getmustsell_with_vanstk(customer_id);
                int mustsell_item_count = RouteItemsTableAdapter.getmustsell_item_count(customer_id);

                if (!checkWithVanStock() && !isPage.equals("orderDelivery")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock), getResources().getString(R.string.ok), "", "");
                } else if (mustSellApprovalStatus.equals("") || mustSellApprovalStatus.equals("R")) {
                    if (!must_sell_item_condition(Integer.parseInt(cusData.getRcs_no_must_sell_itm()), mustsell_with_vanstk_with_qty, mustsell_with_vanstk_without_qty, mustsell_with_vanstk, mustsell_item_count)) {
                        if (cusData.getRcs_IsMustSellApproval().equals("Y"))
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + getResources().getString(R.string.out_of) + String.valueOf(mustsell_with_vanstk) + getResources().getString(R.string.must_sell_items_selected), getResources().getString(R.string.Send_approval), getResources().getString(R.string.Cancel), "MustSellApproval");
                        else
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + getResources().getString(R.string.out_of) + String.valueOf(mustsell_with_vanstk) + getResources().getString(R.string.must_sell_items_selected_only), getResources().getString(R.string.ok), "", "");
                    } else {
                        if (!isDataChangeInAddNew()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                        } else if (!isDataChangeForApproval()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_approval), getResources().getString(R.string.ok), "", "");
                        } else if (!isDataChangeInPriceChange()) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_for_price_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "priceChangeApproval");
                        } else {
                            sendPriceChangeApprovalPhp();
                        }
                    }
                    //    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Must_Sell_Item_Count_not_achived) + " " + String.valueOf(mustsell_with_vanstk_with_qty) + " out of " + String.valueOf(mustsell_with_vanstk) + " must sell items selected..", getResources().getString(R.string.ok), getResources().getString(R.string.cancel), "");
                } else if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else if (!isDataChangeForApproval()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_approval), getResources().getString(R.string.ok), "", "");
                } else if (!isDataChangeInPriceChange()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity_for_price_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "priceChangeApproval");
                } else {
                    sendPriceChangeApprovalPhp();
                }
            });
            rlRefresh.setOnClickListener(v -> {
                getApprovalStatus();
            });
            rlRefresh.setOnClickListener(v -> {
                getApprovalStatusMust();
            });

            rlItemSummary.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent intent = new Intent(SalesActivity.this, SalesItemListActivity.class);
                    startActivity(intent);
                }
            });

            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);
                menuObject.inflate(R.menu.eligeblepromotion);


                if (!(LoginSharedPref.getRouteType().equals("DL") || LoginSharedPref.getRouteType().equals("OD"))) {
                    MenuItem menuItem = menuObject.getMenu().findItem(R.id.delivery_note_cancel);
                    menuItem.setVisible(false); // Hides the menu item

                    MenuItem menuItem1 = menuObject.getMenu().findItem(R.id.delivery_note_no);
                    menuItem1.setVisible(false); // Hides the menu item
                    MenuItem menuItem2 = menuObject.getMenu().findItem(R.id.delivery_note_lpo);
                    menuItem2.setVisible(false); // Hides the menu item
                }

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.eli_prtn:

                                Intent intent = new Intent(SalesActivity.this, PromotionListNewActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                startActivity(intent);


                                return true;
                            case R.id.cus_itemlist:

                                Intent intent1 = new Intent(SalesActivity.this, CustomerItemListActivity.class);
                                intent1.putExtra("customer_id", customer_id);
                                intent1.putExtra("transaction_id", transaction_id);
                                startActivity(intent1);

                                return true;
                            case R.id.cus_profile:

                                Intent intent2 = new Intent(SalesActivity.this, NewCustomerProfileActivity.class);
//                                Intent intent2 = new Intent(SalesActivity.this, CustomerProfileActivity.class);
                                intent2.putExtra("customer_id", customer_id);
                                intent2.putExtra("transaction_id", transaction_id);
                                //intent2.putExtra("page", "SL");
                                startActivity(intent2);

                                return true;
                            case R.id.kpi:

                                Intent intent3 = new Intent(SalesActivity.this, KPIsActivity.class);
                                intent3.putExtra("customer_id", customer_id);
                                intent3.putExtra("transaction_id", transaction_id);
                                intent3.putExtra("frompage", "inside_customer");
                                //intent3.putExtra("page", "SL");
                                startActivity(intent3);

                                return true;
                            case R.id.insights:

                                Intent intent4 = new Intent(SalesActivity.this, KPICusOpActivity.class);
                                intent4.putExtra("customer_id", customer_id);
                                intent4.putExtra("transaction_id", transaction_id);
                                //intent4.putExtra("page", "SL");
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
    private Boolean checkZeroPricing() {
        if (LoginSharedPref.getRotAllowZeroItemPricing().equals("N")) {
            ArrayList<SalesDetailDataModel> list2 = new ArrayList<>();
            list2 = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            for (int i = 0; i < list2.size(); i++) {
                if (((list2.get(i).getH_uom_price().equals("0.00") && !list2.get(i).getH_uom_qty().equals("0")) || (list2.get(i).getL_uom_price().equals("0.00") && !list2.get(i).getL_uom_qty().equals("0")))) {
//                    showAlertDialog(getResources().getString(R.string.alert), list2.get(i).getItm_name() + "'s price is zero. Cannot proceed with zero ", getResources().getString(R.string.ok), "", "");
                    ZeroQtyItemName = RouteItemsSelUOMTableAdapter.getSingleItemName(list2.get(i).getCld_itm_id());
                    return true;
                }

            }
        }
        return false;
    }


    private void getApprovalStatus() {
//        CheckNetworkStatus status = new CheckNetworkStatus(this);
//        if (status.isConnected() != null) {
//            if (!(isFinishing()) && !progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URLNEW + GetApprovalStatusPHP)
//                    .setTag(GetApprovalStatusTag)
//                    .setKeys(GetApprovalStatusDataKeys)
//                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();
//        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok), "", GetApprovalStatusTag);
//        }
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetProductApprovalStatusPHP)
                    .setTag(GetProductApprovalStatusTag)
                    .setKeys(GetProductApprovalStatusDataKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id, priceChangeId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetProductApprovalStatusTag);
        }
    }

    private void getApprovalStatusMust() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetMustSellApprovalStatusPHP)
                    .setTag(GetMustSellApprovalStatusTag)
                    .setKeys(GetMustSellApprovalStatusKeys)
                    .setValues(new String[]{TransID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetMustSellApprovalStatusTag);
        }
    }


    private void sendPriceChangeApprovalPhp() {

//        String priceChangeSeq=CustomerTableAdapter.getSingleCustomerShortName(customer_id)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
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
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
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
                    .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId(), "", getPriceChangeApprovalJson(), "0", result_credit,LoginSharedPref.getRotCompanyCode(),cseID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", PostPriceUpdateTag);
        }
    }

    private String getPriceChangeApprovalJson() {
        //{ItemId , HigherUOM, HigherQty , stdHprice, chngdHprice ,LowerUOM, LowerQty ,stdLprice,chngdLprice,ReasonId}
        // ArrayList<SpinnerDataModelUOM> data = PriceChangeTempTableAdapter.getPriceChangeDataForApproval();
        String hLimit = "", lLimit = "";
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        try {
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty()) > 0) {
                    obj = new JSONObject();
                    try {
                        hLimit = RouteItemsTableAdapter.getPrdHigherPercent(list.get(i).getCld_itm_id());
                        lLimit = RouteItemsTableAdapter.getPrdLowerPercent(list.get(i).getCld_itm_id());

                        if (PriceChangeTempTableAdapter.IsItemExistsInDbpricechange(list.get(i).getCld_itm_id()) > 0) {
                            String changedHigherprice, changedLowerPrice = "";
                            String stdHprice = PriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                            String chngdHprice = PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                            String stdLprice = PriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                            String chngdLprice = PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                            if (stdHprice.equals(chngdHprice) || Double.parseDouble(list.get(i).getH_uom_qty()) <= 0) {
                                changedHigherprice = "";
                            } else {
                                changedHigherprice = chngdHprice;
                            }
                            if (stdLprice.equals(chngdLprice) || Double.parseDouble(list.get(i).getL_uom_qty()) <= 0) {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return String.valueOf(jsonArray1);
//
    }

    private String getMustSellApprovalJson() {
        //{ItemId , HigherUOM, HigherQty , stdHprice, chngdHprice ,LowerUOM, LowerQty ,stdLprice,chngdLprice,ReasonId}
        // ArrayList<SpinnerDataModelUOM> data = PriceChangeTempTableAdapter.getPriceChangeDataForApproval();
        String hLimit = "", lLimit = "";
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        try {
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();

            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty()) > 0) {
                    obj = new JSONObject();
                    try {
                        hLimit = RouteItemsTableAdapter.getPrdHigherPercent(list.get(i).getCld_itm_id());
                        lLimit = RouteItemsTableAdapter.getPrdLowerPercent(list.get(i).getCld_itm_id());

//                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
//                        String changedHigherprice, changedLowerPrice = "";
//                        String stdHprice = PriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
//                        String chngdHprice = PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
//                        String stdLprice = PriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
//                        String chngdLprice = PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
//                        if (stdHprice.equals(chngdHprice) || Double.parseDouble(list.get(i).getH_uom_qty()) <=0) {
//                            changedHigherprice = "";
//                        } else {
//                            changedHigherprice = chngdHprice;
//                        }
//                        if (stdLprice.equals(chngdLprice) || Double.parseDouble(list.get(i).getL_uom_qty())<=0) {
//                            changedLowerPrice = "";
//                        } else {
//                            changedLowerPrice = chngdLprice;
//                        }
//                        obj.put("ItemId", list.get(i).getCld_itm_id());
//                        obj.put("HigherUOM", list.get(i).getH_uom_id());
//                        obj.put("HigherQty", list.get(i).getH_uom_qty());
//                        obj.put("stdHprice", stdHprice);
//                        obj.put("chngdHprice", changedHigherprice);
//                        obj.put("LowerUOM", list.get(i).getL_uom_id());
//                        obj.put("LowerQty", list.get(i).getL_uom_qty());
//                        obj.put("stdLprice", stdLprice);
//                        obj.put("chngdLprice", changedLowerPrice);
//                        obj.put("ReasonId", "");
//                        obj.put("Flag", "Y");
//                        obj.put("HigherLimitPercent", hLimit);
//                        obj.put("LowerLimtPercent", lLimit);
//                    } else {
                        obj.put("ItemId", list.get(i).getCld_itm_id());
                        obj.put("HigherUOM", list.get(i).getH_uom_id());
                        obj.put("HigherQty", list.get(i).getH_uom_qty());
//                        obj.put("stdHprice", list.get(i).getH_uom_price());
//                        obj.put("chngdHprice", "");
                        obj.put("LowerUOM", list.get(i).getL_uom_id());
                        obj.put("LowerQty", list.get(i).getL_uom_qty());
                        obj.put("IsMustSell", list.get(i).getIs_mus_sell_item());
//                        obj.put("stdLprice", list.get(i).getL_uom_price());
//                        obj.put("chngdLprice", "");
//                        obj.put("ReasonId", "");
//                        obj.put("Flag", "N");
//                        obj.put("HigherLimitPercent", hLimit);
//                        obj.put("LowerLimtPercent", lLimit);
//                    }


                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray1.put(obj);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return String.valueOf(jsonArray1);
    }

    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data = SalesBatchTableAdapter.getAllBatchDataForInvoice();


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {

                    obj.put("PrdID", data.get(i).getItemId());
                    obj.put("BatchNum", data.get(i).getBatch_Code());
                    obj.put("BatchExpiry", data.get(i).getBatch_Date());
                    obj.put("BatchQty", data.get(i).getLiQty());
//                    obj.put("LoadInQty", data.get(i).getLiQty());
//                    obj.put("prdID", data.get(i).getItemId());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
                //return String.valueOf(jsonArray);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return String.valueOf(jsonArray);
    }
    @Override
    public void PlusPressed(int pos) {
        try {

            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(sales_details.get(pos).getCld_itm_id());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(sales_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(sales_details.get(pos).getSelectedLowerUom()));
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setHigherSpclPriceId(sales_details.get(pos).getHigherSpclPriceId());
                list.setLowerSpclPriceId(sales_details.get(pos).getLowerSpclPriceId());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                list.setDiscount("0.00");
                list.setTransactionType("SL");
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                list.setIsPriceChange(sales_details.get(pos).getIsPriceChange());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, sales_details.get(pos).getCld_itm_id()));
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setUpc(sales_details.get(pos).getUpc());
                list.setSpec(sales_details.get(pos).getSpec());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequest(model);
                priceCalculation();
            } else if (Double.parseDouble(sales_details.get(pos).getCaseQty()) > 0 || Double.parseDouble(sales_details.get(pos).getPieceQty()) > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(sales_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(sales_details.get(pos).getSelectedLowerUom()));
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                list.setHigherSpclPriceId(sales_details.get(pos).getHigherSpclPriceId());
                list.setLowerSpclPriceId(sales_details.get(pos).getLowerSpclPriceId());
                list.setDiscount("0.00");
                list.setTransactionType("SL");
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, sales_details.get(pos).getCld_itm_id()));
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(sales_details.get(pos).getUpc());
                list.setIsPriceChange(sales_details.get(pos).getIsPriceChange());
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setSpec(sales_details.get(pos).getSpec());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequest(model);
                priceCalculation();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void reloadData(int pos) {
        salesItemsAdapter.notifyItemChanged(pos);
    }

    public void SaveHeader() {

    }
    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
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
        }
        else {
            return exceeded;
        }
    }

    @Override
    public void SaveData(String Comment, String isPage) {
        try {
            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            long pKey1 = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customer_id);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setRemarks(Comment);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            chmodel.setPayment_type(payment_type);
            chmodel.setScheduledRequestNumber("0");
            chmodel.setRetType("");
            chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
            chmodel.setDelNoteInvoiceType("INV");

            //chmodel.setVat(Double.parseDouble(tvVat.getText().toString().trim()));
            //chmodel.setTotalSalesAmt(Double.parseDouble(tvTotalAmount.getText().toString().trim()));

            Double subtotal = Double.parseDouble(stvSubTotal.trim());
            Double vat = Double.parseDouble(stvVat.trim());
            Double tot = subtotal + vat;

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
//        if ((isPage.equals("edit"))){

//        }
            if (Integer.parseInt(pKey) > 0) {
                SalesTransactionDetailTableAdapter.deleteCollectionForSL(Integer.parseInt(pKey));
            }
            pKey1 = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);

            String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                    + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;

            long headerkey = 0;
            headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey1));
            SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvSubTotal.trim()));
//        SalesTransactionHeaderTableAdapter.updateInvoiceAmount(headerkey,tot);
//        SalesTransactionHeaderTableAdapter.updateVatAmount(headerkey,vat);
            SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);
            if (headerkey > 0) {
                //SalesTransactionHeaderTableAdapter.updateSalesNumber(headerkey, orderNumber);
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                ArrayList<SalesDetailDataModel> listNew = new ArrayList<>();
                listNew = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
                for (int i = 0; i < listNew.size(); i++) {
                    if (!((Double.parseDouble(listNew.get(i).getH_uom_qty()) == 0) & (Double.parseDouble(listNew.get(i).getL_uom_qty()) == 0))) {
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(headerkey));
                        list.setCld_itm_id(listNew.get(i).getCld_itm_id());
                        list.setCasePrice(listNew.get(i).getH_uom_price());
                        list.setTransactionType("SL");//SL for sales
                        list.setPiecePrice(listNew.get(i).getL_uom_price());
                        list.setCaseQty(listNew.get(i).getH_uom_qty());
                        list.setPieceQty(listNew.get(i).getL_uom_qty());
                        list.setElgretcaseQty("0");
                        list.setElgretpieceQty("0");
                        list.setLineTotal(listNew.get(i).getLineTotal());
                        list.setOdd_TotalQty(listNew.get(i).getOdd_TotalQty());
                        list.setHigherSpclPriceId(listNew.get(i).getHigherSpclPriceId());
                        list.setLowerSpclPriceId(listNew.get(i).getLowerSpclPriceId());
                        String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                        if (enabled.equals("Y")) {
                            list.setVatPercent(listNew.get(i).getVatPercent());
                        } else {
                            list.setVatPercent("0.00");
                        }

                        //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,sales_details.get(i).getCld_itm_id()));
                        list.setUpc(listNew.get(i).getUpc());
                        list.setIsPriceChange(listNew.get(i).getIsPriceChange());
                        list.setRet_Invoice_No("0");
                        list.setSpec(listNew.get(i).getSpec());
                        model.add(list);
                    }
                }
                SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
                if (logFile != null) {
                    logFile.generateHeadLineLog("Invoice data");
                    //logFile.generateKeyValueLog("OrderNumber", orderNumber);
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
//                logFile.generateKeyValueLog("OrderTypeID", otyID);
//                if (isPage.equals("collection")) {
//                    logFile.generateKeyValueLog("ClrID", clrID);
//                } else {
//                    logFile.generateKeyValueLog("ClrID", "0");
//                }
//                logFile.generateKeyValueLog("RoomNumber/Staff", etRoomNo.getText().toString().trim());
                    logFile.generateKeyValueLog("Remark", Comment);
                    logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                    logFile.generateKeyValueLog("Vat", stvVat.trim());
                    logFile.generateKeyValueLog("Total", stvTotalAmount.trim());
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                    logFile.generateValueLog(head);
                    for (int i = 0; i < listNew.size(); i++) {
                        if ((!(listNew.get(i).getH_uom_qty().equals("0")) || !(listNew.get(i).getL_uom_qty().equals("0")))) {
                            String value = " " + listNew.get(i).getCld_itm_id() + "    " +
                                    listNew.get(i).getH_uom_price() + "    " + listNew.get(i).getL_uom_price() + "    " +
                                    listNew.get(i).getH_uom_qty() + "    " + listNew.get(i).getL_uom_qty();
                            logFile.generateValueLog(value);
                        }
                    }
                }
//
                finish();
            }

            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }




    public ArrayList<SalesDetailDataModel> filter(String searchKey) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
            String s = model.getItm_code().toString();
            if (model.getItm_code().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey) || model.getItm_name_arabic().toLowerCase().contains(searchKey)) {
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

    private void sendMustSellApprovalPhp() {

//        String priceChangeSeq=CustomerTableAdapter.getSingleCustomerShortName(customer_id)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
        String creditlimit ="";
        String priceReqNumber = RouteTableAdapter.GetPriceChangeSequence();

        priceChangeId = "MST_"+LoginSharedPref.getRouteCode() + "_" +customer_id+ "_" +DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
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
                    .setUrl(URLNEW + PostMustSellApprovalPHP)
                    .setTag(PostMustSellApprovalTag)
                    .setKeys(PostMustSellApprovalKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),"P",getMustSellApprovalJson(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"","SL",customer_id,getItemBatchInfo(),LoginSharedPref.getRotCompanyCode(),cseID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", PostMustSellApprovalTag);
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                SalesTransactionHeaderTableAdapter.updatePCH_ID("");
                SalesTransactionHeaderTableAdapter.updateMSA_ID("");
                FilterTableAdapter.clearAllFiltersForPage("sales");

                if (isPage.equals("orderDelivery")) {
                    SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    QualificationQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                    SalesBatchTableAdapter.deleteBatchTable();
                    finish();
                } else
                {
                    // Intent intent = new Intent(SalesActivity.this, NewSalesJobActivity.class);
                    Intent intent = new Intent(SalesActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);

                    SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    QualificationQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
//                SalesBatchTableAdapter.deleteBatchTable();
                    SalesBatchTableAdapter.UpdateIsCheckedAndType("S", "Y");
                    SalesBatchTableAdapter.deleteBatchRecord("SL", "Y");

                    startActivity(intent);
                    finish();
                }
            } else if (String.valueOf(tag).equals("MustSellApproval")) {
                sendMustSellApprovalPhp();
            } else if (String.valueOf(tag).equals("continue")) {
                double graceamt = 0.0;
                double creditamt = 0.0;
                getCustomerDataAR();

                String graceAmountStr = cusData.getRcs_Grace_Amount();
                String creditAmountStr = cusData.getRcs_TotalCreditLimit();
                graceamt = Double.parseDouble(graceAmountStr);
                creditamt = Double.parseDouble(creditAmountStr);
                double creditlimit = creditamt - graceamt;
                double usedcreditlimit = 0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                usedcreditlimit = getTotalBalance();
                double balncegrace = creditamt - usedcreditlimit;
                double pdcamount = getTotalBalancepdc();
                usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
                if (creditlimit < usedcreditlimit && balncegrace > 0) {
                    showAlertDialog("", "Your Current Outstanding Amount is  " + usedcreditlimit + " Current Invoice Amount " + stvTotalAmount + " You Credit Limit " + creditlimit + " has been Exceedeed and you have a pending Grace Limit of " + balncegrace + "  available out of " + graceamt, getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                } else if (creditlimit < usedcreditlimit) {
                    showAlertDialog("", "Your Current Outstanding Amount is  " + usedcreditlimit + " Current Invoice Amount is " + stvTotalAmount + " You Credit Limit " + creditlimit + " has been Exceedeed .You are continuing with the invoice even though the credit limit has been exceeded.", getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                } else {
                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                }
            } else if (String.valueOf(tag).equals("proceed")) {

                //if(chkQtyandStockExceed)
                //{
                //    return;
                //}

                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                progressBar.setCancelable(false);
                progressBar.show();
                long pKey1 = 0;
                SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                chmodel.setTransactionID(transaction_id);
                chmodel.setCusId(customer_id);
                chmodel.setUsrId(LoginSharedPref.getUsrId());
                if (isPage.equals("orderDelivery")) {
                    chmodel.setOrd_ID(salID);
                } else {
                    chmodel.setOrd_ID("0");
                }
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setPayment_type(payment_type);
                chmodel.setScheduledRequestNumber("0");
                chmodel.setRetType("");
                chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
                chmodel.setDelNoteInvoiceType("INV");

                Double subtotal = Double.parseDouble(stvSubTotal.trim());
                Double vat = Double.parseDouble(stvVat.trim());
                Double tot = subtotal + vat;

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                if (Integer.parseInt(pKey) > 0) {
                    SalesTransactionDetailTableAdapter.deleteCollectionForSL(Integer.parseInt(pKey));
                }
                pKey1 = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);


                String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;


                long headerkey = 0;
                headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey1));
//            SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvSubTotal.trim()));
//
//            SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);

                if (headerkey > 0) {
                    sales_details.clear();
                    sales_details = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();//customer_id, payment_type);
                    ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
                    Double grandtotalline = 0.0;
                    Double grandvatline = 0.0;

                    for (int i = 0; i < sales_details.size(); i++) {
                        double hQty = toDouble(sales_details.get(i).getCaseQty());
                        double lQty = toDouble(sales_details.get(i).getPieceQty());
                        if (!((hQty == 0) & (lQty == 0))) {
                            SalesDetailDataModel list = new SalesDetailDataModel();
                            list.setCld_clr_id(String.valueOf(headerkey));
                            list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                            list.setTransactionType(sales_details.get(i).getTrans_type());//SL for sales
                            list.setH_uom_price(sales_details.get(i).getCasePrice());
                            list.setL_uom_price(sales_details.get(i).getPiecePrice());
                            list.setH_uom_qty(sales_details.get(i).getCaseQty());
                            list.setL_uom_qty(sales_details.get(i).getPieceQty());
                            list.setH_uom_id(sales_details.get(i).getSelectedHigherUom());
                            list.setL_uom_id(sales_details.get(i).getSelectedLowerUom());

                            list.setH_uom_upc(sales_details.get(i).getHigherUpc());
                            list.setL_uom_upc(sales_details.get(i).getLowerUpc());
                            if (sales_details.get(i).getSelectedHigherUom().equals(sales_details.get(i).getSelectedLowerUom())) {
                                list.setL_uom_qty("0");
                                list.setL_uom_id("0");
                                list.setL_uom_upc("0");
                                list.setL_uom_price("0");

                            }
                            list.setElgretcaseQty("0");
                            list.setElgretpieceQty("0");
                            Double totalline = (toDouble(sales_details.get(i).getCaseQty()) * toDouble(sales_details.get(i).getCasePrice())) +
                                    (toDouble(sales_details.get(i).getPieceQty()) * toDouble(sales_details.get(i).getPiecePrice()));


                            grandtotalline = grandtotalline + totalline;
                            //list.setLineTotal(sales_details.get(i).getLineTotal());
                            list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));
                            list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                            if (enabled.equals("Y")) {
                                list.setVatPercent(sales_details.get(i).getVatPercent());
                            } else {
                                list.setVatPercent("0.00");
                            }

                            double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * totalline));
                            grandvatline = grandvatline + vatline;

                            //list.setVatPercent(sales_details.get(i).getVatPercent());
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
//                            Log.d("lineTotal", sales_details.get(i).getLineTotal());
                            list.setUpc(sales_details.get(i).getUpc());
                            list.setIsPriceChange(sales_details.get(i).getIsPriceChange());
                            list.setRet_Invoice_No("0");
                            list.setSpec(sales_details.get(i).getSpec());
                            list.setHigherSpclPriceId(sales_details.get(i).getHigherSpclPriceId());
                            list.setLowerSpclPriceId(sales_details.get(i).getLowerSpclPriceId());
                            model.add(list);
                        }
                    }

//
                    SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);


                    SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, grandtotalline);

                    SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, grandvatline);

                    if (logFile != null) {
                        logFile.generateHeadLineLog("Invoice data");

                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                        logFile.generateKeyValueLog("Vat", stvVat.trim());
                        logFile.generateKeyValueLog("Total", stvTotalAmount.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < temp_sales_details.size(); i++) {
                            if ((!(temp_sales_details.get(i).getH_uom_qty().equals("0")) || !(temp_sales_details.get(i).getL_uom_qty().equals("0")))) {
                                String value = " " + temp_sales_details.get(i).getCld_itm_id() + "    " +
                                        temp_sales_details.get(i).getH_uom_price() + "    " + temp_sales_details.get(i).getL_uom_price() + "    " +
                                        temp_sales_details.get(i).getH_uom_qty() + "    " + temp_sales_details.get(i).getL_uom_qty();
                                logFile.generateValueLog(value);
                            }
                        }
                    }

                    if (!getOrderDeliveryQtychange() && isPage.equals("orderDelivery")) {


                        AddOrderDeliveryDataFG(headerkey);


                        Intent intent = new Intent(SalesActivity.this, InvoiceSummaryActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("salID", salID);
                        intent.putExtra("headIdRecent", headIdRecent);
                        startActivity(intent);
                        finish();


                    } else {
//                    Intent intent = new Intent(SalesActivity.this, PromotionListActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("header_id", String.valueOf(pKey));
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("salID", salID);
//                    intent.putExtra("headIdRecent", headIdRecent);
//                    intent.putExtra("payment_type", payment_type);
//                    intent.putExtra("routeType", "SL");
//                    if (isPage.equals("edit")) {
//                        intent.putExtra("remarks", comments);
//                    }
//                    startActivity(intent);
//                    finish();


                        getPromotiondata();
                        if (pomotionList.size() > 0) {

                            if (Integer.parseInt(pKey) > 0) {
                                SalesBatchTableAdapter.UpdateIsCheckedStatus("S", "Y", "FG");
                                FreeGoodTempBatchAdapter.deleteBatchTable();
                                FreeGoodTempPromoTableAdapter.deleteBatchTable();
                                AssignmentQtyTableAdapter.deleteByPrmType("FG");
                            }

                            Intent intent = new Intent(SalesActivity.this, PromotionReviewActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("isPage", isPage);
                            //intent.putExtra("comments", comments);
                            if (isPage.equals("edit")) {
                                intent.putExtra("comments", comments);
                            }
                            intent.putExtra("routeType", "SL");
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("is_order_promo", "N");
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);
                            intent.putExtra("pKey", pKey);
                            intent.putExtra("Type", Type);
                            startActivity(intent);
                            finish();

                        } else {
                            Intent intent = new Intent(SalesActivity.this, NewSalesJobDynamicActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);

//                        SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
//                        SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
//                        SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
//                        PriceChangeTempTableAdapter.deletePriceChangeTable();
//                        PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
//                        AssignmentQtyTableAdapter.deletetempAssignmentData();
//                        QualificationQtyTableAdapter.deletetempAssignmentData();
//                        LineItemDiscTableAdapter.deletePromoRangeData();
//                        TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                            startActivity(intent);
                            finish();

                        }
                    }

                }

                progressBar.dismiss();


            } else if (String.valueOf(tag).equals("priceChangeApproval")) {
                sendPriceChangeApprovalPhp();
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("frqBoughtItem")) {
                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
            } else if (String.valueOf(tag).equals("backA")) {
                FilterTableAdapter.clearAllFiltersForPage("sales");
                if (isPage.equals("orderDelivery")) {
                    SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    QualificationQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                    SalesBatchTableAdapter.deleteBatchTable();

                    finish();
                } else {
                    //Intent intent = new Intent(SalesActivity.this, NewSalesJobActivity.class);
                    Intent intent = new Intent(SalesActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);

                    SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    QualificationQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
//                SalesBatchTableAdapter.deleteBatchTable();
                    SalesBatchTableAdapter.UpdateIsCheckedAndType("S", "Y");
                    startActivity(intent);
                    finish();
                }

            } else if (String.valueOf(tag).equals("proceedA")) {


                //if(chkQtyandStockExceed)
                //{
                //    return;
                //}
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);


                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                progressBar.setCancelable(false);
                progressBar.show();
                long pKey1 = 0;
                SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                chmodel.setTransactionID(transaction_id);
                chmodel.setCusId(customer_id);
                chmodel.setUsrId(LoginSharedPref.getUsrId());
                if (isPage.equals("orderDelivery")) {
                    chmodel.setOrd_ID(salID);
                } else {
                    chmodel.setOrd_ID("0");
                }
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setPayment_type(payment_type);
                chmodel.setScheduledRequestNumber("0");
                chmodel.setRetType("");
                chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
                chmodel.setDelNoteInvoiceType("INV");

                Double subtotal = Double.parseDouble(stvSubTotal.trim());
                Double vat = Double.parseDouble(stvVat.trim());
                Double tot = subtotal + vat;

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                if (Integer.parseInt(pKey) > 0) {
                    SalesTransactionDetailTableAdapter.deleteCollectionForSL(Integer.parseInt(pKey));
                }
                pKey1 = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);


                String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;

                long headerkey = 0;
                headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey1));
                SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvSubTotal.trim()));

                SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);
                if (headerkey > 0) {

                    temp_sales_details = TemporarySalesRequestTableAdapter.getNewCollectionDetails();//customer_id, payment_type);

                    ArrayList<SalesDetailDataModel> model = new ArrayList<>();

                    for (int i = 0; i < temp_sales_details.size(); i++) {
                        if (!((temp_sales_details.get(i).getH_uom_qty().equals("0")) & (temp_sales_details.get(i).getL_uom_qty().equals("0")))) {
                            SalesDetailDataModel list = new SalesDetailDataModel();
                            list.setCld_clr_id(String.valueOf(headerkey));
                            list.setCld_itm_id(temp_sales_details.get(i).getCld_itm_id());
                            list.setTransactionType(temp_sales_details.get(i).getTransactionType());//SL for sales
                            list.setH_uom_price(temp_sales_details.get(i).getH_uom_price());
                            list.setL_uom_price(temp_sales_details.get(i).getL_uom_price());
                            list.setH_uom_qty(temp_sales_details.get(i).getH_uom_qty());
                            list.setL_uom_qty(temp_sales_details.get(i).getL_uom_qty());
                            list.setH_uom_id(temp_sales_details.get(i).getH_uom_id());
                            list.setL_uom_id(temp_sales_details.get(i).getL_uom_id());
                            list.setH_uom_upc(temp_sales_details.get(i).getH_uom_upc());
                            list.setL_uom_upc(temp_sales_details.get(i).getL_uom_upc());

                            list.setHigherSpclPriceId(temp_sales_details.get(i).getHigherSpclPriceId());
                            list.setLowerSpclPriceId(temp_sales_details.get(i).getLowerSpclPriceId());

                            list.setElgretcaseQty("0");
                            list.setElgretpieceQty("0");
                            list.setLineTotal(temp_sales_details.get(i).getLineTotal());
                            list.setOdd_TotalQty(temp_sales_details.get(i).getOdd_TotalQty());
                            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                            if (enabled.equals("Y")) {
                                list.setVatPercent(temp_sales_details.get(i).getVatPercent());
                            } else {
                                list.setVatPercent("0.00");
                            }
                            //list.setVatPercent(sales_details.get(i).getVatPercent());
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
//                            Log.d("lineTotal", sales_details.get(i).getLineTotal());
                            list.setUpc(temp_sales_details.get(i).getUpc());
                            list.setIsPriceChange(temp_sales_details.get(i).getIsPriceChange());
                            list.setRet_Invoice_No("0");
                            list.setSpec(temp_sales_details.get(i).getSpec());
                            model.add(list);
                        }
                    }
                    SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Order Request data");

                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                        logFile.generateKeyValueLog("Vat", stvVat.trim());
                        logFile.generateKeyValueLog("Total", stvTotalAmount.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < temp_sales_details.size(); i++) {
                            if ((!(temp_sales_details.get(i).getH_uom_qty().equals("0")) || !(temp_sales_details.get(i).getL_uom_qty().equals("0")))) {
                                String value = " " + temp_sales_details.get(i).getCld_itm_id() + "    " +
                                        temp_sales_details.get(i).getH_uom_price() + "    " + temp_sales_details.get(i).getL_uom_price() + "    " +
                                        temp_sales_details.get(i).getH_uom_qty() + "    " + temp_sales_details.get(i).getL_uom_qty();
                                logFile.generateValueLog(value);
                            }
                        }
                    }

                    if (!getOrderDeliveryQtychange() && isPage.equals("orderDelivery")) {


                        AddOrderDeliveryDataFG(headerkey);

                        //Intent intent = new Intent(SalesActivity.this, NewSalesJobActivity.class);
                        Intent intent = new Intent(SalesActivity.this, NewSalesJobDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        //intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("salID", salID);
                        intent.putExtra("headIdRecent", headIdRecent);
                        //intent.putExtra("routeType", "SL");
                        //if (isPage.equals("edit")) {
                        //    Log.d("rem", comments);
                        //    intent.putExtra("remarks", comments);
                        //}
                        startActivity(intent);
                        finish();
                    } else {
//                    Intent intent = new Intent(SalesActivity.this, PromotionListActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("header_id", String.valueOf(pKey));
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("salID", salID);
//                    intent.putExtra("headIdRecent", headIdRecent);
//                    intent.putExtra("payment_type", payment_type);
//                    intent.putExtra("routeType", "SL");
//                    if (isPage.equals("edit")) {
//                        intent.putExtra("remarks", comments);
//                    }
//                    startActivity(intent);
//                    finish();


                        getPromotiondata();
                        if (pomotionList.size() > 0) {
                            if (Integer.parseInt(pKey) > 0) {
                                SalesBatchTableAdapter.UpdateIsCheckedStatus("S", "Y", "FG");
                                FreeGoodTempBatchAdapter.deleteBatchTable();
                                FreeGoodTempPromoTableAdapter.deleteBatchTable();
                                AssignmentQtyTableAdapter.deleteByPrmType("FG");
                            }
                            Intent intent = new Intent(SalesActivity.this, PromotionReviewActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("header_id", String.valueOf(pKey));
                            intent.putExtra("isPage", isPage);
                            //intent.putExtra("comments", comments);
                            if (isPage.equals("edit")) {
                                intent.putExtra("comments", comments);
                            }
                            intent.putExtra("routeType", "SL");
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("is_order_promo", "N");
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);
                            intent.putExtra("pKey", pKey);
                            intent.putExtra("Type", Type);
                            startActivity(intent);
                            finish();
                        } else {
                            Intent intent = new Intent(SalesActivity.this, NewSalesJobDynamicActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);

//                        SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
//                        SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
//                        SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
//                        PriceChangeTempTableAdapter.deletePriceChangeTable();
//                        PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
//                        AssignmentQtyTableAdapter.deletetempAssignmentData();
//                        QualificationQtyTableAdapter.deletetempAssignmentData();
//                        LineItemDiscTableAdapter.deletePromoRangeData();
//                        TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                            startActivity(intent);
                            finish();

                        }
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
    public Boolean isBatchDataSelected() {
        try {
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();

            for (int i = 0; i < list.size(); i++) {
//            double hQty = Double.parseDouble(list.get(i).getH_uom_qty());
//            double lQty = Double.parseDouble(list.get(i).getL_uom_qty());
                double hQty = toDouble(list.get(i).getH_uom_qty());
                double lQty = toDouble(list.get(i).getL_uom_qty());

                if (hQty > 0 || lQty > 0) {
                    String itemId = list.get(i).getCld_itm_id();
                    String Spec = list.get(i).getSpec();
                    // Check if this itemId exists in tb_salebatch
                    if (Spec.equals("Y") || Spec.equals("S")) {
                        if (!isItemInSaleBatch(itemId, Spec)) {
                            return false; // Stop further processing
                        }
                    } else {
                        return true;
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
        return true; // Proceed if all checks pass

    }
    // Function to check if item exists in tb_salebatch
    private boolean isItemInSaleBatch(String itemId,String Spec) {
        ArrayList<BatchArrayList> model1 = SalesBatchTableAdapter.getAllBatchDataCheck(itemId, Spec);
        if (model1 != null && model1.size() > 0) {
            return true;  // If the list contains items, return true
        } else {
            return false; // If the list is null or empty, return false
        }
    }

    public Boolean isDataChangeInAddNew() {

        ArrayList<SalesDetailDataModel> list = new ArrayList<>();

        try {
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,
                    getResources().getString(R.string.ok), "", "");
        }

        for (int i = 0; i < list.size(); i++) {

            double hQty = 0;
            double lQty = 0;

            try {
                hQty = Double.parseDouble(list.get(i).getH_uom_qty());
                lQty = Double.parseDouble(list.get(i).getL_uom_qty());
            } catch (Exception e) {
                // Handle invalid number format safely
            }

            if (!(hQty == 0 && lQty == 0)) {
                return true;
            }
        }

        return false;
    }
    public Boolean isDataChangeInPriceChange() {
//        String changeFlag = "N";
//        for (int i = 0; i < sales_details.size(); i++) {
//            if(PriceChangeTempTableAdapter.IsItemExistsInDbSales(sales_details.get(i).getCld_itm_id())>0) {
//                if(PriceChangeTempTableAdapter.IsUomExist(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedHigherUom())>0) {
//                    if (Double.parseDouble(sales_details.get(i).getCaseQty()) > 0) {
//                        changeFlag = "Y";
//                    } else {
//                        changeFlag = "N";
//                        break;
//
//                    }
//                }
//                if(PriceChangeTempTableAdapter.IsUomExist(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedLowerUom())>0){
//                    if (Double.parseDouble(sales_details.get(i).getPieceQty()) > 0) {
//                        changeFlag = "Y";
//
//                    } else {
//                        changeFlag = "N";
//                        break;
//
//                    }
//                }
//            }
//            else {
//                if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
//                    changeFlag = "Y";
//                }
//            }
//        }
//        if(changeFlag.equals("Y")){
//            return  true;
//        }
//        else {
//            return false;
//        }
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        try {
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        String changeFlag = "N";
        for (int i = 0; i < list.size(); i++) {
            if(PriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id())>0) {
                if(PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id())>0) {
                    if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0) {
                        changeFlag = "Y";
                    } else {
                        changeFlag = "N";
                        break;

                    }
                }
                if(PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id())>0){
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
//        String changeFlag = "N";
//        for (int i = 0; i < sales_details.size(); i++) {
//            if(PriceChangeTempTableAdapter.IsItemExistsInDbSales(sales_details.get(i).getCld_itm_id())>0) {
//                if(PriceChangeTempTableAdapter.IsUomExist(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedHigherUom())>0) {
//                    if (Double.parseDouble(sales_details.get(i).getCaseQty()) > 0) {
//                        changeFlag = "Y";
//                        break;
//                    } else {
//                        changeFlag = "N";
//
//                    }
//                }
//                else if(PriceChangeTempTableAdapter.IsUomExist(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedLowerUom())>0){
//                    if (Double.parseDouble(sales_details.get(i).getPieceQty()) > 0) {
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
////                if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
////                    changeFlag = "Y";
////                    break;
////                }
//            }
//        }
//        if(changeFlag.equals("Y")){
//            return  true;
//        }
//        else {
//            return false;
//        }
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        try {
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        String changeFlag = "N";
        for (int i = 0; i < list.size(); i++) {
            if(PriceChangeTempTableAdapter.IsItemExistsInDbSales(list.get(i).getCld_itm_id())>0) {
                if(PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getH_uom_id())>0) {
                    if (Double.parseDouble(list.get(i).getH_uom_qty()) > 0) {
                        changeFlag = "Y";
                        break;
                    } else {
                        changeFlag = "N";

                    }
                }
                else if(PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(),list.get(i).getL_uom_id())>0){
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
//                if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
//                    changeFlag = "Y";
//                    break;
//                }
            }
        }
        if(changeFlag.equals("Y")){
            return  true;
        }
        else {
            return false;
        }
    }
    public Boolean isDataChangeInCollection() {

        for (int i = 0; i < sales_details.size(); i++) {
            if (!sales_details.get(i).getQty().equals(sales_details.get(i).getReqQty())) {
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
                    fetchAddress(lat, longi, String.valueOf(location.getAccuracy()));
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude, String locaccuracy) {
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(SalesActivity.this)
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
                                    SalesActivity.this, 1000);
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

        if (FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < sales_details.size(); i++) {
                SalesDetailDataModel model = sales_details.get(i);
                if (isCategoryExists(model.getCatID()) && isSubCategoryExists(model.getSubCatID())) {
                    list.add(model);
                }
            }
            salesItemsAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
                rlFooter.setVisibility(View.INVISIBLE);
                liDivider.setVisibility(View.INVISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
                rlFooter.setVisibility(View.VISIBLE);
                liDivider.setVisibility(View.VISIBLE);
            }
            ivDot.setVisibility(View.VISIBLE);
        } else {
            salesItemsAdapter.updateList(sales_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (sales_details.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
                rlFooter.setVisibility(View.INVISIBLE);
                liDivider.setVisibility(View.INVISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
                rlFooter.setVisibility(View.VISIBLE);
                liDivider.setVisibility(View.VISIBLE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private void customAlertDialog(String title, String descr, String postiveBtn, String negativeBtn, Object supplement, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setSupplementValues(supplement)
                .setDescription(descr)
                .setTitle(title)
                .setTag(tag)
                .setListener(this)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negativeBtn)
                .show();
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


    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("sales", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getCatID())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatID()) && subCatId.equals(model.getSubCatID())) {
                    list.add(model);
                }
            }
        }
        salesItemsAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
            rlFooter.setVisibility(View.INVISIBLE);
            liDivider.setVisibility(View.INVISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
            rlFooter.setVisibility(View.VISIBLE);
            liDivider.setVisibility(View.VISIBLE);
        }
    }

    private boolean checkWithVanStock() {
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel list = sales_details.get(i);
//            double HQty = Double.parseDouble(list.getCaseQty()) * Double.parseDouble(list.getHigherUpc());
//            double LQty = Double.parseDouble(list.getPieceQty()) * Double.parseDouble(list.getLowerUpc());
//            double totalAddedQty = HQty + LQty;

            double csQty = toDouble(list.getCaseQty());
            double pcQty = toDouble(list.getPieceQty());
            double HQty = csQty * Double.parseDouble(list.getHigherUpc());
            double LQty = pcQty * Double.parseDouble(list.getLowerUpc());
            double totalAddedQty = HQty + LQty;


            if (Double.parseDouble(list.getTotalpcs()) < totalAddedQty) {
                return false;
            }
        }

        return true;
    }
    @Override
    public void callPopup(int pos) {
        try {
            Intent intent = new Intent(this, PriceChangeSalesActivity.class);
            intent.putExtra("itemId", sales_details.get(pos).getCld_itm_id());
            intent.putExtra("itemCode", sales_details.get(pos).getItm_code());
            intent.putExtra("item_image", sales_details.get(pos).getPrd_image());
            intent.putExtra("itemName", sales_details.get(pos).getItm_name());
            intent.putExtra("cusId", customer_id);
            intent.putExtra("payType", payment_type);
            intent.putExtra("higherPrice", sales_details.get(pos).getCasePrice());
            intent.putExtra("lowerPrice", sales_details.get(pos).getPiecePrice());
            intent.putExtra("fromPage", "sales");
            intent.putExtra("isApproved", sales_details.get(pos).getPriceChangeStatus());
            intent.putExtra("caseQty", sales_details.get(pos).getCaseQty());
            intent.putExtra("pieceQty", sales_details.get(pos).getPieceQty());
            intent.putExtra("higherUom", sales_details.get(pos).getSelectedHigherUom());
            intent.putExtra("lowerUom", sales_details.get(pos).getSelectedLowerUom());
            this.startActivity(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void ApprovalData(int pos) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == Constants.PostPriceUpdateTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PostPriceUpdateJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("success")) {
//                            saveApprovalData();
//                            btnSendForApproval.setVisibility(View.GONE);
//                            btnProceed.setVisibility(View.GONE);
//                            rlRefresh.setVisibility(View.VISIBLE);
//                            isApproved = "P";
//                            initCustomerRecyclerView();
                                PriceChangeSalesApprovalFragment newDialogFragment = new PriceChangeSalesApprovalFragment();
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
                        if (progressBar.isShowing() && !isFinishing()) {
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
                    if (progressBar.isShowing() && !isFinishing()) {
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
                        if (progressBar.isShowing() && !isFinishing()) {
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
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetProductApprovalStatusJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            for (int i = 0; i < sales_details.size(); i++) {
                                if (sales_details.get(i).getCld_itm_id().equals(res[i][0])) {
                                    sales_details.get(i).setPriceChangeStatus(res[i][1]);
                                }

                            }
                            salesItemsAdapter.notifyDataSetChanged();
                            for (int i = 0; i < sales_details.size(); i++) {
                                if (!res[i][1].equals("")) {
                                    btnProceed.setVisibility(View.VISIBLE);
                                    rlRefresh.setVisibility(View.GONE);
                                    if (res[i][1].equals("R")) {
                                        isApproved = "R";
                                    } else {
                                        isApproved = "A";
                                    }
//                            isApproved="Y";
                                    RouteTableAdapter.UpdatePriceChangeSequence();
                                    break;
                                } else {
                                    isApproved = "N";
                                    btnProceed.setVisibility(View.GONE);
                                    rlRefresh.setVisibility(View.VISIBLE);
                                }
                            }

//                    if (res[0][1].contains("success")) {
////                            saveApprovalData();
//                        btnSendForApproval.setVisibility(View.GONE);
//                        btnProceed.setVisibility(View.GONE);
//                        rlRefresh.setVisibility(View.VISIBLE);
//
//                    } else {
//                        showAlertDialog(res[0][0], res[0][1],
//                                "OK", "", "priceChangeApproval");
//                    }
                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][1]);
                                model.setItemId(res[i][0]);
                                model.setReqId(priceChangeId);
                                approvalList.add(model);
                            }
                            PriceChangeApprovalStatusTableAdapter.insertAllApprovalData(approvalList);

                        }
                        if (progressBar.isShowing() && !isFinishing()) {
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.PostPriceUpdateTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.PostPriceUpdateTag);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostPriceUpdatePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

        }
        if (tag == Constants.PostMustSellApprovalTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.PostMustSellApprovalTag);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostMustSellApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

        }
        if (tag == Constants.GetProductApprovalStatusTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.GetProductApprovalStatusTag);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetProductApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

        }

    }
    public Boolean isFullApprovedData() {
        int flag = 0;
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                String stdHprice = PriceChangeTempTableAdapter.getSellingPrice(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedHigherUom());
                String chngdHprice = PriceChangeTempTableAdapter.getNewPrice(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedHigherUom());
                String stdLprice = PriceChangeTempTableAdapter.getSellingPrice(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedLowerUom());
                String chngdLprice = PriceChangeTempTableAdapter.getNewPrice(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedLowerUom());

                if (sales_details.get(i).getPriceChangeStatus().equals("R")) {
                    if (stdHprice.equals(chngdHprice) && stdLprice.equals(chngdLprice)) {
                        flag = 1;
                    } else {
                        flag = 0;
                        break;
                    }
                } else {
                    flag = 1;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        if(flag == 1){
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public void finishPriceChange(String pch_id) {
        SalesTransactionHeaderTableAdapter.updatePCH_ID(pch_id);
        getcustomerdata(1,"normal");
        btnProceed.setVisibility(View.VISIBLE);
        btnSendForApproval.setVisibility(View.GONE);
        initCustomerRecyclerView("approved");
    }



    private void getPromotiondata() {
        try {

            pomotionList.clear();

            pomotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));
            for (int i = 0; i < pomotionList.size(); i++) {
                String prmID = pomotionList.get(i).getPrmId();
                String promoQual = pomotionList.get(i).getPromoQualID();
                String promoAssign = pomotionList.get(i).getPromoAssignID();
                PromoQualList.clear();
//                if(routeType.equals("OR")) {
//                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemOrder(customer_id,promoQual));
//                }
//                else
//                {
                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id, promoQual));
//                }
                pomotionList.get(i).setPromoQualification(PromoQualList);
                PromoAssignList.clear();
//                if(routeType.equals("OR")) {
//                PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemOrder(customer_id,promoQual));
//                }
//                else
//                {
                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id, promoQual));
//                }
                pomotionList.get(i).setPromoAssignment(PromoAssignList);
                PromoRangeList.clear();
                PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                pomotionList.get(i).setPromoRange(PromoRangeList);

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
    public void mustSellApproval(String Status,String TransId,String msa_ID) {
        try {
            TransID = TransId;
            SalesTransactionHeaderTableAdapter.updateMSA_ID(msa_ID);
            if (Status.equals("A")) {
                mustSellApprovalStatus = Status;


//            if (isDataChangeInPriceChange()) {
                if (isDataChangeForApproval()) {
                    sendPriceChangeApprovalPhp();
                } else {

                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                    checkLocationPermission();
                    setLocationListener();
                    LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                    progressBar.setCancelable(false);
                    progressBar.show();
                    long pKey1 = 0;
                    SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                    chmodel.setTransactionID(transaction_id);
                    chmodel.setCusId(customer_id);
                    chmodel.setUsrId(LoginSharedPref.getUsrId());
                    if (isPage.equals("orderDelivery")) {
                        chmodel.setOrd_ID(salID);
                    } else {
                        chmodel.setOrd_ID("0");
                    }
                    chmodel.setGeoCode(geoData.getLatLong());
                    chmodel.setGeoName(geoData.getAddress());
                    chmodel.setPayment_type(payment_type);
                    chmodel.setScheduledRequestNumber("0");
                    chmodel.setRetType("");
                    chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
                    chmodel.setMust_sell_transId(TransID);
                    chmodel.setDelNoteInvoiceType("INV");

                    Double subtotal = Double.parseDouble(stvSubTotal.trim());
                    Double vat = Double.parseDouble(stvVat.trim());
                    Double tot = subtotal + vat;

                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        chmodel.setMode(Variables.ONLINE);
                    } else {
                        chmodel.setMode(Variables.OFFLINE);
                    }
                    if (Integer.parseInt(pKey) > 0) {
                        SalesTransactionDetailTableAdapter.deleteCollectionForSL(Integer.parseInt(pKey));
                    }
                    pKey1 = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);


                    String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                            + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;


                    long headerkey = 0;
                    headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey1));
//            SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvSubTotal.trim()));
//
//            SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);

                    if (headerkey > 0) {
                        sales_details.clear();
                        sales_details = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();//customer_id, payment_type);
                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
                        Double grandtotalline = 0.0;
                        Double grandvatline = 0.0;

                        for (int i = 0; i < sales_details.size(); i++) {
                            if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
                                SalesDetailDataModel list = new SalesDetailDataModel();
                                list.setCld_clr_id(String.valueOf(headerkey));
                                list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                                list.setTransactionType(sales_details.get(i).getTrans_type());//SL for sales
                                list.setH_uom_price(sales_details.get(i).getCasePrice());
                                list.setL_uom_price(sales_details.get(i).getPiecePrice());
                                list.setH_uom_qty(sales_details.get(i).getCaseQty());
                                list.setL_uom_qty(sales_details.get(i).getPieceQty());
                                list.setH_uom_id(sales_details.get(i).getSelectedHigherUom());
                                list.setL_uom_id(sales_details.get(i).getSelectedLowerUom());
                                list.setH_uom_upc(sales_details.get(i).getHigherUpc());
                                list.setL_uom_upc(sales_details.get(i).getLowerUpc());
                                list.setElgretcaseQty("0");
                                list.setElgretpieceQty("0");
                                list.setHigherSpclPriceId(sales_details.get(i).getHigherSpclPriceId());
                                list.setLowerSpclPriceId(sales_details.get(i).getLowerSpclPriceId());

                                Double totalline = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice())) +
                                        (Double.parseDouble(sales_details.get(i).getPieceQty()) * Double.parseDouble(sales_details.get(i).getPiecePrice()));


                                grandtotalline = grandtotalline + totalline;
                                //list.setLineTotal(sales_details.get(i).getLineTotal());
                                list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalline));
                                list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                                if (enabled.equals("Y")) {
                                    list.setVatPercent(sales_details.get(i).getVatPercent());
                                } else {
                                    list.setVatPercent("0.00");
                                }

                                double vatline = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                        (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * totalline));
                                grandvatline = grandvatline + vatline;

                                //list.setVatPercent(sales_details.get(i).getVatPercent());
                                //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
//                            Log.d("lineTotal", sales_details.get(i).getLineTotal());
                                list.setUpc(sales_details.get(i).getUpc());
                                list.setIsPriceChange(sales_details.get(i).getIsPriceChange());
                                list.setRet_Invoice_No("0");
                                model.add(list);
                            }
                        }

//
                        SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);


                        SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, grandtotalline);

                        SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, grandvatline);

                        if (logFile != null) {
                            logFile.generateHeadLineLog("Invoice data");

                            logFile.generateKeyValueLog("CustomerID", customer_id);
                            logFile.generateKeyValueLog("TransactionID", transaction_id);
//
                            logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                            logFile.generateKeyValueLog("Vat", stvVat.trim());
                            logFile.generateKeyValueLog("Total", stvTotalAmount.trim());
                            logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                            logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                            logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                            logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                            logFile.generateKeyValueLog("Status", "success");

                            String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                            logFile.generateValueLog(head);
                            for (int i = 0; i < temp_sales_details.size(); i++) {
                                if ((!(temp_sales_details.get(i).getH_uom_qty().equals("0")) || !(temp_sales_details.get(i).getL_uom_qty().equals("0")))) {
                                    String value = " " + temp_sales_details.get(i).getCld_itm_id() + "    " +
                                            temp_sales_details.get(i).getH_uom_price() + "    " + temp_sales_details.get(i).getL_uom_price() + "    " +
                                            temp_sales_details.get(i).getH_uom_qty() + "    " + temp_sales_details.get(i).getL_uom_qty();
                                    logFile.generateValueLog(value);
                                }
                            }
                        }

                        if (!getOrderDeliveryQtychange() && isPage.equals("orderDelivery")) {


                            AddOrderDeliveryDataFG(headerkey);


                            Intent intent = new Intent(SalesActivity.this, InvoiceSummaryActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("salID", salID);
                            intent.putExtra("headIdRecent", headIdRecent);
                            startActivity(intent);
                            finish();


                        } else {
//                    Intent intent = new Intent(SalesActivity.this, PromotionListActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("header_id", String.valueOf(pKey));
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("salID", salID);
//                    intent.putExtra("headIdRecent", headIdRecent);
//                    intent.putExtra("payment_type", payment_type);
//                    intent.putExtra("routeType", "SL");
//                    if (isPage.equals("edit")) {
//                        intent.putExtra("remarks", comments);
//                    }
//                    startActivity(intent);
//                    finish();


                            getPromotiondata();
                            if (pomotionList.size() > 0) {

                                if (Integer.parseInt(pKey) > 0) {
                                    SalesBatchTableAdapter.UpdateIsCheckedStatus("S", "Y", "FG");
                                    FreeGoodTempBatchAdapter.deleteBatchTable();
                                    FreeGoodTempPromoTableAdapter.deleteBatchTable();
                                    AssignmentQtyTableAdapter.deleteByPrmType("FG");
                                }
                                Intent intent = new Intent(SalesActivity.this, PromotionReviewActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("header_id", String.valueOf(pKey));
                                intent.putExtra("isPage", isPage);
                                //intent.putExtra("comments", comments);
                                if (isPage.equals("edit")) {
                                    intent.putExtra("comments", comments);
                                }
                                intent.putExtra("routeType", "SL");
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("is_order_promo", "N");
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("salID", salID);
                                intent.putExtra("headIdRecent", headIdRecent);
                                intent.putExtra("pKey", pKey);
                                intent.putExtra("Type", Type);
                                startActivity(intent);
                                finish();

                            } else {
                                Intent intent = new Intent(SalesActivity.this, NewSalesJobDynamicActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("salID", salID);
                                intent.putExtra("headIdRecent", headIdRecent);

//                        SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
//                        SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
//                        SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
//                        SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
//                        PriceChangeTempTableAdapter.deletePriceChangeTable();
//                        PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
//                        AssignmentQtyTableAdapter.deletetempAssignmentData();
//                        QualificationQtyTableAdapter.deletetempAssignmentData();
//                        LineItemDiscTableAdapter.deletePromoRangeData();
//                        TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                                startActivity(intent);
                                finish();

                            }
                        }

                    }

                    progressBar.dismiss();


                }
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_acheive_count), getResources().getString(R.string.Ok), "", "");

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
        //   clearDataAR();
        try {
            masterList = ARCollectionTableMasterAdapter.getARMasterData(customer_id);
            masterListWithAllStatus.clear();
            masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(customer_id);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    // try {
                    allocation = "N";
                    String Huom, HuomVal, Luom, LuomVal, reasonId;
                    String Index, hUpc, lUpc;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    //  reasonId = data.getStringExtra("reasonId");
                    TemporarySalesBatchTableAdapter.deleteBatchTable();
                    confirmData(Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index));
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                }
                    //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                    //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
                }
            } else {
                if (resultCode == RESULT_OK) {
                    try {
                        allocation = "N";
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
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());

            // 1. Determine Prices (Check PriceChangeTempTableAdapter first)
            String hPrice, lPrice;
            String isPriceChange = "N";

            if (PriceChangeTempTableAdapter.IsItemExistsInDbSales(sales_details.get(pos).getCld_itm_id()) > 0) {
                hPrice = PriceChangeTempTableAdapter.getNewPrice(sales_details.get(pos).getCld_itm_id(), LoadInHUom);
                try {
                     lPrice = PriceChangeTempTableAdapter.getNewPrice(sales_details.get(pos).getCld_itm_id(), LoadInLUom);
                } catch (Exception ex) {
                    // Fallback if low UOM price not found/applicable
                     lPrice = "0";
                    if (!LoadInLUom.equals("0")) {
                         lPrice = RouteItemsSelUOMTableAdapter.getPruPriceForSinglePrd(sales_details.get(pos).getCld_itm_id(), customer_id, payment_type, LoadInLUom);
                    }
                }
                isPriceChange = "Y";
            } else {
                hPrice = RouteItemsSelUOMTableAdapter.getPruPriceForSinglePrd(sales_details.get(pos).getCld_itm_id(), customer_id, payment_type, LoadInHUom);
                lPrice = RouteItemsSelUOMTableAdapter.getPruPriceForSinglePrd(sales_details.get(pos).getCld_itm_id(), customer_id, payment_type, LoadInLUom);
            }

            list.setH_uom_price(hPrice);
            list.setL_uom_price(lPrice);
            list.setH_uom_qty(LoadInHQty);
            list.setL_uom_qty(LoadInLQty);

            if(LoadInHQty.equals("0") && LoadInLQty.equals("0")) {
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setH_uom_name(sales_details.get(pos).gethUomName());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setL_uom_name(sales_details.get(pos).getlUomName());
            }else {
                list.setH_uom_id(LoadInHUom);
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInHUom));
                list.setL_uom_id(LoadInLUom);
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInLUom));
            }
            if(sales_details.get(pos).getWeighing_item().equals("N"))
            {
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                int total= (Integer.parseInt(LoadInHQty)*Integer.parseInt(sales_details.get(pos).getHigherUpc()))
                        +(Integer.parseInt(LoadInLQty)*Integer.parseInt(sales_details.get(pos).getLowerUpc()));
                list.setOdd_TotalQty(String.valueOf(total));
            }
            else
            {
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
            }
            list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
            list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
            list.setLineTotal(sales_details.get(pos).getLineTotal());

            list.setCatID(sales_details.get(pos).getCatID());
            list.setSubCatID(sales_details.get(pos).getSubCatID());
            list.setHigherSpclPriceId(sales_details.get(pos).getHigherSpclPriceId());
            list.setLowerSpclPriceId(sales_details.get(pos).getLowerSpclPriceId());
            list.setDiscount("0.00");
            list.setTransactionType("SL");
            list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
            if(sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, sales_details.get(pos).getCld_itm_id()));
            }
            else
            {
                list.setVatPercent("0.00");
            }
            list.setUpc(sales_details.get(pos).getUpc());
            // Update IsPriceChange based on detection
            sales_details.get(pos).setIsPriceChange(isPriceChange);
            list.setIsPriceChange(isPriceChange);

            list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
            list.setSpec(sales_details.get(pos).getSpec());
            model.add(list);
            TemporarySalesRequestTableAdapter.insertAllTempSalesRequest(model);

            // Update sales_details (in-memory list) to reflect in RecyclerView
            sales_details.get(pos).setCaseQty(LoadInHQty);
            sales_details.get(pos).setPieceQty(LoadInLQty);
            sales_details.get(pos).setCasePrice(hPrice);
            sales_details.get(pos).setPiecePrice(lPrice);
            sales_details.get(pos).setSelectedHigherUom(list.getH_uom_id());
            sales_details.get(pos).setSelectedLowerUom(list.getL_uom_id());
            sales_details.get(pos).sethUomName(list.getH_uom_name());
            sales_details.get(pos).setlUomName(list.getL_uom_name());

            priceCalculation();
            salesItemsAdapter.notifyItemChanged(pos);

//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        // finalQtyChcking();
    }

//    @Override
//    public void callPopupPromotion(int pos) {
//        pomotionList.clear();
//            Intent intent = new Intent(this, PromotionListItemActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("prd_code", sales_details.get(pos).getItm_code());
//            intent.putExtra("prd_id", sales_details.get(pos).getCld_itm_id());
//            intent.putExtra("promotion_count", String.valueOf(pomotionList.size()));
//
//            this.startActivity(intent);
//        }
//    }
private String  getCalculatedBatchNew() {
    String itemId="";
    try {
        for (int i = 0; i < sales_details.size(); i++) {
            if ((sales_details.get(i).getSpec().equals("Y")) || (sales_details.get(i).getSpec().equals("S"))) {
                double upcHDb = Double.parseDouble(sales_details.get(i).getHigherUpc());
                double upcLDb = Double.parseDouble(sales_details.get(i).getLowerUpc());

                double salesTotal =
                        Double.parseDouble(sales_details.get(i).getCaseQty()) * upcHDb +
                                Double.parseDouble(sales_details.get(i).getPieceQty()) * upcLDb;

                double batchTotal = 0.0;

                ArrayList<BatchArrayList> model = SalesBatchTableAdapter.getAllBatchData(
                        sales_details.get(i).getItmId(),
                        sales_details.get(i).getSpec());

                for (int j = 0; j < model.size(); j++) {
                    batchTotal = batchTotal + Double.parseDouble(model.get(j).getLiQty());

                }
                if (salesTotal ==  batchTotal) {

                } else {
                    if (itemId.equals("")) {
                        itemId = sales_details.get(i).getItmId();
                    } else {
                        itemId = itemId + "," + sales_details.get(i).getItmId();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Sales Item Level Qty And Batch Qty Mismatch");
                        logFile.generateKeyValueLog("Item Code",sales_details.get(i).getItm_code() );
                        logFile.generateKeyValueLog("Item Total", String.valueOf(salesTotal));
                        logFile.generateKeyValueLog("Batch Total", String.valueOf(batchTotal));

                    }
                }

            }
        }
    }
    catch (Exception e){
        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
    }
    if(itemId.equals("")){
        return "Y";
    }
    else {
        return itemId;
    }

}
    private String  getCalculatedSerialNew() {
        String itemId="";
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                if ((sales_details.get(i).getSpec().equals("S"))) {
                    double upcHDb = Double.parseDouble(sales_details.get(i).getHigherUpc());
                    double upcLDb = Double.parseDouble(sales_details.get(i).getLowerUpc());

                    double salesTotal =
                            Double.parseDouble(sales_details.get(i).getCaseQty()) * upcHDb +
                                    Double.parseDouble(sales_details.get(i).getPieceQty()) * upcLDb;

                    double batchTotal = 0.0;

                    ArrayList<BatchArrayList> model = SalesBatchTableAdapter.getAllBatchData(
                            sales_details.get(i).getItmId(),
                            sales_details.get(i).getSpec());

                    for (int j = 0; j < model.size(); j++) {
                        batchTotal = batchTotal + Double.parseDouble(model.get(j).getLiQty());

                    }
                    if (salesTotal ==  batchTotal) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = sales_details.get(i).getItmId();
                        } else {
                            itemId = itemId + "," + sales_details.get(i).getItmId();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Sales Item Level Qty And Batch Qty Mismatch");
                            logFile.generateKeyValueLog("Item Code",sales_details.get(i).getItm_code() );
                            logFile.generateKeyValueLog("Item Total", String.valueOf(salesTotal));
                            logFile.generateKeyValueLog("Batch Total", String.valueOf(batchTotal));

                        }
                    }

                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
        if(itemId.equals("")){
            return "Y";
        }
        else {
            return itemId;
        }

    }
}