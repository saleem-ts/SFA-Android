package com.product.sfa.customer.customeroperation.salesjob;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Environment;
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
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.CashTypeFragment;
import com.product.sfa.CustomerTypeFragment;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.PdfCreatorActivity;

import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.InvoiceListActivity;
import com.product.sfa.actionhistory.salesjob.InvoiceListAdapter;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PDApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
//import com.product.sfa.customer.customeroperation.salesjob.offtakeSales.OfftakeSalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.offtakesalesnew.OffTakeSalesDetailActivity;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.SelectInvoiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.SelectOrderDeliveryActivity;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;

import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderCouponTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOffTakeSalesDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.LastVisitSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentSalesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedSalesReqTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

//import org.checkerframework.checker.nullness.qual.NonNull;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.RecentSalesCusPHP;
import static com.product.sfa.utils.volley.Constants.RecentSalesCusTag;
import static com.product.sfa.utils.volley.Constants.RecentSalesRequestCusKeys;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqJson;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqPHP;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqRequestKeys;
import static com.product.sfa.utils.volley.Constants.suggestedSalesReqTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqKeys;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsAppExceptionsRouteSeqPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsAppExceptionsRouteSeqRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsAppExceptionsRouteSeqTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelLastCustomerVisitOfftakeInvoiceJson;
import static com.product.sfa.utils.volley.ConstantsNew.SelLastCustomerVisitOfftakeInvoicePHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelLastCustomerVisitOfftakeInvoiceRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelLastCustomerVisitOfftakeInvoiceTag;

public class SalesJobHomeActivity extends AppCompact implements  SalesJobHomeListener, CustomAlertDialogOld.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack {

    private ArrayList<SalesHeaderDataModel> invoiceList = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private ArrayList<BatchArrayList> salesBatchList = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList = new ArrayList<>();
    String VoidID = "";
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvSalesJobInvoicList;
    ImageView ivBack;
    String topage="addnew";

    TextView tvActivityTitle, tvAddNew, tvInvoiceCount;
    RelativeLayout rl_title, relAddNew,relOffTakeSales,relSuggested,rlRepeatPreviousInvoice,rlOrderDelivery,rl_info_layout,rlBack;
    View albView;
    String cusId,transactionId,payment_type,printcustid="",printpkey="";
    CustomerDataModel cusData,cusCreditPercentage;
    private LogFile logFile;
    Animation fadeInAnimation;
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    ProgressBar seqProgressBar;


    private static SalesJobHomeActivity activity;
    private SalesJobHomeAdapter salesJobHomeAdapter;
    LanguageManager languageManager;
    ProgressBar progressBar;
    int key = 0;
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();

    ArrayList<StockDataModel> StockList = new ArrayList<>();
    ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();



    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
            PendingReturnTableAdapter.init(this);
            PendingReturnDetailTableAdapter.init(this);
            RouteTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            SuggestedSalesReqTableAdapter.init(this);
            RecentSalesTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            TempOffTakeSalesDetailTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PriceChangeApprovalStatusTableAdapter.init(this);
            PDApprovalStatusTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            FocTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            InvoiceBatchTableAdapter.init(this);
            SalesBatchTableAdapter.init(this);
            TempReturnListTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            LastVisitSalesTableAdapter.init(this);
            InvoiceHeaderCouponTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            //BadStockList = BadStockTableAdapter.getAllItems();
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_sales_job_home);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();
            //SalesBatchTableAdapter.update_batch_reset();
            SalesBatchTableAdapter.deleteTempTable();
            if (logFile == null)
                logFile = new LogFile(SalesJobHomeActivity.this);
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            getCustomerARDataFromDB(cusId);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);

    }
    private void getPreviousInvoice() {
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + RecentSalesCusPHP)
                .setListener(this)
                .setKeys(RecentSalesRequestCusKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),cusId
                })
                .setTag(RecentSalesCusTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();
    }

    private void getcustomerdata() {
        try {

            // RcsSalesInvoiceOptions - values - RPI,FCS,ORD,OTS - Repeat Previous,Forecasted sales,Order delivery,Outof Stock sales

            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            callSuggestedSalesReqItems();
//            if (cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {
//                if (key == 0) {
////                relSuggested.setEnabled(false);
////                relSuggested.setAlpha(0.5f);
//                    relSuggested.setVisibility(View.GONE);
//                } else {
//                    if (cusData.getCustCategoryType().equals("NC")) {
////                    relSuggested.setEnabled(true);
////                    relSuggested.setAlpha(1.0f);
//                        relSuggested.setVisibility(View.VISIBLE);
//
//                    } else {
////                    relSuggested.setEnabled(false);
////                    relSuggested.setAlpha(0.5f);
//                        relSuggested.setVisibility(View.GONE);
//
//                    }
//                }
//            } else {
//                relSuggested.setVisibility(View.GONE);
//
//            }

            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            if (cusData.getRcs_SalesInvoiceOptions().contains("ORD")) {
                if (cusData.getCustCategoryType().equals("NC")) {
//            rlOrderDelivery.setEnabled(false);
//            rlOrderDelivery.setAlpha(0.5f);
                    rlOrderDelivery.setVisibility(View.GONE);
                }
                else {
//            rlOrderDelivery.setEnabled(true);
//            rlOrderDelivery.setAlpha(1.0f);
                    rlOrderDelivery.setVisibility(View.VISIBLE);
//            relSuggested.setEnabled(false);
//            relSuggested.setAlpha(0.5f);
//            rlRepeatPreviousInvoice.setEnabled(false);
//            rlRepeatPreviousInvoice.setAlpha(0.5f);
//            relOffTakeSales.setEnabled(false);
//            relOffTakeSales.setAlpha(0.5f);
                }
            } else {
                rlOrderDelivery.setVisibility(View.GONE);
            }
            if (cusData.getRcs_SalesInvoiceOptions().contains("OTS")) {
                relOffTakeSales.setEnabled(true);
                relOffTakeSales.setAlpha(1.0f);
                relOffTakeSales.setVisibility(View.VISIBLE);
            } else {

                relOffTakeSales.setEnabled(false);
                relOffTakeSales.setAlpha(0.5f);
                relOffTakeSales.setVisibility(View.GONE);
            }

//        if (cusData.getRcs_EnableRecentSales().equals("N")){
//            rlRepeatPreviousInvoice.setVisibility(View.GONE);
//        }else {//if cnditn added by Arya 30Apr2024
//            recent_list.addAll(RecentSalesTableAdapter.getAllRecentSalesHeaderData(cusId));
//            if (recent_list.size() == 0) {
//                if(cusData.getCustCategoryType().equals("NC")) {
//                    getPreviousInvoice();
//                }
            if (cusData.getRcs_SalesInvoiceOptions().contains("RPI")) {
                recent_list.addAll(RecentSalesTableAdapter.getAllRecentSalesHeaderData(cusId));

                if (recent_list.size() == 0) {
                    if (cusData.getCustCategoryType().equals("NC")) {
                        getPreviousInvoice();
                    }
//                rlRepeatPreviousInvoice.setEnabled(false);
//                rlRepeatPreviousInvoice.setAlpha(0.5f);
                    rlRepeatPreviousInvoice.setVisibility(View.GONE);
                } else {

                    if (cusData.getCustCategoryType().equals("NC")) {
//                    rlRepeatPreviousInvoice.setEnabled(true);
//                    rlRepeatPreviousInvoice.setAlpha(1.0f);
                        rlRepeatPreviousInvoice.setVisibility(View.VISIBLE);

                    } else {
//                    rlRepeatPreviousInvoice.setEnabled(false);
//                    rlRepeatPreviousInvoice.setAlpha(0.5f);
                        rlRepeatPreviousInvoice.setVisibility(View.GONE);

                    }
                }
            } else {
                rlRepeatPreviousInvoice.setVisibility(View.GONE);
            }

//        if(LoginSharedPref.getRouteType().equals("DL"))
//        {
//            relSuggested.setEnabled(false);
//            relSuggested.setAlpha(0.5f);
//            rlRepeatPreviousInvoice.setEnabled(false);
//            rlRepeatPreviousInvoice.setAlpha(0.5f);
//            relOffTakeSales.setEnabled(false);
//            relOffTakeSales.setAlpha(0.5f);
//        }
            if (cusData.getRcs_SalesInvoiceOptions().contains("OTS")) {
                relOffTakeSales.setEnabled(true);
                relOffTakeSales.setAlpha(1.0f);
                relOffTakeSales.setVisibility(View.VISIBLE);
            } else {

                relOffTakeSales.setEnabled(false);
                relOffTakeSales.setAlpha(0.5f);
                relOffTakeSales.setVisibility(View.GONE);
            }
            invoiceList.clear();
            invoiceList.addAll(InvoiceHeaderTableAdapter.getAllSalesHeaderData(transactionId));
            tvInvoiceCount.setText(String.valueOf(invoiceList.size()));
            salesJobHomeAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_info_layout = albView.findViewById(R.id.rl_info_layout);
            tvAddNew = findViewById(R.id.tv_add_new_sales_job_home);
            rl_title = albView.findViewById(R.id.rl_title);
            tvInvoiceCount = findViewById(R.id.tv_invoice_count_sales_job_home);
            rvSalesJobInvoicList = findViewById(R.id.rv_invoice_list_sales_job_home);
            relAddNew = findViewById(R.id.rl_add_new_sales_job_home);
            relSuggested = findViewById(R.id.rl_suggested_sales_job_home);
            relOffTakeSales = findViewById(R.id.rl_offtake_sales_job_home);

            rlRepeatPreviousInvoice = findViewById(R.id.rl_repeat_previous_invoice_sales_job_home);
            rlOrderDelivery = findViewById(R.id.rl_order_delivery_sales_job_home);
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            seqProgressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        try {
            String name;
            if (LoginSharedPref.getRouteType().equals("DL")) {
                tvAddNew.setText(getResources().getString(R.string.Return));
                tvActivityTitle.setText(getText(R.string.delivery_and_return));
            } else {
                tvAddNew.setText(getResources().getString(R.string.add_new_invoice));
                if (languageManager.getLang().equals("en"))
                    name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("0");
                else
                    name = CustomerTransactionMasterTableAdapter.getArabicTRN_NameFromId("0");
                tvActivityTitle.setText(name);
            }


            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            Log.d("enable forecast", cusData.getEnableSuggestedSales());
            if (cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {
                relSuggested.setVisibility(View.VISIBLE);
            } else {
                relSuggested.setVisibility(View.GONE);

            }
//        tvActivityTitle.setText(getText(R.string.sales_job));
//        rl_info_layout.setVisibility(View.VISIBLE);
            if (cusData.getRcs_SalesInvoiceOptions().contains("OTS")) {
                relOffTakeSales.setEnabled(true);
                relOffTakeSales.setAlpha(1.0f);
                relOffTakeSales.setVisibility(View.VISIBLE);
            } else {

                relOffTakeSales.setEnabled(false);
                relOffTakeSales.setAlpha(0.5f);
                relOffTakeSales.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvSalesJobInvoicList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            salesJobHomeAdapter = new SalesJobHomeAdapter(this, invoiceList);
            rvSalesJobInvoicList.setAdapter(salesJobHomeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            if (seqProgressBar.isShowing()) {
                seqProgressBar.dismiss();
            }
            setLastVistSalesData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        //getcustomerdata();
    }

    private void setLastVistSalesData() {

//        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transactionId);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelLastCustomerVisitOfftakeInvoicePHP)
                    .setTag(SelLastCustomerVisitOfftakeInvoiceTag)
                    .setListener(this)
                    .setKeys(SelLastCustomerVisitOfftakeInvoiceRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),"34904",cusId
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


//    private double getTotalBalance() {
//        if (item_list_AR.size() > 0) {
//            double total = 0.0;
//            for (int i = 0; i < item_list_AR.size(); i++) {
//                //Added on 25Mar2025 by hrishiReturnEmptyBottleListActivity
//                if(item_list_AR.get(i).getStatus().equals("0")) {
//                    total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
//                }
//            }
//            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
//            return Double.parseDouble(strTotal);
//        } else {
//            return 0;
//        }
//    }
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getCustomerDataAR() {
        //   clearDataAR();
        try {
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        total = CusOrderAmtTableAdapter.getTotalOrderAmount(cusId);
        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        return Double.parseDouble(strTotal);

    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                TempReturnListTableAdapter.deletePReturnListTable();
                finish();
            });


            relAddNew.setOnClickListener(v -> {
                relAddNew.startAnimation(fadeInAnimation);

                if (RouteTableAdapter.dataexist() && RouteTableAdapter.isAllInvSeqAndReturnSeqGreaterThanZero()) {


                    cusCreditPercentage = CustomerTableAdapter.getCreditLimitPercentage(cusId);
                    double creditlimit = Double.parseDouble(cusCreditPercentage.getRcs_TotalCreditLimit());
                    double availableCreditLimitPercentage = Double.parseDouble(cusCreditPercentage.getRcs_AvailableCreditLimitPercentage());
                    double usedcreditlimit = 0;
                    usedcreditlimit = getTotalBalance();
                    double pdcamount = getTotalBalancepdc();
                    usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();

                    double balanceCreditLimit = creditlimit - usedcreditlimit;
                    double balanceCreditLimitPercent = (balanceCreditLimit / creditlimit) * 100;
                    topage="addnew";
                    if ((cusCreditPercentage.getCus_type().equals("TC") || cusCreditPercentage.getCus_type().equals("CR")) && (balanceCreditLimitPercent < availableCreditLimitPercentage)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Your_available_credit_limit_is_less_than) + " " + String.valueOf(availableCreditLimitPercentage) + "% " + getResources().getString(R.string.please_do_the_ar),
                                getResources().getString(R.string.ok), "", "CreditLimitPercentage", null);
                    } else {

                        //  SalesBatchTableAdapter.update_batch_reset();
                        SalesBatchTableAdapter.deleteTempTable();
                        TempRestrictedReturnTableAdapter.deleteTempTable();

                        LoginSharedPref.setIsapprovedReturnGr("N");
                        LoginSharedPref.setIsapprovedReturnBr("N");
                        TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                        PriceChangeTempTableAdapter.deletePriceChangeTable();
                        PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                        TempReturnListTableAdapter.deletePReturnListTable();
                        if (transactionId.equals("0")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                    "", "start", "");
                        } else {
                            deleteSalesTable();
                            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
                            String invseqnew = RouteTableAdapter.GetNextInvSequence();
                            if (cusData.getRcs_CusType().contains("CS")) {
                                String fieldValue = CustomerTableAdapter.getPaymentSubTypes(cusId);
                                if (fieldValue.contains("POS")) {
                                    payment_type = "POS";
                                } else if (fieldValue.contains("HC")) {
                                    payment_type = "HC";
                                } else if (fieldValue.contains("OP")) {
                                    payment_type = "OP";
                                }

// Use regex to check if the fieldValue contains only one of the values
                                if (fieldValue.matches("(HC|POS|OP){1}") || fieldValue.matches("(HC-|POS-|OP-){1}")) {
                                    if (Integer.parseInt(invseqnew) == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                                getResources().getString(R.string.ok), "", "sequence_error", null);
                                    } else {
                                        Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobDynamicActivity.class);
                                        intent.putExtra("customer_id", cusId);
                                        intent.putExtra("transaction_id", transactionId);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("isPage", "addNewSales");
                                        startActivity(intent);
                                    }

                                } else {
                                    //System.out.println("Contains more than one value");
                                    if (Integer.parseInt(invseqnew) == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                                getResources().getString(R.string.ok), "", "sequence_error", null);
                                    } else {
                                        CashTypeFragment cashTypeDialog = new CashTypeFragment();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", cusId);
                                        bundle.putString("transaction_id", transactionId);
                                        bundle.putString("isPage", "addNewSales");
                                        cashTypeDialog.setArguments(bundle);
                                        cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    }
                                }


                            } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                                if (Integer.parseInt(invseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", cusId);
                                    bundle.putString("transaction_id", transactionId);
                                    bundle.putString("isPage", "addNewSales");
                                    customerTypeDialog.setArguments(bundle);
                                    customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                }
                            } else {
                                if (Integer.parseInt(invseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    // Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobActivity.class);
                                    Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobDynamicActivity.class);
                                    intent.putExtra("customer_id", cusId);
                                    intent.putExtra("transaction_id", transactionId);
                                    intent.putExtra("payment_type", cusData.getRcs_CusType());
                                    intent.putExtra("isPage", "addNewSales");
                                    startActivity(intent);
                                }
                            }

                        }
                    }
                } else {
                    String message = RouteTableAdapter.getZeroSequenceMessageIfAny();

                    showAlertDialog(getResources().getString(R.string.alert), message,
                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "sequence", "");
                }
            });
            rlRepeatPreviousInvoice.setOnClickListener(v -> {
                rlRepeatPreviousInvoice.startAnimation(fadeInAnimation);


                StockList.clear();
                StockList = StockTableAdapter.getStockDataChecking();
                if (StockList.size() == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                    deleteSalesTable();
                    String invseqnew = RouteTableAdapter.GetNextInvSequence();
                    cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
                    if (cusData.getRcs_CusType().contains("CS")) {

                        if (Integer.parseInt(invseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            CashTypeFragment cashTypeDialog = new CashTypeFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", cusId);
                            bundle.putString("transaction_id", transactionId);
                            bundle.putString("isPage", "recentSales");
                            cashTypeDialog.setArguments(bundle);
                            cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                        }

                    } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                        if (Integer.parseInt(invseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", cusId);
                            bundle.putString("transaction_id", transactionId);
                            bundle.putString("isPage", "recentSales");
                            customerTypeDialog.setArguments(bundle);
                            customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                        }
                    } else {
                        if (Integer.parseInt(invseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            Intent intent = new Intent(SalesJobHomeActivity.this, SelectInvoiceActivity.class);
                            intent.putExtra("customer_id", cusId);
                            intent.putExtra("transaction_id", transactionId);
                            intent.putExtra("payment_type", "CR");
                            startActivity(intent);
                        }
                    }
                }
//            Intent intent = new Intent(SalesJobHomeActivity.this, SelectInvoiceActivity.class);
//            intent.putExtra("customer_id", cusId);
//            intent.putExtra("transaction_id", transactionId);
//            intent.putExtra("payment_type", payment_type);
//            startActivity(intent);
            });

            relSuggested.setOnClickListener(v -> {
                StockList.clear();
                StockList = StockTableAdapter.getStockDataChecking();
                if (StockList.size() == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                    // deleteSalesTable();
                    // callSuggestedSalesReqItems();
                    String invseqnew = RouteTableAdapter.GetNextInvSequence();
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    //relAddNew.setEnabled(false);
//                if (relSuggested.isEnabled()) {
                    if (relSuggested.getVisibility() == View.VISIBLE) {
                        relSuggested.setEnabled(false);
                        deleteSalesTable();
                        cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
                        if (cusData.getRcs_CusType().contains("CS")) {
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CashTypeFragment cashTypeDialog = new CashTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", cusId);
                                bundle.putString("transaction_id", transactionId);
                                bundle.putString("isPage", "suggestedSales");
                                cashTypeDialog.setArguments(bundle);
                                cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }

                        }
                        //else if(cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")){
                        else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", cusId);
                                bundle.putString("transaction_id", transactionId);
                                bundle.putString("isPage", "suggestedSales");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else {
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                Intent intent = new Intent(SalesJobHomeActivity.this, SalesActivity.class);
                                intent.putExtra("customer_id", cusId);
                                intent.putExtra("transaction_id", transactionId);
                                intent.putExtra("payment_type", "CR");
                                intent.putExtra("isPage", "suggestedSales");
                                startActivity(intent);
                            }
                        }
                        if (cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {
                            if (cusData.getCustCategoryType().equals("NC")) {
//                            relSuggested.setEnabled(true);
//                            relSuggested.setAlpha(1.0f);
                                relSuggested.setVisibility(View.VISIBLE);
                            } else {
//                            relSuggested.setEnabled(false);
//                            relSuggested.setAlpha(0.5f);
                                relSuggested.setVisibility(View.GONE);

                            }
                        } else {
                            relSuggested.setVisibility(View.GONE);
                        }
                        if (cusData.getRcs_SalesInvoiceOptions().contains("OTS")) {
                            relOffTakeSales.setEnabled(true);
                            relOffTakeSales.setAlpha(1.0f);
                            relOffTakeSales.setVisibility(View.VISIBLE);
                        } else {

                            relOffTakeSales.setEnabled(false);
                            relOffTakeSales.setAlpha(0.5f);
                            relOffTakeSales.setVisibility(View.GONE);
                        }

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }


            });
            relOffTakeSales.setOnClickListener(v -> {
                relOffTakeSales.startAnimation(fadeInAnimation);


                    //  SalesBatchTableAdapter.update_batch_reset();
                    SalesBatchTableAdapter.deleteTempTable();
                    TempRestrictedReturnTableAdapter.deleteTempTable();

                    LoginSharedPref.setIsapprovedReturnGr("N");
                    LoginSharedPref.setIsapprovedReturnBr("N");
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                    TempReturnListTableAdapter.deletePReturnListTable();
                    if (transactionId.equals("0")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                "", "start", "");
                    } else {
                        deleteSalesTable();
                        cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
                        String invseqnew = RouteTableAdapter.GetNextInvSequence();
                        if (cusData.getRcs_CusType().contains("CS")) {
                            String fieldValue = CustomerTableAdapter.getPaymentSubTypes(cusId);
                            if (fieldValue.contains("POS")) {
                                payment_type = "POS";
                            } else if (fieldValue.contains("HC")) {
                                payment_type = "HC";
                            } else if (fieldValue.contains("OP")) {
                                payment_type = "OP";
                            }

// Use regex to check if the fieldValue contains only one of the values
                            if (fieldValue.matches("(HC|POS|OP){1}") || fieldValue.matches("(HC-|POS-|OP-){1}")) {
                                if (Integer.parseInt(invseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    Intent intent = new Intent(SalesJobHomeActivity.this, OffTakeSalesDetailActivity.class);
                                    intent.putExtra("isPage", "addNew");
                                    intent.putExtra("id", "0");
                                    intent.putExtra("HeaderId", "");
                                    intent.putExtra("customer_id", cusId);
                                    intent.putExtra("transaction_id", transactionId);
                                    intent.putExtra("payment_type", payment_type);

                                    startActivity(intent);
                                }

                            } else {
                                //System.out.println("Contains more than one value");
                                if (Integer.parseInt(invseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    CashTypeFragment cashTypeDialog = new CashTypeFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", cusId);
                                    bundle.putString("transaction_id", transactionId);
                                    bundle.putString("isPage", "offTakeSales");
                                    cashTypeDialog.setArguments(bundle);
                                    cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                }
                            }


                        } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", cusId);
                                bundle.putString("transaction_id", transactionId);
                                bundle.putString("isPage", "offTakeSales");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else {
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {

                                Intent intent = new Intent(SalesJobHomeActivity.this, OffTakeSalesDetailActivity.class);
                                intent.putExtra("isPage", "addNew");
                                intent.putExtra("id", "0");
                                intent.putExtra("HeaderId", "");
                                intent.putExtra("customer_id", cusId);
                                intent.putExtra("transaction_id", transactionId);
                                intent.putExtra("payment_type", cusData.getRcs_CusType());

                                startActivity(intent);
                            }
                        }

                    }



            });
            rlOrderDelivery.setOnClickListener(v -> {
                rlOrderDelivery.startAnimation(fadeInAnimation);

                StockList.clear();
                StockList = StockTableAdapter.getStockDataChecking();
                if (StockList.size() == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                    PDApprovalStatusTableAdapter.deleteApprovalTable();
            /*
            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            if(cusData.getRcs_CusType().contains("CS")){
                CashTypeFragment cashTypeDialog = new CashTypeFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", cusId);
                bundle.putString("transaction_id", transactionId);
                bundle.putString("isPage", "orderDelivery");
                cashTypeDialog.setArguments(bundle);
                cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");

            }
            //else if(cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")){
                  else if((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")){
                    CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", cusId);
                bundle.putString("transaction_id", transactionId);
                bundle.putString("isPage", "orderDelivery");
                customerTypeDialog.setArguments(bundle);
                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            }
            else {

             */
                    String invseqnew = RouteTableAdapter.GetNextInvSequence();
                    deleteSalesTable();
                    if (Integer.parseInt(invseqnew) == 0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                getResources().getString(R.string.ok), "", "sequence_error", null);
                    } else {
                        Intent intent = new Intent(SalesJobHomeActivity.this, SelectOrderDeliveryActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                    }
                }
//            Intent intent = new Intent(SalesJobHomeActivity.this, SelectOrderDeliveryActivity.class);
//            intent.putExtra("customer_id", cusId);
//            intent.putExtra("transaction_id", transactionId);
//            intent.putExtra("payment_type", payment_type);
//            startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void callSuggestedSalesReqItems() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + suggestedSalesReqPHP)
                    .setListener(this)
                    .setKeys(suggestedSalesReqRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),
                            cusId,
                            getString(R.string.datakey)
                    })
                    .setTag(suggestedSalesReqTag)
                    .setLogfile(true)
                    .start();
        }
        else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
            if(cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {

                if (cusData.getCustCategoryType().equals("NC")) {
//                    relSuggested.setEnabled(true);
//                    relSuggested.setAlpha(1.0f);
                    relSuggested.setVisibility(View.VISIBLE);
                } else {
//                    relSuggested.setEnabled(false);
//                    relSuggested.setAlpha(0.5f);
                    relSuggested.setVisibility(View.GONE);

                }
            }
            else{
                relSuggested.setVisibility(View.GONE);

            }
            if(cusData.getRcs_SalesInvoiceOptions().contains("OTS"))
            {
                relOffTakeSales.setEnabled(true);
                relOffTakeSales.setAlpha(1.0f);
                relOffTakeSales.setVisibility(View.VISIBLE);
            }
            else
            {

                relOffTakeSales.setEnabled(false);
                relOffTakeSales.setAlpha(0.5f);
                relOffTakeSales.setVisibility(View.GONE);
            }
        }
    }


    private void deleteSalesTable() {
        try {
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
//        chmodel.setTransactionID(transactionId);
//        chmodel.setCusId(cusId);
//        chmodel.setUsrId(LoginSharedPref.getUsrId());
//        if ((isPage.equals("edit"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headId));
//        }
//        if ((isPage.equals("recent"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//        }

            //ScheduledReturnTableAdapter.update_status_for_sales(cusId);
            SalesTransactionHeaderTableAdapter.deletetrxnhdr();
            SalesTransactionDetailTableAdapter.deletetrxndetail();
            ScheduledReturnTableAdapter.update_status_for_sales(cusId);
            PendingReturnTableAdapter.deletetrxnhdr();
            PendingReturnDetailTableAdapter.deletetrxnhdr();
            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();
            QualificationQtyTableAdapter.deletetempAssignmentData();
            LoginSharedPref.setIsapprovedReturnGr("N");
            LoginSharedPref.setIsapprovedReturnBr("N");
//        SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);

//        try {


//            if (InvoiceHeaderTableAdapter.isdataexist().equals("1")) {
////                String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
////                if (!lastseq.equals("0")) {
////                    RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
////                }
//                String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
//                String InvName = InvoiceHeaderTableAdapter.getlastInvoiceName();
//                if (!lastseq.equals("0")&& (InvName.contains(LoginSharedPref.getRotInvoicePrefix()))) {
//                    RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
//                }else if (!lastseq.equals("0")&& (InvName.contains(LoginSharedPref.getRotGdReturnPrefix()))) {
//                    RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
//                }else if (!lastseq.equals("0")&& (InvName.contains(LoginSharedPref.getRotBdReturnPrefix()))) {
//                    RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
//                }else if (!lastseq.equals("0")&& (InvName.contains("GBR"))) {
//                    RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
//                }
//
//
//                //val inputString = "ORD_BRSH01_000029"
//                //val lastSixDigits = inputString.takeLast(6)
//                SalesHeaderEntry();
//            } else {
//                SalesHeaderEntry();
//            }
            if (InvoiceHeaderTableAdapter.isdataexist().equals("1") || InvoiceHeaderCouponTableAdapter.isdataexist().equals("1")) {
                String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
                String InvName = InvoiceHeaderTableAdapter.getlastInvoiceName();
                String InvNameCoupon = InvoiceHeaderCouponTableAdapter.getlastInvoiceName();
                String lastseqCoupon = InvoiceHeaderCouponTableAdapter.getlastsequencenumber();
                String prefix = LoginSharedPref.getRotInvoicePrefix();
                // 1. Parse Coupon Sequence safely
                int seqCoupon = 0;
                if (InvNameCoupon != null && InvNameCoupon.contains(prefix)) {
                    try {
                        seqCoupon = Integer.parseInt(lastseqCoupon);
                    } catch (NumberFormatException e) {
                        seqCoupon = 0;
                    }
                }
                // 2. Parse Invoice Header Sequence safely
                int seqInvoice = 0;
                if (InvName != null && InvName.contains(prefix)) {
                    try {
                        seqInvoice = Integer.parseInt(lastseq);
                    } catch (NumberFormatException e) {
                        seqInvoice = 0;
                    }
                }
                // 3. Take the largest valid sequence
                int maxSeq = Math.max(seqCoupon, seqInvoice);
                // ----------------------------------------------------
                // UPDATED LOGIC START
                // ----------------------------------------------------
                // A. Update Sales Invoice Sequence using maxSeq
                // We check maxSeq > 0 because maxSeq effectively encapsulates checking for the 'RotInvoicePrefix'
                if (maxSeq > 0) {
                    RouteTableAdapter.UpdateInvSequencewithlatestdata(maxSeq);
                }
                // B. Handle Returns / Bad Returns / GBR
                // We check InvName from Header Table specifically for these return types
                if (InvName != null && !lastseq.equals("0")) {
                    if (InvName.contains(LoginSharedPref.getRotGdReturnPrefix())) {
                        RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
                    } else if (InvName.contains(LoginSharedPref.getRotBdReturnPrefix())) {
                        RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
                    } else if (InvName.contains(LoginSharedPref.getRotGdbdReturnPrefix())) {
                        RouteTableAdapter.UpdateRetInvSequencewithlatestdata(Integer.parseInt(lastseq));
                    }
                }
                SalesHeaderEntry();
            } else {
                SalesHeaderEntry();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



    }

    private void SalesHeaderEntry() {
        try {
            long pKey = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transactionId);
            chmodel.setCusId(cusId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setOrd_ID("0");
            chmodel.setPayment_type(payment_type);
            chmodel.setScheduledRequestNumber("0");
            chmodel.setRetType("");
            chmodel.setDelNoteInvoiceType("INV");

//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
//        String orderNumber =  CustomerTableAdapter.getSingleCustomerShortName(cusId)
//                + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
            String invseq = RouteTableAdapter.GetNextInvSequence();
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number creation    Time: " + date);
            logFile.generateValueLog(String.valueOf(invseq));
            // String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;
            String invoiceNumber = LoginSharedPref.getRotInvoicePrefix() + LoginSharedPref.getRouteCode() + "_" + invseq;

            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            String altinvoiceNumber = "";
            if (cusData.getIsaltinvreq().equals("Y")) {
                String altinvseq = RouteTableAdapter.GetNextAltInvSequence();
                String altinvyear = RouteTableAdapter.GetAltInvYear();
                altinvoiceNumber = altinvyear + "" + LoginSharedPref.getAltRotCode() + "" + altinvseq;
                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("Alternate Invoice sequence number creation    Time: " + date1);
                logFile.generateValueLog(String.valueOf(altinvseq));
            } else {
                altinvoiceNumber = "";
            }


            SalesTransactionHeaderTableAdapter.updateSalesNumber(pKey, invoiceNumber, altinvoiceNumber);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

//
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
                .isCancelable(false)
                .show();
    }

    private void sequenceIssuePhpCall() {
        seqProgressBar.setCancelable(false);
        seqProgressBar.show();
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            String message = RouteTableAdapter.getZeroSequenceMessageIfAnySend();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + InsAppExceptionsRouteSeqPHP)
                    .setKeys(InsAppExceptionsRouteSeqRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteCode(), message})
                    .setListener(this)
                    .setTag(InsAppExceptionsRouteSeqTag)
                    .setLogfile(true)
                    .start();
        }else {
            if (seqProgressBar.isShowing()) {
                seqProgressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("sequence")) {
                sequenceIssuePhpCall();
            }
            if (String.valueOf(tag).equals("CreditLimitPercentage")) {
                //  SalesBatchTableAdapter.update_batch_reset();
                SalesBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnTableAdapter.deleteTempTable();

                LoginSharedPref.setIsapprovedReturnGr("N");
                LoginSharedPref.setIsapprovedReturnBr("N");
                TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                PriceChangeTempTableAdapter.deletePriceChangeTable();
                PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                TempReturnListTableAdapter.deletePReturnListTable();
                if (transactionId.equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", "");
                } else {
                    deleteSalesTable();
                    cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
                    String invseqnew = RouteTableAdapter.GetNextInvSequence();
                    if (cusData.getRcs_CusType().contains("CS")) {
                        String fieldValue = CustomerTableAdapter.getPaymentSubTypes(cusId);
                        if (fieldValue.contains("POS")) {
                            payment_type = "POS";
                        } else if (fieldValue.contains("HC")) {
                            payment_type = "HC";
                        } else if (fieldValue.contains("OP")) {
                            payment_type = "OP";
                        }

// Use regex to check if the fieldValue contains only one of the values
                        if (fieldValue.matches("(HC|POS|OP){1}") || fieldValue.matches("(HC-|POS-|OP-){1}")) {
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobDynamicActivity.class);
                                intent.putExtra("customer_id", cusId);
                                intent.putExtra("transaction_id", transactionId);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("isPage", "addNewSales");
                                startActivity(intent);
                            }

                        } else {
                            //System.out.println("Contains more than one value");
                            if (Integer.parseInt(invseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CashTypeFragment cashTypeDialog = new CashTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", cusId);
                                bundle.putString("transaction_id", transactionId);
                                bundle.putString("isPage", "addNewSales");
                                cashTypeDialog.setArguments(bundle);
                                cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        }


                    } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                        if (Integer.parseInt(invseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", cusId);
                            bundle.putString("transaction_id", transactionId);
                            bundle.putString("isPage", "addNewSales");
                            customerTypeDialog.setArguments(bundle);
                            customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                        }
                    } else {
                        if (Integer.parseInt(invseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            // Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobActivity.class);
                            Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobDynamicActivity.class);
                            intent.putExtra("customer_id", cusId);
                            intent.putExtra("transaction_id", transactionId);
                            intent.putExtra("payment_type", cusData.getRcs_CusType());
                            intent.putExtra("isPage", "addNewSales");
                            startActivity(intent);
                        }
                    }

                }
            }
            if (String.valueOf(tag).equals("sequence_error")) {
                return;
            }
            if (String.valueOf(tag).equals("Add_printer")) {
                Intent intent = new Intent(SalesJobHomeActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "InvoiceReport");
                intent.putExtra("printcustid", printcustid);
                intent.putExtra("printpkey", printpkey);
                startActivity(intent);
            }
            if (String.valueOf(tag).equals("deleteconfirm")) {

            }
            if (String.valueOf(tag).equals("delete")) {

                int pos = (int) supplementaryValues;
                int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(invoiceList.get(pos).getCreatedDate()),
                        invoiceList.get(pos).getCusId());
                if(logFile != null) {
                    logFile.generateHeadLineLog("Sales Inside Void");
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));

                }
                String isexists=ARCollectionHeaderTableAdapter.isdataexistwithcustomer(invoiceList.get(pos).getSaleNumber());

//                if (count == 0) {
                int checkisvoidenable = 1;
                ArrayList<SalesDetailDataModel> invoiceList1 = new ArrayList<>();
                //invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGR(String.valueOf(pkeynew1)));
                invoiceList1.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGRNew(String.valueOf(invoiceList.get(pos).getpKey())));
                for (int i = 0; i < invoiceList1.size(); i++) {
                    String Itm_id = invoiceList1.get(i).getCld_itm_id();
                    String TotalQty = invoiceList1.get(i).getOdd_TotalQty();
                    String StockTotalQty = StockTableAdapter.getFinalQty(Itm_id);
                    if (Integer.parseInt(StockTotalQty) < Integer.parseInt(TotalQty)) {
                        checkisvoidenable = 0;
                        break;
                    }
                }
                if (checkisvoidenable == 1) {
                    if (isexists.equals("1")) {
                        showAlertDialog("", getResources().getString(R.string.Ar_collected_for_this_invoice_you_cannot_delete),
                                getResources().getString(R.string.ok), "", "", "");
                    } else
                    {

                        boolean shouldFinish = false;
                        android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
                        dbOuter.beginTransaction();

                        try
                        {
                        String ordID = "0";
                        item_list.clear();
                        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(dbOuter,String.valueOf(invoiceList.get(pos).getpKey()));
                        for (int i = 0; i < item_list.size(); i++) {
                            if (logFile != null) {
                                logFile.generateHeadLineLog("SalesJob Header Void - Item Detail");
                                logFile.generateKeyValueLog("Item Code", RouteItemsTableAdapter.getSingleItemCode(dbOuter,item_list.get(i).getCld_itm_id()));
                                logFile.generateKeyValueLog("Total Qty", item_list.get(i).getOdd_TotalQty());
                                logFile.generateKeyValueLog("TransactionType", item_list.get(i).getTransactionType());

                            }
                            ordID = item_list.get(i).getOrd_ID();
                            int qty = 0;
                            double qtyn = 0;
                            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                                if (item_list.get(i).getWeighing_item().equals("N")) {
                                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                    qty = -qty;
                                    FocTableAdapter.updateStockQtyFOC(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item(), cusId);

                                } else {
                                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                    qtyn = -qtyn;
                                    FocTableAdapter.updateStockQtyFOC(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item(), cusId);
                                }
                            } else {
                                if (item_list.get(i).getWeighing_item().equals("N")) {

                                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                } else {
                                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                }


                            }

                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                if (item_list.get(i).getWeighing_item().equals("N")) {

                                    BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                                } else {
                                    BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn);

                                }
                            } else {
                                if (item_list.get(i).getWeighing_item().equals("N")) {

                                    StockTableAdapter.updateStockQtySales(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());
                                } else {
                                    StockTableAdapter.updateStockQtySales(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item());

                                }
                            }


                            if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR") || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                                batchList.clear();
                                if (item_list.get(i).getRetType().equals("RE")) {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(dbOuter,String.valueOf(invoiceList.get(pos).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
                                } else {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(dbOuter,String.valueOf(invoiceList.get(pos).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
                                }
                                String batchQtyGR;
                                String batchQtyBR;
                                int batcQty = 0;
                                Double batcQtyd = 0.0;
                                if (item_list.get(i).getWeighing_item().equals(null)) {
                                    item_list.get(i).setWeighing_item(RouteItemsTableAdapter.getWeighingItem(dbOuter,item_list.get(i).getItmId()));
                                }
                                for (int j = 0; j < batchList.size(); j++) {
                                    if (logFile != null) {
                                        logFile.generateHeadLineLog("SalesJob Header Void - Return Batch Detail");
                                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                        logFile.generateKeyValueLog("TransactionType", item_list.get(i).getTransactionType());
                                        logFile.generateKeyValueLog("Item Code", RouteItemsTableAdapter.getSingleItemCode(dbOuter,batchList.get(j).getItemId()));
                                        logFile.generateKeyValueLog("Batch Code", batchList.get(j).getBatch_Code());
                                        logFile.generateKeyValueLog("Batch Qty", batchList.get(j).getBatchQty());

                                    }
                                    if (batchList.get(j).getSpec().equals("Y")) {
                                        batchQtyGR = StockBatchTableAdapter.getBatchQtyId(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        if (item_list.get(i).getWeighing_item().equals("Y")) {
                                            batcQtyd = Double.parseDouble(batchList.get(j).getBatchQty());
                                        } else {
                                            batcQty = Integer.parseInt(batchList.get(j).getBatchQty());

                                        }
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
                                                BadStockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                if (item_list.get(i).getWeighing_item().equals("N")) {
                                                    int batchUpdateQty = Integer.parseInt(batchQtyBR) - batcQty;
                                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                                } else {
                                                    double batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQtyd;
                                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                                }
//                                    BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        } else {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
                                                StockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                if (item_list.get(i).getWeighing_item().equals("N")) {

                                                    int batchUpdateQty = Integer.parseInt(batchQtyGR) - batcQty;
                                                    StockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//                                    StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                                } else {
                                                    double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQtyd;
                                                    StockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//
                                                }
                                            }
                                        }
//                            ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()));
                                    } else {
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                                            BadStockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        } else {
                                            StockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        }
//                            ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()));
                                    }
                                    ReturnBatchDataTableAdapter.updateUploadFlag(dbOuter,"Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()));

                                }
                            }

                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                if (item_list.get(i).getWeighing_item().equals("N")) {

                                    int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
                                    int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
                                    int NewHQty = Hqty + VoidHqty;
                                    int NewLQty = Lqty + VoidLqty;
                                    ReturnItemsTableAdapter.updateQtyAdd(dbOuter,String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                            item_list.get(i).getRet_Invoice_No());
                                } else {
                                    double Hqty = Double.parseDouble(ReturnItemsTableAdapter.getHUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    double Lqty = Double.parseDouble(ReturnItemsTableAdapter.getLUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    double VoidHqty = Double.parseDouble(item_list.get(i).getCaseQty());
                                    double VoidLqty = Double.parseDouble(item_list.get(i).getPieceQty());
                                    double NewHQty = Hqty + VoidHqty;
                                    double NewLQty = Lqty + VoidLqty;
                                    ReturnItemsTableAdapter.updateQtyAdd(dbOuter,String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                            item_list.get(i).getRet_Invoice_No());
                                }

                            }
                        }
                        salesBatchList.clear();
                        salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(dbOuter,String.valueOf(invoiceList.get(pos).getpKey()));

                        for (int j = 0; j < salesBatchList.size(); j++) {
                            if (logFile != null) {
                                logFile.generateHeadLineLog("Sales Job Void - Sales Batch Detail");
                                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                                logFile.generateKeyValueLog("TransactionType", "SL");
                                logFile.generateKeyValueLog("Item Code", RouteItemsTableAdapter.getSingleItemCode(dbOuter,salesBatchList.get(j).getItemId()));
                                logFile.generateKeyValueLog("Batch Code", salesBatchList.get(j).getBatch_Code());
                                logFile.generateKeyValueLog("Batch Qty", salesBatchList.get(j).getLiQty());

                            }
                            String spec = salesBatchList.get(j).getSpec();
                            String weighingitem = salesBatchList.get(j).getWeighingItem();

                            // if spec is null, take from RouteItemTableAdapter
                            if (spec == null) {
                                spec = RouteItemsTableAdapter.getSpec(dbOuter,salesBatchList.get(j).getItemId());
                            }
                            if (weighingitem == null || weighingitem.trim().isEmpty() || weighingitem.equals("")) {
                                weighingitem = RouteItemsTableAdapter.getWeighingItem(dbOuter,salesBatchList.get(j).getItemId());
                            }

                            if (RouteItemsTableAdapter.getSpec(dbOuter,salesBatchList.get(j).getItemId()).equals("Y")) {
                                StockBatchTableAdapter.update_Total_qty(dbOuter,salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), weighingitem);
                                // InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()), salesBatchList.get(j).getDspSerialId());
                            } else {
                                StockBatchTableAdapter.insertSerialData(dbOuter,salesBatchList.get(j));
                                //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()), salesBatchList.get(j).getDspSerialId());

                            }

                        }
                        //InvoiceDetailTableAdapter.deleteInvoiceDetail(invoiceList.get(pos).getpKey());
                        //InvoiceHeaderTableAdapter.deleteInvoiceHeader(invoiceList.get(pos).getpKey());


                        ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(dbOuter,invoiceList.get(pos).getSaleNumber());


                        InvoiceHeaderTableAdapter.updatevoidflag(dbOuter,invoiceList.get(pos).getpKey());
                        RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter,ordID, "N");
//                if(Integer.parseInt(ordID)>0) {
                        if (!ordID.equals("")) {
                            Double Orderamount = 0.0;
                            Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter,String.valueOf(invoiceList.get(pos).getCusId()), ordID));
                            //Orderamount = invamt1;
                            if (Orderamount > 0) {
                                CusOrderAmtTableAdapter.updateOrderAmount(dbOuter,String.valueOf(invoiceList.get(pos).getCusId()), Orderamount);
                            }
                        }
                            dbOuter.setTransactionSuccessful();
                            shouldFinish=true;
                            if (logFile != null) {
                                logFile.generateHeadLineLog("Sales Job Void - header shouldFinish ");
                                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                            }
//                    getcustomerdata();
//                    Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();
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

                        if (shouldFinish) {
                            getcustomerdata();
                            Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();

                        } else {
                            showAlertDialog("Alert", getResources().getString(R.string.try_again), "OK", "", "","");
                        }
                    }
                }else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_cannot_void_this_invoice_succient_stock),
                            getResources().getString(R.string.ok), "", "NotAllow", "");
                }
//                    else {
//                    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                            getResources().getString(R.string.ok), "", "", "");
//                }

            }
            if (String.valueOf(tag).equals("deleteOnline")) {
                //int pos = (int) supplementaryValues;
                //int pos = Integer.parseInt(supplementaryValues);
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null)
                {
                    CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(invoiceList.get(Integer.parseInt((String) supplementaryValues)).getCusId());
                    VoidID = (String) supplementaryValues;

                    int checkisvoidenable = 1;
                    ArrayList<SalesDetailDataModel> invoiceListNew = new ArrayList<>();
//                invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGR(String.valueOf(pkeynew1)));
                    invoiceListNew.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGRNew(String.valueOf(invoiceList.get(Integer.parseInt((String) supplementaryValues)).getpKey())));
                    for (int i = 0; i < invoiceListNew.size(); i++) {
                        String Itm_id = invoiceListNew.get(i).getCld_itm_id();
                        String TotalQty = invoiceListNew.get(i).getOdd_TotalQty();
                        String StockTotalQty = StockTableAdapter.getFinalQty(Itm_id);
                        if (Integer.parseInt(StockTotalQty) < Integer.parseInt(TotalQty)) {
                            checkisvoidenable = 0;
                            break;
                        }
                    }
                    if (checkisvoidenable == 1) {
                         callVoidPhp(Integer.parseInt((String) supplementaryValues));

                    } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_cannot_void_this_invoice),
//                            getResources().getString(R.string.ok), "", "NotAllow", "");
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_cannot_void_this_invoice_succient_stock),
                                getResources().getString(R.string.ok), "", "NotAllow", "");
                    }
                } else {
                   // Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Restricted_promotion_invoice_without_internet_cannot_void),
                            getResources().getString(R.string.ok), "", "", "");

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public void callVoidPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidSalesReqPHP)
                    .setKeys(voidSalesReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            invoiceList.get(pos).getSaleNumber(), "", "",
                            getString(R.string.datakey)
                    })
                    .setTag(voidSalesReqTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("deleteAConfirm")) {
            }
//            if (String.valueOf(tag).equals("delete")) {
//
//                int pos = (int) supplementaryValues;
//                int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(invoiceList.get(pos).getCreatedDate()),
//                        invoiceList.get(pos).getCusId());
//                if (count == 0) {
//
//                    String ordID = "0";
//                    item_list.clear();
//                    item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(invoiceList.get(pos).getpKey()));
//                    for (int i = 0; i < item_list.size(); i++) {
//                        ordID = item_list.get(i).getOrd_ID();
//                        int qty = 0;
//                        double qtyn = 0;
//                        if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
//                            if (item_list.get(i).getWeighing_item().equals("N")) {
//                                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
//                                qty = -qty;
//                                FocTableAdapter.updateStockQtyFOC(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item(), cusId);
//
//                            } else {
//                                qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
//                                qtyn = -qtyn;
//                                FocTableAdapter.updateStockQtyFOC(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item(), cusId);
//                            }
//                        } else {
//                            if (item_list.get(i).getWeighing_item().equals("N")) {
//
//                                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
//                            } else {
//                                qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
//                            }
//
//
//                        }
//
//                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
//                            if (item_list.get(i).getWeighing_item().equals("N")) {
//
//                                BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
//                            } else {
//                                BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn);
//
//                            }
//                        } else {
//                            if (item_list.get(i).getWeighing_item().equals("N")) {
//
//                                StockTableAdapter.updateStockQtySales(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());
//                            } else {
//                                StockTableAdapter.updateStockQtySales(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item());
//
//                            }
//                        }
//
//                        if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR") || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
//
//                            batchList.clear();
//                            if (item_list.get(i).getRetType().equals("RE")) {
//                                batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(invoiceList.get(pos).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
//                            } else {
//                                batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(invoiceList.get(pos).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
//                            }
//                            String batchQtyGR;
//                            String batchQtyBR;
//                            int batcQty = 0;
//                            Double batcQtyd = 0.0;
//                            if (item_list.get(i).getWeighing_item().equals(null)) {
//                                item_list.get(i).setWeighing_item(RouteItemsTableAdapter.getWeighingItem(item_list.get(i).getItmId()));
//                            }
//                            for (int j = 0; j < batchList.size(); j++) {
//                                if (batchList.get(j).getSpec().equals("Y")) {
//                                    batchQtyGR = StockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
//                                    batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
//                                    if (item_list.get(i).getWeighing_item().equals("Y")) {
//                                        batcQtyd = Double.parseDouble(batchList.get(j).getBatchQty());
//                                    } else {
//                                        batcQty = Integer.parseInt(batchList.get(j).getBatchQty());
//
//                                    }
//                                    if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
//                                        if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
//                                            BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
//                                        } else {
//                                            if (item_list.get(i).getWeighing_item().equals("N")) {
//                                                int batchUpdateQty = Integer.parseInt(batchQtyBR) - batcQty;
//                                                BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//
//                                            } else {
//                                                double batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQtyd;
//                                                BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//
//                                            }
////                                    BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
//                                        }
//                                    } else {
//                                        if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
//                                            StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
//                                        } else {
//                                            if (item_list.get(i).getWeighing_item().equals("N")) {
//
//                                                int batchUpdateQty = Integer.parseInt(batchQtyGR) - batcQty;
//                                                StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
////                                    StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
//                                            } else {
//                                                double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQtyd;
//                                                StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
////
//                                            }
//                                        }
//                                    }
////                            ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()));
//                                } else {
//                                    if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
//
//                                        BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
//                                    } else {
//                                        StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
//                                    }
////                            ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()));
//                                }
//                                ReturnBatchDataTableAdapter.updateUploadFlag("Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()));
//
//                            }
//                        }
//
//                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
//                            if (item_list.get(i).getWeighing_item().equals("N")) {
//
//                                int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
//                                int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
//                                int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
//                                int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
//                                int NewHQty = Hqty + VoidHqty;
//                                int NewLQty = Lqty + VoidLqty;
//                                ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
//                                        item_list.get(i).getRet_Invoice_No());
//                            } else {
//                                double Hqty = Double.parseDouble(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
//                                double Lqty = Double.parseDouble(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
//                                double VoidHqty = Double.parseDouble(item_list.get(i).getCaseQty());
//                                double VoidLqty = Double.parseDouble(item_list.get(i).getPieceQty());
//                                double NewHQty = Hqty + VoidHqty;
//                                double NewLQty = Lqty + VoidLqty;
//                                ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
//                                        item_list.get(i).getRet_Invoice_No());
//                            }
//
//                        }
//                    }
//
//                    salesBatchList.clear();
//                    salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(String.valueOf(invoiceList.get(pos).getpKey()));
//
//                    for (int j = 0; j < salesBatchList.size(); j++) {
//                          String spec = salesBatchList.get(j).getSpec();
//                            String weighingitem = salesBatchList.get(j).getWeighingItem();
//
//                            // if spec is null, take from RouteItemTableAdapter
//                            if (spec == null) {
//                                spec = RouteItemsTableAdapter.getSpec(salesBatchList.get(j).getItemId());
//                            }
//                            if (weighingitem == null) {
//                                spec = RouteItemsTableAdapter.getWeighingItem(salesBatchList.get(j).getItemId());
//                            }
//
//                            if (RouteItemsTableAdapter.getSpec(salesBatchList.get(j).getItemId()).equals("Y")) {
//                                StockBatchTableAdapter.update_Total_qty(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), weighingitem);
//                                // InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()), salesBatchList.get(j).getDspSerialId());
//                            } else {
//                                StockBatchTableAdapter.insertSerialData(salesBatchList.get(j));
//                                //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(pos).getpKey()), salesBatchList.get(j).getDspSerialId());
//
//                            }
//
//                    }
//                    //InvoiceDetailTableAdapter.deleteInvoiceDetail(invoiceList.get(pos).getpKey());
//                    //InvoiceHeaderTableAdapter.deleteInvoiceHeader(invoiceList.get(pos).getpKey());
//
//
//                    ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(invoiceList.get(pos).getSaleNumber());
//
//
//                    InvoiceHeaderTableAdapter.updatevoidflag(invoiceList.get(pos).getpKey());
//                    RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(ordID, "N");
////                if(Integer.parseInt(ordID)>0) {
//                    if (!ordID.equals("")) {
//                        Double Orderamount = 0.0;
//                        Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(String.valueOf(invoiceList.get(pos).getCusId()), ordID));
//                        //Orderamount = invamt1;
//                        if (Orderamount > 0) {
//                            CusOrderAmtTableAdapter.updateOrderAmount(String.valueOf(invoiceList.get(pos).getCusId()), Orderamount);
//                        }
//                    }
//                    getcustomerdata();
//                    Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();
//
//                } else {
//                    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                            getResources().getString(R.string.ok), "", "", "");
//                }
//
//            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void deleteInvoice(int pos, String invNo) {
        try {
//        if(languageManager.getLang().equals("en")) {
//            showAlertDialog(invNo, getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", pos);
//        }else {
//            showAlertDialog(invNo, getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.no),getResources().getString(R.string.yes), "deleteA", pos);
//        }
            item_list.clear();
            item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(invoiceList.get(pos).getpKey()));
            if (!getCalculatedBatchNew(item_list, pos).equals("Y")) {
                BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                Bundle bundle = new Bundle();
                bundle.putString("isPage", "summary");
                bundle.putString("itemId", getCalculatedBatchNew(item_list, pos));
                bundle.putString("isIssue", "finalQtyIssue");
                undoDialogFragment.setArguments(bundle);
                undoDialogFragment.show(getSupportFragmentManager(), "undo");
            } else {
//                if (languageManager.getLang().equals("en")) {
                    showAlertDialog(invNo, getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", pos);
//                } else {
//                    showAlertDialog(invNo, getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.no), getResources().getString(R.string.yes), "delete", pos);
//                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void viewPDFInvoice(int pos, String invNo, String DelNoteInvoiceType) {
        try {
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(SalesJobHomeActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", String.valueOf(invoiceList.get(pos).getpKey()));
                intent.putExtra("custid", cusId);
                if (DelNoteInvoiceType.equals("DNS"))
                intent.putExtra("pageFlag", "DelDelNote");
                else
                intent.putExtra("pageFlag", "invoice");
                startActivity(intent);

            } else {
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
                    String dupl_status = InvoiceHeaderTableAdapter.getDuplicateStatus(String.valueOf(invoiceList.get(pos).getpKey()));
                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();

                        PrintMIP480 print = new PrintMIP480(SalesJobHomeActivity.this, String.valueOf(invoiceList.get(pos).getpKey()), cusId, SalesJobHomeActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport", printerlist.get(0).getPrinterModel());
                        print.printData();
                        //finish();

                    } else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();

                        PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(SalesJobHomeActivity.this, String.valueOf(invoiceList.get(pos).getpKey()), cusId, SalesJobHomeActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport", printerlist.get(0).getPrinterModel());
                        print.printData();
                        //finish();
                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                        progressBar.show();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4Printer printer = new Rp4Printer(SalesJobHomeActivity.this, path, macAdd, "inv", String.valueOf(invoiceList.get(pos).getpKey()), cusId, dupl_status);
                        printer.print();
                    }
                } else {
                    printpkey = String.valueOf(invoiceList.get(pos).getpKey());
                    printcustid = cusId;
                    //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                    //        getResources().getString(R.string.ok), "", "Add_printer", null);
                    Intent intent = new Intent(SalesJobHomeActivity.this, BluetoothDevicesListActivity.class);
                    intent.putExtra("Print", "InvoiceReport");
                    intent.putExtra("printcustid", printcustid);
                    intent.putExtra("printpkey", printpkey);
                    startActivity(intent);
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

//        finish();
//        Intent intent = new Intent(SalesJobHomeActivity.this, MainActivity2.class);
//        intent.putExtra("pKey",String.valueOf(invoiceList.get(pos).getpKey()));
//        intent.putExtra("cusID",cusId);
//        startActivity(intent);

    }

    @Override
    public void deleteOnlineInvoice(int pos, String invNo) {
        try{
            item_list.clear();
            item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(invoiceList.get(pos).getpKey()));
            if (!getCalculatedBatchNew(item_list,pos).equals("Y")) {
                BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                Bundle bundle = new Bundle();
                bundle.putString("isPage", "summary");
                bundle.putString("itemId", getCalculatedBatchNew(item_list,pos));
                bundle.putString("isIssue", "finalQtyIssue");
                undoDialogFragment.setArguments(bundle);
                undoDialogFragment.show(getSupportFragmentManager(), "undo");
            }
            else {
                //cus_id=invoiceList.get(pos).getCusId();
                int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(invoiceList.get(pos).getCreatedDate()),
                        invoiceList.get(pos).getCusId());
                String isexists=ARCollectionHeaderTableAdapter.isdataexistwithcustomer(invoiceList.get(pos).getSaleNumber());
                //int count=0;
//                if (count == 0) {
////                    if (ARHeaderArrayList.get(indexValue).getStatus().equals("1")) {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
//                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "deleteOnline", String.valueOf(pos));
////                    } else {
////                        showAlertDialog("", getResources().getString(R.string.The_AR_transaction_not_found_please_check_whether_the_AR_is_synced_or_not),
////                                getResources().getString(R.string.ok), "", "", "");
////                    }
//                }
//                else
//                {
                    if(isexists.equals("1")) {
                        showAlertDialog("", getResources().getString(R.string.Ar_collected_for_this_invoice_you_cannot_delete),
                                getResources().getString(R.string.ok), "", "", "");
                    }
                    else
                    {
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                                getResources().getString(R.string.yes), getResources().getString(R.string.no), "deleteOnline", String.valueOf(pos));
                    }
//                }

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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(SelLastCustomerVisitOfftakeInvoiceTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    getcustomerdata();

                } else {
                    LastVisitSalesTableAdapter.insertRecentSalesData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    SelLastCustomerVisitOfftakeInvoiceJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                    getcustomerdata();
                }

            }
            else if (tag == InsAppExceptionsRouteSeqTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (seqProgressBar.isShowing()) {
                        seqProgressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_number_logging_failed),
                            getResources().getString(R.string.ok), "", "", "");
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.InsAppExceptionsRouteSeqJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (res[0][0].equals("1")) {
                        //  SalesBatchTableAdapter.update_batch_reset();
                        SalesBatchTableAdapter.deleteTempTable();
                        TempRestrictedReturnTableAdapter.deleteTempTable();

                        LoginSharedPref.setIsapprovedReturnGr("N");
                        LoginSharedPref.setIsapprovedReturnBr("N");
                        TemporarySalesRequestTableAdapter.deleteTempSalesRequestTable();
                        PriceChangeTempTableAdapter.deletePriceChangeTable();
                        PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                        TempReturnListTableAdapter.deletePReturnListTable();
                        if (transactionId.equals("0")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                                    "", "start", "");
                        } else {
                            deleteSalesTable();
                            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
                            String invseqnew = RouteTableAdapter.GetNextInvSequence();
                            if (cusData.getRcs_CusType().contains("CS")) {
                                String fieldValue = CustomerTableAdapter.getPaymentSubTypes(cusId);
                                if (fieldValue.contains("POS")) {
                                    payment_type = "POS";
                                } else if (fieldValue.contains("HC")) {
                                    payment_type = "HC";
                                } else if (fieldValue.contains("OP")) {
                                    payment_type = "OP";
                                }

// Use regex to check if the fieldValue contains only one of the values
                                if (fieldValue.matches("(HC|POS|OP){1}") || fieldValue.matches("(HC-|POS-|OP-){1}")) {
                                    if (Integer.parseInt(invseqnew) == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                                getResources().getString(R.string.ok), "", "sequence_error", null);
                                    } else {
                                        Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobDynamicActivity.class);
                                        intent.putExtra("customer_id", cusId);
                                        intent.putExtra("transaction_id", transactionId);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("isPage", "addNewSales");
                                        startActivity(intent);
                                    }

                                } else {
                                    //System.out.println("Contains more than one value");
                                    if (Integer.parseInt(invseqnew) == 0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                                getResources().getString(R.string.ok), "", "sequence_error", null);
                                    } else {
                                        CashTypeFragment cashTypeDialog = new CashTypeFragment();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("customer_id", cusId);
                                        bundle.putString("transaction_id", transactionId);
                                        bundle.putString("isPage", "addNewSales");
                                        cashTypeDialog.setArguments(bundle);
                                        cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    }
                                }


                            } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                                if (Integer.parseInt(invseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", cusId);
                                    bundle.putString("transaction_id", transactionId);
                                    bundle.putString("isPage", "addNewSales");
                                    customerTypeDialog.setArguments(bundle);
                                    customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                }
                            } else {
                                if (Integer.parseInt(invseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    // Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobActivity.class);
                                    Intent intent = new Intent(SalesJobHomeActivity.this, NewSalesJobDynamicActivity.class);
                                    intent.putExtra("customer_id", cusId);
                                    intent.putExtra("transaction_id", transactionId);
                                    intent.putExtra("payment_type", cusData.getRcs_CusType());
                                    intent.putExtra("isPage", "addNewSales");
                                    startActivity(intent);
                                }
                            }

                        }
                        if (seqProgressBar.isShowing()) {
                            seqProgressBar.dismiss();
                        }
                    } else {
                        if (seqProgressBar.isShowing()) {
                            seqProgressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_number_logging_failed),
                                getResources().getString(R.string.ok), "", "", "");
                    }

                    if (seqProgressBar.isShowing()) {
                        seqProgressBar.dismiss();
                    }
                }
            }
                else if (String.valueOf(tag).equals(RecentSalesCusTag)) {
                    if (response.contains(Constants.JSON_NO_DATA)) {
//                rlRepeatPreviousInvoice.setEnabled(false);
//                rlRepeatPreviousInvoice.setAlpha(0.5f);
                        rlRepeatPreviousInvoice.setVisibility(View.GONE);

                    } else {
                        RecentSalesTableAdapter.insertRecentSalesData(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        Constants.RecentSalesCusJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );
//                rlRepeatPreviousInvoice.setEnabled(true);
//                rlRepeatPreviousInvoice.setAlpha(1.0f);
                        if (cusData.getRcs_SalesInvoiceOptions().contains("RPI")) {
                            rlRepeatPreviousInvoice.setVisibility(View.VISIBLE);
                        } else {
                            rlRepeatPreviousInvoice.setVisibility(View.GONE);

                        }

                    }
                }
                else if (String.valueOf(tag).equals(suggestedSalesReqTag)) {
                    if (response.contains(Constants.JSON_NO_DATA)) {

                    }
                    else
                    {
                        //  try {
                        SuggestedSalesReqTableAdapter.deleteSuggestedSalesReqItems();
                        key = SuggestedSalesReqTableAdapter.insertAllSuggestSalesReqItems(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        suggestedSalesReqJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );
                        if (cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {
                            if (key == 0) {
//                relSuggested.setEnabled(false);
//                relSuggested.setAlpha(0.5f);
                                relSuggested.setVisibility(View.GONE);
                            } else {
                                if (cusData.getCustCategoryType().equals("NC")) {
//                    relSuggested.setEnabled(true);
//                    relSuggested.setAlpha(1.0f);
                                    relSuggested.setVisibility(View.VISIBLE);

                                } else {

                                    relSuggested.setVisibility(View.GONE);

                                }
                            }
                        } else {
                            relSuggested.setVisibility(View.GONE);

                        }

//                        if (cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {
//                            if (cusData.getCustCategoryType().equals("NC")) {
////                            relSuggested.setEnabled(true);
////                            relSuggested.setAlpha(1.0f);
//                                relSuggested.setVisibility(View.VISIBLE);
//                            } else {
////                            relSuggested.setEnabled(false);
////                            relSuggested.setAlpha(0.5f);
//                                relSuggested.setVisibility(View.GONE);
//
//                            }
//                        } else {
//                            relSuggested.setVisibility(View.GONE);
//
//                        }




                        if (cusData.getRcs_SalesInvoiceOptions().contains("OTS")) {
                            relOffTakeSales.setEnabled(true);
                            relOffTakeSales.setAlpha(1.0f);
                            relOffTakeSales.setVisibility(View.VISIBLE);
                        } else {

                            relOffTakeSales.setEnabled(false);
                            relOffTakeSales.setAlpha(0.5f);
                            relOffTakeSales.setVisibility(View.GONE);
                        }
//                }catch (Exception e) {
//                    e.printStackTrace();
//                    if (logFile != null) {
//                        logFile.generateHeadLineLog(Constants.suggestedSalesReqPHP);
//                        logFile.generateKeyValueLog("response", response);
//                        logFile.generateKeyValueLog("exception", e.toString());
//                    }
//
//                }
                    }

                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }


                }
                /// ///////////////////////////////

                else if (String.valueOf(tag).equals(voidSalesReqTag))
                {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidSalesReqJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (Integer.parseInt(res[0][0]) > 0) {
                        String ordID="0";
                        item_list.clear();
                        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(invoiceList.get(sup).getpKey()));
                        for (int i = 0; i < item_list.size(); i++) {
                            ordID=item_list.get(i).getOrd_ID();
                            int qty = 0;
                            double qtyn = 0;
                            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                    qty = -qty;
                                    FocTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty, invoiceList.get(sup).getCusId());
                                }else{
                                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                    qtyn = -qtyn;
                                    FocTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn, invoiceList.get(sup).getCusId());
                                }
                            }
                            else {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                }else {

                                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                }
                            }

                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                                }else{
                                    BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn);
                                }
                            } else {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    StockTableAdapter.updateStockQtySales(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());}
                                else{
                                    StockTableAdapter.updateStockQtySales(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item());
                                }
                            }
                            if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR")  || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                batchList.clear();
                                if (item_list.get(i).getRetType().equals("RE")) {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(invoiceList.get(sup).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
                                } else {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(invoiceList.get(sup).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
                                }
                                String batchQtyGR;
                                String batchQtyBR;
                                int batcQty = 0;
                                double batcQtyd = 0;
                                for (int j = 0; j < batchList.size(); j++) {
                                    if (batchList.get(j).getSpec().equals("Y")) {
                                        batchQtyGR = StockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        if(item_list.get(i).getWeighing_item().equals("N")) {
                                            batcQty = Integer.parseInt(batchList.get(j).getBatchQty());
                                        }else {
                                            batcQtyd = Double.parseDouble(batchList.get(j).getBatchQty());
                                        }
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
                                                BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                                    int batchUpdateQty = Integer.parseInt(batchQtyBR) - batcQty;
                                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
                                                }else{
                                                    double  batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQtyd;
                                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                                }
//                                                BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        } else {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
                                                StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                if(batchList.get(j).getWeighingItem().equals("N")) {
                                                    int batchUpdateQty = Integer.parseInt(batchQtyGR) - batcQty;
                                                    StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
                                                }else{
                                                    double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQtyd;
                                                    StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                                }
//                                                StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        }

//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                                    }
                                    else
                                    {
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                                            BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        } else {
                                            StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        }
//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                                    }

                                    ReturnBatchDataTableAdapter.updateUploadFlag("Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(invoiceList.get(sup).getpKey()));

                                }
                            }
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
                                    int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
                                    int NewHQty = Hqty + VoidHqty;
                                    int NewLQty = Lqty + VoidLqty;
                                    ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                            item_list.get(i).getRet_Invoice_No());
                                }else{
                                    double Hqty = Double.parseDouble(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    double Lqty = Double.parseDouble(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    double VoidHqty = Double.parseDouble(item_list.get(i).getCaseQty());
                                    double VoidLqty = Double.parseDouble(item_list.get(i).getPieceQty());
                                    double NewHQty = Hqty + VoidHqty;
                                    double NewLQty = Lqty + VoidLqty;
                                    ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                            item_list.get(i).getRet_Invoice_No());
                                }
                            }
                        }

                        salesBatchList.clear();
                        salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(String.valueOf(invoiceList.get(sup).getpKey()));
                        for (int j = 0; j < salesBatchList.size(); j++) {
                            // if (item_list.get(i).getTransactionType().equals(salesBatchList.get(j).getTransType())) {

                            if (RouteItemsTableAdapter.getSpec(salesBatchList.get(j).getItemId()).equals("Y")) {
                                StockBatchTableAdapter.update_Total_qty(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), salesBatchList.get(j).getWeighingItem());
                                //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()), salesBatchList.get(j).getDspSerialId());
                            } else {
                                StockBatchTableAdapter.insertSerialData(salesBatchList.get(j));
                                //  InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()), salesBatchList.get(j).getDspSerialId());
                            }
                            //}
                        }
                        ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(invoiceList.get(sup).getSaleNumber());
                        InvoiceHeaderTableAdapter.updatevoidflagAH(invoiceList.get(sup).getpKey(), "", "");
                        RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(ordID,"N");
                        invoiceList.get(sup).setVoidFlag("1");
                        if (invoiceList.get(sup).getPayment_type().equals("CR")) {
                            Double Orderamount = 0.0;
                            Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(invoiceList.get(sup).getCusId(), invoiceList.get(sup).getOrd_ID()));
                            if (Orderamount > 0) {
                                CusOrderAmtTableAdapter.updateOrderAmount(invoiceList.get(sup).getCusId(), Orderamount);
                            }
                        }

                        insertVanStockPhp(sup);

                        //   invoiceListAdapter.notifyItemChanged(sup);


                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
                    }
                }
            }
                /// //////////////////////////////
                /// /////////////////////////
                else if (String.valueOf(tag).equals(InsVanStockTag))
                {

                        if (response.contains(Constants.JSON_NO_DATA)) {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                        } else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("Success")) {
                                    int sup = (int) supplementary;
                                    salesJobHomeAdapter.notifyItemChanged(sup);
                                } else {
                                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                      }
                }
                /// //////////////////////////
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(suggestedSalesReqTag)) {
            if(cusData.getRcs_SalesInvoiceOptions().contains("FCS")) {
                if (cusData.getCustCategoryType().equals("NC")) {
//                    relSuggested.setEnabled(true);
//                    relSuggested.setAlpha(1.0f);
                    relSuggested.setVisibility(View.VISIBLE);
                } else {
//                    relSuggested.setEnabled(false);
//                    relSuggested.setAlpha(0.5f);
                    relSuggested.setVisibility(View.GONE);

                }
            }
            else{
                relSuggested.setVisibility(View.GONE);
            }
            if(cusData.getRcs_SalesInvoiceOptions().contains("OTS"))
            {
                relOffTakeSales.setEnabled(true);
                relOffTakeSales.setAlpha(1.0f);
                relOffTakeSales.setVisibility(View.VISIBLE);
            }
            else
            {

                relOffTakeSales.setEnabled(false);
                relOffTakeSales.setAlpha(0.5f);
                relOffTakeSales.setVisibility(View.GONE);
            }
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Ok), "", "suggestedSales","");
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.suggestedSalesReqPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if (String.valueOf(tag).equals(InsAppExceptionsRouteSeqTag)) {
            if (seqProgressBar.isShowing()) {
                seqProgressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
        else if (String.valueOf(tag).equals(SelLastCustomerVisitOfftakeInvoiceTag)) {
            if (seqProgressBar.isShowing()) {
                seqProgressBar.dismiss();
            }
            getcustomerdata();
            //showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }

    }


    public void insertVanStockPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsVanStockPHP)
                    .setTag(Constants.InsVanStockTag)
                    .setKeys(Constants.InsVanStockRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(pos)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private String getVanStockItemsJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        //        ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
        //        vanStock_list = StockTableAdapter.getAllItemsGRBR();
        vanStock_list = StockTableAdapter.getAllItemsGRBR();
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

    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                //showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                //        "", "PrintError", "");
                Intent intent = new Intent(SalesJobHomeActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "InvoiceReport");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);

            }
        });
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
    private String getCalculatedBatchNew(ArrayList<SalesDetailDataModel> sales_details,int pos) {
        String itemId="";
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                if ((sales_details.get(i).getSpec().equals("Y"))) {
                    //  double upcHDb = Double.parseDouble(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(sales_details.get(i).getHigherUpc())));
                    // double upcLDb = Double.parseDouble(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(sales_details.get(i).getLowerUpc())));
                    double upcHDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedHigherUom()));
                    double upcLDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedLowerUom()));
                    double batchTotal = 0.00;
                    ArrayList<BatchArrayList> model;
                    double salesTotal = Double.parseDouble(sales_details.get(i).getCaseQty()) * upcHDb + Double.parseDouble(sales_details.get(i).getPieceQty())*upcLDb;
                    if (sales_details.get(i).getTransactionType().equals("GR") || sales_details.get(i).getTransactionType().equals("BBFGR")  || sales_details.get(i).getTransactionType().equals("BR") || sales_details.get(i).getTransactionType().equals("BBFBR")) {

                        batchList.clear();
                        if (sales_details.get(i).getRetType().equals("RE")) {
                            model = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(invoiceList.get(pos).getpKey()), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType(), sales_details.get(i).getRet_Invoice_No());
                        } else {
                            model = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(invoiceList.get(pos).getpKey()), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType());
                        }
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(model.get(j).getBatchQty());

                        }
                    }
                    else {
                        // model = InvoiceBatchTableAdapter.getAllBatchUploadDataWithHeadr(String.valueOf(invoiceList.get(pos).getpKey()));
                        model = InvoiceBatchTableAdapter.getAllBatchUploadDataWithHeadrSummary(String.valueOf(invoiceList.get(pos).getpKey()),sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType());

                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(model.get(j).getLiQty());

                        }
                    }

                    if (salesTotal == batchTotal) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = sales_details.get(i).getCld_itm_id();
                        } else {
                            itemId = itemId + "," + sales_details.get(i).getCld_itm_id();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Invoice Void Customer Inside Item Level Qty And Batch Qty Mismatch");
                            logFile.generateKeyValueLog("Item Code", RouteItemsTableAdapter.getSingleItemCode(sales_details.get(i).getCld_itm_id()));
                            logFile.generateKeyValueLog("Item Total", String.valueOf(salesTotal));
                            logFile.generateKeyValueLog("Batch Total", String.valueOf(batchTotal));

                        }
                    }

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        if(itemId.equals("")){
            return "Y";
        }
        else {
            return itemId;
        }

    }

}