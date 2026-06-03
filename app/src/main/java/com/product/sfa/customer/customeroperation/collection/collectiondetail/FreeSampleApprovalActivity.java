package com.product.sfa.customer.customeroperation.collection.collectiondetail;

//import androidx.annotation.NonNull;
//import androidx.annotation.RequiresApi;
import com.product.sfa.KPIs.RequiresApi;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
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

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.github.gcacace.signaturepad.views.SignaturePad;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadtransfer.ItemApprovalStatusTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.promotionreview.PromotionReviewDataModel;
import com.product.sfa.promotion.promotionreview.PromotionReviewListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.ItemDataModel;
import com.product.sfa.utils.spinner.ItemUOMDataModel;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderRequestImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerOrderTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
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
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.io.ByteArrayOutputStream;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetFreeSampleApprovalDetailStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetFreeSampleApprovalDetailStatusTag;
import static com.product.sfa.utils.volley.Constants.GetFreeSampleApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetFreeSampleApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusTag;

public class FreeSampleApprovalActivity extends AppCompatActivity implements CustomAlertDialogOld.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<SalesOrderDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<ItemUOMDataModel> ItemUOM = new ArrayList<>();
    private ArrayList<ItemDataModel> Item = new ArrayList<>();

    Double d=0.000;
    Double DiscNew=0.0;
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private ArrayList<PromotionReviewDataModel> pomotionReview = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> AssgnQtyArray = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> QualQtyArray = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItemArray = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> Salesitem_list = new ArrayList<>();
    private ArrayList<SalesOrderDetailsDataModel> item_list_new = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    ImageView ivBack, ivSearch, ivClear,ivFilter,ivDot,ivMenu;
    Button btnProceed,btnEdit;
    RelativeLayout rl_title,rlFilterCollection,rlPdf,rlBack;
    CardView cvPdf;
    EditText etSearch;
    int x=0;
    View filter_layout;
    DrawerLayout dl_filter;
    RelativeLayout rl_refresh;

    String imageCalled = "";
    String remarks,List,pKey,Type,header_id;
    SignaturePad signaturePad;

    TextView tv_status,vatDisc,tot,tvActivityTitle,tvSubTotal,tvVat,tvexpecteddeldate,tvTotalAmount,tvLineTotal,tvNoData,tvCurrency,tvTotalAmountValue;
    View albView;
    private CollectionDetailAdapter collection_ItemsAdapter;
    private CollectionSummaryAdapter collection_draftItemsAdapter;
    private FreeSampleApprovalAdapter approvalAdapter;
    public ProgressBar progressBar;
    String customer_id, TransID,expecteddate,transaction_id, isPage, collectionNumber = "", comments = "",headId,orderId,ordNumber,headIdRecent,payment_type;
    String clrID,typee;
    Handler handler = new Handler();
    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    RecyclerView rvFilterByCategory;

    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    String stvSubTotal,stvVat,stvTotalAmountValue;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    LanguageManager languageManager;
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<CategoryDataModel> cat_list = new ArrayList<>();
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private ArrayList<SubCategoryDataModel> subCat_list = new ArrayList<>();
    private FilterByCategoryAdapter filterByCategoryAdapter;

    private static CollectionDetailDraftActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    //pagination
    LinearLayoutManager layoutManager;
    LinearLayoutManager layoutManager1;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int AllRejectFlag=0,totalItemCount=0;
    int i = 1;
    int called =0;
    String Returnid;
    String headerID;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerOrderTypeTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            SuggestedOrderReqTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PromotionDetailAssignmentTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            PromotionDetailQualificationTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            CollectionDetailTableAdapter.init(this);
            CollectionHeaderTableAdapter.init(this);
            LocationTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RecentOrdersTableAdapter.init(this);
            FilterTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            RouteTableAdapter.init(this);
            OrderARInvoiceImageAndPdfTableAdapter.init(this);
            OrderRequestImageAndPdfTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_free_sample_approval);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            setCategorySpinner();
            listener();
            getcustomerdata();
            client = LocationServices.getFusedLocationProviderClient(this);
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }

            IntentFilter filter = new IntentFilter("order");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//        registerReceiver(broadcast_reciever, filter);
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Unregister the receiver when not needed anymore
//        unregisterReceiver(broadcast_reciever);
    }
    private void getcustomerdata(){

//        orderfg();
        try {

            DiscNew = 0.0;
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = TemporaryOrderRequestTableAdapter.getdetaildata();
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getPrdNameArabic());
                }
                model.setPrdCode(list.get(i).getPrdCode());
                model.setOdd_TransType(list.get(i).getType());
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setApproval_status(list.get(i).getApproval_status());
                model.setAppStatus((TemporaryOrderRequestTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id())));
                model.setHeaderID(TemporaryOrderRequestTableAdapter.getHeaderID(list.get(i).getCld_itm_id()));
                //model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                model.setCatId(list.get(i).getCatId());
                model.setDiscount(list.get(i).getDiscount());
                model.setVatPercent(list.get(i).getVatPercent());
                DiscNew = DiscNew + list.get(i).getDiscount();
                model.setSubCatID(list.get(i).getSubCatId());
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setCasePrice(list.get(i).getH_uom_price());
                model.setPiecePrice(list.get(i).getL_uom_price());
                model.setLowerUpc(list.get(i).getH_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                //model.setItmImage(list.get(i).getPrdImage());
                model.setIndex(i);
                collection_details.add(model);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            approvalAdapter.notifyDataSetChanged();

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
    protected void onResume() {
        super.onResume();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
            }
        }, 1);

//        }
    }
    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("collection");

//        Intent intent = new Intent(FreeSampleApprovalActivity.this, CollectionDetailActivity.class);
//        intent.putExtra("customer_id", customer_id);
//        intent.putExtra("header_id", header_id);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("payment_type", payment_type);
//        isPage = "newedit";
//        intent.putExtra("isPage", isPage);
//        intent.putExtra("remarks", comments);
//        intent.putExtra("Type", Type);
//
//        startActivity(intent);
        finish();
    }
//    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
//        @Override
//        public void onReceive(Context arg0, Intent intent) {
//            String action = intent.getAction();
//            if (action.equals("order")) {
//                finish();
////                String Comment, isPage, date, pKey,transactionId,collectionNumber1,customerId;
////                String Index;
////                Comment = intent.getStringExtra("Comment");
////                isPage = intent.getStringExtra("isPage");
////                date = intent.getStringExtra("date");
////                pKey = intent.getStringExtra("pKey");
////                transactionId = intent.getStringExtra("transaction_id");
////                collectionNumber1 = intent.getStringExtra("collectionNumber");
////                customerId = intent.getStringExtra("customer_id");
//////                called = 1;
////                Bitmap signatureBitmap = null;
////                byte[] byteArray = intent.getByteArrayExtra("signature");
////                if (byteArray != null) {
////                    signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
////                    // Now you have the signature bitmap to use in this activity
////                    // Do whatever you want with the signatureBitmap
////                }else {
////
////                }
////                saveToDb(Comment, isPage, date, pKey,signatureBitmap);
//
////                saveToDb(Comment, isPage, date,signatureBitmap,transactionId,collectionNumber1,customerId);
//            }
//
//        }
//    };

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            pKey = getIntent().getStringExtra("pKey");
            List = getIntent().getStringExtra("transaction_id");
            remarks = getIntent().getStringExtra("remarks");
            customer_id = getIntent().getStringExtra("customer_id");
            Type = getIntent().getStringExtra("Type");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            header_id = getIntent().getStringExtra("header_id");
            Returnid = getIntent().getStringExtra("Returnid");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");
        pKey = savedInstanceState.getString("pKey");
        List = savedInstanceState.getString("List");
        remarks = savedInstanceState.getString("remarks");
        customer_id = savedInstanceState.getString("customer_id");
        payment_type = savedInstanceState.getString("payment_type");
        Type = savedInstanceState.getString("Type");
        transaction_id = savedInstanceState.getString("transaction_id");
        header_id = savedInstanceState.getString("header_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("isPage", isPage);
        outState.putString("pKey", pKey);
        outState.putString("List", List);
        outState.putString("remarks", remarks);
        outState.putString("Type", Type);
        outState.putString("payment_type", payment_type);
        outState.putString("transaction_id", transaction_id);
        outState.putString("header_id", header_id);
    }
    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            if (isPage.equals("freeSample")) {
                tvSubTotal.setText("0.00");
                stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
                tvVat.setText("0.00");
                stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                tvTotalAmount.setText("0.00");
                tot.setText("0.00");
                String s = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent);
                d = Double.parseDouble(s);
                vatDisc.setText("0.00");
                tvTotalAmountValue.setText("0.00");
                stvTotalAmountValue = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent) + " ");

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
            btnProceed = findViewById(R.id.btn_proceed_collection_detail);
            btnEdit = findViewById(R.id.btn_Quotation_collection_detail);
            vatDisc = findViewById(R.id.tv_vat_disc_collection_Detail);
            rl_refresh = findViewById(R.id.rl_refresh);
            tv_status = findViewById(R.id.tv_pending_approval);

            tvexpecteddeldate = findViewById(R.id.tv_exp_date_value);
            tot = findViewById(R.id.tv_tot_val_collection_Detail);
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
            orderTypeList = new ArrayList<>();
            itemList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            filterBySubCategoryArrayLists = new ArrayList<>();
            filterByCategoryArrayLists = new ArrayList<>();
            new DismissKeyboard(this, findViewById(R.id.const_collection_details));
            if (logFile == null)
                logFile = new LogFile(this);
            //filter
//        filter_layout = findViewById(R.id.go_filter);
//        dl_filter = findViewById(R.id.const_collection_details);
//        ivFilterClose = filter_layout.findViewById(R.id.iv_close_filter);
//        rvFilterByCategory = filter_layout.findViewById(R.id.rv_filter_by_category);
////        tvClearFilterByCategory = filter_layout.findViewById(R.id.tv_clear_filter_by_category);
//        tvClearAll = filter_layout.findViewById(R.id.tv_clearall_filter);
//        tvApplyFilter = filter_layout.findViewById(R.id.tv_apply_filter);
//        filterBySubCategoryArrayLists = new ArrayList<>();
//        filterByCategoryArrayLists = new ArrayList<>();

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

            categoryAdapter = new SpinnerAdapter(FreeSampleApprovalActivity.this, categoryList);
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

            subCatAdapter = new SpinnerAdapter(FreeSampleApprovalActivity.this, subCatList);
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
            if (isPage.equals("freeSample")) {
                tvActivityTitle.setText(getResources().getString(R.string.free_sample_order));
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if ("Y".equals(cusData.getRcs_EnableFreeSampleOrderApproval())) {
                    btnProceed.setVisibility(View.INVISIBLE);
                } else {
                    btnProceed.setVisibility(View.VISIBLE);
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
    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);

            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            approvalAdapter = new FreeSampleApprovalAdapter(this, collection_details, "approval");
            rvItems.setAdapter(approvalAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {

                finish();
            });
            rl_refresh.setOnClickListener(view -> {
                getApprovalStatus();
            });

            btnProceed.setOnClickListener(view -> {
                if (AllRejectFlag != totalItemCount) {
                    Intent intent = new Intent(FreeSampleApprovalActivity.this, CollectionSummaryActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", pKey);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", Type);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    intent.putExtra("expecteddate", "");
                    intent.putExtra("paymentType", payment_type);
                    intent.putExtra("approval_header_id", headerID);
                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    startActivity(intent);
                    finish();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), "All items have been rejected. Unable to proceed.",
                            getResources().getString(R.string.ok), "", "");
                }

            });

            btnEdit.setOnClickListener(view -> {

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
                    approvalAdapter.updateList(filter(editable.toString().toLowerCase()));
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


            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

                    if (!categoryList.get(position).getId().equals(0))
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetFreeSampleApprovalHeaderStatusPHP)
                    .setTag(GetFreeSampleApprovalHeaderStatusTag)
                    .setKeys(Constants.GetFreeSampleApprovalHeaderStatusKeys)
                    .setValues(new String[]{customer_id,LoginSharedPref.getRouteId(),
                            Returnid})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            for (int i = 0; i < collection_details.size(); i++) {
                CollectionReqDetailsDataModel model = collection_details.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId())) {
                        list.add(model);
                    }
                } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                    if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatID())) {
                        list.add(model);
                    }
                }
            }
            approvalAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }


            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {

            if (String.valueOf(tag).equals("share")) {

                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    String[] sup = (String[]) supplementaryValues;
                    Intent intent = new Intent(FreeSampleApprovalActivity.this, PdfCreatorActivity.class);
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
//                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
//                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        Print print = new Print(col.this,  String.valueOf(APHeaderArrayList.get(Pos).getpKey()),  APHeaderArrayList.get(Pos).getCusID(), AdvPaymentHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                        print.printData();
//                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(AdvPaymentHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(APHeaderArrayList.get(Pos).getpKey()), APHeaderArrayList.get(Pos).getCusID(), dupl_status);
//                        printer.print();
//                    }
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                getResources().getString(R.string.ok), "", "norpprinter");

                    }

                }
            } else if (String.valueOf(tag).equals("success")) {

                finish();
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
        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    // Function to check if a given date is a weekend
    private boolean isWeekend(Calendar calendar) {
        String weekendDays = LoginSharedPref.getWeekendDays();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        switch (dayOfWeek) {
            case Calendar.SUNDAY:
                return weekendDays.contains("Sun");
            case Calendar.MONDAY:
                return weekendDays.contains("Mon");
            case Calendar.TUESDAY:
                return weekendDays.contains("Tue");
            case Calendar.WEDNESDAY:
                return weekendDays.contains("Wed");
            case Calendar.THURSDAY:
                return weekendDays.contains("Thu");
            case Calendar.FRIDAY:
                return weekendDays.contains("Fri");
            case Calendar.SATURDAY:
                return weekendDays.contains("Sat");
            default:
                return false;
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == GetFreeSampleApprovalHeaderStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetFreeSampleApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][0].equals("Action Taken")) {
                                btnProceed.setVisibility(View.INVISIBLE);
                                tv_status.setText(getResources().getString(R.string.action_taken));
                                headerID = res[0][1];
                                getApprovalItemLevelStatus();
                                rl_refresh.setVisibility(View.GONE);
                            } else {
                                tv_status.setText(getResources().getString(R.string.Pending));
                                btnProceed.setVisibility(View.INVISIBLE);
                            }


                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetFreeSampleApprovalHeaderStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            } else if (tag == GetFreeSampleApprovalDetailStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
//                getConfirmData();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetFreeSampleApprovalDetailStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                model.setHeaderId(headerID);
                                TemporaryOrderRequestTableAdapter.updateItemById(res[i][0], res[i][1],headerID);
                                approvalList.add(model);
                                if (res[i][0].equals("Rejected"))
                                    AllRejectFlag = AllRejectFlag + 1;
                                totalItemCount = i + 1;

                            }
//                    collection_draftItemsAdapter.notifyDataSetChanged();
                            getcustomerdata();
//                    ItemApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
                            RouteTableAdapter.UpdateTransferSequence();
                            progressBar.dismiss();
                            btnProceed.setText(getString(R.string.Proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {

                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                        x++;
//                getConfirmData();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetFreeSampleApprovalDetailStatusPHP);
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

    private void getApprovalItemLevelStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetFreeSampleApprovalDetailStatusPHP)
                    .setTag(GetFreeSampleApprovalDetailStatusTag)
                    .setKeys(Constants.GetFreeSampleApprovalDetailStatusKeys)
                    .setValues(new String[]{customer_id,LoginSharedPref.getRouteId(),Returnid})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == GetFreeSampleApprovalHeaderStatusTag){
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetFreeSampleApprovalHeaderStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag == GetFreeSampleApprovalDetailStatusTag){
            if (progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetFreeSampleApprovalDetailStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }
}