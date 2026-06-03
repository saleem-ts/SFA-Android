package com.product.sfa.fieldservice.servicejob;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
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
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import com.product.sfa.R;
import com.product.sfa.ServiceJobSummaryListener;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesListener;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalListener;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionDetailServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionHeaderServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeTempTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobDetailActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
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
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewRequiredPartsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobImageNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobImageTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;


public class ViewInvoiceSJActivity extends AppCompact implements SalesListener, ApprovalListener,CashInvoiceSummaryServiceListener, ServiceJobSummaryListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener{
    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvChargeable,tvTotalItem,tvDiscount,
            tvTotalVal1,tvTotalVal,tvDisc,tvSubtotal,tvSubtotalVal,tvVat,tvVatVal,tvGrandTotal,
            tvGrandTotalVal,tvServiceCharge,tvServiceChargeTxt,tv_SubTotal;
    Button btnConfirm,btnOverride;
    RecyclerView rvItemInvoice,rvServiceCharge;
    RelativeLayout rlBack,rlInvoiceHeaderSection,rlServiceChargeHeader;
    String customerId,transaction_id,reqId,isPage="";
    ImageView ivClear,ivMenu;
    EditText etSearch,etDiscVal;
    public ProgressBar progressBar;
    CustomerDataModel cusData;
    String pKey = "0",serviceType,warranty,serialNumber,schedule_date;
    Double initialtotal=0.00;
    private LogFile logFile;
    private FusedLocationProviderClient client;
    ServiceJobDetailActivity activity;
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();

    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    ArrayList<SalesDetailDataModel> item_detail_ist = new ArrayList<>();
    ArrayList<SalesDetailDataModel> item_detail_ist2 = new ArrayList<>();


    LanguageManager languageManager;
    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack","Divella Farfelle Pasta 500g offer Pack2","Divella Farfelle Pasta 500g offer Pack3","Divella Farfelle Pasta 500g offer Pack3"};
    String[] itemCode = {"IC35826","IC35827","IC35828","IC35829"};
    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;
    String asset,jobId;

    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<ServiceChargeArrayList> service_charge_details = new ArrayList<>();
    private ArrayList<ServiceChargeArrayList> service_charge_rv_list = new ArrayList<>();
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> required_parts_list = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> service_job_list = new ArrayList<>();
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    private ViewInvoiceSJAdapter serviceJobItemPartAdapter;
    ServiceChargeInvoiceAdapter serviceChargeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            SalesTransactionDetailTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            SalesTransactionHeaderServiceJobTableAdapter.init(this);
            SalesTransactionDetailServiceJobTableAdapter.init(this);
            InvoiceHeaderServiceJobTableAdapter.init(this);
            InvoiceDetailServiceJobTableAdapter.init(this);
            NewRequiredPartsTableAdapter.init(this);
            ServiceJobHeaderTableAdapter.init(this);
            ServiceJobHeaderNewTableAdapter.init(this);
            ServiceJobImageNewTableAdapter.init(this);
            ServiceJobImageTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            ServiceJobTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            LocationTableAdapter.init(this);
            RouteTableAdapter.init(this);
            RequiredPartsDetailTableAdapter.init(this);
            InvoiceServiceChargeTableAdapter.init(this);
            ServiceChargeTempTableAdapter.init(this);
            InvoiceHeaderServiceJobTableAdapter.init(this);
            InvoiceDetailServiceJobTableAdapter.init(this);
            setContentView(R.layout.activity_service_job_view_invoice);

            cast();
            getIntentValues();
            initItemsRecyclerView();
            initValuesToViews();
            setCategorySpinner();
            setsubCatSpinner();
            getInvoiceData();
            listners();
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
    private void getInvoiceData() {
        item_detail_ist=InvoiceDetailServiceJobTableAdapter.getInvoiceDetailData(String.valueOf(transaction_id), customerId, "");

        for (int i = 0; i < item_detail_ist.size(); i++) {
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_clr_id(String.valueOf(pKey));
            list.setItm_code(item_detail_ist.get(i).getItm_code());
            list.setItm_name(item_detail_ist.get(i).getItm_name());
            list.setHuomname(item_detail_ist.get(i).getHuomname());
            list.setCld_itm_id(item_detail_ist.get(i).getCld_itm_id());
            list.setCasePrice(item_detail_ist.get(i).getCasePrice());
            list.setPiecePrice("0.00");
            list.setCaseQty(item_detail_ist.get(i).getCaseQty());
            list.setPieceQty("0");
            list.setSelectedHigherUom(item_detail_ist.get(i).getH_uom_id());
            list.setHigherUpc(item_detail_ist.get(i).getHigherUpc());

            list.setLineTotal(item_detail_ist.get(i).getLineTotal());
            list.setVatPercent(item_detail_ist.get(i).getVatPercent());
            list.setIsVatEnabled(item_detail_ist.get(i).getIsVatEnabled());

            list.setDiscount(item_detail_ist.get(i).getDiscount());
            list.setTotalWithoutDisc(item_detail_ist.get(i).getTotalWithoutDisc());

            list.setIsChargable(item_detail_ist.get(i).getIsChargable());
            list.setCatID(item_detail_ist.get(i).getCatID());
            list.setBrandId(item_detail_ist.get(i).getBrandId());
            item_detail_ist2.add(list);
        }

        serviceJobItemPartAdapter.notifyDataSetChanged();
        getServiceChargeData();
        priceCalculation();
    }

    private void getServiceChargeData() {
        service_charge_rv_list.clear();
        service_charge_rv_list.addAll(InvoiceServiceChargeTableAdapter.getAllServiceData(jobId));

        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        serviceChargeAdapter.notifyDataSetChanged();

    }


    @Override
    protected void onResume() {
        super.onResume();


    }

    private void initValuesToViews() {
        try {
            tvTitle.setText(getResources().getString(R.string.Invoice));

                etDiscVal.setEnabled(false);
                ivMenu.setVisibility(View.GONE);

        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customerId = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            jobId = getIntent().getStringExtra("jobId");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerId = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

        jobId = savedInstanceState.getString("job_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerId);
        outState.putString("transaction_id", transaction_id);

        outState.putString("job_id", jobId);


    }

    private void priceCalculation() {
        try {
            double initialTotal = 0.00,finalLineTotal = 0.00,discountTotal=0.00;
            double subTotal = 0.00;
            double vatPercent = 0.00;
            double serviceCharge = 0.00;
            double discount=0.00;
            double totLineTotal=0.00;
            double totWithoutDisc=0.00;

        ArrayList<SalesDetailDataModel> list = new ArrayList<>();

            for (int i = 0; i < item_detail_ist2.size(); i++) {
                if(item_detail_ist2.get(i).getIsChargable().equals("Y")) {
                    double lineTotal=0.00;
                    double initialLineTotal = 0.00;

                    if (Double.parseDouble(item_detail_ist2.get(i).getDiscount()) > 0) {
                        discount = discount + Double.parseDouble(item_detail_ist2.get(i).getDiscount());
                    }
                    totLineTotal = totLineTotal+Double.parseDouble(item_detail_ist2.get(i).getLineTotal());
                    totWithoutDisc = totWithoutDisc+Double.parseDouble(item_detail_ist2.get(i).getTotalWithoutDisc());

                    initialLineTotal = (Double.parseDouble(item_detail_ist2.get(i).getCaseQty()) * Double.parseDouble(item_detail_ist2.get(i).getCasePrice()));
                    initialTotal = initialTotal + lineTotal;
                    finalLineTotal = finalLineTotal + initialLineTotal;

                    if (item_detail_ist2.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = (Double.parseDouble(item_detail_ist2.get(i).getVatPercent()) / 100) * lineTotal;
                        Log.d("vat", item_detail_ist2.get(i).getVatPercent());
                        vatPercent = vatPercent + vat;
                    }
                }

            }
        discountTotal=totWithoutDisc-totLineTotal;

        for(int i=0;i<service_charge_rv_list.size();i++){
              serviceCharge = serviceCharge + Double.parseDouble(service_charge_rv_list.get(i).getPrice());
            }

        tvDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discountTotal) + " ");
        tvSubtotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totLineTotal) + " ");
        tvServiceCharge.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", serviceCharge) + " ");
        tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
        tvGrandTotalVal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totLineTotal+serviceCharge + vatPercent) + " ");

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }

    public ArrayList<SalesDetailDataModel> filter(String searchKey) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < item_detail_ist2.size(); i++) {
                SalesDetailDataModel model = item_detail_ist2.get(i);
                if (model.getItm_code().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return list;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    private void initItemsRecyclerView() {
        rvItemInvoice = findViewById(R.id.rv_items_invoice_details_history);
        rvServiceCharge = findViewById(R.id.rv_service_charge);
        setCustomerLayoutManager();
        serviceJobItemPartAdapter = new ViewInvoiceSJAdapter(this,item_detail_ist2,isPage);
        rvItemInvoice.setAdapter(serviceJobItemPartAdapter);
        serviceChargeAdapter = new ServiceChargeInvoiceAdapter( this, service_charge_rv_list);
        rvServiceCharge.setAdapter(serviceChargeAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItemInvoice.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
        rvServiceCharge.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void cast() {
        try {
            ablCustomerSelection = findViewById(R.id.abl_customer_selection);
            rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
            tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
            cvSearch = findViewById(R.id.cv_search);
            cvSpinnerCat = findViewById(R.id.cv_spinner_cat);
            cvSpinnerSubCat = findViewById(R.id.cv_spinner_subCat);
            tvBrand = findViewById(R.id.tv_select_part_brand);
            tvCategory = findViewById(R.id.tv_select_part_category);
            tvItem = findViewById(R.id.tv_item);
            tvUom = findViewById(R.id.tv_uom);
            tvQty = findViewById(R.id.tv_qty);
            ivClear = findViewById(R.id.iv_clear);
            tvChargeable = findViewById(R.id.tv_chargeable);
            tvTotalItem = findViewById(R.id.tv_total_item_part);
            tvTotalVal = findViewById(R.id.tv_total_val_invoice_details_history);
            tvTotalVal1 = findViewById(R.id.tv_total_amt_val_invoice_details_history);
            tvDiscount = findViewById(R.id.tv_discount_amt_val_invoice_details_history);
            tvDisc = findViewById(R.id.tv_discount_invoice_details_history);
            etDiscVal = findViewById(R.id.et_discount_val_invoice_details_history);
            tvSubtotal = findViewById(R.id.tv_subtotal_details_history);
            tvSubtotalVal = findViewById(R.id.tv_sub_total_val_invoice_details_history);
            tvVat = findViewById(R.id.tv_vat_details_history);
            tvVatVal = findViewById(R.id.tv_vat_val_invoice_details_history);
            tvGrandTotal = findViewById(R.id.tv_grand_total_invoice_detail_history);
            tvGrandTotalVal = findViewById(R.id.tv_grand_total_val_invoice_detail_history);
            btnOverride = findViewById(R.id.btn_override);
            etSearch = findViewById(R.id.et_search);
            ivMenu = findViewById(R.id.iv_menu);
            tvServiceCharge = findViewById(R.id.tv_service_amt_val_invoice_details_history);
            rlInvoiceHeaderSection = findViewById(R.id.layout5);
            rlServiceChargeHeader = findViewById(R.id.layout_service_charge);
            tvServiceChargeTxt = findViewById(R.id.tv_service_charge);
            tv_SubTotal = findViewById(R.id.tv_service_details_history);

            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            categoryList = new ArrayList<>();
            subCatList = new ArrayList<>();
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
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

            categoryAdapter = new SpinnerAdapter(ViewInvoiceSJActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void setsubCatSpinner() {
        try {
            subCatList.clear();
            ArrayList<BrandDataModel> subCateList = BrandTableAdapter.getAllBrands();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_brand));
            subCatList.add(dataModel);
            for (int i = 0; i < subCateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(subCateList.get(i).getBrd_id());
                if (languageManager.getLang().equals("en")) {
                    data.setName(subCateList.get(i).getBrd_name());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(subCateList.get(i).getBrd_name_arabic());
                }
                subCatList.add(data);
            }

            subCatAdapter = new SpinnerAdapter(ViewInvoiceSJActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listners(){
        try {

            rlBack.setOnClickListener(view -> {
                finish();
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
                        serviceJobItemPartAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        serviceJobItemPartAdapter.updateList(item_detail_ist2);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(categoryList.get(position).getId(),subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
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
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

    }




    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void SaveData(String Comment, String isPage) {

    }

    @Override
    public void callPopup(int pos) {

    }

    @Override
    public void ApprovalData(int pos) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }


    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_detail_ist2.size(); i++) {
            SalesDetailDataModel model = item_detail_ist2.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatID())) {
                    list.add(model);
                }
            }
            else if(catId.equals("0") && !(subCatId.equals("0"))){
                if(subCatId.equals(model.getBrandId())){
                    list.add(model);
                }
            }
            else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatID()) && subCatId.equals(model.getBrandId())) {
                    list.add(model);
                }
            }

        }
        serviceJobItemPartAdapter.updateList(list);
//        priceCalculation();

//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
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
        builder.setMessage(getResources().getString(R.string.we_need_the) + permissionName.toUpperCase() +  getResources().getString(R.string.permission_please_permit_the_permission_through)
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
                    String msg = getResources().getString(R.string.new_latitude) + lat + getResources().getString(R.string.new_longitude) + longi;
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
        String msg = getResources().getString(R.string.new_latitude) + latitude + getResources().getString(R.string.new_longitude) + longitude;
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(ViewInvoiceSJActivity.this)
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
                                    ViewInvoiceSJActivity.this, 1000);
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

    @Override
    public void deliveryApproval() {
        finish();
    }


    @Override
    public void SaveDataCash(String payType, String subTotal) {
//        continueData(payType);
    }

    @Override
    public void SaveDataConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt,String PaymentType,String Status_type,String actionType) {

    }

    @Override
    public void SaveDataWithoutConfirmfromCashscreen(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype) {
    }
    public void SaveDataWithoutConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype) {

    }
}