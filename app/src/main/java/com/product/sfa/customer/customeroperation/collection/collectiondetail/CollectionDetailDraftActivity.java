package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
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

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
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
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.collection.ImagePopUp;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.CustomerCreditListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeActivity;
import com.product.sfa.promotion.PromotionListActivity;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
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
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerOrderTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.RouteItemDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class CollectionDetailDraftActivity extends AppCompact implements CollectionDetailDraftListner, CustomerCreditListener, ImagePopUp, CustomAlertDialogOld.OnAlertButtonClickListeners, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {

    private ArrayList<RouteItemDataModel> item_list = new ArrayList<>();
    private ArrayList<ItemUOMDataModel> ItemUOM = new ArrayList<>();
    private ArrayList<ItemDataModel> Item = new ArrayList<>();


    private ArrayList<SalesOrderDetailsDataModel> item_list_new = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();

    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionListNew = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();


    private ArrayList<RecentOrderHomeModel> recent_list = new ArrayList<>();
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

    TextView vatDisc,tot,tvActivityTitle,tvSubTotal,tvVat,tvexpecteddeldate,tvTotalAmount,tvLineTotal,tvNoData,tvCurrency,tvTotalAmountValue;
    View albView;
    private CollectionDetailAdapter collection_ItemsAdapter;
    private CollectionDetailDraftAdapter collection_draftItemsAdapter;
    public ProgressBar progressBar;
    String customer_id, expecteddate,transaction_id, isPage, collectionNumber = "", comments = "",headId,orderId,ordNumber,headIdRecent,payment_type;
    String clrID,typee;
    Handler handler = new Handler();
    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    String stvSubTotal,stvVat,stvTotalAmountValue;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    LanguageManager languageManager;

    private static CollectionDetailDraftActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    //pagination
    LinearLayoutManager layoutManager;
    LinearLayoutManager layoutManager1;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    int called =0;
    String Type;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerOrderTypeTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            SuggestedOrderReqTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);

            PromotionTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);

            RouteItemsSelUOMTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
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
            ItemsUOMTableAdapter.init(this);
            RouteTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_collection_detail_draft);
            getIntentValues();
            cast();

            initValuesToViews();
            initCustomerRecyclerView();
            setCategorySpinner();
//        getcustomerdata(1,"normal");

            getCustomerARDataFromDB(customer_id);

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
        //Toast.makeText(this, "File not found", Toast.LENGTH_SHORT).show();
//        progressBar.setCancelable(false);
//        progressBar.show();
        //getEditSalesOrderDetailsData();
//        if (called==0) {
        try {
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    // loadItemMasterData();
                    //filteredData();
                }
            }, 1);
            TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
            getcustomerdata(1, "normal");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//        }
    }
    @Override
    public void onBackPressed() {
        try {
            FilterTableAdapter.clearAllFiltersForPage("collection");
            if (isPage.equals("newCollection")) {
                finish();
                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                PriceChangeTempTableAdapter.deletePriceChangeTable();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            try {
                String action = intent.getAction();
                if (action.equals("order")) {
                    String Comment, isPage, date, pKey, transactionId, collectionNumber1, customerId;
                    String Index;
                    Comment = intent.getStringExtra("Comment");
                    isPage = intent.getStringExtra("isPage");
                    date = intent.getStringExtra("date");
                    transactionId = intent.getStringExtra("transaction_id");
                    collectionNumber1 = intent.getStringExtra("collectionNumber");
                    customerId = intent.getStringExtra("customer_id");
                    expecteddate = intent.getStringExtra("expecteddate");
//                called = 1;
                    Bitmap signatureBitmap = null;
                    byte[] byteArray = intent.getByteArrayExtra("signature");
                    if (byteArray != null) {
                        signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        // Now you have the signature bitmap to use in this activity
                        // Do whatever you want with the signatureBitmap
                    } else {

                    }
                    saveToDb(Comment, isPage, date, signatureBitmap, transactionId, collectionNumber1, customerId);
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
            }

        }
    };


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            isPage = getIntent().getStringExtra("isPage");
            transaction_id = getIntent().getStringExtra("transaction_id");
            typee = getIntent().getStringExtra("typee");
            payment_type = getIntent().getStringExtra("payment_type");
            expecteddate= getIntent().getStringExtra("expecteddate");
//            if(!(isPage.equals("recent"))) {
//                transaction_id = getIntent().getStringExtra("transaction_id");
//            }
            if (isPage.equals("newCollection")) {
                clrID = getIntent().getStringExtra("clrID");
                collectionNumber = getIntent().getStringExtra("collectionNumber");
                comments = getIntent().getStringExtra("comments");
            }
            else if (isPage.equals("edit")){
                headId = getIntent().getStringExtra("pkey");
                comments = getIntent().getStringExtra("comments");
            }else if (isPage.equals("draft")){
                headId = getIntent().getStringExtra("pKey");
                comments = getIntent().getStringExtra("comments");
                collectionNumber = getIntent().getStringExtra("collectionNumber");
            }
            else if(isPage.equals("recent")){
                orderId =  getIntent().getStringExtra("orderId");
                ordNumber=  getIntent().getStringExtra("ordNumber");
                headIdRecent = getIntent().getStringExtra("pkey");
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
        isPage = savedInstanceState.getString("isPage");
        typee = savedInstanceState.getString("typee");
        payment_type = savedInstanceState.getString("payment_type");
//        if(!(isPage.equals("recent"))) {
//            transaction_id = savedInstanceState.getString("transaction_id");
//        }
        if (isPage.equals("newCollection")) {
            clrID = savedInstanceState.getString("clrID");
            collectionNumber = savedInstanceState.getString("collectionNumber");
            comments = savedInstanceState.getString("comments");
        }
        else if(isPage.equals("edit")){
            headId = savedInstanceState.getString("pkey");
        }else if(isPage.equals("draft")){
            headId = savedInstanceState.getString("pKey");
        }
        else if(isPage.equals("recent")){
            orderId =  savedInstanceState.getString("orderId");
            ordNumber =  savedInstanceState.getString("ordNumber");
            headIdRecent = savedInstanceState.getString("pkey");
        }

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("typee", typee);
        outState.putString("payment_type", payment_type);
//        if(!(isPage.equals("recent"))) {
//            outState.putString("transaction_id", transaction_id);
//        }
        if (isPage.equals("newCollection")) {
            outState.putString("clrID", clrID);
            outState.putString("collectionNumber", collectionNumber);
            outState.putString("comments", comments);
        }
        else if(isPage.equals("edit")){
            outState.putString("pkey", headId);
        }
        else if(isPage.equals("draft")){
            outState.putString("pKey", headId);
        }
        else if(isPage.equals("recent")){
            outState.putString("orderId", orderId);
            outState.putString("ordNumber", ordNumber);
            outState.putString("pkey", headIdRecent);
        }

    }

    private void getcustomerdata(int count,String type) {
        try {
            if (isPage.equals("addNew")) {
                //getCustomerItems();
                getCustomerDataAddNew("", "", "", 1, "normal");
            } else if (isPage.equals("suggestedOrder")) {
                //getCustomerItemsSuggested();
                getCustomerItemsSuggestedFilter("", "", "", 1, "normal");
            } else if (isPage.equals("newCollection")) {
                getNewCollectionDetailData();
            } else if (isPage.equals("recent")) {
                //getRecentOrders();
                getRecentOrdersFilter("", "", "", 1, "normal");
            } else if (isPage.equals("newedit")) {
                //getEditSalesOrderDetailsData();
                getEditOrderRequestData(count, "normal", "", "", "");
            } else if (isPage.equals("draft")) {
                //getEditSalesOrderDetailsData();
                getDraftCollectionData();
            } else {
                getEditCollectionData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void getRecentOrders() {
        collection_details.clear();
        Log.d("orderid",orderId);
        if (typee.equals("PV")) {
            collection_details.clear();
            recent_list.clear();
            recent_list = RecentOrdersTableAdapter.getRecentOrderItems(orderId,payment_type);
            for (int i = 0; i < recent_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(recent_list.get(i).getCld_itm_id()));
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(recent_list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(recent_list.get(i).getCld_itm_id()));

                model.setCaseQty(recent_list.get(i).getCaseQty());
                model.setPieceQty(recent_list.get(i).getPieceQty());

                model.setUpc(recent_list.get(i).getUpc());
                model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
//                if(enabled.equals("")){
//                    model.setIsVatEnabled("Y");
//                }
//                else {
                model.setIsVatEnabled(enabled);
//                }
                //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,list.get(i).getCld_itm_id()));
                if(enabled.equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,collection_details.get(i).getCld_itm_id()));
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,recent_list.get(i).getCld_itm_id()));
                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(recent_list.get(i).getCatID());
                model.setSubCatID(recent_list.get(i).getSubCatId());
                //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(recent_list.get(i).getCld_itm_id()));
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(recent_list.get(i).getCld_itm_id(),customer_id,payment_type));

                model.setSelectedHigherUom(recent_list.get(i).gethUomId());
                model.setSelectedLowerUom(recent_list.get(i).getlUomId());
                model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(),recent_list.get(i).gethUomId()));
                model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(),recent_list.get(i).getlUomId()));
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(),recent_list.get(i).getlUomId()));
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(recent_list.get(i).getCld_itm_id(),recent_list.get(i).gethUomId()));

                model.setItmImage(recent_list.get(i).getPrd_Image());
                model.setPrd_long_Desc(recent_list.get(i).getPrd_item_long_desc());
                model.setIs_mus_sell_item(recent_list.get(i).getIs_mus_sell_item());
                collection_details.add(model);
            }
        }else {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list.clear();
            list = NewCollectionDetailTableAdapter.getNewCollectionDetails(headIdRecent,customer_id);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());

                model.setUpc(list.get(i).getUpc());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                if(enabled.equals("")){
                    model.setIsVatEnabled("Y");
                }
                else {
                    model.setIsVatEnabled(enabled);
                }
                //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,list.get(i).getCld_itm_id()));
                if(enabled.equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
                model.setSortOrder(Integer.parseInt("0"));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
                //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(list.get(i).getCld_itm_id(),customer_id,payment_type));

                model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                model.setCasePrice(list.get(i).getCasePrice());
                model.setPiecePrice(list.get(i).getPiecePrice());
                model.setLowerUpc(list.get(i).getLowerUpc());
                model.setHigherUpc(list.get(i).getHigherUpc());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                collection_details.add(model);
            }
        }

        item_list.clear();
//        item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);
        item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayType(customer_id,payment_type);
        //ItemUOM=RouteItemsSelUOMTableAdapter.getUomForAllPrd();
        for (int i = 0; i < item_list.size(); i++) {
            if (!(checkIdExits(item_list.get(i).getPrd_id()))) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                model.setItm_name(item_list.get(i).getItm_name());
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                model.setIsVatEnabled(item_list.get(i).getIsVat());
//                    }
                if(item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(item_list.get(i).getVatPerc());
                model.setCaseQty("0");
                model.setPieceQty("0");
                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getItm_upc());
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(item_list.get(i).getPrd_id()));
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));

                //model.setUomList(ItemUOM.);
                model.setSelectedHigherUom("0");
                model.setSelectedLowerUom("0");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                collection_details.add(model);
            }
        }
        priceCalculation();
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        collection_ItemsAdapter.notifyDataSetChanged();
        //  setCategorySpinner();
    }

    private void getEditSalesOrderDetailsData() {
        collection_details.clear();
        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list.clear();
        list = SalesOrderDetailTableAdapter.getNewCollectionDetails(String.valueOf(transaction_id));
        for (int i = 0; i < list.size(); i++) {
            CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
            //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
            model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
            model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
            model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
            model.setCaseQty(list.get(i).getH_uom_qty());
            model.setPieceQty(list.get(i).getL_uom_qty());

            model.setUpc(list.get(i).getUpc());
            model.setCld_itm_id(list.get(i).getCld_itm_id());
            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
//            if(enabled.equals("")){
//                model.setIsVatEnabled("Y");
//            }
//            else {
            model.setIsVatEnabled(enabled);
            //}
            //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,list.get(i).getCld_itm_id()));
            if(enabled.equals("Y")) {
                model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
            }
            else
            {
                model.setVatPercent("0.00");
            }
            //model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
            model.setSortOrder(Integer.parseInt("0"));
            model.setCatId(list.get(i).getCatId());
            model.setSubCatID(list.get(i).getSubCatId());
            // model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(list.get(i).getCld_itm_id(),customer_id,payment_type));
            model.setSelectedHigherUom(list.get(i).getH_uom_id());
            model.setSelectedLowerUom(list.get(i).getL_uom_id());
            model.setCasePrice(list.get(i).getH_uom_price());
            model.setPiecePrice(list.get(i).getL_uom_price());
            model.setLowerUpc(list.get(i).getH_uom_upc());
            model.setHigherUpc(list.get(i).getL_uom_upc());
            collection_details.add(model);
        }

        SalesOrderDetailTableAdapter.deletetrxndetail();
        item_list.clear();
        item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);

        for (int i = 0; i < item_list.size(); i++) {
            if (!checkIdExits(item_list.get(i).getPrd_id())) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                model.setItm_name(item_list.get(i).getItm_name());
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                // }
                if(item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                // model.setVatPercent(item_list.get(i).getVatPerc());
                model.setCaseQty("0");
                model.setPieceQty("0");
                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getItm_upc());
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_list.get(i).getPrd_id()));
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));
                model.setSelectedHigherUom("0");
                model.setSelectedLowerUom("0");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                collection_details.add(model);
            }
        }
        priceCalculation();
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        collection_ItemsAdapter.notifyDataSetChanged();
        //  setCategorySpinner();
    }

    private void getEditCollectionData() {
        try {
            collection_details.clear();
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list.clear();
            list = NewCollectionDetailTableAdapter.getNewCollectionDetails(String.valueOf(headId), customer_id);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setCasePrice(list.get(i).getCasePrice());
                model.setPiecePrice(list.get(i).getPiecePrice());
                model.setUpc(list.get(i).getUpc());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
//            if(enabled.equals("")){
//                model.setIsVatEnabled("Y");
//            }
//            else {
                model.setIsVatEnabled(enabled);
                //}
                // model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,list.get(i).getCld_itm_id()));
                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                } else {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                collection_details.add(model);
            }

            item_list.clear();
            item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);

            for (int i = 0; i < item_list.size(); i++) {
                if (!checkIdExits(item_list.get(i).getPrd_id())) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    model.setItm_name(item_list.get(i).getItm_name());
                    model.setPrdCode(item_list.get(i).getPrd_code());
                    model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                    model.setIsVatEnabled(item_list.get(i).getIsVat());
                    //  }
                    if (item_list.get(i).getIsVat().equals("Y")) {
                        model.setVatPercent(item_list.get(i).getVatPerc());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    //model.setVatPercent(item_list.get(i).getVatPerc());
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                    model.setCld_itm_id(item_list.get(i).getPrd_id());
                    model.setCasePrice(item_list.get(i).getCasePrice());
                    if (item_list.get(i).getPiecePrice().equals("")) {
                        model.setPiecePrice("0");
                    } else {
                        model.setPiecePrice(item_list.get(i).getPiecePrice());

                    }

                    model.setSortOrder(Integer.parseInt("0"));
                    model.setUpc(item_list.get(i).getItm_upc());
                    model.setCatId(item_list.get(i).getCatID());
                    model.setSubCatID(item_list.get(i).getSubCatID());
                    model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                    collection_details.add(model);
                }
            }
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //   setCategorySpinner();
    }
    private void getDraftCollectionData() {
        try {
            collection_details.clear();
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list.clear();
            list = NewCollectionDetailTableAdapter.getNewCollectionDetailsfordraft(String.valueOf(headId), customer_id);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setCasePrice(list.get(i).getCasePrice());
                model.setPiecePrice(list.get(i).getPiecePrice());
                model.setOdd_TransType(list.get(i).getOdd_TransType());
                model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                model.setUpc(list.get(i).getUpc());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
//            if(enabled.equals("")){
//                model.setIsVatEnabled("Y");
//            }
//            else {
                model.setIsVatEnabled(enabled);
                //}
                item_list.clear();
                item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);
                // model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,list.get(i).getCld_itm_id()));
                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                } else {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                collection_details.add(model);
            }


            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_draftItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //   setCategorySpinner();
    }
    private Boolean checkIdExits(String id) {
        for (int i = 0; i < collection_details.size(); i++) {
            if (collection_details.get(i).getCld_itm_id().equals(id)) {
                return true;
            }
        }
        return false;
    }


    private void getCustomerItems() {
        collection_details.clear();

        //   item_list = CustomerItemsTableAdapter.getAllItemData(customer_id);
//        item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);

        item_list.clear();
        item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrder(customer_id,payment_type);
        //ItemUOM=RouteItemsSelUOMTableAdapter.getUomForAllPrd();
        for (int i = 0; i < item_list.size(); i++) {
            CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
            model.setItm_name(item_list.get(i).getItm_name());
            model.setPrdCode(item_list.get(i).getPrd_code());

            model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
            model.setIsVatEnabled(item_list.get(i).getIsVat());
            // }
            if(item_list.get(i).getIsVat().equals("Y")) {
                model.setVatPercent(item_list.get(i).getVatPerc());
            }
            else
            {
                model.setVatPercent("0.00");
            }
            //model.setVatPercent(item_list.get(i).getVatPerc());
//                String H_Qty = SuggestedOrderReqTableAdapter.getHUomQty(item_list.get(i).getPrd_id());
//                String L_Qty = SuggestedOrderReqTableAdapter.getLUomQty(item_list.get(i).getPrd_id());
//                String H_Uom = SuggestedOrderReqTableAdapter.getHUom(item_list.get(i).getPrd_id());
//                String L_Uom = SuggestedOrderReqTableAdapter.getLUom(item_list.get(i).getPrd_id());
//                model.setCaseQty(H_Qty);
//                model.setPieceQty(L_Qty);
            model.setCaseQty("0");
            model.setPieceQty("0");
            model.setCld_itm_id(item_list.get(i).getPrd_id());
            model.setCasePrice(item_list.get(i).getCasePrice());
            model.setSortOrder(Integer.parseInt("0"));
            model.setUpc(item_list.get(i).getItm_upc());
            model.setCatId(item_list.get(i).getCatID());
            model.setSubCatID(item_list.get(i).getSubCatID());
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));
            //model.setUomList(ItemUOM.);

            model.setSelectedHigherUom("0");
            model.setSelectedLowerUom("0");
            model.setCasePrice("0.00");
            model.setPiecePrice("0.00");
            model.setLowerUpc("0");
            model.setHigherUpc("0");
            model.setIndex(i);
            model.setItmImage(item_list.get(i).getPrd_Image());
            model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
            model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
            collection_details.add(model);



        }
//        for (int i = 0; i < collection_details.size(); i++) {
//            collection_details.get(i).setIndex(i);
//        }
        etSearch.setText("");
        ivClear.setVisibility(View.INVISIBLE);
        priceCalculation();
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }

        collection_ItemsAdapter.notifyDataSetChanged();
        //   setCategorySpinner();
    }

    private void getCustomerDataAddNew(String catId,String subCatId,String prdName,int count,String type){
        try {
            if (type.equals("normal")) {
                collection_details.clear();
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
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrderForSpinner(count, query, customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());

//            if (item_list.get(i).getIsVat().equals("")) {
//                model.setIsVatEnabled("Y");
//            } else {
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                // }
                if (item_list.get(i).getIsVat().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(item_list.get(i).getVatPerc());
                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                model.setSortOrder(0);
                if (PriceChangeTempTableAdapter.IsItemExistsInDb(item_list.get(i).getPrd_ID()) > 0) {
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                } else {
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), item_list.get(i).getRcs_cus_ID(), payment_type));
                }
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setPiecePrice(item_list.get(i).getPiecePrice());
                model.setLowerUpc(item_list.get(i).getL_uom_upc());
                model.setHigherUpc(item_list.get(i).getH_uom_upc());
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setIndex(i);
                collection_details.add(model);
            }

            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (collection_details.size() > 0) {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "0";
                }
            } else {
                if (progressFlag.equals("1")) {
                    stopFunctionCall = "1";
                }
            }
            collection_ItemsAdapter.updateList(collection_details);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getRecentOrdersFilter(String catId,String subCatId,String prdName,int count,String type) {
        try {
            if (type.equals("normal")) {
                collection_details.clear();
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
            if (typee.equals("PV")) {
                ArrayList<SalesOrderDetailsDataModel> modelTemp = new ArrayList<>();
                ArrayList<RecentOrderHomeModel> recent_list_temp = new ArrayList<>();
                recent_list_temp = RecentOrdersTableAdapter.getRecentOrderItemsTemp(ordNumber, customer_id);
                for (int j = 0; j < recent_list_temp.size(); j++) {
                    SalesOrderDetailsDataModel list2 = new SalesOrderDetailsDataModel();
                    list2.setCld_itm_id(recent_list_temp.get(j).getCld_itm_id());
                    list2.setH_uom_price(recent_list_temp.get(j).getCasePrice());
                    list2.setL_uom_price(recent_list_temp.get(j).getPiecePrice());
                    list2.setH_uom_qty(recent_list_temp.get(j).getCaseQty());
                    list2.setL_uom_qty(recent_list_temp.get(j).getPieceQty());
                    list2.setH_uom_id(recent_list_temp.get(j).gethUomId());
                    list2.setL_uom_id(recent_list_temp.get(j).getlUomId());
                    list2.setH_uom_upc(recent_list_temp.get(j).getH_uom_upc());
                    list2.setL_uom_upc(recent_list_temp.get(j).getL_uom_upc());
                    list2.setCatId(recent_list_temp.get(j).getCatID());
                    list2.setSubCatId(recent_list_temp.get(j).getSubCatId());
                    list2.setDiscount(0.00);
                    list2.setIsVatEnabled(recent_list_temp.get(j).getIsVatEnabled());
                    list2.setIs_mus_sell_item(recent_list_temp.get(j).getIs_mus_sell_item());
                    if (recent_list_temp.get(j).getIsVatEnabled().equals("Y")) {
                        list2.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list_temp.get(j).getCld_itm_id()));

                    } else {
                        list2.setVatPercent("0.00");
                    }
                    //list2.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list_temp.get(j).getCld_itm_id()));
                    list2.setUpc(recent_list_temp.get(j).getUpc());
                    modelTemp.add(list2);
                }
                TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(modelTemp);
                recent_list = RecentOrdersTableAdapter.getRecentOrderItemsFilter(ordNumber, count, query, customer_id);
                for (int i = 0; i < recent_list.size(); i++) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(recent_list.get(i).getItm_name());
                        model.setPrd_long_Desc(recent_list.get(i).getPrd_item_long_desc());
                    } else {
                        model.setItm_name(recent_list.get(i).getPrdArabicName());
                        model.setPrd_long_Desc(recent_list.get(i).getItm_DescArabic());
                    }
                    model.setCld_itm_id(recent_list.get(i).getCld_itm_id());
                    model.setPrdCode(recent_list.get(i).getPrdcode());
                    model.setCaseQty(recent_list.get(i).getCaseQty());
                    model.setPieceQty(recent_list.get(i).getPieceQty());
                    model.setIsVatEnabled(recent_list.get(i).getIsVatEnabled());
                    if (recent_list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, recent_list.get(i).getCld_itm_id()));
                    } else {
                        model.setVatPercent("0.00");
                    }
                    //model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,recent_list.get(i).getCld_itm_id()));
                    model.setSortOrder(recent_list.get(i).getSortOrder());
                    model.setCatId(recent_list.get(i).getCatID());
                    model.setSubCatID(recent_list.get(i).getSubCatId());
                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(recent_list.get(i).getCld_itm_id()) > 0) {
                        model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(recent_list.get(i).getCld_itm_id()));
                    } else {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getCusID(), payment_type));
                    }

                    model.setSelectedHigherUom(recent_list.get(i).gethUomId());
                    model.setSelectedLowerUom(recent_list.get(i).getlUomId());
                    model.setCasePrice(recent_list.get(i).getCasePrice());
                    model.setPiecePrice(recent_list.get(i).getPiecePrice());
                    model.setLowerUpc(recent_list.get(i).getL_uom_upc());
                    model.setHigherUpc(recent_list.get(i).getH_uom_upc());
                    model.setIndex(i);
                    model.setItmImage(recent_list.get(i).getPrd_Image());
                    model.setIs_mus_sell_item(recent_list.get(i).getIs_mus_sell_item());
                    collection_details.add(model);
                }
            } else {
                ArrayList<SalesOrderDetailsDataModel> modelTempNew = new ArrayList<>();
                ArrayList<CollectionReqDetailsDataModel> listTemp = NewCollectionDetailTableAdapter.getNewCollectionDetailsTemp(headIdRecent, customer_id);
                for (int j = 0; j < listTemp.size(); j++) {
                    SalesOrderDetailsDataModel listSales = new SalesOrderDetailsDataModel();
                    listSales.setCld_itm_id(listTemp.get(j).getCld_itm_id());
                    listSales.setH_uom_price(listTemp.get(j).getCasePrice());
                    listSales.setL_uom_price(listTemp.get(j).getPiecePrice());
                    listSales.setH_uom_qty(listTemp.get(j).getCaseQty());
                    listSales.setL_uom_qty(listTemp.get(j).getPieceQty());
                    listSales.setH_uom_id(listTemp.get(j).getSelectedHigherUom());
                    listSales.setL_uom_id(listTemp.get(j).getSelectedLowerUom());
                    listSales.setH_uom_upc(listTemp.get(j).getHigherUpc());
                    listSales.setL_uom_upc(listTemp.get(j).getLowerUpc());
                    listSales.setCatId(listTemp.get(j).getCatId());
                    listSales.setSubCatId(listTemp.get(j).getSubCatID());
                    listSales.setDiscount(0.00);
                    listSales.setIsVatEnabled(listTemp.get(j).getIsVatEnabled());
                    listSales.setIs_mus_sell_item(listTemp.get(j).getIs_mus_sell_item());
                    if (listTemp.get(j).getIsVatEnabled().equals("Y")) {
                        listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, listTemp.get(j).getCld_itm_id()));
                    } else {
                        listSales.setVatPercent("0.00");
                    }
                    //listSales.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, listTemp.get(j).getCld_itm_id()));
                    listSales.setUpc(listTemp.get(j).getUpc());
                    modelTempNew.add(listSales);
                }
                TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(modelTempNew);
                ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
                list = NewCollectionDetailTableAdapter.getNewCollectionDetailsFilter(headIdRecent, count, query, customer_id);
                for (int i = 0; i < list.size(); i++) {
                    CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                    //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                    if (languageManager.getLang().equals("en")) {
                        model.setItm_name(list.get(i).getItm_name());
                        model.setPrd_long_Desc(list.get(i).getPrd_long_Desc());
                    } else {
                        model.setItm_name(list.get(i).getPrd_nameArabic());
                        model.setPrd_long_Desc(list.get(i).getPrd_nameArabicdesc());
                    }
                    model.setPrdCode(list.get(i).getPrdCode());
                    model.setCaseQty(list.get(i).getCaseQty());
                    model.setPieceQty(list.get(i).getPieceQty());
                    model.setCld_itm_id(list.get(i).getCld_itm_id());
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        model.setVatPercent(list.get(i).getVatPercent());
                    } else {
                        model.setVatPercent("0.00");
                    }
                    // model.setVatPercent(list.get(i).getVatPercent());
                    model.setSortOrder(list.get(i).getSortOrder());
                    model.setCatId(list.get(i).getCatId());
                    model.setSubCatID(list.get(i).getSubCatID());
                    model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                    if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                        model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                    } else {
                        model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(list.get(i).getCld_itm_id(), list.get(i).getCusId(), payment_type));
                    }


                    model.setSelectedHigherUom(list.get(i).getSelectedHigherUom());
                    model.setSelectedLowerUom(list.get(i).getSelectedLowerUom());
                    model.setCasePrice(list.get(i).getCasePrice());
                    model.setPiecePrice(list.get(i).getPiecePrice());
                    model.setLowerUpc(list.get(i).getLowerUpc());
                    model.setHigherUpc(list.get(i).getHigherUpc());
                    model.setIndex(i);
                    model.setItmImage(list.get(i).getItmImage());
                    collection_details.add(model);
                }
            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            //collection_ItemsAdapter.notifyDataSetChanged();
            collection_ItemsAdapter.updateList(collection_details);
            priceCalculation();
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
                collection_details.clear();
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
            ArrayList<SalesOrderDetailsDataModel> modelTemp = new ArrayList<>();
            ArrayList<RouteItemDataModel> suggested_list_temp = new ArrayList<>();
            suggested_list_temp = SuggestedOrderReqTableAdapter.getSuggestedOrderItemsTemp(customer_id);
            for (int j = 0; j < suggested_list_temp.size(); j++) {
                SalesOrderDetailsDataModel list2 = new SalesOrderDetailsDataModel();
                list2.setCld_itm_id(suggested_list_temp.get(j).getPrd_ID());
                list2.setH_uom_price(suggested_list_temp.get(j).getCasePrice());
                list2.setL_uom_price(suggested_list_temp.get(j).getPiecePrice());
                list2.setH_uom_qty(suggested_list_temp.get(j).getH_uom_Qty());
                list2.setL_uom_qty(suggested_list_temp.get(j).getL_uom_Qty());
                list2.setH_uom_id(suggested_list_temp.get(j).getH_uom_id());
                list2.setL_uom_id(suggested_list_temp.get(j).getL_uom_id());
                list2.setH_uom_upc(suggested_list_temp.get(j).getH_uom_upc());
                list2.setL_uom_upc(suggested_list_temp.get(j).getL_uom_upc());
                list2.setCatId(suggested_list_temp.get(j).getPrd_cat_id());
                list2.setSubCatId(suggested_list_temp.get(j).getPrd_sct_id());
                list2.setDiscount(0.00);
                list2.setIsVatEnabled(suggested_list_temp.get(j).getIsVat());
                list2.setIs_mus_sell_item(suggested_list_temp.get(j).getIs_mus_sell_item());
                if (suggested_list_temp.get(j).getIsVat().equals("Y")) {
                    list2.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, suggested_list_temp.get(j).getPrd_ID()));
                } else {
                    list2.setVatPercent("0.00");
                }
                //list2.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, suggested_list_temp.get(j).getPrd_ID()));
                modelTemp.add(list2);
            }
            TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(modelTemp);
            item_list = SuggestedOrderReqTableAdapter.getSuggestedOrderItems(count, query, customer_id);
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(item_list.get(i).getPrd_Name());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
                } else {
                    model.setItm_name(item_list.get(i).getPrd_nameArabic());
                    model.setPrd_long_Desc(item_list.get(i).getPrd_nameArabicdesc());
                }
                model.setPrdCode(item_list.get(i).getPrd_code());
//            if (item_list.get(i).getIsVat().equals("")) {
//                model.setIsVatEnabled("Y");
//            } else {
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                //}
                if (item_list.get(i).getVatPerc().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                } else {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(item_list.get(i).getVatPerc());
                model.setCld_itm_id(item_list.get(i).getPrd_ID());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getPrd_upc());
                model.setCatId(item_list.get(i).getPrd_cat_id());
                model.setSubCatID(item_list.get(i).getPrd_sct_id());
                if (PriceChangeTempTableAdapter.IsItemExistsInDb(item_list.get(i).getPrd_ID()) > 0) {
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(item_list.get(i).getPrd_ID()));
                } else {
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_ID(), item_list.get(i).getRcs_cus_ID(), payment_type));
                }

                model.setCaseQty(item_list.get(i).getH_uom_Qty());
                model.setPieceQty(item_list.get(i).getL_uom_Qty());
                model.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                model.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                model.setSortOrder(item_list.get(i).getSortorder());
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setIndex(i);
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                collection_details.add(model);

            }

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            collection_ItemsAdapter.updateList(collection_details);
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
            if (type.equals("normal")) {
                collection_details.clear();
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

            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = SalesOrderDetailTableAdapter.getNewOrderRequestData(String.valueOf(transaction_id), customer_id, count, query);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getPrdNameArabic());
                }
                model.setPrdCode(list.get(i).getPrdCode());
                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                model.setCatId(list.get(i).getCatId());
                if (list.get(i).getIsVatEnabled().equals("Y")) {
                    model.setVatPercent(list.get(i).getVatPercent());
                } else {
                    model.setVatPercent("0.00");
                }
                // model.setVatPercent(list.get(i).getVatPercent());
                model.setSortOrder(Integer.parseInt("0"));
                model.setSubCatID(list.get(i).getSubCatId());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                if (PriceChangeTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id()) > 0) {
                    model.setUomList(PriceChangeTempTableAdapter.getPriceChangeData(list.get(i).getCld_itm_id()));
                } else {
                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(list.get(i).getCld_itm_id(), list.get(i).getCusId(), payment_type));
                }

                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setCasePrice(list.get(i).getH_uom_price());
                model.setPiecePrice(list.get(i).getL_uom_price());
                model.setLowerUpc(list.get(i).getH_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                model.setItmImage(list.get(i).getPrdImage());
                model.setIndex(i);
                collection_details.add(model);

            }

            SalesOrderDetailTableAdapter.deletetrxndetail();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void getCustomerItemsSuggested() {
        collection_details.clear();

        //   item_list = CustomerItemsTableAdapter.getAllItemData(customer_id);
//        item_list = RouteItemsTableAdapter.getAllRouteItemData(customer_id);

        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        item_list.clear();
        if(cusData.getEnableSuggOrder().equals("Y")) {
            item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeWithSuggestedOrder(customer_id, payment_type);
            //ItemUOM=RouteItemsSelUOMTableAdapter.getUomForAllPrd();
            for (int i = 0; i < item_list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                model.setItm_name(item_list.get(i).getItm_name());
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                //   }
                if(item_list.get(i).getVatPerc().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                //model.setVatPercent(item_list.get(i).getVatPerc());

                //model.setCaseQty("0");
                //model.setPieceQty("0");
                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getItm_upc());
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));
                //model.setUomList(ItemUOM.);
                String H_Qty = SuggestedOrderReqTableAdapter.getHUomQty(item_list.get(i).getPrd_id());
                String L_Qty = SuggestedOrderReqTableAdapter.getLUomQty(item_list.get(i).getPrd_id());
                String H_Uom = SuggestedOrderReqTableAdapter.getHUom(item_list.get(i).getPrd_id());
                String L_Uom = SuggestedOrderReqTableAdapter.getLUom(item_list.get(i).getPrd_id());
                model.setCaseQty(H_Qty);
                model.setPieceQty(L_Qty);
                model.setSelectedHigherUom(H_Uom);
                model.setSelectedLowerUom(L_Uom);
                //model.setSelectedHigherUom("0");
                //model.setSelectedLowerUom("0");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setIndex(i);
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
                collection_details.add(model);
            }

        }

        item_list.clear();
        item_list = RouteItemsTableAdapter.getAllRouteItemDataWithPayTypeOrder(customer_id,payment_type);
        //ItemUOM=RouteItemsSelUOMTableAdapter.getUomForAllPrd();
        for (int i = 0; i < item_list.size(); i++) {
            if (!(checkIdExits(item_list.get(i).getPrd_id()))) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                model.setItm_name(item_list.get(i).getItm_name());
                model.setPrdCode(item_list.get(i).getPrd_code());
                model.setPrd_nameArabic(item_list.get(i).getPrd_nameArabic());
//                    if (item_list.get(i).getIsVat().equals("")) {
//                        model.setIsVatEnabled("Y");
//                    } else {
                model.setIsVatEnabled(item_list.get(i).getIsVat());
                //  }
                if(item_list.get(i).getVatPerc().equals("Y")) {
                    model.setVatPercent(item_list.get(i).getVatPerc());
                }
                else
                {
                    model.setVatPercent("0.00");
                }
                // model.setVatPercent(item_list.get(i).getVatPerc());
//                String H_Qty = SuggestedOrderReqTableAdapter.getHUomQty(item_list.get(i).getPrd_id());
//                String L_Qty = SuggestedOrderReqTableAdapter.getLUomQty(item_list.get(i).getPrd_id());
//                String H_Uom = SuggestedOrderReqTableAdapter.getHUom(item_list.get(i).getPrd_id());
//                String L_Uom = SuggestedOrderReqTableAdapter.getLUom(item_list.get(i).getPrd_id());
//                model.setCaseQty(H_Qty);
//                model.setPieceQty(L_Qty);
                model.setCaseQty("0");
                model.setPieceQty("0");
                model.setCld_itm_id(item_list.get(i).getPrd_id());
                model.setCasePrice(item_list.get(i).getCasePrice());
                model.setSortOrder(Integer.parseInt("0"));
                model.setUpc(item_list.get(i).getItm_upc());
                model.setCatId(item_list.get(i).getCatID());
                model.setSubCatID(item_list.get(i).getSubCatID());
                model.setIs_mus_sell_item(item_list.get(i).getIs_mus_sell_item());
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(item_list.get(i).getPrd_id(), item_list.get(i).getRcs_cus_ID(), payment_type));
                //model.setUomList(ItemUOM.);

                model.setSelectedHigherUom("0");
                model.setSelectedLowerUom("0");
                model.setCasePrice("0.00");
                model.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setIndex(i);
                model.setItmImage(item_list.get(i).getPrd_Image());
                model.setPrd_long_Desc(item_list.get(i).getPrd_item_long_desc());
                collection_details.add(model);
            }

        }
//        for (int i = 0; i < collection_details.size(); i++) {
//            collection_details.get(i).setIndex(i);
//        }
        etSearch.setText("");
        ivClear.setVisibility(View.INVISIBLE);
        priceCalculation();
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        collection_ItemsAdapter.notifyDataSetChanged();
        //  setCategorySpinner();
    }

    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
            if (list.size() > 0) {
                for (int i = 0; i < list.size(); i++) {
                    double lineTotal = 0.00;
                    try {
                        lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
                                (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()));
                    } catch (Exception ex) {

                    }
                    subTotal = subTotal + lineTotal;
                    if (list.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = 0.00;
                        try {
                            vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                        } catch (Exception ex) {

                        }
                        vatPercent = vatPercent + vat;
                    }
                }
            } else {
                for (int i = 0; i < collection_details.size(); i++) {
                    double lineTotal = 0.00;
                    try {


                        lineTotal = (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                                (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()));
                    } catch (Exception ex) {

                    }
                    //double lineTotal = 0.00;

                    subTotal = subTotal + lineTotal;
                    if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = 0.00;
                        try {


                            vat = (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal;
                        } catch (Exception ex) {

                        }


                        vatPercent = vatPercent + vat;
                    }
//            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
                }
//
            }


            tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//        tvSubTotal.setText(newVal);
            tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            tot.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            vatDisc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00) + " ");
            // stvTotalAmount=(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subTotal + vatPercent) + " ");
            tvTotalAmountValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvTotalAmountValue = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");


            tvexpecteddeldate.setText(expecteddate);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//                    Double vat = ((double) Variables.vat_percentage / 100) * (double) subTotal;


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

            tvexpecteddeldate = findViewById(R.id.tv_exp_date_value);
            tot = findViewById(R.id.tv_tot_val_collection_Detail);
            ivFilter = findViewById(R.id.iv_filter_collection_detail);
            ivDot = findViewById(R.id.iv_greendot_collection_detail);
            rl_title = albView.findViewById(R.id.rl_title);
//        rlPdf = albView.findViewById(R.id.rl_pdf);
//        cvPdf = albView.findViewById(R.id.cv_pdf);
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

            categoryAdapter = new SpinnerAdapter(CollectionDetailDraftActivity.this, categoryList);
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

            subCatAdapter = new SpinnerAdapter(CollectionDetailDraftActivity.this, subCatList);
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


            if (isPage.equals("addNew") || isPage.equals("edit") || isPage.equals("newedit") || isPage.equals("recent") || isPage.equals("suggestedOrder")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                btnProceed.setVisibility(View.VISIBLE);
                // btnEdit.setVisibility(View.VISIBLE);
            } else if (isPage.equals("newCollection")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.GONE);
                //   btnEdit.setVisibility(View.GONE);

            } else if (isPage.equals("draft")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request_Summary));
                //  ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.VISIBLE);
                //  btnEdit.setVisibility(View.GONE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //filter
//        setFilterByCategoryAdapterLayoutManager();
//        dl_filter.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);

    }

//    private void setFilterByCategoryAdapterLayoutManager() {
//        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
//        rvFilterByCategory.setLayoutManager(layoutManager);
//        filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists);
//        rvFilterByCategory.setAdapter(filterByCategoryAdapter);
//    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);

            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            //rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            collection_draftItemsAdapter = new CollectionDetailDraftAdapter(this, collection_details, isPage);
//        collection_ItemsAdapter = new CollectionDetailAdapter(collection_details, isPage);
            rvItems.setAdapter(collection_draftItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void clearData() {
        collection_details.clear();
        collection_ItemsAdapter.notifyDataSetChanged();
        //  setCategorySpinner();
    }
    private void clearDataAR() {
        item_list_AR.clear();
    }

    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {
                if (isPage.equals("newCollection")) {
                    FilterTableAdapter.clearAllFiltersForPage("collection");
                    TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    finish();
                } else if (isPage.equals("addNew")) {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    }
                } else {
                    if (isDataChangeInAddNew()) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_discard_changes), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
                    }
                }

            });

            btnProceed.setOnClickListener(view -> {
                etSearch.requestFocus();
//            if (!isDataChangeInAddNew()) {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
//            }
//            else {

                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                //   }

            });
            btnEdit.setOnClickListener(view -> {
//            etSearch.requestFocus();
//            if (!isDataChangeInAddNew()) {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.ok), "", "");
//            }
//            else {

                showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Edit");
                //}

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
                        if (isPage.equals("addNew")) {
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("newedit")) {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        } else if (isPage.equals("recent")) {
                            getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("suggestedOrder")) {
                            getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        }

                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        rvItems.scrollToPosition(0);
                        if (isPage.equals("addNew")) {
                            getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("newedit")) {
                            getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        } else if (isPage.equals("recent")) {
                            getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        } else if (isPage.equals("suggestedOrder")) {
                            getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                        }

                    }

                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
                i = 1;
                if (isPage.equals("addNew")) {
                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("newedit")) {
                    getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                } else if (isPage.equals("recent")) {
                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                } else if (isPage.equals("suggestedOrder")) {
                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), 1, "normal");
                }


            });


            //filter
//        ivFilter.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dl_filter.openDrawer(GravityCompat.END);
//            }
//
//        });
//        ivFilterClose.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                dl_filter.closeDrawer(GravityCompat.END);
//            }
//        });
//        tvClearAll.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                clearAllCategory();
//            }
//        });
//        tvApplyFilter.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                filteredData();
//                if(collection_details.size() > 0){
//                    tvNoData.setVisibility(View.GONE);
//                }
//                else
//                {
//                    tvNoData.setVisibility(View.VISIBLE);
//                }
//            }
//        });
            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage", "collection");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });

            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString());
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(position).getId(), "", etSearch.getText().toString(), 1, "normal");
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (isPage.equals("addNew")) {
                        getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("newedit")) {
                        getEditOrderRequestData(1, "normal", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                    } else if (isPage.equals("recent")) {
                        getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
                    } else if (isPage.equals("suggestedOrder")) {
                        getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId(), etSearch.getText().toString(), 1, "normal");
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
                                if (isPage.equals("addNew")) {
                                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
                                } else if (isPage.equals("newedit")) {
                                    getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "");
                                } else if (isPage.equals("recent")) {
                                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
                                } else if (isPage.equals("suggestedOrder")) {
                                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), "", i, "scroll");
                                }
                            }
                        } else if (etSearch.getText().toString().length() > 0) {
                            if (stopFunctionCall.equals("0")) {
                                progressFlag = "1";
                                i++;
                                if (isPage.equals("addNew")) {
                                    getCustomerDataAddNew(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                } else if (isPage.equals("newedit")) {
                                    getEditOrderRequestData(i, "scroll", categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                                } else if (isPage.equals("recent")) {
                                    getRecentOrdersFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                } else if (isPage.equals("suggestedOrder")) {
                                    getCustomerItemsSuggestedFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString(), i, "scroll");
                                }
                            }
                        }
                    }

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

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatID())) {
                    list.add(model);
                }
            }
        }
        collection_ItemsAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
       /* if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }*/
    }



//    private void clearAllCategory() {
//        for (int i = 0; i <filterBySubCategoryArrayLists.size(); i++) {
//            filterBySubCategoryArrayLists.get(i).setSelect(false);
//        }
//        for (int i = 0; i <filterByCategoryArrayLists.size(); i++) {
//            filterByCategoryArrayLists.get(i).setSelect(false);
//        }
//
//        filterByCategoryAdapter.notifyDataSetChanged();
//    }
//    private void getCategoryData(){
//        cat_list = CategoryTableAdapter.getAllCategoryItems();
//        for (int i = 0; i < cat_list.size(); i++) {
//            FilterByCategoryArrayList model = new FilterByCategoryArrayList();
//            model.setId(cat_list.get(i).getId());
//            model.setName(cat_list.get(i).getName());
//            model.setExpand(false);
//            model.setSelect(false);
//            filterByCategoryArrayLists.add(model);
//        }
//        filterByCategoryAdapter.notifyDataSetChanged();
//    }
//    private void getSubCategoryData(){
//        subCat_list = SubCategoryTableAdapter.getAllSubCategoryItems();
//        for (int i = 0; i < subCat_list.size(); i++) {
//            FilterBySubCategoryArrayList model = new FilterBySubCategoryArrayList();
//            model.setId(subCat_list.get(i).getId());
//            model.setName(subCat_list.get(i).getName());
//            model.setCatID(subCat_list.get(i).getCatID());
//            model.setSelect(false);
//            filterBySubCategoryArrayLists.add(model);
//        }
//        filterByCategoryAdapter.notifyDataSetChanged();
//    }

    @Override
    public void PlusPressed(int pos) {
//        reloadData(pos);
        try {
            int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(collection_details.get(pos).getCld_itm_id());

            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(collection_details.get(pos).getCaseQty());
                list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedLowerUom()));
                list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                model.add(list);
                TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);
            } else if (Double.parseDouble(collection_details.get(pos).getCaseQty()) > 0 || Double.parseDouble(collection_details.get(pos).getPieceQty()) > 0) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_itm_id(collection_details.get(pos).getCld_itm_id());
                list.setH_uom_price(collection_details.get(pos).getCasePrice());
                list.setL_uom_price(collection_details.get(pos).getPiecePrice());
                list.setH_uom_qty(collection_details.get(pos).getCaseQty());
                list.setL_uom_qty(collection_details.get(pos).getPieceQty());
                list.setH_uom_id(collection_details.get(pos).getSelectedHigherUom());
                list.setL_uom_id(collection_details.get(pos).getSelectedLowerUom());
                list.setH_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedHigherUom()));
                list.setL_uom_name(ItemsUOMTableAdapter.getUomNameFromID(collection_details.get(pos).getSelectedLowerUom()));
                list.setH_uom_upc(collection_details.get(pos).getHigherUpc());
                list.setL_uom_upc(collection_details.get(pos).getLowerUpc());
                list.setLineTotal(collection_details.get(pos).getLineTotal());
                list.setOdd_TotalQty(collection_details.get(pos).getOdd_TotalQty());
                list.setCatId(collection_details.get(pos).getCatId());
                list.setSubCatId(collection_details.get(pos).getSubCatID());
                list.setDiscount(0.00);
                list.setIsVatEnabled(collection_details.get(pos).getIsVatEnabled());
                list.setIs_mus_sell_item(collection_details.get(pos).getIs_mus_sell_item());
                if (collection_details.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));

                } else {
                    list.setVatPercent("0.00");
                }
                //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(pos).getCld_itm_id()));
                list.setUpc(collection_details.get(pos).getUpc());
                model.add(list);
                TemporaryOrderRequestTableAdapter.insertAllTempOrderRequest(model);

            }
            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void reloadData(int pos) {
        collection_ItemsAdapter.notifyItemChanged(pos);
    }


    @Override
    public void SaveData(String Comment, String isPage,String date,String pkey) {
        try {


//CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            //chmodel.setOrd_coll_remarks(Comment);
            //chmodel.setExpectedDate(date);
            String header_id = String.valueOf(SalesOrderHeaderTableAdapter.GetSalesHeaderID());
            int pKey = 0;
            SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
            SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
            item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
            CustomerDataModel cusData;
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CustomerpaymentType = cusData.getRcs_CusType();
            String TotalOrderAmount = "";
            String paytype = "";
            CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
                chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
                chmodel.setCus_id(item_header_list.get(i).getCus_id());
                chmodel.setOty_id(item_header_list.get(i).getOty_id());
                chmodel.setOrd_room_no(item_header_list.get(i).getOrd_room_no());
                chmodel.setOrd_coll_remarks(item_header_list.get(i).getOrd_coll_remarks());
                chmodel.setClr_id(item_header_list.get(i).getClr_id());
                chmodel.setRot_ID(item_header_list.get(i).getRot_ID());
                chmodel.setExpectedDate(item_header_list.get(i).getExpectedDate());
                chmodel.setUser_id(item_header_list.get(i).getUser_id());
                chmodel.setVoidFlag(item_header_list.get(i).getVoidFlag());
                chmodel.setMode(item_header_list.get(i).getMode());
                chmodel.setGeoCode(item_header_list.get(i).getGeoCode());
                chmodel.setGeoName(item_header_list.get(i).getGeoName());
//            chmodel.setVat(item_header_list.get(i).getVat());
//            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
//            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
                chmodel.setVat(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getVat())));
                chmodel.setSubTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
                chmodel.setTotalAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
                TotalOrderAmount = item_header_list.get(i).getTotalAmount();
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytype = item_header_list.get(i).getPayment_type();
                chmodel.setCreate_date_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                chmodel.setCollection_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
                chmodel.setCollection_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
                chmodel.setUpdate_status("N");
                chmodel.setCreate_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                chmodel.setCreated_by(LoginSharedPref.getUsrId());
                chmodel.setStatus("Y");
                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setType(item_header_list.get(i).getType());
                chmodel.setLpoNumber("");

            }
            pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            NewCollectionHeaderTableAdapter.Remove(pkey);
            RouteTableAdapter.UpdateOrdSequence();
            if (pKey > 0) {
                ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
                long headerkey = SalesOrderHeaderTableAdapter.GetSalesHeaderID(header_id);
                item_list_new.clear();
                item_list_new = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
                for (int i = 0; i < item_list_new.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list_new.get(i).getCld_itm_id());
                    list.setCasePrice(item_list_new.get(i).getH_uom_price());
                    list.setType("OR");
                    list.setPiecePrice(item_list_new.get(i).getL_uom_price());
                    list.setCaseQty(item_list_new.get(i).getH_uom_qty());
                    list.setPieceQty(item_list_new.get(i).getL_uom_qty());
//                list.setLineTotal(item_list_new.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list_new.get(i).getLineTotal())));
                    list.setOdd_TotalQty(item_list_new.get(i).getOdd_TotalQty());
                    String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                    if (enabled.equals("Y")) {
                        list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, item_list_new.get(i).getCld_itm_id()));

                    } else {
                        list.setVatPercent("0.00");
                    }
                    // list.setVatPercent(item_list_new.get(i).getVatPercent());
                    list.setDiscount(0.00);
                    list.setSelectedHigherUom(item_list_new.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list_new.get(i).getL_uom_id());
                    list.setHigherUpc(item_list_new.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list_new.get(i).getL_uom_upc());
                    list.setHigherSpclPriceId(item_list_new.get(i).getHigherSpclPriceId());
                    list.setLowerSpclPriceId(item_list_new.get(i).getLowerSpclPriceId());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getH_uom_id()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getL_uom_id()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getH_uom_id()));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(item_list_new.get(i).getCld_itm_id(), item_list_new.get(i).getL_uom_id()));
                    model.add(list);
                }


                NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

//            if(cusData.getRcs_CusType().equals("CR"))
//            {
//                CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//            }
                if (paytype.equals("CR")) {

                    // CusOrderAmtTableAdapter.updateOrderAmount(customer_id,Double.parseDouble(TotalOrderAmount));
                    CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));

                    CusOrderAmtTableAdapter.updateQuotationAmountReduce(customer_id, Double.parseDouble(TotalOrderAmount));

                }

                SalesOrderHeaderTableAdapter.deletetrxnhdr();
                SalesOrderDetailTableAdapter.deletetrxndetail();
                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();
                //Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_share))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag("share")
                            .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                    // finish();
                } else {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_Print))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag("share")
                            .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                            .setListener(this)
                            .isCancelable(false)
                            .show();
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

    private void getCustomerDataAR() {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays) {

        boolean exceeded = false;
        //String sDate1="31/12/1998";
        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy",Locale.US);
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
        } else {
            return exceeded;
        }
    }

    private double getTotalBalance() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    private double getTotalBalancepdc() {
        if (item_list_ARWithAllStatus.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
                total =  Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    private double getTotalOrderAmt() {

        double total = 0.000;
        // total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total= CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);

        String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
        return Double.parseDouble(strTotal);

    }

//    public void onActivityResult(int requestCode, int resultCode, Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//        if (requestCode == 2) {
//            if(resultCode == RESULT_OK) {
//                try {
//                String Comment, isPage, date, pKey,transactionId,collectionNumber1,customerId;
//                String Index;
//                Comment = data.getStringExtra("Comment");
//                isPage = data.getStringExtra("isPage");
//                date = data.getStringExtra("date");
//                transactionId = data.getStringExtra("transaction_id");
//                collectionNumber1 = data.getStringExtra("collectionNumber");
//                customerId = data.getStringExtra("customer_id");
//                called = 1;
//                Bitmap signatureBitmap = null;
//                byte[] byteArray = data.getByteArrayExtra("signature");
//                if (byteArray != null) {
//                    signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
//                    // Now you have the signature bitmap to use in this activity
//                    // Do whatever you want with the signatureBitmap
//                }else {
//
//                }
//
//                saveToDb(Comment, isPage, date,signatureBitmap,transactionId,collectionNumber1,customerId);
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                }
//            }
//        }
//    }


    private void saveToDb(String Comment, String isPage, String date,Bitmap img,String transactionId,String collectionNumber1,String customerId){
        try {
            String TotalOrderAmount = NewCollectionHeaderTableAdapter.getCollectionamt(collectionNumber1);
            String Orderupdatestatus = "N";
            if (NewCollectionHeaderTableAdapter.DataexistCollectionnumber(collectionNumber1)) {
                Orderupdatestatus = "Y";
            }
            String image;
            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                if (byteArray2.length > 0) {
                    String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                    image = encoded2;
                } else {
                    image = "";
                }

            } else {
                image = "";
            }

            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(date);
            model2.setFromFormat(DateTimeModel.DD_MM_YYYY3);
            model2.setToFormat(DateTimeModel.DD_MMM_YYYY_1);
            String date1 = DateTimeUtils.parseTwoDateFormats(model2);

            NewCollectionHeaderTableAdapter.updateDrafttoorder(Orderupdatestatus, collectionNumber1, transactionId, Comment, date1, image);


            CusOrderAmtTableAdapter.updateOrderAmount(customerId, Double.parseDouble(TotalOrderAmount));

            CusOrderAmtTableAdapter.updateQuotationAmountReduce(customerId, Double.parseDouble(TotalOrderAmount));
            TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();


            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                new CustomAlertDialogOld.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                        .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_share))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .setTag("share")
                        .setSupplementValues(new String[]{String.valueOf(headId), customer_id})
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            } else {
                new CustomAlertDialogOld.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                        .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_Print))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .setTag("share")
                        .setSupplementValues(new String[]{String.valueOf(headId), customer_id})
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }


            progressBar.dismiss();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                FilterTableAdapter.clearAllFiltersForPage("collection");
                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                PriceChangeTempTableAdapter.deletePriceChangeTable();
                finish();
            }
            if (String.valueOf(tag).equals("share")) {
                String[] sup = (String[]) supplementaryValues;
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    Intent intent = new Intent(CollectionDetailDraftActivity.this, PdfCreatorActivity.class);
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
            }
            if (String.valueOf(tag).equals("norpprinter")) {
                finish();
            } else if (String.valueOf(tag).equals("proceed")) {

                boolean minvalueallowed = true;
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                if (Double.parseDouble(cusData.getRcs_MinInvoiceValue()) == 0.00) {
                    minvalueallowed = false;
                } else {
                    minvalueallowed = true;
                }
                String TotalOrderAmount = NewCollectionHeaderTableAdapter.getCollectionamt(collectionNumber);
                if (Double.parseDouble(cusData.getRcs_MinInvoiceValue()) > Double.parseDouble(TotalOrderAmount) && minvalueallowed) {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Minimum_Order_value_doesnot_achived))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag(null)
                            .setSupplementValues(null)
                            .setListener(this)
                            .isCancelable(false)
                            .show();

                } else {
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("order"),Context.RECEIVER_NOT_EXPORTED);

                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("order"));

                    }


                    Intent intent = new Intent(CollectionDetailDraftActivity.this, OrderRequestDraftConfirmationActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", collectionNumber);
                    intent.putExtra("expecteddate", expecteddate);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", "D");
                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "NP");
                    startActivity(intent);
//                    startActivityForResult(intent,2);


//                String Orderupdatestatus = "N";
//                if (NewCollectionHeaderTableAdapter.DataexistCollectionnumber(collectionNumber)) {
//                    Orderupdatestatus = "Y";
//                }
//                NewCollectionHeaderTableAdapter.updateDrafttoorder(Orderupdatestatus, collectionNumber, transaction_id);
//
//
//                CusOrderAmtTableAdapter.updateOrderAmountReduce(customer_id, Double.parseDouble(TotalOrderAmount));
//
//                CusOrderAmtTableAdapter.updateQuotationAmountReduce(customer_id, Double.parseDouble(TotalOrderAmount));
//                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
//
//
//                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
//                    new CustomAlertDialog.Builder()
//                            .with(this)
//                            .setTitle("")
//                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_share))
//                            .setPositiveButtonText(getResources().getString(R.string.yes))
//                            .setNegativeButtonText(getResources().getString(R.string.no))
//                            .setTag("share")
//                            .setSupplementValues(new String[]{String.valueOf(headId), customer_id})
//                            .setListener(this)
//                            .isCancelable(false)
//                            .show();
//                } else {
//                    new CustomAlertDialog.Builder()
//                            .with(this)
//                            .setTitle("")
//                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
//                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_Print))
//                            .setPositiveButtonText(getResources().getString(R.string.yes))
//                            .setNegativeButtonText(getResources().getString(R.string.no))
//                            .setTag("share")
//                            .setSupplementValues(new String[]{String.valueOf(headId), customer_id})
//                            .setListener(this)
//                            .isCancelable(false)
//                            .show();
//                }


//                progressBar.dismiss();
                    ////////////////////////////////////////////

                }

            } else if (String.valueOf(tag).equals("Edit")) {
                Intent intent = new Intent(CollectionDetailDraftActivity.this, CollectionDetailActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("isPage", isPage);
                intent.putExtra("clrID", clrID);
                intent.putExtra("pKey", headId);
                intent.putExtra("collectionNumber", collectionNumber);
                intent.putExtra("comments", comments);
                intent.putExtra("typee", "typee");
                intent.putExtra("payment_type", payment_type);
                startActivity(intent);
                finish();


            } else if (String.valueOf(tag).equals("proceed_Draft")) {
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                //String creditlimitamt= cusData.getCus_TotalCreditLimit();
                //String usedcreditlimitamt= cusData.getCus_UsedCreditLimit();
                //String orderamt=tvTotalAmount.getText().toString().trim();
                double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                double usedcreditlimit = 0;//
                //double usedcreditlimit= Double.parseDouble(cusData.getRcs_TotalCreditLimit());
                //String number  = tvTotalAmountValue.getText().toString().trim().replaceAll("[^0-9]", "");
                String number = stvTotalAmountValue.trim();
                double orderamt = Double.parseDouble(number);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                usedcreditlimit = getTotalBalance();
                //double usedordercreditlimit=Double.parseDouble(cusData.getUsed_order_credit_amt());
                double pdcamount = getTotalBalancepdc();
                usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
                boolean DaysExceed = false;
                //creditlimitdays=1;


                if (payment_type.equals("CR") || payment_type.equals("TC")) {
                    if (CheckDueDays(creditlimitdays)) {
                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditDays");
                        bundle.putString("orderType", "D");
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }

                    if (creditlimit < usedcreditlimit + orderamt) {
                        CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customer_id);
                        bundle.putString("feature_name", "CreditLimit");
                        bundle.putString("orderType", "D");
                        creditDialog.setArguments(bundle);
                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                        return;
                    }
                }

            /*
            ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("isPage", isPage);
            if (isPage.equals("edit")) {
                Log.d("rem", comments);
                bundle.putString("remarks", comments);
            }
            confirmDialog.setArguments(bundle);
            confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            */
                /////////////////////////////////////////////
                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                progressBar.setCancelable(false);
                progressBar.show();
                long pKey = 0;
                SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
                chmodel.setTransaction_id(transaction_id);

                chmodel.setCus_id(customer_id);
////        chmodel.setOty_id(otyID);
//        if (isPage.equals("collection")) {
//            chmodel.setClr_id(clrID);
//        } else {
//            chmodel.setClr_id("0");
//        }
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setOrd_coll_remarks("");//Comment
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setSubTotal(stvSubTotal.trim());
                chmodel.setVat(stvVat.trim());
                chmodel.setTotalAmount(stvTotalAmountValue.trim());
                chmodel.setType("D");
                //chmodel.setExpectedDate(date);
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }
                chmodel.setPayment_type(payment_type);
                if ((isPage.equals("edit")) || (isPage.equals("draft"))) {
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                    SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                }
//        if ((isPage.equals("recent"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//        }

                pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);
                //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
                //        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS) + "-" + pKey;

                if (pKey > 0) {
                    //  SalesOrderHeaderTableAdapter.updateCollectionNumber(pKey, orderNumber);
                    ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
                    for (int i = 0; i < collection_details.size(); i++) {
                        if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                            SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                            list.setCld_clr_id(String.valueOf(pKey));
                            list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                            list.setH_uom_price(collection_details.get(i).getCasePrice());
                            list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                            list.setH_uom_qty(collection_details.get(i).getCaseQty());
                            list.setL_uom_qty(collection_details.get(i).getPieceQty());
                            list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                            list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                            list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                            list.setL_uom_upc(collection_details.get(i).getLowerUpc());
                            list.setLineTotal(collection_details.get(i).getLineTotal());
                            list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                            list.setCatId(collection_details.get(i).getCatId());
                            list.setSubCatId(collection_details.get(i).getSubCatID());
                            list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                            list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                            list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedHigherUom()));
                            list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(collection_details.get(i).getCld_itm_id(), collection_details.get(i).getSelectedLowerUom()));
                            list.setDiscount(0.00);
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                            if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                                list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                            } else {
                                list.setVatPercent("0.00");
                            }
//                        Log.d("lineTotal",collection_details.get(i).getLineTotal());
                            list.setUpc(collection_details.get(i).getUpc());
                            model.add(list);
                        }
                    }
                    SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Order Request data");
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
                        logFile.generateKeyValueLog("Remark", "");//Comment
                        logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                        logFile.generateKeyValueLog("Vat", stvVat.trim());
                        logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < collection_details.size(); i++) {
                            if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                                String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                        collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                        collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                                logFile.generateValueLog(value);
                            }
                        }
                    }

                    AssignmentQtyTableAdapter.deletetempAssignmentData();
                    LineItemDiscTableAdapter.deletePromoRangeData();


                    //getPromotiondata();
                    if (cusData.getIs_order_promo().toString().equals("Y")) {
                        Intent intent = new Intent(CollectionDetailDraftActivity.this, PromotionListActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("routeType", "OR");
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("Type", "D");
                        intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                        if (isPage.equals("edit")) {
                            Log.d("rem", comments);
                            intent.putExtra("remarks", comments);
                        }
                        startActivity(intent);
                        finish();
                    } else {
                        ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("isPage", isPage);
                        if (isPage.equals("edit")) {
                            //Log.d("rem", comments);
                            bundle.putString("remarks", comments);
                        }
                        bundle.putString("List", "NP");//No promotion
                        confirmDialog.setArguments(bundle);
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


                    }
                    /////////////////////////////


                }

                progressBar.dismiss();
                ////////////////////////////////////////////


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

        } else if (String.valueOf(tag).equals("proceed")) {

        }
        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    public void getNewCollectionDetailData() {
        try {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
            list = NewCollectionDetailTableAdapter.getNewCollectionDetails(clrID, customer_id);
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
                model.setCaseQty(list.get(i).getCaseQty());
                model.setPieceQty(list.get(i).getPieceQty());
                model.setCasePrice(list.get(i).getCasePrice());
                model.setPiecePrice(list.get(i).getPiecePrice());
                model.setUpc(list.get(i).getUpc());
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setIs_mus_sell_item(list.get(i).getIs_mus_sell_item());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
//            if(enabled.equals("")){
//                model.setIsVatEnabled("Y");
//            }
//            else {
                model.setIsVatEnabled(enabled);
                // }
                //model.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,list.get(i).getCld_itm_id()));
                if (enabled.equals("Y")) {
                    model.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                } else {
                    model.setVatPercent("0.00");
                }


                model.setCatId(list.get(i).getCatId());
                model.setSubCatID(list.get(i).getSubCatID());
                collection_details.add(model);
            }
            priceCalculation();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_ItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //  setCategorySpinner();
    }

    public void getCollectionDetailData() {
        try {

            collection_details.addAll(CollectionDetailTableAdapter.getCollectionDetails(clrID));
            for (int i = 0; i < collection_details.size(); i++) {
                // collection_details.get(i).setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, collection_details.get(i).getCld_itm_id()));
                collection_details.get(i).setItm_name(RouteItemsTableAdapter.getSingleItemName(collection_details.get(i).getCld_itm_id()));

                //collection_details.get(i).setSortOrder(Integer.parseInt(CustomerItemsTableAdapter.getSingleItemSortOrder(customer_id, collection_details.get(i).getCld_itm_id())));
                collection_details.get(i).setSortOrder(Integer.parseInt("0"));
            }
            Collections.sort(collection_details, new Comparator<CollectionReqDetailsDataModel>() {
                @Override
                public int compare(CollectionReqDetailsDataModel lhs, CollectionReqDetailsDataModel rhs) {
                    return lhs.getSortOrder() - rhs.getSortOrder();
                }
            });

            for (int i = 0; i < collection_details.size(); i++) {
                collection_details.get(i).setIndex(i);
            }

            collection_ItemsAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //   setCategorySpinner();
    }

    public Boolean isDataChangeInAddNew() {
//        for (int i = 0; i < collection_details.size(); i++) {
//            if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
//                return true;
//            }
//        }
//        return false;

        ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
        if(list.size()>0) {
            for (int i = 0; i < list.size(); i++) {
                if (!((list.get(i).getH_uom_qty().equals("0")) & (list.get(i).getL_uom_qty().equals("0")))) {
                    return true;
                }
            }
            return false;
        }
        else {
            for (int i = 0; i < collection_details.size(); i++) {
                if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                    return true;
                }
            }
            return false;
        }
    }

    public Boolean isDataChangeInCollection() {
        for (int i = 0; i < collection_details.size(); i++) {
            if (!collection_details.get(i).getQty().equals(collection_details.get(i).getReqQty())) {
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(CollectionDetailDraftActivity.this)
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
                                    CollectionDetailDraftActivity.this, 1000);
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

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void ContinueCollectionDetail(String cus_id,String key,String pass,String overridetype,String orderType,String overridetypenew) {
        try {

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            //String creditlimitamt= cusData.getCus_TotalCreditLimit();
            //String usedcreditlimitamt= cusData.getCus_UsedCreditLimit();
            //String orderamt=tvTotalAmount.getText().toString().trim();
            double creditlimit = Double.parseDouble(cusData.getRcs_TotalCreditLimit());
            double usedcreditlimit = 0;//
            //double usedcreditlimit= Double.parseDouble(cusData.getRcs_TotalCreditLimit());
            //String number  = tvTotalAmountValue.getText().toString().trim().replaceAll("[^0-9]", "");
            String number = stvTotalAmountValue.trim();
            double orderamt = Double.parseDouble(number);
            long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
            usedcreditlimit = getTotalBalance();
            double usedordercreditlimit = Double.parseDouble(cusData.getUsed_order_credit_amt());
            double pdcamount = getTotalBalancepdc();
            usedcreditlimit = usedcreditlimit + usedordercreditlimit + pdcamount;
            boolean DaysExceed = false;
            //creditlimitdays=1;


            if (overridetype.equals("CreditDays")) {
                SalesOrderHeaderTableAdapter.updateCreditDaysOverrideData(key, pass, overridetype,"");
                if (creditlimit < usedcreditlimit + orderamt) {
                    CustomerCreditDialogFragment creditDialog = new CustomerCreditDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("feature_name", "CreditLimit");
                    bundle.putString("orderType", orderType);
                    creditDialog.setArguments(bundle);
                    creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                    return;
                }
            } else {
                SalesOrderHeaderTableAdapter.updateCreditlimitOverrideData(key, pass, overridetype,"");
            }


            checkLocationPermission();
            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

            progressBar.setCancelable(false);
            progressBar.show();
            long pKey = 0;
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
            chmodel.setTransaction_id(transaction_id);

            chmodel.setCus_id(customer_id);
////        chmodel.setOty_id(otyID);
//        if (isPage.equals("collection")) {
//            chmodel.setClr_id(clrID);
//        } else {
//            chmodel.setClr_id("0");
//        }
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            //chmodel.setKey(key);
            //chmodel.setPass(pass);
            //chmodel.setOverridetype(overridetype);
            chmodel.setOrd_coll_remarks("");//Comment
            chmodel.setGeoCode(geoData.getLatLong());
            chmodel.setGeoName(geoData.getAddress());
            chmodel.setSubTotal(stvSubTotal.trim());
            chmodel.setVat(stvVat.trim());
            chmodel.setTotalAmount(stvTotalAmountValue.trim());
            chmodel.setPayment_type(payment_type);
            //chmodel.setExpectedDate(date);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            if ((isPage.equals("edit")) || (isPage.equals("draft"))) {
                SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
                SalesOrderHeaderTableAdapter.deleteCollection(Integer.parseInt(headId));
            }
//        if ((isPage.equals("recent"))){
//            NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//            NewCollectionDetailTableAdapter.deleteCollection(Integer.parseInt(headIdRecent));
//        }

            pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
            //        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;

            if (pKey > 0) {
                //SalesOrderHeaderTableAdapter.updateCollectionNumber(pKey, orderNumber);
                ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
                for (int i = 0; i < collection_details.size(); i++) {
                    if (!((collection_details.get(i).getCaseQty().equals("0")) & (collection_details.get(i).getPieceQty().equals("0")))) {
                        SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                        list.setCld_clr_id(String.valueOf(pKey));
                        list.setCld_itm_id(collection_details.get(i).getCld_itm_id());
//                    list.setPrice(collection_details.get(i).getPrice());
                        list.setH_uom_price(collection_details.get(i).getCasePrice());
                        list.setL_uom_price(collection_details.get(i).getPiecePrice());
//                    list.setQty(collection_details.get(i).getQty());
                        list.setH_uom_qty(collection_details.get(i).getCaseQty());
                        list.setL_uom_qty(collection_details.get(i).getPieceQty());
                        list.setH_uom_id(collection_details.get(i).getSelectedHigherUom());
                        list.setL_uom_id(collection_details.get(i).getSelectedLowerUom());
                        list.setH_uom_upc(collection_details.get(i).getHigherUpc());
                        list.setL_uom_upc(collection_details.get(i).getLowerUpc());
                        list.setLineTotal(collection_details.get(i).getLineTotal());
                        list.setOdd_TotalQty(collection_details.get(i).getOdd_TotalQty());
                        list.setCatId(collection_details.get(i).getCatId());
                        list.setSubCatId(collection_details.get(i).getSubCatID());
                        list.setDiscount(0.00);
                        //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id,collection_details.get(i).getCld_itm_id()));
                        if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                            list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, collection_details.get(i).getCld_itm_id()));
                        } else {
                            list.setVatPercent("0.00");
                        }
                        //list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id,collection_details.get(i).getCld_itm_id()));

                        Log.d("lineTotal", collection_details.get(i).getLineTotal());
                        list.setUpc(collection_details.get(i).getUpc());
                        model.add(list);
                    }
                }
                SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
                if (logFile != null) {
                    logFile.generateHeadLineLog("Order Request data");
                    //        logFile.generateKeyValueLog("OrderNumber", orderNumber);
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
//                logFile.generateKeyValueLog("OrderTypeID", otyID);
//                if (isPage.equals("collection")) {
//                    logFile.generateKeyValueLog("ClrID", clrID);
//                } else {
//                    logFile.generateKeyValueLog("ClrID", "0");
//                }
//                logFile.generateKeyValueLog("RoomNumber/Staff", etRoomNo.getText().toString().trim());
                    logFile.generateKeyValueLog("Remark", "");//Comment
                    logFile.generateKeyValueLog("Subtotal", stvSubTotal.trim());
                    logFile.generateKeyValueLog("Vat", stvVat.trim());
                    logFile.generateKeyValueLog("Total", stvTotalAmountValue.trim());
                    logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                    logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                    logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                    logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                    logFile.generateKeyValueLog("Status", "success");

                    String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty";
                    logFile.generateValueLog(head);
                    for (int i = 0; i < collection_details.size(); i++) {
                        if ((!(collection_details.get(i).getCaseQty().equals("0")) || !(collection_details.get(i).getPieceQty().equals("0")))) {
                            String value = " " + collection_details.get(i).getCld_itm_id() + "    " +
                                    collection_details.get(i).getCasePrice() + "    " + collection_details.get(i).getPiecePrice() + "    " +
                                    collection_details.get(i).getCaseQty() + "    " + collection_details.get(i).getPieceQty();
                            logFile.generateValueLog(value);
                        }
                    }
                }

                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();

                //getPromotiondata();
                if (cusData.getIs_order_promo().toString().equals("Y")) {
                    Intent intent = new Intent(CollectionDetailDraftActivity.this, PromotionListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("header_id", String.valueOf(pKey));
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("routeType", "OR");
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("Type", orderType);
                    intent.putExtra("is_order_promo", cusData.getIs_order_promo().toString());
                    if (isPage.equals("edit")) {
                        Log.d("rem", comments);
                        intent.putExtra("remarks", comments);
                    }
                    startActivity(intent);
                    finish();
                } else {
//
//                Intent intent = new Intent(CollectionDetailDraftActivity.this, OrderRequestConfirmationActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("header_id", String.valueOf(pKey));
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("Type", Type);
//                if (isPage.equals("edit")) {
//                    intent.putExtra("remarks", comments);
//                }
//                intent.putExtra("List", "NP");
//                startActivity(intent);
//                startActivityForResult(intent,1);


                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("isPage", isPage);
                    if (isPage.equals("edit")) {
                        //Log.d("rem", comments);
                        bundle.putString("remarks", comments);
                    }
                    bundle.putString("List", "NP");  //NO PROMOTION
                    confirmDialog.setArguments(bundle);
                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");

                }
                /////////////////////////////


            }

            progressBar.dismiss();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        ////////////////////////////////////////////

    }

    private void getPromotiondata() {

        pomotionList.clear();
        //is_order_promo
        if( cusData.getIs_order_promo().toString().equals("N")) {
        }
        else
        {
            pomotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));
            for (int i = 0; i < pomotionList.size(); i++) {
                String prmID = pomotionList.get(i).getPrmId();
                String promoQual = pomotionList.get(i).getPromoQualID();
                String promoAssign = pomotionList.get(i).getPromoAssignID();
                PromoQualList.clear();
                //if(routeType.equals("OR")) {
                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemOrder(customer_id,promoQual));
                //}
                //else
                //{
                //    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(promoQual));
                //}
                pomotionList.get(i).setPromoQualification(PromoQualList);
                PromoAssignList.clear();
                //               if(routeType.equals("OR")) {
                PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemOrder(customer_id,promoQual));
//                }
//                else
//                {
//                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(promoQual));
//                }
                pomotionList.get(i).setPromoAssignment(PromoAssignList);
                PromoRangeList.clear();
                PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                pomotionList.get(i).setPromoRange(PromoRangeList);

            }
        }
    }

    @Override
    public void callPopup(int pos) {
        try {
            Intent intent = new Intent(this, PriceChangeActivity.class);
            intent.putExtra("itemId", collection_details.get(pos).getCld_itm_id());
            intent.putExtra("itemCode", collection_details.get(pos).getPrdCode());
            intent.putExtra("item_image", collection_details.get(pos).getItmImage());
            intent.putExtra("itemName", collection_details.get(pos).getItm_name());
            intent.putExtra("cusId", customer_id);
            intent.putExtra("payType", payment_type);
            intent.putExtra("higherPrice", collection_details.get(pos).getCasePrice());
            intent.putExtra("lowerPrice", collection_details.get(pos).getPiecePrice());
            intent.putExtra("fromPage", "order");
            this.startActivity(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


//    @Override
//    public void callPopupPromotion(int pos) {
//        pomotionList.clear();
//        pomotionList.addAll(PromotionTableAdapter.GetAllPromotionsWithqualificationitemexist(customer_id,collection_details.get(pos).getCld_itm_id()));
//        if(pomotionList.size()>0) {
//            Intent intent = new Intent(this, PromotionListItemActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("header_id", "0");
//            intent.putExtra("isPage", isPage);
//            intent.putExtra("routeType", "OR");
//            intent.putExtra("trans_id", transaction_id);
//            intent.putExtra("prd_code", collection_details.get(pos).getPrdCode());
//            intent.putExtra("prd_id", collection_details.get(pos).getCld_itm_id());
//            intent.putExtra("payment_type", payment_type);
//            intent.putExtra("promotion_count", String.valueOf(pomotionList.size()));
//            intent.putExtra("is_order_promo", "Y");
//            if (isPage.equals("edit")) {
//                Log.d("rem", comments);
//                intent.putExtra("remarks", comments);
//            }
//            this.startActivity(intent);
//        }
//    }
}