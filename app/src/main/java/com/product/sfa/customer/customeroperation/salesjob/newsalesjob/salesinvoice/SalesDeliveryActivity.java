package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;


import static android.view.View.GONE;
import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;
import static android.view.View.generateViewId;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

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

import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
//import com.ecosoft.sfa.customer.customeroperation.arcollection.ArCollectionArrayList;
import com.product.sfa.SelectCashTypeFragment;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.PriceChangeDel.PriceChangeDeliveryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ApprovalListener;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.OrderDeliveryListener;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.Promotion.PartialDeliveryPromotionInternetCheckFragment;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.Promotion.PromotionReviewFgDelActivity;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.SelectOrderDeliveryActivity;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromotionInternetCheckFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.promotionreview.PromotionReviewActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DeliveryStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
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
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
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
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

//import org.checkerframework.checker.nullness.qual.NonNull;
//import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetPDProductApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetPDProductApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetPDProductApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusDataKeys;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetProductApprovalStatusTag;

import static com.product.sfa.utils.volley.Constants.InsDeliveryNoteCancelTag;
import static com.product.sfa.utils.volley.Constants.PartialDeliveryApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateDataKeys;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdatePHP;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoAssignmentPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoAssignmentRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoAssignmentTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoQualificationPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoQualificationRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoQualificationTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoRangePHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoRangeRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoRangeTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromotionsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromotionsRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromotionsTag;

public class SalesDeliveryActivity extends AppCompact  implements OrderDeliveryListener, SalesListener,PriceChangeListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialogOld.OnAlertButtonClickListeners,PartialDeliveryListener, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, ApprovalListener {

    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    public ProgressBar progressBar;
    int header;long headerkey1 = 0;
    String Name="",calType,deliveryNoteInvoice="",AlertString="";
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot,ivMenu;
    Button btnProceed,btnSendForApproval,btnSendForApprovalPrice;
    RelativeLayout rl_refresh,rl_title, rlFilterCollection, rlFooter,rlRefresh, rlBack;
    String ActionTaken="N";
    String isPd="N";
    EditText etSearch;
    int mustsellitemcount = 0;
    int acheivedno=0;
    double saleAmt;
    boolean qtychanged = false;
    String pKey = "0";
    LinearLayout liDivider;
    TextView tvActivityTitle, tvSubTotal,tv_partial_delivery, tvVat, tvTotalAmount, tvLineTotal, tvNoData,tvOrdQtyLabel,tvPriceOD,tvQtyOD,tvPriceLabel,tvQtyLabel;
    View albView;
    String priceChangeId="";
    String customer_id, transaction_id, isPage = "", collectionNumber = "", comments = "", headId, dlnId, delNo, headIdRecent, salID, payment_type="",order_Number,lpoNumber;
    String clrID,recentType="",isApproved="N",exp_del_date;
    Handler handler = new Handler();
    CustomerDataModel cusData;
    LinearLayout ll_must_sell,ll_fore_casted;
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details_must_sell = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> temp_sales_details = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_detailsFG = new ArrayList<>();

    private SalesDeliveryAdapter salesItemsAdapter;

    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    private FusedLocationProviderClient client;
    private LogFile logFile;
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    Animation fadeInAnimation;
    private boolean isLoading = false;

    String stvSubTotal, stvVat, stvTotalAmount;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    ImageView  iv_forcaste,iv_must_sell;
    TextView tv_must_sell, tv_forcaste,tv_payment_type,tv_lpoNumber,tvOrder_number,tvLpoDivider;
    int Unselected_mus_sell=0;
    int Unselected_fore_cast=0;
    Boolean dataentered;
    String  documentTypeChangeApprovalID="",paymentTermsChangeApprovalID="";

    String priceChangeApprovalID="";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesBatchTableAdapter.init(this);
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
            FreeGoodTempBatchAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            PDApprovalStatusTableAdapter.init(this);
            CusMapHeaderTableAdapter.init(this);
            RouteTableAdapter.init(this);
            PriceChangeTempOrderTableAdapter.init(this);
            DeliveryStatusTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_sales_delivery);

            getIntentValues();
            cast();

            initValuesToViews();
            initCustomerRecyclerView("");
            setCategorySpinner();
            listener();
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
            setLocationListener();
            if (isPage.equals("orderDelivery")) {
                ll_fore_casted.setVisibility(GONE);
                ll_must_sell.setVisibility(GONE);
            } else {
                if (isPage.equals("suggestedSales")) {
                    ll_fore_casted.setVisibility(VISIBLE);
                } else {
                    ll_fore_casted.setVisibility(GONE);
                }
                ll_must_sell.setVisibility(VISIBLE);
            }

            int mus_sell_is = CusMapHeaderTableAdapter.IsMustsellItemExits(customer_id);
            if (mus_sell_is == 0) {
                ll_must_sell.setVisibility(GONE);
            }
            int fore_cast_is = SuggestedSalesReqTableAdapter.IsForecastItemExits(customer_id);
            if (fore_cast_is == 0) {
                ll_fore_casted.setVisibility(GONE);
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
//        try
        {
            progressBar.setCancelable(false);
            progressBar.show();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // loadItemMasterData();
                    //filteredData();
                    getcustomerdata(1, "normal");
                    String approvalNeeded = "N";
                    // setButton();
                    if (isApproved.equals("N")) {
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (cusData.getRcs_EnableDelPriceChange().equals("Y")) {
                            if (PriceChangeTempTableAdapter.IsPriceChange() > 0) {
                                ArrayList<SalesDetailDataModel> list = new ArrayList<>();

                                list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();

                                for (int i = 0; i < list.size(); i++) {
                                    if (PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), sales_details.get(i).getSelectedHigherUom()) > 0) {
                                        approvalNeeded = "Y";
                                        break;
                                    } else if (PriceChangeTempTableAdapter.IsUomExist(list.get(i).getCld_itm_id(), sales_details.get(i).getSelectedLowerUom()) > 0) {
                                        approvalNeeded = "Y";
                                        break;
                                    } else {
                                        approvalNeeded = "N";
                                    }
                                }
                                if (approvalNeeded.equals("Y")) {
                                    btnProceed.setVisibility(GONE);
                                    btnSendForApprovalPrice.setVisibility(VISIBLE);
                                } else {
                                    btnProceed.setVisibility(VISIBLE);
                                    btnSendForApprovalPrice.setVisibility(GONE);
                                    setButton();
                                }

                            } else {
                                btnProceed.setVisibility(VISIBLE);
                                btnSendForApprovalPrice.setVisibility(GONE);
                                setButton();
                            }
                        } else {
                            btnProceed.setVisibility(VISIBLE);
                            btnSendForApprovalPrice.setVisibility(GONE);
                            setButton();
                        }
                    } else {
                        btnProceed.setVisibility(VISIBLE);
                        btnSendForApprovalPrice.setVisibility(GONE);
                        setButton();
                    }
                }
            }, 1);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }
    @Override
    public void onBackPressed() {
        try
        {
            FilterTableAdapter.clearAllFiltersForPage("sales");
            if (PDApprovalStatusTableAdapter.IsPriceChangeApproved() > 0) {
                //if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                }
            } else if (isDataChangeInAddNew()) {
                //if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                }
            } else {
               // if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                }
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
            transaction_id = getIntent().getStringExtra("transaction_id");
            isPage = getIntent().getStringExtra("isPage");
            payment_type = getIntent().getStringExtra("payment_type");
            order_Number = getIntent().getStringExtra("order_Number");
            lpoNumber = getIntent().getStringExtra("lpoNumber");
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
                headIdRecent = getIntent().getStringExtra("headIdRecent");
                recentType = getIntent().getStringExtra("recent_type");
                exp_del_date = getIntent().getStringExtra("exp_del_date");

            }
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState( Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        isPage = savedInstanceState.getString("isPage");
        payment_type = savedInstanceState.getString("payment_type");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
            headIdRecent = savedInstanceState.getString("headIdRecent");
            recentType = savedInstanceState.getString("recent_type");
            exp_del_date = savedInstanceState.getString("exp_del_date");
        }
    }

    @Override
    public void onSaveInstanceState( Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("payment_type", payment_type);
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
            outState.putString("headIdRecent", headIdRecent);
            outState.putString("recent_type", recentType);
            outState.putString("exp_del_date", exp_del_date);
        }
    }

    private void setCategorySpinner() {
//        try
        {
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

            categoryAdapter = new SpinnerAdapter(SalesDeliveryActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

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

            subCatAdapter = new SpinnerAdapter(SalesDeliveryActivity.this, subCatList);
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

        recent_list.clear();
//        try
        {

            recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsWithoutStock(salID);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
        if (sales_details.size() != recent_list.size()) {
            return true;
        }
//        try
        {
            for (int i = 0; i < recent_list.size(); i++) {
                for (int j = 0; j < sales_details.size(); j++) {
                    if (sales_details.get(j).getCld_itm_id().equals(recent_list.get(i).getCld_itm_id())) {
                        String hupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                        String lupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                        String csqty = recent_list.get(i).getCaseQty();
                        String pcqty = recent_list.get(i).getPieceQty();

                        if (sales_details.get(i).getWeighingItem().equals("Y")) {
                            double total = Double.parseDouble(hupc) * Double.parseDouble(csqty) + Double.parseDouble(lupc) * Double.parseDouble(pcqty);
                            String newcsqty = sales_details.get(i).getCaseQty();
                            String newpcqty = sales_details.get(i).getPieceQty();
                            String newhupc = RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedHigherUom());
                            String newlupc = RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedLowerUom());
                            double newtotal = Double.parseDouble(newhupc) * Double.parseDouble(newcsqty) + Double.parseDouble(newlupc) * Double.parseDouble(newpcqty);
                            if (newtotal != total) {
                                return true;
                            }
                        } else {
                            int total = Integer.parseInt(hupc) * Integer.parseInt(csqty) + Integer.parseInt(lupc) * Integer.parseInt(pcqty);
                            String newcsqty = sales_details.get(i).getCaseQty();
                            String newpcqty = sales_details.get(i).getPieceQty();
                            String newhupc = RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedHigherUom());
                            String newlupc = RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getSelectedLowerUom());
                            int newtotal = Integer.parseInt(newhupc) * Integer.parseInt(newcsqty) + Integer.parseInt(newlupc) * Integer.parseInt(newpcqty);
                            if (newtotal != total) {
                                return true;
                            }
                        }

                    }
                }


            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

        return false;
    }


    private void AddOrderDeliveryDataFG(long headerkey) {
//        try
        {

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
                model.setWeighingItem(recent_list.get(i).getWeighingItem());
                String enabled = recent_list.get(i).getIsVat();
                model.setIsVatEnabled(enabled);
                int upc = 1;
                if (recent_list.get(i).getWeighingItem().equals("Y")) {
                    double qty = Double.parseDouble(recent_list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(recent_list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(recent_list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];

                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setTotalpcs(String.valueOf(qty));

                } else {
                    int qty = Integer.parseInt(recent_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(recent_list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;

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
                    model.setTotalpcs(String.valueOf(qty));
                }
                model.setH_uom_id(recent_list.get(i).getSale_h_uom_id());
                model.setL_uom_id(recent_list.get(i).getSale_l_uom_id());
                model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                model.setCatID(recent_list.get(i).getCatID());
                model.setSubCatID(recent_list.get(i).getSubCatId());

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
                if (recent_list.get(i).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(hupc) * Double.parseDouble(hqty) +
                            Double.parseDouble(lupc) * Double.parseDouble(lqty);
                    model.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(hupc) * Integer.parseInt(hqty) +
                            Integer.parseInt(lupc) * Integer.parseInt(lqty);
                    model.setOdd_TotalQty(String.valueOf(tot));
                }

                model.setElgretcaseQty("0");
                model.setElgretpieceQty("0");
                model.setRsn_id("0");
                model.setVatPercent("0.00");
                model.setDiscount_od(recent_list.get(i).getDiscount_od());
                model.setSubtotal_od(recent_list.get(i).getSubtotal_od());
                model.setVatamount_od(recent_list.get(i).getVatamount_od());
                model.setRet_Invoice_No("0");
                model.setHigherSpclPriceId("0");
                model.setLowerSpclPriceId("0");
                sales_detailsFG.add(model);
            }

            SalesTransactionDetailTableAdapter.insertAllSalesDetails(sales_detailsFG);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }

    private void getRecentOrdersFilter_must_sell(String catId,String subCatId,String prdName,int count,String type) {
//        try
        {


            if (type.equals("normal")) {
                sales_details.clear();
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

            if(recentType.equals("PV")) {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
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
                        model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                        model.setStockqty(list.get(i).getStockqty());
                        model.setTrans_type("SL");
                        model.setItm_code(list.get(i).getItm_code());
                        model.setPrd_image(list.get(i).getPrd_image());
                        if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y")){

                            model.setCaseQty("0");

                            model.setPieceQty("0");

                        }else{
                            model.setCaseQty(list.get(i).getCaseQty());
                            model.setPieceQty(list.get(i).getPieceQty());}
                        model.setCsdelive(list.get(i).getCaseQty());
                        model.setPcdelive(list.get(i).getPieceQty());
                        model.setCld_itm_id(list.get(i).getCld_itm_id());
                        model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                        if (list.get(i).getIsVatEnabled().equals("Y")) {
                            model.setVatPercent(list.get(i).getVatPercent());
                        } else {
                            model.setVatPercent("0.00");
                        }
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
                        if(list.get(i).getIs_mus_sell_item().equals("Y"))
                        {
                            mustsellitemcount=mustsellitemcount+1;
                        }
                        model.setWeighingItem(list.get(i).getWeighingItem());
                        if(list.get(i).getWeighingItem().equals("Y")) {
                            double qty = Double.parseDouble(list.get(i).getStockqty());
                            double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

                            if (qty < 0) {
                                qty = 0;
                            }
                            model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                            model.setTotalpcs(String.valueOf(qty));

                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];

                            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];

                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);


                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                        else{
                            int qty = Integer.parseInt(list.get(i).getStockqty());
                            int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

                            if (qty < 0) {
                                qty = 0;
                            }
                            model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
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


                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                    }
                }
            }
            else {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                list = RecentSalesTableAdapter.getRecentSalesItemsNew_must_sell(salID,customer_id,count,query);//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(list.get(i).getItm_name());
                        } else {
                            model.setItm_name(list.get(i).getItm_name_arabic());
                        }
                        model.setStockqty(list.get(i).getStockqty());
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
                        if(list.get(i).getIs_mus_sell_item().equals("Y"))
                        {
                            mustsellitemcount=mustsellitemcount+1;
                        }
                        model.setWeighingItem(list.get(i).getWeighingItem());
                        if(list.get(i).getWeighingItem().equals("Y")) {
                            double qty = Double.parseDouble(list.get(i).getStockqty());
                            double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

                            if (qty < 0) {
                                qty = 0;
                            }
                            model.setTotalpcs(String.valueOf(qty));
                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];

                            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];

                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);

                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                        else{
                            int qty = Integer.parseInt(list.get(i).getStockqty());
                            int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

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

                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                    }
                }

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            salesItemsAdapter.updateList(sales_details);
            priceCalculation();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }

    private void getRecentOrdersFilter(String catId,String subCatId,String prdName,int count,String type) {
        try {


            if (type.equals("normal")) {
                sales_details.clear();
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


            if(recentType.equals("PV")) {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                list = SalesTransactionDetailTableAdapter.getNewCollectionDetailsFilter(salID, count, query, customer_id);//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(list.get(i).getItm_name());
                        } else {
                            model.setItm_name(list.get(i).getItm_name_arabic());
                        }
                        model.setStockqty(list.get(i).getStockqty());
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
                        if(list.get(i).getIs_mus_sell_item().equals("Y"))
                        {
                            mustsellitemcount=mustsellitemcount+1;
                        }
                        model.setWeighingItem(list.get(i).getWeighingItem());
                        if(list.get(i).getWeighingItem().equals("Y")) {
                            double qty = Double.parseDouble(list.get(i).getStockqty());
                            double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

                            if (qty < 0) {
                                qty = 0;
                            }
                            model.setTotalpcs(String.valueOf(qty));
                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];

                            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];

                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);

                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                        else{
                            int qty = Integer.parseInt(list.get(i).getStockqty());
                            int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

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

                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                    }
                }
            }
            else {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                list = RecentSalesTableAdapter.getRecentSalesItemsNew(salID,customer_id,count,query);//headIdRecent
                for (int i = 0; i < list.size(); i++) {
                    if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(list.get(i).getItm_name());
                        } else {
                            model.setItm_name(list.get(i).getItm_name_arabic());
                        }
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
                        model.setStockqty(list.get(i).getStockqty());
                        if(list.get(i).getIs_mus_sell_item().equals("Y"))
                        {
                            mustsellitemcount=mustsellitemcount+1;
                        }
                        model.setWeighingItem(list.get(i).getWeighingItem());

                        if(list.get(i).getWeighingItem().equals("Y")) {

                            double qty = Double.parseDouble(list.get(i).getStockqty());
                            double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

                            if (qty < 0) {
                                qty = 0;
                            }
                            model.setTotalpcs(String.valueOf(qty));
                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));
                            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];

                            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];

                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);

                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                        else{
                            int qty = Integer.parseInt(list.get(i).getStockqty());
                            int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                            qty = qty - saleqty;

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

                            if (qty > 0) {
                                sales_details.add(model);
                            }
                        }
                    }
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
    private void getOrderDeliveryDataFilter(String catId,String subCatId,String prdName,int count,String type) {
//        try
        {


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

            ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
            list = SalesTransactionDetailTableAdapter.getOrderDeliverySalesItemsFilter(salID, count, query);//headIdRecent
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItmId(list.get(i).getCld_itm_id());
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                model.setItm_code(list.get(i).getItm_code());
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getArabicName());
                }

                if (list.get(i).getStockquantity().equals("0")) {
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                } else {
                    if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("S")) {
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(list.get(i).getCld_itm_id(), list.get(i).getTransType());


                        if (itemExist > 0) {

                            model.setCaseQty(TemporarySalesRequestTableAdapter.getHUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
                            model.setPieceQty(TemporarySalesRequestTableAdapter.getLUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
                        } else {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                        }

                    } else {

                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id());

                        if (itemExist > 0) {
                            model.setCaseQty(TemporarySalesRequestTableAdapter.getHUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
                            model.setPieceQty(TemporarySalesRequestTableAdapter.getLUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
                        } else {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
//                            model.setCaseQty(list.get(i).getSale_h_uom_qty());
//                            model.setPieceQty(list.get(i).getSale_l_uom_qty());
                        }
                    }

                }
                model.setCsdelive(list.get(i).getOrdhqty());
                model.setPcdelive(list.get(i).getOrdlqty());
                String ordType = list.get(i).getTransType();
                if ("FG".equals(ordType)) {
                    model.setTrans_type("FG");
                } else {
                    model.setTrans_type("SL");
                }
                model.setCasePrice(list.get(i).getCasePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setPiecePrice(list.get(i).getPiecePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));

                model.setUpc(list.get(i).getUpc());
                String enabled = list.get(i).getIsVat();

                model.setIsVatEnabled(enabled);
                int upc = 1;
                model.setWeighingItem(list.get(i).getWeighingItem());
                model.setStockqty(list.get(i).getStockquantity());

                if (list.get(i).getWeighingItem().equals("Y")) {
                    double qty = Double.parseDouble(list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];


                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setApprovalReasonId("0");
                    model.setTotalpcs(String.valueOf(qty));
                } else {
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
                    model.setApprovalReasonId("0");
                    model.setTotalpcs(String.valueOf(qty));
                }

                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setCatID(list.get(i).getCatID());
                model.setSubCatID(list.get(i).getSubCatId());
                model.setPrd_image(list.get(i).getPrd_image());
                model.setSortOrder(Integer.parseInt("0"));
                model.setPriceChangeStatus("");
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                model.setVatPercent(list.get(i).getVatPercent());

                double subtotalnew = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setSubtotal_od(String.valueOf(subtotalnew));
                Double discamtnew = (Double.parseDouble(model.getSubtotal_od()) * Double.parseDouble(list.get(i).getDiscperc()));
                model.setDiscount_od(String.valueOf(discamtnew));
                Double d = Double.parseDouble(list.get(i).getSubtotal_od()) + Double.parseDouble(list.get(i).getDiscount_od());
                model.setSubtotal_od(d.toString());
                model.setVatamount_od(list.get(i).getVatamount_od());
                model.setIs_mus_sell_item("N");
                model.setIs_promotion(list.get(i).getIs_promotion());
                if (PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals("")) {
                    model.setPartialDeliveryApprovalStatus("");
                } else {
                    model.setPartialDeliveryApprovalStatus(PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
                }
                model.setApprovalReasonId(list.get(i).getRsn_id());
                model.setIsPartialDelivery("N");
                model.setIndex(i);
                sales_details.add(model);
            }
            salesItemsAdapter.notifyDataSetChanged();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            priceCalculation_OD();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }
    private void getOrderDeliveryDataFilterFinal(String catId,String subCatId,String prdName,int count,String type) {
//        try
        {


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

            ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
            list = SalesTransactionDetailTableAdapter.getOrderDeliverySalesItemsFilter(salID, count, query);//headIdRecent
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItmId(list.get(i).getCld_itm_id());
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                model.setItm_code(list.get(i).getItm_code());
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getArabicName());
                }

                if (list.get(i).getStockquantity().equals("0")) {
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                    model.setDelQty("0");
                } else {
                    if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("S")) {
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(list.get(i).getCld_itm_id(), list.get(i).getTransType());


                        if (itemExist > 0) {
                            String hQty = TemporarySalesRequestTableAdapter.getHUomQty(
                                    list.get(i).getCld_itm_id(), list.get(i).getTransType());

                            String lQty = TemporarySalesRequestTableAdapter.getLUomQty(
                                    list.get(i).getCld_itm_id(), list.get(i).getTransType());

                            model.setCaseQty(hQty);
                            model.setPieceQty(lQty);

                            int higherUpc = safeInt(model.getHigherUpc());
                            int lowerUpc = safeInt(model.getLowerUpc());
                            int hQtyVal = safeInt(hQty);
                            int lQtyVal = safeInt(lQty);

                            int ordTotal = (higherUpc * hQtyVal) + (lowerUpc * lQtyVal);

                            model.setDelQty(String.valueOf(ordTotal));

                        } else {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                            model.setDelQty("0");
                        }

                    } else {

                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id());

                        if (itemExist > 0) {
                            String hQty = TemporarySalesRequestTableAdapter.getHUomQty(
                                    list.get(i).getCld_itm_id(), list.get(i).getTransType());

                            String lQty = TemporarySalesRequestTableAdapter.getLUomQty(
                                    list.get(i).getCld_itm_id(), list.get(i).getTransType());

                            model.setCaseQty(hQty);
                            model.setPieceQty(lQty);

                            int higherUpc = safeInt(model.getHigherUpc());
                            int lowerUpc = safeInt(model.getLowerUpc());
                            int hQtyVal = safeInt(hQty);
                            int lQtyVal = safeInt(lQty);
                            int ordTotal = (higherUpc * hQtyVal) + (lowerUpc * lQtyVal);
                            model.setDelQty(String.valueOf(ordTotal));
                        } else {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                            model.setDelQty("0");
//                            model.setCaseQty(list.get(i).getSale_h_uom_qty());
//                            model.setPieceQty(list.get(i).getSale_l_uom_qty());
                        }
                    }

                }
                model.setCsdelive(list.get(i).getOrdhqty());
                model.setPcdelive(list.get(i).getOrdlqty());
                String ordType = list.get(i).getTransType();
                if ("FG".equals(ordType)) {
                    model.setTrans_type("FG");
                } else {
                    model.setTrans_type("SL");
                }
                model.setCasePrice(list.get(i).getCasePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setPiecePrice(list.get(i).getPiecePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));

                model.setUpc(list.get(i).getUpc());
                String enabled = list.get(i).getIsVat();

                model.setIsVatEnabled(enabled);
                int upc = 1;
                model.setWeighingItem(list.get(i).getWeighingItem());
                model.setStockqty(list.get(i).getStockquantity());

                if (list.get(i).getWeighingItem().equals("Y")) {
                    double qty = Double.parseDouble(list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];


                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setApprovalReasonId("0");
                    model.setTotalpcs(String.valueOf(qty));
                } else {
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
                    model.setApprovalReasonId("0");
                    model.setTotalpcs(String.valueOf(qty));
                }

                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setCatID(list.get(i).getCatID());
                model.setSubCatID(list.get(i).getSubCatId());
                model.setPrd_image(list.get(i).getPrd_image());
                model.setSortOrder(Integer.parseInt("0"));
                model.setPriceChangeStatus("");
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                model.setVatPercent(list.get(i).getVatPercent());

                double subtotalnew = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setSubtotal_od(String.valueOf(subtotalnew));
                Double discamtnew = (Double.parseDouble(model.getSubtotal_od()) * Double.parseDouble(list.get(i).getDiscperc()));
                model.setDiscount_od(String.valueOf(discamtnew));
                Double d = Double.parseDouble(list.get(i).getSubtotal_od()) + Double.parseDouble(list.get(i).getDiscount_od());
                model.setSubtotal_od(d.toString());
                model.setVatamount_od(list.get(i).getVatamount_od());
                model.setIs_mus_sell_item("N");
                model.setIs_promotion(list.get(i).getIs_promotion());
                if (PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals("")) {
                    model.setPartialDeliveryApprovalStatus("");
                } else {
                    model.setPartialDeliveryApprovalStatus(PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
                }
                model.setApprovalReasonId(list.get(i).getRsn_id());
                model.setIsPartialDelivery("N");
                model.setIndex(i);
                sales_details.add(model);
            }

//            salesItemsAdapter.notifyDataSetChanged();
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            priceCalculation_OD();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }



    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
//        try
        {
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
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
//        try
        {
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
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                            // break;
                        }
                    }
                }
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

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
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        try {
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


    private void getcustomerdata(int count,String type) {
       // try
        {
            pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
            if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                //getRecentData();
                getRecentOrdersFilter("", "", "", 1, "normal");
            } else if (isPage.equals("orderDelivery")) {

//                if (Integer.parseInt(pKey) > 0) {
//                    getEditOrderRequestData_order_delivery(count, "normal", "", "", "");
//                } else cmnted by Arya

                if (categoryList.size() > 0 && subCatList.size() > 0) {
                    getOrderDeliveryDataFilter("","", "", count, "normal");
                }
            } else if (Integer.parseInt(pKey) > 0) {
                getEditOrderRequestData(count, "normal", "", "", "");
            } else if (isPage.equals("suggestedSales")) {
                getCustomerItemsSuggestedFilter("", "", "", 1, "normal");
            } else {
                getCustomerDataAddNew("", "", "", 1, "normal");
            }
            setButton();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }

    private Boolean checkIdExits(String id) {
        for (int i = 0; i < sales_details.size(); i++) {
            if (sales_details.get(i).getCld_itm_id().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private void getCustomerDataAddNew(String catId,String subCatId,String prdName,int count,String type){
        try {

            if(type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount=0;
            }
            if(subCatId.equals("")){
                subCatId = "0";
            }
            if(catId.equals("")){
                catId = "0";
            }
            String query = "c.cus_id in (" + customer_id + ")";
            if(!prdName.equals("")){
                query = query + " and (prd_name LIKE '%"+prdName+"%' OR prd_code LIKE '%"+prdName+"%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = "+catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = "+subCatId;
            }
            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeSalesForSpinner(count,query,customer_id);//customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();

                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getItm_name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setItm_code(item_list.get(i).getPrd_code());
                model.setWeighingItem(item_list.get(i).getWeighingItem());
                model.setItmId(item_list.get(i).getPrd_id());
                model.setItm_name_arabic(item_list.get(i).getPrd_nameArabic());

                model.setTrans_type("SL");
                String enabled = item_list.get(i).getIsVat();

                model.setIsVatEnabled(enabled);
                if(enabled.equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                }
                else
                {
                    model.setVatPercent("0.00");
                }

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());

                if(item_list.get(i).getWeighingItem().equals("Y")) {

                    double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                    qty = qty - saleqty;
                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];

                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));
                }
                else{
                    int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                    qty = qty - saleqty;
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
                }

                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());

                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(String.valueOf("0"));
                if(PriceChangeTempTableAdapter.IsItemExistsInDb(item_list.get(i).getPrd_id()) > 0){
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(item_list.get(i).getPrd_id()));
                }
                else {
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
                if(item_list.get(i).getIs_mus_sell_item().equals("Y"))
                {
                    mustsellitemcount=mustsellitemcount+1;
                }
                model.setStockqty(item_list.get(i).getStockquantity());
                sales_details.add(model);
            }

            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(sales_details.size()>0){
                if(progressFlag.equals("1")){
                    stopFunctionCall = "0";
                }
            }
            else {
                if(progressFlag.equals("1")){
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
    private void getCustomerDataAddNewMustell(String catId,String subCatId,String prdName,int count,String type){
        try {

            if(type.equals("normal")) {
                sales_details.clear();
                mustsellitemcount=0;
            }
            if(subCatId.equals("")){
                subCatId = "0";
            }
            if(catId.equals("")){
                catId = "0";
            }
            String query = "c.cus_id in (" + customer_id + ")";
            if(!prdName.equals("")){
                query = query + " and (prd_name LIKE '%"+prdName+"%' OR prd_code LIKE '%"+prdName+"%')";
            }
            if (!catId.equals("0")) {
                query = query + " and a.prd_cat_id = "+catId;
            }
            if (Integer.parseInt(subCatId) > 0) {
                query = query + " and a.prd_sct_id = "+subCatId;
            }
            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeSalesForSpinnerMustell(count,query,customer_id);//customer_id, payment_type);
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
                model.setWeighingItem(item_list.get(i).getWeighingItem());
                if(enabled.equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                model.setCaseQty("0");
                model.setPieceQty("0");

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCsdelive(item_list.get(i).getH_uom_Qty());
                model.setPcdelive(item_list.get(i).getL_uom_Qty());

                if(item_list.get(i).getWeighingItem().equals("Y")) {
                    double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                    qty = qty - saleqty;

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];


                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));
                }
                else{
                    int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'FC','FG'"));
                    qty = qty - saleqty;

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
                }


                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());

                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(String.valueOf("0"));
                if(PriceChangeTempTableAdapter.IsItemExistsInDb(item_list.get(i).getPrd_id()) > 0){
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(item_list.get(i).getPrd_id()));
                }
                else {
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
                if(item_list.get(i).getIs_mus_sell_item().equals("Y"))
                {
                    mustsellitemcount=mustsellitemcount+1;
                }
                model.setStockqty(item_list.get(i).getStockquantity());

                sales_details.add(model);
            }

            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(sales_details.size()>0){
                if(progressFlag.equals("1")){
                    stopFunctionCall = "0";
                }
            }
            else {
                if(progressFlag.equals("1")){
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



    private void getCustomerItemsSuggestedFilter(String catId,String subCatId,String prdName,int count,String type) {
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

            item_list = SuggestedSalesReqTableAdapter.getSuggestedOrderItems(count, query, customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (item_list.get(i).getWeighingItem().equals("Y")) {

                    double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                    qty = qty - saleqty;
                    if (qty > 0) {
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
                        model.setSortOrder(Integer.parseInt("0"));
                        model.setUpc(item_list.get(i).getPrd_upc());
                        model.setCatID(item_list.get(i).getCatID());
                        model.setSubCatID(item_list.get(i).getSubCatID());
                        model.setPrd_image(item_list.get(i).getPrd_Image());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());

                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_ID()));
                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                        model.setTrans_type("SL");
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
                        model.setStockqty(item_list.get(i).getStockquantity());

                        sales_details.add(model);

                    }
                }///
                else {
                    int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                    qty = qty - saleqty;
                    if (qty > 0) {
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
                        model.setSortOrder(Integer.parseInt("0"));
                        model.setUpc(item_list.get(i).getPrd_upc());
                        model.setCatID(item_list.get(i).getCatID());
                        model.setSubCatID(item_list.get(i).getSubCatID());
                        model.setPrd_image(item_list.get(i).getPrd_Image());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());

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
                        model.setStockqty(item_list.get(i).getStockquantity());

                        sales_details.add(model);

                    }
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
    private void getCustomerItemsSuggestedFilter_fore_cast(String catId,String subCatId,String prdName,int count,String type) {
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

            item_list = SuggestedSalesReqTableAdapter.getSuggestedOrderItems_fore_cast(count, query, customer_id, payment_type);
            for (int i = 0; i < item_list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();

                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                    qty = qty - saleqty;
                    if (qty > 0) {
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(item_list.get(i).getPrd_Name());
                        } else {
                            model.setItm_name(item_list.get(i).getPrd_nameArabic());
                        }
                        model.setItm_code(item_list.get(i).getPrd_code());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());
                        model.setIsVatEnabled(item_list.get(i).getIsVat());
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
                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                        model.setTrans_type("SL");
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
                        model.setStockqty(item_list.get(i).getStockquantity());

                        sales_details.add(model);

                    }
                } else {
                    int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                    qty = qty - saleqty;
                    if (qty > 0) {
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(item_list.get(i).getPrd_Name());
                        } else {
                            model.setItm_name(item_list.get(i).getPrd_nameArabic());
                        }
                        model.setItm_code(item_list.get(i).getPrd_code());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());
                        model.setIsVatEnabled(item_list.get(i).getIsVat());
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
                        model.setStockqty(item_list.get(i).getStockquantity());

                        sales_details.add(model);

                    }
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

    private void getCustomerItemsSuggestedFilter_MustSell(String catId,String subCatId,String prdName,int count,String type) {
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

                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                    qty = qty - saleqty;
                    if (qty > 0) {
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(item_list.get(i).getPrd_Name());
                        } else {
                            model.setItm_name(item_list.get(i).getPrd_nameArabic());
                        }
                        model.setItm_code(item_list.get(i).getPrd_code());
                        model.setIsVatEnabled(item_list.get(i).getIsVat());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());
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
                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                        model.setTrans_type("SL");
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
                        model.setStockqty(item_list.get(i).getStockquantity());

                        sales_details.add(model);

                    }
                } else {
                    int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_ID(), "'FC','FG'"));
                    qty = qty - saleqty;
                    if (qty > 0) {
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(item_list.get(i).getPrd_Name());
                        } else {
                            model.setItm_name(item_list.get(i).getPrd_nameArabic());
                        }
                        model.setItm_code(item_list.get(i).getPrd_code());
                        model.setIsVatEnabled(item_list.get(i).getIsVat());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());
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
                        model.setStockqty(item_list.get(i).getStockquantity());

                        sales_details.add(model);

                    }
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

    private void getEditOrderRequestData(int count,String type,String catId,String subCatId,String prdName){
        try {


            if(type.equals("normal")){
                sales_details.clear();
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

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();

            list = SalesTransactionDetailTableAdapter.getNewOrderRequestData(String.valueOf(transaction_id),customer_id,count,query);
            for (int i = 0; i < list.size(); i++) {
                if(Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    model.setStockqty(list.get(i).getStockqty());
                    model.setWeighingItem(list.get(i).getWeighingItem());

                    if(list.get(i).getWeighingItem().equals("Y")) {

                        double qty = Double.parseDouble(list.get(i).getStockqty());
                        double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                        qty = qty - saleqty;


                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];
                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                    }
                    else{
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
                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                    }

                    model.setTrans_type("SL");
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
                    model.setApprovalReasonId("0");
                    if(list.get(i).getIs_mus_sell_item().equals("Y"))
                    {
                        mustsellitemcount=mustsellitemcount+1;
                    }
                    model.setStockqty(item_list.get(i).getStockquantity());

                    sales_details.add(model);
                }

            }

            SalesTransactionDetailTableAdapter.deletetrxndetail();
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
    private void getEditOrderRequestData_order_delivery(int count,String type,String catId,String subCatId,String prdName){
        try {


            if(type.equals("normal")){
                sales_details.clear();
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

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();

            list = SalesTransactionDetailTableAdapter.getNewOrderRequestData_order_delivery(String.valueOf(transaction_id),customer_id,count,query);
            for (int i = 0; i < list.size(); i++) {
                if(Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    model.setStockqty(list.get(i).getStockqty());
                    model.setWeighingItem(list.get(i).getWeighingItem());

                    if(list.get(i).getWeighingItem().equals("Y")) {

                        double qty = Double.parseDouble(list.get(i).getStockqty());
                        double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                        qty = qty - saleqty;

                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];
                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                    }
                    else{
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
                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                    }

                    model.setTrans_type(list.get(i).getTrans_type());
                    if(list.get(i).getTrans_type().equals("FG"))
                        list.get(i).setTransactionType("FG");
                    else
                        list.get(i).setTransactionType("SL");

                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                    String enabled = list.get(i).getIsVatEnabled();
                    if (enabled.equals("")) {
                        model.setIsVatEnabled("Y");
                    } else {
                        model.setIsVatEnabled(enabled);
                    }

                    model.setItm_code(list.get(i).getItm_code());
                    model.setPrd_image(list.get(i).getPrd_image());
                    if(list.get(i).getStockqty().equals("0"))
                    {
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                    }
                    else
                    {
                        model.setCaseQty(list.get(i).getH_uom_qty());
                        model.setPieceQty(list.get(i).getL_uom_qty());
                    }

                    model.setCsdelive(list.get(i).getH_uom_ord_qty());
                    model.setPcdelive(list.get(i).getL_uom_ord_qty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    model.setApprovalReasonId("0");
                    model.setCatID(list.get(i).getCatID());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setSubCatID(list.get(i).getSubCatID());
                    String priceChangeStatus = PriceChangeApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id());
                    if(priceChangeStatus.equals("0") || priceChangeStatus.equals(""))
                    {
                        model.setPriceChangeStatus("");
                    }
                    else {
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
                    if(PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals(""))
                    {
                        model.setPartialDeliveryApprovalStatus("");
                    }
                    else {
                        model.setPartialDeliveryApprovalStatus(PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
                    }
                    model.setIsPartialDelivery("N");
                    model.setApprovalReasonId(list.get(i).getRsn_id());
                    model.setDiscount_od(list.get(i).getDiscount_od());
                    if(list.get(i).getIs_mus_sell_item().equals("Y"))
                    {
                        mustsellitemcount=mustsellitemcount+1;
                    }
                    model.setStockqty(list.get(i).getStockqty());

                    sales_details.add(model);
                }

            }

            SalesTransactionDetailTableAdapter.deletetrxndetail();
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

    private void getEditOrderRequestData_must_sell(int count,String type,String catId,String subCatId,String prdName){
        try {


            if(type.equals("normal")){
                sales_details.clear();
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

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();

            list = SalesTransactionDetailTableAdapter.getNewOrderRequestData_mustell(String.valueOf(transaction_id),customer_id,count,query);
            for (int i = 0; i < list.size(); i++) {
                if(Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    model.setWeighingItem(list.get(i).getWeighingItem());

                    if(list.get(i).getWeighingItem().equals("Y")) {

                        double qty = Double.parseDouble(list.get(i).getStockqty());
                        double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                        qty = qty - saleqty;

                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                        String HigherUOMname = returnArrayH[3];

                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                        String LowerUOMname = returnArrayL[3];

                        model.setTrans_type("SL");

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));
                    }
                    else{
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
                    }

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
                    if(list.get(i).getIs_mus_sell_item().equals("Y"))
                    {
                        mustsellitemcount=mustsellitemcount+1;
                    }
                    model.setStockqty(list.get(i).getStockqty());
                    sales_details.add(model);
                }

            }

            SalesTransactionDetailTableAdapter.deletetrxndetail();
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

    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    double lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
                            (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()));
                    subTotal = subTotal + lineTotal;
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                        Log.d("vat", list.get(i).getVatPercent());
                        vatPercent = vatPercent + vat;
                    }
                }
            } else {
                for (int i = 0; i < sales_details.size(); i++) {
                    double lineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice())) +
                            (Double.parseDouble(sales_details.get(i).getPieceQty()) * Double.parseDouble(sales_details.get(i).getPiecePrice()));
                    subTotal = subTotal + lineTotal;
                    if (sales_details.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * lineTotal;
                        Log.d("vat", sales_details.get(i).getVatPercent());
                        vatPercent = vatPercent + vat;
                    }
                }
            }
            Log.d("subtotal", String.valueOf(subTotal));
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
            double H_uom_qty;
            double L_uom_qty;
            boolean isFG = false;

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    if (!"FG".equals(list.get(i).getTrans_type())) {

                        if (list.get(i).getH_uom_qty().equals("")) {
                            H_uom_qty = 0.00;
                        } else {
                            H_uom_qty = Double.parseDouble(list.get(i).getH_uom_qty());
                        }
                        if (list.get(i).getL_uom_qty().equals("")) {
                            L_uom_qty = 0.00;
                        } else {
                            L_uom_qty = Double.parseDouble(list.get(i).getL_uom_qty());
                        }
                        double lineTotal = (H_uom_qty * Double.parseDouble(list.get(i).getH_uom_price())) +
                                (L_uom_qty * Double.parseDouble(list.get(i).getL_uom_price())) - Double.parseDouble(list.get(i).getDiscount_od());
                        subTotal = subTotal + lineTotal;
                        if (list.get(i).getIsVatEnabled().equals("Y")) {
                            double vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                            Log.d("vat", list.get(i).getVatPercent());
                            vatPercent = vatPercent + vat;
                        }

                    }
                }
            } else {
                tvSubTotal.setText("0.00");
                tvVat.setText("0.00");
                tvTotalAmount.setText("0.00");
                stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00) + " ");
                stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00) + " ");
                stvTotalAmount = (StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

            }
            Log.d("subtotal", String.valueOf(subTotal));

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
            ivMenu = albView.findViewById(R.id.iv_menu);

            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_sales);
            etSearch = findViewById(R.id.et_search_sales);
            ivClear = findViewById(R.id.iv_clear_sales);
            btnProceed = findViewById(R.id.btn_proceed_sales);
            btnSendForApproval = findViewById(R.id.btn_send_for_approval_sales);
            tv_partial_delivery = findViewById(R.id.tv_partial_delivery);
            btnSendForApprovalPrice = findViewById(R.id.btn_send_for_Price_approval_sales);
            rlRefresh = findViewById(R.id.rl_refresh_sales);

            rl_refresh = findViewById(R.id.rl_refresh);
            ivFilter = findViewById(R.id.iv_filter_sales);
            ivDot = findViewById(R.id.iv_greendot_sales);
            rl_title = albView.findViewById(R.id.rl_title);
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
            tv_must_sell = findViewById(R.id.tv_must_sell);
            tv_forcaste = findViewById(R.id.tv_forcaste);
            ll_must_sell = findViewById(R.id.ll_must_sell);
            ll_fore_casted = findViewById(R.id.ll_fore_casted);
            tv_payment_type = findViewById(R.id.tv_payment_type);
            tv_lpoNumber = findViewById(R.id.tv_void_invoice_list_adapter);
            tvOrder_number = findViewById(R.id.tv_invoice_number_invoice_list_adapter);
            tvLpoDivider = findViewById(R.id.tv_divider2_invoice_list_adapter);
            orderTypeList = new ArrayList<>();
            itemList = new ArrayList<>();
            subCatList = new ArrayList<>();
            categoryList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            new DismissKeyboard(this, findViewById(R.id.layout_sales));
            if (logFile == null)
                logFile = new LogFile(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.anim_item);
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
            ivMenu.setVisibility(VISIBLE);
            tv_payment_type.setText(payment_type);
            if (lpoNumber == null) {
                tv_lpoNumber.setVisibility(GONE);
                tvLpoDivider.setVisibility(INVISIBLE);
            }
            else{
                tv_lpoNumber.setVisibility(VISIBLE);
                tv_lpoNumber.setText(String.valueOf(lpoNumber));

            }
            tvOrder_number.setText(order_Number);
            deliveryNoteInvoice=CustomerTableAdapter.getDeliveryNoteInvoiceType(customer_id);
            RecentOrderDeliveryHeaderTableAdapter.updateDelnoteInvoiceType(salID, deliveryNoteInvoice,customer_id);
            if (LoginSharedPref.getRouteType().equals("DL")) {
                tvActivityTitle.setText(getText(R.string.Delivery_itemdetail));
            } else {
                tvActivityTitle.setText(getText(R.string.sales));
            }
            btnProceed.setVisibility(VISIBLE);

            if (isPage.equals("orderDelivery")) {
                tvOrdQtyLabel.setVisibility(VISIBLE);
                tvPriceOD.setVisibility(VISIBLE);
                tvQtyOD.setVisibility(VISIBLE);
                tvPriceLabel.setVisibility(GONE);
                tvQtyLabel.setVisibility(GONE);
            } else {
                tvOrdQtyLabel.setVisibility(GONE);
                tvPriceOD.setVisibility(GONE);
                tvQtyOD.setVisibility(GONE);
                tvPriceLabel.setVisibility(VISIBLE);
                tvQtyLabel.setVisibility(VISIBLE);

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
            rvItems = findViewById(R.id.rv_items_sales);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            salesItemsAdapter = new SalesDeliveryAdapter(this, sales_details, isPage, isApproved);
            rvItems.setAdapter(salesItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private boolean must_sell_item_condition(int no) {
        boolean allow=true;
        int mussellno=no;
        acheivedno=0;
        int mustsellitemonlist=0;
        if(isPage.equals("orderDelivery"))
        {
            return allow;
        }
        sales_details_must_sell.clear();
        sales_details_must_sell = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();//customer_id, payment_type);
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();

        for (int i = 0; i < sales_details_must_sell.size(); i++) {
            if (!((sales_details_must_sell.get(i).getCaseQty().equals("0")) & (sales_details_must_sell.get(i).getPieceQty().equals("0")))) {
                if(sales_details_must_sell.get(i).getIs_mus_sell_item().equals("Y"))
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

    @TargetApi(Build.VERSION_CODES.R)
    private void listener() {
//        try
        {


            rlRefresh.setOnClickListener(v -> {
                getPriceChangeApprovalStatus();
            });

            rlBack.setOnClickListener(view -> {
                if (PDApprovalStatusTableAdapter.IsPriceChangeApproved() > 0) {
                   // if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                } else if (isDataChangeInAddNew()) {
                    //if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                } else {
                    //if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                }

            });


            btnSendForApprovalPrice.setOnClickListener(v -> {
                {

                    sendPriceChangeApprovalPhp();
                }
            });
            btnSendForApproval.setOnClickListener(v -> {
                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else {
                    if (isReasonForBatch()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery), getResources().getString(R.string.ok), "", "");

                    } else {
                        Sendforapproval();
                    }
                }
            });

            btnProceed.setOnClickListener(view -> {
//                etSearch.requestFocus();
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                filterData();
                ////////////
                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                } else if (!checkWithVanStock() && !isPage.equals("orderDelivery")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock), getResources().getString(R.string.ok), "", "");
                }
                else {
                    if (!isDataForBatch()) {
                        if(!ApprovalStatusBatch()){
                            showAlertDialog(getResources().getString(R.string.alert), Name +getResources().getString(R.string.rejected_from_back_end_please_select_complete_batch), getResources().getString(R.string.ok), "", "");

                        }
                        else
                        {

                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                                if (deliveryNoteInvoice.equals("DNS") && (payment_type != null &&
                                        Set.of("CS", "HC", "POS", "CH").contains(payment_type))) {
                                    dataentered = isDataAcceptable();

                                    ChangeOrderTypeDialog newDialogFragment = new ChangeOrderTypeDialog();
                                    Bundle bundle1 = new Bundle();

                                    bundle1.putString("cusID", customer_id);
                                    bundle1.putString("transaction_id", transaction_id);
                                    bundle1.putString("exp_del_date", exp_del_date);
                                    bundle1.putString("salID", salID);
                                    bundle1.putString("type", "deliverynote");
                                    bundle1.putString("payment_type", payment_type);
                                    bundle1.putString("deliveryNoteInvoice", deliveryNoteInvoice);
                                    bundle1.putString("dataentered", String.valueOf(dataentered));
                                    bundle1.putString("AlertString", AlertString);
                                    newDialogFragment.setArguments(bundle1);
                                    newDialogFragment.show(getSupportFragmentManager(), "New_Dialog_Fragment");

                                    return;
                                }
                                else {
                                   // if (languageManager.getLang().equals("en")) {
                                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
//                                    } else {
//                                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "proceedA");
//                                    }
                                }
                            }

                        }
                    }else {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery_for_batch_item), getResources().getString(R.string.ok), "", "");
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
                        ivClear.setVisibility(VISIBLE);

                    } else {
                        ivClear.setVisibility(INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(VISIBLE);
                        //salesItemsAdapter.updateList(filter(editable.toString().toLowerCase()));

                        pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                        if (Integer.parseInt(pKey) > 0) {
                            if (isPage.equals("orderDelivery")) {
                                if (categoryList.size() > 0 && subCatList.size() > 0) {
                                    getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                                }
//                                getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                            } else {
                                getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

                            }
                        } else if (isPage.equals("recentSales")) {
                            getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("suggestedSales")) {
                            getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("orderDelivery")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0)
                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else {
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        }


                    } else {
                        ivClear.setVisibility(INVISIBLE);
                        //salesItemsAdapter.updateList(sales_details);
                        rvItems.scrollToPosition(0);
                        pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                        if (Integer.parseInt(pKey) > 0) {
                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                if (isPage.equals("orderDelivery")) {
                                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                                    }
//                                    getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                                } else {
                                    getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

                                }
                            }
                        } else if (isPage.equals("recentSales")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                            }
                        } else if (isPage.equals("suggestedSales")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                            }
                        } else if (isPage.equals("orderDelivery")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                            }
                        } else {
                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                            }
                        }

                    }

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
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                    }
                }
            });
            ll_must_sell.setOnClickListener(view -> {
                if (Unselected_mus_sell == 0) {
                    iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
                    Unselected_mus_sell = 1;
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        getRecentOrdersFilter_must_sell("", "", "", 1, "normal");
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0)
                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

//                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData_must_sell(1, "normal", "", "", "");

                        }
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter_MustSell("", "", "", 1, "normal");
                    } else {
                        getCustomerDataAddNewMustell("", "", "", 1, "normal");
                    }
                    iv_forcaste.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_fore_cast = 0;

                } else {
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (isPage.equals("recentSales") && Integer.parseInt(pKey) <= 0) {
                        getRecentOrdersFilter("", "", "", 1, "normal");
                    } else if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0)
                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

//                            getEditOrderRequestData_order_delivery(1, "normal", "", "", "");
                        } else {
                            getEditOrderRequestData(1, "normal", "", "", "");
                        }
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter("", "", "", 1, "normal");
                    } else {
                        getCustomerDataAddNew("", "", "", 1, "normal");
                    }
                    iv_must_sell.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
                    Unselected_mus_sell = 0;

                }
            });

            ivClear.setOnClickListener(view ->

            {
                etSearch.setText("");
                i = 1;
                pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                if (Integer.parseInt(pKey) > 0) {
                    if (isPage.equals("orderDelivery")) {
                        if (categoryList.size() > 0 && subCatList.size() > 0)
                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

//                        getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                    } else {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

                    }
                } else if (isPage.equals("recentSales")) {
                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("suggestedSales")) {
                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("orderDelivery")) {
                    if (categoryList.size() > 0 && subCatList.size() > 0)
                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

//                    getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else {
                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                }

            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                getOrderDeliveryDataFilter("","", etSearch.getText().toString(),1, "normal");
                            }
//                            getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString());
                        } else {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString());

                        }
                    } else if (isPage.equals("recentSales")) {
                        getRecentOrdersFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("orderDelivery")) {
                        if (categoryList.size() > 0 && subCatList.size() > 0)
                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");


                       // getOrderDeliveryDataFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                    } else {
                        getCustomerDataAddNew(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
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
                    pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                    if (Integer.parseInt(pKey) > 0) {
                        if (isPage.equals("orderDelivery")) {
                            if (categoryList.size() > 0 && subCatList.size() > 0)
                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

//                            getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        } else {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

                        }
                    } else if (isPage.equals("recentSales")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("suggestedSales")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("orderDelivery")) {
                        if (categoryList.size() > 0 && subCatList.size() > 0)
                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");

                       } else {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            //Pagination process
            rvItems.addOnScrollListener(new RecyclerView.OnScrollListener() {
                @Override
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    super.onScrolled(recyclerView, dx, dy);
                    // Check if the last item is visible
                    int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                    int itemCount = layoutManager.getItemCount();
                    if (lastVisibleItemPosition == itemCount - 1) {

                        if (!isLoading && stopFunctionCall.equals("0")) {
                            isLoading = true;
                            progressFlag = "1";
                            i++;

                            recyclerView.post(() -> {

                                pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);

                                if (etSearch.getText().toString().length() <= 0) {

                                    if (Integer.parseInt(pKey) > 0) {
                                        if (isPage.equals("orderDelivery")) {
                                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                            }
                                        } else {
                                            getEditOrderRequestData(i, "scroll",
                                                    categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                    subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                    "");
                                        }
                                    } else if (isPage.equals("recentSales")) {
                                        getRecentOrdersFilter(
                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                "", i, "scroll");
                                    } else if (isPage.equals("suggestedSales")) {
                                        getCustomerItemsSuggestedFilter(
                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                "", i, "scroll");
                                    } else if (isPage.equals("orderDelivery")) {
//                                        getOrderDeliveryDataFilter(
//                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
//                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
//                                                "", i, "scroll");
                                        if (categoryList.size() > 0 && subCatList.size() > 0) {
                                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                        }
                                    } else {
                                        getCustomerDataAddNew(
                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                "", i, "scroll");
                                    }

                                } else {

                                    String searchText = etSearch.getText().toString();

                                    if (Integer.parseInt(pKey) > 0) {
                                        if (isPage.equals("orderDelivery")) {
//                                            getEditOrderRequestData_order_delivery(i, "scroll",
//                                                    categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
//                                                    subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
//                                                    searchText);
                                            if (categoryList.size() > 0 && subCatList.size() > 0) {
                                                getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                            }
                                        } else {
                                            getEditOrderRequestData(i, "scroll",
                                                    categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                    subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                    searchText);
                                        }
                                    } else if (isPage.equals("recentSales")) {
                                        getRecentOrdersFilter(
                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                searchText, i, "scroll");
                                    } else if (isPage.equals("suggestedSales")) {
                                        getCustomerItemsSuggestedFilter(
                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                searchText, i, "scroll");
                                    } else if (isPage.equals("orderDelivery")) {
//                                        getOrderDeliveryDataFilter(
//                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
//                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
//                                                searchText, i, "scroll");
                                        if (categoryList.size() > 0 && subCatList.size() > 0) {
                                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                        }
                                    } else {
                                        getCustomerDataAddNew(
                                                categoryList.get(categorySpinner.getSelectedItemPosition()).getId(),
                                                subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(),
                                                "", i, "scroll");
                                    }
                                }

                                isLoading = false;
                            });
                        }
                    }


                }
            });

            ivMenu.setOnClickListener(view -> {
                ivMenu.startAnimation(fadeInAnimation);
                String stxnid = RecentOrderDeliveryHeaderTableAdapter.getSalTrxnid(salID);
                String lpo = RecentOrderDeliveryHeaderTableAdapter.getLponumber(stxnid);
                dataentered = isDataAcceptable();

                DeliveryMenuFragment menuDialog = new DeliveryMenuFragment();
                Bundle bundle1 = new Bundle();
                bundle1.putString("OrderID", stxnid);
                bundle1.putString("Lponum", lpo);
                bundle1.putString("cusID", customer_id);
                bundle1.putString("transaction_id", transaction_id);
                bundle1.putString("exp_del_date", exp_del_date);
                bundle1.putString("salID", salID);
                bundle1.putString("payment_type", payment_type);
                bundle1.putString("deliveryNoteInvoice", deliveryNoteInvoice);
                bundle1.putString("dataentered", String.valueOf(dataentered));
                bundle1.putString("AlertString", AlertString);
                menuDialog.setArguments(bundle1);
                menuDialog.show(getSupportFragmentManager(), "MenuAlert");
            });
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }
    private void filterData() {
            if(etSearch.getText().toString().trim().length()>0 || categorySpinner.getSelectedItemPosition()>0) {
                setCategorySpinner();
                etSearch.setText("");
                i = 1;
                pKey = SalesTransactionHeaderTableAdapter.getSingleId(transaction_id);
                if (Integer.parseInt(pKey) > 0) {
                    if (isPage.equals("orderDelivery")) {
                        if (categoryList.size() > 0 && subCatList.size() > 0) {
                            getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        }
//                        getEditOrderRequestData_order_delivery(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                    } else {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

                    }
                } else if (isPage.equals("recentSales")) {
                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("suggestedSales")) {
                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("orderDelivery")) {

                    if (categoryList.size() > 0 && subCatList.size() > 0) {
                        getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                    }
//                    getOrderDeliveryDataFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else {
                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                }
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_remove_all_filters), getResources().getString(R.string.ok), "", "");
                return;
            }

        }


    private void proceedAfterCashCheck() {
        if (!isDataChangeInAddNew()) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
        } else if (!checkWithVanStock() && !isPage.equals("orderDelivery")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.entered_qty_is_greater_than_vanstock), getResources().getString(R.string.ok), "", "");
        }
        else {
            if (!isDataForBatch()) {
                if(!ApprovalStatusBatch()){
                    showAlertDialog(getResources().getString(R.string.alert), Name +getResources().getString(R.string.rejected_from_back_end_please_select_complete_batch), getResources().getString(R.string.ok), "", "");

                }
                else
                {
                   // if (languageManager.getLang().equals("en")) {
                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
//                    } else {
//                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "proceedA");
//                    }

                }
            }else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason_for_partial_delivery_for_batch_item), getResources().getString(R.string.ok), "", "");
            }
        }
    }
    public Boolean isDataAcceptable() {
        if (!isDataChangeInAddNew()) {
            AlertString=getResources().getString(R.string.You_have_not_added_a_single_quantity);
            return false;
        } else if (!checkWithVanStock() && !isPage.equals("orderDelivery")) {
            AlertString=getResources().getString(R.string.entered_qty_is_greater_than_vanstock);
            return false;
        }
        else {
            if (!isDataForBatch()) {
                if(!ApprovalStatusBatch()){
                    AlertString=Name +getResources().getString(R.string.rejected_from_back_end_please_select_complete_batch);
                    return false;

                }
                else
                {
                    return true;
                }
            }else {
                AlertString=getResources().getString(R.string.please_select_reason_for_partial_delivery_for_batch_item);
                return false;
            }
        }
    }


    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetPDProductApprovalStatusPHP)
                    .setTag(GetPDProductApprovalStatusTag)
                    .setKeys(GetPDProductApprovalStatusDataKeys)
                    .setValues(new String[]{salID})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetPDProductApprovalStatusTag);
        }
    }


    @Override
    public void PlusPressed(int pos) {
        try
        {

            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(sales_details.get(pos).getCld_itm_id(), sales_details.get(pos).getTrans_type());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                list.setApprovalReasonId(sales_details.get(pos).getApprovalReasonId());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(sales_details.get(pos).getTrans_type());
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setUpc(sales_details.get(pos).getUpc());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
            } else if (sales_details.get(pos).getWeighingItem().equals("N") && (Integer.parseInt(sales_details.get(pos).getCaseQty()) > 0 || Integer.parseInt(sales_details.get(pos).getPieceQty()) > 0)) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setApprovalReasonId(sales_details.get(pos).getApprovalReasonId());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(sales_details.get(pos).getTrans_type());
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(sales_details.get(pos).getUpc());
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            } else if (sales_details.get(pos).getWeighingItem().equals("Y") && (Double.parseDouble(sales_details.get(pos).getCaseQty()) > 0 || Double.parseDouble(sales_details.get(pos).getPieceQty()) > 0)) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setApprovalReasonId(sales_details.get(pos).getApprovalReasonId());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(sales_details.get(pos).getTrans_type());
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(sales_details.get(pos).getUpc());
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            }

            if (isPage.equals("orderDelivery")) {
                priceCalculation_OD();
            } else {
                priceCalculation();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
int checked =0;
        for (int i = 0; i < sales_details.size(); i++) {
            if (sales_details.get(i).getWeighingItem().equals("Y")) {
                double csdelive;
                double Pcdelive;
                double CaseQty;
                double PieceQty;
                if (sales_details.get(i).getCsdelive().equals("")) {
                    csdelive = 0;
                } else {
                    csdelive = Double.parseDouble(sales_details.get(i).getCsdelive());
                }
                if (sales_details.get(i).getCaseQty().equals("")) {
                    CaseQty = 0;
                } else {
                    CaseQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                }

                if (sales_details.get(i).getPcdelive().equals("")) {
                    Pcdelive = 0;
                } else {
                    Pcdelive = Double.parseDouble(sales_details.get(i).getPcdelive());
                }
                if (sales_details.get(i).getPieceQty().equals("")) {
                    PieceQty = 0;
                } else {
                    PieceQty = Double.parseDouble(sales_details.get(i).getPieceQty());
                }
                if (csdelive == CaseQty && Pcdelive == PieceQty) {
                    checked+=1;
                }
                else{
                    tv_partial_delivery.setVisibility(VISIBLE);
                    break;
                }
            } else {
                int csdelive;
                int Pcdelive;
                int CaseQty;
                int PieceQty;
                if (sales_details.get(i).getCsdelive().equals("")) {
                    csdelive = 0;
                } else {
                    csdelive = Integer.parseInt(sales_details.get(i).getCsdelive());
                }
                if (sales_details.get(i).getCaseQty().equals("")) {
                    CaseQty = 0;
                } else {
                    CaseQty = Integer.parseInt(sales_details.get(i).getCaseQty());
                }

                if (sales_details.get(i).getPcdelive().equals("")) {
                    Pcdelive = 0;
                } else {
                    Pcdelive = Integer.parseInt(sales_details.get(i).getPcdelive());
                }
                if (sales_details.get(i).getPieceQty().equals("")) {
                    PieceQty = 0;
                } else {
                    PieceQty = Integer.parseInt(sales_details.get(i).getPieceQty());
                }
                if (csdelive == CaseQty && Pcdelive == PieceQty) {
                    checked+=1;
                }
                else{
                    tv_partial_delivery.setVisibility(VISIBLE);
                    break;
                }
            }

        }
        if (checked==sales_details.size()){
            tv_partial_delivery.setVisibility(GONE);
        }
    }

    private void reloadData(int pos) {
        salesItemsAdapter.notifyItemChanged(pos);
    }

    public void SaveHeader() {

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
            chmodel.setDelNoteInvoiceType(deliveryNoteInvoice);

            chmodel.setDocumentTypeChangeApprovalID(documentTypeChangeApprovalID);
            chmodel.setPaymentTermsChangeApprovalID(paymentTermsChangeApprovalID);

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
//        SalesTransactionHeaderTableAdapter.updateInvoiceAmount(headerkey,tot);
//        SalesTransactionHeaderTableAdapter.updateVatAmount(headerkey,vat);
            SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);
            if (headerkey > 0) {
                //SalesTransactionHeaderTableAdapter.updateSalesNumber(headerkey, orderNumber);
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                for (int i = 0; i < sales_details.size(); i++) {
                    if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(headerkey));
                        list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                        list.setCasePrice(sales_details.get(i).getCasePrice());
                        if (sales_details.get(i).getTrans_type().equals("FG"))
                            list.setTransactionType("FG");
                        else
                            list.setTransactionType("SL");//SL for sales
                        list.setPiecePrice(sales_details.get(i).getPiecePrice());
                        list.setCaseQty(sales_details.get(i).getCaseQty());
                        list.setPieceQty(sales_details.get(i).getPieceQty());
                        list.setElgretcaseQty("0");
                        list.setElgretpieceQty("0");
                        list.setRsn_id(sales_details.get(i).getApprovalReasonId());
                        list.setLineTotal(sales_details.get(i).getLineTotal());
                        list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                        String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                        if (enabled.equals("Y")) {
                            list.setVatPercent(sales_details.get(i).getVatPercent());
                        } else {
                            list.setVatPercent("0.00");
                        }

                        //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,sales_details.get(i).getCld_itm_id()));
                        Log.d("lineTotal", sales_details.get(i).getLineTotal());
                        list.setUpc(sales_details.get(i).getUpc());
                        list.setRet_Invoice_No("0");
                        list.setHigherSpclPriceId("0");
                        list.setLowerSpclPriceId("0");
                        list.setWeighingItem(sales_details.get(i).getWeighingItem());
                        model.add(list);
                    }
                }
                SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
                if (logFile != null) {
                    logFile.generateHeadLineLog("Invoice data");
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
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
                    for (int i = 0; i < sales_details.size(); i++) {
                        if ((!(sales_details.get(i).getCaseQty().equals("0")) || !(sales_details.get(i).getPieceQty().equals("0")))) {
                            String value = " " + sales_details.get(i).getCld_itm_id() + "    " +
                                    sales_details.get(i).getCasePrice() + "    " + sales_details.get(i).getPiecePrice() + "    " +
                                    sales_details.get(i).getCaseQty() + "    " + sales_details.get(i).getPieceQty();
                            logFile.generateValueLog(value);
                        }
                    }
                }
                finish();
            }

            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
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



    private void Sendforapproval() {
        try {


            Double subtotal = Double.parseDouble(stvSubTotal.trim());
            Double vat = Double.parseDouble(stvVat.trim());
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.PartialDeliveryApprovalPHP)
                        .setTag(PartialDeliveryApprovalTag)
                        .setKeys(Constants.PartialDeliveryApprovalRequestKeys)
                        .setValues(new String[]{salID, "P", LoginSharedPref.getUsrId(), String.valueOf(subtotal + vat), getApprovalItemsJson(), getItemBatchInfo(), LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            ArrayList<BatchArrayList> data1 = SalesBatchTableAdapter.getAllBatchDataForInvoice();
            ArrayList<BatchArrayList> data=new ArrayList<>();
            for (int i = 0; i < data1.size(); i++) {
                BatchArrayList model = data1.get(i);
                if (!data1.get(i).getLiQty().equals("0")){
                    data.add(model);
                }
            }
            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
//                try {

                obj.put("PrdID", data.get(i).getItemId());
                obj.put("BatchNum", data.get(i).getBatch_Code());
                obj.put("BatchExpiry", data.get(i).getBatch_Date());
                obj.put("BatchQty", data.get(i).getLiQty());
                if( data.get(i).getTransType().equals("SL"))
                {
                    obj.put("TransType", "OR");
                }
                else {
                    obj.put("TransType", data.get(i).getTransType());
                }

//                } catch (JSONException e) {
//                    e.printStackTrace();
//                }
                jsonArray.put(obj);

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


    private String getApprovalItemsJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        try {
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();


            list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).getWeighingItem().equals("Y")) {
                    if (Double.parseDouble(list.get(i).getH_uom_qty()) != Double.parseDouble(list.get(i).getH_uom_ord_qty()) ||
                            Double.parseDouble(list.get(i).getL_uom_qty()) != Double.parseDouble(list.get(i).getL_uom_ord_qty()) ||
                            !list.get(i).getApprovalReasonId().equals("0")) {

                        obj = new JSONObject();
                        if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y")) {
                            try {

                                obj.put("ItemId", list.get(i).getCld_itm_id());
                                obj.put("HigherUOM", list.get(i).getH_uom_id());
                                obj.put("HigherQty", list.get(i).getH_uom_qty());
                                obj.put("LowerUOM", list.get(i).getL_uom_id());
                                obj.put("LowerQty", list.get(i).getL_uom_qty());
                                obj.put("ReasonId", list.get(i).getApprovalReasonId());
                                if (list.get(i).getTrans_type().equals("SL")) {
                                    obj.put("TransType", "OR");
                                } else {
                                    obj.put("TransType", list.get(i).getTrans_type());
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            jsonArray1.put(obj);
                        } else {
                            try {

                                obj.put("ItemId", list.get(i).getCld_itm_id());
                                obj.put("HigherUOM", list.get(i).getH_uom_id());
                                obj.put("HigherQty", list.get(i).getH_uom_qty());
                                obj.put("LowerUOM", list.get(i).getL_uom_id());
                                obj.put("LowerQty", list.get(i).getL_uom_qty());
                                obj.put("ReasonId", list.get(i).getApprovalReasonId());
                                obj.put("TransType", list.get(i).getTrans_type());
                                if (list.get(i).getTrans_type().equals("SL")) {
                                    obj.put("TransType", "OR");
                                } else {
                                    obj.put("TransType", list.get(i).getTrans_type());
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            jsonArray1.put(obj);

                        }
                    }
                } else {
                    if (Integer.parseInt(list.get(i).getH_uom_qty()) != Integer.parseInt(list.get(i).getH_uom_ord_qty()) ||
                            Integer.parseInt(list.get(i).getL_uom_qty()) != Integer.parseInt(list.get(i).getL_uom_ord_qty()) ||
                            !list.get(i).getApprovalReasonId().equals("0")) {

                        obj = new JSONObject();
                        if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y")) {
                            try {

                                obj.put("ItemId", list.get(i).getCld_itm_id());
                                obj.put("HigherUOM", list.get(i).getH_uom_id());
                                obj.put("HigherQty", list.get(i).getH_uom_qty());
                                obj.put("LowerUOM", list.get(i).getL_uom_id());
                                obj.put("LowerQty", list.get(i).getL_uom_qty());
                                obj.put("ReasonId", list.get(i).getApprovalReasonId());
                                if (list.get(i).getTrans_type().equals("SL")) {
                                    obj.put("TransType", "OR");
                                } else {
                                    obj.put("TransType", list.get(i).getTrans_type());
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            jsonArray1.put(obj);
                        } else {
                            try {

                                obj.put("ItemId", list.get(i).getCld_itm_id());
                                obj.put("HigherUOM", list.get(i).getH_uom_id());
                                obj.put("HigherQty", list.get(i).getH_uom_qty());
                                obj.put("LowerUOM", list.get(i).getL_uom_id());
                                obj.put("LowerQty", list.get(i).getL_uom_qty());
                                obj.put("ReasonId", list.get(i).getApprovalReasonId());
                                obj.put("TransType", list.get(i).getTrans_type());
                                if (list.get(i).getTrans_type().equals("SL")) {
                                    obj.put("TransType", "OR");
                                } else {
                                    obj.put("TransType", list.get(i).getTrans_type());
                                }
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                            jsonArray1.put(obj);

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

        return String.valueOf(jsonArray1);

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
                .isCancelable(true)
                .show();
    }
    private void saveProceedData(){
        AssignmentQtyTableAdapter.deletetempAssignmentData();
        QualificationQtyTableAdapter.deletetempAssignmentData();
        FreeGoodTempBatchAdapter.deleteBatchTable();
        int reason = TemporarySalesRequestTableAdapter.getReasonCount("SL");
        String total = RecentOrderDeliveryDetailTableAdapter.DelFgQty(salID);
        int promo =SalesTransactionDetailTableAdapter.getPromoItemCountForOrder(salID);

        String deliveryStatus = (reason == 0) ? "FD" : "PD";
        String promoStatus = (promo > 0) ? "Y" : "N";
String salNum = SalesTransactionHeaderTableAdapter.getSalesNumber(transaction_id);
// Single insert call
        DeliveryStatusTableAdapter.insert(salID, promoStatus, deliveryStatus, total,salNum);
//        if (reason==0){
//            if (promo>0)
//            DeliveryStatusTableAdapter.insert(salID,"Y","FD",total);
//            else
//                DeliveryStatusTableAdapter.insert(salID,"N","FD",total);
//        }
//        else
//        {
//            if (promo>0)
//                DeliveryStatusTableAdapter.insert(salID,"Y","PD",total);
//            else
//                DeliveryStatusTableAdapter.insert(salID,"N","PD",total);
//        }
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
        chmodel.setRetType("");
        chmodel.setScheduledRequestNumber("0");
        chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
        chmodel.setDelNoteInvoiceType(deliveryNoteInvoice);

        chmodel.setDocumentTypeChangeApprovalID(documentTypeChangeApprovalID);
        chmodel.setPaymentTermsChangeApprovalID(paymentTermsChangeApprovalID);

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
        headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
        headerkey1 = headerkey;
         header = (int) SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
        SalesTransactionHeaderTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvSubTotal.trim()));

        SalesTransactionHeaderTableAdapter.updateSalesVatAmount(headerkey, vat);
        if (headerkey > 0) {
            sales_details.clear();
            sales_details = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();//customer_id, payment_type);
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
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
                    list.setH_uom_ord_qty(sales_details.get(i).getL_uom_ord_qty());
                    list.setL_uom_ord_qty(sales_details.get(i).getL_uom_ord_qty());
                    list.setH_uom_id(sales_details.get(i).getSelectedHigherUom());
                    list.setL_uom_id(sales_details.get(i).getSelectedLowerUom());
                    list.setH_uom_upc(sales_details.get(i).getHigherUpc());
                    list.setL_uom_upc(sales_details.get(i).getLowerUpc());
                    list.setElgretcaseQty("0");
                    list.setElgretpieceQty("0");
                    list.setLineTotal(sales_details.get(i).getLineTotal());
                    list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                    list.setDiscount_od(sales_details.get(i).getDiscount_od());
                    list.setDiscount(sales_details.get(i).getDiscount_od());
                    list.setRet_Invoice_No("0");
                    list.setHigherSpclPriceId("0");
                    list.setLowerSpclPriceId("0");

                    list.setRsn_id(sales_details.get(i).getApprovalReasonId());
                    String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                    if (enabled.equals("Y")) {
                        list.setVatPercent(sales_details.get(i).getVatPercent());
                    } else {
                        list.setVatPercent("0.00");
                    }
                    list.setWeighingItem(sales_details.get(i).getWeighingItem());
                    list.setUpc(sales_details.get(i).getUpc());
                    model.add(list);
                }
            }

            if (isPage.equals("orderDelivery")) {
                SalesTransactionDetailTableAdapter.insertAllSalesDeliveryDetails(model);
            }
            else {
                SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
            }
            if (logFile != null) {
                logFile.generateHeadLineLog("Invoice data");

                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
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
            if (!isItemQtyChanged()&&SalesTransactionDetailTableAdapter.getPromoItemCountForOrder(salID)>0) {
                Intent intent = new Intent(SalesDeliveryActivity.this, PromotionReviewFgDelActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", isPage);
                intent.putExtra("salID", salID);
                intent.putExtra("headIdRecent", headIdRecent);
                intent.putExtra("headerkey", headerkey);
                intent.putExtra("order_Number", order_Number);
                intent.putExtra("PD", "N");
                Log.d("INTENT_DEBUG", "headerkey before intent = " + headerkey);

                startActivity(intent);
                finish();

            }
            else if(isPromoItemQtyChanged()) {

                CheckNetworkStatus status2 = new CheckNetworkStatus(this);
                if (status2.isConnected() != null) {
                    delPromotion();
//                    DelPromoQualificationTag();
//                    DelPromoAssignmentTag();
//                    DelPromoRangeTag();

                }
                else {
                    if (CustomerTableAdapter.getRCS_ENABLE_OFFLINE_FG_QTY(customer_id).contains("PDFG")){
                        PartialDeliveryPromotionInternetCheckFragment creditDialog = new PartialDeliveryPromotionInternetCheckFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("transaction_id", transaction_id);
                        bundle.putString("payment_type", payment_type);
                        bundle.putString("isPage", isPage);
                        bundle.putString("salID", salID);
                        bundle.putString("headIdRecent", headIdRecent);
                        bundle.putLong("headerkey", (headerkey));
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }
                }

            }

            else{
                if (!getOrderDeliveryQtychange() && isPage.equals("orderDelivery")) {


                    AddOrderDeliveryDataFG(headerkey);

                    Intent intent = new Intent(SalesDeliveryActivity.this, InvoiceSummaryActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("deliveryNoteInvoice", deliveryNoteInvoice);
                    intent.putExtra("orderNumber", orderNumber);
                    startActivity(intent);
                    finish();


                }
                else {

                    Intent intent = new Intent(SalesDeliveryActivity.this, InvoiceSummaryActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("orderNumber", orderNumber);
                    intent.putExtra("order_Number", order_Number);
                    startActivity(intent);
                    finish();

                }
            }

        }
        progressBar.dismiss();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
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
                    // Intent intent = new Intent(SalesActivity.this, NewSalesJobActivity.class);
                    Intent intent = new Intent(SalesDeliveryActivity.this, NewSalesJobDynamicActivity.class);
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
//
//                if (isPage.equals("orderDelivery")) {
//                    SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
//                    SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
//                    SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
//                    SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
//                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
//                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
//                    AssignmentQtyTableAdapter.deletetempAssignmentData();
//                    QualificationQtyTableAdapter.deletetempAssignmentData();
//                    LineItemDiscTableAdapter.deletePromoRangeData();
//                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
//                    SalesBatchTableAdapter.deleteBatchTable();
//                    finish();
//                } else {
//                    // Intent intent = new Intent(SalesActivity.this, NewSalesJobActivity.class);
//                    Intent intent = new Intent(SalesDeliveryActivity.this, NewSalesJobDynamicActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("payment_type", payment_type);
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("salID", salID);
//                    intent.putExtra("headIdRecent", headIdRecent);
//
//                    SalesTransactionHeaderTableAdapter.updateSalesAmountnew(0.0);
//                    SalesTransactionHeaderTableAdapter.updateSalesVatAmountNew(0.0);
//                    SalesTransactionHeaderTableAdapter.updateVatNew(0.0);
//                    SalesTransactionHeaderTableAdapter.updateSubTotalNew(0.0);
//                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("SL");
//                    SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FG");
//                    AssignmentQtyTableAdapter.deletetempAssignmentData();
//                    QualificationQtyTableAdapter.deletetempAssignmentData();
//                    LineItemDiscTableAdapter.deletePromoRangeData();
//                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
//                    SalesBatchTableAdapter.deleteBatchTable();
//                    startActivity(intent);
//                    finish();
//                }
            }
            else if (String.valueOf(tag).equals("proceed")) {

                saveProceedData();
            }
            else if (String.valueOf(tag).equals("delivery")) {
                insertDeliveryNoteCancelPhpCall();
             }
	        else if(String.valueOf(tag).equals("cash_invoice_confirm")){
//                deliveryNoteInvoice="INV";
                proceedAfterCashCheck();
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
            if (String.valueOf(tag).equals("backA")) {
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
        Intent intent = new Intent(SalesDeliveryActivity.this, NewSalesJobDynamicActivity.class);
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
        SalesBatchTableAdapter.deleteBatchTable();
        startActivity(intent);
        finish();
        }

        }
            else if (String.valueOf(tag).equals("proceedA")) {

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
            chmodel.setRetType("");
            chmodel.setScheduledRequestNumber("0");
            chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
            chmodel.setDelNoteInvoiceType(deliveryNoteInvoice);

            chmodel.setDocumentTypeChangeApprovalID(documentTypeChangeApprovalID);
            chmodel.setPaymentTermsChangeApprovalID(paymentTermsChangeApprovalID);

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
            list.setH_uom_ord_qty(sales_details.get(i).getL_uom_ord_qty());
            list.setL_uom_ord_qty(sales_details.get(i).getL_uom_ord_qty());
            list.setH_uom_id(temp_sales_details.get(i).getH_uom_id());
            list.setL_uom_id(temp_sales_details.get(i).getL_uom_id());
            list.setH_uom_upc(temp_sales_details.get(i).getH_uom_upc());
            list.setL_uom_upc(temp_sales_details.get(i).getL_uom_upc());
            list.setElgretcaseQty("0");
            list.setElgretpieceQty("0");
            list.setLineTotal(temp_sales_details.get(i).getLineTotal());
            list.setOdd_TotalQty(temp_sales_details.get(i).getOdd_TotalQty());
            list.setRsn_id(sales_details.get(i).getApprovalReasonId());
            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
            if (enabled.equals("Y")) {
            list.setVatPercent(temp_sales_details.get(i).getVatPercent());
            } else {
            list.setVatPercent("0.00");
            }
            list.setWeighingItem(sales_details.get(i).getWeighingItem());
            list.setUpc(temp_sales_details.get(i).getUpc());
            list.setRet_Invoice_No("0");
            list.setHigherSpclPriceId("0");
            list.setLowerSpclPriceId("0");

            model.add(list);
            }
            }
            SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
            if (logFile != null) {
            logFile.generateHeadLineLog("Order Request data");

            logFile.generateKeyValueLog("CustomerID", customer_id);
            logFile.generateKeyValueLog("TransactionID", transaction_id);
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
            Intent intent = new Intent(SalesDeliveryActivity.this, NewSalesJobDynamicActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("isPage", isPage);
            intent.putExtra("salID", salID);
            intent.putExtra("headIdRecent", headIdRecent);
                intent.putExtra("orderNumber", orderNumber);
            startActivity(intent);
            finish();
            } else {
            Intent intent = new Intent(SalesDeliveryActivity.this, InvoiceSummaryActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("isPage", isPage);
            intent.putExtra("salID", salID);
            intent.putExtra("headIdRecent", headIdRecent);
                intent.putExtra("orderNumber", orderNumber);
            startActivity(intent);
            finish();
            }

            }

            progressBar.dismiss();
            }
            else if(String.valueOf(tag).equals("cash_invoice_confirm")){
            }
        }
        catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        }

public void insertDeliveryNoteCancelPhpCall(){
        try {
        String orderid = "0";
        String orderidref = "0";
        if (salID.contains("ORD")) {
        orderid = "0";
        orderidref = salID;   //string data
        } else {
        orderid = salID;
        orderidref = "0";
        }
        new CustomVolleyRequest.Builder()
        .with(this)
        .setUrl(URLNEW + Constants.InsDeliveryNoteCancelPHP)
        .setTag(InsDeliveryNoteCancelTag)
        .setKeys(Constants.InsDeliveryNoteCancelKeys)
        .setValues(new String[]{"R", orderid, customer_id})
        .setListener(this)
        .setLogfile(true)
        .setFullResponsePrint(true)
        .start();
        }
        catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        }

public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < sales_details.size(); i++) {
        if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
        return true;
        }
        }
        return false;
        }

public Boolean isReasonForBatch() {
        String Batch ="Y",reason ="Y";
        for (i = 0; i < sales_details.size(); i++) {
        if (!sales_details.get(i).getStockqty().equals("0")) {
        if (RouteItemsTableAdapter.getSpec(sales_details.get(i).getCld_itm_id()).equals("Y")&&(!sales_details.get(i).getCsdelive().equals(sales_details.get(i).getCaseQty()  )  ||!sales_details.get(i).getPcdelive().equals(sales_details.get(i).getPieceQty()))) {

        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(sales_details.get(i).getCld_itm_id());

        Log.d("itemExist", String.valueOf(itemExist));
        if (itemExist > 0) {

        int itemExistReason = TemporarySalesRequestTableAdapter.IsItemExistsInDbReason(sales_details.get(i).getCld_itm_id());
        Log.d("itemExistReason", String.valueOf(itemExistReason));

        if (itemExistReason > 0) {
        Batch = "Y";
        }
        else {
        reason = "N";
        break;
        }

                    }
                    else {
                        reason = "N";
                        break;
                    }
                }
            }

        }
        if (reason.equals("N"))
            return true;
        else
            return false;

    }
    public Boolean isDataForBatch() {

        String Batch = "N";

        int i = 0;

        ArrayList<SalesDetailDataModel> list = new ArrayList<>();

        list.clear();

        list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();

        for (i = 0; i < sales_details.size(); i++) {
            if (!sales_details.get(i).getStockqty().equals("0"))
                if (RouteItemsTableAdapter.getSpec(sales_details.get(i).getCld_itm_id()).equals("Y")) {

                    int itemExist = SalesBatchTableAdapter.IsItemExistsInDb(sales_details.get(i).getCld_itm_id());

                    if (itemExist > 0) {


                        int itemExistReason = SalesBatchTableAdapter.IsItemExistsInDbReason(sales_details.get(i).getCld_itm_id());

                        if (itemExistReason > 0) {
                            Batch = "Y";
                            break;
                        }
                    }
                    else {
                        Batch = "Y";
                        break;
                    }
                }


        }

        if (Batch.equals("Y"))

            return true;

        else {

            return false;

        }
    }

    public Boolean ApprovalStatusBatch() {

        String Batch = "Y", reason = "Y";
        int OrdQty = 0, batchQty = 0;
        for (i = 0; i < sales_details.size(); i++) {
            if (!sales_details.get(i).getStockqty().equals("0")) {
                if (RouteItemsTableAdapter.getSpec(sales_details.get(i).getCld_itm_id()).equals("Y")) {

                    if (sales_details.get(i).getPartialDeliveryApprovalStatus().equals("") ||sales_details.get(i).getPartialDeliveryApprovalStatus().equals("0") || sales_details.get(i).getPartialDeliveryApprovalStatus().equals("A")) {

                    } else {
                        OrdQty = ((Integer.parseInt(sales_details.get(i).getHigherUpc()) * Integer.parseInt(sales_details.get(i).getCsdelive())) + (Integer.parseInt(sales_details.get(i).getLowerUpc()) * Integer.parseInt(sales_details.get(i).getPcdelive())));

                        batchQty = SalesBatchTableAdapter.getCollectedSum(sales_details.get(i).getCld_itm_id());
                        if (OrdQty != (batchQty)) {
                            Name=sales_details.get(i).getItm_name();
                            reason = "N";
                        }
                    }
                }
            }
        }
        if (reason.equals("Y"))

            return true;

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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(SalesDeliveryActivity.this)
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
            public void onResult( LocationSettingsResult result) {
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
                                    SalesDeliveryActivity.this, 1000);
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
    public void onConnected(Bundle bundle) {
        Loggable.d("Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        Loggable.d("Location Service", "onConnectionSuspended i :" + i);
    }

    @Override
    public void onConnectionFailed(ConnectionResult connectionResult) {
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
                tvNoData.setVisibility(VISIBLE);
                rlFooter.setVisibility(INVISIBLE);
                liDivider.setVisibility(INVISIBLE);
            } else {
                tvNoData.setVisibility(GONE);
                rlFooter.setVisibility(VISIBLE);
                liDivider.setVisibility(VISIBLE);
            }
            ivDot.setVisibility(VISIBLE);
        } else {
            salesItemsAdapter.updateList(sales_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (sales_details.size() == 0) {
                tvNoData.setVisibility(VISIBLE);
                rlFooter.setVisibility(INVISIBLE);
                liDivider.setVisibility(INVISIBLE);
            } else {
                tvNoData.setVisibility(GONE);
                rlFooter.setVisibility(VISIBLE);
                liDivider.setVisibility(VISIBLE);
            }
            ivDot.setVisibility(INVISIBLE);

        }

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
            tvNoData.setVisibility(VISIBLE);
            rlFooter.setVisibility(INVISIBLE);
            liDivider.setVisibility(INVISIBLE);
        } else {
            tvNoData.setVisibility(GONE);
            rlFooter.setVisibility(VISIBLE);
            liDivider.setVisibility(VISIBLE);
        }
    }

    private boolean checkWithVanStock() {
        getOrderDeliveryDataFilterFinal("", "", "", 1, "normal");
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel list = sales_details.get(i);
            if(sales_details.get(i).getWeighingItem().equals("Y")) {
                double HQty = Double.parseDouble(list.getCaseQty()) * Double.parseDouble(list.getHigherUpc());
                double LQty = Double.parseDouble(list.getPieceQty()) * Double.parseDouble(list.getLowerUpc());
                double totalAddedQty = HQty + LQty;

                if (Double.parseDouble(list.getTotalpcs()) < totalAddedQty) {
                    return false;
                }
            }
            else{
                int HQty = Integer.parseInt(list.getCaseQty()) * Integer.parseInt(list.getHigherUpc());
                int LQty = Integer.parseInt(list.getPieceQty()) * Integer.parseInt(list.getLowerUpc());
                int totalAddedQty = HQty + LQty;

                if (Integer.parseInt(list.getTotalpcs()) < totalAddedQty) {
                    return false;
                }
            }
        }

        return true;
    }
    @Override
    public void callPopup(int pos) {
        try {
            Intent intent = new Intent(this, PriceChangeDeliveryActivity.class);
            intent.putExtra("itemId", sales_details.get(pos).getCld_itm_id());
            intent.putExtra("itemCode", sales_details.get(pos).getItm_code());
            intent.putExtra("item_image", sales_details.get(pos).getPrd_image());
            intent.putExtra("itemName", sales_details.get(pos).getItm_name());
            intent.putExtra("cusId", customer_id);
            intent.putExtra("payType", payment_type);
            intent.putExtra("higherPrice", sales_details.get(pos).getCasePrice());
            intent.putExtra("lowerPrice", sales_details.get(pos).getPiecePrice());
            intent.putExtra("fromPage", "orderDelivery");
            intent.putExtra("isApproved", sales_details.get(pos).getPriceChangeStatus());
            intent.putExtra("caseQty", sales_details.get(pos).getCaseQty());
            intent.putExtra("pieceQty", sales_details.get(pos).getPieceQty());
            intent.putExtra("higherUom", sales_details.get(pos).getSelectedHigherUom());
            intent.putExtra("lowerUom", sales_details.get(pos).getSelectedLowerUom());
            intent.putExtra("weighing_item", sales_details.get(pos).getWeighingItem());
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
        try {
            OrderDeliveryApprovalFragment batchDialogFragment = new OrderDeliveryApprovalFragment();
            Bundle bundle = new Bundle();
            bundle.putString("prdName", sales_details.get(pos).getItm_name());
            bundle.putString("prdCode", sales_details.get(pos).getItm_code());
            bundle.putString("prdId", sales_details.get(pos).getCld_itm_id());
            bundle.putInt("pos", pos);
            bundle.putString("ordHUom", RouteItemsSelUOMTableAdapter.getUomName(sales_details.get(pos).getCld_itm_id(), sales_details.get(pos).getSelectedHigherUom()));
            bundle.putString("ordLUom", RouteItemsSelUOMTableAdapter.getUomName(sales_details.get(pos).getCld_itm_id(), sales_details.get(pos).getSelectedLowerUom()));
            bundle.putString("ordHQty", sales_details.get(pos).getCsdelive());
            bundle.putString("ordLQty", sales_details.get(pos).getPcdelive());
            bundle.putString("reasonId", sales_details.get(pos).getApprovalReasonId());
            bundle.putString("HigherUpc", sales_details.get(pos).getHigherUpc());
            bundle.putString("LowerUpc", sales_details.get(pos).getLowerUpc());
            bundle.putString("totalPcs", sales_details.get(pos).getTotalpcs());
            bundle.putString("caseQty", sales_details.get(pos).getCaseQty());
            bundle.putString("pieceQty", sales_details.get(pos).getPieceQty());
            bundle.putString("weighing_item", sales_details.get(pos).getWeighingItem());

            batchDialogFragment.setArguments(bundle);
            batchDialogFragment.show(getSupportFragmentManager(), "batch");
            setButton();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public void setButton() {
        try {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            btnProceed.setVisibility(VISIBLE);
            btnSendForApproval.setVisibility(GONE);
            if (ActionTaken.equals("N")) {
                for (int i = 0; i < sales_details.size(); i++) {
                    if (sales_details.get(i).getWeighingItem().equals("Y")) {
                        double csdelive;
                        double Pcdelive;
                        double CaseQty;
                        double PieceQty;
                        if (sales_details.get(i).getCsdelive().equals("")) {
                            csdelive = 0;
                        } else {
                            csdelive = Double.parseDouble(sales_details.get(i).getCsdelive());
                        }
                        if (sales_details.get(i).getCaseQty().equals("")) {
                            CaseQty = 0;
                        } else {
                            CaseQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                        }

                        if (sales_details.get(i).getPcdelive().equals("")) {
                            Pcdelive = 0;
                        } else {
                            Pcdelive = Double.parseDouble(sales_details.get(i).getPcdelive());
                        }
                        if (sales_details.get(i).getPieceQty().equals("")) {
                            PieceQty = 0;
                        } else {
                            PieceQty = Double.parseDouble(sales_details.get(i).getPieceQty());
                        }
                        if (csdelive != CaseQty || Pcdelive != PieceQty) {
                            if (cusData.getRcs_enable_pd_approval().equals("Y") && (CaseQty>0||PieceQty>0)) {
                                btnProceed.setVisibility(GONE);
                                btnSendForApproval.setVisibility(VISIBLE);
                            }else{
                                btnProceed.setVisibility(VISIBLE);
                                btnSendForApproval.setVisibility(GONE);
                            }
                            //   isPd="Y";
                            break;
                        }
                    } else {
                        int csdelive;
                        int Pcdelive;
                        int CaseQty;
                        int PieceQty;
                        if (sales_details.get(i).getCsdelive().equals("")) {
                            csdelive = 0;
                        } else {
                            csdelive = Integer.parseInt(sales_details.get(i).getCsdelive());
                        }
                        if (sales_details.get(i).getCaseQty().equals("")) {
                            CaseQty = 0;
                        } else {
                            CaseQty = Integer.parseInt(sales_details.get(i).getCaseQty());
                        }

                        if (sales_details.get(i).getPcdelive().equals("")) {
                            Pcdelive = 0;
                        } else {
                            Pcdelive = Integer.parseInt(sales_details.get(i).getPcdelive());
                        }
                        if (sales_details.get(i).getPieceQty().equals("")) {
                            PieceQty = 0;
                        } else {
                            PieceQty = Integer.parseInt(sales_details.get(i).getPieceQty());
                        }
                        if (csdelive != CaseQty || Pcdelive != PieceQty) {
                            if (cusData.getRcs_enable_pd_approval().equals("Y") && (CaseQty>0||PieceQty>0)) {
                                btnProceed.setVisibility(GONE);
                                btnSendForApproval.setVisibility(VISIBLE);
                            }else{
                                btnProceed.setVisibility(VISIBLE);
                                btnSendForApproval.setVisibility(GONE);
                            }
                            // isPd="Y";
                            break;
//                            if (Integer.parseInt(sales_details.get(i).getTotalpcs()) > 0) {
//                                if (sales_details.get(i).getTrans_type().equals("FG")) {
//                                    btnProceed.setVisibility(View.VISIBLE);
//                                    btnSendForApproval.setVisibility(View.GONE);
//                                } else {
//                                    btnProceed.setVisibility(View.GONE);
//                                    btnSendForApproval.setVisibility(View.VISIBLE);
//                                }
//                                break;
//                            }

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

    public boolean checkPartialdelivery() {

        boolean ret=false;
        for(int i=0;i<sales_details.size();i++)
        {
            if(sales_details.get(i).getCsdelive()!=sales_details.get(i).getCaseQty() ||
                    sales_details.get(i).getPcdelive()!=sales_details.get(i).getPieceQty())
            {
                ret=true;
                break;
            }
        }
        return ret;

    }

    @Override
    public void confirm(String hQty, String lQty, int pos,String reasonId) {
        try {
            sales_details.get(pos).setCaseQty(hQty);
            sales_details.get(pos).setPieceQty(lQty);
            sales_details.get(pos).setApprovalReasonId(reasonId);
            salesItemsAdapter.notifyItemChanged(pos);


            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(sales_details.get(pos).getCld_itm_id(), sales_details.get(pos).getTrans_type());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(sales_details.get(pos).getTrans_type());
                list.setApprovalReasonId(sales_details.get(pos).getApprovalReasonId());
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setUpc(sales_details.get(pos).getUpc());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
            }
//        else if(Integer.parseInt(sales_details.get(pos).getCaseQty())>0 || Integer.parseInt(sales_details.get(pos).getPieceQty())>0) {
            else if ((!sales_details.get(pos).getWeighingItem().equalsIgnoreCase("Y") &&
                    (Integer.parseInt(sales_details.get(pos).getCaseQty()) > 0 || Integer.parseInt(sales_details.get(pos).getPieceQty()) > 0)) || (sales_details.get(pos).getWeighingItem().equalsIgnoreCase("Y")
                    && (Double.parseDouble(sales_details.get(pos).getCaseQty()) > 0
                    || Double.parseDouble(sales_details.get(pos).getPieceQty()) > 0))) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(sales_details.get(pos).getCaseQty());
                list.setL_uom_qty(sales_details.get(pos).getPieceQty());
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(sales_details.get(pos).getTrans_type());
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                list.setApprovalReasonId(sales_details.get(pos).getApprovalReasonId());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(sales_details.get(pos).getUpc());
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());

                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            }
            if (isPage.equals("orderDelivery")) {
                priceCalculation_OD();
            } else {
                priceCalculation();
            }
            setButton();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        int checked =0;
        for (int i = 0; i < sales_details.size(); i++) {
            if (sales_details.get(i).getWeighingItem().equals("Y")) {
                double csdelive;
                double Pcdelive;
                double CaseQty;
                double PieceQty;
                if (sales_details.get(i).getCsdelive().equals("")) {
                    csdelive = 0;
                } else {
                    csdelive = Double.parseDouble(sales_details.get(i).getCsdelive());
                }
                if (sales_details.get(i).getCaseQty().equals("")) {
                    CaseQty = 0;
                } else {
                    CaseQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                }

                if (sales_details.get(i).getPcdelive().equals("")) {
                    Pcdelive = 0;
                } else {
                    Pcdelive = Double.parseDouble(sales_details.get(i).getPcdelive());
                }
                if (sales_details.get(i).getPieceQty().equals("")) {
                    PieceQty = 0;
                } else {
                    PieceQty = Double.parseDouble(sales_details.get(i).getPieceQty());
                }
                if (csdelive == CaseQty && Pcdelive == PieceQty) {
                    checked+=1;
                }
                else{
                    tv_partial_delivery.setVisibility(VISIBLE);
                    break;
                }
            } else {
                int csdelive;
                int Pcdelive;
                int CaseQty;
                int PieceQty;
                if (sales_details.get(i).getCsdelive().equals("")) {
                    csdelive = 0;
                } else {
                    csdelive = Integer.parseInt(sales_details.get(i).getCsdelive());
                }
                if (sales_details.get(i).getCaseQty().equals("")) {
                    CaseQty = 0;
                } else {
                    CaseQty = Integer.parseInt(sales_details.get(i).getCaseQty());
                }

                if (sales_details.get(i).getPcdelive().equals("")) {
                    Pcdelive = 0;
                } else {
                    Pcdelive = Integer.parseInt(sales_details.get(i).getPcdelive());
                }
                if (sales_details.get(i).getPieceQty().equals("")) {
                    PieceQty = 0;
                } else {
                    PieceQty = Integer.parseInt(sales_details.get(i).getPieceQty());
                }
                if (csdelive == CaseQty && Pcdelive == PieceQty) {
                    checked+=1;
                }
                else{
                    tv_partial_delivery.setVisibility(VISIBLE);
                    break;
                }
            }

        }
        if (checked==sales_details.size()){
            tv_partial_delivery.setVisibility(GONE);
        }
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

                                PriceChangeSalesApprovalFragment newDialogFragment = new PriceChangeSalesApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("cusId", customer_id);
                                bundle1.putString("priceChangeId", res[0][2]);
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        getResources().getString(R.string.ok), "", "priceChangeApproval");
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
            }
            else if (tag == InsDeliveryNoteCancelTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsInsDeliveryNoteCancelJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Cancelled Successfully")) {
                                RecentOrderDeliveryHeaderTableAdapter.updateNotDeliveredtoDelivered(salID, "R");
                                Intent intent = new Intent(SalesDeliveryActivity.this, SelectOrderDeliveryActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                startActivity(intent);
                                finish();
                                Toast.makeText(SalesDeliveryActivity.this, "Delivery note cancelled", Toast.LENGTH_SHORT).show();

                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), res[0][1],
                                        "OK", "", "priceChangeApproval");
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsDeliveryNoteCancelPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }

            }
            else if (tag == Constants.GetProductApprovalStatusTag) {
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
//                            priceChangeApprovalID=res[0][6];

                            for (int i = 0; i < sales_details.size(); i++) {
                                if (sales_details.get(i).getCld_itm_id().equals(res[i][0])) {
                                    sales_details.get(i).setPriceChangeStatus(res[i][1]);
                                }

                            }
                            salesItemsAdapter.notifyDataSetChanged();
                            for (int i = 0; i < sales_details.size(); i++) {
                                if (!res[i][1].equals("")) {
                                    btnProceed.setVisibility(VISIBLE);
                                    rlRefresh.setVisibility(GONE);
                                    btnSendForApprovalPrice.setVisibility(GONE);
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
                                    btnProceed.setVisibility(GONE);
                                    rlRefresh.setVisibility(VISIBLE);
                                }
                            }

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
            }
            else if (tag == PartialDeliveryApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, PostReturnRequestApprovalJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("successfully")) {
                                SalesApprovalFragment newDialogFragment = new SalesApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("cusId", customer_id);
                                bundle1.putString("PDId", salID);
                                newDialogFragment.setArguments(bundle1);
                                FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                                newDialogFragment.show(transaction, "New_Dialog_Fragment");
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), res[0][1],
                                        getResources().getString(R.string.ok), "", "returnApproval");
                            }

                        } else {
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PartialDeliveryApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }


            } else if (tag == SelDelPromotionsTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromotionTableAdapter.deletePromotionData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromotionTableAdapter.deletePromotionData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromotionTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    DelPromoQualificationTag();
                }
            } else if (tag == SelDelPromoQualificationTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromoQualificationTableAdapter.deletePromoQualificationData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromoQualificationTableAdapter.deletePromoQualificationData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromoQualificationTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    DelPromoAssignmentTag();
                }
            } else if (tag == SelDelPromoAssignmentTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromoAssignmentTableAdapter.deletePromoAssignmentData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromoAssignmentTableAdapter.deletePromoAssignmentData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromoAssignmentTableAdapter.insertData(String.valueOf(resultArray));

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    DelPromoRangeTag();
                }
            } else if (tag == SelDelPromoRangeTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromoRangeTableAdapter.deletePromoRangeData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromoRangeTableAdapter.deletePromoRangeData();
                    PromoRangeTableAdapter.insertAllPromoRange(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.PromoRangeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    Intent intent = new Intent(SalesDeliveryActivity.this, PromotionReviewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("header_id", String.valueOf(header));
                    intent.putExtra("routeType", "DL");
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("headerkey", headerkey1);
                    intent.putExtra("is_order_promo", "N");
                    intent.putExtra("pKey", headerkey1);
                    intent.putExtra("Type", "DL");
                    intent.putExtra("order_Number", order_Number);
//                            startActivity(intent);
//                            finish();
                    Log.d("INTENT_DEBUG", "headerkey before intent = " + headerkey1);
                    startActivity(intent);
                    finish();
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//            if (tag == GetReturnApprovalStatusDetailTag) {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    progressBar.dismiss();
//                    //getcustomerdata();
//                    getApprovalData();
//                } else {
//
//                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalStatusDetailJson, Constants.JSON_ARRAY_RESULT);
//                    if (res.length > 0) {
//
//                        ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
//                        for (int i = 0; i < res.length; i++) {
//                            ApprovalStatusList model = new ApprovalStatusList();
//                            model.setStatus(res[i][0]);
//                            model.setRemark(res[i][1]);
//                            model.setItemId(res[i][2]);
//                            model.setDspId(returnNumber);
//                            approvalList.add(model);
//                        }
//                        //A   ReturnApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
//                        progressBar.dismiss();
//                        getApprovalData();
//
//
//                    }
//                    else {
//
//                        if (progressBar != null && progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
//                    }
//                    getApprovalData();
//
//                }
//            }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(InsDeliveryNoteCancelTag)) {
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsDeliveryNoteCancelPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
        else if (String.valueOf(tag).equals(PostPriceUpdateTag)) {
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostPriceUpdatePHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
        else if (String.valueOf(tag).equals(GetProductApprovalStatusTag)) {
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetProductApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
        else if (String.valueOf(tag).equals(PartialDeliveryApprovalTag)) {
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PartialDeliveryApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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

    @Override
    public void finishPartialDelivery(String isApproved,String pdApprovalID) {
//        try
        {
            ActionTaken = "Y";
            isPd = "Y";
            getcustomerdata(1, "normal");
            SalesTransactionHeaderTableAdapter.updatePDArrovalID(pdApprovalID);
            btnProceed.setVisibility(VISIBLE);
            btnSendForApproval.setVisibility(GONE);
            if (isApproved.equals("A"))
                initCustomerRecyclerView("approved");
            else
                initCustomerRecyclerView("rejected");
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }

//    @Override
//    public void callPopupPromotion(int pos) {
//        pomotionList.clear();
//        pomotionList.addAll(PromotionTableAdapter.GetAllPromotionsWithqualificationitemexist(customer_id,sales_details.get(pos).getCld_itm_id()));
//        if(pomotionList.size()>0) {
//            Intent intent = new Intent(this, PromotionListItemActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("prd_code", sales_details.get(pos).getItm_code());
//            intent.putExtra("prd_id", sales_details.get(pos).getCld_itm_id());
//            intent.putExtra("promotion_count", String.valueOf(pomotionList.size()));
//
//            this.startActivity(intent);
//        }
//    }

    private void getPriceChangeApprovalStatus() {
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
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,priceChangeId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", GetProductApprovalStatusTag);
        }
    }

    private void sendPriceChangeApprovalPhp() {

//        String priceChangeSeq=CustomerTableAdapter.getSingleCustomerShortName(customer_id)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
        String creditlimit = "";
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        creditlimit = cusData.getRcs_TotalCreditLimit();
        BigDecimal amount = new BigDecimal(creditlimit);
        String result_credit = amount.toPlainString();
        String priceReqNumber = RouteTableAdapter.GetPriceChangeSequence();

        priceChangeId = "PCS_"+LoginSharedPref.getRouteCode() + "_" +priceReqNumber;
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
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id,StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId(),priceChangeId,getPriceChangeApprovalJson(),"0",result_credit,LoginSharedPref.getRotCompanyCode()})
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
        String hLimit="",lLimit="";
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        list = TemporarySalesRequestTableAdapter.getNewCollectionDetails();
        for (int i = 0; i < list.size(); i++) {
            if(Double.parseDouble(list.get(i).getH_uom_qty()) > 0 || Double.parseDouble(list.get(i).getL_uom_qty())>0) {
                obj = new JSONObject();
                try {
                    hLimit = RouteItemsTableAdapter.getPrdHigherPercent(list.get(i).getCld_itm_id());
                    lLimit = RouteItemsTableAdapter.getPrdLowerPercent(list.get(i).getCld_itm_id());

                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        String changedHigherprice, changedLowerPrice = "";
                        String stdHprice = PriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                        String chngdHprice = PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
                        String stdLprice = PriceChangeTempTableAdapter.getSellingPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
                        String chngdLprice = PriceChangeTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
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


                }
                catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                }
                jsonArray1.put(obj);
            }
        }

        return String.valueOf(jsonArray1);
    }
    @Override
    public void finishPriceChange(String pch_ID) {
        try {
            isApproved = "Y";
            onResume();
            getcustomerdata(1, "normal");
            SalesTransactionHeaderTableAdapter.updatePCH_ID(pch_ID);
            btnProceed.setVisibility(VISIBLE);
            btnSendForApproval.setVisibility(GONE);
            initCustomerRecyclerView("approved");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void intentPage(int pos) {

    }

    @Override
    public void Createinvoice(int pos, String saltrxid) {

    }

@Override
public void cancelorder() {
        insertDeliveryNoteCancelPhpCall();

        }
@Override
public void convertOrderType(String paymentType,String approvalID) {
//        RecentOrderDeliveryHeaderTableAdapter.updateOrderType(salID, paymentType,customer_id);
        paymentTermsChangeApprovalID=approvalID;
        payment_type=paymentType;
        filterData();
        saveProceedData();
        }

@Override
public void selectcashType(String approvalID) {
        paymentTermsChangeApprovalID=approvalID;

        SelectCashTypeFragment menuDialog = new SelectCashTypeFragment();
        Bundle bundle1 = new Bundle();

        bundle1.putString("customer_id",customer_id);
        bundle1.putString("transaction_id",transaction_id);
        bundle1.putString("paymentTermsChangeApprovalID",paymentTermsChangeApprovalID);
        menuDialog.setArguments(bundle1);
        menuDialog.show(getSupportFragmentManager(), "MenuAlert");
        }

@Override
public void convertDelNote(String approvalID) {
        documentTypeChangeApprovalID=approvalID;

        if(deliveryNoteInvoice.equals("DNS")) {
        RecentOrderDeliveryHeaderTableAdapter.updateDelnoteInvoiceType(salID, "INV", customer_id);
        deliveryNoteInvoice="INV";
        }
        else if(deliveryNoteInvoice.equals("INV")){
        RecentOrderDeliveryHeaderTableAdapter.updateDelnoteInvoiceType(salID, "DNS", customer_id);
        deliveryNoteInvoice="DNS";
        }
        filterData();
        saveProceedData();

        }
public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
//        try
        {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    try {

                        String Huom, HuomVal, Luom, LuomVal, reasonId, calType, HQty, LQty;
                        String Index;
                        Huom = data.getStringExtra("Huom");
                        HuomVal = data.getStringExtra("HuomVal");
                        Luom = data.getStringExtra("Luom");
                        LuomVal = data.getStringExtra("LuomVal");
                        Index = data.getStringExtra("Index");
                        reasonId = data.getStringExtra("reason");
                        calType = data.getStringExtra("calType");
                        if (HuomVal.equals("")) {
                            HQty = "0";
                        } else {
                            HQty = HuomVal;
                        }

                        if (LuomVal.equals("")) {
                            LQty = "0";
                        } else {
                            LQty = LuomVal;
                        }

                        batchConfirm1(HQty, LQty, Integer.parseInt(Index), reasonId, Huom, Luom, calType);
                    } catch (Exception e) {
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                    }
                }
            } else {
                if (resultCode == RESULT_OK) {
                    try {

                        String Huom, HuomVal, Luom, LuomVal, reasonId, calType;
                        String Index;
                        Huom = data.getStringExtra("Huom");
                        HuomVal = data.getStringExtra("HuomVal");
                        Luom = data.getStringExtra("Luom");
                        LuomVal = data.getStringExtra("LuomVal");
                        Index = data.getStringExtra("Index");
                        reasonId = data.getStringExtra("reason");
                        calType = data.getStringExtra("calType");
                        batchConfirm(HuomVal, LuomVal, Integer.parseInt(Index), reasonId, Huom, Luom, calType);
                    } catch (Exception ex) {
                        StackTraceElement element = ex.getStackTrace()[0];
                        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                        String fullMessage = String.valueOf(ex) + "\n" + location;
                        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                    }
                }
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }

    public void batchConfirm1(String hQty, String lQty, int pos,String reasonId,String hUom,String lUom,String calType) {
//        try
        {

            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
            list.setH_uom_price(sales_details.get(pos).getCasePrice());
            list.setL_uom_price(sales_details.get(pos).getPiecePrice());
            list.setH_uom_qty(hQty);
            list.setL_uom_qty(lQty);
            list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
            list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
            if (!reasonId.equals("0")) {
                list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
            } else {
                list.setH_uom_id(hUom);
                list.setL_uom_id(lUom);
            }
            list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
            list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
            list.setLineTotal(sales_details.get(pos).getLineTotal());
            list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
            list.setCatID(sales_details.get(pos).getCatID());
            list.setSubCatID(sales_details.get(pos).getSubCatID());
            list.setDiscount(sales_details.get(pos).getDiscount_od());
            list.setDiscount_od(sales_details.get(pos).getDiscount_od());
            if (sales_details.get(pos).getTrans_type().equals("FG"))
                list.setTransactionType("FG");
            else
                list.setTransactionType("SL");
            list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
            list.setApprovalReasonId(reasonId);
            if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                list.setVatPercent(sales_details.get(pos).getVatPercent());
            } else {
                list.setVatPercent("0.00");
            }

            list.setUpc(sales_details.get(pos).getUpc());
            list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
            list.setTrans_type(calType);
            list.setWeighingItem(sales_details.get(pos).getWeighingItem());
            model.add(list);
            TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            priceCalculation_OD();
            setButton();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }


    public void batchConfirm(String hQty, String lQty, int pos,String reasonId,String hUom,String lUom,String calType) {
//        try
        {

            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(sales_details.get(pos).getCld_itm_id(), sales_details.get(pos).getTrans_type());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(hQty);
                list.setL_uom_qty(lQty);
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setTrans_type(calType);

                if (!reasonId.equals("0")) {
                    list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                    list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                } else {
                    list.setH_uom_id(hUom);
                    list.setL_uom_id(lUom);
                }
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setApprovalReasonId(reasonId);
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setUpc(sales_details.get(pos).getUpc());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
            } else if (RouteItemsTableAdapter.getSpec(sales_details.get(pos).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(sales_details.get(pos).getCld_itm_id()).equals("S")) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(hQty);
                list.setL_uom_qty(lQty);
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                list.setTrans_type(calType);
                if (!reasonId.equals("0")) {
                    list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                    list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                } else {
                    list.setH_uom_id(hUom);
                    list.setL_uom_id(lUom);
                }
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                list.setApprovalReasonId(reasonId);
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(sales_details.get(pos).getUpc());
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            }
//        else if((Integer.parseInt(sales_details.get(pos).getCaseQty())>0 || Integer.parseInt(sales_details.get(pos).getPieceQty())>0)){
            else if ((!sales_details.get(pos).getWeighingItem().equalsIgnoreCase("Y") &&
                    (Integer.parseInt(sales_details.get(pos).getCaseQty()) > 0 || Integer.parseInt(sales_details.get(pos).getPieceQty()) > 0)) || (sales_details.get(pos).getWeighingItem().equalsIgnoreCase("Y")
                    && (Double.parseDouble(sales_details.get(pos).getCaseQty()) > 0
                    || Double.parseDouble(sales_details.get(pos).getPieceQty()) > 0))) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(sales_details.get(pos).getCld_itm_id());
                list.setH_uom_price(sales_details.get(pos).getCasePrice());
                list.setL_uom_price(sales_details.get(pos).getPiecePrice());
                list.setH_uom_qty(hQty);
                list.setL_uom_qty(lQty);
                list.setH_uom_ord_qty(sales_details.get(pos).getCsdelive());
                list.setL_uom_ord_qty(sales_details.get(pos).getPcdelive());
                if (!reasonId.equals("0")) {
                    list.setH_uom_id(sales_details.get(pos).getSelectedHigherUom());
                    list.setL_uom_id(sales_details.get(pos).getSelectedLowerUom());
                } else {
                    list.setH_uom_id(hUom);
                    list.setL_uom_id(lUom);
                }
                list.setH_uom_upc(sales_details.get(pos).getHigherUpc());
                list.setL_uom_upc(sales_details.get(pos).getLowerUpc());
                list.setLineTotal(sales_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(sales_details.get(pos).getOdd_TotalQty());
                list.setCatID(sales_details.get(pos).getCatID());
                list.setSubCatID(sales_details.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(sales_details.get(pos).getDiscount_od());
                list.setDiscount_od(sales_details.get(pos).getDiscount_od());
                if (sales_details.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setIsVatEnabled(sales_details.get(pos).getIsVatEnabled());
                list.setTrans_type(calType);
                list.setApprovalReasonId(reasonId);
                if (sales_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(sales_details.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(sales_details.get(pos).getUpc());
                list.setIs_mus_sell_item(sales_details.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(sales_details.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            }
            if (isPage.equals("orderDelivery")) {
                priceCalculation_OD();
            } else {
                priceCalculation();
            }
            setButton();
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }


    public boolean isPromoItemQtyChanged(){
        String promoQtychanged="N";

        for(int i=0;i<sales_details.size();i++) {
            if (SalesTransactionDetailTableAdapter.isPromoItemExistsForOrder(salID,sales_details.get(i).getCld_itm_id())) {
                if (sales_details.get(i).getWeighingItem().equals("Y")) {
                    double csdelive;
                    double Pcdelive;
                    double CaseQty;
                    double PieceQty;
                    if (sales_details.get(i).getCsdelive().equals("")) {
                        csdelive = 0;
                    } else {
                        csdelive = Double.parseDouble(sales_details.get(i).getCsdelive());
                    }
                    if (sales_details.get(i).getCaseQty().equals("")) {
                        CaseQty = 0;
                    } else {
                        CaseQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                    }

                    if (sales_details.get(i).getPcdelive().equals("")) {
                        Pcdelive = 0;
                    } else {
                        Pcdelive = Double.parseDouble(sales_details.get(i).getPcdelive());
                    }
                    if (sales_details.get(i).getPieceQty().equals("")) {
                        PieceQty = 0;
                    } else {
                        PieceQty = Double.parseDouble(sales_details.get(i).getPieceQty());
                    }
                    if (csdelive != CaseQty || Pcdelive != PieceQty) {
                        promoQtychanged = "Y";
                        break;
//
                    }
                } else {
                    int csdelive = 0;
                    int Pcdelive = 0;
                    int CaseQty = 0;
                    int PieceQty = 0;

                    String csdeliveStr = sales_details.get(i).getCsdelive();
                    String caseQtyStr = sales_details.get(i).getCaseQty();
                    String pcDeliveStr = sales_details.get(i).getPcdelive();
                    String pieceQtyStr = sales_details.get(i).getPieceQty();

                    if (csdeliveStr != null && !csdeliveStr.isEmpty()) {
                        csdelive = Integer.parseInt(csdeliveStr);
                    }

                    if (caseQtyStr != null && !caseQtyStr.isEmpty()) {
                        CaseQty = Integer.parseInt(caseQtyStr);
                    }

                    if (pcDeliveStr != null && !pcDeliveStr.isEmpty()) {
                        Pcdelive = Integer.parseInt(pcDeliveStr);
                    }

                    if (pieceQtyStr != null && !pieceQtyStr.isEmpty()) {
                        PieceQty = Integer.parseInt(pieceQtyStr);
                    }

                    if (csdelive != CaseQty || Pcdelive != PieceQty) {
                        promoQtychanged = "Y";
                        break;
                    }

                }
            }

        }
        if (promoQtychanged=="Y")
            return  true;
        else
            return false;
    }
    public boolean isItemQtyChanged(){
        String promoQtychanged="N";
        sales_details.clear();
        sales_details = TemporarySalesRequestTableAdapter.getNewCollectionDetailsForChecking(salID);//customer_id, payment_type);
        for(int i=0;i<sales_details.size();i++) {
            //  if (sales_details.get(i).getIs_promotion().equals("Y")) {
            if (sales_details.get(i).getWeighingItem().equals("Y")) {
                double csdelive;
                double Pcdelive;
                double CaseQty;
                double PieceQty;
                if (sales_details.get(i).getCsdelive().equals("")) {
                    csdelive = 0;
                } else {
                    csdelive = Double.parseDouble(sales_details.get(i).getCsdelive());
                }
                if (sales_details.get(i).getCaseQty().equals("")) {
                    CaseQty = 0;
                } else {
                    CaseQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                }

                if (sales_details.get(i).getPcdelive().equals("")) {
                    Pcdelive = 0;
                } else {
                    Pcdelive = Double.parseDouble(sales_details.get(i).getPcdelive());
                }
                if (sales_details.get(i).getPieceQty().equals("")) {
                    PieceQty = 0;
                } else {
                    PieceQty = Double.parseDouble(sales_details.get(i).getPieceQty());
                }
                if (csdelive != CaseQty || Pcdelive != PieceQty) {
                    promoQtychanged = "Y";
                    break;
//
                }
            } else {
                int csdelive = 0;
                int Pcdelive = 0;
                int CaseQty = 0;
                int PieceQty = 0;

                String csdeliveStr = sales_details.get(i).getCsdelive();
                String caseQtyStr = sales_details.get(i).getCaseQty();
                String pcDeliveStr = sales_details.get(i).getPcdelive();
                String pieceQtyStr = sales_details.get(i).getPieceQty();

                if (csdeliveStr != null && !csdeliveStr.isEmpty()) {
                    csdelive = Integer.parseInt(csdeliveStr);
                }

                if (caseQtyStr != null && !caseQtyStr.isEmpty()) {
                    CaseQty = Integer.parseInt(caseQtyStr);
                }

                if (pcDeliveStr != null && !pcDeliveStr.isEmpty()) {
                    Pcdelive = Integer.parseInt(pcDeliveStr);
                }

                if (pieceQtyStr != null && !pieceQtyStr.isEmpty()) {
                    PieceQty = Integer.parseInt(pieceQtyStr);
                }

                if (csdelive != CaseQty || Pcdelive != PieceQty) {
                    promoQtychanged = "Y";
                    break;
                }

            }
        }

        if (promoQtychanged=="Y")
            return  true;
        else
            return false;
    }

    private void delPromotion() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromotionsPHP)
                        .setListener(this)
                        .setKeys(SelDelPromotionsRequestKeys)
                        .setValues(new String[]{
                                salID
                        })
                        .setTag(SelDelPromotionsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromotionsTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }



    }

    private void DelPromoQualificationTag() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromoQualificationPHP)
                        .setListener(this)
                        .setKeys(SelDelPromoQualificationRequestKeys)
                        .setValues(new String[]{
                                salID
                        })
                        .setTag(SelDelPromoQualificationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromoQualificationTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void DelPromoAssignmentTag() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromoAssignmentPHP)
                        .setListener(this)
                        .setKeys(SelDelPromoAssignmentRequestKeys)
                        .setValues(new String[]{
                                salID
                        })
                        .setTag(SelDelPromoAssignmentTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromoQualificationTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }



    }
    private void DelPromoRangeTag() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromoRangePHP)
                        .setListener(this)
                        .setKeys(SelDelPromoRangeRequestKeys)
                        .setValues(new String[]{
                                salID
                        })
                        .setTag(SelDelPromoRangeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromoQualificationTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private int safeInt(String value) {
        try {
            if (value == null || value.trim().isEmpty() || value.equalsIgnoreCase("null")) {
                return 0;
            }
            return (int) Double.parseDouble(value); // handles "2.0" also
        } catch (Exception e) {
            return 0;
        }
    }

}