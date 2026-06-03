package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.SuppressLint;
import android.content.DialogInterface;


import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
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
import com.product.sfa.InvoiceBatchLmdDeliveryTableAdapter;
import com.product.sfa.InvoiceHeaderLMDDeliveryTableAdapter;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.CashCustomerDialogFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch.DeliveryBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.promotion.PromotionListActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchLmdTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class InvoiceSummaryDeliveryActivity extends AppCompact implements InvoiceSummaryDeliveryListener, CustomAlertDialog.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener,DeliveryDetailsListener,ApprovalTCListener{

    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<DeliveryDetailNewDataModel> deliveryDetailList = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batch_list_serial = new ArrayList<>();
    ImageView ivBack, ivPaymentStatusimage,ivSearch,ivClear;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubToatl;
    TextView tvFocValue,tvFocDiscount,tvFocVat,tvFocSubToatl,tvTotalInvoiceAmt;
    ImageView ivDot, ivFilter,ivPriceUpdate;
    Button btnProceed;
    RelativeLayout rlTitle,rlPriceUpdate;
    EditText etSearch;
    String delNumber,invoiceStatus="";
    TextView tvActivityTitle,tvNoData,tvPaymentStatus,tvPriceUpdate;
    View albView, albView2;
    private InvoiceSummaryDeliveryAdapter invoiceSummaryAdapter;
    public ProgressBar progressBar;
    String customer_id, transaction_id, isPage, payment_type,isPickUpOrder,lpoNumber;
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<PriceChangeDataModel> price_list = new ArrayList<>();

    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    LanguageManager languageManager;

    DrawerLayout dl_filter;
    View filter_layout;
    ImageView ivFilterClose;
    RecyclerView rvFilterByCategory;
    ConstraintLayout clFooter;
    Handler handler = new Handler();
    TextView tvClearAll, tvApplyFilter;
    Double DiscNew=0.0;
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    String trans_id,type,header_id,dsp_id,routeType,qtychange,deliveryNumber,deliveryType,deliveryTypeName,departmentId,deliveryNumberLoadIn,dlnId;
    String sSalesSubTotal,dspOrderId;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    InvoiceSummaryListener listener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SalesTransactionDeliveryHeaderTableAdapter.init(this);
        SalesTransactionDeliveryDetailTableAdapter.init(this);
        CusOrderAmtTableAdapter.init(this);
        PriceChangeTempTableAdapter.init(this);
        //InvoiceHeaderTableAdapter.init(this);
        //InvoiceDetailTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        ReturnItemsTableAdapter.init(this);
        //StockTableAdapter.init(this);
        //BadStockTableAdapter.init(this);
        FocTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        AssignmentQtyTableAdapter.init(this);
        LineItemDiscTableAdapter.init(this);
        QualificationQtyTableAdapter.init(this);
        PromotionDetailAssignmentTableAdapter.init(this);
        PromotionDetailQualificationTableAdapter.init(this);
        PromotionDetailAssignmentTableAdapterSL.init(this);
        PromotionDetailQualificationTableAdapterSL.init(this);
        DeliveryDetailTableAdapter.init(this);
        DeliveryHeaderTableAdapter.init(this);
        NewDeliveryHeaderTableAdapter.init(this);
        NewDeliveryDetailTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        PartialDeliveryApprovalHeaderTableAdapter.init(this);
        PartialDeliveryApprovalDetailTableAdapter.init(this);
        PriceChangeDeliveryTableAdapter.init(this);
        PriceChangeTempTableAdapter.init(this);
        InvoiceHeaderLMDDeliveryTableAdapter.init(this);
        InvoiceDetialLmdDeliveryTableAdapter.init(this);
        SalesTransactionDeliveryDetailTableAdapter.init(this);
        SalesTransactionDeliveryHeaderTableAdapter.init(this);
        InvoiceBatchLmdTableAdapter.init(this);
        InvoiceBatchLmdDeliveryTableAdapter.init(this);
        SalesBatchTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_invoice_summary_delivery);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();

        getCustomerData();
        setCategorySpinner();
        getFooterData();
        listener();
        checkLocationPermission();
        client = LocationServices.getFusedLocationProviderClient(this);
        setLocationListener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        //String paymentType = DeliveryHeaderTableAdapter.getIsCashPaidStatus(dsp_id);

    }



    @Override
    protected void onResume() {
        super.onResume();
//        progressBar.setCancelable(false);
//        progressBar.show();
    }

    private void getFooterData() {
        item_header_list= SalesTransactionDeliveryHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
        for (int i = 0; i < item_header_list.size(); i++) {

            tvSalesValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalSalesAmt()+DiscNew));
            Double disc=0.0;
            disc=DiscNew;
            tvSalesDiscount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disc));
            tvSalesVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getVat()));

            Double subSalesTotal=item_header_list.get(i).getTotalSalesAmt()+item_header_list.get(i).getVat();//- disc ;

            tvSalesSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalSalesAmt()));// subSalesTotal
            sSalesSubTotal=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subSalesTotal));

            Double TotalInvoice=subSalesTotal;
            tvTotalInvoiceAmt.setText(" "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", TotalInvoice));
            SalesTransactionDeliveryHeaderTableAdapter.updateInvoiceAmount(transaction_id,TotalInvoice,DiscNew);





        }
        if(PriceChangeTempTableAdapter.IsItemExistsInDb(dsp_id) > 0){
            tvPriceUpdate.setVisibility(View.VISIBLE);
            ivPriceUpdate.setVisibility(View.VISIBLE);
            rlPriceUpdate.setVisibility(View.VISIBLE);
        }
        else {
            tvPriceUpdate.setVisibility(View.GONE);
            ivPriceUpdate.setVisibility(View.GONE);
            rlPriceUpdate.setVisibility(View.GONE);
        }
    }


    private void getCustomerData() {
        progressBar.setCancelable(false);
        progressBar.show();
        summaryList.clear();
        DiscNew=0.0;
        long headerkey = SalesTransactionDeliveryHeaderTableAdapter.GetSalesHeaderID(transaction_id);
        delNumber = SalesTransactionDeliveryHeaderTableAdapter.GetDelNumber(transaction_id);
        item_list = SalesTransactionDeliveryDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
        for (int i = 0; i < item_list.size(); i++) {
            InvoiceSummaryArrayList model = new InvoiceSummaryArrayList();
            if(languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getCld_itm_id()));
            }else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(item_list.get(i).getCld_itm_id()));
            }
            model.setItm_id(item_list.get(i).getCld_itm_id());
            model.setItemDesc(item_list.get(i).getItemDesc());
            model.setItm_code(item_list.get(i).getItm_code());
            model.setInvoiceType(item_list.get(i).getTransactionType());
            model.setLineTotal(item_list.get(i).getLineTotal());
            model.setDisc_amt(item_list.get(i).getDiscount());
            model.setDisc_percentage(item_list.get(i).getDisc_percentage());
            Double tot=Double.parseDouble(item_list.get(i).getLineTotal())-Double.parseDouble(item_list.get(i).getDiscount());
            Double vatper=Double.parseDouble(item_list.get(i).getVatPercent());
            Double vat=tot*vatper/100;
            model.setVat(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", vat));
//            SalesTransactionDetailTableAdapter.updateVat(item_list.get(i).getTransactionType(),item_list.get(i).getCld_itm_id(),String.valueOf(vat));
            DiscNew=DiscNew+Double.parseDouble(item_list.get(i).getDiscount());
            model.setCasePrice(item_list.get(i).getCasePrice());
            model.setPiecePrice(item_list.get(i).getPiecePrice());
            model.setCaseQty(item_list.get(i).getCaseQty());
            model.setPieceQty(item_list.get(i).getPieceQty());
            model.setHUom(item_list.get(i).getHUom());
            model.setLUom(item_list.get(i).getLUom());
            model.setCatId(item_list.get(i).getCatID());
            model.setSubCatId(item_list.get(i).getSubCatID());
            model.setEnableDeliveryHold(item_list.get(i).getEnableDeliveryHold());
            model.setWeighing_item(item_list.get(i).getWeighing_item());
            model.setSpec(item_list.get(i).getSpec());
            model.setPriceUpdateFlag(item_list.get(i).getPriceUpdateFlag());
            model.setItemPrice(item_list.get(i).getItemPrice());
            model.setLoseInTransit(item_list.get(i).getLoseInTransit());
            model.setReasonCode(item_list.get(i).getReasonCode());
            model.setTransType(item_list.get(i).getTransactionType());


            summaryList.add(model);
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        invoiceSummaryAdapter.notifyDataSetChanged();
    }




    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_invoice_summary);
        etSearch = findViewById(R.id.et_search_invoice_summary);
        ivClear = findViewById(R.id.iv_clear_invoice_summary);
        btnProceed = findViewById(R.id.btn_proceed_order_request_details);
        ivDot = findViewById(R.id.iv_greendot_invoice_summary);
        ivFilter = findViewById(R.id.iv_filter_invoice_summary);
        tvNoData = findViewById(R.id.tv_nodata_invoice_summary);
        rlTitle = albView.findViewById(R.id.rl_back);
        tvSalesValue = findViewById(R.id.tv_sales_value_invoice_summary);
        tvSalesDiscount = findViewById(R.id.tv_sales_discount_invoice_summary);
        tvSalesVat = findViewById(R.id.tv_sales_vat_invoice_summary);
        tvSalesSubTotal = findViewById(R.id.tv_sales_sub_total_invoice_summary);
        tvTotalInvoiceAmt = findViewById(R.id.tv_total_val_order_request_details);
        tvPriceUpdate = findViewById(R.id.tv_price_update);
        ivPriceUpdate = findViewById(R.id.iv_price_update_image);
        clFooter = findViewById(R.id.const_total);
        languageManager = new LanguageManager(this);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tvPaymentStatus = findViewById(R.id.tv_payment_status);
        rlPriceUpdate = findViewById(R.id.rl_price_update);
//        ivPaymentStatusimage = findViewById(R.id.iv_payment_status);


        progressBar = new ProgressBar(this);

        //        filter

//        filter_layout = findViewById(R.id.go_filter);
//        dl_filter = findViewById(R.id.layout_invoice_summary);
//        ivFilterClose = filter_layout.findViewById(R.id.iv_close_filter);
//        rvFilterByCategory = filter_layout.findViewById(R.id.rv_filter_by_category);
//        tvClearAll = filter_layout.findViewById(R.id.tv_clearall_filter);
//        tvApplyFilter = filter_layout.findViewById(R.id.tv_apply_filter);

        if (logFile == null)
            logFile = new LogFile(this);

        new DismissKeyboard(this, findViewById(R.id.layout_invoice_summary));


    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            trans_id = getIntent().getStringExtra("trans_id");
            type = getIntent().getStringExtra("type");
            header_id = getIntent().getStringExtra("header_id");
            dsp_id = getIntent().getStringExtra("dsp_id");
            isPage = getIntent().getStringExtra("isPage");
            routeType = getIntent().getStringExtra("routeType");
            qtychange = getIntent().getStringExtra("qtychange");
            deliveryNumber = getIntent().getStringExtra("deliveryNumber");
            deliveryNumberLoadIn = getIntent().getStringExtra("deliveryNumberLoadIn");
            dlnId = getIntent().getStringExtra("dlnId");
            deliveryType = getIntent().getStringExtra("deliveryType");
            deliveryTypeName = getIntent().getStringExtra("deliveryTypeName");
            payment_type = getIntent().getStringExtra("payment_type");
            departmentId = getIntent().getStringExtra("departmentId");
            isPickUpOrder = getIntent().getStringExtra("isPickUpOrder");
            lpoNumber = getIntent().getStringExtra("lpoNumber");
            invoiceStatus = getIntent().getStringExtra("invoice_status");
            dspOrderId = getIntent().getStringExtra("dsp_ord_id");

        }
        else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState( Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        trans_id = savedInstanceState.getString("trans_id");
        type = savedInstanceState.getString("type");
        header_id = savedInstanceState.getString("header_id");
        dsp_id = savedInstanceState.getString("dsp_id");
        isPage = savedInstanceState.getString("isPage");
        routeType = savedInstanceState.getString("routeType");
        qtychange = savedInstanceState.getString("qtychange");
        deliveryNumber = savedInstanceState.getString("deliveryNumber");
        deliveryNumberLoadIn = savedInstanceState.getString("deliveryNumberLoadIn");
        dlnId = savedInstanceState.getString("dlnId");
        deliveryType = savedInstanceState.getString("deliveryType");
        deliveryTypeName = savedInstanceState.getString("deliveryTypeName");
        payment_type = savedInstanceState.getString("payment_type");
        departmentId = savedInstanceState.getString("departmentId");
        isPickUpOrder = savedInstanceState.getString("isPickUpOrder");
        lpoNumber = savedInstanceState.getString("lpoNumber");
        invoiceStatus = savedInstanceState.getString("invoice_status");
        dspOrderId = savedInstanceState.getString("dsp_ord_id");

    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("trans_id", trans_id);
        outState.putString("type", type);
        outState.putString("header_id", header_id);
        outState.putString("dsp_id", dsp_id);
        outState.putString("isPage", isPage);
        outState.putString("routeType", routeType);
        outState.putString("qtychange", qtychange);
        outState.putString("deliveryNumber", deliveryNumber);
        outState.putString("deliveryNumberLoadIn", deliveryNumberLoadIn);
        outState.putString("dlnId", dlnId);
        outState.putString("deliveryType", deliveryType);
        outState.putString("deliveryTypeName", deliveryTypeName);
        outState.putString("payment_type", payment_type);
        outState.putString("departmentId", departmentId);
        outState.putString("isPickUpOrder", isPickUpOrder);
        outState.putString("lpoNumber", lpoNumber);
        outState.putString("invoice_status", invoiceStatus);
        outState.putString("dsp_ord_id", dspOrderId);

    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getString(R.string.Delivery_Summary));
    }



    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_invoice_summary);
        setCustomerLayoutManager();
        invoiceSummaryAdapter = new InvoiceSummaryDeliveryAdapter(this, summaryList);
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

    public Boolean isDataExists() {
        for (int i = 0; i < item_list.size(); i++) {
            if (!((item_list.get(i).getCaseQty().equals("0")) & (item_list.get(i).getPieceQty().equals("0")))) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onBackPressed() {
        if(isPage.equals("TCApproval"))
        {
            Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryBatchActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            startActivity(intent);
            finish();
        }
        else {
            ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFG(dsp_id);
            if(list.size()==0) {
                Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryDetailActivity.class);
                intent.putExtra("customer_id", customer_id);
                //intent.putExtra("transaction_id", header_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("deliveryNumber", deliveryNumber);
                intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                intent.putExtra("dlnId", dlnId);
                //intent.putExtra("trans_id", trans_id);
                isPage = "dispatchEdit";
                intent.putExtra("isPage", isPage);
                intent.putExtra("type", type);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("departmentId", departmentId);
                intent.putExtra("isPickUpOrder", isPickUpOrder);
                intent.putExtra("lpoNumber", lpoNumber);
                intent.putExtra("dsp_id", dsp_id);
                intent.putExtra("invoice_status", invoiceStatus);
                intent.putExtra("dsp_ord_id", dspOrderId);
                startActivity(intent);
                finish();

            }
            else {
                if (qtychange.equals("0")) {
                    Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryPromotionActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", trans_id);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("trans_id", transaction_id);
                    intent.putExtra("dsp_id", dsp_id);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("routeType", "SL");
                    intent.putExtra("qtychange", qtychange);
                    intent.putExtra("deliveryNumber", deliveryNumber);
                    intent.putExtra("deliveryType", deliveryType);
                    intent.putExtra("deliveryTypeName", deliveryTypeName);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("departmentId", departmentId);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("type", type);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, PromotionListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", trans_id);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("trans_id", transaction_id);
                    intent.putExtra("dsp_id", dsp_id);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("routeType", "SL");
                    intent.putExtra("qtychange", qtychange);
                    intent.putExtra("deliveryNumber", deliveryNumber);
                    intent.putExtra("deliveryType", deliveryType);
                    intent.putExtra("deliveryTypeName", deliveryTypeName);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("departmentId", departmentId);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("type", type);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    startActivity(intent);
                    finish();
                }
            }
        }
    }
    private void listener() {

        rlTitle.setOnClickListener(view -> {
//                if (qtychange.equals("0")) {
//                    ArrayList<DeliveryDetailsDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFG(dsp_id);
//                    if(list.size()==0) {
//                        Intent intent = new Intent(InvoiceSummaryActivity.this, DeliveryDetailActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        //intent.putExtra("transaction_id", header_id);
//                        intent.putExtra("transaction_id", trans_id);
//                        intent.putExtra("deliveryNumber", deliveryNumber);
//                        //intent.putExtra("trans_id", trans_id);
//                        isPage = "dispatchEdit";
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("payment_type", payment_type);
//                        startActivity(intent);
//                        finish();
//
//
//                    }
//                    else {
//                        Intent intent = new Intent(InvoiceSummaryActivity.this, DeliveryPromotionActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        intent.putExtra("transaction_id", trans_id);
//                        intent.putExtra("header_id", header_id);
//                        intent.putExtra("trans_id", transaction_id);
//                        intent.putExtra("dsp_id", dsp_id);
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("routeType", "SL");
//                        intent.putExtra("qtychange", qtychange);
//                        intent.putExtra("deliveryNumber", deliveryNumber);
//                        intent.putExtra("deliveryType", deliveryType);
//                        intent.putExtra("deliveryTypeName", deliveryTypeName);
//                        intent.putExtra("payment_type", payment_type);
//                        startActivity(intent);
//                        finish();
//                    }
//                } else {
//                    //Intent intent = new Intent(InvoiceSummaryActivity.this, PromotionReviewActivity.class);
//                    Intent intent = new Intent(InvoiceSummaryActivity.this, PromotionListActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("header_id", header_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("trans_id", trans_id);
//                    intent.putExtra("dsp_id", dsp_id);
//                    intent.putExtra("isPage", isPage);
//                    intent.putExtra("routeType", "SL");
//                    intent.putExtra("deliveryNumber", deliveryNumber);
//                    intent.putExtra("deliveryType", deliveryType);
//                    intent.putExtra("deliveryTypeName", deliveryTypeName);
//                    intent.putExtra("payment_type", payment_type);
//                    startActivity(intent);
//                    finish();
//                }

            if(isPage.equals("TCApproval"))
            {
                Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryBatchActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
                finish();
            }
            else {
                ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFG(dsp_id);
                if (list.size() == 0) {
                    Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryDetailActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    //intent.putExtra("transaction_id", header_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("deliveryNumber", deliveryNumber);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    intent.putExtra("dlnId", dlnId);
                    //intent.putExtra("trans_id", trans_id);
                    isPage = "dispatchEdit";
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("type", type);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("departmentId", departmentId);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("lpoNumber", lpoNumber);
                    intent.putExtra("dsp_id", dsp_id);
                    intent.putExtra("invoice_status", invoiceStatus);
                    intent.putExtra("dsp_ord_id", dspOrderId);

                    startActivity(intent);
                    finish();

                } else {
                    if (qtychange.equals("0")) {
                        Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryPromotionActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", trans_id);
                        intent.putExtra("header_id", header_id);
                        intent.putExtra("trans_id", transaction_id);
                        intent.putExtra("dsp_id", dsp_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("type", type);
                        intent.putExtra("routeType", "SL");
                        intent.putExtra("qtychange", qtychange);
                        intent.putExtra("deliveryNumber", deliveryNumber);
                        intent.putExtra("deliveryType", deliveryType);
                        intent.putExtra("deliveryTypeName", deliveryTypeName);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("departmentId", departmentId);
                        intent.putExtra("isPickUpOrder", isPickUpOrder);
                        intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, PromotionListActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", trans_id);
                        intent.putExtra("header_id", header_id);
                        intent.putExtra("trans_id", transaction_id);
                        intent.putExtra("dsp_id", dsp_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("routeType", "SL");
                        intent.putExtra("qtychange", qtychange);
                        intent.putExtra("deliveryNumber", deliveryNumber);
                        intent.putExtra("deliveryType", deliveryType);
                        intent.putExtra("deliveryTypeName", deliveryTypeName);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("departmentId", departmentId);
                        intent.putExtra("isPickUpOrder", isPickUpOrder);
                        intent.putExtra("type", type);
                        intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                        startActivity(intent);
                        finish();
                    }
                }
            }
        });
//        String paymentType = DeliveryHeaderTableAdapter.getIsCashPaidStatus(dsp_id);
//
//        btnProceed.setOnClickListener(view -> {
//            if (!isDataExists()) {
//                if(paymentType.equals("NP")) {
//                    showAlertDialog(getString(R.string.alert), "Checked the payment status and the payment was not done as of now", getString(R.string.ok), "", "");
//                }
//            }
//            else {
//                showAlertDialog("", "The payment was done successfully", getString(R.string.yes), getString(R.string.no), "proceed");
//            }
//        });

        btnProceed.setOnClickListener(view -> {

            if (!isDataExists()) {
                showAlertDialog(getString(R.string.alert), getString(R.string.You_have_not_added_a_single_quantity), getString(R.string.ok), "", "");
            }
            else {
                showAlertDialog(getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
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

//        ivFilter.setOnClickListener(v -> {
//            //dl_filter.openDrawer(GravityCompat.END);
//            Intent intent = new Intent(this, FilterActivity.class);
//            intent.putExtra("fromPage","invoice");
//            intent.putExtra("customer_id",customer_id);
//            intent.putExtra("transaction_id",transaction_id);
//            startActivity(intent);
//
//        });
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
    //    private void getPaymentStatus() {
//        CheckNetworkStatus status = new CheckNetworkStatus(this);
//        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(UAT_URL + PaymentStatusPHP)
//                    .setTag(PaymentStatusTag)
//                    .setKeys(Constants.PaymentStatusKeys)
//                    .setValues(new String[]{deliveryNumber})
//                    .setListener(this)
//                    .setLogfile(true)
//                    .start();
//        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok), "", Constants.UserListTag);
//        }
//    }
    private void setCategorySpinner() {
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

        categoryAdapter = new SpinnerAdapter(InvoiceSummaryDeliveryActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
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
                data.setName(subCateList.get(i).getSubcatArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(InvoiceSummaryDeliveryActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<InvoiceSummaryArrayList> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            InvoiceSummaryArrayList model = summaryList.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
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
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }


    public ArrayList<InvoiceSummaryArrayList> filter (String searchKey){
        ArrayList<InvoiceSummaryArrayList> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            InvoiceSummaryArrayList model = summaryList.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {
            if(isPage.equals("TCApproval"))
            {
                Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryBatchActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
                finish();
            }
            else {
                if (qtychange.equals("0")) {
                    Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryPromotionActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", trans_id);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("trans_id", transaction_id);
                    intent.putExtra("dsp_id", dsp_id);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("routeType", "SL");
                    intent.putExtra("qtychange", qtychange);
                    intent.putExtra("deliveryNumber", deliveryNumber);
                    intent.putExtra("deliveryType", deliveryType);
                    intent.putExtra("deliveryTypeName", deliveryTypeName);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("departmentId", departmentId);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("type", type);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    startActivity(intent);
                    finish();
                } else {
                    //Intent intent = new Intent(InvoiceSummaryActivity.this, PromotionReviewActivity.class);
                    Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, DeliveryDetailActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("trans_id", trans_id);
                    intent.putExtra("header_id", header_id);

                    intent.putExtra("dsp_id", dsp_id);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("routeType", "SL");
                    intent.putExtra("qtychange", qtychange);
                    intent.putExtra("deliveryNumber", deliveryNumber);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    intent.putExtra("dlnId", dlnId);
                    intent.putExtra("deliveryType", deliveryType);
                    intent.putExtra("deliveryTypeName", deliveryTypeName);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("type", type);
                    intent.putExtra("departmentId", departmentId);
                    intent.putExtra("invoice_status", invoiceStatus);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("dsp_ord_id", dspOrderId);


                    startActivity(intent);
                    finish();
                }
            }
        }

        else if (String.valueOf(tag).equals("proceed")) {

            //String creditlimitamt= cusData.getCus_TotalCreditLimit();
            //String usedcreditlimitamt= cusData.getCus_UsedCreditLimit();
            //String orderamt=tvTotalAmount.getText().toString().trim();
            //double creditlimit=Double.parseDouble(cusData.getRcs_TotalCreditLimit());
            //double usedcreditlimit=0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
            //double orderamt=Double.parseDouble(tvTotalAmount.getText().toString().trim());
            //long creditlimitdays=  Long.parseLong(cusData.getRcs_CreditDays());
            //usedcreditlimit=0;//getTotalBalance();

            //boolean DaysExceed = false;
            //creditlimitdays=1;

            //if(!CheckDueDays(creditlimitdays)) {
            //    if (creditlimit >= usedcreditlimit + orderamt) {


            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            Double totalinvamt = Double.parseDouble(sSalesSubTotal.trim());
            String tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
            Double totalinvamtnew = Double.parseDouble(tot);
//            if (cusData.getRcs_CusType().equals("CR") || Double.parseDouble(totalinvamt.toString().trim()) <= 0) {
//            if (cusData.getRcs_CusType().equals("CR")) {
////                CreditCustomerDialogFragment customerDialog = new CreditCustomerDialogFragment();
////                Bundle bundle = new Bundle();
////                bundle.putString("total", tvTotalVal.getText().toString().trim());
////                bundle.putString("credit_limit", cusData.getCus_TotalCreditLimit());
////                bundle.putString("avlCredit_limit", cusData.getCus_AvailableCreditLimit());
////                bundle.putString("credit_limit_days", cusData.getCus_CreditDays());
////                bundle.putString("over_due_days", cusData.getCus_UsedCreditLimit());
////                customerDialog.setArguments(bundle);
////                customerDialog.show(getSupportFragmentManager(), "flag");
//
//                InvoiceSummaryCommentDialogFragment confirmDialog = new InvoiceSummaryCommentDialogFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("amount", "0.00");
//                confirmDialog.setArguments(bundle);
//                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//                confirmDialog.show(transaction, "New_Dialog_Fragment");
//
//            } else {


//            if (cusData.getCus_Type().equals("CR")) {

            if(isPage.equals("TCApproval"))
            {
                if (cusData.getRcs_IsSignatureInvoice().equals("Y")) {
                    DeliveryCommentDialogFragment newDialogFragment = new DeliveryCommentDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("amount", "0.00");
                    bundle.putString("isImageSet", "N");
                    bundle.putString("paymode", "CR");
                    bundle.putString("remark", "");
                    newDialogFragment.setArguments(bundle);
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                    newDialogFragment.show(transaction, "New_Dialog_Fragment");
                }
                else {
                    SaveData("",payment_type, "0.00", null, null, "","","");
                }

            }
            else
            {
//                if (isPickUpOrder.equals("Y")) {
//                    VerifyUserFragment verifyUserDialog = new VerifyUserFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("total", String.valueOf(totalinvamtnew));
//                    bundle.putString("customer_id", customer_id);
//                    bundle.putString("dsp_id", dsp_id);
//                    bundle.putString("payment_type", payment_type);
//                    bundle.putString("total",String.valueOf(totalinvamtnew));
//                    bundle.putString("isPickUpOrder",isPickUpOrder);
//                    verifyUserDialog.setArguments(bundle);
//                    verifyUserDialog.show(getSupportFragmentManager(), "VerifyUserDialog");
//                }else {
                if (payment_type.equals("CR")) {
                    if (cusData.getRcs_IsSignatureInvoice().equals("Y")) {
                        DeliveryCommentDialogFragment newDialogFragment = new DeliveryCommentDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("amount", "0.00");
                        bundle.putString("isImageSet", "N");
                        bundle.putString("paymode", "CR");
                        bundle.putString("remark", "");
                        newDialogFragment.setArguments(bundle);
                        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                        newDialogFragment.show(transaction, "New_Dialog_Fragment");
                    }
                    else {
                        SaveData("",payment_type, "0.00", null, null, "","","");
                    }

                }else {
//                CashCustomerDialogFragment customerDialog = new CashCustomerDialogFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("total", String.valueOf(totalinvamtnew));
//                bundle.putString("customer_id",customer_id);
//                bundle.putString("dsp_id",dsp_id);
//                customerDialog.setArguments(bundle);
//                customerDialog.show(getSupportFragmentManager(), "flag");

//                if(DeliveryHeaderTableAdapter.getIsCashPaid(dsp_id).equals("N")) {
//                        if (DeliveryHeaderTableAdapter.getIsCashPaidStatus(dsp_id).equals("NP")) {
//                            SelectTransactionTypeFragment customerDialog = new SelectTransactionTypeFragment();
//                            Bundle bundle = new Bundle();
//                            bundle.putString("total", String.valueOf(totalinvamtnew));
//                            bundle.putString("customer_id", customer_id);
//                            bundle.putString("dsp_id", dsp_id);
//                            customerDialog.setArguments(bundle);
//                            customerDialog.show(getSupportFragmentManager(), "flag");
//
//                        } else {
                    CashCustomerDialogFragment customerDialog = new CashCustomerDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("total", String.valueOf(totalinvamtnew));
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("dsp_id", dsp_id);
                    bundle.putString("paymentType", payment_type);
                    bundle.putString("paysubtype", "CASH");
                    customerDialog.setArguments(bundle);
                    customerDialog.show(getSupportFragmentManager(), "flag");
//                        }
                }
//                }
            }
        }
        if (String.valueOf(tag).equals("share")) {
            Log.d("pdf", LoginSharedPref.getEnablePrinterCusTransactionMode());
            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                String[] sup = (String[]) supplementaryValues;
                Intent intent = new Intent(InvoiceSummaryDeliveryActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", sup[0]);
                intent.putExtra("custid", sup[1]);
                //intent.putExtra("pageFlag", "invoice");
                intent.putExtra("pageFlag", "deliveryNote");
                startActivity(intent);
                finish();
            }
            else{
                finish();
                //Print
            }
        }


    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {

        } else if (String.valueOf(tag).equals("proceed")) {

        }
        if (String.valueOf(tag).equals("share")) {
            //Toast.makeText(this, "Delivery note added successfully", Toast.LENGTH_SHORT).show();
            finish();
        }
    }




    @Override
    public void PlusPressed(int pos) {

    }


    public void SaveDataWithoutConfirm(String Comment, String Paymode,String amount, Bitmap img,Bitmap imgReceipt,String remark) {

//        checkLocationPermission();
//        setLocationListener();
//        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
//        DeliveryHeaderDataModel model = new DeliveryHeaderDataModel();
//        model.setTransaction_id(transaction_id);
//        model.setCus_id(customer_id);
//        //model.setDsp_id(dsp_id);
//        //model.setOty_id(oty_id);
//        model.setRemark(Comment);
//        model.setCashRemark(remark);
//        String DSP_ID="";
//        String DEL_STATUS="";
//        Double invamt=0.0;
//        item_header_list= SalesTransactionDeliveryHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
//        for (int i = 0; i < item_header_list.size(); i++) {
//
//            model.setDeliveyType(item_header_list.get(i).getDeliveyType());
//            model.setDsp_DeliveryType(item_header_list.get(i).getDsp_DeliveryType());
//            model.setDsp_id(item_header_list.get(i).getDspId());
//            model.setSub_Total(String.valueOf(item_header_list.get(i).getSubTotal()));
//            model.setVat(String.valueOf(item_header_list.get(i).getVat()));
//            model.setTotal_amount(String.valueOf(item_header_list.get(i).getTotalInvoiceAmt()));
//            invamt=Double.parseDouble(String.valueOf(item_header_list.get(i).getTotalInvoiceAmt()));
//            model.setIsPartiallyDelivered(item_header_list.get(i).getIsPartiallyDelivered());
//            model.setDeliveryStatus(item_header_list.get(i).getDeliveryStatus());
//            model.setType(item_header_list.get(i).getType());
//            model.setOrder_id(item_header_list.get(i).getOrder_Id());
//            model.setInvoiceId(item_header_list.get(i).getInvoiceId());
//            model.setOty_id(String.valueOf(item_header_list.get(i).getTotalDiscountAmt()));
//            model.setDeliveryNumberLoadIn(item_header_list.get(i).getDeliveryNumberLoadIn());
//            model.setDlnID(item_header_list.get(i).getDlnId());
//            DSP_ID=item_header_list.get(i).getDspId();
//            DEL_STATUS=item_header_list.get(i).getDeliveryStatus();
//        }
//
//        model.setReceive_amount(amount);
//
//
//        model.setSignature(null);
//        if (imgReceipt == null) {
//            model.setImgCashReceipt(null);
//        } else {
//
////            ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
////            imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
////            byte[] byteArrayReceipt = streamReceipt.toByteArray();
////            imgReceipt = null;
////            String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
////            model.setImgCashReceipt(encodedReceipt);
//        }
//
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            model.setCreation_mode(Variables.ONLINE);
//        } else {
//            model.setCreation_mode(Variables.OFFLINE);
//        }
//        model.setGeoCode(geoData.getLatLong());
//        model.setGeoCodeName(geoData.getAddress());
//        model.setPaymentType(Paymode);
//
//        ArrayList<PriceChangeDataModel> Pricelist = PriceChangeDeliveryTempTableAdapter.getPriceChange();
//
//        for(int j = 0;j<Pricelist.size();j++){
//            PriceChangeDataModel priceModel = new PriceChangeDataModel();
//            priceModel.setItemId(Pricelist.get(j).getItemId());
//            priceModel.setUomId(Pricelist.get(j).getUomId());
//            priceModel.setUomName(Pricelist.get(j).getUomName());
//            priceModel.setCurrentHPrice(Pricelist.get(j).getCurrentHPrice());
//            priceModel.setUpdatedHPrice(Pricelist.get(j).getUpdatedHPrice());
//            priceModel.setDspId(Pricelist.get(j).getDspId());
//            priceModel.setDlnID(Pricelist.get(j).getDlnID());
//            priceModel.setReasonId(Pricelist.get(j).getReasonId());
//            price_list.add(priceModel);
//        }
//        PriceChangeDeliveryTableAdapter.insertPriceChange(price_list);
//
//        if(PriceChangeDeliveryTableAdapter.IsItemExistsInDb(dsp_id) > 0){
//            model.setPriceChangeFlag("1");
//        }
//        else {
//            model.setPriceChangeFlag("0");
//        }
//
//        if (model.getDeliveryNumberLoadIn() != null) {
//
//
//            int pkey = NewDeliveryHeaderTableAdapter.insertNewDeliveryHeader(model);
//
//            //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id) + "-" +
//            //        DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-DL-" + pkey;
////        String invseq= RouteTableAdapter.GetNextInvSequence();
////        String delseq= RouteTableAdapter.GetNextDelSequence();
////        String orderNumber = "DEL_"+ LoginSharedPref.getRouteCode()+"_"+delseq;
////        String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;
//            NewDeliveryHeaderTableAdapter.updateDeliveryOrderID(pkey, model.getOrder_id(), model.getInvoiceId());
//            RouteTableAdapter.UpdateInvSequence();
//            //RouteTableAdapter.UpdateDelSequence();
//            if (pkey > 0) {
//                DeliveryHeaderTableAdapter.updateIsUpdateStatus(DSP_ID, "Y");
//                DeliveryHeaderTableAdapter.updateDeliveryStatus(DSP_ID, DEL_STATUS);
//                if (PartialDeliveryApprovalHeaderTableAdapter.IsItemExistsInDb(dsp_id) > 0) {
//                    PartialDeliveryApprovalHeaderTableAdapter.updateActionDoneStatus(dsp_id, "Y");
//                }
//                ArrayList<DeliveryDetailsDataModel> Dmodel = new ArrayList<>();
//                //ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//                long headerkey = SalesTransactionDeliveryHeaderTableAdapter.GetSalesHeaderID(transaction_id);
//                item_list.clear();
//                item_list = SalesTransactionDeliveryDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
//                for (int i = 0; i < item_list.size(); i++) {
//                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
//
//                    DeliveryDetailsDataModel list = new DeliveryDetailsDataModel();
//                    list.setHead_id(String.valueOf(pkey));
//                    list.setItem_id(item_list.get(i).getCld_itm_id());
//                    list.setTrans_type(item_list.get(i).getTransactionType());
//                    list.setLo_qty(item_list.get(i).getLo_qty());
//                    list.setLo_qty_Piece(item_list.get(i).getLo_pc_qty());
//                    list.setLiHUom(item_list.get(i).getLiHuom());
//                    list.setLiLUom(item_list.get(i).getLiLUom());
//                    list.setAdj_qty(item_list.get(i).getAdj_qty());
//                    list.setAdj_qty_Piece(item_list.get(i).getAdj_pc_qty());
//                    list.setAdjHUom(item_list.get(i).getAdjHUom());
//                    list.setAdjLUom(item_list.get(i).getAdjLUom());
//                    list.setFinal_qty(item_list.get(i).getCaseQty());
//                    list.setFinal_qty_Piece(item_list.get(i).getPieceQty());
//                    list.setH_uom(item_list.get(i).getHUom());
//                    list.setL_uom(item_list.get(i).getLUom());
//                    list.setTot_qty(item_list.get(i).getOdd_TotalQty());
//                    list.setCaseprice(item_list.get(i).getCasePrice());
//                    list.setPieceprice(item_list.get(i).getPiecePrice());
//                    //list.setReqQty(deliveryDetailList.get(i).getReqQty());
//                    list.setCollected(item_list.get(i).getCollected());
//                    list.setItem_upc(item_list.get(i).getUpc());
//                    list.setLineTotal(item_list.get(i).getLineTotal());
//                    list.setDiscount(Double.parseDouble(item_list.get(i).getDiscount()));
//                    list.setDisc_percentage(item_list.get(i).getDisc_percentage());
//                    list.setVatAmount(item_list.get(i).getVatAmt());
//                    list.setVatPercent(item_list.get(i).getVatPercent());
//                    list.setUom(item_list.get(i).getUom());
//                    list.setDsp_ID(dsp_id);
//                    list.setCusId(customer_id);
//                    list.setPayment_type(payment_type);
//                    list.setWeighing_item(item_list.get(i).getWeighing_item());
//                    list.setPriceUpdateFlag(item_list.get(i).getPriceUpdateFlag());
//                    list.setItemPrice(item_list.get(i).getItemPrice());
//                    list.setLineNumber(item_list.get(i).getLineNumber());
//                    list.setLoseInTransit(item_list.get(i).getLoseInTransit());
//                    list.setReasonCode(item_list.get(i).getReasonCode());
//                    list.setSpec(item_list.get(i).getSpec());
//
////                if(isDataChanged()){
////                    list.setPrevDelivered("Y");
////                }
////                else
////                {
////                    list.setPrevDelivered("N");
////                }
//
////                list.setIs_partially_delivered(deliveryDetailList.get(i).getIs_partially_delivered());
//                    Dmodel.add(list);
//                }
//
//                NewDeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);
//
//                if (logFile != null) {
//                    logFile.generateHeadLineLog("Delivery data");
////                logFile.generateKeyValueLog("OrderNumber", orderNumber);
//                    logFile.generateKeyValueLog("CustomerID", customer_id);
//                    logFile.generateKeyValueLog("TransactionID", transaction_id);
//                    //logFile.generateKeyValueLog("OrderTypeID", oty_id);
//                    //logFile.generateKeyValueLog("DspID", dsp_id);
//                    //logFile.generateKeyValueLog("DeliveryType", deliveryTypeName);
//                    logFile.generateKeyValueLog("Remark", Comment);
//                    //logFile.generateKeyValueLog("Subtotal", tvSubTotalVal.getText().toString().trim());
//                    //logFile.generateKeyValueLog("Vat", tvVatVal.getText().toString().trim());
//                    //logFile.generateKeyValueLog("Total", tvTotalVal.getText().toString().trim());
//                    logFile.generateKeyValueLog("ReceivedAmount", amount);
//                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
//                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
//                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
//                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
//                    logFile.generateKeyValueLog("Status", "success");
//
//                    String head = "\n\t" + "ItemId" + "\t" + "FinalCaseQty" + "\t" + "FinalPieceQty" + "\t" + "AdjCaseQty" + "\t" + "AdjPieceQty" +
//                            "\t" + "CasePrice" + "\t" + "PiecePrice";
//                    logFile.generateValueLog(head);
////                for (int i = 0; i < deliveryDetailList.size(); i++) {
////                    String value = deliveryDetailList.get(i).getItem_id() + "\t    " +
////                            deliveryDetailList.get(i).getFinal_qty() + "\t     " + deliveryDetailList.get(i).getFinal_qty_Piece() +
////                            "\t     " + deliveryDetailList.get(i).getAdj_qty() + "\t     " + deliveryDetailList.get(i).getAdj_qty_Piece()
////                            + "\t    " + deliveryDetailList.get(i).getCaseprice() + "\t    " + deliveryDetailList.get(i).getPieceprice();
////                    logFile.generateValueLog(value);
////                }
//
//
//                }
//
//                /////////////////////////////
//                //QualificationDetails start
//                ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
//                Qual_list.clear();
//                Qual_list = QualificationQtyTableAdapter.getAllQualDetails();
//                for (int i = 0; i < Qual_list.size(); i++) {
//                    QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
//                    Quallist.setCld_clr_id(String.valueOf(pkey));
//                    Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
//                    Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
//                    Quallist.setTotQty(Qual_list.get(i).getTotQty());
//                    Quallist.setCsQty(Qual_list.get(i).getCsQty());
//                    Quallist.setPcQty(Qual_list.get(i).getPcQty());
//                    Quallist.setSelectedHigherUom(Qual_list.get(i).getSelectedHigherUom());
//                    Quallist.setSelectedLowerUom(Qual_list.get(i).getSelectedLowerUom());
//                    Qualmodel.add(Quallist);
//                }
//                if (Qual_list.size() > 0) {
//                    PromotionDetailQualificationTableAdapterSL.insertAllQualificationItems(Qualmodel);
//                }
//                //QualificationDetails end
//
//                //AssignmentDetails FG start
//                ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
//                Assign_list.clear();
//                Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails();
//                for (int i = 0; i < Assign_list.size(); i++) {
//                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
//                    Assignlist.setCld_clr_id(String.valueOf(pkey));
//                    Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
//                    Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
//                    Assignlist.setTotQty(Assign_list.get(i).getTotQty());
//                    Assignlist.setCsQty(Assign_list.get(i).getCsQty());
//                    Assignlist.setPcQty(Assign_list.get(i).getPcQty());
//                    Assignlist.setHuomid(Assign_list.get(i).getHuomid());
//                    Assignlist.setLuomid(Assign_list.get(i).getLuomid());
//                    Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
//                    Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
//                    Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
//                    Assignmodel.add(Assignlist);
//                }
//                if (Assign_list.size() > 0) {
//                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(Assignmodel);
//                }
//                //AssignmentDetails FG End
//
//                //AssignmentDetails Lineitem start
//                ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
//                LineItem_list.clear();
//                LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails();
//                for (int i = 0; i < LineItem_list.size(); i++) {
//                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
//                    Assignlist.setCld_clr_id(String.valueOf(pkey));
//                    Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
//                    Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
//                    Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
//                    Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
//                    Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
//                    Assignlist.setHuomid(LineItem_list.get(i).getHuom());
//                    Assignlist.setLuomid(LineItem_list.get(i).getLuom());
//                    Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
//                    Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
//                    Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
//                    lineitemmodel.add(Assignlist);
//                }
//                if (LineItem_list.size() > 0) {
//                    PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(lineitemmodel);
//                }
//                Double Orderamount = 0.0;
//                Orderamount = Double.parseDouble(DeliveryHeaderTableAdapter.getOrderTotalAmount(customer_id, DSP_ID));
//                //Orderamount = invamt;
////            if(payment_type.equals("CR") || (cusData.getCus_Type().equals("TC"))) {
//                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//
//                if (payment_type.equals("CR") || (cusData.getCus_Type().equals("TC"))) {
//                    if (Orderamount > 0) {
//                        CusOrderAmtTableAdapter.updateOrderAmount(customer_id, -Orderamount);
//                    }
//                }
//                if (cusData.getCus_Type().equals("CR") || (cusData.getCus_Type().equals("TC") && invamt != Double.parseDouble(amount))) {
//
//                    ArCollectionMasterModel armodel = new ArCollectionMasterModel();
//                    Double Bal = invamt - Double.parseDouble(amount);
//                    Double allocated = 0.0;
//                    armodel.setCusID(customer_id);
////                armodel.setInvBalance(String.valueOf(Bal));
//                    armodel.setInvBalance(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Bal));
////                armodel.setInvTotalAmt(String.valueOf(invamt));
//                    armodel.setInvTotalAmt(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invamt));
//                    armodel.setPdcAmount("0.00");
//                    //armodel.setInvNumber(deliveryNumber);
//                    armodel.setInvNumber(model.getInvoiceId());
//                    armodel.setInvId(transaction_id + pkey);
//                    armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYY));
////                ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(armodel);
//                }
//
//
//                //AssignmentDetails Lineitem End
//                SalesTransactionDeliveryHeaderTableAdapter.deletetrxnhdr();
//                SalesTransactionDeliveryDetailTableAdapter.deletetrxndetail();
//                AssignmentQtyTableAdapter.deletetempAssignmentData();
//                LineItemDiscTableAdapter.deletePromoRangeData();
//                QualificationQtyTableAdapter.deletetempAssignmentData();
//                Toast.makeText(this, getString(R.string.Delivery_note_added_successfully), Toast.LENGTH_SHORT).show();
////            new CustomAlertDialog.Builder()
////                    .with(this)
////                    .setTitle("")
////                    .setDescription(getString(R.string.Do_you_want_to_share))
////                    .setPositiveButtonText(getString(R.string.yes))
////                    .setNegativeButtonText(getString(R.string.no))
////                    .setTag("share")
////                    .setSupplementValues(new String[]{String.valueOf(pkey), customer_id})
////                    .setListener(this)
////                    .isCancelable(false)
////                    .show();
//                finish();
//
//            }
//        }
//        else
//        {
//            finish();
//        }


    }


    @Override
    public void SaveData(String Comment, String paymode, String amount, Bitmap img, Bitmap imgReceipt, String remark, String transCurrency, String transAmt) {
        InsertToNewDeliveryTable(Comment,paymode,amount,img,imgReceipt,remark,transCurrency,transAmt);
        String returnInsNeeded = "N";
        if(invoiceStatus.equals("pre_invoice")){
            for(int i =0;i<item_list.size();i++){
                if(Double.parseDouble(item_list.get(i).getAdj_qty())>0 || Double.parseDouble(item_list.get(i).getAdj_pc_qty())>0){
                    returnInsNeeded="Y";
                    break;
                }
            }
        }
        checkLocationPermission();
        setLocationListener();
        Double invamt=0.0;
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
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
        chmodel.setTransaction_type("SHWOI");
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        chmodel.setSignature(null);
        if (imgReceipt == null) {
            chmodel.setImgCashReceipt(null);
        }
        else {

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
        String paytypenew="";

        item_header_list = SalesTransactionDeliveryHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
        for (int i = 0; i < item_header_list.size(); i++) {

            chmodel.setSaleNumber(item_header_list.get(i).getInvoiceId());
            salnumber = item_header_list.get(i).getSaleNumber();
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
//            Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
//            Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

            Double SubTotal = 0.00;
            SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",item_header_list.get(i).getSubTotal()));

            Double vat = SalesVatTotal;
            vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",item_header_list.get(i).getVat()));

            chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
            invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
            chmodel.setVat(vat);
            chmodel.setSubTotal(SubTotal);
            chmodel.setOrd_ID(item_header_list.get(i).getOrder_Id());


            chmodel.setKey(item_header_list.get(i).getKey());
            chmodel.setPass(item_header_list.get(i).getPass());
            chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
            chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
            chmodel.setMust_sell_transId(item_header_list.get(i).getMust_sell_transId());
            chmodel.setRetType(item_header_list.get(i).getRetType());
            chmodel.setDspId(item_header_list.get(i).getDspId());
            chmodel.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
            chmodel.setDsp_ord_id(item_header_list.get(i).getDsp_ord_id());
            chmodel.setDelivery_status(item_header_list.get(i).getDelivery_status());
            chmodel.setDocumentTypeChangeApprovalID(item_header_list.get(i).getDocumentTypeChangeApprovalID());
            chmodel.setPaymentTermsChangeApprovalID(item_header_list.get(i).getPaymentTermsChangeApprovalID());
            chmodel.setPdApprovalID(item_header_list.get(i).getPdApprovalID());
        }
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(cusData.getFGSeperate().equals("Y"))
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
                String conversionFactor = CurrencyTableAdapter.getConversionValue(transCurrency);
                chmodel.setConversionFactor(conversionFactor);
            } else {
                chmodel.setConversionFactor("");
            }
        }
        if(invoiceStatus.equals("pre_invoice")){
            chmodel.setInvoiceType("IBD");
            if(returnInsNeeded.equals("Y")) {
                pKey = InvoiceHeaderLMDDeliveryTableAdapter.insertInvoiceHeader(chmodel);
                TransactionIDTableAdapter.insertTransactionDeliveryLmd(chmodel);
            }
//            if(returnInsNeeded.equals("Y")) {
//                RouteTableAdapter.UpdateRtnSequence();
//            }
        }
        else {
            chmodel.setInvoiceType("IAD");
            pKey = InvoiceHeaderLMDDeliveryTableAdapter.insertInvoiceHeader(chmodel);
            TransactionIDTableAdapter.insertTransactionDeliveryLmd(chmodel);

        }
        RouteTableAdapter.UpdateInvSequence();
        DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
        String date = df.format(Calendar.getInstance().getTime());
        logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
        logFile.generateValueLog("inv seq updated");
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(cusData.getIsaltinvreq().equals("Y")) {
            RouteTableAdapter.UpdateAltInvSequence();
            DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date1 = df1.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("AlternateInvoice sequence number updation creation    Time: " + date1);
            logFile.generateValueLog("alt inv seq updated");
        }
        Double TotDiscount = 0.0;
        if (pKey > 0) {
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            long headerkey = SalesTransactionDeliveryHeaderTableAdapter.GetSalesHeaderID(transaction_id);
            item_list.clear();
            item_list = SalesTransactionDeliveryDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
            for (int i = 0; i < item_list.size(); i++) {
                if(invoiceStatus.equals("pre_invoice")){
                    if(Double.parseDouble(item_list.get(i).getAdj_qty())>0 || Double.parseDouble(item_list.get(i).getAdj_pc_qty())>0){
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(pKey));
                        list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                        list.setCasePrice(item_list.get(i).getCasePrice());
                        list.setTransactionType(item_list.get(i).getTransactionType());
                        list.setPiecePrice(item_list.get(i).getPiecePrice());
                        list.setCaseQty(item_list.get(i).getCaseQty());
                        list.setPieceQty(item_list.get(i).getPieceQty());
                        list.setAdj_qty(item_list.get(i).getAdj_qty());
                        list.setAdj_pc_qty(item_list.get(i).getAdj_pc_qty());
                        list.setAdjHUom(item_list.get(i).getAdjHUom());
                        list.setAdjLUom(item_list.get(i).getAdjLUom());
                        list.setSelectedHigherUom(item_list.get(i).getHUom());
                        list.setSelectedLowerUom(item_list.get(i).getLUom());
                        list.setHigherUpc(item_list.get(i).getH_uom_upc());
                        list.setLowerUpc(item_list.get(i).getL_uom_upc());
                        list.setElgretcaseQty("0");
                        list.setElgretpieceQty("0");
                        list.setLineTotal(item_list.get(i).getLineTotal());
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
                        list.setRetType("GR");
                        list.setItem_img(item_list.get(i).getItem_img());
                        list.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getCld_itm_id()));
                        list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getHUom()));
                        list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getLUom()));
                        list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getHUom(), customer_id, payment_type));
                        list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getLUom(), customer_id, payment_type));
                        list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getHUom(), customer_id, payment_type));
                        list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getLUom(), customer_id, payment_type));
                        TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                        TotDiscount = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotDiscount));
                        model.add(list);
                    }
                }
                else if(invoiceStatus.equals("post_invoice")) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getCasePrice());
                    list.setTransactionType(item_list.get(i).getTransactionType());
                    list.setPiecePrice(item_list.get(i).getPiecePrice());
                    list.setCaseQty(item_list.get(i).getCaseQty());
                    list.setPieceQty(item_list.get(i).getPieceQty());
                    list.setAdj_qty(item_list.get(i).getAdj_qty());
                    list.setAdj_pc_qty(item_list.get(i).getAdj_pc_qty());
                    list.setAdjHUom(item_list.get(i).getAdjHUom());
                    list.setAdjLUom(item_list.get(i).getAdjLUom());
                    list.setSelectedHigherUom(item_list.get(i).getHUom());
                    list.setSelectedLowerUom(item_list.get(i).getLUom());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setElgretcaseQty("0");
                    list.setElgretpieceQty("0");
                    list.setLineTotal(item_list.get(i).getLineTotal());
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
                    list.setItem_img(item_list.get(i).getItem_img());

                    list.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getCld_itm_id()));
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getHUom()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getLUom()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getHUom(), customer_id, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getLUom(), customer_id, payment_type));
                    list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getHUom(), customer_id, payment_type));
                    list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getLUom(), customer_id, payment_type));
                    TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                    TotDiscount = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotDiscount));
                    model.add(list);
                }
            }
            InvoiceDetialLmdDeliveryTableAdapter.insertAllSalesDetails(model);
            InvoiceHeaderLMDDeliveryTableAdapter.updateTotDsicount(pKey, TotDiscount);
            ArrayList<BatchArrayList> data = DeliveryBatchTableAdapter.getAllBatchDataForInvoice(dsp_id);
            ArrayList<BatchArrayList> dataSerial = DeliverySerialTableAdapter.getAllBatchDataForInvoice(dsp_id);
           // ArrayList<BatchArrayList> dataSerial = DeliverySerialTableAdapter.getAllBatchDataForInvoice(dsp_id);
            ArrayList<BatchArrayList> modelBatch = SalesBatchTableAdapter.getAllBatchDataForInvoice();
            data.addAll(dataSerial);
            data.addAll(modelBatch);
            if (data.size() > 0) {
                for (int i = 0; i < data.size(); i++) {
                    BatchArrayList dataNew = new BatchArrayList();
                    dataNew.setBatch_Code(data.get(i).getBatch_Code());
                    dataNew.setBatch_Date(data.get(i).getBatch_Date());
                    dataNew.setBatchUomId(data.get(i).getBatch_Uom());
                    dataNew.setDspSerialId(data.get(i).getDspSerialId());
                    dataNew.setSysQty(data.get(i).getSysQty());
                    dataNew.setLiQty(data.get(i).getLiQty());
                    dataNew.setItemId(data.get(i).getItemId());
                    dataNew.setSpec(data.get(i).getSpec());
                    dataNew.setAdj_Qty(data.get(i).getAdj_Qty());
                    dataNew.setRetType("");
                    dataNew.setTransType(data.get(i).getTransType());
                    // data.setRetType("SL");
                    dataNew.setHeader_id(String.valueOf(pKey));
                    batch_list.add(dataNew); //saving data into arraylist
                }
                InvoiceBatchLmdDeliveryTableAdapter.insertAllBatchData(batch_list);

            }



            ////////////////////////

            /////////////////////////////
            //QualificationDetails start
            ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
            Qual_list.clear();
            Qual_list = QualificationQtyTableAdapter.getAllQualDetails();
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
                PromotionDetailQualificationTableAdapterSL.insertAllQualificationItems(Qualmodel);
            }
            //QualificationDetails end

            //AssignmentDetails FG start
            ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
            Assign_list.clear();
            Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails();
            for (int i = 0; i < Assign_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                Assignlist.setPcQty(Assign_list.get(i).getPcQty());
//                    Assignlist.setHuomid(Assign_list.get(i).getHuomid());
//                    Assignlist.setLuomid(Assign_list.get(i).getLuomid());
                Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                Assignmodel.add(Assignlist);
            }
            if (Assign_list.size() > 0) {
                PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(Assignmodel);
            }
            //AssignmentDetails FG End

            //AssignmentDetails Lineitem start
            ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
            LineItem_list.clear();
            LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails();
            for (int i = 0; i < LineItem_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                Assignlist.setHuomid(LineItem_list.get(i).getHuom());
                Assignlist.setLuomid(LineItem_list.get(i).getLuom());
                Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                lineitemmodel.add(Assignlist);
            }
            if (LineItem_list.size() > 0) {
                PromotionDetailAssignmentTableAdapterSL.insertAllPromotionDetailAssignmentItems(lineitemmodel);
            }
            Double Orderamount = 0.0;
            Orderamount = Double.parseDouble(DeliveryHeaderTableAdapter.getOrderTotalAmount(customer_id, dsp_id));
            //Orderamount = invamt;
//            if(payment_type.equals("CR") || (cusData.getCus_Type().equals("TC"))) {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

            if (payment_type.equals("CR") || (cusData.getRcs_CusType().equals("TC"))) {
                if (Orderamount > 0) {
                    CusOrderAmtTableAdapter.updateOrderAmount(customer_id, -Orderamount);
                }
            }
            if (cusData.getRcs_CusType().equals("CR") || (cusData.getRcs_CusType().equals("TC") && invamt != Double.parseDouble(amount))) {

                ArCollectionMasterModel armodel = new ArCollectionMasterModel();
                Double Bal = invamt - Double.parseDouble(amount);
                Double allocated = 0.0;
                armodel.setCusID(customer_id);
//                armodel.setInvBalance(String.valueOf(Bal));
                armodel.setInvBalance(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Bal));
//                armodel.setInvTotalAmt(String.valueOf(invamt));
                armodel.setInvTotalAmt(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invamt));
                armodel.setPdcAmount("0.00");
                //armodel.setInvNumber(deliveryNumber);
                //   armodel.setInvNumber(model.getInvoiceId());
                armodel.setInvId(transaction_id + pKey);
                armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYY));
//                ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(armodel);
            }


            //AssignmentDetails Lineitem End
            SalesTransactionDeliveryHeaderTableAdapter.deletetrxnhdr();
            SalesTransactionDeliveryDetailTableAdapter.deletetrxndetail();
            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();
            QualificationQtyTableAdapter.deletetempAssignmentData();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(this, getString(R.string.Delivery_note_added_successfully), Toast.LENGTH_SHORT).show();
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle("")
//                    .setDescription(getString(R.string.Do_you_want_to_share))
//                    .setPositiveButtonText(getString(R.string.yes))
//                    .setNegativeButtonText(getString(R.string.no))
//                    .setTag("share")
//                    .setSupplementValues(new String[]{String.valueOf(pkey), customer_id})
//                    .setListener(this)
//                    .isCancelable(false)
//                    .show();
            finish();

        }
        finish();
//            }


    }

    @Override
    public void SaveData(String Comment, String paymode, String amount, Bitmap img, Bitmap imgReceipt, String remark) {

    }

    private int InsertToHeaderTable(String Comment, String paymode, String amount, Bitmap img, Bitmap imgReceipt, String remark) {
        checkLocationPermission();
        setLocationListener();
        Double invamt=0.0;
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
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
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        chmodel.setSignature(null);
        if (imgReceipt == null) {
            chmodel.setImgCashReceipt(null);
        }
        else {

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
        String paytypenew="";

        item_header_list = SalesTransactionDeliveryHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
        for (int i = 0; i < item_header_list.size(); i++) {

            chmodel.setSaleNumber(item_header_list.get(i).getInvoiceId());
            salnumber = item_header_list.get(i).getSaleNumber();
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
//            Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
//            Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

            Double SubTotal = 0.00;
            SubTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",item_header_list.get(i).getSubTotal()));

            Double vat = SalesVatTotal;
            vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getVat()));

            chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
            invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
            chmodel.setVat(vat);
            chmodel.setSubTotal(SubTotal);
            chmodel.setOrd_ID(item_header_list.get(i).getOrder_Id());


            chmodel.setKey(item_header_list.get(i).getKey());
            chmodel.setPass(item_header_list.get(i).getPass());
            chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
            chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
            chmodel.setMust_sell_transId(item_header_list.get(i).getMust_sell_transId());
            chmodel.setRetType(item_header_list.get(i).getRetType());
            chmodel.setDspId(item_header_list.get(i).getDspId());
            chmodel.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
            chmodel.setDsp_ord_id(item_header_list.get(i).getDsp_ord_id());
            chmodel.setDelivery_status(item_header_list.get(i).getDelivery_status());
        }
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(cusData.getFGSeperate().equals("Y"))
        {
            chmodel.setFgseperate("Y");
        }
        else
        {
            chmodel.setFgseperate("N");
        }

        pKey = InvoiceHeaderLMDDeliveryTableAdapter.insertInvoiceHeader(chmodel);
        return pKey;
    }

    private void InsertToNewDeliveryTable(String Comment, String paymode, String amount, Bitmap img, Bitmap imgReceipt, String remark, String transCurrency, String transAmt) {
        checkLocationPermission();
        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        DeliveryHeaderDataModel model = new DeliveryHeaderDataModel();
        model.setTransaction_id(transaction_id);
        model.setCus_id(customer_id);
        //model.setDsp_id(dsp_id);
        //model.setOty_id(oty_id);
        model.setRemark(Comment);
        model.setCashRemark(remark);
        model.setInvoice_type(invoiceStatus);
        String DSP_ID="";
        String DEL_STATUS="";
        Double invamt=0.0;
        item_header_list= SalesTransactionDeliveryHeaderTableAdapter.getAllSalesHeaderData(transaction_id);
        for (int i = 0; i < item_header_list.size(); i++) {
            model.setDeliveyType(item_header_list.get(i).getDeliveyType());
            model.setDsp_DeliveryType(item_header_list.get(i).getDsp_DeliveryType());
            model.setDsp_id(item_header_list.get(i).getDspId());
            model.setDelNoteInvoiceType(item_header_list.get(i).getDelNoteInvoiceType());
            model.setSub_Total(String.valueOf(item_header_list.get(i).getSubTotal()));
            model.setVat(String.valueOf(item_header_list.get(i).getVat()));
            model.setTotal_amount(String.valueOf(item_header_list.get(i).getTotalInvoiceAmt()));
            invamt=Double.parseDouble(String.valueOf(item_header_list.get(i).getTotalInvoiceAmt()));
            model.setIsPartiallyDelivered(item_header_list.get(i).getIsPartiallyDelivered());
            model.setDeliveryStatus(item_header_list.get(i).getDeliveryStatus());
            model.setOrder_id(item_header_list.get(i).getOrder_Id());
            model.setOty_id(String.valueOf(item_header_list.get(i).getTotalDiscountAmt()));
            model.setInvoiceId(item_header_list.get(i).getInvoiceId());
            model.setDeliveryNumberLoadIn(item_header_list.get(i).getDeliveryNumberLoadIn());
            model.setDlnID(item_header_list.get(i).getDlnId());
            model.setType(item_header_list.get(i).getType());
            model.setSalesId(item_header_list.get(i).getSalId());
            DSP_ID=item_header_list.get(i).getDspId();
            DEL_STATUS=item_header_list.get(i).getDeliveryStatus();
        }

        model.setReceive_amount(amount);


//        ByteArrayOutputStream stream = new ByteArrayOutputStream();
//        img.compress(Bitmap.CompressFormat.JPEG, 90, stream);
//        byte[] byteArray = stream.toByteArray();
//        img.recycle();

        model.setSignature(null);
        if (imgReceipt == null) {
            model.setImgCashReceipt(null);
        }
        else {

            ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
            imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
            byte[] byteArrayReceipt = streamReceipt.toByteArray();
            imgReceipt = null;
            String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
            model.setImgCashReceipt(encodedReceipt);
        }
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setCreation_mode(Variables.ONLINE);
        } else {
            model.setCreation_mode(Variables.OFFLINE);
        }
        model.setGeoCode(geoData.getLatLong());
        model.setGeoCodeName(geoData.getAddress());
        model.setPaymentType(paymode);

        ArrayList<PriceChangeDataModel> Pricelist = PriceChangeDeliveryTempTableAdapter.getPriceChange();

        for(int j = 0;j<Pricelist.size();j++){
            PriceChangeDataModel priceModel = new PriceChangeDataModel();
            priceModel.setItemId(Pricelist.get(j).getItemId());
            priceModel.setUomId(Pricelist.get(j).getUomId());
            priceModel.setUomName(Pricelist.get(j).getUomName());
            priceModel.setCurrentHPrice(Pricelist.get(j).getCurrentHPrice());
            priceModel.setUpdatedHPrice(Pricelist.get(j).getUpdatedHPrice());
            priceModel.setDspId(Pricelist.get(j).getDspId());
            priceModel.setDlnID(Pricelist.get(j).getDlnID());
            priceModel.setReasonId(Pricelist.get(j).getReasonId());
            price_list.add(priceModel);
        }
        PriceChangeDeliveryTableAdapter.insertPriceChange(price_list);

        if(PriceChangeDeliveryTableAdapter.IsItemExistsInDb(dsp_id) > 0){
            model.setPriceChangeFlag("1");
        }
        else {
            model.setPriceChangeFlag("0");
        }

        if(!transCurrency.equals(null)) {
            model.setTransactionCurrency(transCurrency);
            model.setTransactionAmt(transAmt);

            if (!transCurrency.equals("")) {
                String conversionFactor = CurrencyTableAdapter.getConversionValue(transCurrency);
                model.setConversionFactor(conversionFactor);
            } else {
                model.setConversionFactor("");
            }
        }


        if (model.getDeliveryNumberLoadIn() != null) {

            int pkey = NewDeliveryHeaderTableAdapter.insertNewDeliveryHeader(model);

            //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id) + "-" +
            //        DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-DL-" + pkey;
//        String invseq= RouteTableAdapter.GetNextInvSequence();
//        String delseq= RouteTableAdapter.GetNextDelSequence();
//        String orderNumber = "DEL_"+ LoginSharedPref.getRouteCode()+"_"+delseq;
//        String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;
            NewDeliveryHeaderTableAdapter.updateDeliveryOrderID(pkey, model.getInvoiceId());
            RouteTableAdapter.UpdateInvSequence();
            //   RouteTableAdapter.UpdateDelSequence();
            if (pkey > 0) {
                DeliveryHeaderTableAdapter.updateIsUpdateStatus(DSP_ID, "Y");
                DeliveryHeaderTableAdapter.updateDeliveryStatus(DSP_ID, DEL_STATUS);
                if (PartialDeliveryApprovalHeaderTableAdapter.IsItemExistsInDb(dsp_id) > 0) {
                    PartialDeliveryApprovalHeaderTableAdapter.updateActionDoneStatus(dsp_id, "Y");
                }
                ArrayList<DeliveryDetailNewDataModel> Dmodel = new ArrayList<>();
                //ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                long headerkey = SalesTransactionDeliveryHeaderTableAdapter.GetSalesHeaderID(transaction_id);
                item_list.clear();
                item_list = SalesTransactionDeliveryDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();

                    DeliveryDetailNewDataModel list = new DeliveryDetailNewDataModel();
                    list.setHead_id(String.valueOf(pkey));
                    list.setItem_id(item_list.get(i).getCld_itm_id());
                    list.setTrans_type(item_list.get(i).getTransactionType());
                    list.setLo_qty(item_list.get(i).getLo_qty());
                    list.setLo_qty_Piece(item_list.get(i).getLo_pc_qty());
                    list.setLiHUom(item_list.get(i).getLiHuom());
                    list.setLiLUom(item_list.get(i).getLiLUom());
                    list.setAdj_qty(item_list.get(i).getAdj_qty());
                    list.setAdj_qty_Piece(item_list.get(i).getAdj_pc_qty());
                    list.setAdjHUom(item_list.get(i).getAdjHUom());
                    list.setAdjLUom(item_list.get(i).getAdjLUom());
                    list.setFinal_qty(item_list.get(i).getCaseQty());
                    list.setFinal_qty_Piece(item_list.get(i).getPieceQty());
                    list.setH_uom(item_list.get(i).getHUom());
                    list.setL_uom(item_list.get(i).getLUom());
                    list.setTot_qty(item_list.get(i).getOdd_TotalQty());
                    list.setCaseprice(item_list.get(i).getCasePrice());
                    list.setPieceprice(item_list.get(i).getPiecePrice());
                    //list.setReqQty(deliveryDetailList.get(i).getReqQty());
                    list.setCollected(item_list.get(i).getCollected());
                    list.setItem_upc(item_list.get(i).getUpc());
                    list.setLineTotal(item_list.get(i).getLineTotal());
                    list.setDiscount(Double.parseDouble(item_list.get(i).getDiscount()));
                    list.setDisc_percentage(item_list.get(i).getDisc_percentage());
                    list.setVatAmount(item_list.get(i).getVatAmt());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    list.setUom(item_list.get(i).getUom());
                    list.setDsp_ID(dsp_id);
                    list.setCusId(customer_id);
                    list.setPayment_type(payment_type);
                    list.setWeighing_item(item_list.get(i).getWeighing_item());
                    list.setPriceUpdateFlag(item_list.get(i).getPriceUpdateFlag());
                    list.setItemPrice(item_list.get(i).getItemPrice());
                    //list.setLineNumber(item_list.get(i).getLineNumber());
                    list.setLoseInTransit(item_list.get(i).getLoseInTransit());
                    list.setReasonCode(item_list.get(i).getReasonCode());
                    list.setSpec(item_list.get(i).getSpec());

//                if(isDataChanged()){
//                    list.setPrevDelivered("Y");
//                }
//                else
//                {
//                    list.setPrevDelivered("N");
//                }

//                list.setIs_partially_delivered(deliveryDetailList.get(i).getIs_partially_delivered());
                    Dmodel.add(list);
                }

                NewDeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);

                if (logFile != null) {
                    logFile.generateHeadLineLog("Delivery data");
//                logFile.generateKeyValueLog("OrderNumber", orderNumber);
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
                    //logFile.generateKeyValueLog("OrderTypeID", oty_id);
                    //logFile.generateKeyValueLog("DspID", dsp_id);
                    //logFile.generateKeyValueLog("DeliveryType", deliveryTypeName);
                    logFile.generateKeyValueLog("Remark", Comment);
                    //logFile.generateKeyValueLog("Subtotal", tvSubTotalVal.getText().toString().trim());
                    //logFile.generateKeyValueLog("Vat", tvVatVal.getText().toString().trim());
                    //logFile.generateKeyValueLog("Total", tvTotalVal.getText().toString().trim());
                    logFile.generateKeyValueLog("ReceivedAmount", amount);
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "\t" + "FinalCaseQty" + "\t" + "FinalPieceQty" + "\t" + "AdjCaseQty" + "\t" + "AdjPieceQty" +
                            "\t" + "CasePrice" + "\t" + "PiecePrice";
                    logFile.generateValueLog(head);
//                for (int i = 0; i < deliveryDetailList.size(); i++) {
//                    String value = deliveryDetailList.get(i).getItem_id() + "\t    " +
//                            deliveryDetailList.get(i).getFinal_qty() + "\t     " + deliveryDetailList.get(i).getFinal_qty_Piece() +
//                            "\t     " + deliveryDetailList.get(i).getAdj_qty() + "\t     " + deliveryDetailList.get(i).getAdj_qty_Piece()
//                            + "\t    " + deliveryDetailList.get(i).getCaseprice() + "\t    " + deliveryDetailList.get(i).getPieceprice();
//                    logFile.generateValueLog(value);
//                }


                }
            }
        }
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
        builder.setPositiveButton(getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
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
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi);
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude) {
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
            LocationTableAdapter.updateGeoLocation(data);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(InvoiceSummaryDeliveryActivity.this)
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
                                    InvoiceSummaryDeliveryActivity.this, 1000);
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
    public void onConnected( Bundle bundle) {

    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    @Override
    public void onConnectionFailed(@NonNull  ConnectionResult connectionResult) {

    }

    @Override
    public void PlusPressed() {

    }

    @Override
    public void MinusPressed(int pos, int index, String val, String uom) {

    }

    @Override
    public void TextChange() {
        rvItems.post(new Runnable()
        {
            @Override
            public void run() {
                invoiceSummaryAdapter.notifyDataSetChanged();
            }
        });
    }

    @Override
    public void SaveData(String Comment,String Paymode, String amount, Bitmap img) {

    }

//    @Override
//    public void saveTempData() {
//        DeliveryCommentDialogFragment newDialogFragment = new DeliveryCommentDialogFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("amount", "0.00");
//        bundle.putString("isImageSet", "N");
//        bundle.putString("paymode", "CR");
//        bundle.putString("remark", "");
//        newDialogFragment.setArguments(bundle);
//        FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
//        newDialogFragment.show(transaction, "New_Dialog_Fragment");
//    }

    @Override
    public void deliveryApproval() {
        finish();
    }


}
