package com.product.sfa.fieldservice.servicejob;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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


public class InvoiceSummaryServiceJobActivity extends AppCompact implements SalesListener, ApprovalListener,CashInvoiceSummaryServiceListener, ServiceJobSummaryListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener{
    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvChargeable,tvTotalItem,tvDiscount,
            tvTotalVal1,tvTotalVal,tvDisc,tvSubtotal,tvSubtotalVal,tvVat,tvVatVal,tvGrandTotal,
            tvGrandTotalVal,tvServiceCharge,tvServiceChargeTxt;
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

    LanguageManager languageManager;
    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack","Divella Farfelle Pasta 500g offer Pack2","Divella Farfelle Pasta 500g offer Pack3","Divella Farfelle Pasta 500g offer Pack3"};
    String[] itemCode = {"IC35826","IC35827","IC35828","IC35829"};
    String stvSubTotal, stvVat, stvTotalAmount,remarkService,isApproval,stvInitialTotal,total;
    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;
    String asset, complaint, remark, date, id, imgs, asst_id,assetCode,workingStatusId,workingStatusName,jobId,actionType,remarkAt,asset_name,asset_serial_no;
Double discount;

    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<ServiceChargeArrayList> service_charge_details = new ArrayList<>();
    private ArrayList<ServiceChargeArrayList> service_charge_rv_list = new ArrayList<>();
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list_save = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> required_parts_list = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> service_job_list = new ArrayList<>();
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    private ArrayList<ImageDataModel> service_img_list_at = new ArrayList<>();
    private ServiceJobItemPartInvoiceAdapter serviceJobItemPartAdapter;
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
            ServiceChargeTempTableAdapter.init(this);
            setContentView(R.layout.activity_invoice_summary_service_job);

            cast();
            getIntentValues();
            initValuesToViews();
            setCategorySpinner();
            setsubCatSpinner();
            initItemsRecyclerView();
            getCustomerData();
            getCustomerARDataFromDB(customerId);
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
        ServiceJobTableAdapter.updateRemarkActionTaken(reqId,"","");
        Intent intent = new Intent(InvoiceSummaryServiceJobActivity.this, ServiceJobDetailActivity.class);
        intent.putExtra("customer_id", customerId);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("req_id", reqId);
        intent.putExtra("isPage", "edit");
        intent.putExtra("serviceType", serviceType);
        intent.putExtra("warranty", warranty);
        intent.putExtra("asset_name", asset);
        intent.putExtra("asset_name", asset_name);
        intent.putExtra("complaint_name", complaint);
        intent.putExtra("remark", remark);
        intent.putExtra("img", imgs);
        intent.putExtra("reqNumber", id);
        intent.putExtra("asset_id", asst_id);
        intent.putExtra("asset_code", assetCode);
        intent.putExtra("asset_serial_no", asset_serial_no);
        intent.putExtra("date", date);
        intent.putExtra("workingStatusId", workingStatusId);
        intent.putExtra("workingStatusName", workingStatusName);
        intent.putExtra("job_id", jobId);
        intent.putExtra("remarkAT", remarkAt);
        intent.putExtra("remark_service", remarkService);
        intent.putExtra("IsApproval", isApproval);
        intent.putExtra("schedule_date",schedule_date);
        startActivity(intent);
        finish();
    }

    private void getCustomerData() {
        try {
            pKey = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJob(transaction_id,customerId);
//            getServiceChargeData();

            if (Integer.parseInt(pKey) > 0) {
                etDiscVal.setText(SalesTransactionHeaderServiceJobTableAdapter.getDiscountAmt(transaction_id,customerId));
                getEditSalesJobItemData(1, "normal", "", "", "");
            }
            else {
                getCustomerDataAddNew("", "", "", 1, "normal");
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();


    }

    private void initValuesToViews() {
        try {
            tvTitle.setText(getResources().getString(R.string.Invoice));

                btnConfirm.setVisibility(View.VISIBLE);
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
            reqId = getIntent().getStringExtra("req_id");
            isPage = getIntent().getStringExtra("isPage");
            serviceType = getIntent().getStringExtra("serviceType");
            warranty = getIntent().getStringExtra("warranty");
            asset = getIntent().getStringExtra("asset_name");
            complaint = getIntent().getStringExtra("complaint_name");
            remark = getIntent().getStringExtra("remark");
            date = getIntent().getStringExtra("date");
            id = getIntent().getStringExtra("reqNumber");
            imgs = getIntent().getStringExtra("img");
            asst_id = getIntent().getStringExtra("asset_id");
            assetCode = getIntent().getStringExtra("asset_code");
            workingStatusId = getIntent().getStringExtra("workingStatusId");
            workingStatusName = getIntent().getStringExtra("workingStatusName");
            jobId = getIntent().getStringExtra("job_id");
            remarkAt = getIntent().getStringExtra("remarkAT");
            actionType = getIntent().getStringExtra("actionType");
            remarkService = getIntent().getStringExtra("remark_service");
            isApproval = getIntent().getStringExtra("IsApproval");
            asset_serial_no = getIntent().getStringExtra("asset_serial_no");
            schedule_date = getIntent().getStringExtra("schedule_date");




        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customerId = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        reqId = savedInstanceState.getString("req_id");
        isPage = savedInstanceState.getString("isPage");
        serviceType = savedInstanceState.getString("serviceType");
        warranty = savedInstanceState.getString("warranty");
        asset = savedInstanceState.getString("asset_name");
        complaint = savedInstanceState.getString("complaint_name");
        remark = savedInstanceState.getString("remark");
        date = savedInstanceState.getString("date");
        id = savedInstanceState.getString("reqNumber");
        imgs = savedInstanceState.getString("img");
        asst_id = savedInstanceState.getString("asset_id");
        assetCode = savedInstanceState.getString("asset_code");
        workingStatusId = savedInstanceState.getString("workingStatusId");
        workingStatusName = savedInstanceState.getString("workingStatusName");
        jobId = savedInstanceState.getString("job_id");
        remarkAt=savedInstanceState.getString("remarkAT");
        actionType=savedInstanceState.getString("actionType");
        remarkService=savedInstanceState.getString("remark_service");
        isApproval=savedInstanceState.getString("IsApproval");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerId);
        outState.putString("transaction_id", transaction_id);
        outState.putString("req_id", reqId);
        outState.putString("isPage", isPage);
        outState.putString("serviceType", serviceType);
        outState.putString("warranty", warranty);
        outState.putString("asset_name", asset);
        outState.putString("complaint_name", complaint);
        outState.putString("remark", remark);
        outState.putString("date", date);
        outState.putString("reqNumber", id);
        outState.putString("img", imgs);
        outState.putString("asset_id", asst_id);
        outState.putString("asset_code", assetCode);
        outState.putString("workingStatusId", workingStatusId);
        outState.putString("workingStatusName", workingStatusName);
        outState.putString("job_id", jobId);
        outState.putString("remarkAT", remarkAt);
        outState.putString("actionType", actionType);
        outState.putString("remark_service", remarkService);
        outState.putString("IsApproval", isApproval);

    }


    private void getCustomerDataAddNew(String catId,String subCatId,String prdName,int count,String type){
        try {
            String query = "c.cus_id in (" + customerId + ")";
            progressBar.setCancelable(false);
            progressBar.show();
            item_list.clear();
            sales_details.clear();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeSalesForSpinnersales(count, query);//customer_id, payment_type);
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
                model.setStockqty(item_list.get(i).getStockquantity());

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

                model.setCaseQty("0");
                model.setTotalpcs(String.valueOf(qty));
                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCatID(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                model.setBrandId(item_list.get(i).getPrd_brd_id());

                model.setSortOrder(Integer.parseInt("0"));
                model.setH_uom_id(item_list.get(i).getH_uom_id());
                model.setHuomname(ItemsUOMTableAdapter.getUomNameFromID(item_list.get(i).getH_uom_id()));
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setDiscAmt("0.00");
                model.setDiscPrice(item_list.get(i).getCasePrice());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setPrd_image(item_list.get(i).getPrd_Image());
                model.setIsChargable("N");

                model.setIndex(i);
                sales_details.add(model);
            }

            priceCalculation();
            serviceJobItemPartAdapter.updateList(sales_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


    }
    private void getEditSalesJobItemData(int count,String type,String catId,String subCatId,String prdName){
        try {

            sales_details.clear();

            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = SalesTransactionDetailServiceJobTableAdapter.getNewOrderRequestDataForInvoice(String.valueOf(transaction_id), customerId, count, "");
            for (int i = 0; i < list.size(); i++) {
                if (Double.parseDouble(list.get(i).getStockqty()) > 0) {
                    SalesDetailDataModel model = new SalesDetailDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                    } else {
                        model.setItm_name(list.get(i).getItm_name_arabic());
                    }

                    model.setItmId(list.get(i).getCld_itm_id());
                    int qty = Integer.parseInt(list.get(i).getStockqty());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
                    qty = qty - saleqty;


                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));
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
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    model.setTrans_type("SL");
                    model.setCatID(list.get(i).getCatID());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setSubCatID(list.get(i).getSubCatID());
//                if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
//                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
//                } else {
//                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
//                }

                    model.setH_uom_id(list.get(i).getH_uom_id());
                    model.setHuomname(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getH_uom_id()));
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setCasePrice(list.get(i).getH_uom_price());
                    model.setDiscAmt(list.get(i).getDiscAmt());
                    model.setLineTotal(list.get(i).getLineTotal());
                    model.setDiscPrice(list.get(i).getDiscPrice());
                    model.setLowerUpc(list.get(i).getH_uom_upc());
                    model.setHigherUpc(list.get(i).getL_uom_upc());
                    model.setIsChargable(list.get(i).getIsChargable());
                    model.setBrandId(list.get(i).getBrandId());
                    model.setIndex(i);
                    sales_details.add(model);
                }

            }

            // SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            serviceJobItemPartAdapter.notifyDataSetChanged();
            priceCalculation();
            getServiceChargeData();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getServiceChargeData() {
        service_charge_rv_list.clear();
        service_charge_details.clear();
        service_charge_rv_list = ServiceChargeTempTableAdapter.getAllServiceData();
        for(int i = 0;i<service_charge_rv_list.size();i++){
            ServiceChargeArrayList list = new ServiceChargeArrayList();
            list.setPrice(service_charge_rv_list.get(i).getPrice());
            list.setServiceName(service_charge_rv_list.get(i).getServiceName());
            list.setServiceId(service_charge_rv_list.get(i).getServiceId());
            service_charge_details.add(list);
        }
        serviceChargeAdapter.notifyDataSetChanged();
        if(sales_details.size()==0){
            rlInvoiceHeaderSection.setVisibility(View.GONE);
        }
        else {
            rlInvoiceHeaderSection.setVisibility(View.VISIBLE);
        }
        if(service_charge_details.size()==0){
            rlServiceChargeHeader.setVisibility(View.GONE);
            tvServiceChargeTxt.setVisibility(View.GONE);
        }
        else {
            rlServiceChargeHeader.setVisibility(View.VISIBLE);
            tvServiceChargeTxt.setVisibility(View.VISIBLE);
        }

    }

    private void priceCalculation() {
      //  try {
//            double initialTotal = 0.00,finalLineTotal = 0.00;
//            double subTotal = 0.00;
//            double vatPercent = 0.00;
//            double discountTotal = 0.00;
//            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
//
//            for (int i = 0; i < sales_details.size(); i++) {
//                if(sales_details.get(i).getIsChargable().equals("Y")) {
//                    double lineTotal = 0.00;
//                    double initialLineTotal = 0.00;
//                    if (Double.parseDouble(sales_details.get(i).getDiscPrice()) > 0) {
//                        lineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getDiscPrice()));
//                    } else {
//                        lineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice()));
//                    }
//                    initialLineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice()));
//
//                    initialTotal = initialTotal + lineTotal;
//
//                    finalLineTotal = finalLineTotal + initialLineTotal;
//                    if (sales_details.get(i).getIsVatEnabled().equals("Y")) {
//                        double vat = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * lineTotal;
//                        Log.d("vat", sales_details.get(i).getVatPercent());
//                        vatPercent = vatPercent + vat;
//                    }
//                }
//                else {
//                    initialTotal = initialTotal+0.00;
//                    vatPercent =vatPercent+ 0.00;
//                    discountTotal = discountTotal+0.00;
//
//                    finalLineTotal = finalLineTotal+0.00;
//                    if(etDiscVal.getText().length()>0){
//                        if(Double.parseDouble(etDiscVal.getText().toString()) > initialTotal){
//                            etDiscVal.setText("0.00");
//                        }
//                    }
//                }
//            }
//            Log.d("subtotal", String.valueOf(initialTotal));
//          // tvTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", initialTotal) + " ");
//            if (etDiscVal.getText().toString().equals("0.00")) {
//                subTotal = initialTotal;
//            } else {
//                if (Double.parseDouble(etDiscVal.getText().toString()) > 0) {
//                    subTotal = initialTotal - Double.parseDouble(etDiscVal.getText().toString());
//                }
//            }
//
//        Log.d("subtotal", String.valueOf(initialTotal));
//        discountTotal =finalLineTotal-initialTotal;
//        tvTotalVal1.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", finalLineTotal) + " ");
//
//            tvSubtotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//            tvTotalVal1.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//            Log.d("total",tvSubtotalVal.getText().toString());
//            stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
//            stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
//            tvGrandTotalVal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
//            stvTotalAmount = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
//            initialtotal=initialTotal;
//
//            tvDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discountTotal) + " ");
//
//            if (etDiscVal.getText().toString().equals("") || etDiscVal.getText().toString().equals("0.00")) {
//                subTotal = initialTotal;
//            } else {
//                if (Double.parseDouble(etDiscVal.getText().toString()) > 0) {
//                    subTotal = initialTotal - Double.parseDouble(etDiscVal.getText().toString());
//                }
//            }
//
//
//       // }
////        catch (Exception e){
////            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
////        }


//        try {
            double initialTotal = 0.00,finalLineTotal = 0.00,discountTotal=0.00;
            double subTotal = 0.00;
            double vatPercent = 0.00;
            double serviceCharge = 0.00;
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();

            for (int i = 0; i < sales_details.size(); i++) {
                if(sales_details.get(i).getIsChargable().equals("Y")) {
                    double lineTotal=0.00;
                    double initialLineTotal = 0.00;

                    if (Double.parseDouble(sales_details.get(i).getDiscPrice()) > 0) {
                        lineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getDiscPrice()));
                    } else {
                        lineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice()));
                    }

                    initialLineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice()));
                    initialTotal = initialTotal + lineTotal;
                    finalLineTotal = finalLineTotal + initialLineTotal;

                    if (sales_details.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * lineTotal;
                        Log.d("vat", sales_details.get(i).getVatPercent());
                        vatPercent = vatPercent + vat;
                    }
                }
                else {
                    initialTotal = initialTotal+0.00;
                    finalLineTotal = finalLineTotal+0.00;
                    discountTotal = discountTotal+0.00;
                    discount= discountTotal;
                    vatPercent =vatPercent+ 0.00;
                    if(etDiscVal.getText().length()>0){
                        if(Double.parseDouble(etDiscVal.getText().toString()) > initialTotal){
                            etDiscVal.setText("0.00");
                        }
                    }
                }
            }
            for(int i=0;i<service_charge_details.size();i++){
              serviceCharge = serviceCharge + Double.parseDouble(service_charge_details.get(i).getPrice());
            }
            Log.d("subtotal", String.valueOf(initialTotal));
            discountTotal =finalLineTotal-initialTotal;
            discount= Double.parseDouble(tvDiscount.getText().toString().trim());
            total = String.valueOf(initialTotal);
            tvTotalVal1.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", initialTotal) + " ");
            stvInitialTotal = (String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", initialTotal) + " ");
          //  tvTotalVal1.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", finalLineTotal) + " ");
            tvDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discountTotal) + " ");
            tvServiceCharge.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", serviceCharge) + " ");
            initialtotal=initialTotal;
        if(Double.parseDouble(tvServiceCharge.getText().toString().trim())>0){
            subTotal = initialTotal+Double.parseDouble(tvServiceCharge.getText().toString().trim());
        }
        else {
            subTotal = initialTotal;
        }
//            if (etDiscVal.getText().toString().equals("") || etDiscVal.getText().toString().equals("0.00")) {
//               // subTotal = initialTotal;
//                if(Double.parseDouble(tvServiceCharge.getText().toString().trim())>0){
//                    subTotal = initialTotal+Double.parseDouble(tvServiceCharge.getText().toString().trim());
//                }
//            } else {
//                if (Double.parseDouble(etDiscVal.getText().toString()) > 0) {
//                    subTotal = initialTotal - Double.parseDouble(etDiscVal.getText().toString());
//                }
//                if(Double.parseDouble(tvServiceCharge.getText().toString().trim())>0){
//                    subTotal = subTotal+Double.parseDouble(tvServiceCharge.getText().toString().trim());
//                }
//                else {
//
//                }
//            }


            tvSubtotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvGrandTotalVal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvTotalAmount = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

    }

    public ArrayList<SalesDetailDataModel> filter(String searchKey) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                SalesDetailDataModel model = sales_details.get(i);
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
        serviceJobItemPartAdapter = new ServiceJobItemPartInvoiceAdapter( this, sales_details,isPage);
        rvItemInvoice.setAdapter(serviceJobItemPartAdapter);
        serviceChargeAdapter = new ServiceChargeInvoiceAdapter( this, service_charge_details);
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
            btnConfirm = findViewById(R.id.btn_confirm_loadin);
            etSearch = findViewById(R.id.et_search);
            ivMenu = findViewById(R.id.iv_menu);
            tvServiceCharge = findViewById(R.id.tv_service_amt_val_invoice_details_history);
            rlInvoiceHeaderSection = findViewById(R.id.layout5);
            rlServiceChargeHeader = findViewById(R.id.layout_service_charge);
            tvServiceChargeTxt = findViewById(R.id.tv_service_charge);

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

            categoryAdapter = new SpinnerAdapter(InvoiceSummaryServiceJobActivity.this, categoryList);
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

            subCatAdapter = new SpinnerAdapter(InvoiceSummaryServiceJobActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listners(){
        try {

            rlBack.setOnClickListener(view -> {
                AlertDialog.Builder builder = new AlertDialog.Builder(InvoiceSummaryServiceJobActivity.this);
                builder.setTitle(getResources().getString(R.string.confirmation));
                builder.setMessage(getResources().getString(R.string.are_you_sure_you_want_to_go_back));
                builder.setPositiveButton(getResources().getString(R.string.yes), (dialogInterface, i) -> {
//                finish();
                ServiceJobTableAdapter.updateRemarkActionTaken(reqId,"","");
                    Intent intent = new Intent(InvoiceSummaryServiceJobActivity.this, ServiceJobDetailActivity.class);
                    intent.putExtra("customer_id", customerId);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("req_id", reqId);
                    intent.putExtra("isPage", "edit");
                    intent.putExtra("serviceType", serviceType);
                    intent.putExtra("warranty", warranty);
                    intent.putExtra("asset_name", asset);
                    intent.putExtra("asset_name", asset_name);
                    intent.putExtra("complaint_name", complaint);
                    intent.putExtra("remark", remark);
                    intent.putExtra("img", imgs);
                    intent.putExtra("reqNumber", id);
                    intent.putExtra("asset_id", asst_id);
                    intent.putExtra("asset_code", assetCode);
                    intent.putExtra("asset_serial_no", asset_serial_no);
                    intent.putExtra("date", date);
                    intent.putExtra("workingStatusId", workingStatusId);
                    intent.putExtra("workingStatusName", workingStatusName);
                    intent.putExtra("job_id", jobId);
                    intent.putExtra("remarkAT", remarkAt);
                    intent.putExtra("remark_service", remarkService);
                    intent.putExtra("IsApproval", isApproval);
                    intent.putExtra("schedule_date",schedule_date);
                    startActivity(intent);
                    finish();
            });
                builder.setNegativeButton(getResources().getString(R.string.no), (dialogInterface, i) -> {
                    // Do nothing
                });
                builder.show();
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
                        serviceJobItemPartAdapter.updateList(sales_details);
                    }
                }

            });
            etDiscVal.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if(etDiscVal.getText().length()>0) {
                        if (Double.parseDouble(etDiscVal.getText().toString()) <= Double.parseDouble(tvTotalVal.getText().toString())) {
                            etDiscVal.setSelection(etDiscVal.getText().length());
                        }
                        else {
                            etDiscVal.setText("0.00");
                        }
                    }
//                    else {
//                        etDiscVal.setText("0.00");
//                    }
                    priceCalculation();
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
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(getApplicationContext(), v);
                menuObject.inflate(R.menu.menu_delete_invoice);
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {

                        switch ((item.getItemId())) {
                            case R.id.delete:
                                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_invoice), getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete","");

                                return true;
                        }
                        return true;


                    }
                });
                menuObject.show();
            });
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }

        btnConfirm.setOnClickListener(v -> {
            //showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "approval","");
//            saveData("N");
            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed","");
            //saveDataNew();
        });
    }
    public Boolean isDataChange() {
        int changeFlag = 0;
        for (int i = 0; i < sales_details.size(); i++) {
            if(Double.parseDouble(sales_details.get(i).getCaseQty()) >0){
                changeFlag = 1;
                break;
            }
            else {
                changeFlag = 0;
            }
        }
        if(changeFlag == 1){
            return true;
        }
        else {
            return false;
        }
    }




//    private void saveDataNew() {
//
//    }

    @Override
    public void PlusPressed(int pos) {
        priceCalculation();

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
        if (tag == Constants.InsServiceForApprovalTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "insApproval","");
            progressBar.dismiss();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
            SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
            SalesTransactionHeaderServiceJobTableAdapter.deletetrxndetail();
            ServiceChargeTempTableAdapter.deleteServiceChargedetail();
            finish();
        }
        else if (String.valueOf(tag).equals("proceed")) {

            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            if(cusData.getRcs_CusType().contains("CS")){
                CashTypeServiceFragment cashTypeDialog = new CashTypeServiceFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customerId);
                bundle.putString("transaction_id", transaction_id);
               // bundle.putString("tvSubTotal", tvSubtotalVal.getText().toString());
                bundle.putString("isPage", isPage);
                cashTypeDialog.setArguments(bundle);
                cashTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");

            }
            else if((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y"))){
                CustomerTypeServiceFragment customerTypeDialog = new CustomerTypeServiceFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customerId);
                bundle.putString("transaction_id", transaction_id);
                bundle.putString("isPage", isPage);
                customerTypeDialog.setArguments(bundle);
                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            }
            else {
                continueData("CR");
            }


        }
//        else if (String.valueOf(tag).equals("shareA")) {
//            Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            intent.putExtra("EXIT", true);
//            intent.putExtra("customer_id", customerId);
//            intent.putExtra("transaction_id", transaction_id);
//            startActivity(intent);
//            finish();
//        }
//        if (String.valueOf(tag).equals("share")) {
//            try{
//                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://sfa-muom.dev-ts.online/UploadFiles/Invoice/Invoice.pdf"));
//                intent.setPackage("com.google.android.apps.docs");
//                startActivity(intent);
//            }catch (Exception e){
//
//            }
//            Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//            intent.putExtra("EXIT", true);
//            intent.putExtra("customer_id", customerId);
//            intent.putExtra("transaction_id", transaction_id);
//            startActivity(intent);
//            finish();
//
//        }

    }

    private void continueData(String payment_type) {
        try
        {

            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            String value = cusData.getNegativeInvoiceAmt();
            Double totalinvamt1 = Double.parseDouble(stvTotalAmount.trim());
            String tot1 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt1);
            Double totalinvamtnew1 = Double.parseDouble(tot1);
            if (value.equals("Y") && totalinvamtnew1<0.0){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amountnegative_allow), getResources().getString(R.string.ok),
                        "", "amountNegative","");
            }
            else{
                cusData = CustomerTableAdapter.getSingleCustomerType(customerId);

                Double totalinvamt = Double.parseDouble(stvTotalAmount.trim());

                String tot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalinvamt);
                Double totalinvamtnew = Double.parseDouble(tot);
                if (cusData.getRcs_CusType().equals("CR")) {

                    cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
                    double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                    double usedcreditlimit = 0;//Double.parseDouble(cusData.getCus_UsedCreditLimit());
                    // String number  = String.valueOf(totalinvamtnew).trim().replaceAll("[^0-9]", "");
                    double orderamt = totalinvamtnew;
                    long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                    usedcreditlimit = getTotalBalance();
                    //double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
                    double pdcamount = getTotalBalancepdc();
                    usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();


                    boolean DaysExceed = false;
                    if (payment_type.equals("CR")) {

                       // if (cusData.getEnableSalesSign().equals("Y")) {
                            ServiceJobSummaryCommentDialogFragment confirmDialog = new ServiceJobSummaryCommentDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("amount", "0.00");
                            bundle.putString("isImageSet", "N");
                            bundle.putString("isPage", isPage);
                            bundle.putString("payment_type", payment_type);
                            confirmDialog.setArguments(bundle);
                            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                            confirmDialog.show(transaction, "New_Dialog_Fragment");
//                        } else {
//                            SaveDataWithoutConfirm("", "0.00", null, null, "", "", "");
//                        }
                    } else {
                        if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                                    "", "amountZero","");
                        } else {
                            CashCustomerServiceInvoiceFragment customerDialog = new CashCustomerServiceInvoiceFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("total", totalinvamtnew.toString());
                            bundle.putString("customer_id", customerId);
                            bundle.putString("payment_type", payment_type);
                            customerDialog.setArguments(bundle);
                            customerDialog.show(getSupportFragmentManager(), "flag");
                        }
                    }



                } else {

                    if (Double.parseDouble(totalinvamtnew.toString()) < 0 && (payment_type.equals("POS") || payment_type.equals("OP"))) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.amount_less_than_zero), getResources().getString(R.string.ok),
                                "", "amountZero","");
                    } else {
                        CashCustomerServiceInvoiceFragment customerDialog = new CashCustomerServiceInvoiceFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("total", totalinvamtnew.toString());
                        bundle.putString("customer_id", customerId);
                        bundle.putString("payment_type", payment_type);
                        customerDialog.setArguments(bundle);
                        customerDialog.show(getSupportFragmentManager(), "flag");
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
                    "", "","");
        }
//

    }

    private double getTotalOrderAmt() {

        double total = 0.000;
        //total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total = CusOrderAmtTableAdapter.getTotalOrderAmount(customerId);
        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        return Double.parseDouble(strTotal);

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
    private void getCustomerDataAR() {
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
    private void clearDataAR() {
        item_list_AR.clear();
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



    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
//    if (String.valueOf(tag).equals("share")) {
//        Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
//        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//        intent.putExtra("EXIT", true);
//        intent.putExtra("customer_id", customerId);
//        intent.putExtra("transaction_id", transaction_id);
//        startActivity(intent);
//
//        finish();
//        }
//    else if (String.valueOf(tag).equals("shareA")) {
//        try{
//            Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("http://sfa-muom.dev-ts.online/UploadFiles/Invoice/Invoice.pdf"));
//            intent.setPackage("com.google.android.apps.docs");
//            startActivity(intent);
//        }catch (Exception e){
//
//        }
//        Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
//        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//        intent.putExtra("EXIT", true);
//        intent.putExtra("customer_id", customerId);
//        intent.putExtra("transaction_id", transaction_id);
//        startActivity(intent);
//        finish();
//    }
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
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
        priceCalculation();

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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(InvoiceSummaryServiceJobActivity.this)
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
                                    InvoiceSummaryServiceJobActivity.this, 1000);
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

//    @Override
//    public void SaveData(String payType,String subTotal) {
//        continueData(payType);
//    }

    @Override
    public void SaveDataCash(String payType, String subTotal) {
        continueData(payType);
    }

    @Override
    public void SaveDataConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt,String PaymentType,String Status_type,String actionType) {
        try {
            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

           if(!progressBar.isShowing()) {
               progressBar.setCancelable(false);
               progressBar.show();
           }
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customerId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setRemarks(Comment);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            img = null;
            String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
            chmodel.setSignature(encoded);
            chmodel.setJobId(jobId);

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
            String invseq= RouteTableAdapter.GetNextInvSequence();
            String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;
            item_header_list = SalesTransactionHeaderServiceJobTableAdapter.getAllSalesHeaderData(transaction_id, customerId);
            for (int i = 0; i < item_header_list.size(); i++) {


                chmodel.setSaleNumber(invoiceNumber);
                chmodel.setPayment_typeSub(PaymentType);
                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setPayment_type(cusData.getRcs_CusType());
                chmodel.setTotalSalesVatAmt(item_header_list.get(i).getTotalSalesVatAmt());
                chmodel.setTotalGoodReturnAmt(0.00);
                chmodel.setTotalGoodReturnVatAmt(0.00);
                chmodel.setTotalBadReturnAmt(0.00);
                chmodel.setTotalBadReturnVatAmt(0.00);
                chmodel.setTotalFreeSampleAmt(0.00);
                chmodel.setTotalPaidAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setVat(item_header_list.get(i).getVat());
                chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
                chmodel.setSubTotalWithoutDisc(item_header_list.get(i).getSubTotalWithoutDisc());
                chmodel.setInvoice_discount(String.valueOf(discount));
                chmodel.setApprovalHeadId(item_header_list.get(i).getApprovalHeadId());
                chmodel.setOrd_ID("");
                chmodel.setTotalInvoiceBalance(0.00);
                chmodel.setTotalReturnAmt(0.00);
                chmodel.setKey("");
                chmodel.setPass("");
                chmodel.setOverridetype("");
                chmodel.setCreditlimitkey("");
                chmodel.setCreditlimitpass("");
                chmodel.setAltinvnumber("");
            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            if (cusData.getFGSeperate().equals("Y")) {
                chmodel.setFgseperate("Y");
            } else {
                chmodel.setFgseperate("N");
            }

            pKey = InvoiceHeaderServiceJobTableAdapter.insertInvoiceHeader(chmodel);
            RouteTableAdapter.UpdateInvSequence();

            //   if (pKey > 0) {
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            //  long headerkey = SalesTransactionHeaderServiceJobTableAdapter.GetSalesHeaderID(transaction_id);

            for (int i = 0; i < sales_details.size(); i++) {
                //     SalesDetailDataModel model = new SalesDetailDataModel ();
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_clr_id(String.valueOf(pKey));
                list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                list.setCasePrice(sales_details.get(i).getCasePrice());
                list.setTransactionType(sales_details.get(i).getTrans_type());
                list.setPiecePrice("0.00");
                list.setCaseQty(sales_details.get(i).getCaseQty());
                list.setPieceQty("0");
                list.setSelectedHigherUom(sales_details.get(i).getH_uom_id());
                list.setSelectedLowerUom("");
                list.setHigherUpc("");
                list.setLowerUpc("");
                list.sethUomreturnPrice("");
                list.setlUomreturnPrice("");
                list.setStdCasePiece("");
                list.setStdPiecePrice("");
                list.setSellingCasePrice("");
                list.setSellingPiecePrice("");
                list.setElgretcaseQty("0");
                list.setElgretpieceQty("0");
                list.setLineTotal(sales_details.get(i).getDiscTotal());
                list.setVatPercent(sales_details.get(i).getVatPercent());
                list.setIsVatEnabled(sales_details.get(i).getIsVatEnabled());
                //list.setUpc(item_list.get(i).getUpc());
                list.setSal_id("");
                list.setSpa_prm_id("");
                list.setRsn_id("");
                list.setRet_Invoice_No("");
                list.setDiscount(sales_details.get(i).getDiscAmt());
                list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                list.setTotalWithoutDisc(sales_details.get(i).getLineTotal());
                list.setRetType("");
                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(sales_details.get(i).getCld_itm_id(), sales_details.get(i).getH_uom_id()));
                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getH_uom_id()));
                list.setIsChargable(sales_details.get(i).getIsChargable());
                model.add(list);
            }
            InvoiceDetailServiceJobTableAdapter.insertAllSalesDetails(model);
            //  }
//            service_charge_list = ServiceChargeTempTableAdapter.getAllServiceData();
//            ArrayList<ServiceChargeArrayList> model1 = new ArrayList<>();
//            if(service_charge_list.size()>0) {
//                for (int i = 0; i < service_charge_list.size(); i++) {
//                    ServiceChargeArrayList list = new ServiceChargeArrayList();
//                    list.setpKey(String.valueOf(pKey));
//                    list.setPrice(service_charge_list.get(i).getPrice());
//                    list.setServiceId(service_charge_list.get(i).getServiceId());
//                    model1.add(list);
//                }
//                InvoiceServiceChargeTableAdapter.insertAllServiceData(model1);
//            }

            ArrayList<ServiceChargeArrayList> model1 = new ArrayList<>();
            if(service_charge_details.size()>0) {
                for (int i = 0; i < service_charge_details.size(); i++) {
                    ServiceChargeArrayList list = new ServiceChargeArrayList();
                    list.setpKey(String.valueOf(pKey));
                    list.setPrice(service_charge_details.get(i).getPrice());
                    list.setServiceId(service_charge_details.get(i).getServiceId());
                    list.setServiceName(service_charge_details.get(i).getServiceName());
                    list.setReqId(jobId);
                    model1.add(list);
                }
                InvoiceServiceChargeTableAdapter.insertAllServiceData(model1);
            }




            service_job_list = ServiceJobTableAdapter.getAllJobHeaderData(customerId, transaction_id, reqId);

            ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
            list.setTransaction_id(transaction_id);
            list.setCus_ID(customerId);
            list.setAsset_Name(asset);
            list.setComplaint_title(service_job_list.get(0).getComplaint_title());
            list.setReq_ID(service_job_list.get(0).getReq_ID());
            list.setRequestNumber(service_job_list.get(0).getRequestNumber());
            list.setRemark(service_job_list.get(0).getRemark());
            list.setSelectedValue(service_job_list.get(0).getSelectedValue());
            list.setSelectedWarranty(service_job_list.get(0).getSelectedWarranty());
            list.setWorkingStatus(service_job_list.get(0).getWorkingStatus());
            list.setStatus(service_job_list.get(0).getStatus());
            list.setRemarkAt(service_job_list.get(0).getRemarkAt());
            list.setActionType(actionType);
            list.setJobId(jobId);
         String   actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);

            list.setActualStartTime(LoginSharedPref.getStartTime());
            list.setActualEndTime(actual_end_time);
            int pkeyNew = ServiceJobHeaderNewTableAdapter.insertAllServiceJobData(list);
//            if (pkeyNew>0){
//                ServiceJobHeaderTableAdapter.updateStatus(service_job_list.get(0).getReq_ID(),LoginSharedPref.getStartTime(),actual_end_time);
//            }
            ArrayList<SalesDetailDataModel> modelNew = new ArrayList<>();
            required_parts_list = RequiredPartsDetailTableAdapter.getRequiredPartsDataInvoice(transaction_id, customerId, reqId);
            for (int i = 0; i < required_parts_list.size(); i++) {

                SalesDetailDataModel list1 = new SalesDetailDataModel();
                list1.setCld_itm_id(required_parts_list.get(i).getCld_itm_id());
                list1.setH_uom_qty(required_parts_list.get(i).getH_uom_qty());
                list1.setH_uom_id(required_parts_list.get(i).getH_uom_id());
                list1.setH_uom_name("");
                list1.setReq_id(reqId);
                list1.setCld_clr_id(String.valueOf(pkeyNew));
                list1.setRemarks(required_parts_list.get(i).getRemarks());
                list1.setTransactionId(transaction_id);
                list1.setCusId(customerId);
                list1.setJobId(jobId);
                modelNew.add(list1);
            }

            NewRequiredPartsTableAdapter.insertAllSalesDetails(modelNew);

            //ArrayList<CaptureImageAssetTrackingArrayList> modelImg = new ArrayList<>();
            service_img_list = ServiceJobImageTableAdapter.getListOfImage(customerId, transaction_id, reqId);
            for (int j = 0; j < service_img_list.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkeyNew));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(reqId);
                modelimg.setCusID(customerId);
                modelimg.setImages(service_img_list.get(j).getImage());
                modelimg.setJobId(jobId);
                ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
            }
            ServiceJobImageTableAdapter.deleteRecord();
            if(isPage.equals("takeAction")){
                ServiceJobHeaderTableAdapter.updateStatus(reqId, "Action Taken");
            }
            else {
                ServiceJobHeaderTableAdapter.updateStatus(reqId, "Resolved");
            }


            if (logFile != null) {
                logFile.generateHeadLineLog("Invoice data");

                logFile.generateKeyValueLog("CustomerID", customerId);
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId" + "   " + "CaseQty";
                logFile.generateValueLog(head);
                for (int i = 0; i < required_parts_list.size(); i++) {
                    if ((!(required_parts_list.get(i).getH_uom_qty().equals("0")))) {
                        String value = " " + required_parts_list.get(i).getCld_itm_id() +
                                required_parts_list.get(i).getH_uom_qty();
                        logFile.generateValueLog(value);
                    }
                }
            }
//            if(isPage.equals("takeAction")){
//                Intent intent = new Intent("take_action");
//                intent.putExtra("message", "Finish Activity B");
//                sendBroadcast(intent);
//            }
//            if (languageManager.getLang().equals("en")) {
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("")
//                        .setDescription(getResources().getString(R.string.Do_you_want_to_share_print))
//                        .setPositiveButtonText(getResources().getString(R.string.yes))
//                        .setNegativeButtonText(getResources().getString(R.string.no))
//                        .setTag("share")
//                        .setListener(this)
//                        .isCancelable(false)
//                        .show();
//            } else {
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("")
//                        .setDescription(getResources().getString(R.string.Do_you_want_to_share_print))
//                        .setPositiveButtonText(getResources().getString(R.string.no))
//                        .setNegativeButtonText(getResources().getString(R.string.yes))
//                        .setTag("shareA")
//                        .setListener(this)
//                        .isCancelable(false)
//                        .show();
//            }
            Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("EXIT", true);
            intent.putExtra("customer_id", customerId);
            intent.putExtra("transaction_id", transaction_id);
            startActivity(intent);
            finish();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void SaveDataWithoutConfirmfromCashscreen(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype) {
        SaveDataWithoutConfirm("", amount, null, null, "", "", "");
    }
    public void SaveDataWithoutConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String key, String pass, String overridetype) {

        try {
            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customerId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            // chmodel.setRemarks(Comment);
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            chmodel.setSignature(null);
//        if (imgReceipt == null) {
//            chmodel.setImgCashReceipt(null);
//        } else {
//
//            ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
//            imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
//            byte[] byteArrayReceipt = streamReceipt.toByteArray();
//            imgReceipt = null;
//            String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
//            chmodel.setImgCashReceipt(encodedReceipt);
//        }

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            Double invamt1 = 0.0;
            String salnumber = "";
            item_header_list = SalesTransactionHeaderServiceJobTableAdapter.getAllSalesHeaderData(transaction_id,customerId);
            for (int i = 0; i < item_header_list.size(); i++) {

                chmodel.setSaleNumber(item_header_list.get(i).getSaleNumber());
                salnumber = item_header_list.get(i).getSaleNumber();
                chmodel.setTotalSalesAmt(item_header_list.get(i).getTotalSalesAmt());
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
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
                // chmodel.setTotalPaidAmt(Double.parseDouble(amount));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt();
                Double BrVatTotal = item_header_list.get(i).getTotalBadReturnVatAmt();

                Double SubTotal = subSalesTotalWithDisc + subGrTotal + subBrTotal;
                Double vat = SalesVatTotal + GrVatTotal + BrVatTotal;
                chmodel.setTotalInvoiceAmt(item_header_list.get(i).getTotalInvoiceAmt());
                invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                chmodel.setVat(vat);
                chmodel.setSubTotal(SubTotal);
                chmodel.setOrd_ID(item_header_list.get(i).getOrd_ID());
                OrderID = Integer.parseInt(item_header_list.get(i).getOrd_ID());

                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setAltinvnumber(item_header_list.get(i).getAltinvnumber());
                chmodel.setInvoice_discount(String.valueOf(discount));
                chmodel.setApprovalHeadId(item_header_list.get(i).getApprovalHeadId());

            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
            if (cusData.getFGSeperate().equals("Y")) {
                chmodel.setFgseperate("Y");
            } else {
                chmodel.setFgseperate("N");
            }

            pKey = InvoiceHeaderServiceJobTableAdapter.insertInvoiceHeader(chmodel);
            RouteTableAdapter.UpdateInvSequence();

            if (pKey > 0) {
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                long headerkey = SalesTransactionHeaderServiceJobTableAdapter.GetSalesHeaderID(transaction_id);

                for (int i = 0; i < sales_details.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                    list.setCasePrice(sales_details.get(i).getCasePrice());
                    list.setTransactionType(sales_details.get(i).getTransactionType());
                    list.setPiecePrice(sales_details.get(i).getL_uom_price());
                    list.setCaseQty(sales_details.get(i).getH_uom_qty());
                    list.setPieceQty(sales_details.get(i).getL_uom_qty());
                    list.setSelectedHigherUom(sales_details.get(i).getH_uom_id());
                    list.setSelectedLowerUom(sales_details.get(i).getL_uom_id());
                    list.setHigherUpc(sales_details.get(i).getH_uom_upc());
                    list.setLowerUpc(sales_details.get(i).getL_uom_upc());
                    list.setElgretcaseQty(sales_details.get(i).getElgretcaseQty());
                    list.setElgretpieceQty(sales_details.get(i).getElgretpieceQty());
                    list.setLineTotal(sales_details.get(i).getLineTotal());
                    list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                    list.setVatPercent(sales_details.get(i).getVatPercent());
                    list.setIsVatEnabled(sales_details.get(i).getIsVatEnabled());

                    //list.setUpc(item_list.get(i).getUpc());
                    list.setSal_id(sales_details.get(i).getSal_id());
                    list.setSpa_prm_id(sales_details.get(i).getSpa_prm_id());
                    list.setRsn_id(sales_details.get(i).getRsn_id());
                    list.setRet_Invoice_No(sales_details.get(i).getRet_Invoice_No());
                    list.setDiscount(sales_details.get(i).getDiscount());
                    list.setRetType(sales_details.get(i).getRetType());
//                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
//                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
//                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
//                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
//                list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customer_id, payment_type));
//                list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customer_id, payment_type));
                    //TotDiscount = TotDiscount + Double.parseDouble(item_list.get(i).getDiscount());
                    model.add(list);
                }
                InvoiceDetailServiceJobTableAdapter.insertAllSalesDetails(model);
            }
            ArrayList<ServiceChargeArrayList> model1 = new ArrayList<>();
            if(service_charge_details.size()>0) {
                for (int i = 0; i < service_charge_details.size(); i++) {
                    ServiceChargeArrayList list = new ServiceChargeArrayList();
                    list.setpKey(String.valueOf(pKey));
                    list.setPrice(service_charge_details.get(i).getPrice());
                    list.setServiceId(service_charge_details.get(i).getServiceId());
                    list.setServiceName(service_charge_details.get(i).getServiceName());
                    list.setReqId(jobId);
                    model1.add(list);
                }
                InvoiceServiceChargeTableAdapter.insertAllServiceData(model1);
            }

        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

        finish();

    }
}