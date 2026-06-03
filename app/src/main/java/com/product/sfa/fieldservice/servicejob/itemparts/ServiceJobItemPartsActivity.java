package com.product.sfa.fieldservice.servicejob.itemparts;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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
import android.text.Editable;
import android.text.TextWatcher;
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

import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.fieldservice.servicejob.requiredparts.RequiredPartsActivity;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeAddActivity;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeTempTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.ApprovalStatusTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.PartialDeliveryApprovalDetailTableAdapter;
import com.product.sfa.login.LoginSharedPref;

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

import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrandDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetServiceApprovalDetailStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceApprovalDetailStatusTag;
import static com.product.sfa.utils.volley.Constants.InsServiceForApprovalTag;

public class ServiceJobItemPartsActivity extends AppCompact implements SalesListener,ApprovalListener,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener{
    View ablCustomerSelection;
    CardView cvSpinnerCat,cvSpinnerSubCat,cvSearch;
    TextView tvCategory,tvNoData,tvDiscountReqTxt,tvBrand,tvItem,tvUom,tvTitle,tvQty,tvChargeable,tvTotalItem,tvTotalVal,tvDisc,
            tvSubtotal,tvSubtotalVal,tvVat,tvVatVal,tvGrandTotal,tvGrandTotalVal,tvFirstTotal,tvDiscount;
    Button btnConfirm,btnPendingApproval,btnOverride;
    RecyclerView rvItemInvoice;
    RelativeLayout rlBack;
    String customerId,transaction_id,reqId,isPage="",jobId;
    ImageView ivClear,ivMenu;
    EditText etSearch,etDiscVal;
    public ProgressBar progressBar;
    CustomerDataModel cusData;
    String pKey = "0";
    private LogFile logFile;
    private FusedLocationProviderClient client;

    LanguageManager languageManager;
    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack","Divella Farfelle Pasta 500g offer Pack2","Divella Farfelle Pasta 500g offer Pack3","Divella Farfelle Pasta 500g offer Pack3"};
    String[] itemCode = {"IC35826","IC35827","IC35828","IC35829"};
    String stvSubTotal, stvVat, stvTotalAmount,stvInitialTotal;
    private Spinner categorySpinner, subCatSpinner;
    ArrayList<SpinnerDataModel> categoryList, subCatList;
    SpinnerAdapter categoryAdapter,subCatAdapter;

    Double initialtotal=0.00;
    String total;
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<ServiceChargeArrayList> service_list = new ArrayList<>();
    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ServiceJobItemPartAdapter serviceJobItemPartAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            SalesTransactionDetailTableAdapter.init(this);
            ServiceChargeTempTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            SalesTransactionHeaderServiceJobTableAdapter.init(this);
            SalesTransactionDetailServiceJobTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            BrandTableAdapter.init(this);
            LocationTableAdapter.init(this);
            ServiceChargeTempTableAdapter.init(this);
            ApprovalStatusServiceJobTableAdapter.init(this);

            setContentView(R.layout.activity_service_job_item_parts);
            cast();
            getIntentValues();
            initValuesToViews();

            setCategorySpinner();
            setsubCatSpinner();
            initItemsRecyclerView();
//            if (isPage.equals("Approval")) {
//                getApprovalStatusData();
//            }
            getCustomerData();

            listners();
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getCustomerData() {
        try {
            pKey = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJob(transaction_id,customerId);
            if (Integer.parseInt(pKey) > 0) {
                tvDiscount.setText(SalesTransactionHeaderServiceJobTableAdapter.getDiscountAmt(transaction_id,customerId));
                getEditSalesJobItemData(1, "normal", "", "", "");
            } else {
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
            tvTitle.setText(getResources().getString(R.string.consumed_parts));
            if (isPage.equals("Approval")) {
                btnPendingApproval.setVisibility(View.INVISIBLE);
                btnConfirm.setVisibility(View.VISIBLE);
                etDiscVal.setEnabled(false);

            }
            else {
                btnPendingApproval.setVisibility(View.INVISIBLE);
                btnConfirm.setVisibility(View.VISIBLE);
                etDiscVal.setEnabled(true);
            }
            if(isPage.equals("Rejected") || isPage.equals("Approval")){
                ivMenu.setVisibility(View.VISIBLE);
            }
            else {
                ivMenu.setVisibility(View.GONE);
            }
            String isInvoiceEnabled =CustomerTableAdapter.getInvoiceApprovalStatus(customerId);
            if(isInvoiceEnabled.equals("Y")){
                tvDiscountReqTxt.setText(getResources().getString(R.string.discount_approval_required));
            }
            else {
                tvDiscountReqTxt.setText(getResources().getString(R.string.discount_approval_not_required));
            }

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
            jobId = getIntent().getStringExtra("job_id");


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
        jobId = savedInstanceState.getString("job_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customerId);
        outState.putString("req_id", reqId);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage",isPage);
        outState.putString("job_id",jobId);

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
                model.setIsChargable(item_list.get(i).getIsChargable());

                model.setSortOrder(Integer.parseInt("0"));
                model.setH_uom_id(item_list.get(i).getH_uom_id());
                model.setHuomname(ItemsUOMTableAdapter.getUomNameFromID(item_list.get(i).getH_uom_id()));
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setDiscAmt("0.00");
                model.setDiscPrice(item_list.get(i).getCasePrice());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setPrd_image(item_list.get(i).getPrd_Image());
                model.setApprovalRemark("");
                model.setApprovalStatus("");
                //model.setIsChargable("N");

                model.setIndex(i);
                sales_details.add(model);
            }

            priceCalculation();

            serviceJobItemPartAdapter.updateList(sales_details);
            if(sales_details.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else {
                tvNoData.setVisibility(View.VISIBLE);
            }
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
            list = SalesTransactionDetailServiceJobTableAdapter.getNewOrderRequestData(String.valueOf(transaction_id), customerId, count, "");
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
                    model.setDiscAmtAlias(list.get(i).getDiscAmt());
                    model.setDiscPrice(list.get(i).getDiscPrice());
                    model.setLowerUpc(list.get(i).getH_uom_upc());
                    model.setHigherUpc(list.get(i).getL_uom_upc());
                    model.setIsChargable(list.get(i).getIsChargable());
                    model.setBrandId(list.get(i).getBrandId());
                    model.setApprovalRemark(ApprovalStatusServiceJobTableAdapter.getRemark(reqId, list.get(i).getCld_itm_id()));
                    model.setApprovalStatus(ApprovalStatusServiceJobTableAdapter.getApprovalStatus(reqId, list.get(i).getCld_itm_id()));
                    model.setIndex(i);
                    sales_details.add(model);
                }

            }

            // SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            serviceJobItemPartAdapter.notifyDataSetChanged();
            if(sales_details.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else {
                tvNoData.setVisibility(View.VISIBLE);
            }
            priceCalculation();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void priceCalculation() {
        try {
            double initialTotal = 0.00,finalLineTotal = 0.00,discountTotal=0.00;
            double subTotal = 0.00;
            double vatPercent = 0.00;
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
                    vatPercent =vatPercent+ 0.00;
                    if(tvDiscount.getText().length()>0){
                        if(Double.parseDouble(tvDiscount.getText().toString()) > initialTotal){
                            tvDiscount.setText("0.00");
                        }
                    }
                }
            }
            Log.d("subtotal", String.valueOf(initialTotal));
            discountTotal =finalLineTotal-initialTotal;
            total = String.valueOf(initialTotal);
            tvTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", initialTotal) + " ");
            stvInitialTotal = (String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", initialTotal) + " ");
            tvFirstTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", finalLineTotal) + " ");
            tvDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discountTotal) + " ");
            initialtotal=initialTotal;
           // if (tvDiscount.getText().toString().equals("") || tvDiscount.getText().toString().equals("0.00")) {
                subTotal = initialTotal;
//            } else {
//                if (Double.parseDouble(tvDiscount.getText().toString()) > 0) {
//                    subTotal = initialTotal - Double.parseDouble(tvDiscount.getText().toString());
//                }
//            }


            tvSubtotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvGrandTotalVal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvTotalAmount = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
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
        setCustomerLayoutManager();
        serviceJobItemPartAdapter = new ServiceJobItemPartAdapter( this, sales_details,isPage);
        rvItemInvoice.setAdapter(serviceJobItemPartAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItemInvoice.setLayoutManager(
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
            tvDisc = findViewById(R.id.tv_discount_invoice_details_history);
            etDiscVal = findViewById(R.id.et_discount_val_invoice_details_history);
            tvSubtotal = findViewById(R.id.tv_subtotal_details_history);
            tvSubtotalVal = findViewById(R.id.tv_sub_total_val_invoice_details_history);
            tvVat = findViewById(R.id.tv_vat_details_history);
            tvVatVal = findViewById(R.id.tv_vat_val_invoice_details_history);
            tvGrandTotal = findViewById(R.id.tv_grand_total_invoice_detail_history);
            tvGrandTotalVal = findViewById(R.id.tv_grand_total_val_invoice_detail_history);
            btnOverride = findViewById(R.id.btn_override);
            btnPendingApproval = findViewById(R.id.btn_send_for_approval);
            btnConfirm = findViewById(R.id.btn_confirm_loadin);
            etSearch = findViewById(R.id.et_search);
            ivMenu = findViewById(R.id.iv_menu);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            tvDiscountReqTxt = findViewById(R.id.tv_approval_text_service_job);
            tvNoData = findViewById(R.id.tv_nodata_service_job);
            tvFirstTotal = findViewById(R.id.tv_total_amt_val_invoice_details_history);
            tvDiscount = findViewById(R.id.tv_discount_amt_val_invoice_details_history);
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
    //    private void setSpinnerCat() {
//        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash),getResources().getString(R.string.cheque)};
//        spinnerCatList.clear();
//        for (int i = 0; i < 3; i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            model.setName(sections[i]);
//            model.setId(String.valueOf(i));
//            spinnerCatList.add(model);
//        }
//        SpinnerCatAdapter = new SpinnerAdapter(ServiceJobItemPartsActivity.this, spinnerCatList);
//        spinnerCat.setAdapter(SpinnerCatAdapter);
//    }
//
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

            categoryAdapter = new SpinnerAdapter(ServiceJobItemPartsActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.No_customerID_has_been_send_via_intent), "", "", "");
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

            subCatAdapter = new SpinnerAdapter(ServiceJobItemPartsActivity.this, subCatList);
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
                        serviceJobItemPartAdapter.updateList(sales_details);
                    }
                }

            });
//            etDiscVal.addTextChangedListener(new TextWatcher() {
//                @Override
//                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//
//                }
//
//                @Override
//                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//                }
//
//                @Override
//                public void afterTextChanged(Editable editable) {
//                    String isInvoiceEnabled =CustomerTableAdapter.getInvoiceApprovalStatus(customerId);
////                if(isInvoiceEnabled.equals("Y")) {
////                    btnPendingApproval.setVisibility(View.VISIBLE);
////                    btnConfirm.setVisibility(View.INVISIBLE);
////                }
////                else {
////                    btnConfirm.setVisibility(View.VISIBLE);
////                    btnPendingApproval.setVisibility(View.INVISIBLE);
////                }
//                    if(etDiscVal.getText().length()>0) {
//                        if (Double.parseDouble(etDiscVal.getText().toString()) <= Double.parseDouble(tvTotalVal.getText().toString())) {
//                            etDiscVal.setSelection(etDiscVal.getText().length());
//
//                        }
//                        else {
//                            etDiscVal.setText("0.00");
//
//                        }
//                        if(Double.parseDouble(etDiscVal.getText().toString())>0) {
//                            if (isPage.equals("normal")) {
//                                if(isInvoiceEnabled.equals("Y")) {
//                                    btnConfirm.setVisibility(View.INVISIBLE);
//                                    btnPendingApproval.setVisibility(View.VISIBLE);
//                                }
//                                else {
//                                    for(int i =0;i<sales_details.size();i++){
//                                        if(Double.parseDouble(sales_details.get(i).getDiscAmt())>0){
//                                                if(isInvoiceEnabled.equals("Y")) {
//                                                    btnConfirm.setVisibility(View.INVISIBLE);
//                                                    btnPendingApproval.setVisibility(View.VISIBLE);
//                                                }
//                                                else {
//                                                    btnConfirm.setVisibility(View.VISIBLE);
//                                                    btnPendingApproval.setVisibility(View.INVISIBLE);
//                                                }
//                                        }
//                                        else {
//                                            btnConfirm.setVisibility(View.VISIBLE);
//                                            btnPendingApproval.setVisibility(View.INVISIBLE);
//                                        }
//                                    }
////                                    btnConfirm.setVisibility(View.VISIBLE);
////                                    btnPendingApproval.setVisibility(View.INVISIBLE);
//                                }
//                            }
//                        }
//                        else {
//                            if (isPage.equals("normal")) {
//                                for(int i =0;i<sales_details.size();i++){
//                                    if(Double.parseDouble(sales_details.get(i).getDiscAmt())>0){
//                                            if(isInvoiceEnabled.equals("Y")) {
//                                                btnConfirm.setVisibility(View.INVISIBLE);
//                                                btnPendingApproval.setVisibility(View.VISIBLE);
//                                            }
//                                            else {
//                                                btnConfirm.setVisibility(View.VISIBLE);
//                                                btnPendingApproval.setVisibility(View.INVISIBLE);
//                                            }
//                                    }
//                                    else {
//                                        btnConfirm.setVisibility(View.VISIBLE);
//                                        btnPendingApproval.setVisibility(View.INVISIBLE);
//                                    }
//                                }
////                                btnConfirm.setVisibility(View.VISIBLE);
////                                btnPendingApproval.setVisibility(View.INVISIBLE);
//                            }
//                        }
//                    }
//                    else {
//                        if (isPage.equals("normal")) {
//                            for(int i =0;i<sales_details.size();i++){
//                                if(Double.parseDouble(sales_details.get(i).getDiscAmt())>0){
//                                        if(isInvoiceEnabled.equals("Y")) {
//                                            btnConfirm.setVisibility(View.INVISIBLE);
//                                            btnPendingApproval.setVisibility(View.VISIBLE);
//                                        }
//                                        else {
//                                            btnConfirm.setVisibility(View.VISIBLE);
//                                            btnPendingApproval.setVisibility(View.INVISIBLE);
//                                        }
//                                }
//                                else {
//                                    btnConfirm.setVisibility(View.VISIBLE);
//                                    btnPendingApproval.setVisibility(View.INVISIBLE);
//                                }
//                            }
////                            btnConfirm.setVisibility(View.VISIBLE);
////                            btnPendingApproval.setVisibility(View.INVISIBLE);
//                        }
//                    }
//
////                    else {
////                        etDiscVal.setText("0.00");
////                    }
//                    priceCalculation();
//                }
//
//            });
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
        btnPendingApproval.setOnClickListener(v -> {

            if(isDataChange()) {
                if(isRejectedItem()) {
                    if (isDiscAmtChange()) {

                        //sendForApproval("AP");
                        Intent intent = new Intent(ServiceJobItemPartsActivity.this, ServiceChargeAddActivity.class);
                        intent.putExtra("req_id", reqId);
                        intent.putExtra("customer_id", customerId);
                        intent.putExtra("status","AP");
                        intent.putExtra("approvalStatus",isPage);
                        intent.putExtra("fromPage","detail");
                        intent.putExtra("job_id",jobId);

                        ((ServiceJobItemPartsActivity) this).startActivityForResult(intent, 1);
                    } else {
                        showAlertDialog("", getResources().getString(R.string.service_job_rejected_text), "", getResources().getString(R.string.ok), "","");
                    }
                }
                else {
                    //sendForApproval("AP");
                    Intent intent = new Intent(ServiceJobItemPartsActivity.this, ServiceChargeAddActivity.class);
                    intent.putExtra("req_id", reqId);
                    intent.putExtra("customer_id", customerId);
                    intent.putExtra("status","AP");
                    intent.putExtra("approvalStatus",isPage);
                    intent.putExtra("fromPage","detail");
                    intent.putExtra("job_id",jobId);

                    ((ServiceJobItemPartsActivity) this).startActivityForResult(intent, 1);
                }
//                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "approval","");

            }
            else {
                showAlertDialog("", getResources().getString(R.string.You_have_not_added_a_single_quantity), "", getResources().getString(R.string.ok), "approval","");
            }
            // saveData();
        });
        btnConfirm.setOnClickListener(v -> {
            //showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.no), getResources().getString(R.string.yes), "approval","");
            saveData("N");

        });
    }
    public Boolean isDataChange() {
        int changeFlag = 0;
        for (int i = 0; i < sales_details.size(); i++) {
            if(Double.parseDouble(sales_details.get(i).getCaseQty()) >0){
                if(!(isPage.equals("Rejected"))) {
                    if (Double.parseDouble(sales_details.get(i).getDiscAmt()) > 0) {
                        changeFlag = 1;
                        break;
                    } else {
                        changeFlag = 0;
                    }
                }
                else {
                    changeFlag = 1;
                    break;
                }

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

    public Boolean isDiscAmtChange() {
        int changeFlag = 0;
        for (int i = 0; i < sales_details.size(); i++) {
            if((String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            Double.parseDouble(sales_details.get(i).getDiscAmt()))).
                            equals(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(sales_details.get(i).getDiscAmtAlias())))){
                changeFlag = 0;
            }
            else {
                changeFlag = 1;
                ApprovalStatusServiceJobTableAdapter.deleteServiceChargeRejectData(sales_details.get(i).getItmId());
                break;
            }
        }
        if(changeFlag == 1){
            return true;
        }
        else {
            return false;
        }
    }
    public Boolean isRejectedItem() {
        int changeFlag = 0;
        for (int i = 0; i < sales_details.size(); i++) {
            if(sales_details.get(i).getApprovalStatus().equals("R")){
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



    private void sendForApproval(String approvalStatus) {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy hh:mm a", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.InsServiceForApprovalPHP)
                        .setKeys(Constants.InsServiceForApprovalKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),
                                LoginSharedPref.getRouteId(), reqId, getApprovalDetailJson(approvalStatus), date,customerId,jobId,total,
                                tvDiscount.getText().toString().trim(), stvSubTotal,stvVat,stvTotalAmount,
                                LoginSharedPref.getRotCompanyCode(),getServiceChargeJson()})
                        .setTag(InsServiceForApprovalTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    private String getApprovalDetailJson(String approveStatus) {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < sales_details.size(); i++) {
            if(approveStatus.equals("AP")) {
                if (isPage.equals("Approval")) {
                    if(isRejectedItem()){
                        if(sales_details.get(i).getApprovalStatus().equals("R")) {
                            if (Double.parseDouble(sales_details.get(i).getCaseQty()) > 0) {
                                obj = new JSONObject();
                                try {
                                    String lineTotal = "";
                                    if (sales_details.get(i).getLineTotal() == null) {
                                        lineTotal = "";
                                    } else {
                                        lineTotal = sales_details.get(i).getLineTotal();
                                    }
                                    obj.put("prdID", sales_details.get(i).getCld_itm_id());
                                    obj.put("UOM", sales_details.get(i).getH_uom_id());
                                    obj.put("Qty", sales_details.get(i).getCaseQty());
                                    obj.put("Price", sales_details.get(i).getCasePrice());
                                    obj.put("Discount", sales_details.get(i).getDiscAmt());
                                    obj.put("LineTotal", lineTotal);
                                } catch (JSONException e) {
                                    e.printStackTrace();
                                }
                                jsonArray1.put(obj);
                            }
                        }
                    }
                }
                else {
                    if (Double.parseDouble(sales_details.get(i).getCaseQty()) > 0) {
                        obj = new JSONObject();
                        try {
                            String lineTotal = "";
                            if (sales_details.get(i).getLineTotal() == null) {
                                lineTotal = "";
                            } else {
                                lineTotal = sales_details.get(i).getLineTotal();
                            }
                            obj.put("prdID", sales_details.get(i).getCld_itm_id());
                            obj.put("UOM", sales_details.get(i).getH_uom_id());
                            obj.put("Qty", sales_details.get(i).getCaseQty());
                            obj.put("Price", sales_details.get(i).getCasePrice());
                            obj.put("Discount", sales_details.get(i).getDiscAmt());
                            obj.put("LineTotal", lineTotal);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        jsonArray1.put(obj);
                    }
                }

            }
        }

        return String.valueOf(jsonArray1);

    }
    private String getServiceChargeJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        service_list = ServiceChargeTempTableAdapter.getAllServiceData();
        for (int i = 0; i < service_list.size(); i++) {
            if(isPage.equals("Approval")) {
                if (service_list.get(i).getApprovalStatus().equals("R")) {

                    obj = new JSONObject();
                    try {
                        if(isPage.equals("Approval")){
                            if(service_list.get(i).getApprovalStatus().equals("R")){
                                obj.put("fscID", service_list.get(i).getServiceId());
                                obj.put("ServiceCharge", service_list.get(i).getPrice());
                            }
                        }
                        else {
                            obj.put("fscID", service_list.get(i).getServiceId());
                            obj.put("ServiceCharge", service_list.get(i).getPrice());
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray1.put(obj);
                }
            }
            else {

                obj = new JSONObject();
                try {
                    if (isPage.equals("Approval")) {
                        if (service_list.get(i).getApprovalStatus().equals("R")) {
                            obj.put("fscID", service_list.get(i).getServiceId());
                            obj.put("ServiceCharge", service_list.get(i).getPrice());
                        }
                    } else {
                        obj.put("fscID", service_list.get(i).getServiceId());
                        obj.put("ServiceCharge", service_list.get(i).getPrice());
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray1.put(obj);
            }
        }
        return String.valueOf(jsonArray1);

    }

    private void saveData(String isApproval) {
        try {
            cusData = CustomerTableAdapter.getSingleCustomerType(customerId);

            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            long pKey1 = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transaction_id);
            chmodel.setCusId(customerId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setOrd_ID("0");
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            chmodel.setPayment_type("");
            chmodel.setIsApproval(isApproval);
            chmodel.setSubTotal(Double.parseDouble(stvSubTotal.trim()));
            chmodel.setVat(Double.parseDouble(stvVat.trim()));
            chmodel.setSubTotalWithoutDisc(initialtotal);
            if (tvDiscount.getText().toString().equals("")) {
                chmodel.setInvoice_discount("0.00");
            } else {
                chmodel.setInvoice_discount(tvDiscount.getText().toString());
            }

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
                SalesTransactionDetailServiceJobTableAdapter.deleteCollectionForSL(Integer.parseInt(pKey));
            }
            pKey1 = SalesTransactionHeaderServiceJobTableAdapter.insertNewSalesHeader(chmodel);


            String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customerId)
                    + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;

            long headerkey = 0;
            headerkey = SalesTransactionHeaderServiceJobTableAdapter.GetSalesHeaderID(transaction_id);
            SalesTransactionHeaderServiceJobTableAdapter.updateSalesAmount(headerkey, Double.parseDouble(stvTotalAmount.trim()));

            SalesTransactionHeaderServiceJobTableAdapter.updateSalesVatAmount(headerkey, vat);
            if (headerkey > 0) {
                //sales_details = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();//customer_id, payment_type);
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
                for (int i = 0; i < sales_details.size(); i++) {
                    if (!(sales_details.get(i).getCaseQty().equals("0"))) {
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(headerkey));
                        list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                        list.setTransactionType(sales_details.get(i).getTrans_type());//SL for sales
                        list.setH_uom_price(sales_details.get(i).getCasePrice());
                        list.setL_uom_price("0");
                        list.setH_uom_qty(sales_details.get(i).getCaseQty());
                        list.setL_uom_qty("0");
                        list.setH_uom_id(sales_details.get(i).getH_uom_id());
                        list.setL_uom_id("0");
                        list.setH_uom_upc(sales_details.get(i).getHigherUpc());
                        list.setL_uom_upc("0");
                        list.setElgretcaseQty("0");
                        list.setElgretpieceQty("0");
                        list.setLineTotal(sales_details.get(i).getLineTotal());
                        list.setIsChargable(sales_details.get(i).getIsChargable());
                        list.setDiscAmt(sales_details.get(i).getDiscAmt());
                        list.setDiscPrice(sales_details.get(i).getDiscPrice());
                        list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                        String enabled = CustomerTableAdapter.getVatEnabled(customerId);
                        if (enabled.equals("Y")) {
                            list.setVatPercent(sales_details.get(i).getVatPercent());
                        } else {
                            list.setVatPercent("0.00");
                        }
                        list.setUpc(sales_details.get(i).getUpc());
                        model.add(list);
                    }
                }

                SalesTransactionDetailServiceJobTableAdapter.insertAllSalesDetails(model);
                if (logFile != null) {
                    logFile.generateHeadLineLog("Invoice data");

                    logFile.generateKeyValueLog("CustomerID", customerId);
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
                    for (int i = 0; i < sales_details.size(); i++) {
                        if ((!(sales_details.get(i).getCaseQty().equals("0")))) {
                            String value = " " + sales_details.get(i).getCld_itm_id() + "    " +
                                    sales_details.get(i).getH_uom_price() + "    " + "0" + "    " +
                                    sales_details.get(i).getCaseQty() + "    " + "0";
                            logFile.generateValueLog(value);
                        }
                    }
                }

//
                if (isApproval.equals("Y")) {
                    ApprovalPendingMsgFragment newDialogFragment = new ApprovalPendingMsgFragment();
                    FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                    newDialogFragment.show(transaction, "New_Dialog_Fragment");
                } else {
//                    finish();
//                    Intent intent = new Intent(ServiceJobItemPartsActivity.this, ServiceChargeAddActivity.class);
//                    ((ServiceJobItemPartsActivity) this).startActivityForResult(intent, 1);
                    Intent intent = new Intent(ServiceJobItemPartsActivity.this, ServiceChargeAddActivity.class);
                    intent.putExtra("req_id", reqId);
                    intent.putExtra("customer_id", customerId);
                    intent.putExtra("status","N");
                    intent.putExtra("approvalStatus",isPage);
                    intent.putExtra("fromPage","detail");
                    intent.putExtra("job_id",jobId);

                    ((ServiceJobItemPartsActivity) this).startActivityForResult(intent, 1);
                }
            }

            progressBar.dismiss();
        }
        catch (Exception e) {
            progressBar.dismiss();
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void PlusPressed(int pos) {
        String isInvoiceEnabled =CustomerTableAdapter.getInvoiceApprovalStatus(customerId);
        for(int i =0;i<sales_details.size();i++){
            if(Double.parseDouble(sales_details.get(i).getDiscAmt())>0){
                if (isPage.equals("normal")) {
                    if(isInvoiceEnabled.equals("Y")) {
                        btnConfirm.setVisibility(View.INVISIBLE);
                        btnPendingApproval.setVisibility(View.VISIBLE);
                        break;
                    }
                    else {
                        btnConfirm.setVisibility(View.VISIBLE);
                        btnPendingApproval.setVisibility(View.INVISIBLE);
                    }
                }
                else if(isPage.equals("Approval")) {
                if (sales_details.get(i).getApprovalStatus().equals("R")) {
                        btnConfirm.setVisibility(View.INVISIBLE);
                        btnPendingApproval.setVisibility(View.VISIBLE);
                        break;
                    }
                else {
                    btnConfirm.setVisibility(View.VISIBLE);
                    btnPendingApproval.setVisibility(View.INVISIBLE);
                }
                }
//                else if(isPage.equals("Rejected")){
//                    btnConfirm.setVisibility(View.INVISIBLE);
//                    btnPendingApproval.setVisibility(View.VISIBLE);
//                    break;
//                }
            }
            else {
                btnConfirm.setVisibility(View.VISIBLE);
                btnPendingApproval.setVisibility(View.INVISIBLE);
            }
        }
//        if (isPage.equals("Approval")) {
//            btnPendingApproval.setVisibility(View.INVISIBLE);
//            btnConfirm.setVisibility(View.INVISIBLE);
//        }
//        else if(isPage.equals("Rejected")){
//            btnPendingApproval.setVisibility(View.VISIBLE);
//            btnConfirm.setVisibility(View.INVISIBLE);
//        }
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
        try {
            if (tag == InsServiceForApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    progressBar.dismiss();

                } else {
                    progressBar.dismiss();
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsServiceForApprovalJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            saveData("Y");

                        } else {
                            showAlertDialog(res[0][0], res[0][1],
                                    getResources().getString(R.string.ok), "", "deliveryApproval", "");
                        }

                    } else {

                    }
                }


            }
            else if (tag == GetServiceApprovalDetailStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                 //  getCustomerData();
                    //getApprovalDetailsData();
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceApprovalDetailStatusJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                        for (int i = 0; i < res.length; i++) {
                            ApprovalStatusList model = new ApprovalStatusList();
                            model.setReqId(reqId);
                            model.setItemId(res[i][2]);
                            model.setStatus(res[i][3]);
                            model.setRemark(res[i][4]);
                            model.setJobId(jobId);
                            approvalList.add(model);
                        }
                        ApprovalStatusServiceJobTableAdapter.insertAllApprovalData(approvalList);
                        progressBar.dismiss();


                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.DeliveryApprovalStatusTag);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }


                }
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
            e.printStackTrace();
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.InsServiceForApprovalPHP);
                logFile.generateKeyValueLog("response", response);
                logFile.generateKeyValueLog("exception", e.toString());
            }
        }
    }

    private void getApprovalDetailsData() {
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.InsServiceForApprovalTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "insApproval","");
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsServiceForApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }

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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if(resultCode == RESULT_OK) {
                String status = data.getStringExtra("status");
                if(status.contains("AP") || status.equals("Rejected")){
                    String isInvoiceEnabled =CustomerTableAdapter.getInvoiceApprovalStatus(customerId);
                    if(isInvoiceEnabled.equals("Y")){
                        sendForApproval(status);
                    }
                    else {
                        finish();
                    }

                }
                else {
                    finish();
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
        builder.setMessage(getResources().getString(R.string.we_need_the)+" " + permissionName.toUpperCase() +" "+ getResources().getString(R.string.permission_please_permit_the_permission_through)
                + " "+getResources().getString(R.string.permissionInstructions));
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(ServiceJobItemPartsActivity.this)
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
                                    ServiceJobItemPartsActivity.this, 1000);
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
    private void getApprovalStatusData() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetServiceApprovalDetailStatusPHP)
                        .setTag(GetServiceApprovalDetailStatusTag)
                        .setKeys(Constants.GetServiceApprovalDetailStatusKeys)
                        .setValues(new String[]{reqId,LoginSharedPref.getUsrId(),customerId,
                                StartEndDayProcessSharedPref.getUdpId(),jobId})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.GetServiceApprovalDetailStatusTag,"");
                //  getcustomerdata();

            }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
}