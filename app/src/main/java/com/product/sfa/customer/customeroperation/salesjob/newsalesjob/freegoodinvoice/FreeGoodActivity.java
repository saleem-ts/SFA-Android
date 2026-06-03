package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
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
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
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
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;

import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.FocDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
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

import org.checkerframework.checker.nullness.qual.NonNull;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

public class FreeGoodActivity extends AppCompact implements FreeGoodListener,
        CustomAlertDialogOld.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

private ArrayList<CustomerItemDataModel> item_list = new ArrayList<>();
    private ArrayList<RecentOrderHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> salesHeader= new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    Double saleAmt;
    int pKey;
    ImageView ivBack, ivSearch, ivClear,ivFilter,ivDot;
    Button btnProceed;
    RelativeLayout rlTitle,rlFilterCollection,rlBack;
    EditText etSearch;
    TextView tvActivityTitle,tvSubTotal,tvVat,tvTotalAmount,tvNoData;
    View albView;
    private FreeGoodAdapter freeGoodAdapter;
    public com.product.sfa.utils.ProgressBar progressBar;
    String customer_id, transaction_id, isPage,payment_type, collectionNumber = "", comments = "",headId,dlnId,delNo,headIdRecent;
    String clrID;
    Handler handler = new Handler();
    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    String uniqueID = "0";
    private ArrayList<FocDataModel> FocList = new ArrayList<>();
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerItemsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            StockTableAdapter.init(this);
            LocationTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RecentOrdersTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            FOCTempBatchTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_free_good);
            getIntentValues();
            cast();

            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listener();
            checkLocationPermission();
            client = LocationServices.getFusedLocationProviderClient(this);
            setLocationListener();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
                filteredData();
            }
        }, 1);
    }
    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("FreeGood");
        if (isDataChangeInAddNew()) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        }

    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);

    }

    private void getcustomerdata() {
        try {
            uniqueID = SalesTransactionHeaderTableAdapter.getSingleFOCId(transaction_id);
            if (Integer.parseInt(uniqueID) > 0) {
                getNewItems();
            } else {
                getCustomerItems();
            }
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
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlistFoc = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlistFoc = new ArrayList<>();
            int higheruomFoc = 1;
            int loweruomFoc = 1;
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            list = SalesTransactionDetailTableAdapter.getSalesDetails(uniqueID, "FC");
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name_arabic(list.get(i).getItm_name_arabic());
                    model.setItm_name(list.get(i).getItm_name_arabic());

                }
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setItm_code(list.get(i).getItm_code());
                model.setWeighingItem(list.get(i).getWeighingItem());
                item_list = RouteItemsTableAdapter.getAllItemDataForFocWithPayType(customer_id);
                if (list.get(i).getWeighingItem().equals("Y")) {
                    int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
                    double qty = Double.parseDouble(list.get(i).getStockqty());
                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQtySUM(list.get(i).getCld_itm_id(), "'SL','FG'"));
                    qty = qty - saleqty;
                    higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(list.get(i).getCld_itm_id(), qty);
                    String HigherUOMname = higheruomlist.get(0).getUomName();
                    higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
                    double higheruomqty = Double.parseDouble(higheruomlist.get(0).getReminder());

                    loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(list.get(i).getCld_itm_id(), qty - Double.parseDouble(higheruomlist.get(0).getUsedtotqty()));
                    String LowerUOMname = "0";
                    double hloweruomqty = 0;
                    if (loweruomlist.size() == 0) {
                        LowerUOMname = "0";
                        hloweruomqty = 0;
                    } else {
                        LowerUOMname = loweruomlist.get(0).getUomName();
                        loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
                        hloweruomqty = Double.parseDouble(loweruomlist.get(0).getUsedtotqty());
                    }
                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistributionDB(uomList, String.valueOf(qty));
                    double higherStockQty = Double.parseDouble(returnArrayH[1]);
                    String HigherStockUOMname = returnArrayH[3];
                    int HStkUOMid = Integer.parseInt(returnArrayH[0]);

                    model.setHigherStockQty(String.valueOf(higherStockQty));
                    model.setHStkUOMid(String.valueOf(HStkUOMid));
                    model.setHigherStockUOMname(HigherStockUOMname);
                    String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
                    double lowerStockQty = Double.parseDouble(returnArrayL[1]);
                    String LowerStockUOMname = returnArrayL[3];
                    int LStkUOMid = Integer.parseInt(returnArrayL[0]);
                    model.setLowerStockQty(String.valueOf(lowerStockQty));
                    model.setLStkUOMid(String.valueOf(LStkUOMid));
                    model.setLowerStockUOMname(LowerStockUOMname);
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    double focQty = Double.parseDouble(list.get(i).getFocqty());
                    higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(list.get(i).getCld_itm_id(), focQty);
                    String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
                    higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
                    double higheruomqtyFoc = Double.parseDouble(higheruomlistFoc.get(0).getReminder());
                    loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(list.get(i).getCld_itm_id(), focQty - Double.parseDouble(higheruomlistFoc.get(0).getUsedtotqty()));

                    String LowerUOMnameFoc = "0";
                    double hloweruomqtyFoc = 0;
                    if (loweruomlistFoc.size() == 0) {
                        LowerUOMnameFoc = "0";
                        hloweruomqtyFoc = 0;
                    } else {
                        LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
                        loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
                        hloweruomqtyFoc = Double.parseDouble(loweruomlistFoc.get(0).getUsedtotqty());
                    }

                    model.setEcaseqty(String.valueOf(higheruomqtyFoc));
                    model.setEpieceqty(String.valueOf(hloweruomqtyFoc));
                    model.setHuomnameFoc(HigherUOMnameFoc);
                    model.setLuomnameFoc(LowerUOMnameFoc);
                    model.setTotalpcsFoc(String.valueOf(focQty));
                    model.setUpc(String.valueOf(upc));
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setItmId(list.get(i).getCld_itm_id());
                    String enabled = list.get(i).getIsVatEnabled();
                    if (enabled.equals("")) {
                        model.setIsVatEnabled("Y");
                    } else {
                        model.setIsVatEnabled(enabled);
                    }
                    if (model.getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0");
                    }
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setUpc(String.valueOf(upc));
                    model.setCatID(list.get(i).getCatID());
                    model.setSubCatID(list.get(i).getSubCatID());
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());
                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                } else {
                    int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
                    int qty = Integer.parseInt(list.get(i).getStockqty());
                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQtySUM(list.get(i).getCld_itm_id(), "'SL','FG'"));
                    qty = qty - saleqty;
                    higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(list.get(i).getCld_itm_id(), qty);
                    String HigherUOMname = higheruomlist.get(0).getUomName();
                    higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
                    int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());

                    loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(list.get(i).getCld_itm_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
                    String LowerUOMname = "0";
                    int hloweruomqty = 0;
                    if (loweruomlist.size() == 0) {
                        LowerUOMname = "0";
                        hloweruomqty = 0;
                    } else {
                        LowerUOMname = loweruomlist.get(0).getUomName();
                        loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
                        hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());
                    }
                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setTotalpcs(String.valueOf(qty));

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                    int higherStockQty = Integer.parseInt(returnArrayH[1]);
                    String HigherStockUOMname = returnArrayH[3];
                    int HStkUOMid = Integer.parseInt(returnArrayH[0]);

                    model.setHigherStockQty(String.valueOf(higherStockQty));
                    model.setHStkUOMid(String.valueOf(HStkUOMid));
                    model.setHigherStockUOMname(HigherStockUOMname);
                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int lowerStockQty = Integer.parseInt(returnArrayL[1]);
                    String LowerStockUOMname = returnArrayL[3];
                    int LStkUOMid = Integer.parseInt(returnArrayL[0]);
                    model.setLowerStockQty(String.valueOf(lowerStockQty));
                    model.setLStkUOMid(String.valueOf(LStkUOMid));
                    model.setLowerStockUOMname(LowerStockUOMname);
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    int focQty = Integer.parseInt(list.get(i).getFocqty());
                    higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(list.get(i).getCld_itm_id(), focQty);
                    String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
                    higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
                    int higheruomqtyFoc = Integer.parseInt(higheruomlistFoc.get(0).getReminder());
                    loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(list.get(i).getCld_itm_id(), focQty - Integer.parseInt(higheruomlistFoc.get(0).getUsedtotqty()));

                    String LowerUOMnameFoc = "0";
                    int hloweruomqtyFoc = 0;
                    if (loweruomlistFoc.size() == 0) {
                        LowerUOMnameFoc = "0";
                        hloweruomqtyFoc = 0;
                    } else {
                        LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
                        loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
                        hloweruomqtyFoc = Integer.parseInt(loweruomlistFoc.get(0).getUsedtotqty());
                    }

                    model.setEcaseqty(String.valueOf(higheruomqtyFoc));
                    model.setEpieceqty(String.valueOf(hloweruomqtyFoc));
                    model.setHuomnameFoc(HigherUOMnameFoc);
                    model.setLuomnameFoc(LowerUOMnameFoc);
                    model.setTotalpcsFoc(String.valueOf(focQty));
                    model.setUpc(String.valueOf(upc));
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setItmId(list.get(i).getCld_itm_id());
                    String enabled = list.get(i).getIsVatEnabled();
                    if (enabled.equals("")) {
                        model.setIsVatEnabled("Y");
                    } else {
                        model.setIsVatEnabled(enabled);
                    }
                    if (model.getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0");
                    }
                    model.setSortOrder(Integer.parseInt("0"));
                    model.setUpc(String.valueOf(upc));
                    model.setCatID(list.get(i).getCatID());
                    model.setSubCatID(list.get(i).getSubCatID());
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                    model.setSelectedHigherUom(list.get(i).getH_uom_id());
                    model.setSelectedLowerUom(list.get(i).getL_uom_id());
                    model.setLowerUpc(list.get(i).getL_uom_upc());
                    model.setHigherUpc(list.get(i).getH_uom_upc());
                    model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                }
                sales_details.add(model);
            }

            item_list = RouteItemsTableAdapter.getAllItemDataForFocWithPayType(customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                if (!checkIdExits(item_list.get(i).getPrd_id())) {
                    if (item_list.get(i).getWeighingItem().equals("Y")) {
                        if (Double.parseDouble(item_list.get(i).getStockquantity()) > 0 && Double.parseDouble(item_list.get(i).getFocqty()) > 0) {
                            SalesDetailDataModel model = new SalesDetailDataModel();
                            //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getPrd_id()));
                            //String s=item_list.get(i).getItm_name();
                            if (languageManager.getLang().equals("en")) {
                                model.setItm_name(item_list.get(i).getItm_name());
                            } else {
                                model.setItm_name_arabic(item_list.get(i).getItm_name_arabic());
                                model.setItm_name(item_list.get(i).getItm_name_arabic());

                            }
                            model.setItm_code(item_list.get(i).getPrd_code());
                            model.setWeighingItem(item_list.get(i).getWeighingItem());
                            String enabled = item_list.get(i).getIsVat();
                            if (enabled.equals("")) {
                                model.setIsVatEnabled("Y");
                            } else {
                                model.setIsVatEnabled(enabled);
                            }
                            // model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,item_list.get(i).getPrd_id()));
                            model.setVatPercent(item_list.get(i).getVatPerc());
                            model.setCaseQty("0.0");
                            model.setPieceQty("0.0");
                            int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
                            double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                            higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
                            String HigherUOMname = higheruomlist.get(0).getUomName();
                            higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
                            double higheruomqty = Double.parseDouble(higheruomlist.get(0).getReminder());
                            loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
                            String LowerUOMname = "0";
                            double hloweruomqty = 0;
                            if (loweruomlist.size() == 0) {
                                LowerUOMname = "0";
                                hloweruomqty = 0;
                            } else {
                                LowerUOMname = loweruomlist.get(0).getUomName();
                                loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
                                hloweruomqty = Double.parseDouble(loweruomlist.get(0).getUsedtotqty());
                            }
//                    String LowerUOMname = loweruomlist.get(0).getUomName();
//                    loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//                    int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());
                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);
                            model.setTotalpcs(String.valueOf(qty));


                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                            String[] returnArrayH = getQtyDistributionDB(uomList, String.valueOf(qty));
                            double higherStockQty = Double.parseDouble(returnArrayH[1]);
                            String HigherStockUOMname = returnArrayH[3];
                            int HStkUOMid = Integer.parseInt(returnArrayH[0]);

                            model.setHigherStockQty(String.valueOf(higherStockQty));
                            model.setHStkUOMid(String.valueOf(HStkUOMid));
                            model.setHigherStockUOMname(HigherStockUOMname);


                            String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
                            double lowerStockQty = Double.parseDouble(returnArrayL[1]);
                            String LowerStockUOMname = returnArrayL[3];
                            int LStkUOMid = Integer.parseInt(returnArrayL[0]);

                            model.setLowerStockQty(String.valueOf(lowerStockQty));
                            model.setLStkUOMid(String.valueOf(LStkUOMid));
                            model.setLowerStockUOMname(LowerStockUOMname);


                            model.setCld_itm_id(item_list.get(i).getPrd_id());
                            model.setItmId(item_list.get(i).getPrd_id());
                            model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_id()));

                            double focQty = Double.parseDouble(item_list.get(i).getFocqty());
                            higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), focQty);
                            String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
                            higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
                            double higheruomqtyFoc = Double.parseDouble(higheruomlistFoc.get(0).getReminder());
                            loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), focQty - Double.parseDouble(higheruomlistFoc.get(0).getUsedtotqty()));
                            String LowerUOMnameFoc = "0";
                            double hloweruomqtyFoc = 0;
                            if (loweruomlistFoc.size() == 0) {
                                LowerUOMnameFoc = "0";
                                hloweruomqtyFoc = 0;
                            } else {
                                LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
                                loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
                                hloweruomqtyFoc = Double.parseDouble(loweruomlistFoc.get(0).getUsedtotqty());
                            }
//                    String LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
//                    loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
//                    int hloweruomqtyFoc = Integer.parseInt(loweruomlistFoc.get(0).getUsedtotqty());
                            model.setEcaseqty(String.valueOf(higheruomqtyFoc));
                            model.setEpieceqty(String.valueOf(hloweruomqtyFoc));
                            model.setHuomnameFoc(HigherUOMnameFoc);
                            model.setLuomnameFoc(LowerUOMnameFoc);
                            model.setTotalpcsFoc(String.valueOf(focQty));

                            model.setSortOrder(Integer.parseInt("0"));
                            model.setUpc(String.valueOf(upc));
                            model.setCatID(item_list.get(i).getCatID());
                            model.setSubCatID(item_list.get(i).getSubCatID());
                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                            model.setSelectedHigherUom("0");
                            model.setSelectedLowerUom("0");
                            model.setLowerUpc("0");
                            model.setHigherUpc("0");
                            sales_details.add(model);
                        }
                    } else {
                        if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0 && Integer.parseInt(item_list.get(i).getFocqty()) > 0) {
                            SalesDetailDataModel model = new SalesDetailDataModel();
                            //model.setItm_name(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getPrd_id()));
                            //String s=item_list.get(i).getItm_name();
                            if (languageManager.getLang().equals("en")) {
                                model.setItm_name(item_list.get(i).getItm_name());
                            } else {
                                model.setItm_name_arabic(item_list.get(i).getItm_name_arabic());
                                model.setItm_name(item_list.get(i).getItm_name_arabic());

                            }
                            model.setItm_code(item_list.get(i).getPrd_code());
                            model.setWeighingItem(item_list.get(i).getWeighingItem());
                            String enabled = item_list.get(i).getIsVat();
                            if (enabled.equals("")) {
                                model.setIsVatEnabled("Y");
                            } else {
                                model.setIsVatEnabled(enabled);
                            }
                            // model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,item_list.get(i).getPrd_id()));
                            model.setVatPercent(item_list.get(i).getVatPerc());
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                            int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
                            int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                            higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
                            String HigherUOMname = higheruomlist.get(0).getUomName();
                            higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
                            int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
                            loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
                            String LowerUOMname = "0";
                            int hloweruomqty = 0;
                            if (loweruomlist.size() == 0) {
                                LowerUOMname = "0";
                                hloweruomqty = 0;
                            } else {
                                LowerUOMname = loweruomlist.get(0).getUomName();
                                loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
                                hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());
                            }
//                    String LowerUOMname = loweruomlist.get(0).getUomName();
//                    loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//                    int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());
                            model.setCaseVanStock(String.valueOf(higheruomqty));
                            model.setPieceVanStock(String.valueOf(hloweruomqty));
                            model.setHuomname(HigherUOMname);
                            model.setLuomname(LowerUOMname);
                            model.setTotalpcs(String.valueOf(qty));


                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                            int higherStockQty = Integer.parseInt(returnArrayH[1]);
                            String HigherStockUOMname = returnArrayH[3];
                            int HStkUOMid = Integer.parseInt(returnArrayH[0]);

                            model.setHigherStockQty(String.valueOf(higherStockQty));
                            model.setHStkUOMid(String.valueOf(HStkUOMid));
                            model.setHigherStockUOMname(HigherStockUOMname);


                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                            int lowerStockQty = Integer.parseInt(returnArrayL[1]);
                            String LowerStockUOMname = returnArrayL[3];
                            int LStkUOMid = Integer.parseInt(returnArrayL[0]);

                            model.setLowerStockQty(String.valueOf(lowerStockQty));
                            model.setLStkUOMid(String.valueOf(LStkUOMid));
                            model.setLowerStockUOMname(LowerStockUOMname);


                            model.setCld_itm_id(item_list.get(i).getPrd_id());
                            model.setItmId(item_list.get(i).getPrd_id());
                            model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_id()));

                            int focQty = Integer.parseInt(item_list.get(i).getFocqty());
                            higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), focQty);
                            String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
                            higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
                            int higheruomqtyFoc = Integer.parseInt(higheruomlistFoc.get(0).getReminder());
                            loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), focQty - Integer.parseInt(higheruomlistFoc.get(0).getUsedtotqty()));
                            String LowerUOMnameFoc = "0";
                            int hloweruomqtyFoc = 0;
                            if (loweruomlistFoc.size() == 0) {
                                LowerUOMnameFoc = "0";
                                hloweruomqtyFoc = 0;
                            } else {
                                LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
                                loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
                                hloweruomqtyFoc = Integer.parseInt(loweruomlistFoc.get(0).getUsedtotqty());
                            }
//                    String LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
//                    loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
//                    int hloweruomqtyFoc = Integer.parseInt(loweruomlistFoc.get(0).getUsedtotqty());
                            model.setEcaseqty(String.valueOf(higheruomqtyFoc));
                            model.setEpieceqty(String.valueOf(hloweruomqtyFoc));
                            model.setHuomnameFoc(HigherUOMnameFoc);
                            model.setLuomnameFoc(LowerUOMnameFoc);
                            model.setTotalpcsFoc(String.valueOf(focQty));

                            model.setSortOrder(Integer.parseInt("0"));
                            model.setUpc(String.valueOf(upc));
                            model.setCatID(item_list.get(i).getCatID());
                            model.setSubCatID(item_list.get(i).getSubCatID());
                            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                            model.setSelectedHigherUom("0");
                            model.setSelectedLowerUom("0");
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
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            freeGoodAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private Boolean checkIdExits(String id) {
        for (int i = 0; i < sales_details.size(); i++) {
            if (sales_details.get(i).getCld_itm_id().equals(id)) {
                return true;
            }
        }
        return false;
    }

    private void getCustomerItems() {
        try {
            sales_details.clear();
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlistFoc = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlistFoc = new ArrayList<>();
            int higheruomFoc = 1;
            int loweruomFoc = 1;
//        item_list = RouteItemsTableAdapter.getAllItemDataForFoc(customer_id);
            item_list = RouteItemsTableAdapter.getAllItemDataForFocWithPayType(customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                if (item_list.get(i).getWeighingItem().equals("Y")) {
                    if (Double.parseDouble(item_list.get(i).getStockquantity()) > 0 && Double.parseDouble(item_list.get(i).getFocqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(item_list.get(i).getItm_name());
                        } else {
                            model.setItm_name_arabic(item_list.get(i).getItm_name_arabic());
                            model.setItm_name(item_list.get(i).getItm_name_arabic());

                        }
                        model.setWeighingItem(item_list.get(i).getWeighingItem());
                        model.setItm_code(item_list.get(i).getPrd_code());
                        String enabled = item_list.get(i).getIsVat();
                        if (enabled.equals("")) {
                            model.setIsVatEnabled("Y");
                        } else {
                            model.setIsVatEnabled(enabled);
                        }
                        model.setVatPercent(item_list.get(i).getVatPerc());
                        model.setCaseQty("0.0");
                        model.setPieceQty("0.0");
                        model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_id()));
                        int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
                        double qty = Double.parseDouble(item_list.get(i).getStockquantity());
                        double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQtySUM(item_list.get(i).getPrd_id(), "'SL','FG'"));
                        qty = qty - saleqty;
                        higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
                        String HigherUOMname = higheruomlist.get(0).getUomName();
                        higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
                        double higheruomqty = Double.parseDouble(higheruomlist.get(0).getReminder());


                        loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Double.parseDouble(higheruomlist.get(0).getUsedtotqty()));

                        String LowerUOMname = "0";
                        double hloweruomqty = 0;
                        if (loweruomlist.size() == 0) {
                            LowerUOMname = "0";
                            hloweruomqty = 0;
                        } else {
                            LowerUOMname = loweruomlist.get(0).getUomName();
                            loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
                            hloweruomqty = Double.parseDouble(loweruomlist.get(0).getUsedtotqty());
                        }

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));

                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                        String[] returnArrayH = getQtyDistributionDB(uomList, String.valueOf(qty));
                        double higherStockQty = Double.parseDouble(returnArrayH[1]);
                        String HigherStockUOMname = returnArrayH[3];
                        int HStkUOMid = Integer.parseInt(returnArrayH[0]);

                        model.setHigherStockQty(String.valueOf(higherStockQty));
                        model.setHStkUOMid(String.valueOf(HStkUOMid));
                        model.setHigherStockUOMname(HigherStockUOMname);


                        String[] returnArrayL = getLQtyDistributionDB(uomList, returnArrayH[2]);
                        double lowerStockQty = Double.parseDouble(returnArrayL[1]);
                        String LowerStockUOMname = returnArrayL[3];
                        int LStkUOMid = Integer.parseInt(returnArrayL[0]);

                        model.setLowerStockQty(String.valueOf(lowerStockQty));
                        model.setLStkUOMid(String.valueOf(LStkUOMid));
                        model.setLowerStockUOMname(LowerStockUOMname);


                        model.setCld_itm_id(item_list.get(i).getPrd_id());
                        double focQty = Double.parseDouble(item_list.get(i).getFocqty());
                        higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), focQty);
                        String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
                        higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
                        double higheruomqtyFoc = Double.parseDouble(higheruomlistFoc.get(0).getReminder());
                        loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), focQty - Double.parseDouble(higheruomlistFoc.get(0).getUsedtotqty()));

                        String LowerUOMnameFoc = "0";
                        double hloweruomqtyFoc = 0;
                        if (loweruomlistFoc.size() == 0) {
                            LowerUOMnameFoc = "0";
                            hloweruomqtyFoc = 0;
                        } else {
                            LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
                            loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
                            hloweruomqtyFoc = Double.parseDouble(loweruomlistFoc.get(0).getUsedtotqty());
                        }
                        model.setEcaseqty(String.valueOf(higheruomqtyFoc));
                        model.setEpieceqty(String.valueOf(hloweruomqtyFoc));
                        model.setHuomnameFoc(HigherUOMnameFoc);
                        model.setLuomnameFoc(LowerUOMnameFoc);
                        model.setTotalpcsFoc(String.valueOf(focQty));

                        //                model.setTotalpcs(String.valueOf(qty));
                        //                model.setCasePrice(item_list.get(i).getCasePrice());
                        //                if (item_list.get(i).getPiecePrice().equals("")) {
                        //                    model.setPiecePrice("0");
                        //                } else {
                        //                    model.setPiecePrice(item_list.get(i).getPiecePrice());
                        //
                        //                }
                        model.setSortOrder(Integer.parseInt("0"));
                        model.setUpc(String.valueOf(upc));
                        model.setCatID(item_list.get(i).getCatID());
                        model.setSubCatID(item_list.get(i).getSubCatID());
                        model.setItmId(item_list.get(i).getPrd_id());
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                        model.setSelectedHigherUom("0");
                        model.setSelectedLowerUom("0");
                        model.setLowerUpc("0");
                        model.setHigherUpc("0");
                        sales_details.add(model);
                    }
                } else {
                    if (Integer.parseInt(item_list.get(i).getStockquantity()) > 0 && Integer.parseInt(item_list.get(i).getFocqty()) > 0) {
                        SalesDetailDataModel model = new SalesDetailDataModel();
                        if (languageManager.getLang().equals("en")) {
                            model.setItm_name(item_list.get(i).getItm_name());
                        } else {
                            model.setItm_name_arabic(item_list.get(i).getItm_name_arabic());
                            model.setItm_name(item_list.get(i).getItm_name_arabic());

                        }
                        model.setItm_code(item_list.get(i).getPrd_code());
                        model.setWeighingItem(item_list.get(i).getWeighingItem());
                        String enabled = item_list.get(i).getIsVat();
                        if (enabled.equals("")) {
                            model.setIsVatEnabled("Y");
                        } else {
                            model.setIsVatEnabled(enabled);
                        }
                        model.setVatPercent(item_list.get(i).getVatPerc());
                        model.setCaseQty("0");
                        model.setPieceQty("0");
                        model.setSpec(RouteItemsTableAdapter.getSpec(item_list.get(i).getPrd_id()));
                        int upc = 1;// Integer.parseInt(item_list.get(i).getItm_upc());
                        int qty = Integer.parseInt(item_list.get(i).getStockquantity());
                        int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQtySUM(item_list.get(i).getPrd_id(), "'SL','FG'"));
                        qty = qty - saleqty;
                        higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
                        String HigherUOMname = higheruomlist.get(0).getUomName();
                        higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
                        int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());


                        loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty - Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));

                        String LowerUOMname = "0";
                        int hloweruomqty = 0;
                        if (loweruomlist.size() == 0) {
                            LowerUOMname = "0";
                            hloweruomqty = 0;
                        } else {
                            LowerUOMname = loweruomlist.get(0).getUomName();
                            loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
                            hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());
                        }

                        model.setCaseVanStock(String.valueOf(higheruomqty));
                        model.setPieceVanStock(String.valueOf(hloweruomqty));
                        model.setHuomname(HigherUOMname);
                        model.setLuomname(LowerUOMname);
                        model.setTotalpcs(String.valueOf(qty));

                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));

                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                        int higherStockQty = Integer.parseInt(returnArrayH[1]);
                        String HigherStockUOMname = returnArrayH[3];
                        int HStkUOMid = Integer.parseInt(returnArrayH[0]);

                        model.setHigherStockQty(String.valueOf(higherStockQty));
                        model.setHStkUOMid(String.valueOf(HStkUOMid));
                        model.setHigherStockUOMname(HigherStockUOMname);


                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                        int lowerStockQty = Integer.parseInt(returnArrayL[1]);
                        String LowerStockUOMname = returnArrayL[3];
                        int LStkUOMid = Integer.parseInt(returnArrayL[0]);

                        model.setLowerStockQty(String.valueOf(lowerStockQty));
                        model.setLStkUOMid(String.valueOf(LStkUOMid));
                        model.setLowerStockUOMname(LowerStockUOMname);


                        model.setCld_itm_id(item_list.get(i).getPrd_id());
                        int focQty = Integer.parseInt(item_list.get(i).getFocqty());
                        higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), focQty);
                        String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
                        higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
                        int higheruomqtyFoc = Integer.parseInt(higheruomlistFoc.get(0).getReminder());
                        loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), focQty - Integer.parseInt(higheruomlistFoc.get(0).getUsedtotqty()));

                        String LowerUOMnameFoc = "0";
                        int hloweruomqtyFoc = 0;
                        if (loweruomlistFoc.size() == 0) {
                            LowerUOMnameFoc = "0";
                            hloweruomqtyFoc = 0;
                        } else {
                            LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
                            loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
                            hloweruomqtyFoc = Integer.parseInt(loweruomlistFoc.get(0).getUsedtotqty());
                        }
                        model.setEcaseqty(String.valueOf(higheruomqtyFoc));
                        model.setEpieceqty(String.valueOf(hloweruomqtyFoc));
                        model.setHuomnameFoc(HigherUOMnameFoc);
                        model.setLuomnameFoc(LowerUOMnameFoc);
                        model.setTotalpcsFoc(String.valueOf(focQty));

//                model.setTotalpcs(String.valueOf(qty));
//                model.setCasePrice(item_list.get(i).getCasePrice());
//                if (item_list.get(i).getPiecePrice().equals("")) {
//                    model.setPiecePrice("0");
//                } else {
//                    model.setPiecePrice(item_list.get(i).getPiecePrice());
//
//                }
                        model.setSortOrder(Integer.parseInt("0"));
                        model.setUpc(String.valueOf(upc));
                        model.setCatID(item_list.get(i).getCatID());
                        model.setSubCatID(item_list.get(i).getSubCatID());
                        model.setItmId(item_list.get(i).getPrd_id());
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                        model.setSelectedHigherUom("0");
                        model.setSelectedLowerUom("0");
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
            freeGoodAdapter.notifyDataSetChanged();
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
//        for (int i = 0; i < sales_details.size(); i++) {
//            double lineTotal = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice())) +
//                    (Double.parseDouble(sales_details.get(i).getPieceQty()) * Double.parseDouble(sales_details.get(i).getPiecePrice()));
//            subTotal = subTotal + lineTotal;
//            if(sales_details.get(i).getIsVatEnabled().equals("Y")) {
//                double vat = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * lineTotal;
//                Log.d("vat",sales_details.get(i).getVatPercent());
//                vatPercent = vatPercent + vat;
//            }
//        }
//        Log.d("subtotal",String.valueOf(subTotal));
//        tvSubTotal.setText(String.format("%.2f", subTotal) + " ");
//        tvVat.setText(String.format("%.2f", vatPercent) + " ");
//        tvTotalAmount.setText(String.format("%.2f", subTotal + vatPercent) + " ");
//
//    }

           private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_free_good);
            etSearch = findViewById(R.id.et_search_free_good);
            ivClear = findViewById(R.id.iv_clear_free_good);
            btnProceed = findViewById(R.id.btn_proceed_free_good);
            ivDot = findViewById(R.id.iv_greendot_free_good);
            ivFilter = findViewById(R.id.iv_filter_free_good);
            tvNoData = findViewById(R.id.tv_nodata_free_good);
            rlTitle = albView.findViewById(R.id.rl_title);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            new DismissKeyboard(this, findViewById(R.id.layout_free_good));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


        }

        private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.free_good));
        btnProceed.setVisibility(View.VISIBLE);

    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_free_good);
        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
        itemAnimator.setSupportsChangeAnimations(false);
        rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        freeGoodAdapter = new FreeGoodAdapter(this, sales_details, isPage, customer_id, payment_type);
        rvItems.setAdapter(freeGoodAdapter);
    }


    private void clearData() {
        sales_details.clear();
        freeGoodAdapter.notifyDataSetChanged();
    }
    private void clearDataAR() {
        item_list_AR.clear();
    }

    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {
                if (isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                }

            });

            btnProceed.setOnClickListener(view -> {
                etSearch.requestFocus();
                if (!isDataChangeInAddNew()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), "OK", "", "");
                } else if (!getCalculatedBatchNew().equals("Y")) {
                    BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("isPage", "FOC");
                    bundle.putString("itemId", getCalculatedBatchNew());
                    bundle.putString("isIssue", "finalQtyIssue");
                    undoDialogFragment.setArguments(bundle);
                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
                } else {

                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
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
                        freeGoodAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        freeGoodAdapter.updateList(sales_details);
                    }

                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });

            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "FreeGood");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void PlusPressed(int pos) {
//        reloadData(pos);
//        priceCalculation();
    }

    private void reloadData(int pos) {
        freeGoodAdapter.notifyItemChanged(pos);
    }
    public void SaveHeader()
    {

    }

    @Override
    public void SaveData(String Comment, String isPage) {



    }


    public ArrayList<SalesDetailDataModel > filter(String searchKey) {
        ArrayList<SalesDetailDataModel > list = new ArrayList<>();
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                SalesDetailDataModel model = sales_details.get(i);

                if (languageManager.getLang().equals("en")) {
                    if (model.getItm_name().toLowerCase().contains(searchKey) || model.getItm_code().toLowerCase().contains(searchKey)) {
                        list.add(model);
                    }
                } else {
                    if (model.getItm_name_arabic().toLowerCase().contains(searchKey) || model.getItm_code().toLowerCase().contains(searchKey)) {
                        list.add(model);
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
    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                FOCTempBatchTableAdapter.deleteBatchRecord("FC", "Y");
                SalesTransactionDetailTableAdapter.deletetrxndetailwithType("FC");

                Intent intent = new Intent(FreeGoodActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");
                startActivity(intent);
                finish();
            }
            else if (String.valueOf(tag).equals("proceed")) {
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
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setPayment_type(payment_type);
                chmodel.setScheduledRequestNumber("0");
                chmodel.setRetType("");
                chmodel.setDelNoteInvoiceType("INV");

//            chmodel.setSubTotal(Double.parseDouble(tvSubTotal.getText().toString().trim()));
//
//            Double subtotal = Double.parseDouble(tvSubTotal.getText().toString().trim());
//            Double vat = Double.parseDouble(tvVat.getText().toString().trim());
//            Double tot = subtotal + vat;

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                if (Integer.parseInt(uniqueID) > 0) {
//                SalesTransactionDetailTableAdapter.deleteCollection(Integer.parseInt(uniqueID));
                    SalesTransactionDetailTableAdapter.deleteCollectionForFC(Integer.parseInt(uniqueID));
                }
                pKey1 = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);


                String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;

                long headerkey = 0;
                headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey1));
                SalesTransactionHeaderTableAdapter.updateFreeGoodAmount(headerkey, 1.00);
                if (headerkey > 0) {

                    ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                    for (int i = 0; i < sales_details.size(); i++) {
                        double hQty = 0, lQty = 0;
                        try {
                            hQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                        } catch (Exception ignore) {
                        }
                        try {
                            lQty = Double.parseDouble(sales_details.get(i).getPieceQty());
                        } catch (Exception ignore) {
                        }

                        if (!(hQty == 0 && lQty == 0)) {

//                    if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
                            SalesDetailDataModel list = new SalesDetailDataModel();
                            list.setCld_clr_id(String.valueOf(headerkey));
                            list.setCld_itm_id(sales_details.get(i).getCld_itm_id());

                            list.setTransactionType("FC");//SL for sales

                            list.setH_uom_price(sales_details.get(i).getCasePrice());
                            if (sales_details.get(i).getPiecePrice() == null || sales_details.get(i).getPiecePrice().isEmpty()) {
                                list.setL_uom_price("0.00");
                            } else {
                                list.setL_uom_price(sales_details.get(i).getPiecePrice());
                            }
                            list.setH_uom_qty(sales_details.get(i).getCaseQty());
                            list.setL_uom_qty(sales_details.get(i).getPieceQty());
                            list.setH_uom_id(sales_details.get(i).getSelectedHigherUom());
                            list.setL_uom_id(sales_details.get(i).getSelectedLowerUom());
                            list.setH_uom_upc(sales_details.get(i).getHigherUpc());
                            list.setL_uom_upc(sales_details.get(i).getLowerUpc());

                            list.setElgretcaseQty("0");
                            list.setElgretpieceQty("0");
                            list.setLineTotal("0");
                            list.setOdd_TotalQty(sales_details.get(i).getOdd_TotalQty());
                            list.setVatPercent("0");
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
//                        Log.d("lineTotal", sales_details.get(i).getLineTotal());
                            list.setUpc(sales_details.get(i).getUpc());
                            list.setWeighingItem(sales_details.get(i).getWeighingItem());
                            list.setRet_Invoice_No("0");
                            list.setHigherSpclPriceId("0");
                            list.setLowerSpclPriceId("0");
                            model.add(list);
                        }
                    }
                    SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
                    if (logFile != null) {
                        logFile.generateHeadLineLog("FreeGood data");

                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//
//                    logFile.generateKeyValueLog("Subtotal", tvSubTotal.getText().toString().trim());
//                    logFile.generateKeyValueLog("Vat", tvVat.getText().toString().trim());
//                    logFile.generateKeyValueLog("Total", tvTotalAmount.getText().toString().trim());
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

                    Toast.makeText(this, getResources().getString(R.string.Foc_Request_added_successfully), Toast.LENGTH_SHORT).show();
                    // Intent intent = new Intent(FreeGoodActivity.this, NewSalesJobActivity.class);
                    Intent intent = new Intent(FreeGoodActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", "salesNew");
                    startActivity(intent);
                    this.finish();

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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {
//            FOCTempBatchTableAdapter.deleteBatchRecord("FC","Y");

        } else if (String.valueOf(tag).equals("proceed")) {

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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(FreeGoodActivity.this)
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
                                    FreeGoodActivity.this, 1000);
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
        try {

            if (FilterTableAdapter.getAllFiltersForPage("FreeGood", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("FreeGood", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
//                list.clear();
                for (int i = 0; i < sales_details.size(); i++) {
                    SalesDetailDataModel model = sales_details.get(i);
                    if (isCategoryExists(model.getCatID()) && isSubCategoryExists(model.getSubCatID())) {
                        list.add(model);
                    }
                }
                freeGoodAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                    btnProceed.setVisibility(View.GONE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    btnProceed.setVisibility(View.VISIBLE);
                }
                ivDot.setVisibility(View.VISIBLE);
            } else {
                freeGoodAdapter.updateList(sales_details);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (sales_details.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                    btnProceed.setVisibility(View.GONE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    btnProceed.setVisibility(View.VISIBLE);
                }
                ivDot.setVisibility(View.INVISIBLE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        }

        private Boolean isCategoryExists(String catID) {

            ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("FreeGood", getString(R.string.flt_type_cat));
            for (int i = 0; i < filterCatData.size(); i++) {
                if (filterCatData.get(i).getFltID().equals(catID)) {
                    return true;
                }
            }
            return false;
        }

        private Boolean isSubCategoryExists(String subCatID) {
            ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("FreeGood", getString(R.string.flt_type_subcat));
            for (int i = 0; i < filterSubCatData.size(); i++) {
                if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                    return true;
                }
            }
            return false;
        }


    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if(resultCode == RESULT_OK) {
                try {

                    String Huom, HuomVal, Luom, LuomVal,reasonId,hPrice,lPrice,HuomName,LuomName,weighingItem;
                    String Index;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    hPrice = data.getStringExtra("hPrice");
                    lPrice = data.getStringExtra("lPrice");
                    HuomName = data.getStringExtra("DelHUomName");
                    LuomName = data.getStringExtra("DelLUomName");
                    weighingItem = data.getStringExtra("weighingItem");
                    sales_details.get(Integer.parseInt(Index)).setCaseQty(HuomVal);
                    sales_details.get(Integer.parseInt(Index)).setPieceQty(LuomVal);
                    sales_details.get(Integer.parseInt(Index)).setSelectedHigherUom(Huom);
                    sales_details.get(Integer.parseInt(Index)).setSelectedLowerUom(Luom);
                    sales_details.get(Integer.parseInt(Index)).setCasePrice(hPrice);
                    sales_details.get(Integer.parseInt(Index)).setPiecePrice(lPrice);
                    sales_details.get(Integer.parseInt(Index)).setHuomname(HuomName);
                    sales_details.get(Integer.parseInt(Index)).setLuomname(LuomName);
                    sales_details.get(Integer.parseInt(Index)).setWeighingItem(weighingItem);

                    freeGoodAdapter.notifyDataSetChanged();
                    freeGoodAdapter.notifyItemChanged(Integer.parseInt(Index));

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    // confirmData(Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index));
                }
                catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                }
            }
        }
        else {
            if(resultCode == RESULT_OK) {
                try {

                    String Huom, HuomVal, Luom, LuomVal,reasonId,hPrice,lPrice,weighingItem;
                    String Index;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    hPrice = data.getStringExtra("hPrice");
                    lPrice = data.getStringExtra("lPrice");
                    weighingItem = data.getStringExtra("weighingItem");
                    sales_details.get(Integer.parseInt(Index)).setCaseQty(HuomVal);
                    sales_details.get(Integer.parseInt(Index)).setPieceQty(LuomVal);
                    sales_details.get(Integer.parseInt(Index)).setSelectedHigherUom(Huom);
                    sales_details.get(Integer.parseInt(Index)).setSelectedLowerUom(Luom);
                    sales_details.get(Integer.parseInt(Index)).setCasePrice(hPrice);
                    sales_details.get(Integer.parseInt(Index)).setPiecePrice(lPrice);
                    sales_details.get(Integer.parseInt(Index)).setWeighingItem(weighingItem);

                    freeGoodAdapter.notifyDataSetChanged();
                    freeGoodAdapter.notifyItemChanged(Integer.parseInt(Index));

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    //  reasonId = data.getStringExtra("reasonId");
                    //   confirmData(Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index));
                }
                catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                }
            }
        }
    }

    private void confirmData(String huom, String luom, String huomVal, String luomVal, int i, int parseInt1) {

        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
        int higheruom=1;
        int loweruom=1;
        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlistFoc = new ArrayList<>();
        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlistFoc = new ArrayList<>();

        SalesDetailDataModel model = new SalesDetailDataModel();
        model.setItm_name(sales_details.get(i).getItm_name());
        model.setItm_name_arabic(sales_details.get(i).getItm_name_arabic());
        model.setItm_code(sales_details.get(i).getItm_code());
        model.setIsVatEnabled( sales_details.get(i).getIsVatEnabled());

        model.setVatPercent(sales_details.get(i).getVatPercent());
        model.setCaseQty(huomVal);
        model.setPieceQty(luomVal);
        int upc =1;// Integer.parseInt(item_list.get(i).getItm_upc());
//        int qty = Integer.parseInt(item_list.get(i).getStockquantity());
//        int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(item_list.get(i).getPrd_id(), "'SL','FG'"));
//        qty=qty-saleqty;
//        higheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), qty);
//        String HigherUOMname = higheruomlist.get(0).getUomName();
//        higheruom = Integer.parseInt(higheruomlist.get(0).getUpc());
//        int higheruomqty = Integer.parseInt(higheruomlist.get(0).getReminder());
//        loweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), qty-Integer.parseInt(higheruomlist.get(0).getUsedtotqty()));
//        String LowerUOMname = loweruomlist.get(0).getUomName();
//        loweruom = Integer.parseInt(loweruomlist.get(0).getUpc());
//        int hloweruomqty = Integer.parseInt(loweruomlist.get(0).getUsedtotqty());
        model.setCaseVanStock(sales_details.get(i).getCaseVanStock());
        model.setPieceVanStock(sales_details.get(i).getPieceVanStock());
        model.setHuomname(sales_details.get(i).getHuomname());
        model.setLuomname(sales_details.get(i).getLuomname());
        model.setTotalpcs(sales_details.get(i).getTotalpcs());
        model.setCld_itm_id(sales_details.get(i).getCld_itm_id());
//        int focQty = Integer.parseInt(item_list.get(i).getFocqty());
//        higheruomlistFoc = RouteItemsSelUOMTableAdapter.getHigherUom(item_list.get(i).getPrd_id(), focQty);
//        String HigherUOMnameFoc = higheruomlistFoc.get(0).getUomName();
//        higheruomFoc = Integer.parseInt(higheruomlistFoc.get(0).getUpc());
//        int higheruomqtyFoc = Integer.parseInt(higheruomlistFoc.get(0).getReminder());
//        loweruomlistFoc = RouteItemsSelUOMTableAdapter.getLowerUom(item_list.get(i).getPrd_id(), focQty-Integer.parseInt(higheruomlistFoc.get(0).getUsedtotqty()));
//        String LowerUOMnameFoc = loweruomlistFoc.get(0).getUomName();
//        loweruomFoc = Integer.parseInt(loweruomlistFoc.get(0).getUpc());
//        int hloweruomqtyFoc = Integer.parseInt(loweruomlistFoc.get(0).getUsedtotqty());
        model.setEcaseqty(String.valueOf(sales_details.get(i).getEcaseqty()));
        model.setEpieceqty(String.valueOf(sales_details.get(i).getEpieceqty()));
        model.setHuomnameFoc(sales_details.get(i).getHuomnameFoc());
        model.setLuomnameFoc(sales_details.get(i).getLuomnameFoc());
        model.setTotalpcsFoc(sales_details.get(i).getTotalpcsFoc());

//                model.setTotalpcs(String.valueOf(qty));
//                model.setCasePrice(item_list.get(i).getCasePrice());
//                if (item_list.get(i).getPiecePrice().equals("")) {
//                    model.setPiecePrice("0");
//                } else {
//                    model.setPiecePrice(item_list.get(i).getPiecePrice());
//
//                }
        model.setSortOrder(sales_details.get(i).getSortOrder());
        model.setUpc(sales_details.get(i).getUpc());
        model.setCatID(sales_details.get(i).getCatID());
        model.setSubCatID(sales_details.get(i).getSubCatID());
        model.setItmId(sales_details.get(i).getItmId());
        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(sales_details.get(i).getItmId()));
        model.setSelectedHigherUom(huom);
        model.setSelectedLowerUom(luom);
        model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getItmId(),huom));
        model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(sales_details.get(i).getItmId(),huom));
        sales_details.add(model);
        freeGoodAdapter.notifyDataSetChanged();
        freeGoodAdapter.notifyItemChanged(i);
        // notify();


    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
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

    private String[] getQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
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


    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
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
    private String[] getLQtyDistributionDB(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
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

    private String  getCalculatedBatchNew() {
        String itemId="";
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                if ((sales_details.get(i).getSpec().equals("Y"))) {
                    double upcHDb = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(sales_details.get(i).getHigherUpc())));
                    double upcLDb = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(sales_details.get(i).getLowerUpc())));
                    Double batchTotal = 0.00;
                    Double salesTotal = Double.parseDouble(sales_details.get(i).getCaseQty()) * upcHDb + Double.parseDouble(sales_details.get(i).getPieceQty())*upcLDb;
                    ArrayList<BatchArrayList> model = FOCTempBatchTableAdapter.getAllBatchData(sales_details.get(i).getItmId(),sales_details.get(i).getSpec());

                    for (int j = 0; j < model.size(); j++) {
                        batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getLiQty()))));

                    }
                    if ((Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",salesTotal))) == Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", batchTotal))) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = sales_details.get(i).getItmId();
                        } else {
                            itemId = itemId + "," + sales_details.get(i).getItmId();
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