package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary;


import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.CashCustomerInvoiceFragment;
import com.product.sfa.CustomerCreditLimitApprovalFragmentNew;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.PrintMIP480;

import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PDApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.coupon.ReturnEmptyBottlesSalesInvoiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.coupon.SecurityDepositInvoiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditAlertFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditListener;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerStartListener;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromotionInternetCheckFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromtionCheckFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ActivityCollector;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;

import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoicePrintingStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeSLTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnFreeDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.ReturnFreeDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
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
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalTag;

import static com.product.sfa.utils.volley.Constants.SelRestrictedPromoCheckTag;
import static com.product.sfa.utils.volley.Constants.salesInsertTag;

public class  InvoiceSummaryActivity extends AppCompact implements CustomerCreditListener,CashReceptListener,
        CashInvoiceSummaryListener, InvoiceSummaryListener, CustomAlertDialogOld.OnAlertButtonClickListeners,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, Rp4Printer.Rp4PrinterCallBack , PrintMIP480.PrintCallBack,CustomVolleyRequest.OnCustomVolleyRequestCallBack,CreditapprovalListener,CustomerStartListener,RestrictedPromotionListener,RestrictedPromotionInternetCheckListener {

    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list_temp = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFC = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFC1 = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFG = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_listFG1 = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList2 = new ArrayList<>();
    private ActivityResultLauncher<Intent> resultLauncher;
    private RecyclerView rvItems;
    int GrCount=0,BrCount=0,SlCount=0;
    ImageView ivBack, ivSearch, ivClear;
    String Prm_Value="0.00";
    TextView tvSalesValue, tvSalesDiscount, tvSalesVat, tvSalesSubTotal;
    TextView tvGrValue, tvGrDiscount, tvGrVat, tvGrSubTotal;
    TextView tvBrValue, tvBrDiscount, tvBrVat, tvBrSubToatl;
    TextView tvFocValue, tvFocDiscount, tvFocVat, tvFocSubToatl, tvTotalInvoiceAmt;
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    ImageView ivDot, ivFilter;
    Button btnProceed;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData;
    private static InvoiceSummaryActivity activity;
    View albView, albView2;
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private InvoiceSummaryAdapter invoiceSummaryAdapter;
    public ProgressBar progressBar;
    String customer_id, transaction_id, isPage, payment_type, salID;
    LanguageManager languageManager;
    CustomerDataModel cusData;
    String[] itemName = {"Storke Toffifee 400g", "Storke Toffifee 400g", "Storke Toffifee 400g", "Storke Toffifee 400g", "Storke Toffifee 400g"};
    String[] upc = {"10", "10", "10", "10", "10"};
    String[] invoiceType = {"Sales", "Sales", "B RTN", "FOC", "G RTN"};
    String[] lineTotal = {"45.00", "45.00", "45.00", "45.00", "45.00"};
    String[] casePrice = {"10.00", "10.00", "10.00", "10.00", "10.00"};
    String[] piecePrice = {"2.00", "2.00", "2.00", "2.00", "2.00"};
    String[] caseQty = {"8", "2", "1", "2", "2"};
    String[] pieceQty = {"2", "2", "2", "2", "2",};
    String[] invdate_days;
    String[] credilimit_data;
    long CreditDaysBetween=0;
    String OverrideTypeNew="";
    String cancelOverride="0";

    //    filter
    String[] name = {"Fresh Food", "Fresh Food", "Beverages", "Frozen Food", "oil & Ghee", "Readt to Eat"};

    String[] subName = {"Cheese", "Dairy,Egg & Cheese", "Bakery"};

    private FusedLocationProviderClient client;
    private LogFile logFile;
    String stvSalesSubTotal, stvGrSubTotal, stvBrSubToatl,order_Number;

    Bitmap chequeImageBitmap;


    DrawerLayout dl_filter;
    View filter_layout;
    ImageView ivFilterClose;
    RecyclerView rvFilterByCategory;
    ConstraintLayout clFooter;
    Handler handler = new Handler();
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<CategoryDataModel> cat_list = new ArrayList<>();
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private ArrayList<SubCategoryDataModel> subCat_list = new ArrayList<>();
    private FilterByCategoryAdapter filterByCategoryAdapter;
    TextView tvClearAll, tvApplyFilter;
    Double DiscNew = 0.0;
    Double DiscNewGR = 0.0;
    Double DiscNewBR = 0.0;
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_listForBBF = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Slab_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<FGValueDataModel> FGValue_list = new ArrayList<>();
    private ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItem_list = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            ReturnFreeDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            FocTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            FGValueTempTableAdapter.init(this);
            FGValueTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            PromotionDetailAssignmentTableAdapterSL.init(this);
            PromotionDetailQualificationTableAdapterSL.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            PDApprovalStatusTableAdapter.init(this);
            OrderARInvoiceImageAndPdfTableAdapter.init(this);
            SlabRangeTableAdapter.init(this);
            PromotionDetailSlabRangeSLTableAdapter.init(this);
            PromotionDetailSlabRangeTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            LocationTableAdapter.init(this);
            SalesBatchTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            TempOpenReturnBatchTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            InvoiceBatchTableAdapter.init(this);
            TempScheduledReturnBatchTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);
            ScheduledReturnDetailTableAdapter.init(this);
            FreeGoodTempBatchAdapter.init(this);
            FOCTempBatchTableAdapter.init(this);
            FreeGoodTempPromoTableAdapter.init(this);
            TempReturnListTableAdapter.init(this);
            InvoicePrintingStatusTableAdapter.init(this);
            ReturnEmptyBottleApprovalTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CouponSecurityDetailTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);
            CurrencyTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            TemporarySalesBatchTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);

            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_invoice_summary);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
//            Assign_list_temp.clear();
//            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
//            for (int i = 0; i < Assign_list_temp.size(); i++) {
//                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(i).getTotQty());
//                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(i).getItm_ID());
//                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(i).getItm_ID(), Assign_list_temp.get(i).getPrm_ID(), totalQtyInPieces, loweruomid);
//            }
//            Assign_list_temp.clear();
//            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
//            for (int i = 0; i < Assign_list_temp.size(); i++) {
//
//                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
//                //for (int a = 0; a < datatemp.size(); a++) {
//                int prmqty = Integer.parseInt(Assign_list_temp.get(i).getTotQty());
//                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(i).getItm_ID());
//                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(i).getItm_ID(), "FG", prmqty, loweruomid);
//            }
            TemporarySalesBatchTableAdapter.deleteDetail();
            getCustomerData();
            getCustomerARDataFromDB(customer_id);
            getFooterData();
            listener();
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
            setLocationListener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            IntentFilter filter = new IntentFilter("invoice");

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, filter,Context.RECEIVER_NOT_EXPORTED);

            } else {
                registerReceiver(broadcast_reciever, filter);

            }
            ActivityCollector.addActivity(this);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Unregister the receiver when not needed anymore
        unregisterReceiver(broadcast_reciever);
    }
    @Override
    public void onBackPressed() {
        try {
            FilterTableAdapter.clearAllFiltersForPage("invoice");
            // Intent intent = new Intent(InvoiceSummaryActivity.this, NewSalesJobActivity.class);
            if (isPage.equals("orderDelivery")) {
                if (PDApprovalStatusTableAdapter.IsPriceChangeApproved() > 0) {
//                    if (languageManager.getLang().equals("en")) {
                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery_change), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                    }
                } else {
                    Intent intent = new Intent(InvoiceSummaryActivity.this, SalesDeliveryActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    //if (isPage.equals("orderDelivery")) {
                    intent.putExtra("isPage", "orderDelivery");
                    intent.putExtra("salID", salID);
                    intent.putExtra("order_Number", order_Number);
                    // intent.putExtra("headIdRecent", headIdRecent);
                    //} else {
                    //    intent.putExtra("isPage", "salesNew");
                    //}
                    intent.putExtra("payment_type", payment_type);
                    startActivity(intent);
                    finish();
                }
            } else {
                Intent intent = new Intent(InvoiceSummaryActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", isPage);
                if (isPage.equals("orderDelivery")) {
                    intent.putExtra("salID", salID);
                }
                startActivity(intent);
                finish();
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    private void clearDataAR() {
        item_list_AR.clear();
    }

    private void setCategorySpinner() {
        try{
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

            categoryAdapter = new SpinnerAdapter(InvoiceSummaryActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }

    private void setsubCatSpinner() {
        try{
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

            subCatAdapter = new SpinnerAdapter(InvoiceSummaryActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }


    private void getFooterData() {
        try{
            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
            for (int i = 0; i < item_header_list.size(); i++) {

                // tvSalesValue.setText(item_header_list.get(i).getTotalSalesAmt().toString());


                //tvSalesVat.setText(item_header_list.get(i).getTotalSalesVatAmt().toString());


                Double disc = 0.0;
                Double discGR = 0.0;
                Double discBR = 0.0;
                disc = DiscNew;
                discGR = DiscNewGR;
                discBR = DiscNewBR;

                if (isPage.equals("orderDelivery")) {
                    tvSalesValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalSalesAmt()+disc));
                    //tvSalesValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalSalesAmt()));

                }
                else
                {
                    tvSalesValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalSalesAmt()));

                }
                //disc=item_header_list.get(i).getTotalSalesAmt()-
                //        item_header_list.get(i).getSubTotal();
                tvSalesDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));
                tvSalesVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalSalesVatAmt()));
                Double subSalesTotal =0.0;
                if (isPage.equals("orderDelivery")) {
                    subSalesTotal = item_header_list.get(i).getTotalSalesAmt() + item_header_list.get(i).getTotalSalesVatAmt()
                    ;
                }
                else
                {
                    subSalesTotal = item_header_list.get(i).getTotalSalesAmt() + item_header_list.get(i).getTotalSalesVatAmt() -
                            disc;
                }
                //tvSalesSubTotal.setText(subSalesTotal.toString());
                tvSalesSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subSalesTotal));
                stvSalesSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subSalesTotal));

                //tvGrValue.setText(item_header_list.get(i).getTotalGoodReturnAmt().toString());
                tvGrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalGoodReturnAmt() + discGR));
                tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discGR));
                //tvGrVat.setText(item_header_list.get(i).getTotalGoodReturnVatAmt().toString());
                tvGrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalGoodReturnVatAmt()));
                Double subGrTotal = item_header_list.get(i).getTotalGoodReturnAmt() + item_header_list.get(i).getTotalGoodReturnVatAmt();
                //tvGrSubTotal.setText(subGrTotal.toString());
                tvGrSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subGrTotal));
                stvGrSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subGrTotal));

                //tvBrValue.setText(item_header_list.get(i).getTotalBadReturnAmt().toString());
                tvBrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalBadReturnAmt() + +discBR));
                tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discBR));

                //tvBrVat.setText(item_header_list.get(i).getTotalBadReturnVatAmt().toString());
                tvBrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalBadReturnVatAmt()));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt() + item_header_list.get(i).getTotalBadReturnVatAmt();

                tvFocValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                tvFocDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                tvFocVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
                tvFocSubToatl.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

                //tvBrSubToatl.setText(subBrTotal.toString());
                tvBrSubToatl.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subBrTotal));
                stvBrSubToatl = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subBrTotal));
                Double TotalInvoice = subSalesTotal + subGrTotal + subBrTotal;
                TotalInvoice = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotalInvoice));

                //tvTotalInvoiceAmt.setText("AED "+TotalInvoice.toString());
                tvTotalInvoiceAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",TotalInvoice));
                SalesTransactionHeaderTableAdapter.updateInvoiceAmount(transaction_id, TotalInvoice);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private void getCustomerData() {
        try{
            summaryList.clear();
            DiscNew = 0.0;
            DiscNewGR = 0.0;
            DiscNewBR = 0.0;
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transaction_id);
            item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
            for (int i = 0; i < item_list.size(); i++) {
                InvoiceSummaryArrayList model = new InvoiceSummaryArrayList();
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getCld_itm_id()));
                model.setItmId(item_list.get(i).getCld_itm_id());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getCld_itm_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(item_list.get(i).getCld_itm_id()));
                }
                model.setUpc(item_list.get(i).getUpc());
                model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getCld_itm_id()));
                if(item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BR"))
                {
                    model.setInvoiceType(item_list.get(i).getTransactionType()+"-"+item_list.get(i).getRetType());
                    if (item_list.get(i).getTransactionType().equals("GR"))
                        GrCount++;
                    else if (item_list.get(i).getTransactionType().equals("BR"))
                        BrCount++;
                }
                else {
                    model.setInvoiceType(item_list.get(i).getTransactionType());
                    SlCount++;
                }

                model.setLineTotal(item_list.get(i).getLineTotal());
                Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                if(cusData.getRcs_IsVAT().equals("Y")) {
                    model.setVatperc(item_list.get(i).getVatPercent());
                }
                else
                {
                    model.setVatperc("0.00");
                }
                Double vat = tot * vatper / 100;
                model.setVat(String.format(Locale.US, "%.2f", vat));
                if (item_list.get(i).getTransactionType().equals("SL")) {
                    DiscNew = DiscNew + Double.parseDouble(item_list.get(i).getDiscount());
                }
                if (item_list.get(i).getTransactionType().equals("GR")) {
                    DiscNewGR = DiscNewGR + Double.parseDouble(item_list.get(i).getDiscount());
                }
                if (item_list.get(i).getTransactionType().equals("BR")) {
                    DiscNewBR = DiscNewBR + Double.parseDouble(item_list.get(i).getDiscount());
                }
                model.setCasePrice(item_list.get(i).getH_uom_price());
                model.setPiecePrice(item_list.get(i).getL_uom_price());
                model.setCaseQty(item_list.get(i).getH_uom_qty());
                model.setPieceQty(item_list.get(i).getL_uom_qty());
                model.setTotpcsqty(item_list.get(i).getOdd_TotalQty());
                model.setH_uom_name(item_list.get(i).getH_uom_id());
                model.setL_uom_name(item_list.get(i).getL_uom_id());
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatId(item_list.get(i).getSubCatID());
                model.setRetType(item_list.get(i).getRetType());
                model.setIsRbItem(item_list.get(i).getIsRbItem());
                model.setWeighing_item(item_list.get(i).getWeighing_item());
                summaryList.add(model);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            invoiceSummaryAdapter.notifyDataSetChanged();
            setCategorySpinner();
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }


    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            albView2 = findViewById(R.id.rl_transaction_details);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_invoice_summary);
            etSearch = findViewById(R.id.et_search_invoice_summary);
            ivClear = findViewById(R.id.iv_clear_invoice_summary);
            btnProceed = findViewById(R.id.btn_proceed_order_request_details);
            ivDot = findViewById(R.id.iv_greendot_invoice_summary);
            ivFilter = findViewById(R.id.iv_filter_invoice_summary);
            tvNoData = findViewById(R.id.tv_nodata_invoice_summary);
            rlTitle = albView.findViewById(R.id.rl_title);
            tvSalesValue = findViewById(R.id.tv_sales_value_invoice_summary);
            tvSalesDiscount = findViewById(R.id.tv_sales_discount_invoice_summary);
            tvSalesVat = findViewById(R.id.tv_sales_vat_invoice_summary);
            tvSalesSubTotal = findViewById(R.id.tv_sales_sub_total_invoice_summary);
            tvGrValue = findViewById(R.id.tv_good_return_value_invoice_summary);
            tvGrDiscount = findViewById(R.id.tv_good_return_discount_invoice_summary);
            tvGrVat = findViewById(R.id.tv_good_return_vat_invoice_summary);
            tvGrSubTotal = findViewById(R.id.tv_good_return_sub_total_invoice_summary);
            tvBrValue = findViewById(R.id.tv_bad_return_value_invoice_summary);
            tvBrDiscount = findViewById(R.id.tv_bad_return_discount_invoice_summary);
            tvBrVat = findViewById(R.id.tv_bad_return_vat_invoice_summary);
            tvBrSubToatl = findViewById(R.id.tv_bad_return_sub_total_invoice_summary);
            tvFocValue = findViewById(R.id.tv_foc_value_invoice_summary);
            tvFocDiscount = findViewById(R.id.tv_foc_discount_invoice_summary);
            tvFocVat = findViewById(R.id.tv_foc_vat_invoice_summary);
            tvFocSubToatl = findViewById(R.id.tv_foc_sub_total_invoice_summary);
            tvTotalInvoiceAmt = findViewById(R.id.tv_total_val_order_request_details);
            clFooter = findViewById(R.id.const_total);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);

            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            //        filter

            filter_layout = findViewById(R.id.go_filter);
            dl_filter = findViewById(R.id.layout_invoice_summary);
            ivFilterClose = filter_layout.findViewById(R.id.iv_close_filter);
            rvFilterByCategory = filter_layout.findViewById(R.id.rv_filter_by_category);
            tvClearAll = filter_layout.findViewById(R.id.tv_clearall_filter);
            tvApplyFilter = filter_layout.findViewById(R.id.tv_apply_filter);
            filterBySubCategoryArrayLists = new ArrayList<>();
            filterByCategoryArrayLists = new ArrayList<>();
            if (logFile == null)
                logFile = new LogFile(InvoiceSummaryActivity.this);

            new DismissKeyboard(this, findViewById(R.id.layout_invoice_summary));
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            isPage = getIntent().getStringExtra("isPage");
            order_Number = getIntent().getStringExtra("order_Number");
            if (isPage.equals("orderDelivery")) {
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
        payment_type = savedInstanceState.getString("payment_type");
        isPage = savedInstanceState.getString("isPage");
        order_Number = savedInstanceState.getString("order_Number");
        if (isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
        }

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);
        outState.putString("isPage", isPage);
        outState.putString("order_Number", order_Number);
        if (isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
        }


    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
        if (isPage.equals("orderDelivery")) {
            tvActivityTitle.setText(getText(R.string.delivery_summary));
            btnProceed.setText(getText(R.string.end_delivery));

        }
        else if(LoginSharedPref.getRouteType().equals("DL")){
            tvActivityTitle.setText(getText(R.string.return_summary));
            btnProceed.setText(getText(R.string.end_return));
        }
        else {
            tvActivityTitle.setText(getText(R.string.invoice_summary));
            btnProceed.setText(getText(R.string.end_invoice));
        }

        setFilterByCategoryAdapterLayoutManager();
        dl_filter.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
    }


    private void setFilterByCategoryAdapterLayoutManager() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        rvFilterByCategory.setLayoutManager(layoutManager);
        filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists);
        rvFilterByCategory.setAdapter(filterByCategoryAdapter);
    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_invoice_summary);
        setCustomerLayoutManager();
        invoiceSummaryAdapter = new InvoiceSummaryAdapter(this, summaryList);
        rvItems.setAdapter(invoiceSummaryAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        summaryList.clear();
        invoiceSummaryAdapter.notifyDataSetChanged();
    }

    private String createPromoDetailJson(String value,String prm_id) {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < 1; i++) {
            obj = new JSONObject();
            try {
                obj.put("Value", value);
                obj.put("prm_ID",prm_id);

            } catch (JSONException e) {
                e.printStackTrace();
            }

            jsonArray.put(obj);
            Log.d("obj", String.valueOf(obj));
        }

        return String.valueOf(jsonArray);
    }

    private void PromotionValueCheckingPHP(String cusid,String json) {
        try {

            String csh_id="0";
            csh_id=CustomerTableAdapter.getcsh_ID(cusid);
            //Prm_Value=value;//"300";//value

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelRestrictedPromoCheckPHP)
                        .setTag(SelRestrictedPromoCheckTag)
                        .setKeys(Constants.SelRestrictedPromoCheckRequestKeys)
                        .setValues(new String[]{cusid,csh_id,json})//value"751"
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                // showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.For_Restricted_Promotion_Internet_should_be_there), getResources().getString(R.string.ok), "", "Restricted_Internet");
                RestrictedPromotionInternetCheckFragment creditDialog = new RestrictedPromotionInternetCheckFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("prm_id", "0");
                bundle.putString("Pageno", String.valueOf("0"));

                creditDialog.setArguments(bundle);
                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                return;
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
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

    public Boolean isDataExists() {
        for (int i = 0; i < item_list.size(); i++) {
            if (!((item_list.get(i).getH_uom_qty().equals("0")) & (item_list.get(i).getL_uom_qty().equals("0")))) {
                return true;
            }
        }
        return false;
    }

    private void listener() {
        try{

            resultLauncher = registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    new ActivityResultCallback<ActivityResult>() {
                        @Override
                        public void onActivityResult(ActivityResult result) {
                            if (result.getResultCode() == RESULT_OK) {
                                // Activity2 says "I'm done → finish yourself"
                                finish();
                            }
                        }
                    });

            rlBack.setOnClickListener(view -> {

                if (isPage.equals("orderDelivery")) {



                    if(PDApprovalStatusTableAdapter.IsPriceChangeApproved() > 0){

//                        if (languageManager.getLang().equals("en")) {
                            showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery_change), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
//                        }
//                        else {
//                            showAlertDialog(getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.exit_while_delivery_change), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA");
//                        }

                    }


                    else
                    {
                        Intent intent = new Intent(InvoiceSummaryActivity.this, SalesDeliveryActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        //if (isPage.equals("orderDelivery")) {
                        intent.putExtra("isPage", "orderDelivery");
                        intent.putExtra("salID", salID);
                        intent.putExtra("order_Number", order_Number);
                        // intent.putExtra("headIdRecent", headIdRecent);
                        //} else {
                        //    intent.putExtra("isPage", "salesNew");
                        //}
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    }
                }
                else
                {

                    //Intent intent = new Intent(InvoiceSummaryActivity.this, NewSalesJobActivity.class);
                    Intent intent = new Intent(InvoiceSummaryActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    if (isPage.equals("orderDelivery")) {
                        intent.putExtra("salID", salID);
                    }
                    startActivity(intent);
                    finish();

                }
            });

            btnProceed.setOnClickListener(view -> {

                if (!isDataExists()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
                }
                else if(!getCalculatedBatchNew().equals("Y")){
                    BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("isPage", "summary");
                    bundle.putString("itemId", getCalculatedBatchNew());
                    bundle.putString("isIssue", "finalQtyIssue");
                    undoDialogFragment.setArguments(bundle);
                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
                }
                else {

                    ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
                    Assign_list.clear();
                    Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetailsAll();
                    JSONObject obj;
                    JSONArray jsonArray = new JSONArray();
                    for (int i = 0; i < Assign_list.size(); i++) {
//            AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
//            Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
//            Assignlist.setTotQty(Assign_list.get(i).getTotQty());
//            Assignmodel.add(Assignlist);

                        obj = new JSONObject();
                        try {
                            obj.put("Value", Assign_list.get(i).getTotQty());
                            obj.put("prm_ID",Assign_list.get(i).getPrm_ID());

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        jsonArray.put(obj);
                        Log.d("obj", String.valueOf(obj));
                    }
                    if (Assign_list.size() > 0) {
                        PromotionValueCheckingPHP(customer_id,String.valueOf(jsonArray));
                    }
                    else {


                        int isReturnApproval = ScheduledReturnTableAdapter.isPending(customer_id);
                        if (isReturnApproval <= 0) {
//                            if (languageManager.getLang().equals("en")) {
                                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
//                            } else {
//                                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "proceedA");
//                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_pending_data_in_approval), getResources().getString(R.string.ok),
                                    "", "");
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
                    invoiceSummaryAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            //        filter

            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "invoice");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

                    spinnerFilter(categoryList.get(position).getId(), "");
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<InvoiceSummaryArrayList> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            InvoiceSummaryArrayList model = summaryList.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                    list.add(model);
                }
            }
        }
        invoiceSummaryAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
            clFooter.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.GONE);
            clFooter.setVisibility(View.VISIBLE);
        }
    }

    public ArrayList<InvoiceSummaryArrayList> filter(String searchKey) {
        ArrayList<InvoiceSummaryArrayList> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            InvoiceSummaryArrayList model = summaryList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }



    private void getCustomerDataAR() {
        try{
            clearDataAR();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNo(masterList.get(i).getInvNumber());
                model.setInvAmount(masterList.get(i).getInvTotalAmt());
                model.setBalAmount(masterList.get(i).getInvBalance());
                model.setPdcamount(masterList.get(i).getPdcAmount());
                model.setAllocatedAmount("0");
                //Added on 25Mar2025 by hrishi
                model.setStatus(masterList.get(i).getStatus());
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
                //Added on 25Mar2025 by hrishi
                model.setStatus(masterListWithAllStatus.get(i).getStatus());
                model.setOid_InvoiceDueDate(masterListWithAllStatus.get(i).getOid_InvoiceDueDate());
                item_list_ARWithAllStatus.add(model);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private void getCustomerARDataFromDB(String cusID) {
        try{
            masterList.clear();
            //Modified on 25Mar2025 by hrishi

            if("Y".equals(cusData.getRcs_EnableRdcInvcountHCAR())) {
                //masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
                masterList = ARCollectionTableMasterAdapter.getARMasterDataNew(cusID);
            }
            else {
                masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
            }
            masterListWithAllStatus.clear();
            masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(cusID);
            getCustomerDataAR();
            if (masterList.isEmpty()) {
                //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }



    @TargetApi(Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays) {

        boolean exceeded = false;
        //String sDate1="31/12/1998";
        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy");
        //Date date1=formatter1.parse(sDate1);

        if (item_list_AR.size() > 0) {
            try{
                Date dt;
                String invdate;
                for (int i = 0; i < item_list_AR.size(); i++) {
                    //invdate = item_list_AR.get(i).getDate();
                    if(cusData.getCsh_DueDateSettings().equals("INV")) {
                        invdate = item_list_AR.get(i).getDate();
                    }
                    else
                    {
                        if(item_list_AR.get(i).getOid_InvoiceDueDate().equals(""))
                        {
                            invdate = item_list_AR.get(i).getDate();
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
                                invdate = formattedDate;
                            } catch (ParseException e) {
                                e.printStackTrace();
                                invdate = item_list_AR.get(i).getDate();
                            }

                        }
                    }
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy", Locale.US);
                    LocalDate InvDate = LocalDate.parse(invdate, formatter);

                    Date c = Calendar.getInstance().getTime();
                    SimpleDateFormat df = new SimpleDateFormat("dd MMM yy", Locale.US);
                    String curdate = df.format(c);
                    LocalDate DateNow = LocalDate.parse(curdate, formatter);
                    Period period = Period.between(InvDate, DateNow);
                    //int diff = period.getDays();
                    // Calculate the total number of days between the two dates
                    long diff = ChronoUnit.DAYS.between(InvDate, DateNow);
                    //Modified on 25Mar2025 by hrishi
                    //if(Double.parseDouble(item_list_AR.get(i).getBalAmount())>0) {
                    if(Double.parseDouble(item_list_AR.get(i).getBalAmount())>0 && item_list_AR.get(i).getStatus().equals("0")) {
                        if (credilitlimitdays < diff) {
                            exceeded = true;
                        }
                    }
                    String s = "";


                }
            }
            catch (Exception e){
                showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
            }
            //String strTotal = String.format("%.2f", total);
            return exceeded;
        } else {
            return exceeded;
        }

    }
//    @RequiresApi(api = Build.VERSION_CODES.O)
//    private boolean CheckDueDays(long credilitlimitdays) {
//        Log.d("hiiiiinfn","fnnnnn");
//
//        boolean exceeded = false;
//        //String sDate1="31/12/1998";
//        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy");
//        //Date date1=formatter1.parse(sDate1);
//        if (item_list_AR.size() > 0) {
//            Date dt;
//            String invdate,invid;
//            for (int i = 0; i < item_list_AR.size(); i++) {
//                invdate = item_list_AR.get(i).getDate();
//                invid = item_list_AR.get(i).getInvoiceID();
//                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy", Locale.US);
//                LocalDate InvDate = LocalDate.parse(invdate, formatter);
//
//                Date c = Calendar.getInstance().getTime();
//                SimpleDateFormat df = new SimpleDateFormat("dd MMM yy", Locale.US);
//                String curdate = df.format(c);
//                LocalDate DateNow = LocalDate.parse(curdate, formatter);
//                Period period = Period.between(InvDate, DateNow);
//                int diff = period.getDays();
//                if(i==0) {
//                    long gracefirst =diff;
//                }
//
//                Log.d("hiiii123dif", String.valueOf(diff));
//                if (credilitlimitdays < diff) {
//                    exceeded = true;
//                    invdate_days = getDaysDifference(invdate,invid);
//                    Log.d("figggggg", "Invoice Date: " + invdate + ", Days Difference: " + diff);
//                    return exceeded;
//                }
//            }
//        }
//            return exceeded;
//    }

    private double getTotalBalance() {

        if (item_list_AR.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                //Added on 25Mar2025 by hrishi
                if(item_list_AR.get(i).getStatus().equals("0")) {
                    total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
                }
            }
            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }

    }
    private boolean getTotalInvoiceCount() {
        if (item_list_AR.size() > 0) {
            int count = 0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                if(Double.parseDouble(item_list_AR.get(i).getBalAmount())>0){
                    count=count+1;
                }
                else {
                    if( Double.parseDouble(item_list_AR.get(i).getPdcamount())>0 && item_list_AR.get(i).getStatus().equals("1")){
                        count=count+1;
                    }
                    else
                    {
                        if(Double.parseDouble(item_list_AR.get(i).getPdcamount())>0 && item_list_AR.get(i).getStatus().equals("0"))
                        {
                            count=count+1;
                        }
                    }
                }



            }
            if(Integer.parseInt(CustomerTableAdapter.getInvoiceCount(customer_id))>count){
                return true;
            }
            else {
                return false;
            }
        } else {
            if(Integer.parseInt(CustomerTableAdapter.getInvoiceCount(customer_id))>0) {
                return true;
            }
            else {
                return false;
            }
        }
    }


    private double getTotalBalancePdc() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + Double.parseDouble(item_list_AR.get(i).getPdcamount()) + total;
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {
            SalesTransactionHeaderTableAdapter.updateMSA_ID("");
            SalesTransactionHeaderTableAdapter.updateResGrReturnApprovalId("");
            SalesTransactionHeaderTableAdapter.updateResReturnBrApprovalId("");
            if (isPage.equals("orderDelivery")) {

                int data=PDApprovalStatusTableAdapter.IsPriceChangeApproved();
                if(data==0) {
                    Intent intent = new Intent(InvoiceSummaryActivity.this, SalesActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    //if (isPage.equals("orderDelivery")) {
                    intent.putExtra("isPage", "orderDelivery");
                    intent.putExtra("salID", salID);
                    // intent.putExtra("headIdRecent", headIdRecent);
                    //} else {
                    //    intent.putExtra("isPage", "salesNew");
                    //}
                    intent.putExtra("payment_type", payment_type);
                    startActivity(intent);
                    finish();
                }
                else
                {
                    finish();
                }
            }
            else {
                //Intent intent = new Intent(InvoiceSummaryActivity.this, NewSalesJobActivity.class);
                Intent intent = new Intent(InvoiceSummaryActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", isPage);
                if (isPage.equals("orderDelivery")) {
                    intent.putExtra("salID", salID);
                }
                startActivity(intent);
                finish();
            }
        }
        else if (String.valueOf(tag).equals("proceed")) {
            if(isRbItem()){
                getRtnBottleHeaderData();
            }
            else {
                ProceedToNextProcess();
            }

        }
        else if (String.valueOf(tag).equals("share")) {
            String[] sup = (String[]) supplementaryValues;
            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(InvoiceSummaryActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", sup[0]);
                intent.putExtra("custid", sup[1]);
                intent.putExtra("pageFlag", "invoice");
                startActivity(intent);
                finish();
            }
            else {
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
                    String dupl_status = InvoiceHeaderTableAdapter.getDuplicateStatus(sup[0]);
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();
                        PrintMIP480 print = new PrintMIP480(InvoiceSummaryActivity.this, sup[0], sup[1], InvoiceSummaryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                        print.printData();

                    }
                    else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();
                        PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(InvoiceSummaryActivity.this, sup[0], sup[1], InvoiceSummaryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                        print.printData();

                    }
                    else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4Printer printer = new Rp4Printer(InvoiceSummaryActivity.this, path, macAdd, "inv", sup[0], sup[1], dupl_status);
                        printer.print();

                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added), getResources().getString(R.string.ok),
                            "", "norpprinter");

                }
            }


        }
        else if (String.valueOf(tag).equals("shareA")) {
            Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
            finish();

        }
        else if (String.valueOf(tag).equals("print")) {
            finish();
        }
        else if (String.valueOf(tag).equals("norpprinter")) {
            finish();
        }
        else if(String.valueOf(tag).equals("securityDepoHeader")){
            getRtnBottleHeaderData();
        }
        else if(String.valueOf(tag).equals("securityDepoDetail")){
            getRtnBottleDetailData();
        }
        else if(String.valueOf(tag).equals("salesInsert")){
            uploadSalesData();
        }


    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {

        } else if (String.valueOf(tag).equals("proceedA")) {
            if(isRbItem()){
                getRtnBottleHeaderData();
            }
            else {
                ProceedToNextProcess();
            }
        }
        else if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        } else if (String.valueOf(tag).equals("shareA")) {
            String[] sup = (String[]) supplementaryValues;
            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(InvoiceSummaryActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", sup[0]);
                intent.putExtra("custid", sup[1]);
                intent.putExtra("pageFlag", "invoice");
                startActivity(intent);
                finish();
            }
            else{
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
                    String dupl_status = InvoiceHeaderTableAdapter.getDuplicateStatus(sup[0]);
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();
                        Print print = new Print(InvoiceSummaryActivity.this, sup[0], sup[1], InvoiceSummaryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport");
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4Printer printer = new Rp4Printer(InvoiceSummaryActivity.this, path, macAdd, "inv", sup[0], sup[1], dupl_status);
                        printer.print();

                    }
                }
                else
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added), getResources().getString(R.string.ok),
                            "", "norpprinter");
                }
            }

        }
//        else if (String.valueOf(tag).equals("securityDepoHeaderA")) {
//            getRtnBottleHeaderData();
//        }
//        else if(String.valueOf(tag).equals("securityDepoDetailA")){
//            getRtnBottleDetailData();
//        }
        else if(String.valueOf(tag).equals("salesInsertA")){
            uploadSalesData();
        }

    }

    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void SaveData(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype) {
        checkLocationPermission();
        setLocationListener();
        boolean shouldUpload = false;
        boolean shouldFinish = false;
        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
        dbOuter.beginTransaction();

        try {



            LocationDBModel geoData = LocationTableAdapter.getLocationData(dbOuter, LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customer_id);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setRemarks(Comment);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            //chmodel.setKey(key);
            //chmodel.setPass(pass);
            //chmodel.setOverridetype(overridetype);
            //chmodel.setTotalAmoutPaid(Double.parseDouble(amount));
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            img = null;
            String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
            chmodel.setSignature(encoded);
            if (imgReceipt == null) {
                chmodel.setImgCashReceipt(null);
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt = streamReceipt.toByteArray();
                imgReceipt = null;
                String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                chmodel.setImgCashReceipt(encodedReceipt);
            }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            Double invamt1 = 0.0;
            String salnumber = "";
            String paytypenew = "";
            String Overridetypenew = "";

            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(dbOuter, transaction_id);
            for (int i = 0; i < item_header_list.size(); i++) {

                chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                salnumber = item_header_list.get(i).getSaleNumber();
                Overridetypenew = SalesTransactionHeaderTableAdapter.getOverridetype(dbOuter, salnumber);
                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytypenew = item_header_list.get(i).getPayment_type();
                chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                Double subSalesTotal = item_header_list.get(i).getTotalSalesAmt();
                Double subSalesTotalWithDisc = item_header_list.get(i).getSubTotal();
                Double SalesVatTotal = item_header_list.get(i).getTotalSalesVatAmt();

                chmodel.setTotalGoodReturnAmt(item_header_list.get(i).getTotalGoodReturnAmt());
                chmodel.setTotalGoodReturnVatAmt(item_header_list.get(i).getTotalGoodReturnVatAmt());
                Double subGrTotal = item_header_list.get(i).getTotalGoodReturnAmt();
                Double GrVatTotal = item_header_list.get(i).getTotalGoodReturnVatAmt();

                chmodel.setTotalBadReturnAmt(item_header_list.get(i).getTotalBadReturnAmt());
                chmodel.setTotalBadReturnVatAmt(item_header_list.get(i).getTotalBadReturnVatAmt());
                chmodel.setTotalPaidAmt(Double.parseDouble(amount));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
                Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

                Double SubTotal = subSalesTotalWithDisc + subGrTotal + subBrTotal;
                SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", SubTotal));

                Double vat = SalesVatTotal + GrVatTotal + BrVatTotal;
                vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));

                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
                invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                chmodel.setVat(vat);
                chmodel.setSubTotal(SubTotal);
                chmodel.setOrd_ID(item_header_list.get(i).getOrd_ID());
                OrderID = Integer.parseInt(item_header_list.get(i).getOrd_ID());

                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
//            chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setOverridetype(Overridetypenew);
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
                chmodel.setMust_sell_transId(item_header_list.get(i).getMust_sell_transId());
                chmodel.setRetType(item_header_list.get(i).getRetType());
                chmodel.setInvType(item_header_list.get(i).getInvType());
                chmodel.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
                chmodel.setGr_Res_Returnapproval_headerid(item_header_list.get(i).getGr_Res_Returnapproval_headerid());
                chmodel.setBr_Res_Returnapproval_headerid(item_header_list.get(i).getBr_Res_Returnapproval_headerid());
                chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
                chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
                chmodel.setOoa_ID(item_header_list.get(i).getOoa_ID());
                chmodel.setGROp_SC_ReturnApprovalHeaderId(item_header_list.get(i).getGROp_SC_ReturnApprovalHeaderId());
                chmodel.setBROp_Sc_ReturnApprovalHeaderId(item_header_list.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                chmodel.setGRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getGRPriceChangeReturnApprovalHeaderId());
                chmodel.setBRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getBRPriceChangeReturnApprovalHeaderId());

                chmodel.setDocumentTypeChangeApprovalID(item_header_list.get(i).getDocumentTypeChangeApprovalID());
                chmodel.setPaymentTermsChangeApprovalID(item_header_list.get(i).getPaymentTermsChangeApprovalID());
//                chmodel.setPriceChangeApprovalID(item_header_list.get(i).getPriceChangeApprovalID());
                chmodel.setPdApprovalID(item_header_list.get(i).getPdApprovalID());

            }
            cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customer_id);
            if (cusData.getFGSeperate().equals("Y")) {
                chmodel.setFgseperate("Y");
            } else {
                chmodel.setFgseperate("N");
            }

            pKey = InvoiceHeaderTableAdapter.insertInvoiceHeader(dbOuter, chmodel);
            if (pKey <= 0) {
                throw new Exception("Failed to insert Invoice Header");
            }
//        RouteTableAdapter.UpdateInvSequence();
            //if (salnumber.contains("INV"))
            if (salnumber.contains(LoginSharedPref.getRotInvoicePrefix()))
                RouteTableAdapter.UpdateInvSequence(dbOuter);
            else {
                RouteTableAdapter.UpdateRetInvSequence(dbOuter);
            }
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
            logFile.generateValueLog("inv seq updated");
            cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customer_id);
            if (cusData.getIsaltinvreq().equals("Y")) {
                RouteTableAdapter.UpdateAltInvSequence(dbOuter);
                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("AlternateInvoice sequence number updation creation    Time: " + date1);
                logFile.generateValueLog("alt inv seq updated");
            }
            Double TotDiscount = 0.0;
            if (pKey > 0) {
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(dbOuter, transaction_id);
                item_list.clear();
                item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getH_uom_price());
                    list.setTransactionType(item_list.get(i).getTransactionType());
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setElgretcaseQty(item_list.get(i).getElgretcaseQty());
                    list.setElgretpieceQty(item_list.get(i).getElgretpieceQty());
                    list.setLineTotal(item_list.get(i).getLineTotal());
                    list.setPrd_SecurityDepositAmount(item_list.get(i).getPrd_SecurityDepositAmount());
                    Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                    Double discamt = 0.00;
                    discamt = Double.parseDouble(item_list.get(i).getDiscount());
                    tot = tot - discamt;
                    tot = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", tot));

                    Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                    Double vat = tot * vatper / 100;
                    list.setVat_amt(String.format(Locale.US, "%.2f", vat));

                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    //list.setUpc(item_list.get(i).getUpc());
                    list.setSal_id(item_list.get(i).getSal_id());
                    list.setSpa_prm_id(item_list.get(i).getSpa_prm_id());
                    list.setRsn_id(item_list.get(i).getRsn_id());
                    list.setRet_Invoice_No(item_list.get(i).getRet_Invoice_No());
                    list.setDiscount(item_list.get(i).getDiscount());
                    //list.setVat_amt(item_list.get(i).getVat_amt());
                    list.setRetType(item_list.get(i).getRetType());

//                ByteArrayOutputStream stream= new ByteArrayOutputStream();
//                chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArrayImg = stream.toByteArray();
//                            chequeImageBitmap = null;
//                            String encodedImg = Base64.encodeToString(byteArrayImg, Base64.DEFAULT);
//                String imgBase64 = Base64.encodeToString(item_list.get(0).getItem_img(), Base64.DEFAULT);
//                byte[] byteArrayImg = base64ToByteArray(imgBase64);//imageData
//                list.setItem_img(byteArrayImg);

                    list.setItem_img(item_list.get(i).getItem_img());

//                list.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getCld_itm_id()));
//                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
//                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
//                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getL_uom_id(), customer_id, payment_type));
//                list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customer_id, payment_type));
                    list.setSpec(item_list.get(i).getSpec());
                    list.setStdCasePiece(item_list.get(i).getStdCasePiece());
                    list.setStdPiecePrice(item_list.get(i).getStdPiecePrice());
                    list.setSellingCasePrice(item_list.get(i).getSellingCasePrice());
                    list.setSellingPiecePrice(item_list.get(i).getSellingPiecePrice());
                    list.sethUomreturnPrice(item_list.get(i).gethUomreturnPrice());
                    list.setlUomreturnPrice(item_list.get(i).getlUomreturnPrice());

                    TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                    TotDiscount = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotDiscount));

                    model.add(list);
                }
                InvoiceDetailTableAdapter.insertAllSalesDetails(dbOuter, model);
                InvoiceHeaderTableAdapter.updateTotDsicount(dbOuter, pKey, TotDiscount);

                ArrayList<BatchArrayList> modelBatch = SalesBatchTableAdapter.getAllBatchDataForInvoice(dbOuter);
                if (modelBatch.size() > 0) {
                    for (int i = 0; i < modelBatch.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatch.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatch.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatch.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatch.get(i).getDspSerialId());
                        data.setSysQty(modelBatch.get(i).getSysQty());
                        data.setLiQty(modelBatch.get(i).getLiQty());
                        data.setItemId(modelBatch.get(i).getItemId());
                        data.setRetType(modelBatch.get(i).getTransType());
                        // data.setRetType("SL");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_list.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_list);

                }
                SalesBatchTableAdapter.deleteBatchTable(dbOuter);

                //batch change
                ArrayList<BatchArrayList> modelBatchFG = FreeGoodTempBatchAdapter.getAllBatchDataForInvoice(dbOuter);

                if (modelBatchFG.size() > 0) {
                    for (int i = 0; i < modelBatchFG.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatchFG.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatchFG.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatchFG.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatchFG.get(i).getDspSerialId());
                        data.setSysQty(modelBatchFG.get(i).getSysQty());
                        data.setLiQty(modelBatchFG.get(i).getLiQty());
                        data.setItemId(modelBatchFG.get(i).getItemId());
                        data.setRetType("FG");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_listFG.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_listFG);
                }

                FreeGoodTempBatchAdapter.deleteBatchTable(dbOuter);
                FreeGoodTempPromoTableAdapter.deleteBatchTable(dbOuter);
                /////////////////////////////
                //QualificationDetails start
                ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
                Qual_list.clear();
                Qual_list = QualificationQtyTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Qual_list.size(); i++) {
                    QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                    Quallist.setCld_clr_id(String.valueOf(pKey));
                    Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                    Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                    Quallist.setTotQty(Qual_list.get(i).getTotQty());
                    Quallist.setCsQty(Qual_list.get(i).getCsQty());
                    Quallist.setPcQty(Qual_list.get(i).getPcQty());
                    Quallist.setSelectedHigherUom(Qual_list.get(i).getSelectedHigherUom());
                    Quallist.setSelectedLowerUom(Qual_list.get(i).getSelectedLowerUom());
                    Qualmodel.add(Quallist);
                }
                if (Qual_list.size() > 0) {
                    PromotionDetailQualificationTableAdapterSL.insertAllQualificationItems(dbOuter, Qualmodel);

                }
                ArrayList<QualificationQtyDataModel> Qualmodelslab = new ArrayList<>();
                Slab_list.clear();
                Slab_list = SlabRangeTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Slab_list.size(); i++) {
                    QualificationQtyDataModel Quallistslab = new QualificationQtyDataModel();
                    Quallistslab.setCld_clr_id(String.valueOf(pKey));
                    Quallistslab.setPrm_ID(Slab_list.get(i).getPrm_ID());
                    Quallistslab.setMin_range(Slab_list.get(i).getMin_range());
                    Quallistslab.setMax_range(Slab_list.get(i).getMax_range());
                    Qualmodelslab.add(Quallistslab);
                }
                if (Slab_list.size() > 0) {
                    PromotionDetailSlabRangeSLTableAdapter.insertAllQualificationItems(dbOuter, Qualmodelslab);
                }
                //QualificationDetails end

                //AssignmentDetails FG start
                ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < Assign_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                    Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                    Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                    Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                    Assignlist.setHuomid(Assign_list.get(i).getHuomid());
                    Assignlist.setLuomid(Assign_list.get(i).getLuomid());
                    Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                    Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                    Assignmodel.add(Assignlist);
                }
                if (Assign_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, Assignmodel);
                }
                //AssignmentDetails FG End

                //AssignmentDetails Lineitem start
                ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < LineItem_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                    Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                    Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                    Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                    Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                    Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                    lineitemmodel.add(Assignlist);
                }
                if (LineItem_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, lineitemmodel);
                }
                //AssignmentDetails Lineitem End


                //FGValue
                ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
                FGValue_list.clear();
                FGValue_list = FGValueTempTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < FGValue_list.size(); i++) {
                    FGValueDataModel FgValuelist = new FGValueDataModel();
                    FgValuelist.setSal_ID(String.valueOf(pKey));
                    FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                    FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                    FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                    FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                    FGValuemodel.add(FgValuelist);
                }
                if (FGValue_list.size() > 0) {
                    FGValueTableAdapter.insertLineItemDisc(dbOuter, FGValuemodel);
                }
                FGValueTempTableAdapter.deletePromoRangeData(dbOuter);

                ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItemmodel = new ArrayList<>();
                item_listForBBF.clear();
                item_listForBBF = SalesTransactionDetailTableAdapter.getAllSalesDetailsForBuyBackFree(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_listForBBF.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    ReturnFreeDetailsDataModel list = new ReturnFreeDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setItm_ID(item_listForBBF.get(i).getCld_itm_id());
                    list.setH_uom_qty(item_listForBBF.get(i).getH_uom_qty());
                    list.setL_uom_qty(item_listForBBF.get(i).getL_uom_qty());
                    list.setH_uom_id(item_listForBBF.get(i).getH_uom_id());
                    list.setL_uom_id(item_listForBBF.get(i).getL_uom_id());
                    list.setTotQty(item_listForBBF.get(i).getOdd_TotalQty());
                    list.setSal_ID(item_listForBBF.get(i).getSal_id());
                    list.setPrm_ID(item_listForBBF.get(i).getSpa_prm_id());
                    SalesPromoAssignItemsTableAdapter.updateUsedFreeQty(dbOuter, Integer.parseInt(item_listForBBF.get(i).getCld_itm_id()), item_listForBBF.get(i).getSal_id(), item_listForBBF.get(i).getSpa_prm_id(), Integer.parseInt(item_listForBBF.get(i).getOdd_TotalQty()));
                    ReturnFreeItemmodel.add(list);
                }
                if (item_listForBBF.size() > 0) {
                    ReturnFreeDetailsTableAdapter.insertAllReturnFreeItems(dbOuter, ReturnFreeItemmodel);
                }
                /////////////////////////////
                for (int i = 0; i < item_list.size(); i++) {
                    int qty = 0;
                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                        qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                        if (item_list.get(i).getTransactionType().equals("FC")) {
                            FocTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(), customer_id, item_list.get(i).getWeighing_item());
                        }
                    } else {
                        qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                        qty = -qty;
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                            int caseqty = Integer.parseInt(item_list.get(i).getElgretcaseQty()) - Integer.parseInt(item_list.get(i).getH_uom_qty());
                            int pieceqty = Integer.parseInt(item_list.get(i).getElgretpieceQty()) - Integer.parseInt(item_list.get(i).getL_uom_qty());
                            ReturnItemsTableAdapter.updateQty(dbOuter, String.valueOf(caseqty), String.valueOf(pieceqty), item_list.get(i).getCld_itm_id(),
                                    item_list.get(i).getRet_Invoice_No());
                        }
                    }
                    if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                        int ItmCodebad = BadStockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<BadStockDataModel> Smodelbad = new ArrayList<>();
                        if (ItmCodebad == 0) {
                            BadStockDataModel list = new BadStockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodelbad.add(list);
                            BadStockTableAdapter.insertAllBadStockDetails(dbOuter, Smodelbad);

                        }
                    } else {
                        int ItmCode = StockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<StockDataModel> Smodel = new ArrayList<>();
                        if (ItmCode == 0) {
                            StockDataModel list = new StockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodel.add(list);
                            StockTableAdapter.insertAllStockDetails(dbOuter, Smodel);
                        }
                    }


                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                        StockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(), item_list.get(i).getWeighing_item());
                        //batch change
                        if (RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("S")) {
                            if (item_list.get(i).getTransactionType().equals("SL")) {
                                batchList.clear();
                                batchList = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "SL");
                                for (int k = 0; k < batchList.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batchList.get(k).getItemId(), batchList.get(k).getBatch_Code(), batchList.get(k).getLiQty(), batchList.get(k).getDspSerialId(), item_list.get(i).getWeighing_item());
                                }
                            } else if (item_list.get(i).getTransactionType().equals("FG")) {
                                batch_listFG1.clear();
                                batch_listFG1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FG");
                                for (int k = 0; k < batch_listFG1.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_listFG1.get(k).getItemId(), batch_listFG1.get(k).getBatch_Code(), batch_listFG1.get(k).getLiQty(), batch_listFG1.get(k).getDspSerialId(), item_list.get(i).getWeighing_item());
                                }
                            } else if (item_list.get(i).getTransactionType().equals("FC")) {
                                batch_list.clear();
                                batch_list = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FC");
                                for (int k = 0; k < batch_list.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_list.get(k).getItemId(), batch_list.get(k).getBatch_Code(), batch_list.get(k).getLiQty(), batch_list.get(k).getDspSerialId(), item_list.get(i).getWeighing_item());
                                }
                            }

                        }
                        //
                    } else {
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                            BadStockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());
                        } else {
                            StockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());
                        }
                    }
                }

                if (cusData.getRcs_CusType().equals("CR") || (cusData.getRcs_CusType().equals("TC") && invamt1 != Double.parseDouble(amount))) {

                    if (invamt1 != 0.0 && paytypenew.equals("CR")) {
                        ArCollectionMasterModel armodel = new ArCollectionMasterModel();
                        Double Bal = invamt1 - Double.parseDouble(amount);
                        Double allocated = 0.0;
                        armodel.setCusID(customer_id);
                        armodel.setInvBalance(String.valueOf(Bal));
                        armodel.setInvTotalAmt(String.valueOf(invamt1));
                        armodel.setPdcAmount("0.00");
                        armodel.setInvNumber(salnumber);
                        armodel.setInvId(transaction_id + pKey);
                        armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_3));
                        ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(dbOuter, armodel);
                    }
                }

                if (OrderID > 0) {
                    Double Orderamount = 0.0;
                    Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter, customer_id, String.valueOf(OrderID)));
                    //Orderamount = invamt1;
                    if (Orderamount > 0) {
                        CusOrderAmtTableAdapter.updateOrderAmount(dbOuter, customer_id, -Orderamount);
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter, String.valueOf(OrderID), "Y");
                    String Deliverystatus = "";
                    if (getOrderDeliveryQtychange(dbOuter, String.valueOf(OrderID))) {

                        Deliverystatus = "PD";
                    } else {
                        Deliverystatus = "FD";
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateNotDeliveredtoDelivered(dbOuter, String.valueOf(OrderID), Deliverystatus);
                }

                ScheduledReturnTableAdapter.updateStatusForTransaction(dbOuter, customer_id);
                SalesTransactionHeaderTableAdapter.deletetrxnhdr(dbOuter);
                SalesTransactionDetailTableAdapter.deletetrxndetail(dbOuter);
//            Toast.makeText(this, "Invoice added successfully", Toast.LENGTH_SHORT).show();
//            Intent intent = new Intent("endSummary");
//            sendBroadcast(intent);
//            finish();
                // AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);
                // LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);
                QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);
                cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customer_id);
                String msg = "";
                if (cusData.getRcs_CusType().equals("CS")) {
                    if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                    } else {
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                    }

                } else {
                    if (cusData.getRcs_CusType().equals("CR")) {

                        if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                        } else {
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                        }
                    } else {
                        if (invamt1 == Double.parseDouble(amount)) {
                            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            } else {
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                            }
                        } else {
                            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            } else {
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                            }

                        }
                    }
                }

                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetails(dbOuter);
                AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);


                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getRestrictedPromotiondetails(dbOuter);
                LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);

                if (Assign_list.size() > 0 || LineItem_list.size() > 0) {
                    shouldUpload = true;
                } else {
                    shouldFinish = true;
                }
            }

            dbOuter.setTransactionSuccessful();
        }
        catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("InvoiceConfirmation", "Transaction failed", e);
        } finally
        {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }
        if (shouldUpload) {
            uploadSalesData();
        } else if (shouldFinish) {
            Intent intent = new Intent("endSummary");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }


    public void SaveDataWithoutConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt,Bitmap imgReceipt2, String key, String pass, String overridetype) {

        checkLocationPermission();
        setLocationListener();
        boolean shouldUpload = false;
        boolean shouldFinish = false;
        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
        dbOuter.beginTransaction();

        try {

            LocationDBModel geoData = LocationTableAdapter.getLocationData(dbOuter, LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customer_id);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setRemarks(Comment);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            //chmodel.setKey(key);
            //chmodel.setPass(pass);
            //chmodel.setOverridetype(overridetype);
            //chmodel.setTotalAmoutPaid(Double.parseDouble(amount));

            //ByteArrayOutputStream stream = new ByteArrayOutputStream();
            //img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            //byte[] byteArray = stream.toByteArray();
            //img = null;
            //String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
            //chmodel.setSignature(encoded);
            chmodel.setSignature(null);
            if (imgReceipt == null) {
                chmodel.setImgCashReceipt(null);
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt = streamReceipt.toByteArray();
                imgReceipt = null;
                String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                chmodel.setImgCashReceipt(encodedReceipt);
            }
            if (imgReceipt2 == null) {
                chmodel.setImgCashReceipt2(null);
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt2.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt2 = streamReceipt.toByteArray();
                imgReceipt2 = null;
                String encodedReceipt2 = Base64.encodeToString(byteArrayReceipt2, Base64.DEFAULT);
                chmodel.setImgCashReceipt2(encodedReceipt2);
            }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            Double invamt1 = 0.0;
            String salnumber = "";
            String paytypenew = "";
            String Overridetypenew="";
            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(dbOuter, transaction_id);

            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                salnumber = item_header_list.get(i).getSaleNumber();
                Overridetypenew=SalesTransactionHeaderTableAdapter.getOverridetype(dbOuter, salnumber);

                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytypenew=item_header_list.get(i).getPayment_type();
                chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                Double subSalesTotal = item_header_list.get(i).getTotalSalesAmt();
                Double subSalesTotalWithDisc = item_header_list.get(i).getSubTotal();
                Double SalesVatTotal = item_header_list.get(i).getTotalSalesVatAmt();

                chmodel.setTotalGoodReturnAmt(item_header_list.get(i).getTotalGoodReturnAmt());
                chmodel.setTotalGoodReturnVatAmt(item_header_list.get(i).getTotalGoodReturnVatAmt());
                Double subGrTotal = item_header_list.get(i).getTotalGoodReturnAmt();
                Double GrVatTotal = item_header_list.get(i).getTotalGoodReturnVatAmt();

                chmodel.setTotalBadReturnAmt(item_header_list.get(i).getTotalBadReturnAmt());
                chmodel.setTotalBadReturnVatAmt(item_header_list.get(i).getTotalBadReturnVatAmt());
                chmodel.setTotalPaidAmt(Double.parseDouble(amount));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
                Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

                Double SubTotal = subSalesTotalWithDisc + subGrTotal + subBrTotal;
                SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", SubTotal));

                Double vat = SalesVatTotal + GrVatTotal + BrVatTotal;
                vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));

                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
                invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                chmodel.setVat(vat);
                chmodel.setSubTotal(SubTotal);
                chmodel.setOrd_ID(item_header_list.get(i).getOrd_ID());
                OrderID = Integer.parseInt(item_header_list.get(i).getOrd_ID());

                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setOverridetype(Overridetypenew);
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
                chmodel.setMust_sell_transId(item_header_list.get(i).getMust_sell_transId());
                chmodel.setRetType(item_header_list.get(i).getRetType());
                chmodel.setInvType(item_header_list.get(i).getInvType());
                chmodel.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
                chmodel.setGr_Res_Returnapproval_headerid(item_header_list.get(i).getGr_Res_Returnapproval_headerid());
                chmodel.setBr_Res_Returnapproval_headerid(item_header_list.get(i).getBr_Res_Returnapproval_headerid());
                chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
                chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
                chmodel.setOoa_ID(item_header_list.get(i).getOoa_ID());
                chmodel.setGROp_SC_ReturnApprovalHeaderId(item_header_list.get(i).getGROp_SC_ReturnApprovalHeaderId());
                chmodel.setBROp_Sc_ReturnApprovalHeaderId(item_header_list.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                chmodel.setGRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getGRPriceChangeReturnApprovalHeaderId());
                chmodel.setBRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getBRPriceChangeReturnApprovalHeaderId());

                chmodel.setDocumentTypeChangeApprovalID(item_header_list.get(i).getDocumentTypeChangeApprovalID());
                chmodel.setPaymentTermsChangeApprovalID(item_header_list.get(i).getPaymentTermsChangeApprovalID());
//                chmodel.setPriceChangeApprovalID(item_header_list.get(i).getPriceChangeApprovalID());
                chmodel.setPdApprovalID(item_header_list.get(i).getPdApprovalID());

            }
            cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customer_id);
            if(cusData.getFGSeperate().equals("Y"))
            {
                chmodel.setFgseperate("Y");
            }
            else
            {
                chmodel.setFgseperate("N");
            }
            pKey = InvoiceHeaderTableAdapter.insertInvoiceHeader(dbOuter, chmodel);
            if (pKey <= 0) {
                throw new Exception("Failed to insert Invoice Header");
            }
//        RouteTableAdapter.UpdateInvSequence();
            // if (salnumber.contains("INV"))
            if (salnumber.contains(LoginSharedPref.getRotInvoicePrefix()))
                RouteTableAdapter.UpdateInvSequence(dbOuter);
            else{
                RouteTableAdapter.UpdateRetInvSequence(dbOuter);
            }
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
            logFile.generateValueLog("inv seq updated");
            cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customer_id);
            if(cusData.getIsaltinvreq().equals("Y")) {
                RouteTableAdapter.UpdateAltInvSequence(dbOuter);
                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("AlternateInvoice sequence number updation creation    Time: " + date1);
                logFile.generateValueLog("alt inv seq updated");
            }
            Double TotDiscount = 0.0;
            if (pKey > 0) {
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(dbOuter, transaction_id);
                item_list.clear();
                item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getH_uom_price());
                    list.setTransactionType(item_list.get(i).getTransactionType());
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setElgretcaseQty(item_list.get(i).getElgretcaseQty());
                    list.setElgretpieceQty(item_list.get(i).getElgretpieceQty());
                    list.setLineTotal(item_list.get(i).getLineTotal());
                    Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                    Double discamt =0.00;
                    discamt = Double.parseDouble(item_list.get(i).getDiscount());
                    tot=tot-discamt;
                    Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                    Double vat = tot * vatper / 100;
                    list.setVat_amt(String.format(Locale.US, "%.2f", vat));


                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    //list.setUpc(item_list.get(i).getUpc());
                    list.setSal_id(item_list.get(i).getSal_id());
                    list.setSpa_prm_id(item_list.get(i).getSpa_prm_id());
                    list.setRsn_id(item_list.get(i).getRsn_id());
                    list.setRet_Invoice_No(item_list.get(i).getRet_Invoice_No());
                    list.setDiscount(item_list.get(i).getDiscount());
                    list.setPrd_SecurityDepositAmount(item_list.get(i).getPrd_SecurityDepositAmount());

                    list.setRetType(item_list.get(i).getRetType());
                    list.setItem_img(item_list.get(i).getItem_img());
//                list.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getCld_itm_id()));
//                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
//                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
//                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getL_uom_id(), customer_id, payment_type));
//                list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customer_id, payment_type));
                    list.setSpec(item_list.get(i).getSpec());
                    list.setStdCasePiece(item_list.get(i).getStdCasePiece());
                    list.setStdPiecePrice(item_list.get(i).getStdPiecePrice());
                    list.setSellingCasePrice(item_list.get(i).getSellingCasePrice());
                    list.setSellingPiecePrice(item_list.get(i).getSellingPiecePrice());
                    list.sethUomreturnPrice(item_list.get(i).gethUomreturnPrice());
                    list.setlUomreturnPrice(item_list.get(i).getlUomreturnPrice());

                    TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                    TotDiscount = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotDiscount));

                    model.add(list);
                }
                InvoiceDetailTableAdapter.insertAllSalesDetails(dbOuter, model);
                InvoiceHeaderTableAdapter.updateTotDsicount(dbOuter, pKey, TotDiscount);
                /////////////////////////////

                //batch change
                ArrayList<BatchArrayList> modelBatch = SalesBatchTableAdapter.getAllBatchDataForInvoice(dbOuter);
                if(modelBatch.size()>0) {
                    for (int i = 0; i < modelBatch.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatch.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatch.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatch.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatch.get(i).getDspSerialId());
                        data.setSysQty(modelBatch.get(i).getSysQty());
                        data.setLiQty(modelBatch.get(i).getLiQty());
                        data.setItemId(modelBatch.get(i).getItemId());
                        data.setRetType(modelBatch.get(i).getTransType());
//                    data.setRetType("SL");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_list.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_list);
                }

                SalesBatchTableAdapter.deleteBatchTable(dbOuter);

                //batch change
                ArrayList<BatchArrayList> modelBatchFG = FreeGoodTempBatchAdapter.getAllBatchDataForInvoice(dbOuter);

                if(modelBatchFG.size()>0) {
                    for (int i = 0; i < modelBatchFG.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatchFG.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatchFG.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatchFG.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatchFG.get(i).getDspSerialId());
                        data.setSysQty(modelBatchFG.get(i).getSysQty());
                        data.setLiQty(modelBatchFG.get(i).getLiQty());
                        data.setItemId(modelBatchFG.get(i).getItemId());
                        data.setRetType("FG");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_listFG.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_listFG);
                }

                FreeGoodTempBatchAdapter.deleteBatchTable(dbOuter);
                FreeGoodTempPromoTableAdapter.deleteBatchTable(dbOuter);
                //QualificationDetails start
                ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
                Qual_list.clear();
                Qual_list = QualificationQtyTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Qual_list.size(); i++) {
                    QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                    Quallist.setCld_clr_id(String.valueOf(pKey));
                    Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                    Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                    Quallist.setTotQty(Qual_list.get(i).getTotQty());
                    Quallist.setCsQty(Qual_list.get(i).getCsQty());
                    Quallist.setPcQty(Qual_list.get(i).getPcQty());
                    Quallist.setSelectedHigherUom(Qual_list.get(i).getSelectedHigherUom());
                    Quallist.setSelectedLowerUom(Qual_list.get(i).getSelectedLowerUom());
                    Qualmodel.add(Quallist);
                }
                if (Qual_list.size() > 0) {
                    PromotionDetailQualificationTableAdapterSL.insertAllQualificationItems(dbOuter, Qualmodel);

                }
                ArrayList<QualificationQtyDataModel> Qualmodelslab = new ArrayList<>();
                Slab_list.clear();
                Slab_list = SlabRangeTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Slab_list.size(); i++) {
                    QualificationQtyDataModel Quallistslab = new QualificationQtyDataModel();
                    Quallistslab.setCld_clr_id(String.valueOf(pKey));
                    Quallistslab.setPrm_ID(Slab_list.get(i).getPrm_ID());
                    Quallistslab.setMin_range(Slab_list.get(i).getMin_range());
                    Quallistslab.setMax_range(Slab_list.get(i).getMax_range());
                    Qualmodelslab.add(Quallistslab);
                }
                if (Slab_list.size() > 0) {
                    PromotionDetailSlabRangeSLTableAdapter.insertAllQualificationItems(dbOuter, Qualmodelslab);
                }
                //QualificationDetails end

                //AssignmentDetails FG start
                ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < Assign_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                    Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                    Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                    Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                    Assignlist.setHuomid(Assign_list.get(i).getHuomid());
                    Assignlist.setLuomid(Assign_list.get(i).getLuomid());
                    Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                    Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                    Assignmodel.add(Assignlist);
                }
                if (Assign_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, Assignmodel);
                }
                //AssignmentDetails FG End

                //AssignmentDetails Lineitem start
                ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < LineItem_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                    Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                    Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                    Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                    Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                    Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                    lineitemmodel.add(Assignlist);
                }
                if (LineItem_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, lineitemmodel);
                }
                //AssignmentDetails Lineitem End

                //FGValue
                ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
                FGValue_list.clear();
                FGValue_list = FGValueTempTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < FGValue_list.size(); i++) {
                    FGValueDataModel FgValuelist = new FGValueDataModel();
                    FgValuelist.setSal_ID(String.valueOf(pKey));
                    FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                    FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                    FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                    FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                    FGValuemodel.add(FgValuelist);
                }
                if (FGValue_list.size() > 0) {
                    FGValueTableAdapter.insertLineItemDisc(dbOuter, FGValuemodel);
                }
                FGValueTempTableAdapter.deletePromoRangeData(dbOuter);


                ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItemmodel = new ArrayList<>();
                item_listForBBF.clear();
                item_listForBBF = SalesTransactionDetailTableAdapter.getAllSalesDetailsForBuyBackFree(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_listForBBF.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    ReturnFreeDetailsDataModel list = new ReturnFreeDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setItm_ID(item_listForBBF.get(i).getCld_itm_id());
                    list.setH_uom_qty(item_listForBBF.get(i).getH_uom_qty());
                    list.setL_uom_qty(item_listForBBF.get(i).getL_uom_qty());
                    list.setH_uom_id(item_listForBBF.get(i).getH_uom_id());
                    list.setL_uom_id(item_listForBBF.get(i).getL_uom_id());
                    list.setTotQty(item_listForBBF.get(i).getOdd_TotalQty());
                    list.setSal_ID(item_listForBBF.get(i).getSal_id());
                    list.setPrm_ID(item_listForBBF.get(i).getSpa_prm_id());
                    SalesPromoAssignItemsTableAdapter.updateUsedFreeQty(dbOuter, Integer.parseInt(item_listForBBF.get(i).getCld_itm_id()), item_listForBBF.get(i).getSal_id(), item_listForBBF.get(i).getSpa_prm_id(), Integer.parseInt(item_listForBBF.get(i).getOdd_TotalQty()));
                    ReturnFreeItemmodel.add(list);
                }
                if (item_listForBBF.size() > 0) {
                    ReturnFreeDetailsTableAdapter.insertAllReturnFreeItems(dbOuter, ReturnFreeItemmodel);
                }
                /////////////////////////////
                for (int i = 0; i < item_list.size(); i++) {
                    int qty = 0;
                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                        qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                        if (item_list.get(i).getTransactionType().equals("FC")) {
                            FocTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(),customer_id,item_list.get(i).getWeighing_item());
                        }
                    } else {
                        qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                        qty = -qty;
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                            int caseqty = Integer.parseInt(item_list.get(i).getElgretcaseQty()) - Integer.parseInt(item_list.get(i).getH_uom_qty());
                            int pieceqty = Integer.parseInt(item_list.get(i).getElgretpieceQty()) - Integer.parseInt(item_list.get(i).getL_uom_qty());
                            ReturnItemsTableAdapter.updateQty(dbOuter, String.valueOf(caseqty), String.valueOf(pieceqty), item_list.get(i).getCld_itm_id(),
                                    item_list.get(i).getRet_Invoice_No());
                        }
                    }
                    if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                        int ItmCodebad = BadStockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<BadStockDataModel> Smodelbad = new ArrayList<>();
                        if (ItmCodebad == 0) {
                            BadStockDataModel list = new BadStockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodelbad.add(list);
                            BadStockTableAdapter.insertAllBadStockDetails(dbOuter, Smodelbad);

                        }
                    } else {
                        int ItmCode = StockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<StockDataModel> Smodel = new ArrayList<>();
                        if (ItmCode == 0) {
                            StockDataModel list = new StockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodel.add(list);
                            StockTableAdapter.insertAllStockDetails(dbOuter, Smodel);
                        }
                    }


                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                        StockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(),item_list.get(i).getWeighing_item());
                        //batch change
                        if(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("S")){
                            if(item_list.get(i).getTransactionType().equals("SL")) {
                                batchList.clear();
                                batchList = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "SL");
                                for (int k = 0; k < batchList.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batchList.get(k).getItemId(), batchList.get(k).getBatch_Code(), batchList.get(k).getLiQty(), batchList.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }else if(item_list.get(i).getTransactionType().equals("FG")) {

                                batch_listFG1.clear();
                                batch_listFG1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FG");
                                for (int m = 0; m < batch_listFG1.size(); m++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_listFG1.get(m).getItemId(), batch_listFG1.get(m).getBatch_Code(), batch_listFG1.get(m).getLiQty(), batch_listFG1.get(m).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }else if(item_list.get(i).getTransactionType().equals("FC")) {
                                batch_list.clear();
                                batch_list = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FC");
                                for (int k = 0; k < batch_list.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_list.get(k).getItemId(), batch_list.get(k).getBatch_Code(), batch_list.get(k).getLiQty(), batch_list.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }
                        }
                        //

                    } else {
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                            BadStockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty),item_list.get(i).getWeighing_item());
                        } else {
                            StockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty),item_list.get(i).getWeighing_item());

                        }
                    }
                }

                if (cusData.getRcs_CusType().equals("CR") || (cusData.getRcs_CusType().equals("TC") && invamt1 != Double.parseDouble(amount))) {
                    if (invamt1 == 0.0 && paytypenew.equals("CR") ) {
                        ArCollectionMasterModel armodel = new ArCollectionMasterModel();
                        Double Bal = invamt1 - Double.parseDouble(amount);
                        Double allocated = 0.0;
                        armodel.setCusID(customer_id);
                        armodel.setInvBalance(String.valueOf(Bal));
                        armodel.setInvTotalAmt(String.valueOf(invamt1));
                        armodel.setPdcAmount("0.00");
                        armodel.setInvNumber(salnumber);
                        armodel.setInvId(transaction_id + pKey);
                        armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_3));
                        ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(dbOuter, armodel);
                    }
                }

                if (OrderID > 0) {
                    Double Orderamount = 0.0;
                    Orderamount=Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter, customer_id,String.valueOf(OrderID)));
                    //Orderamount = invamt1;
                    if (Orderamount > 0) {
                        CusOrderAmtTableAdapter.updateOrderAmount(dbOuter, customer_id, -Orderamount);
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter, String.valueOf(OrderID), "Y");
                    String Deliverystatus = "";
                    if (getOrderDeliveryQtychange(dbOuter, String.valueOf(OrderID))) {

                        Deliverystatus = "PD";
                    } else {
                        Deliverystatus = "FD";
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateNotDeliveredtoDelivered(dbOuter, String.valueOf(OrderID), Deliverystatus);
                }

                ScheduledReturnTableAdapter.updateStatusForTransaction(dbOuter, customer_id);
                SalesTransactionHeaderTableAdapter.deletetrxnhdr(dbOuter);
                SalesTransactionDetailTableAdapter.deletetrxndetail(dbOuter);
//            Toast.makeText(this, "Invoice added successfully", Toast.LENGTH_SHORT).show();
//            Intent intent = new Intent("endSummary");
//            sendBroadcast(intent);
//            finish();
                // AssignmentQtyTableAdapter.deletetempAssignmentData();
                // LineItemDiscTableAdapter.deletePromoRangeData();
                QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);
                cusData = CustomerTableAdapter.getSingleCustomerType(dbOuter, customer_id);
                String msg = "";
                if (cusData.getRcs_CusType().equals("CS")) {
                    if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                    }else {
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                    }
                } else {
                    if (cusData.getRcs_CusType().equals("CR")) {
                        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                        }else {
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                        }
                    } else {
                        if (invamt1 == Double.parseDouble(amount)) {
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            }else {
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                            }
                        } else {
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            }else {
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                            }
                        }
                    }
                }
                //Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetails(dbOuter);
                AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);
                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getRestrictedPromotiondetails(dbOuter);
                LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);

                if (Assign_list.size() > 0 || LineItem_list.size() > 0) {
                    shouldUpload = true;
                } else {
                    shouldFinish = true;
                }
            }

            dbOuter.setTransactionSuccessful();
        }
        catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("InvoiceConfirmation", "Transaction failed", e);
        } finally
        {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }
        if (shouldUpload) {
            uploadSalesData();
        } else if (shouldFinish) {
            Intent intent = new Intent("endSummary");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }

    }
    public byte[] base64ToByteArray(String base64Data) {
        return Base64.decode(base64Data, Base64.DEFAULT);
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
        builder.setMessage(getResources().getString(R.string.we_need_the) + permissionName.toUpperCase() + getResources().getString(R.string.permission_please_permit_the_permission_through)
                + getResources().getString(R.string.permissionInstructions));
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(InvoiceSummaryActivity.this)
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
                                    InvoiceSummaryActivity.this, 1000);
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

    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {

    }

    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("invoice", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("invoice", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<InvoiceSummaryArrayList> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < summaryList.size(); i++) {
                InvoiceSummaryArrayList model = summaryList.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            invoiceSummaryAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
                clFooter.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.GONE);
                clFooter.setVisibility(View.VISIBLE);
            }
            ivDot.setVisibility(View.VISIBLE);
        } else {
            invoiceSummaryAdapter.updateList(summaryList);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (summaryList.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
                clFooter.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.GONE);
                clFooter.setVisibility(View.VISIBLE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }


    private boolean getOrderDeliveryQtychange(String salID) {

        recent_list.clear();
        recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsAllitem(salID);

        for (int i = 0; i < recent_list.size(); i++) {
            for (int j = 0; j < item_list.size(); j++) {
                if (item_list.get(j).getCld_itm_id().equals(recent_list.get(i).getCld_itm_id())) {
                    String hupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                    String lupc = RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                    String csqty = recent_list.get(i).getCaseQty();
                    String pcqty = recent_list.get(i).getPieceQty();
                    if(recent_list.get(i).getWeighingItem().equals("Y")) {

                        double total = Double.parseDouble(hupc) * Double.parseDouble(csqty) + Double.parseDouble(lupc) * Double.parseDouble(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        double newtotal = Double.parseDouble(newhupc) * Double.parseDouble(newcsqty) + Double.parseDouble(newlupc) * Double.parseDouble(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }
                    else{
                        int total = Integer.parseInt(hupc) * Integer.parseInt(csqty) + Integer.parseInt(lupc) * Integer.parseInt(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        int newtotal = Integer.parseInt(newhupc) * Integer.parseInt(newcsqty) + Integer.parseInt(newlupc) * Integer.parseInt(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }

                }
            }


        }
        if (item_list.size() != recent_list.size()) {
            return true;
        }
        return false;
    }
    private boolean getOrderDeliveryQtychange(SQLiteDatabase dbOuter, String salID) {

        recent_list.clear();
        recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsAllitem(dbOuter, salID);

        for (int i = 0; i < recent_list.size(); i++) {
            for (int j = 0; j < item_list.size(); j++) {
                if (item_list.get(j).getCld_itm_id().equals(recent_list.get(i).getCld_itm_id())) {
                    String hupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id());
                    String lupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id());
                    String csqty = recent_list.get(i).getCaseQty();
                    String pcqty = recent_list.get(i).getPieceQty();
                    if(recent_list.get(i).getWeighingItem().equals("Y")) {

                        double total = Double.parseDouble(hupc) * Double.parseDouble(csqty) + Double.parseDouble(lupc) * Double.parseDouble(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        double newtotal = Double.parseDouble(newhupc) * Double.parseDouble(newcsqty) + Double.parseDouble(newlupc) * Double.parseDouble(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }
                    else{
                        int total = Integer.parseInt(hupc) * Integer.parseInt(csqty) + Integer.parseInt(lupc) * Integer.parseInt(pcqty);
                        String newcsqty = item_list.get(j).getH_uom_qty();
                        String newpcqty = item_list.get(j).getL_uom_qty();
                        String newhupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getH_uom_id());
                        String newlupc = RouteItemsSelUOMTableAdapter.getUPC(dbOuter, item_list.get(j).getCld_itm_id(), item_list.get(j).getL_uom_id());
                        int newtotal = Integer.parseInt(newhupc) * Integer.parseInt(newcsqty) + Integer.parseInt(newlupc) * Integer.parseInt(newpcqty);

                        if (newtotal != total) {
                            return true;
                        }
                    }

                }
            }


        }
        if (item_list.size() != recent_list.size()) {
            return true;
        }
        return false;
    }


    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("invoice", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("invoice", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void ContinueCollectionDetail(String cus_id, String key, String pass, String overridetype,String orderType,String Overridetypenew) {
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        Double totalinvamt = Double.parseDouble(stvSalesSubTotal.trim()) +
                Double.parseDouble(stvGrSubTotal.trim()) +
                Double.parseDouble(stvBrSubToatl.trim());
        String tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
        Double totalinvamtnew = Double.parseDouble(tot);
        if (cusData.getRcs_CusType().equals("CR") || cusData.getRcs_CusType().equals("TC")) {

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
            double usedcreditlimit = 0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
            // String number  = String.valueOf(totalinvamtnew).trim().replaceAll("[^0-9]", "");
            double orderamt = totalinvamtnew;
            long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
            usedcreditlimit = getTotalBalance();
            //double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
            double pdcamount = getTotalBalancepdc();
            usedcreditlimit = usedcreditlimit + pdcamount+ getTotalOrderAmt();

            {
                SalesTransactionHeaderTableAdapter.updateCreditlimitOverrideData(key, pass, Overridetypenew);
            }
        }
        if (payment_type.equals("CR")) {
            CustomerDataModel cusData = CustomerTableAdapter.getInvoiceData(customer_id);
            if (cusData.getRcs_CusType().equals("CR")) {
                creditCustomerChecking();
            }
            else if (cusData.getRcs_CusType().equals("TC")) {
                if(payment_type.equals("CR")){
                    creditCustomerChecking();
                }else {
                    cashCustomerFragmentChecking(totalinvamtnew.toString());
                }
            }
        } else {
            if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                        "", "amountZero");
            } else {
                cashCustomerFragmentChecking(totalinvamtnew.toString());
            }
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }

    private void cashCustomerFragmentChecking(String amount) {
        if(isRbItem()){
            int RBcount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
            if (RBcount > 0) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                }
                Intent intent = new Intent(InvoiceSummaryActivity.this, ReturnEmptyBottlesSalesInvoiceActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("couponid","");
                intent.putExtra("count", "");
                intent.putExtra("couponName","");
                intent.putExtra("couponImage","");
                intent.putExtra("Qty", "");
                intent.putExtra("invoiceAmt", amount);
                intent.putExtra("paymentType", payment_type);
                startActivity(intent);

            }
            else
            {
                if (cusData.getEnable_cash_deposit().equals("Y")) {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                    }
                    Intent intent = new Intent(this, SecurityDepositInvoiceActivity.class);
                    intent.putExtra("currentSecurity", "0");
                    intent.putExtra("amountToCollected", "0");
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("page", "invoiceSummary");
                    intent.putExtra("couponid", "");
                    intent.putExtra("Qty", "");
                    intent.putExtra("couponName", "");
                    intent.putExtra("count", "");
                    intent.putExtra("couponImage", "");
                    intent.putExtra("retEmpBtlVal", "0");
                    intent.putExtra("invoiceAmt", amount);
                    intent.putExtra("paymentType", payment_type);
                    startActivity(intent);



                } else {
                    CashCustomerInvoiceFragment customerDialog = new CashCustomerInvoiceFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("total", amount);
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("payment_type", payment_type);
                    bundle.putString("transaction_id", transaction_id);
                    customerDialog.setArguments(bundle);
                    customerDialog.show(getSupportFragmentManager(), "flag");


                }
            }
        }
        else {

            CashCustomerInvoiceFragment customerDialog = new CashCustomerInvoiceFragment();
            Bundle bundle = new Bundle();
            bundle.putString("total", amount);
            bundle.putString("customer_id", customer_id);
            bundle.putString("payment_type", payment_type);
            bundle.putString("transaction_id", transaction_id);
            customerDialog.setArguments(bundle);
            customerDialog.show(getSupportFragmentManager(), "flag");


        }
    }

    @Override
    public void SaveDataWithoutConfirmfromCashscreen(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype) {
        SaveDataWithoutConfirm("", amount, null, null,null, "", "", "");

    }

    @Override
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "print");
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
//                        "", "print");
                Intent intent = new Intent(InvoiceSummaryActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "InvoiceReport");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);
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
                        "", "print");
            }
        });
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("invoice")) {
                String Comment, Amount, date, pKey,transactionId,collectionNumber1,customerId,LPONumber;
                String Index,transactionCurrency="",transactionAmt="";
                Comment = intent.getStringExtra("Comment");
                transactionId = intent.getStringExtra("transaction_id");
                customerId = intent.getStringExtra("customer_id");
                Amount = intent.getStringExtra("amount");
                LPONumber = intent.getStringExtra("LPONum");
                Bitmap signatureBitmap = null;
                Bitmap receiptImageBitmap = null;
                Bitmap receiptImageBitmap2 = null;
                byte[] byteArray1 = intent.getByteArrayExtra("receiptImage");
                byte[] byteArray2 = intent.getByteArrayExtra("receiptImage2");
                if (byteArray1 != null) {
                    receiptImageBitmap = BitmapFactory.decodeByteArray(byteArray1, 0, byteArray1.length);
                }else {

                }
                if (byteArray2 != null) {
                    receiptImageBitmap2 = BitmapFactory.decodeByteArray(byteArray2, 0, byteArray2.length);
                }else {

                }
                byte[] byteArray = intent.getByteArrayExtra("signature");
                if (byteArray != null) {
                    signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }else {

                }
//                transactionCurrency = intent.getStringExtra("transaction_currency");
//                transactionAmt = intent.getStringExtra("transaction_amt");
                if(intent.getStringExtra("transaction_currency")!=null){
                    transactionCurrency = intent.getStringExtra("transaction_currency");
                }
                if(intent.getStringExtra("transaction_amt")!=null){
                    transactionAmt = intent.getStringExtra("transaction_amt");
                }

                saveToDb(Comment,LPONumber,Amount,signatureBitmap, receiptImageBitmap,receiptImageBitmap2,transactionId,customerId,OverrideTypeNew,transactionCurrency,transactionAmt);
            }

        }
    };


    public void saveToDb(String Comment,String LPONumber, String amount, Bitmap img, Bitmap imgReceipt, Bitmap imgReceipt2, String transactionId, String customerId,String overridetype,String transCurrency,String transAmt){
        checkLocationPermission();
        setLocationListener();
        boolean shouldUpload = false;
        boolean shouldFinish = false;
        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
        dbOuter.beginTransaction();
        try
        {
            SalesTransactionHeaderTableAdapter.updateCreditlimitOverrideData(dbOuter, "", "", overridetype);


            LocationDBModel geoData = LocationTableAdapter.getLocationData(dbOuter, LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transactionId);
            chmodel.setCusId(customerId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setRemarks(Comment);
            chmodel.setLPO_NUMBER(LPONumber);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());

            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                chmodel.setSignature(encoded2);

            } else {
                chmodel.setSignature("");
            }

            if (imgReceipt == null) {
                chmodel.setImgCashReceipt("");
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt = streamReceipt.toByteArray();
                imgReceipt = null;
                String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
                chmodel.setImgCashReceipt(encodedReceipt);
            }
            if (imgReceipt2 == null) {
                chmodel.setImgCashReceipt2("");
            } else {

                ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
                imgReceipt2.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
                byte[] byteArrayReceipt2 = streamReceipt.toByteArray();
                imgReceipt2 = null;
                String encodedReceipt2 = Base64.encodeToString(byteArrayReceipt2, Base64.DEFAULT);
                chmodel.setImgCashReceipt2(encodedReceipt2);
            }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            Double invamt1 = 0.0;
            String salnumber = "";
            String paytypenew = "";
            String Overridetypenew="";

            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(dbOuter, transactionId);
            for (int i = 0; i < item_header_list.size(); i++) {

                chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                salnumber = item_header_list.get(i).getSaleNumber();
                Overridetypenew=SalesTransactionHeaderTableAdapter.getOverridetype(dbOuter, salnumber);
                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytypenew=item_header_list.get(i).getPayment_type();
                chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                Double subSalesTotalWithDisc = item_header_list.get(i).getSubTotal();
                Double SalesVatTotal = item_header_list.get(i).getTotalSalesVatAmt();

                chmodel.setTotalGoodReturnAmt(item_header_list.get(i).getTotalGoodReturnAmt());
                chmodel.setTotalGoodReturnVatAmt(item_header_list.get(i).getTotalGoodReturnVatAmt());
                Double subGrTotal = item_header_list.get(i).getTotalGoodReturnAmt();
                Double GrVatTotal = item_header_list.get(i).getTotalGoodReturnVatAmt();

                chmodel.setTotalBadReturnAmt(item_header_list.get(i).getTotalBadReturnAmt());
                chmodel.setTotalBadReturnVatAmt(item_header_list.get(i).getTotalBadReturnVatAmt());
                chmodel.setTotalPaidAmt(Double.parseDouble(amount));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
                Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

                Double SubTotal = subSalesTotalWithDisc + subGrTotal + subBrTotal;
                SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", SubTotal));

                Double vat = SalesVatTotal + GrVatTotal + BrVatTotal;
                vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));

                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
                invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                chmodel.setVat(vat);
                chmodel.setSubTotal(SubTotal);
                chmodel.setOrd_ID(item_header_list.get(i).getOrd_ID());
                OrderID = Integer.parseInt(item_header_list.get(i).getOrd_ID());

                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
//                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setOverridetype(Overridetypenew);
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
                chmodel.setScheduledRequestNumber(item_header_list.get(i).getScheduledRequestNumber());
                chmodel.setMust_sell_transId(item_header_list.get(i).getMust_sell_transId());
                chmodel.setRetType(item_header_list.get(i).getRetType());
                chmodel.setInvType(item_header_list.get(i).getInvType());
                chmodel.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
                chmodel.setGr_Res_Returnapproval_headerid(item_header_list.get(i).getGr_Res_Returnapproval_headerid());
                chmodel.setBr_Res_Returnapproval_headerid(item_header_list.get(i).getBr_Res_Returnapproval_headerid());
                chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
                chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
                chmodel.setOoa_ID(item_header_list.get(i).getOoa_ID());
                chmodel.setGROp_SC_ReturnApprovalHeaderId(item_header_list.get(i).getGROp_SC_ReturnApprovalHeaderId());
                chmodel.setBROp_Sc_ReturnApprovalHeaderId(item_header_list.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                chmodel.setGRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getGRPriceChangeReturnApprovalHeaderId());
                chmodel.setBRPriceChangeReturnApprovalHeaderId(item_header_list.get(i).getBRPriceChangeReturnApprovalHeaderId());


                chmodel.setDocumentTypeChangeApprovalID(item_header_list.get(i).getDocumentTypeChangeApprovalID());
                chmodel.setPaymentTermsChangeApprovalID(item_header_list.get(i).getPaymentTermsChangeApprovalID());
                chmodel.setPdApprovalID(item_header_list.get(i).getPdApprovalID());

//                chmodel.setPriceChangeApprovalID(item_header_list.get(i).getPriceChangeApprovalID());
            }
            //cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            // if(cusData.getFGSeperate().equals("Y"))
            if(CustomerTableAdapter.getFGSeperate(dbOuter, customerId).equals("Y"))
            {
                chmodel.setFgseperate("Y");
            }
            else
            {
                chmodel.setFgseperate("N");
            }
            if(!transCurrency.equals(null)) {
                chmodel.setTransactionCurrency(transCurrency);
                chmodel.setTransactionAmt(transAmt);

                if (!transCurrency.equals("")) {
                    String conversionFactor = CurrencyTableAdapter.getConversionValue(dbOuter, transCurrency);
                    chmodel.setConversionFactor(conversionFactor);
                } else {
                    chmodel.setConversionFactor("");
                }
            }

            pKey = InvoiceHeaderTableAdapter.insertInvoiceHeader(dbOuter, chmodel);

            if (pKey <= 0) {
                throw new Exception("Failed to insert Invoice Header");
            }
//            RouteTableAdapter.UpdateInvSequence();
            // if (salnumber.contains("INV"))
            if (salnumber.contains(LoginSharedPref.getRotInvoicePrefix()))
                RouteTableAdapter.UpdateInvSequence(dbOuter);
            else{
                RouteTableAdapter.UpdateRetInvSequence(dbOuter);
            }
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
            logFile.generateValueLog("inv seq updated");
            //  cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            if(CustomerTableAdapter.getAltInvReqForInvoice(dbOuter, customerId).equals("Y")) {
                RouteTableAdapter.UpdateAltInvSequence(dbOuter);
                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("AlternateInvoice sequence number updation creation    Time: " + date1);
                logFile.generateValueLog("alt inv seq updated");
            }
            Double TotDiscount = 0.0;
            if (pKey > 0) {
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(dbOuter, transactionId);
                item_list.clear();
                item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getH_uom_price());
                    list.setTransactionType(item_list.get(i).getTransactionType());
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setElgretcaseQty(item_list.get(i).getElgretcaseQty());
                    list.setElgretpieceQty(item_list.get(i).getElgretpieceQty());
                    list.setLineTotal(item_list.get(i).getLineTotal());
                    Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                    Double discamt =0.00;
                    discamt = Double.parseDouble(item_list.get(i).getDiscount());
                    tot=tot-discamt;
                    Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                    Double vat = tot * vatper / 100;
                    vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat));

                    list.setVat_amt(String.format(Locale.US, "%.2f", vat));

                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    //list.setUpc(item_list.get(i).getUpc());
                    list.setSal_id(item_list.get(i).getSal_id());
                    list.setSpa_prm_id(item_list.get(i).getSpa_prm_id());
                    list.setRsn_id(item_list.get(i).getRsn_id());
                    list.setRet_Invoice_No(item_list.get(i).getRet_Invoice_No());
                    list.setDiscount(item_list.get(i).getDiscount());
                    //list.setVat_amt(item_list.get(i).getVat_amt());
                    list.setRetType(item_list.get(i).getRetType());
                    list.setItem_img(item_list.get(i).getItem_img());
                    list.setPrd_SecurityDepositAmount(item_list.get(i).getPrd_SecurityDepositAmount());
//                list.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getCld_itm_id()));
//                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
//                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
//                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getH_uom_id(), customerId, payment_type));
//                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getL_uom_id(), customerId, payment_type));
//                list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customerId, payment_type));
//                list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customerId, payment_type));
                    list.setSpec(item_list.get(i).getSpec());
                    list.setStdCasePiece(item_list.get(i).getStdCasePiece());
                    list.setStdPiecePrice(item_list.get(i).getStdPiecePrice());
                    list.setSellingCasePrice(item_list.get(i).getSellingCasePrice());
                    list.setSellingPiecePrice(item_list.get(i).getSellingPiecePrice());
                    list.sethUomreturnPrice(item_list.get(i).gethUomreturnPrice());
                    list.setlUomreturnPrice(item_list.get(i).getlUomreturnPrice());

                    TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                    TotDiscount = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotDiscount));
                    list.setWeighing_item(item_list.get(i).getWeighing_item());
                    if (item_list.get(i).getHigherSpclPriceId() == null || item_list.get(i).getHigherSpclPriceId().equals("null")) {
                        list.setHigherSpclPriceId("0");
                    }else {
                        list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                    }
                    if (item_list.get(i).getLowerSpclPriceId() == null || item_list.get(i).getLowerSpclPriceId().equals("null")) {
                        list.setLowerSpclPriceId("0");
                    }else {
                        list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                    }
                    model.add(list);
                }
                InvoiceDetailTableAdapter.insertAllSalesDetails(dbOuter, model);
                InvoiceHeaderTableAdapter.updateTotDsicount(dbOuter, pKey, TotDiscount);
                /////////////////////////////
                //batch change
                ArrayList<BatchArrayList> modelBatch = SalesBatchTableAdapter.getAllBatchDataForInvoice(dbOuter);
//                ArrayList<BatchArrayList> modelBatch2 = ReturnBatchDataTableAdapter.getAllBatchDataForInvoice();
//
//                modelBatch.addAll(modelBatch2);Return

                if(modelBatch.size()>0) {
                    for (int i = 0; i < modelBatch.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatch.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatch.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatch.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatch.get(i).getDspSerialId());
                        data.setSysQty(modelBatch.get(i).getSysQty());
                        data.setLiQty(modelBatch.get(i).getLiQty());
                        data.setItemId(modelBatch.get(i).getItemId());
                        data.setRetType(modelBatch.get(i).getTransType());
                        data.setSpec(modelBatch.get(i).getSpec());
//                        data.setRetType("SL");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_list.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_list);
                }

                SalesBatchTableAdapter.deleteBatchTable(dbOuter);



                //batch change
                ArrayList<BatchArrayList> modelBatchFG = FreeGoodTempBatchAdapter.getAllBatchDataForInvoice(dbOuter);

                if(modelBatchFG.size()>0) {
                    for (int i = 0; i < modelBatchFG.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatchFG.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatchFG.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatchFG.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatchFG.get(i).getDspSerialId());
                        data.setSysQty(modelBatchFG.get(i).getSysQty());
                        data.setLiQty(modelBatchFG.get(i).getLiQty());
                        data.setItemId(modelBatchFG.get(i).getItemId());
                        data.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, modelBatchFG.get(i).getItemId()));
                        data.setRetType("FG");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_listFG.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_listFG);
                }
                //   ActivityCollector.finishAll();

                FreeGoodTempBatchAdapter.deleteBatchTable(dbOuter);
                FreeGoodTempPromoTableAdapter.deleteBatchTable(dbOuter);

                //batch change
                ArrayList<BatchArrayList> modelBatchFC = FOCTempBatchTableAdapter.getAllBatchDataForFC(dbOuter);

                if(modelBatchFC.size()>0) {
                    for (int i = 0; i < modelBatchFC.size(); i++) {
                        BatchArrayList data = new BatchArrayList();
                        data.setBatch_Code(modelBatchFC.get(i).getBatch_Code());
                        data.setBatch_Date(modelBatchFC.get(i).getBatch_Date());
                        data.setBatchUomId(modelBatchFC.get(i).getBatch_Uom());
                        data.setDspSerialId(modelBatchFC.get(i).getDspSerialId());
                        data.setSysQty(modelBatchFC.get(i).getSysQty());
                        data.setLiQty(modelBatchFC.get(i).getLiQty());
                        data.setItemId(modelBatchFC.get(i).getItemId());
                        data.setSpec(modelBatchFC.get(i).getSpec());
                        data.setRetType("FC");
                        data.setHeader_id(String.valueOf(pKey));
                        batch_listFC.add(data); //saving data into arraylist
                    }
                    InvoiceBatchTableAdapter.insertAllBatchData(dbOuter, batch_listFC);
                }

                FOCTempBatchTableAdapter.deleteBatchTable(dbOuter);
                //
                //QualificationDetails start
                ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
                Qual_list.clear();
                Qual_list = QualificationQtyTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Qual_list.size(); i++) {
                    QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                    Quallist.setCld_clr_id(String.valueOf(pKey));
                    Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                    Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                    Quallist.setTotQty(Qual_list.get(i).getTotQty());
                    Quallist.setCsQty(Qual_list.get(i).getCsQty());
                    Quallist.setPcQty(Qual_list.get(i).getPcQty());
                    Quallist.setSelectedHigherUom(Qual_list.get(i).getSelectedHigherUom());
                    Quallist.setSelectedLowerUom(Qual_list.get(i).getSelectedLowerUom());
                    Qualmodel.add(Quallist);
                }
                if (Qual_list.size() > 0) {
                    PromotionDetailQualificationTableAdapterSL.insertAllQualificationItems(dbOuter, Qualmodel);

                }
                ArrayList<QualificationQtyDataModel> Qualmodelslab = new ArrayList<>();
                Slab_list.clear();
                Slab_list = SlabRangeTableAdapter.getAllQualDetails(dbOuter);
                for (int i = 0; i < Slab_list.size(); i++) {
                    QualificationQtyDataModel Quallistslab = new QualificationQtyDataModel();
                    Quallistslab.setCld_clr_id(String.valueOf(pKey));
                    Quallistslab.setPrm_ID(Slab_list.get(i).getPrm_ID());
                    Quallistslab.setMin_range(Slab_list.get(i).getMin_range());
                    Quallistslab.setMax_range(Slab_list.get(i).getMax_range());
                    Qualmodelslab.add(Quallistslab);
                }
                if (Slab_list.size() > 0) {
                    PromotionDetailSlabRangeSLTableAdapter.insertAllQualificationItems(dbOuter, Qualmodelslab);
                }
                //QualificationDetails end

                //AssignmentDetails FG start
                ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < Assign_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                    Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                    Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                    Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                    Assignlist.setHuomid(Assign_list.get(i).getHuomid());
                    Assignlist.setLuomid(Assign_list.get(i).getLuomid());
                    Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                    Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                    Assignmodel.add(Assignlist);
                }
                if (Assign_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, Assignmodel);
                }
                //AssignmentDetails FG End

                //AssignmentDetails Lineitem start
                ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < LineItem_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                    Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                    Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                    Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                    Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                    Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                    lineitemmodel.add(Assignlist);
                }
                if (LineItem_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(dbOuter, lineitemmodel);
                }
                //AssignmentDetails Lineitem End

                //FGValue
                ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
                FGValue_list.clear();
                FGValue_list = FGValueTempTableAdapter.getAllAssignDetails(dbOuter);
                for (int i = 0; i < FGValue_list.size(); i++) {
                    FGValueDataModel FgValuelist = new FGValueDataModel();
                    FgValuelist.setSal_ID(String.valueOf(pKey));
                    FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                    FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                    FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                    FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                    FGValuemodel.add(FgValuelist);
                }
                if (FGValue_list.size() > 0) {
                    FGValueTableAdapter.insertLineItemDisc(dbOuter, FGValuemodel);
                }
                FGValueTempTableAdapter.deletePromoRangeData(dbOuter);


                ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItemmodel = new ArrayList<>();
                item_listForBBF.clear();
                item_listForBBF = SalesTransactionDetailTableAdapter.getAllSalesDetailsForBuyBackFree(dbOuter, String.valueOf(headerkey));
                for (int i = 0; i < item_listForBBF.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    ReturnFreeDetailsDataModel list = new ReturnFreeDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setItm_ID(item_listForBBF.get(i).getCld_itm_id());
                    list.setH_uom_qty(item_listForBBF.get(i).getH_uom_qty());
                    list.setL_uom_qty(item_listForBBF.get(i).getL_uom_qty());
                    list.setH_uom_id(item_listForBBF.get(i).getH_uom_id());
                    list.setL_uom_id(item_listForBBF.get(i).getL_uom_id());
                    list.setTotQty(item_listForBBF.get(i).getOdd_TotalQty());
                    list.setSal_ID(item_listForBBF.get(i).getSal_id());
                    list.setPrm_ID(item_listForBBF.get(i).getSpa_prm_id());
                    SalesPromoAssignItemsTableAdapter.updateUsedFreeQty(dbOuter, Integer.parseInt(item_listForBBF.get(i).getCld_itm_id()), item_listForBBF.get(i).getSal_id(), item_listForBBF.get(i).getSpa_prm_id(), Integer.parseInt(item_listForBBF.get(i).getOdd_TotalQty()));
                    ReturnFreeItemmodel.add(list);
                }
                if (item_listForBBF.size() > 0) {
                    ReturnFreeDetailsTableAdapter.insertAllReturnFreeItems(dbOuter, ReturnFreeItemmodel);
                }
                /////////////////////////////
                for (int i = 0; i < item_list.size(); i++) {
                    int qty = 0;
                    double qtyDb = 0;
                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                        // qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                        if (item_list.get(i).getTransactionType().equals("FC")) {
                            FocTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(),customer_id,item_list.get(i).getWeighing_item());
                        }
                    } else {
                        if(item_list.get(i).getWeighing_item().equals("Y")){
                            qtyDb = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                            qtyDb = -qtyDb;
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                double caseqty = Double.parseDouble(item_list.get(i).getElgretcaseQty()) - Double.parseDouble(item_list.get(i).getH_uom_qty());
                                double pieceqty = Double.parseDouble(item_list.get(i).getElgretpieceQty()) - Double.parseDouble(item_list.get(i).getL_uom_qty());
                                ReturnItemsTableAdapter.updateQty(dbOuter, String.valueOf(caseqty), String.valueOf(pieceqty), item_list.get(i).getCld_itm_id(),
                                        item_list.get(i).getRet_Invoice_No());
                            }
                        }
                        else {
                            qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                            qty = -qty;
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                int caseqty = Integer.parseInt(item_list.get(i).getElgretcaseQty()) - Integer.parseInt(item_list.get(i).getH_uom_qty());
                                int pieceqty = Integer.parseInt(item_list.get(i).getElgretpieceQty()) - Integer.parseInt(item_list.get(i).getL_uom_qty());
                                ReturnItemsTableAdapter.updateQty(dbOuter, String.valueOf(caseqty), String.valueOf(pieceqty), item_list.get(i).getCld_itm_id(),
                                        item_list.get(i).getRet_Invoice_No());
                            }
                        }
                    }
                    if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                        int ItmCodebad = BadStockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<BadStockDataModel> Smodelbad = new ArrayList<>();
                        if (ItmCodebad == 0) {
                            BadStockDataModel list = new BadStockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodelbad.add(list);
                            BadStockTableAdapter.insertAllBadStockDetails(dbOuter, Smodelbad);

                        }
                    } else {
                        int ItmCode = StockTableAdapter.IsItemExits(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()));
                        ArrayList<StockDataModel> Smodel = new ArrayList<>();
                        if (ItmCode == 0) {
                            StockDataModel list = new StockDataModel();
                            list.setItem_id(item_list.get(i).getCld_itm_id());
                            list.setCase_qty("0");
                            list.setPiece_qty("0");
                            list.setUpc(item_list.get(i).getUpc());
                            list.setWeighingItem(item_list.get(i).getWeighing_item());
                            list.setSpec(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()));
                            list.setQuantity("0");
                            Smodel.add(list);
                            StockTableAdapter.insertAllStockDetails(dbOuter, Smodel);
                        }
                    }


                    if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {

                        StockTableAdapter.updateStockQtySales(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), item_list.get(i).getOdd_TotalQty(),item_list.get(i).getWeighing_item());
                        //batch change
                        if(RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("Y") ){
                            if(item_list.get(i).getTransactionType().equals("SL")){
                                batchList.clear();
                                batchList = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(),"SL");
                                for (int k = 0; k < batchList.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batchList.get(k).getItemId(), batchList.get(k).getBatch_Code(), batchList.get(k).getLiQty(), batchList.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }else if(item_list.get(i).getTransactionType().equals("FG")) {
                                batch_listFG1.clear();
                                batch_listFG1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FG");
                                for (int k = 0; k < batch_listFG1.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_listFG1.get(k).getItemId(), batch_listFG1.get(k).getBatch_Code(), batch_listFG1.get(k).getLiQty(), batch_listFG1.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }
                            else if(item_list.get(i).getTransactionType().equals("FC")) {
                                batch_listFC1.clear();
                                batch_listFC1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FC");
                                for (int k = 0; k < batch_listFC1.size(); k++) {
                                    StockBatchTableAdapter.update_Total_qty_subInvoice(dbOuter, batch_listFC1.get(k).getItemId(), batch_listFC1.get(k).getBatch_Code(), batch_listFC1.get(k).getLiQty(), batch_listFC1.get(k).getDspSerialId(),item_list.get(i).getWeighing_item());
                                }
                            }
                        }else if (RouteItemsTableAdapter.getSpec(dbOuter, item_list.get(i).getCld_itm_id()).equals("S")){
                            if(item_list.get(i).getTransactionType().equals("SL")){
                                batchList.clear();
                                batchList = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(),"SL");
                                for (int k = 0; k < batchList.size(); k++) {
                                    StockBatchTableAdapter.deleteSerial(dbOuter, batchList.get(k).getItemId(), batchList.get(k).getBatch_Code(),batchList.get(k).getDspSerialId());
                                }
                            }else if(item_list.get(i).getTransactionType().equals("FG")) {
                                batch_listFG1.clear();
                                batch_listFG1 = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FG");
                                for (int k = 0; k < batch_listFG1.size(); k++) {
                                    StockBatchTableAdapter.deleteSerial(dbOuter, batch_listFG1.get(k).getItemId(), batch_listFG1.get(k).getBatch_Code(), batch_listFG1.get(k).getDspSerialId());
                                }
                            }
                            else if(item_list.get(i).getTransactionType().equals("FC")) {
                                batch_list.clear();
                                batch_list = InvoiceBatchTableAdapter.getAllBatchDataForSpecificInvoice(dbOuter, String.valueOf(pKey), item_list.get(i).getCld_itm_id(), "FC");
                                for (int k = 0; k < batch_list.size(); k++) {
                                    StockBatchTableAdapter.deleteSerial(dbOuter, batch_list.get(k).getItemId(), batch_list.get(k).getBatch_Code(), batch_list.get(k).getDspSerialId());
                                }
                            }
                        }
                        //
                    } else {
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                            if(item_list.get(i).getWeighing_item().equals("Y"))
                                BadStockTableAdapter.updateStockQtyWeighing(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyDb);
                            else
                                BadStockTableAdapter.updateStockQty(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                        } else {
                            if(item_list.get(i).getWeighing_item().equals("Y"))
                                StockTableAdapter.updateStockQtyWeighing(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyDb);
                            else
                                StockTableAdapter.updateStockQty(dbOuter, Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                        }

                        //batch change
                        if ((!(item_list.get(i).getRetType()==null) && item_list.get(i).getRetType().equals("OP")) && (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR"))){
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempOpenReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            // Initialize a counter for unique IDs
                            long baseUniqueId = System.nanoTime(); // Use nanoTime for finer granularity
                            int counter = 0;
                            ArrayList<BatchArrayList> batchList1 = new ArrayList<>();
                            batchList1.clear();
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setSalesNumber(batchModel.get(k).getSalesNumber());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRetType(item_list.get(i).getRetType());
                                list.setTransType(batchModel.get(k).getPageRetType());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setWeighingItem(batchModel.get(k).getWeighingItem());
                                list.setSlbSalId("0");
                                // Generate a unique numeric ID
                                long uniqueId = baseUniqueId + counter++; // Increment the counter for each loop iteration
                                list.setSalId(String.valueOf(uniqueId));
                                list.setRequestNumber("");
                                list.setDelQty("0");
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setReqId("");
                                batchList1.add(list);
                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertOpenAllBatchDatas(dbOuter, batchList1);
                            if(pkeybatch > 0) {
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = BadStockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = StockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    }
                                }
                            }
                        }else if ((!(item_list.get(i).getRetType()==null) && item_list.get(i).getRetType().equals("RE")) && (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR"))){
                            batchList.clear();
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempRestrictedReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
                                list.setBatch_Date(batchModel.get(k).getBatch_Date());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setSalesNumber(batchModel.get(k).getSalesNumber());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setRetType(item_list.get(i).getRetType());
                                list.setTransType(batchModel.get(k).getPageRetType());
                                list.setSlbSalId(batchModel.get(k).getSlbSalId());
                                list.setSalId(batchModel.get(k).getSalId());
                                list.setInvoiceNumber(batchModel.get(k).getInvoiceNumber());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRequestNumber("");
//                            int retQty = Integer.parseInt(batchModel.get(k).getBatchQty());
//                            int reqQty = Integer.parseInt(batchModel.get(k).getDelQty());
//                            int diffReqQty = reqQty - retQty;
                                list.setDelQty(batchModel.get(k).getDelQty());
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setRequestNumber(batchModel.get(k).getRequestNumber());
                                list.setWeighingItem(batchModel.get(k).getWeighingItem());
                                list.setReqId("");
                                batchList.add(list);
                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertResReturnAllBatchDatas(dbOuter, batchList);
                            if(pkeybatch > 0){
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = BadStockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = StockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    }
                                }
                            }
                        }else if ((!(item_list.get(i).getRetType()==null) && item_list.get(i).getRetType().equals("SC")) && (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR"))){
                            batchList.clear();
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempScheduledReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            // Initialize a counter for unique IDs
                            long baseUniqueId = System.nanoTime(); // Use nanoTime for finer granularity
                            int counter = 0;
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
//                            list.setBatch_Date(batchModel.get(k).getBatch_Date());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setInvoiceNumber(batchModel.get(k).getInvoiceNumber());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setRetType(item_list.get(i).getRetType());
                                list.setTransType(batchModel.get(k).getPageRetType());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRequestNumber(batchModel.get(k).getRequestNumber());
                                list.setSlbSalId(batchModel.get(k).getSlbSalId());
                                if(batchModel.get(k).getSalId().equals("0")){
                                    // Generate a unique numeric ID
                                    long uniqueId = baseUniqueId + counter++; // Increment the counter for each loop iteration
                                    list.setSalId(String.valueOf(uniqueId));
                                }else {
                                    list.setSalId(batchModel.get(k).getSalId());
                                }
                                list.setDelQty("0");
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setReqId("");
                                batchList.add(list);

                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertResAllBatchDatas(dbOuter, batchList);
                            if(pkeybatch > 0) {
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                            int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                            BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                            int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                            StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(),batchList2.get(k).getSpec());
                                        }
                                    }
                                }
                            }
                        }
                        if ((item_list.get(i).getRetType().equals("RE") && item_list.get(i).getTransactionType().equals("BBFGR")) || (item_list.get(i).getRetType().equals("RE") && item_list.get(i).getTransactionType().equals("BBFBR"))) {
                            batchList.clear();
                            ArrayList<BatchArrayList> batchModel = new ArrayList<>();
                            batchModel = TempBuyBackReturnBatchTableAdapter.getAllBatchData(dbOuter, item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                            for (int k = 0; k < batchModel.size(); k++) {
                                BatchArrayList list = new BatchArrayList();
                                list.setBatch_Code(batchModel.get(k).getBatch_Code());
                                list.setBatch_Date(batchModel.get(k).getBatch_Date());
                                DateTimeModel model2 = new DateTimeModel();
                                model2.setValue(batchModel.get(k).getBatch_Date());
                                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_3);
                                String expdate = DateTimeUtils.parseTwoDateFormats(model2);
                                list.setBatch_Date(expdate);
                                list.setBatchQty(batchModel.get(k).getBatchQty());
                                list.setBatch_Uom(batchModel.get(k).getBatch_Uom());
                                list.setItemId(batchModel.get(k).getItemId());
                                list.setCusID(batchModel.get(k).getCusID());
                                list.setSalesNumber(batchModel.get(k).getSalesNumber());
                                list.setPageRetType(batchModel.get(k).getPageRetType());
                                list.setRetType("RE");
                                list.setTransType(batchModel.get(k).getRetType());
                                list.setSlbSalId(batchModel.get(k).getSlbSalId());
                                list.setSalId(batchModel.get(k).getSalId());
                                list.setInvoiceNumber(batchModel.get(k).getInvoiceNumber());
                                list.setCld_clr_id(String.valueOf(pKey));
                                list.setRequestNumber("");
                                int retQty = Integer.parseInt(batchModel.get(k).getBatchQty());
                                int reqQty = Integer.parseInt(batchModel.get(k).getDelQty());
                                int diffReqQty = reqQty - retQty;
                                list.setDelQty(String.valueOf(diffReqQty));
                                list.setSpec(batchModel.get(k).getSpec());
                                list.setIsChecked(batchModel.get(k).getIsChecked());
                                list.setReqId("");
                                list.setPrmId(batchModel.get(k).getPrmId());
                                list.setWeighingItem(batchModel.get(k).getWeighingItem());
                                batchList.add(list);
                            }
                            int pkeybatch = ReturnBatchDataTableAdapter.insertResBBFAllBatchDatas(dbOuter, batchList);
                            if(pkeybatch > 0){
                                batchList2.clear();
                                batchList2 = ReturnBatchDataTableAdapter.getAllBatchData(dbOuter, String.valueOf(pKey),item_list.get(i).getCld_itm_id(),item_list.get(i).getTransactionType());
                                for (int k = 0; k < batchList2.size(); k++) {
                                    if (batchList2.get(k).getPageRetType().equals("BR") || batchList2.get(k).getPageRetType().equals("BBFBR")) {
                                        int batchBad = BadStockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batchBad == 0) {
                                            BadStockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        }else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = BadStockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = BadStockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                BadStockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    } else {
                                        int batch = StockBatchTableAdapter.IsBatchExists(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                                        if (batch == 0) {
                                            StockBatchTableAdapter.insertAllResBatchData(dbOuter, batchList2.get(k));
                                        } else {
                                            if(batchList2.get(k).getWeighingItem().equals("N")) {
                                                int batchQty = StockBatchTableAdapter.getBatchQty(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }else {
                                                double batchQty = StockBatchTableAdapter.getBatchQtyD(dbOuter, batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                                double totalQty = batchQty + Double.parseDouble(batchList2.get(k).getBatchQty());
                                                StockBatchTableAdapter.updateBatchQtyOp(dbOuter, batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getSpec());
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    //batch change end
                }
                String cusType = CustomerTableAdapter.getCustomerType(dbOuter, customerId);

                if (cusType.equals("CR") || (cusType.equals("TC") && invamt1 != Double.parseDouble(amount))) {

                    if (invamt1 != 0.0 && paytypenew.equals("CR") ) {
                        ArCollectionMasterModel armodel = new ArCollectionMasterModel();
                        Double Bal = invamt1 - Double.parseDouble(amount);
                        Double allocated = 0.0;
                        armodel.setCusID(customerId);
                        armodel.setInvBalance(String.valueOf(Bal));
                        armodel.setInvTotalAmt(String.valueOf(invamt1));
                        armodel.setPdcAmount("0.00");
                        armodel.setInvNumber(salnumber);
                        armodel.setInvId(transactionId + pKey);
                        armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_3));
                        ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(dbOuter, armodel);
                    }
                }

                if (OrderID > 0) {
                    Double Orderamount = 0.0;
                    Orderamount=Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter, customerId,String.valueOf(OrderID)));
                    //Orderamount = invamt1;
                    if (Orderamount > 0) {
                        CusOrderAmtTableAdapter.updateOrderAmount(dbOuter, customer_id, -Orderamount);
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter, String.valueOf(OrderID), "Y");
                    String Deliverystatus = "";
                    if (getOrderDeliveryQtychange(dbOuter, String.valueOf(OrderID))) {

                        Deliverystatus = "PD";
                    } else {
                        Deliverystatus = "FD";
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateNotDeliveredtoDelivered(dbOuter, String.valueOf(OrderID), Deliverystatus);
                }

                ScheduledReturnTableAdapter.updateStatusForTransaction(dbOuter, customerId);
                //LineItemDiscTableAdapter.deletePromoRangeData();
                //AssignmentQtyTableAdapter.deletetempAssignmentData();
                QualificationQtyTableAdapter.deletetempAssignmentData(dbOuter);
//            String  = CustomerTableAdapter.getSingleCustomerType(customerId);
                String msg = "";
                if (cusType.equals("CS")) {
                    if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                    }else {
                        msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                    }

                } else {
                    if (cusType.equals("CR")) {

                        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                        }else {
                            msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                        }
                    } else {
                        if (invamt1 == Double.parseDouble(amount)) {
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            }else {
                                msg = getResources().getString(R.string.Cash_Invoice_created_successfully_Do_you_want_to_share_print);
                            }
                        } else {
                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_pdf);
                            }else {
                                msg = getResources().getString(R.string.Credit_Invoice_created_successfully_Do_you_want_to_share_print);
                            }

                        }
                    }
                }


                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetails(dbOuter);
                AssignmentQtyTableAdapter.deletetempAssignmentData(dbOuter);

                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getRestrictedPromotiondetails(dbOuter);
                LineItemDiscTableAdapter.deletePromoRangeData(dbOuter);
                if(isRbItem()  || Assign_list.size()>0 || LineItem_list.size()>0){
                    shouldUpload = true;
                }
                else {
                    shouldFinish = true;
                    TempOpenReturnBatchTableAdapter.deleteTempTable(dbOuter);
                    TempRestrictedReturnBatchTableAdapter.deleteTempTable(dbOuter);
                    TempScheduledReturnBatchTableAdapter.deleteTempTableBatch(dbOuter);
                    TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch(dbOuter);
                    SalesTransactionHeaderTableAdapter.deletetrxnhdr(dbOuter);
                    SalesTransactionDetailTableAdapter.deletetrxndetail(dbOuter);
                }
            }
            dbOuter.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
            android.util.Log.e("InvoiceConfirmation", "Transaction failed", e);
        } finally {
            if (dbOuter.inTransaction()) {
                dbOuter.endTransaction();
            }
        }

        if (shouldUpload) {
            uploadSalesData();
        } else if (shouldFinish) {
            Intent intent = new Intent("endSummary");
            intent.setPackage(getPackageName());
            sendBroadcast(intent);

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
            // ActivityCollector.finishAll();
            finish();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }



    }

    private void saveDataToTablewithoutAttach() {
        CollectionHeaderDataModel data = new CollectionHeaderDataModel();

        data.setOtherAttachImage("");
        data.setAttachType("");

        String invoiceNumber;
        invoiceNumber = SalesTransactionHeaderTableAdapter.getInvoiceNumber();
        OrderARInvoiceImageAndPdfTableAdapter.insertNewCollectionHeader(data, invoiceNumber);

    }
    private Bitmap decodeBase64ToBitmap(String encodedImage) {
        byte[] decodedBytes = Base64.decode(encodedImage, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }

    @Override
    public void saveReceptWithoutImageAttach(String cus_id, String imgReceipt, String imgReceipt2, String Amount, String paymenttype, String transaction_id1, String IsImageSet) {
        Bitmap receiptImageBitmap = null,receiptImageBitmap2 = null;
        String Comment="";
        String lponum="";
        saveDataToTablewithoutAttach();
        Bitmap img=null;
        if (imgReceipt!="") {
            receiptImageBitmap = decodeBase64ToBitmap(imgReceipt);
        }
        if (imgReceipt2!="") {
            receiptImageBitmap2 = decodeBase64ToBitmap(imgReceipt);
        }
        saveToDb(Comment,lponum,Amount,img, receiptImageBitmap,receiptImageBitmap2,transaction_id,customer_id,"","","");

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelRestrictedPromoCheckTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // if (response.contains("Success")) {
                // progressBar.dismiss();
                showAlertDialog("Alert", response, "OK", "", "");

                //return;
                //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.For_Restricted_Promotion_Internet_should_be_there), getResources().getString(R.string.ok), "", "Restricted_Promotion");

            }
            else {
                try {
                    //   progressBar.dismiss();
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelRestrictedPromoCheckJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        try
                        {
                            String promoJson = "{\"result\":" + res[0] + "}";
                            String[][] resNew = CustomVolleyRequest.returnResponse(promoJson, Constants.SelRestrictedPromoCheckJson,
                                    Constants.JSON_ARRAY_BATCH);
                            for (int j = 0; j < res.length; j++) {
                                //BatchArrayList model1 = new BatchArrayList();
                                //model1.setDspSerialId(resNew[j][9]);
                                // model1.setDspDetailId(resNew[j][1]);
                                String prm_ID_new = res[j][0].toString();
                                String Value_new = res[j][1].toString();
                                Double val_new = Double.parseDouble(Value_new);
                                Double prm_val_new = Double.parseDouble(Prm_Value);
                                //   Double prm_val_new = 0.00;
                                //   Double val_new = 0.00;


//                          if (hasDecimal(val_new)) {
//                              // decimal exists
//                          }
//                          if (!hasDecimal(val_new)) {
//                              // no decimal
//                          }
                                try {
                                    String jsonStr = values[2];
                                    String comparePrmId = prm_ID_new;   // the prm_ID you want to match

                                    JSONArray jsonArray = new JSONArray(jsonStr);

                                    String resultValue = null;

                                    for (int i = 0; i < jsonArray.length(); i++) {
                                        JSONObject obj = jsonArray.getJSONObject(i);

                                        if (comparePrmId.equals(obj.getString("prm_ID"))) {
                                            resultValue = obj.getString("Value");
                                            break;
                                        }
                                    }
                                    prm_val_new=Double.parseDouble(resultValue);

                                }
                                catch (Exception ex)
                                {

                                }

                                if (prm_val_new > val_new) {
                                    RestrictedPromtionCheckFragment creditDialog = new RestrictedPromtionCheckFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("prm_ID", prm_ID_new);
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("enter_value", String.valueOf(prm_val_new));
                                    bundle.putString("avail_value", String.valueOf(val_new));
                                    bundle.putString("Pageno","0");

                                    creditDialog.setArguments(bundle);
                                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                    return;
                                } else
                                {
                                    int isReturnApproval = ScheduledReturnTableAdapter.isPending(customer_id);
                                    if (isReturnApproval <= 0) {
//                                        if (languageManager.getLang().equals("en")) {
                                            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
//                                        } else {
//                                            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "proceedA");
//                                        }
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.There_is_pending_data_in_approval), getResources().getString(R.string.ok),
                                                "", "");
                                    }
                                }
                            }


                        }
                        catch (Exception ex)
                        {

                        }





                    }
                    else {
                        showAlertDialog("Alert", response, "OK", "", "");
                        //return;
                    }
                }catch (Exception e) {
                    e.printStackTrace();


                }
            }
        }
        if (tag == OverrideOnlineApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Approval_Not_Send_Successfully), getString(R.string.ok), "", "login");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OverrideOnlineApprovalJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success"))
                        {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            CustomerCreditLimitApprovalFragmentNew creditApprovalDialog = new CustomerCreditLimitApprovalFragmentNew();
                            String OverrideType= String.valueOf(supplementary);
                            cancelOverride= res[0][3];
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
                        showAlertDialog(getResources().getString(R.string.error), getResources().getString(R.string.an_error_occured_while_sending_data_to_backend), getResources().getString(R.string.ok), "", OverrideOnlineApprovalTag);
                    }
                }catch (Exception e) {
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
        else if(tag == salesInsertTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                TempOpenReturnBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                SalesTransactionDetailTableAdapter.deletetrxndetail();
                Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                //  ActivityCollector.finishAll();
                finish();

                //  showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.Sales_details_upload_failed_please_try_again), getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.salesInsertTag);

            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.salesInsertJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][0].equals("0")) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        TempOpenReturnBatchTableAdapter.deleteTempTable();
                        TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                        TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                        TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                        SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                        SalesTransactionDetailTableAdapter.deletetrxndetail();
                        Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                        finish();

                        // showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.Sales_details_upload_failed_please_try_again), getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.salesInsertTag);

                    } else {
                        InvoiceHeaderTableAdapter.updateUploadStatus((int) supplementary);
                        ReturnBatchDataTableAdapter.updateUploadStatus((int) supplementary);
                        Intent intent = new Intent("endSummary");
                        intent.setPackage(getPackageName());
                        sendBroadcast(intent);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }


                        uploadSalesData();

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("sales insertion php called : " + Constants.salesInsertPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
        else if (tag == GetCouponSecurityHeaderTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                CouponSecurityHeaderTableAdapter.deleteCustomerData();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                getRtnBottleDetailData();


            } else {
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    CouponSecurityHeaderTableAdapter.insertData(String.valueOf(resultArray));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                getRtnBottleDetailData();
            }
        }
        else if (tag == GetCouponSecurityDetailsTag) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                CouponSecurityDetailTableAdapter.deleteCustomerData();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                ProceedToNextProcess();

            } else {
                CouponSecurityDetailTableAdapter.deleteCustomerData();
                try {
                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    CouponSecurityDetailTableAdapter.insertData(String.valueOf(resultArray));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    ProceedToNextProcess();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.OverrideOnlineApprovalTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.OverrideOnlineApprovalTag);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.OverrideOnlineApprovalTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if (tag == Constants.salesInsertTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),Constants.salesInsertTag);
            if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.salesInsertTag);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if (tag == GetCouponSecurityHeaderTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityHeaderTag);

            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        else if (tag == GetCouponSecurityDetailsTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityDetailsTag);

            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == SelRestrictedPromoCheckTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok),"", Constants.SelRestrictedPromoCheckTag);


        }

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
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


        Double totalinvamt = Double.parseDouble(stvSalesSubTotal.trim()) +
                Double.parseDouble(stvGrSubTotal.trim()) +
                Double.parseDouble(stvBrSubToatl.trim());
        tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);

        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        SalesTransactionHeaderTableAdapter.updateCreditlimitOverrideData("", "", overridetype);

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

    }

    @Override
    public void CollectionContinue(String cus_id, String key, String pass, String overridetype,String ooa_id) {

        SalesTransactionHeaderTableAdapter.updateOOA_ID(ooa_id);

        /*if(overridetype.equals("Credit Days"))
            overridetype="CreditDays";commented by ARYA Combine Override Approvals*/
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        Double totalinvamt = Double.parseDouble(stvSalesSubTotal.trim()) +
                Double.parseDouble(stvGrSubTotal.trim()) +
                Double.parseDouble(stvBrSubToatl.trim());
        String tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
        Double totalinvamtnew = Double.parseDouble(tot);
        Double totalinvamttopaid = Double.parseDouble(tot);

        if (payment_type.equals("CR")) {
            CustomerDataModel cusData = CustomerTableAdapter.getInvoiceData(customer_id);
            if (cusData.getRcs_CusType().equals("CR")) {
                creditCustomerChecking();
            }
            else if (cusData.getRcs_CusType().equals("TC")) {
                if(payment_type.equals("CR")){
                    creditCustomerChecking();

                }else {
                    cashCustomerFragmentChecking(totalinvamttopaid.toString());
                }
            }

        } else {
            if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                        "", "amountZero");
            } else {
                cashCustomerFragmentChecking(totalinvamttopaid.toString());
            }
        }
    }


    private void creditCustomerChecking() {
        if(isRbItem()){
            int RBcount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
            if (RBcount > 0) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                }
                Intent intent = new Intent(InvoiceSummaryActivity.this, ReturnEmptyBottlesSalesInvoiceActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("couponid","");
                intent.putExtra("count", "");
                intent.putExtra("couponName","");
                intent.putExtra("couponImage","");
                intent.putExtra("Qty", "");
                intent.putExtra("invoiceAmt", "0.0");
                intent.putExtra("paymentType", payment_type);
                startActivity(intent);
            }
            else
            {
                if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("N")) {
                    String Comment = "";
                    String lponum = "";
                    String Amount = "0.00";
                    Bitmap img = null;
                    Bitmap imgReceipt = null;
                    Bitmap imgReceipt2 = null;
                    saveDataToTablewithoutAttach();
                    saveToDb(Comment, lponum, Amount, img, imgReceipt, imgReceipt2, transaction_id, customer_id, OverrideTypeNew, "", "");


                } else if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("Y")) {
                    Boolean Issales = SalesTransactionDetailTableAdapter.IsSalesdataexist();
                    if (!Issales) {
                        String Comment = "";
                        String lponum = "";
                        String Amount = "0.00";
                        Bitmap img = null;
                        Bitmap imgReceipt = null;
                        Bitmap imgReceipt2 = null;
                        saveDataToTablewithoutAttach();
                        saveToDb(Comment, lponum, Amount, img, imgReceipt, imgReceipt2, transaction_id, customer_id, OverrideTypeNew, "", "");

                    } else {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                            registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                        } else {
                            registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                        }
                        Intent intent = new Intent(InvoiceSummaryActivity.this, InvoiceConfirmationActivity.class);
                        intent.putExtra("isImageSet", "N");
                        intent.putExtra("amount", "0.00");
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("pass", "");
                        intent.putExtra("overridetype", "");
                        intent.putExtra("key", "");
                        startActivity(intent);
                        //finish();
                    }
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                    }
                    Intent intent = new Intent(InvoiceSummaryActivity.this, InvoiceConfirmationActivity.class);
                    intent.putExtra("isImageSet", "N");
                    intent.putExtra("amount", "0.00");
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("pass", "");
                    intent.putExtra("overridetype", "");
                    intent.putExtra("key", "");
                    startActivity(intent);
                    //finish();
                }

            }
        }
        else {
            if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("N")) {
                String Comment = "";
                String lponum = "";
                String Amount = "0.00";
                Bitmap img = null;
                Bitmap imgReceipt = null;
                Bitmap imgReceipt2 = null;
                saveDataToTablewithoutAttach();
                saveToDb(Comment, lponum, Amount, img, imgReceipt, imgReceipt2, transaction_id, customer_id, OverrideTypeNew, "", "");
            } else if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("Y")) {
                Boolean Issales = SalesTransactionDetailTableAdapter.IsSalesdataexist();
                if (!Issales) {
                    String Comment = "";
                    String lponum = "";
                    String Amount = "0.00";
                    Bitmap img = null;
                    Bitmap imgReceipt = null;
                    Bitmap imgReceipt2 = null;
                    saveDataToTablewithoutAttach();
                    saveToDb(Comment, lponum, Amount, img, imgReceipt, imgReceipt2, transaction_id, customer_id, OverrideTypeNew, "", "");
                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                    }
                    Intent intent = new Intent(InvoiceSummaryActivity.this, InvoiceConfirmationActivity.class);
                    intent.putExtra("isImageSet", "N");
                    intent.putExtra("amount", "0.00");
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("pass", "");
                    intent.putExtra("overridetype", "");
                    intent.putExtra("key", "");
                    startActivity(intent);
                    //finish();
                }
            } else {

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                }
                Intent intent = new Intent(InvoiceSummaryActivity.this, InvoiceConfirmationActivity.class);
                intent.putExtra("isImageSet", "N");
                intent.putExtra("amount", "0.00");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("pass", "");
                intent.putExtra("overridetype", "");
                intent.putExtra("key", "");
                startActivity(intent);
                //finish();
            }
        }
    }

    @Override
    public void garceAlert(String cus_id,String key,String pass,String overridetype,String totalinvamtnew,String cuscreditdays,String creditlimitdays,String usedcreditlimit,String  cuscreditlimit,String  creditlimit,String  orderamt,String  totalinvamttopaid) {
        String appOverride =ApprovalOverRide(Double.parseDouble( totalinvamtnew), Long.parseLong( cuscreditdays), Long.parseLong(creditlimitdays), Double.parseDouble( usedcreditlimit), Double.parseDouble( cuscreditlimit), Double.parseDouble(creditlimit), Double.parseDouble( orderamt),Double.parseDouble( totalinvamttopaid));
        OverrideTypeNew=appOverride;
        if (!appOverride.equals("")){
            CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("customer_id", customer_id);
            bundle.putString("feature_name", appOverride);
            bundle.putString("orderType", "");
            creditDialog.setArguments(bundle);
            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
            return;}
        else
        {
            if (payment_type.equals("CR")) {
                CustomerDataModel cusDSendCreditApprovalata = CustomerTableAdapter.getInvoiceData(customer_id);
                CustomerDataModel cusData = CustomerTableAdapter.getInvoiceData(customer_id);
                if (cusData.getRcs_CusType().equals("CR")) {
                    creditCustomerChecking();
                } else if (cusData.getRcs_CusType().equals("TC")) {
                    if(payment_type.equals("CR")){
                        creditCustomerChecking();
                    }else {
                        cashCustomerFragmentChecking(totalinvamttopaid.toString());
                    }
                }

            } else {
                if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                            "", "amountZero");
                } else {
                    cashCustomerFragmentChecking(totalinvamttopaid.toString());
                }
            }
        }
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


    public String ApprovalOverRide(Double totalinvamtnew, long cuscreditdays, long creditlimitdays, double usedcreditlimit, double cuscreditlimit, double creditlimit, double orderamt,double totalinvamttopaid) {
        String apprVariables ="";

        if (cusData.getRcs_CusType().equals("TC")) {
            if (totalinvamtnew > 0.0) {
                if (!getTotalInvoiceCount()) {
//                                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.invoice_count_exceeded), getResources().getString(R.string.ok),
//                                                        "", "");
//                                                return;
                    apprVariables += "Invoice Count";
//                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("customer_id", customer_id);
//                    bundle.putString("feature_name", "Invoice Count");
//                    bundle.putString("orderType", "");
//                    creditDialog.setArguments(bundle);
//                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                    return;
                }
            }

        }
        if (totalinvamtnew > 0.0) {
            if (!LoginSharedPref.getRouteType().equals("DL")) {
//                if (CheckDueDays(cuscreditdays)) {
//                    long pending = creditlimitdays - CreditDaysBetween;
//                    if (CreditDaysBetween > cuscreditdays && creditlimitdays - CreditDaysBetween > 0) {
//                        String message =getString(R.string.credit_days) + cuscreditdays +
//                                getString(R.string.Exceeded_Your_have_pending) + pending + getString(R.string.grace_days);
//
////                                                    showAlertDialog("Alert", message, getResources().getString(R.string.yes), "", "creditdaysproceed");
//                        CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
//                        Bundle bundle = new Bundle();
//                        bundle.putString("customer_id", customer_id);
//                        bundle.putString("feature_name", "CreditDays");
//                        bundle.putString("message", message);
//                        creditDialog.setArguments(bundle);
//                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                        return;
//
//
//                    }
//                } discuss Arya

                if (CheckDueDays(creditlimitdays)) {
                    if (!apprVariables.isEmpty()) apprVariables += ", ";
                    apprVariables += "CreditDays";
//                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("customer_id", customer_id);
//                    bundle.putString("feature_name", "CreditDays");
//                    bundle.putString("orderType", "");
//                    creditDialog.setArguments(bundle);
//                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                    return;
                }
//                if (usedcreditlimit > cuscreditlimit && creditlimit - usedcreditlimit > 0) {
//                    double pending = creditlimit - usedcreditlimit;
//                    String message = getString(R.string.credit_limit) + cuscreditlimit +
//                            getString(R.string.Exceeded_Your_have_pending) + pending + getString(R.string.in_Grace_Limit);
////                                                    showAlertDialog("Alert", message, getResources().getString(R.string.yes), getResources().getString(R.string.no), "creditdaysproceed");
////                    CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
////                    Bundle bundle = new Bundle();
////                    bundle.putString("customer_id", customer_id);
////                    bundle.putString("feature_name", "CreditLimit");
////                    bundle.putString("message", message);
////                    creditDialog.setArguments(bundle);
////                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
////                    return;
//                } discuss Arya


                if (creditlimit < usedcreditlimit + orderamt) {

                    if (!apprVariables.isEmpty()) apprVariables += ", ";
                    apprVariables += "CreditLimit";
//                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("customer_id", customer_id);
//                    bundle.putString("feature_name", "CreditLimit");
//                    bundle.putString("orderType", "");
//                    creditDialog.setArguments(bundle);
//                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                    return;
                }
            }

        }

        return apprVariables;
    }
    public Boolean isRbItem() {

        for (int i = 0; i < summaryList.size(); i++) {
            if ((summaryList.get(i).getIsRbItem().equals("Y"))) {
                return true;
            }
        }
        return false;

    }
    public void uploadSalesData() {
        String geoCode = "";
        String geoName = "";
        String type = "";
        String platform = "App";// "Android" + versionLabeling;
        String jsonRetBatch = "";
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            ArrayList<SalesHeaderDataModel> salesHeaderDataModels = new ArrayList<>();
            salesHeaderDataModels.addAll(InvoiceHeaderTableAdapter.getNotUploadData());
            progressBar.setDescription(getResources().getString(R.string.Syncing_sales));
            if (salesHeaderDataModels.size() != 0) {
                SalesHeaderDataModel model = salesHeaderDataModels.get(0);
                String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(model.getTransactionID());
                if (cseID.length() == 0) {
                    cseID = "0";
                }
                //CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(model.getCusId());
                String jsonArray = createSalesDetailJson(String.valueOf(model.getpKey()));
                String jsonApprovalIdArray = createApprovalIdDetailJson(String.valueOf(model.getpKey()));
                String jsonArrayQual = createPromotionDetailQualificationJsonSL(String.valueOf(model.getpKey()));
                String jsonArrayAssign = createPromotionDetailAssignmentJsonSL(String.valueOf(model.getpKey()));
                String jsonArrayBBF = createReturnFreeDetailJson(String.valueOf(model.getpKey()));
                String jsonPrintStatus = createPrintingStatusJson(String.valueOf(model.getpKey()), cseID);
                String jsonArrayFgDetail = createPromotionDetailFGJsonSL(String.valueOf(model.getpKey()));
                String jsonArrayFgValueDetail = createFGValueJsonSL(String.valueOf(model.getpKey()));
                String securityDepoJson="[]";
                String jsonArrayRestrictedPromoDataDetail = createRestrictedPromoJsonSL(String.valueOf(model.getpKey()),model.getCusId(),cusData.getCsh_id());
                if(CustomerTableAdapter.getIsCashDeposit(model.getCusId()).equals("Y")){
                    securityDepoJson = getSecurityDeposit();
                }


                try {
                    // Create a combined JSON array to hold data from both methods
                    JSONArray combinedArray = new JSONArray();

                    // Get JSON data from open return batch details if available
                    String openRetnBatchData = createOpenRetnBatchDetailJson(String.valueOf(model.getpKey()));
                    if (openRetnBatchData != null && !openRetnBatchData.isEmpty()) {
                        JSONArray openRetnBatchArray = new JSONArray(openRetnBatchData);
                        for (int i = 0; i < openRetnBatchArray.length(); i++) {
                            combinedArray.put(openRetnBatchArray.getJSONObject(i));
                        }
                    }

                    // Get JSON data from sales batch details if available
                    String salesBatchData = createSalesBatchDetailJson(String.valueOf(model.getpKey()));
                    if (salesBatchData != null && !salesBatchData.isEmpty()) {
                        JSONArray salesBatchArray = new JSONArray(salesBatchData);
                        for (int i = 0; i < salesBatchArray.length(); i++) {
                            combinedArray.put(salesBatchArray.getJSONObject(i));
                        }
                    }

                    // Convert combined array to a string for uploading
                    jsonRetBatch = combinedArray.toString();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                String Comment = model.getRemarks();
                String receiptImg = "";
                if (model.getImgCashReceipt() != null) {
                    receiptImg = model.getImgCashReceipt();
                }
                String receiptImg2 = "";
                if (model.getImgCashReceipt2() != null) {
                    receiptImg2 = model.getImgCashReceipt2();
                }
                if (model.getGeoCode() != null) {
                    geoCode = model.getGeoCode();
                }
                if (model.getGeoName() != null) {
                    geoName = model.getGeoName();
                }
                String voidflag = "N";
                String voiduser = "";
                String voidtime = "";
                String voidmode = "";
                String voidplatform = "";
                String mustSellTransId = "";
                String conversionFactor = "0";
                String transactionAmt = "0";
                String InvType = "";
                if (!model.getConversionFactor().equals("") || model.getConversionFactor() == null) {
                    conversionFactor = model.getConversionFactor();
                }
                if (!model.getTransactionAmt().equals("") || model.getTransactionAmt() == null) {
//                transactionAmt=model.getTransactionAmt();
                    transactionAmt = model.getTransactionAmt().replace(",", "");
                }
                if (model.getVoidFlag().equals("1")) {
                    voidflag = "Y";
                    voiduser = LoginSharedPref.getUsrId();
                    voidtime = model.getVoidDate();
                    voidmode = "Offline";
                    voidplatform = "App";
                } else {
                    voidflag = "N";
                    voiduser = "";
                    voidtime = "";
                    voidmode = "";
                    voidplatform = "";
                }
                String paytype = "";
                if (model.getPayment_type().equals("CR")) {
                    paytype = "CR";
                } else {
                    paytype = "CS";
                }
                if (model.getMust_sell_transId() == null) {
                    mustSellTransId = "";
                } else {
                    mustSellTransId = model.getMust_sell_transId();
                }
                if (model.getInvType() == null) {
                    InvType = "SL";
                } else if (model.getInvType().equals("GBR")) {
                    InvType = "GBR";
                } else if (model.getInvType().equals("GR")) {
                    InvType = "GR";
                } else if (model.getInvType().equals("BR")) {
                    InvType = "BR";
                }
                String signatureImg = "";
                if (model.getSignature() != null) {
                    signatureImg = model.getSignature();
                }
                Log.d("signaturehere", signatureImg);


                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.salesInsertPHP)
                        .setKeys(Constants.salesInsertRequestKeys)
                        .setValues(new String[]{
                                model.getCusId(),
                                Comment,
                                LoginSharedPref.getRouteId(),
                                LoginSharedPref.getUsrId(),
                                model.getCreatedDateTime(),
                                jsonArray,
                                model.getSaleNumber(),
//                            model.getSubTotal().toString(),
                                String.valueOf(Double.parseDouble(model.getTotalSalesAmt().toString()) +
                                        Double.parseDouble(model.getTotalGoodReturnAmt().toString()) +
                                        Double.parseDouble(model.getTotalBadReturnAmt().toString()) -
                                        Double.parseDouble(model.getTotalDiscountAmt().toString())),
                                model.getVat().toString(),
                                //model.getTotalSalesAmt().toString(),
                                platform,
                                cseID,
                                StartEndDayProcessSharedPref.getUdpId(),
                                "Offline",//model.getMode(),
                                geoCode,
                                geoName,
                                model.getTotalSalesAmt().toString(),
                                String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", model.getTotalInvoiceAmt()),
                                model.getTotalGoodReturnAmt().toString(),
                                model.getTotalBadReturnAmt().toString(),
                                model.getTotalFreeSampleAmt().toString(),
                                model.getTotalPaidAmt().toString(),
                                //cusData.getRcs_CusType(),
                                paytype,
                                // model.getSignature(),
                                signatureImg,
                                jsonArrayQual,
                                jsonArrayAssign,
                                model.getTotalDiscountAmt().toString(),
                                //String.valueOf(Double.parseDouble(model.getSubTotal().toString())+Double.parseDouble(model.getTotalDiscountAmt().toString())),
                                String.valueOf(Double.parseDouble(model.getTotalSalesAmt().toString()) +
                                        Double.parseDouble(model.getTotalGoodReturnAmt().toString()) +
                                        Double.parseDouble(model.getTotalBadReturnAmt().toString())),
                                jsonArrayBBF,
                                model.getOrd_ID().toString(),
                                model.getPayment_type(),
                                receiptImg,
                                voidmode,
                                voidtime,
                                model.getCreditlimitkey(), model.getCreditlimitpass(), model.getKey(), model.getPass(), model.getVoidkey(), model.getVoidpass(), voidflag, voiduser, voidplatform, model.getAltinvnumber(), jsonPrintStatus, model.getFgseperate(), model.getDelivery_status(), model.getScheduledRequestNumber(), receiptImg2,
                                getString(R.string.datakey), mustSellTransId, model.getLPO_NUMBER(), jsonArrayFgDetail, jsonRetBatch, LoginSharedPref.getRotCompanyCode(), model.getOverridetype(), LoginSharedPref.getBaseCurrency(), conversionFactor,
                                model.getTransactionCurrency(), transactionAmt, InvType, jsonArrayFgValueDetail, getItemDetail(), securityDepoJson,jsonArrayRestrictedPromoDataDetail,cusData.getCsh_id(),model.getDelNoteInvoiceType(),jsonApprovalIdArray})

                        .setTag(salesInsertTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(true)
                        .setExcludePrinting("sal_Signature,Reciept")
                        .setSupplementary(model.getpKey())
                        .start();

            } else {
                TempOpenReturnBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                SalesTransactionDetailTableAdapter.deletetrxndetail();
                Toast.makeText(this, getResources().getString(R.string.Invoice_added_successfully), Toast.LENGTH_SHORT).show();
                //  ActivityCollector.finishAll();
                finish();

            }
        }
        else {
            Assign_list.clear();
            Assign_list = AssignmentQtyTableAdapter.getRestrictedPromotiondetails();
//            if (languageManager.getLang().equals("en")) {
                if(Assign_list.size()>0)
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_restricted_promotion),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "salesInsert");
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "salesInsert");
                }
//            } else {
//                if(Assign_list.size()>0)
//                {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_restricted_promotion),
//                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "salesInsert");
//                }
//                else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
//                            getResources().getString(R.string.Discard), getResources().getString(R.string.try_again), "salesInsertA");
//                }
//            }
        }

    }
    private String createSalesDetailJson(String clrId) {
        ArrayList<SalesDetailDataModel> data = InvoiceDetailTableAdapter.getSalesDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                Double lRtnPrice = 0.00,hRtnPrice = 0.00;
                obj.put("sld_itm_ID", data.get(i).getCld_itm_id());
                //obj.put("sld_HigherQty", data.get(i).getCaseQty());
                //obj.put("sld_LowerQty", data.get(i).getPieceQty());
                if(data.get(i).getSelectedHigherUom().equals("0"))
                {
                    obj.put("sld_HigherQty", "0");
                }
                else {
                    obj.put("sld_HigherQty", data.get(i).getCaseQty());
                }
                if(data.get(i).getSelectedLowerUom().equals("0"))
                {
                    obj.put("sld_LowerQty", "0");
                }
                else {
                    obj.put("sld_LowerQty", data.get(i).getPieceQty());
                }
                obj.put("sld_HigherPrice", data.get(i).getCasePrice());
                obj.put("sld_LowerPrice", data.get(i).getPiecePrice());
                obj.put("sld_HigherUOM", data.get(i).getSelectedHigherUom());
                obj.put("sld_LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("sld_ReasonID", data.get(i).getRsn_id());
                if(data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")){
                    obj.put("sld_LineTotal", "-"+data.get(i).getLineTotal());
                }
                else {
                    obj.put("sld_LineTotal", data.get(i).getLineTotal());
                }

                obj.put("sld_TransType", data.get(i).getTransactionType());
                obj.put("sld_TotalQty", data.get(i).getOdd_TotalQty());
                obj.put("sld_VatPercent", data.get(i).getVatPercent());
                if((data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")) && Double.parseDouble(data.get(i).getDiscount()) > 0){
                    obj.put("sld_Discount", "-"+data.get(i).getDiscount());
                }
                else {
                    obj.put("sld_Discount", data.get(i).getDiscount());
                }

                obj.put("sld_HUOMRtnAmount", data.get(i).gethUomreturnPrice());
                obj.put("sld_LUOMRtnAmount", data.get(i).getlUomreturnPrice());
                if(!(data.get(i).getlUomreturnPrice().equals(""))){
                    lRtnPrice = Double.parseDouble(data.get(i).getlUomreturnPrice());
                }
                if(!(data.get(i).gethUomreturnPrice().equals(""))){
                    hRtnPrice = Double.parseDouble(data.get(i).gethUomreturnPrice());
                }
                Double lineTotal = 0.00;
                Double discount = 0.00;


                Double Subtotalwithdisc=Double.parseDouble(data.get(i).getLineTotal())
                        -Double.parseDouble(data.get(i).getDiscount());

                Double vatamt=0.00;
                Double piecedisc=0.00;
                if(Double.parseDouble(data.get(i).getVatPercent())>0)
                {
                    vatamt=Subtotalwithdisc*Double.parseDouble(data.get(i).getVatPercent())/100;
                    if(Double.parseDouble(data.get(i).getOdd_TotalQty())>0) {
                        piecedisc = Double.parseDouble(data.get(i).getDiscount()) / Double.parseDouble(data.get(i).getOdd_TotalQty());
                    }
                    else {
                        piecedisc =0.00;
                    }

                }
                if(data.get(i).getTransactionType().equals("BR")  || data.get(i).getTransactionType().equals("GR")) {
                    obj.put("sld_VatAmount", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",vatamt));
                    obj.put("prd_SecurityDepositAmount",data.get(i).getPrd_SecurityDepositAmount());
                    obj.put("sld_SubTotalWD", "-"+String.valueOf(Subtotalwithdisc));
                    Double Grandtot = vatamt + Subtotalwithdisc;
                    obj.put("sld_GrandTotal", "-"+String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f",Grandtot));
                    if (piecedisc <= 0) {
                        obj.put("sld_PieceDiscount", String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", piecedisc));
                    } else {
                        obj.put("sld_PieceDiscount", "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", piecedisc));
                    }
                    obj.put("ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));

                }
                else {
                    obj.put("sld_VatAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", vatamt));
                    obj.put("prd_SecurityDepositAmount",data.get(i).getPrd_SecurityDepositAmount());
                    obj.put("sld_SubTotalWD", String.valueOf(Subtotalwithdisc));
                    Double Grandtot = vatamt + Subtotalwithdisc;
                    obj.put("sld_GrandTotal", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));
                    obj.put("sld_PieceDiscount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", piecedisc));
                    obj.put("ReturnAmount", String.format(Locale.US, "%."+StartEndDayProcessSharedPref.getDecimalcount()+"f", Grandtot));

                }
                //obj.put("ReturnAmount", Double.parseDouble(data.get(i).getPieceQty())*lRtnPrice + Double.parseDouble(data.get(i).getCaseQty()) * hRtnPrice);

                if(data.get(i).getSal_id()==null || data.get(i).getSal_id().equals("")){
                    obj.put("sal_ID", "0");
                }
                else {
                    obj.put("sal_ID", data.get(i).getSal_id());
                }
                obj.put("sld_StdHigherPrice", data.get(i).getStdCasePiece());
                obj.put("sld_StdLowerPrice", data.get(i).getStdPiecePrice());
                obj.put("sld_SellingHigherPrice", data.get(i).getSellingCasePrice());
                obj.put("sld_SellingLowerPrice", data.get(i).getSellingPiecePrice());
                if(data.get(i).getTransactionType().equals("SL")  || data.get(i).getTransactionType().equals("FC") || data.get(i).getTransactionType().equals("FG")) {
                    obj.put("ReturnType", "N");
                }else {
                    obj.put("ReturnType", data.get(i).getRetType());
                }



            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }

    private String createApprovalIdDetailJson(String clrId) {

        ArrayList<SalesHeaderDataModel> data = InvoiceHeaderTableAdapter.getArrovalIdDetails(clrId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(data.size()>0) {
            for (int i = 0; i < data.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("pch_ID", data.get(i).getPch_ID());
                    obj.put("pcr_IDGR",  data.get(i).getGRPriceChangeReturnApprovalHeaderId());
                    obj.put("pcr_IDBR", data.get(i).getBRPriceChangeReturnApprovalHeaderId());
                    obj.put("rah_IDGR", data.get(i).getGr_Res_Returnapproval_headerid());
                    obj.put("rah_IDBR", data.get(i).getBr_Res_Returnapproval_headerid());
                    obj.put("ooa_ID", data.get(i).getOoa_ID());
                    obj.put("msa_id", data.get(i).getMsa_id());
                    obj.put("rah_IDSCGR",data.get(i).getGROp_SC_ReturnApprovalHeaderId());
                    obj.put("rah_IDSCBR", data.get(i).getBROp_Sc_ReturnApprovalHeaderId());
                    obj.put("dct_ID", data.get(i).getDocumentTypeChangeApprovalID());
                    obj.put("cso_ID", data.get(i).getPaymentTermsChangeApprovalID());
                    obj.put("dah_ID", data.get(i).getPdApprovalID());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);
    }
    private String createPromotionDetailQualificationJsonSL(String clrId) {
        ArrayList<QualificationQtyDataModel> data = PromotionDetailQualificationTableAdapterSL.getQualificationDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("HihgerQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getSelectedHigherUom());
                obj.put("LowerUOM", data.get(i).getSelectedLowerUom());
                obj.put("TotalQty", data.get(i).getTotQty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createPromotionDetailAssignmentJsonSL(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getAssignmentDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("prd_ID", data.get(i).getItm_ID());
                obj.put("HihgerQty", data.get(i).getCsQty());
                obj.put("LowerQty", data.get(i).getPcQty());
                obj.put("HigherUOM",data.get(i).getHuomid());
                obj.put("LowerUOM", data.get(i).getLuomid());
                obj.put("TotalQty", data.get(i).getTotQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createReturnFreeDetailJson(String clrId) {
        ArrayList<ReturnFreeDetailsDataModel> data = ReturnFreeDetailsTableAdapter.getDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("sld_itm_ID", data.get(i).getItm_ID());
                obj.put("sal_ID", data.get(i).getSal_ID());
                obj.put("spa_ReturnHQty", data.get(i).getH_uom_qty());
                obj.put("spa_ReturnLQty", data.get(i).getL_uom_qty());
                obj.put("spa_ReturnHUOM",data.get(i).getH_uom_id());
                obj.put("spa_ReturnLUOM", data.get(i).getL_uom_id());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createPrintingStatusJson(String clrId,String cseId) {
        ArrayList<SalesHeaderDataModel> data = InvoicePrintingStatusTableAdapter.getPrintStatusDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cse_ID", cseId);
                obj.put("udp_ID", StartEndDayProcessSharedPref.getUdpId());
                obj.put("inv_ID", data.get(i).getSalId());
                obj.put("inv_Number", data.get(i).getSaleNumber());
                obj.put("original_duplicateStatus", data.get(i).getOrgDupStatus());
                obj.put("CreatedDateTime",data.get(i).getCreatedDateTime());
                obj.put("PrinterName",data.get(i).getPrinterName());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createPromotionDetailFGJsonSL(String clrId) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getFGDetails(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("spi_prm_ID", data.get(i).getPrm_ID());
                obj.put("spi_QualificationItems", data.get(i).getQualitems());
                obj.put("spi_PromotionalItems", data.get(i).getAssignitems());
                obj.put("spi_SlabRangeFrom", data.get(i).getSlabfrom());
                obj.put("spi_SlabRangeTo",data.get(i).getSlabto());
                obj.put("spi_QualifiedQty", data.get(i).getTotqualqty());
                obj.put("spi_PromotionalQty", data.get(i).getTotassignqty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createFGValueJsonSL(String clrId) {
        ArrayList<FGValueDataModel> data = FGValueTableAdapter.getAllAssignDetailsByid(String.valueOf(clrId));
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("sfp_prm_ID", data.get(i).getPrm_ID());
                obj.put("sfp_cus_ID", data.get(i).getCus_ID());
                //obj.put("sfp_sal_ID", data.get(i).getSal_ID());
                obj.put("sfp_TotalValue", data.get(i).getTotal_value());
                obj.put("sfp_RemainingValue", data.get(i).getRemaining_value());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);
    }
    private String createRestrictedPromoJsonSL(String clrId,String cus_id,String csh_id) {
        ArrayList<AssignmentQtyDataModel> data = PromotionDetailAssignmentTableAdapterSL.getRestrictedPromotionDetails(String.valueOf(clrId),cus_id);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            obj = new JSONObject();
            try {
                //prm_ID,rpd_csh_ID,rpd_cus_ID,Value
                obj.put("prm_ID", data.get(i).getPrm_ID());
                obj.put("rpd_csh_ID", csh_id);
                obj.put("rpd_cus_ID", cus_id);
                obj.put("Value", data.get(i).getTotQty());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);
    }
    private String createOpenRetnBatchDetailJson(String salNumber) {
        ArrayList<BatchArrayList> data = ReturnBatchDataTableAdapter.getAllBatchOpenDataNotUpload(salNumber);


        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getBatchQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate", date);
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrdQty", data.get(i).getBatchQty());
                    obj.put("AdjQty", "0");
                    obj.put("LIQty", "0");
                    if(!(data.get(i).getSlbSalId().equals("0")) && (data.get(i).getRetType().equals("RE") || data.get(i).getRetType().equals("SC"))) {
                        obj.put("slb_id", data.get(i).getSalId());
                    }else {
                        obj.put("slb_id", "0");
                    }
                    obj.put("slb_sal_ID", data.get(i).getSlbSalId());
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", data.get(i).getRetType());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
    private String createSalesBatchDetailJson(String headId) {
        ArrayList<BatchArrayList> data = InvoiceBatchTableAdapter.getAllBatchUploadData(headId);
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getLiQty()) > 0) {
                obj = new JSONObject();
                try {
                    DateTimeModel model2 = new DateTimeModel();
                    model2.setValue(data.get(i).getBatch_Date());
                    model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                    model2.setToFormat(DateTimeModel.YYYYMMDD);
                    String date = DateTimeUtils.parseTwoDateFormats(model2);
                    obj.put("dnsNumber", data.get(i).getBatch_Code());
                    obj.put("itmID", data.get(i).getItemId());
                    obj.put("ExpDate", date);
                    obj.put("baseUOM", data.get(i).getBatch_Uom());
                    obj.put("OrdQty", data.get(i).getLiQty());
                    obj.put("AdjQty", "0");
                    obj.put("LIQty", "0");
                    obj.put("slb_id", "0");
                    obj.put("slb_sal_ID", "0");
                    obj.put("TransType", data.get(i).getTransType());
                    obj.put("ReturnType", "N");
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }

        return String.valueOf(jsonArray);

    }
    private String getItemDetail() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        ArrayList<CustomerCouponDatamodel> dataItemDetail = new ArrayList<>();
        dataItemDetail = ReturnEmptyBottleApprovalTableAdapter.getItemDetails();
        for (int i = 0; i < dataItemDetail.size(); i++) {
            if (!dataItemDetail.get(i).getQty().equals("0")) {
                obj = new JSONObject();
                try {
                    obj.put("itmID", dataItemDetail.get(i).getPrd_ID());
                    obj.put("Qty", dataItemDetail.get(i).getQty());
                    obj.put("prd_SecurityDepositAmount", dataItemDetail.get(i).getPrd_SecurityDepositAmount());
                    obj.put("inv_ID", dataItemDetail.get(i).getCes_Inv_ID());
                    //   obj.put("inv_InvoiceID", dataItemDetail.get(i).getInv_InvoiceID());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
        }
        Loggable.d("CouponReturnXML : ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);



    }

    private String getSecurityDeposit() {
        ArrayList<SalesDetailDataModel> itemList = new ArrayList<>();

        itemList.addAll(SalesTransactionDetailTableAdapter.getSecuritDepositSaleItems());
        JSONArray jsonArray = new JSONArray();
        for (SalesDetailDataModel model : itemList) {
            JSONObject obj = new JSONObject();
            try {
                double qty = Double.parseDouble(model.getH_uom_qty())-Double.parseDouble(model.getRetQty());
                obj.put("csd_cpm_ID", model.getCld_clr_id());
                obj.put("csd_prd_ID", model.getCld_itm_id());
                obj.put("csd_Qty", Double.parseDouble(model.getH_uom_qty())-Double.parseDouble(model.getRetQty()));
                obj.put("csd_prd_SecurityDeposit", model.getItemPrice());
                obj.put("csd_LineTotal", qty*Double.parseDouble(model.getItemPrice()));
                if(payment_type.equals("CR")) {
                    obj.put("csd_UnPaid", "Y");
                }
                else {
                    obj.put("csd_UnPaid", "Y");

                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", jsonArray.toString());
        return jsonArray.toString();
    }
    private void getRtnBottleHeaderData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityHeaderPHP)
                    .setTag(GetCouponSecurityHeaderTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityHeaderKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
//            if (languageManager.getLang().equals("en")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
                        getResources().getString(R.string.try_again),getResources().getString(R.string.Discard), "securityDepoHeader");
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
//                        getResources().getString(R.string.Discard),getResources().getString(R.string.try_again),"securityDepoHeaderA");
//            }
        }

    }
    private void getRtnBottleDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCouponSecurityDetailsPHP)
                    .setTag(GetCouponSecurityDetailsTag)
                    .setKeys(Constants.GetCouponSecurityDetailsKeys)
                    .setValues(new String[]{customer_id})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {

//            if (languageManager.getLang().equals("en")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
                        getResources().getString(R.string.try_again),getResources().getString(R.string.Discard), "securityDepoDetail");
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection_for_coupon),
//                        getResources().getString(R.string.Discard),getResources().getString(R.string.try_again),"securityDepoDetailA");
//            }
        }

    }

    private void ProceedToNextProcess() {
        TempReturnListTableAdapter.deletePReturnListTable();
        try
        {
            try {

                ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getAllSalesDetailsForrecalculation();
                Double linetotalSales = 0.0;
                Double linetotalGR = 0.0;
                Double linetotalBR = 0.0;
                Double linetotalSalesVat = 0.0;
                Double linetotalGRVat = 0.0;
                Double linetotalBRVat = 0.0;
                Double totalSales = 0.0;
                Double totalGR = 0.0;
                Double totalBR = 0.0;
                Double totalinvoiceamt = 0.0;
                Double totalsaleinvoiceamt = 0.0;
                Double TotalDisc = 0.0;
                Double SubTotal = 0.0;
                Double TotalVat = 0.0;
                for (int i = 0; i < data.size(); i++) {

                    if (data.get(i).getTransactionType().equals("SL")) {
                        linetotalSales = linetotalSales + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getLineTotal())));

                        Double Subtotalwithdisc =
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getLineTotal())
                                        - Double.parseDouble(data.get(i).getDiscount())));


                        Double vatamt = 0.00;
                        if (Double.parseDouble(data.get(i).getVatPercent()) > 0) {
                            vatamt =
                                    Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Subtotalwithdisc * Double.parseDouble(data.get(i).getVatPercent()) / 100));

                        }
                        linetotalSalesVat = linetotalSalesVat + vatamt;
                        Double sales = Subtotalwithdisc + vatamt;
                        totalSales = totalSales + sales;
                        TotalDisc = TotalDisc +
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getDiscount())));

                        SubTotal = SubTotal + Subtotalwithdisc;
                    }
                    if (data.get(i).getTransactionType().equals("BR")) {
                        linetotalBR = linetotalBR -
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getLineTotal())));

                        Double Subtotalwithdisc =
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -Double.parseDouble(data.get(i).getLineTotal())
                                        + Double.parseDouble(data.get(i).getDiscount())));


                        Double vatamt = 0.00;
                        if (Double.parseDouble(data.get(i).getVatPercent()) > 0) {
                            vatamt =
                                    Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Subtotalwithdisc * Double.parseDouble(data.get(i).getVatPercent()) / 100));

                        }
                        linetotalBRVat = linetotalBRVat + vatamt;
                        Double br = Subtotalwithdisc + vatamt;
                        totalBR = totalBR + br;
                        //TotalDisc=TotalDisc+Double.parseDouble(data.get(i).getDiscount());
                        TotalDisc = TotalDisc +
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getDiscount())));

                        SubTotal = SubTotal + Subtotalwithdisc;
                    }
                    if (data.get(i).getTransactionType().equals("GR")) {
                        linetotalGR = linetotalGR - Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getLineTotal())));
                        Double Subtotalwithdisc =
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -Double.parseDouble(data.get(i).getLineTotal())
                                        + Double.parseDouble(data.get(i).getDiscount())));

                        Double vatamt = 0.00;
                        if (Double.parseDouble(data.get(i).getVatPercent()) > 0) {
                            vatamt =
                                    Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Subtotalwithdisc * Double.parseDouble(data.get(i).getVatPercent()) / 100));

                        }
                        linetotalGRVat = linetotalGRVat + vatamt;
                        Double gr = Subtotalwithdisc + vatamt;
                        totalGR = totalGR + gr;
                        //TotalDisc=TotalDisc+Double.parseDouble(data.get(i).getDiscount());
                        TotalDisc = TotalDisc +
                                Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(data.get(i).getDiscount())));

                        SubTotal = SubTotal + Subtotalwithdisc;
                    }


                }
                //totalinvoiceamt=linetotalSales+linetotalBR+linetotalGR;
                totalinvoiceamt = totalSales + totalBR + totalGR;
                totalinvoiceamt = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvoiceamt));
                totalsaleinvoiceamt=totalSales;
                totalsaleinvoiceamt = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalsaleinvoiceamt));

                TotalVat = linetotalSalesVat + linetotalBRVat + linetotalGRVat;
                TotalVat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotalVat));
                Double headerinvamt = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", SalesTransactionHeaderTableAdapter.getTotalInvoiceAmount()));

                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("Invoice Value Recalculation before - Header value : " + headerinvamt.toString() + " Detail sum value: " + totalinvoiceamt.toString() + "   -  Time: " + date);
                if (headerinvamt != totalinvoiceamt) {

                    SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", SubTotal));
                    TotalDisc = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotalDisc));
                    linetotalSales = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalSales));
                    linetotalBR = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalBR));
                    linetotalGR = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalGR));
                    linetotalSalesVat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalSalesVat));
                    linetotalBRVat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalBRVat));
                    linetotalGRVat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotalGRVat));

                    SalesTransactionHeaderTableAdapter.updateHeaderAmountvalue(SubTotal, TotalVat, TotalDisc, totalinvoiceamt, linetotalSales, linetotalBR, linetotalGR, linetotalSalesVat, linetotalBRVat, linetotalGRVat);
                }


//                Assign_list_temp.clear();
//                Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
//                for (int i = 0; i < Assign_list_temp.size(); i++) {
//                    int totalQtyInPieces =Integer.parseInt(Assign_list_temp.get(i).getTotQty());
//                    String loweruomid= RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(i).getItm_ID());
//                    AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(i).getItm_ID(),Assign_list_temp.get(i).getPrm_ID(),totalQtyInPieces,loweruomid);
//                }
//                Assign_list_temp.clear();
//                Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
//                for (int i = 0; i < Assign_list_temp.size(); i++) {
//
//                    //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
//                    //for (int a = 0; a < datatemp.size(); a++) {
//                    int prmqty= Integer.parseInt(Assign_list_temp.get(i).getTotQty());
//                    String loweruomid= RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(i).getItm_ID());
//
//                    // int invqty=Integer.parseInt(datatemp.get(a).getOdd_TotalQty());
//                    //  if(invqty!=prmqty)
//                    // {
//                    //SalesTransactionDetailTableAdapter.updateQtyWithprmdata(Assign_list_temp.get(i).getItm_ID(),"FG",prmqty,Assign_list_temp.get(i).getCsQty(),Assign_list_temp.get(i).getPcQty());
//                    SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(i).getItm_ID(),"FG",prmqty,loweruomid);
//                    logFile.generateHeadLineLog("Promotion Qty Recalculation done -   Time: " + date);
//                    //}
//                    //}
//                }


                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                String value = cusData.getNegativeInvoiceAmt();
                String NetSaleValue=cusData.getRcs_MinSalesValue();  //NT=NetSaleValue,SL=Salevalue


                Double totalinvamt1 = totalinvoiceamt;
                String tot1 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt1);

                Double totalsaleinvamt1 = totalsaleinvoiceamt;
                String totsale = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalsaleinvamt1);


                boolean minvalueallowed = false;
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (cusData.getCustCategoryType().equals("NC")) {
                    if (Double.parseDouble(cusData.getRcs_MinInvoiceValue()) == 0.00) {
                        minvalueallowed = false;
                    } else {
                        minvalueallowed = true;
                    }
                }
                String number = tot1.trim();
                double invamt = Double.parseDouble(number);
                String saleamt = totsale.trim();
                double saleinvamt = Double.parseDouble(saleamt);
                if(NetSaleValue.equals("SL")){
                    invamt = Double.parseDouble(saleamt);
                }
                if ((BrCount > 0 && SlCount == 0 && GrCount == 0) || (GrCount > 0 && SlCount == 0 && BrCount == 0)|| (GrCount > 0 && SlCount == 0 && BrCount > 0)) {

                    Double totalinvamtnew1 = Double.parseDouble(tot1);
                    if(NetSaleValue.equals("SL"))
                    {
                        totalinvamtnew1 = Double.parseDouble(totsale);
                    }
                    if (value.equals("Y") && totalinvamtnew1 < 0.0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amountnegative_allow), getResources().getString(R.string.ok),
                                "", "amountNegative");
                    } else {
                        String retseq= RouteTableAdapter.GetNextInvRetSequence();
                        String sal_num = "";

                        if(GrCount > 0 && BrCount > 0) {
                            sal_num=  LoginSharedPref.getRotGdbdReturnPrefix()+ LoginSharedPref.getRouteCode()+"_"+retseq;
                            SalesTransactionHeaderTableAdapter.updateType("GBR");
                        }
                        else if(GrCount > 0 && BrCount == 0) {
                            //  sal_num=  "GCR_"+ LoginSharedPref.getRouteCode()+"_"+retseq;
                            sal_num=  LoginSharedPref.getRotGdReturnPrefix()+ LoginSharedPref.getRouteCode()+"_"+retseq;
                            SalesTransactionHeaderTableAdapter.updateType("GR");
                        }
                        else if(GrCount == 0 && BrCount > 0) {
                            // sal_num=  "BCR_"+ LoginSharedPref.getRouteCode()+"_"+retseq;
                            sal_num=  LoginSharedPref.getRotBdReturnPrefix()+ LoginSharedPref.getRouteCode()+"_"+retseq;
                            SalesTransactionHeaderTableAdapter.updateType("BR");
                        }
                        SalesTransactionHeaderTableAdapter.updateSalesNumberforReturnonly(sal_num);
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//                        Double totalinvamt = Double.parseDouble(stvSalesSubTotal.trim()) +
//                                Double.parseDouble(stvGrSubTotal.trim()) +
//                                Double.parseDouble(stvBrSubToatl.trim());
                        Double totalinvamt = totalinvoiceamt;
                        String tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
                        Double totalsaleinvamt = totalsaleinvoiceamt;
                        String totsale1 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalsaleinvamt);

                        Double totalinvamtnew = Double.parseDouble(tot);
                        Double totalinvamttopaid = Double.parseDouble(tot);
                        if(NetSaleValue.equals("SL"))
                        {
                            totalinvamtnew = Double.parseDouble(totsale1);
                        }

                        if (cusData.getRcs_CusType().equals("CR") || cusData.getRcs_CusType().equals("TC")) {

                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                            double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
                            double usedcreditlimit = 0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
                            double cuscreditlimit = creditlimit - gracelimit;
                            // String number  = String.valueOf(totalinvamtnew).trim().replaceAll("[^0-9]", "");
                            double orderamt = totalinvamtnew;
                            long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                            long gracelimitdays = Long.parseLong(cusData.getRcs_Grace_days());
                            long cuscreditdays = creditlimitdays - gracelimitdays;
                            usedcreditlimit = getTotalBalance();
                            //double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
                            double pdcamount = getTotalBalancepdc();
                            usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
                            String usedcrlimit = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", usedcreditlimit);


                            boolean DaysExceed = false;
                            if (payment_type.equals("CR") || payment_type.equals("TC")) {
                                String message="";
                                String feature_name="";

                                if (totalinvamtnew > 0.0) {
                                    if (!LoginSharedPref.getRouteType().equals("DL")) {
                                        if (CheckDueDays(cuscreditdays)) {
                                            long pending = creditlimitdays - CreditDaysBetween;
                                            if (CreditDaysBetween > cuscreditdays && creditlimitdays - CreditDaysBetween > 0) {
                                                message = "Your Credit Days " + cuscreditdays +
                                                        "  Exceeded  .Your have pending   " + pending + "   in Grace Days";
                                                feature_name= "CreditDays";
////

                                            }
                                        }

                                        if (usedcreditlimit > cuscreditlimit && creditlimit - usedcreditlimit > 0) {
                                            double pending = creditlimit - usedcreditlimit;
                                            if (message.equals("")) {
                                                message = "Your Credit Limit " + cuscreditlimit +
                                                        "  Exceeded  .Your have pending   " + pending + "   in Grace Limit";
                                                feature_name= "CreditLimit";
                                            }else {
                                                message = message + " and Your Credit Limit " + cuscreditlimit +
                                                        "  Exceeded  .Your have pending   " + pending + "   in Grace Limit";
                                                feature_name= "CreditDays and CreditLimit";
                                            }

                                        }
                                        if (!message.equals("")){
                                            CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("feature_name", feature_name);
                                            bundle.putString("message", message);
                                            bundle.putString("totalinvamtnew", String.valueOf(totalinvamtnew));
                                            bundle.putString("cuscreditdays", String.valueOf(cuscreditdays));
                                            bundle.putString("creditlimitdays", String.valueOf(creditlimitdays));
                                            bundle.putString("usedcreditlimit", String.valueOf(usedcreditlimit));
                                            bundle.putString("cuscreditlimit", String.valueOf(cuscreditlimit));
                                            bundle.putString("creditlimit", String.valueOf(creditlimit));
                                            bundle.putString("orderamt", String.valueOf(orderamt));
                                            bundle.putString("totalinvamttopaid", String.valueOf(totalinvamttopaid));
                                            creditDialog.setArguments(bundle);
                                            creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                            return;

                                        }

                                    }
                                }

                                String appOverride =ApprovalOverRide( totalinvamtnew,cuscreditdays,creditlimitdays,usedcreditlimit, cuscreditlimit, creditlimit, orderamt,totalinvamttopaid) ;
                                OverrideTypeNew=appOverride;
                                if (!appOverride.equals("")){
                                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("feature_name", appOverride);
                                    bundle.putString("orderType", "");
                                    creditDialog.setArguments(bundle);
                                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                    return;}
                            }
                            if (payment_type.equals("CR")) {

                                if (cusData.getRcs_CusType().equals("CR")) {
                                    creditCustomerChecking();
                                } else if (cusData.getRcs_CusType().equals("TC")) {
                                    if(isRbItem()){
                                        int RBcount = Integer.parseInt(CouponSecurityHeaderTableAdapter.getTotCurrRBStockCount(customer_id));
                                        if (RBcount > 0) {
                                            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                                registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                                            } else {
                                                registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                                            }
                                            Intent intent = new Intent(InvoiceSummaryActivity.this, ReturnEmptyBottlesSalesInvoiceActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("couponid","");
                                            intent.putExtra("count", "");
                                            intent.putExtra("couponName","");
                                            intent.putExtra("couponImage","");
                                            intent.putExtra("Qty", "");
                                            intent.putExtra("invoiceAmt", totalinvamttopaid.toString());
                                            intent.putExtra("paymentType", payment_type);
                                            startActivity(intent);


                                        }
                                        else
                                        {
                                            if (cusData.getEnable_cash_deposit().equals("Y")) {
                                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                                                } else {
                                                    registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                                                }
                                                Intent intent = new Intent(this, SecurityDepositInvoiceActivity.class);
                                                intent.putExtra("currentSecurity", "0");
                                                intent.putExtra("amountToCollected", "0");
                                                intent.putExtra("transaction_id", transaction_id);
                                                intent.putExtra("customer_id", customer_id);
                                                intent.putExtra("page", "invoiceSummary");
                                                intent.putExtra("couponid", "");
                                                intent.putExtra("Qty", "");
                                                intent.putExtra("couponName", "");
                                                intent.putExtra("count", "");
                                                intent.putExtra("couponImage", "");
                                                intent.putExtra("retEmpBtlVal", "0");
                                                intent.putExtra("invoiceAmt", totalinvamttopaid.toString());
                                                intent.putExtra("paymentType", payment_type);
                                                startActivity(intent);



                                            } else {
                                                if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("N")) {
                                                    String Comment = "";
                                                    String lponum = "";
                                                    String Amount = "0.00";
                                                    Bitmap img = null;
                                                    Bitmap imgReceipt = null;
                                                    Bitmap imgReceipt2 = null;
                                                    saveDataToTablewithoutAttach();
                                                    saveToDb(Comment, lponum, Amount, img, imgReceipt, imgReceipt2, transaction_id, customer_id, OverrideTypeNew, "", "");


                                                } else if (cusData.getRcs_IsSignatureInvoice().equals("N") && cusData.getRcs_IsRemarkInvoice().equals("N") && cusData.getRCS_IsAttachmentsInvoice().equals("N") && cusData.getEnableLPONumber().equals("Y")) {
                                                    Boolean Issales = SalesTransactionDetailTableAdapter.IsSalesdataexist();
                                                    if (!Issales) {
                                                        String Comment = "";
                                                        String lponum = "";
                                                        String Amount = "0.00";
                                                        Bitmap img = null;
                                                        Bitmap imgReceipt = null;
                                                        Bitmap imgReceipt2 = null;
                                                        saveDataToTablewithoutAttach();
                                                        saveToDb(Comment, lponum, Amount, img, imgReceipt, imgReceipt2, transaction_id, customer_id, OverrideTypeNew, "", "");

                                                    } else {
                                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                                            registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                                                        } else {
                                                            registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                                                        }
                                                        Intent intent = new Intent(InvoiceSummaryActivity.this, InvoiceConfirmationActivity.class);
                                                        intent.putExtra("isImageSet", "N");
                                                        intent.putExtra("amount", "0.00");
                                                        intent.putExtra("customer_id", customer_id);
                                                        intent.putExtra("transaction_id", transaction_id);
                                                        intent.putExtra("pass", "");
                                                        intent.putExtra("overridetype", "");
                                                        intent.putExtra("key", "");
                                                        startActivity(intent);
                                                        //finish();

                                                    }
                                                } else {

                                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"),Context.RECEIVER_NOT_EXPORTED);

                                                    } else {
                                                        registerReceiver(broadcast_reciever, new IntentFilter("invoice"));

                                                    }
                                                    Intent intent = new Intent(InvoiceSummaryActivity.this, InvoiceConfirmationActivity.class);
                                                    intent.putExtra("isImageSet", "N");
                                                    intent.putExtra("amount", "0.00");
                                                    intent.putExtra("customer_id", customer_id);
                                                    intent.putExtra("transaction_id", transaction_id);
                                                    intent.putExtra("pass", "");
                                                    intent.putExtra("overridetype", "");
                                                    intent.putExtra("key", "");
                                                    startActivity(intent);
                                                    // finish();
                                                }

                                            }
                                        }
                                    }
                                    else {
                                        if (payment_type.equals("CR")) {
                                            creditCustomerChecking();
                                        } else {
                                            cashCustomerFragmentChecking(totalinvamttopaid.toString());
                                        }
                                    }
                                }
                            } else {
                                if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                                            "", "amountZero");
                                } else {
                                    cashCustomerFragmentChecking(totalinvamttopaid.toString());
                                }
                            }

                        } else {

                            if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                                        "", "amountZero");
                            } else {
                                cashCustomerFragmentChecking(totalinvamttopaid.toString());
                            }

                        }
                    }
                }
                else if (Double.parseDouble(cusData.getRcs_MinInvoiceValue()) > invamt && minvalueallowed
                        && value.equals("Y") &&  invamt>=0.00) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Minimum_Sale_value_doesnot_achived) + " (" + cusData.getRcs_MinInvoiceValue() + ")", getResources().getString(R.string.ok), "", "");

                }
                else {

                    if(Double.parseDouble(cusData.getRcs_MinInvoiceValue())>invamt && minvalueallowed &&  invamt>=0.00) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Minimum_Sale_value_doesnot_achived)+ " ("+cusData.getRcs_MinInvoiceValue()+")", getResources().getString(R.string.ok), "", "");

                    }
                    else {

                        Double totalinvamtnew1 = Double.parseDouble(tot1);
                        if(NetSaleValue.equals("SL")){
                            totalinvamtnew1 = Double.parseDouble(totsale);
                        }
                        if (value.equals("Y") && totalinvamtnew1 < 0.0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amountnegative_allow), getResources().getString(R.string.ok),
                                    "", "amountNegative");
                        } else {
                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

//                        Double totalinvamt = Double.parseDouble(stvSalesSubTotal.trim()) +
//                                Double.parseDouble(stvGrSubTotal.trim()) +
//                                Double.parseDouble(stvBrSubToatl.trim());
                            Double totalinvamt = totalinvoiceamt;
                            String tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
                            Double totalsaleinv = totalsaleinvoiceamt;
                            String totsale1 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalsaleinv);
                            Double totalinvamtnew = Double.parseDouble(tot);
                            Double totalinvamttopaid = Double.parseDouble(tot);
                            if(NetSaleValue.equals("SL")){
                                totalinvamtnew = Double.parseDouble(totsale1);
                            }
                            if (cusData.getRcs_CusType().equals("CR") || cusData.getRcs_CusType().equals("TC")) {

                                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                                double usedcreditlimit = 0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
                                double gracelimit = Double.parseDouble(cusData.getRcs_Grace_Amount());
                                double cuscreditlimit = creditlimit - gracelimit;
                                // String number  = String.valueOf(totalinvamtnew).trim().replaceAll("[^0-9]", "");
                                double orderamt = totalinvamtnew;
                                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                                usedcreditlimit = getTotalBalance();
                                //double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
                                double pdcamount = getTotalBalancepdc();
                                usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
                                long gracelimitdays = Long.parseLong(cusData.getRcs_Grace_days());
                                long cuscreditdays = creditlimitdays - gracelimitdays;


                                boolean DaysExceed = false;
                                if (payment_type.equals("CR") || payment_type.equals("TC")) {
                                    String message="";
                                    String feature_name="";

                                    if (totalinvamtnew > 0.0) {
                                        if (!LoginSharedPref.getRouteType().equals("DL")) {
                                            if (CheckDueDays(cuscreditdays)) {
                                                long pending = creditlimitdays - CreditDaysBetween;
                                                if (CreditDaysBetween > cuscreditdays && creditlimitdays - CreditDaysBetween > 0) {
                                                    message = "Your Credit Days " + cuscreditdays +
                                                            "  Exceeded  .Your have pending   " + pending + "   in Grace Days";
                                                    feature_name= "CreditDays";
////

                                                }
                                            }

                                            if (usedcreditlimit > cuscreditlimit && creditlimit - usedcreditlimit > 0) {
                                                double pending = creditlimit - usedcreditlimit;
                                                if (message.equals("")) {
                                                    message = "Your Credit Limit " + cuscreditlimit +
                                                            "  Exceeded  .Your have pending   " + pending + "   in Grace Limit";
                                                    feature_name= "CreditLimit";
                                                }else {
                                                    message = message + " and Your Credit Limit " + cuscreditlimit +
                                                            "  Exceeded  .Your have pending   " + pending + "   in Grace Limit";
                                                    feature_name= "CreditDays and CreditLimit";
                                                }

                                            }
                                            if (!message.equals("")){
                                                CustomerCreditAlertFragment creditDialog = new CustomerCreditAlertFragment();
                                                Bundle bundle = new Bundle();
                                                bundle.putString("customer_id", customer_id);
                                                bundle.putString("feature_name", feature_name);
                                                bundle.putString("message", message);
                                                bundle.putString("totalinvamtnew", String.valueOf(totalinvamtnew));
                                                bundle.putString("cuscreditdays", String.valueOf(cuscreditdays));
                                                bundle.putString("creditlimitdays", String.valueOf(creditlimitdays));
                                                bundle.putString("usedcreditlimit", String.valueOf(usedcreditlimit));
                                                bundle.putString("cuscreditlimit", String.valueOf(cuscreditlimit));
                                                bundle.putString("creditlimit", String.valueOf(creditlimit));
                                                bundle.putString("orderamt", String.valueOf(orderamt));
                                                bundle.putString("totalinvamttopaid", String.valueOf(totalinvamttopaid));
                                                creditDialog.setArguments(bundle);
                                                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                                return;

                                            }

                                        }
                                    }


                                    String appOverride =ApprovalOverRide( totalinvamtnew,cuscreditdays,creditlimitdays,usedcreditlimit, cuscreditlimit, creditlimit, orderamt,totalinvamttopaid) ;
                                    OverrideTypeNew=appOverride;
                                    if (!appOverride.equals("")){
                                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", customer_id);
                                        bundle.putString("feature_name", appOverride);
                                        bundle.putString("orderType", "");
                                        creditDialog.setArguments(bundle);
                                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                        return;}
                                }
                                if (payment_type.equals("CR")) {
                                    CustomerDataModel cusData = CustomerTableAdapter.getInvoiceData(customer_id);

                                    if (cusData.getRcs_CusType().equals("CR")) {
                                        creditCustomerChecking();
                                    } else if (cusData.getRcs_CusType().equals("TC")) {
                                        if (payment_type.equals("CR")) {
                                            creditCustomerChecking();
                                        } else {
                                            cashCustomerFragmentChecking(totalinvamttopaid.toString());
                                        }
                                    }
//
                                } else {
                                    if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                                                "", "amountZero");
                                    } else {
                                        cashCustomerFragmentChecking(totalinvamttopaid.toString());
                                    }
                                }

                            } else {

                                if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                                            "", "amountZero");
                                } else {
                                    cashCustomerFragmentChecking(totalinvamttopaid.toString());
                                }

                            }
                        }
                    }
                }
            }

            catch (Exception ex)
            {
                DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date = df.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("App Crash end invoice proceed    Time: " + date);
                logFile.generateValueLog(ex.getLocalizedMessage());
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Error_Occured), getResources().getString(R.string.ok),
                        "", "");
            }
        }

        catch (Exception ex)
        {
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("App Crash end invoice proceed    Time: " + date);
            logFile.generateValueLog(ex.getLocalizedMessage());
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Error_Occured), getResources().getString(R.string.ok),
                    "", "");
        }

    }

    @Override
    public void SendRestrictedPromotionIntenret(String pageNo) {

    }

    @Override
    public void SendRestrictedPromotion(String pageNo) {

    }
    private String  getCalculatedBatchNew()
    {
        String itemId="";
        String status ="";
        if (LoginSharedPref.getRouteType().equals("DL")){
          //  status = DeliveryStatusTableAdapter.getPartialFG_DelStatus(salID);
        }
        try {
            for (int i = 0; i < summaryList.size(); i++) {
                if ((summaryList.get(i).getSpec().equals("Y"))) {
                    //  double upcHDb = Double.parseDouble(String.format("%.3f",Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(summaryList.get(i).getItmId(),summaryList.get(i).getH_uom_name()))));
                    //  double upcLDb = Double.parseDouble(String.format("%.3f",Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(summaryList.get(i).getItmId(),summaryList.get(i).getL_uom_name()))));
                    double upcHDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(summaryList.get(i).getItmId(), summaryList.get(i).getH_uom_name()));
                    double upcLDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(summaryList.get(i).getItmId(), summaryList.get(i).getL_uom_name()));

                    Double batchTotal = 0.00;
                    ArrayList<BatchArrayList> model;
                    Double salesTotal = Double.parseDouble(summaryList.get(i).getCaseQty()) * upcHDb + Double.parseDouble(summaryList.get(i).getPieceQty()) * upcLDb;
                    if (summaryList.get(i).getInvoiceType().equals("SL")) {
                        if (!LoginSharedPref.getRouteType().equals("DL")) {
                            model = SalesBatchTableAdapter.getBatchQty(summaryList.get(i).getItmId(), summaryList.get(i).getSpec());
                        }else {
                            model = SalesBatchTableAdapter.getBatchQtyNew(summaryList.get(i).getItmId(), summaryList.get(i).getSpec(), "SL");
                        }
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getLiQty()))));

                        }
                    } else if (summaryList.get(i).getInvoiceType().equals("FG")) {
//                        model = TemporarySalesBatchTableAdapter.getAllBatchDataFG(summaryList.get(i).getItmId());
                        model = FreeGoodTempBatchAdapter.getAllBatchDataForInvoiceSummary(summaryList.get(i).getItmId());

                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getLiQty()))));

                        }
                    } else if (summaryList.get(i).getInvoiceType().equals("FC")) {
                        model = FOCTempBatchTableAdapter.getBatchQtyDataForFCSummary(summaryList.get(i).getItmId(), summaryList.get(i).getSpec());
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getLiQty()))));

                        }
                    } else if (summaryList.get(i).getInvoiceType().contains("OP")) {
                        model = TempOpenReturnBatchTableAdapter.getBatchQtyDataSummary(summaryList.get(i).getItmId(), "OP");
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getBatchQty()))));

                        }
                    }
                    else if (summaryList.get(i).getInvoiceType().contains("RE")) {
                        model = TempRestrictedReturnBatchTableAdapter.getBatchQtyData(summaryList.get(i).getItmId(),"RE");

                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getBatchQty()))));

                        }
                    }
                    else if (summaryList.get(i).getInvoiceType().contains("SC")) {
                        model = TempScheduledReturnBatchTableAdapter.getBatchQtyData(summaryList.get(i).getItmId(),"SC");
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getBatchQty()))));

                        }
                    }
                    else if ((summaryList.get(i).getInvoiceType().equals("RE") && item_list.get(i).getTransactionType().equals("BBFGR")) || (item_list.get(i).getRetType().equals("RE") && item_list.get(i).getTransactionType().equals("BBFBR"))) {
                        model = TempBuyBackReturnBatchTableAdapter.getBatchQtyData(summaryList.get(i).getItmId(),item_list.get(i).getTransactionType());

                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getBatchQty()))));

                        }
                    }



                    if ((Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", salesTotal))) == Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", batchTotal))) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = summaryList.get(i).getItmId();
                        } else {
                            itemId = itemId + "," + summaryList.get(i).getItmId();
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
        if(itemId.equals("")){
            return "Y";
        }
        else {
            return itemId;
        }

    }

}