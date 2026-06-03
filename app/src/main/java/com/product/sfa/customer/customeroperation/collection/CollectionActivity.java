package com.product.sfa.customer.customeroperation.collection;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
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
import com.product.sfa.CashTypeFragment;
import com.product.sfa.CustomerTypeFragment;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.OptionsFragmentListener;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.PriceChangeApprovalOrderStatusTableAdapter;
import com.product.sfa.customer.customeroperation.collection.ourOfStock.OrderOutOfStockItemsActivity;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrderHomeModel;
import com.product.sfa.customer.customeroperation.collection.recentorders.RecentOrdersHomeActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;

import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.RecentOrdersCusPHP;
import static com.product.sfa.utils.volley.Constants.RecentOrdersCusTag;
import static com.product.sfa.utils.volley.Constants.RecentOrdersRequestCusKeys;
import static com.product.sfa.utils.volley.Constants.suggestedOrReqJson;
import static com.product.sfa.utils.volley.Constants.suggestedOrReqPHP;
import static com.product.sfa.utils.volley.Constants.suggestedOrReqRequestKeys;
import static com.product.sfa.utils.volley.Constants.suggestedOrReqTag;
import static com.product.sfa.utils.volley.Constants.voidDraftReqKeys;
import static com.product.sfa.utils.volley.Constants.voidDraftReqTag;

public class CollectionActivity extends AppCompact implements CollectionListener, OptionsFragmentListener,
        CustomAlertDialogOld.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    private ArrayList<CollectionHeaderDataModel> collection_list = new ArrayList<>();
    private ArrayList<CollectionHeaderDataModel> newCollection_list = new ArrayList<>();
    private ArrayList<CollectionHeaderDataModel> draft_list = new ArrayList<>();
    private RecyclerView rvAddRequest, rvNewCollectionHead,rvDrafts;
    ImageView ivBack;
    TextView tvActivityTitle, tvAddNew, tvCollectionRequest, tvCollectionCount, tv_Drafts_count, tvNewCollectionCount, tvRecent;
    RelativeLayout rl_title, relAddNew,relSuggested, relRecent,rlBack,rl_Drafts,relSample,relOutOfStock;
    View albView;
    String clrID, remarks, collectionNumber;
    private CollectionAdapter collection_adapter;
    private CollectionAdapter newCollection_adapter;
    private CollectionDraftAdapter draft_adapter;
    String customer_id, transaction_id,payment_type;
    private LogFile logFile;
    CustomerDataModel cusData,cusCreditPercentage;
    private long mLastClickTime = 0;
    String orderNumber;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    public ProgressBar progressBar;
    int key = 0;
    String orderRequestValues="";

    private ArrayList<RecentOrderHomeModel> recent_list = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            NewCollectionHeaderTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CollectionHeaderTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SuggestedOrderReqTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            RouteTableAdapter.init(this);
            RecentOrdersTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            PriceChangeTempOrderTableAdapter.init(this);
            PriceChangeApprovalOrderStatusTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_collection);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
//        fontSizeAssign(screenTextSize);
            listeners();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            getCustomerARDataFromDB(customer_id);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getPrevious() {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + RecentOrdersCusPHP)
                .setListener(this)
                .setKeys(RecentOrdersRequestCusKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(),
                        customer_id
                })
                .setTag(RecentOrdersCusTag)
                .setLogfile(true)
                .setFullResponsePrint(false)
                .start();
    }



    @Override
    protected void onResume() {
        try {
            relAddNew.setEnabled(true);
            // relRecent.setEnabled(true);
            orderRequestValues = CustomerTableAdapter.getOrderRequestValues(customer_id);
            if (orderRequestValues.contains("RPO")) {
                recent_list.addAll(RecentOrdersTableAdapter.getAllRecentHeaderDataNew(customer_id));
                if (recent_list.size() == 0) {
                    getPrevious();
//                relRecent.setEnabled(false);
//                relRecent.setAlpha(0.5f);
                    relRecent.setVisibility(View.GONE);
                } else {
//                relRecent.setEnabled(true);
//                relRecent.setAlpha(1.0f);
                    relRecent.setVisibility(View.VISIBLE);

                }
            } else {
                relRecent.setVisibility(View.GONE);

            }
            callSuggestedOrderReqItems();
            if (orderRequestValues.contains("FCO")) {
                if (key == 0) {
//                relSuggested.setEnabled(false);
//                relSuggested.setAlpha(0.5f);
                    // relSuggested.setOnClickListener(null);
                    relSuggested.setVisibility(View.GONE);
                } else {
//                relSuggested.setEnabled(true);
//                relSuggested.setAlpha(1.0f);
                    relSuggested.setVisibility(View.VISIBLE);

                }
            } else {
                relSuggested.setVisibility(View.GONE);

            }
            // relSuggested.setEnabled(true);
            getNewCollectiondata();
            if (orderRequestValues.contains("OOS"))
                relOutOfStock.setVisibility(View.VISIBLE);
            else
                relOutOfStock.setVisibility(View.GONE);
            super.onResume();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        payment_type = savedInstanceState.getString("payment_type");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);
    }

    @Override
    public void onBackPressed() {
        finish();
    }



    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvAddNew = findViewById(R.id.tv_add_new);
            tvRecent = findViewById(R.id.tv_recent);
            tvCollectionRequest = findViewById(R.id.tv_collection_request);
            tvCollectionCount = findViewById(R.id.tv_collection_request_count);
            tv_Drafts_count = findViewById(R.id.tv_Drafts_count);
            rl_title = albView.findViewById(R.id.rl_title);
            rvNewCollectionHead = findViewById(R.id.rv_new_collection);
            tvNewCollectionCount = findViewById(R.id.tv_new_collection_request_count);
            relAddNew = findViewById(R.id.rl_add_activity);
            relSuggested = findViewById(R.id.rl_Suggested_order_activity);
            rl_Drafts = findViewById(R.id.rl_Drafts);
            rvAddRequest = findViewById(R.id.rv_add_activity);
            rvDrafts = findViewById(R.id.rv_Drafts);
            relRecent = findViewById(R.id.rl_recent_activity);
            relSample = findViewById(R.id.rl_free_sample_order_activity);
            relOutOfStock = findViewById(R.id.rl_out_of_stock_order_activity);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

//    private void fontSizeAssign(float i) {
//        tvActivityTitle.setTextSize(i + 2);
//        tvAddNew.setTextSize(i + 2);
//        tvRecent.setTextSize(i + 2);
//        tvCollectionRequest.setTextSize(i);
//        tvCollectionCount.setTextSize(i);
//    }

    private void initValuesToViews() {
        try {
            String name;
            if (languageManager.getLang().equals("en")) {

                name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("1");
            } else {
                name = CustomerTransactionMasterTableAdapter.getTRN_Arabic_NameFromId("1");
            }
            tvActivityTitle.setText(name);

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            Log.d("enable forecast Order", cusData.getEnableSuggestedOrd());
//        if (cusData.getEnableSuggestedOrd().equals("N"))
//            relSuggested.setVisibility(View.GONE);

            orderRequestValues = CustomerTableAdapter.getOrderRequestValues(customer_id);

            if (!orderRequestValues.contains("FCO"))
                relSuggested.setVisibility(View.GONE);

            if (cusData.getEnableQuotation().equals("N")) {
                rl_Drafts.setVisibility(View.GONE);
                rvDrafts.setVisibility(View.GONE);
            }
//        if (cusData.getRcs_EnableRecentOrder().equals("N")) //Added by Arya 30Apr24
//            relRecent.setVisibility(View.GONE);
            if (!orderRequestValues.contains("RPO"))
                relRecent.setVisibility(View.GONE);

//        if (cusData.getRcs_EnableFreeSampleOrder().equals("N"))
//            relSample.setVisibility(View.GONE);
            if (!orderRequestValues.contains("FSO"))
                relSample.setVisibility(View.GONE);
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
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            rvAddRequest.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            collection_adapter = new CollectionAdapter(this, collection_list, "collection");
            rvAddRequest.setAdapter(collection_adapter);

            rvNewCollectionHead.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            newCollection_adapter = new CollectionAdapter(this, newCollection_list, "newCollection");
            rvNewCollectionHead.setAdapter(newCollection_adapter);

            rvDrafts.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            draft_adapter = new CollectionDraftAdapter(this, draft_list, "draft", payment_type, customer_id, transaction_id);
            rvDrafts.setAdapter(draft_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

//    private void getcustomerdata() {
//
//    }
//
//    private void getCollectiondata() {
//        collection_list.clear();
//        ArrayList<CollectionHeaderDataModel> list = CollectionHeaderTableAdapter.getAllCollectionHeaderData(customer_id);
//        for (int i = 0; i < list.size(); i++) {
//            CollectionHeaderDataModel model = new CollectionHeaderDataModel();
//            model.setpKey(list.get(i).getpKey());
//            clrId = list.get(i).getpKey();
//            model.setTransaction_id(transaction_id);
//            model.setCus_id(list.get(i).getCus_id());
//            model.setOty_id(list.get(i).getOty_id());
//            model.setClr_id(list.get(i).getClr_id());
//            model.setClr_collection_number(list.get(i).getClr_collection_number());
//            model.setOrd_room_no(list.get(i).getOrd_room_no());
//            model.setCollection_date(list.get(i).getCollection_date());
//            model.setCollection_time(list.get(i).getCollection_time());
//            model.setOrd_coll_remarks(list.get(i).getOrd_coll_remarks());
//            collection_list.add(model);
//        }
//
//        collection_adapter.notifyDataSetChanged();
//        tvCollectionCount.setText(String.valueOf(collection_list.size()));
//    }

    private void getNewCollectiondata() {
        try {
            newCollection_list.clear();
            newCollection_list.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataSales(transaction_id));
            Collections.sort(newCollection_list, new Comparator<CollectionHeaderDataModel>() {
                @Override
                public int compare(CollectionHeaderDataModel p1, CollectionHeaderDataModel p2) {
                    return p2.getpKey() - p1.getpKey();
                }
            });
            newCollection_adapter.notifyDataSetChanged();
            tvNewCollectionCount.setText(String.valueOf(newCollection_list.size()));

            NewCollectionHeaderTableAdapter.UpdateDraftTransactionId(customer_id, transaction_id);
            draft_list.clear();
            draft_list.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataDraft(customer_id));
//        Collections.sort(draft_list, new Comparator<CollectionHeaderDataModel>() {
//            @Override
//            public int compare(CollectionHeaderDataModel p1, CollectionHeaderDataModel p2) {
//                return p2.getpKey() - p1.getpKey();
//            }
//        });
            draft_adapter.notifyDataSetChanged();
            tv_Drafts_count.setText(String.valueOf(draft_list.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void deleteSalesTable() {
        try {
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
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
            SalesOrderHeaderTableAdapter.deletetrxnhdr();
            SalesOrderDetailTableAdapter.deletetrxndetail();


            try {


                if (NewCollectionHeaderTableAdapter.isdataexist().equals("1")) {
                    String lastseq = NewCollectionHeaderTableAdapter.getlastsequencenumber();
                    if (!lastseq.equals("0")) {
                        RouteTableAdapter.UpdateOrdSequencewithlatestdata(Integer.parseInt(lastseq));
                    }

                    //val inputString = "ORD_BRSH01_000029"
                    //val lastSixDigits = inputString.takeLast(6)
                    SalesHeaderEntry();
                } else {
                    // if(S)

//        SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
                    SalesHeaderEntry();
                }
            } catch (Exception ex) {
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
            SalesOrderHeaderDataModel chmodel = new SalesOrderHeaderDataModel();
            chmodel.setTransaction_id(transaction_id);
            chmodel.setCus_id(customer_id);
            String ordseq = RouteTableAdapter.GetNextOrdSequence();
            //    orderNumber = "ORD_" + LoginSharedPref.getRouteCode() + "_" + ordseq;
            orderNumber = LoginSharedPref.getRotOrderPrefix() + LoginSharedPref.getRouteCode() + "_" + ordseq;

//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesOrderHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            SalesOrderHeaderTableAdapter.updateCollectionNumber(pKey, orderNumber);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
            //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id)
            //        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
            //SalesOrderHeaderTableAdapter.updateSalesNumber(pKey, orderNumber);


//
    }
//    private double getTotalBalance() {
//        if (item_list_AR.size() > 0) {
//            double total = 0.0;
//            for (int i = 0; i < item_list_AR.size(); i++) {
//                total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
//            }
//            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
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
        try {
            //   clearDataAR();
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
        total = CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);
        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
        return Double.parseDouble(strTotal);

    }
//    private double getTotalBalancepdc() {
//        if (item_list_ARWithAllStatus.size() > 0) {
//            double total = 0.0;
//            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
//                total =  Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
//            }
//            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
//            return Double.parseDouble(strTotal);
//        } else {
//            return 0;
//        }
//    }
//
//    private double getTotalOrderAmt() {
//
//        double total = 0.0;
//        // total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
//        total= CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);
//
//        String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
//        return Double.parseDouble(strTotal);
//
//    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            relAddNew.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    relAddNew.startAnimation(fadeInAnimation);

                    cusCreditPercentage = CustomerTableAdapter.getCreditLimitPercentage(customer_id);
                    double creditlimit = Double.parseDouble(cusCreditPercentage.getRcs_TotalCreditLimit());
                    double availableCreditLimitPercentage = Double.parseDouble(cusCreditPercentage.getRcs_AvailableCreditLimitPercentage());
                    double usedcreditlimit = 0;//
                    usedcreditlimit = getTotalBalance();
                    double pdcamount = getTotalBalancepdc();
                    usedcreditlimit = usedcreditlimit + pdcamount + getTotalOrderAmt();
                    double balanceCreditLimit = creditlimit - usedcreditlimit;
                    double balanceCreditLimitPercent = (balanceCreditLimit / creditlimit) * 100;

                    if ((cusCreditPercentage.getCus_type().equals("TC") || cusCreditPercentage.getCus_type().equals("CR")) && (balanceCreditLimitPercent < availableCreditLimitPercentage)) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Your_available_credit_limit_is_less_than) + " " + String.valueOf(availableCreditLimitPercentage) + "% " + getResources().getString(R.string.please_do_the_ar),
                                getResources().getString(R.string.ok), "", "CreditLimitPercentage", null);
                    } else {
                        LoginSharedPref.setMustSellId("0");
                        // mis-clicking prevention, using threshold of 1000 ms
                        if (SystemClock.elapsedRealtime() - mLastClickTime < 1000) {
                            return;
                        }
                        mLastClickTime = SystemClock.elapsedRealtime();
                        progressBar.setCancelable(false);
                        if (!progressBar.isShowing()) {
                            progressBar.show();
                        }
                        TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                        PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                        PriceChangeApprovalOrderStatusTableAdapter.deleteApprovalTable();
                        String ordseqnew = RouteTableAdapter.GetNextOrdSequence();
                        //relAddNew.setEnabled(false);
                        if (relAddNew.isEnabled()) {
                            relAddNew.setEnabled(false);
                            deleteSalesTable();
                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            if (cusData.getRcs_CusType().contains("CS")) {
//


                                if (Integer.parseInt(ordseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    CashTypeFragment customerTypeDialog = new CashTypeFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("transaction_id", transaction_id);
                                    bundle.putString("isPage", "addNew");
                                    bundle.putString("orderNumber", orderNumber);
                                    customerTypeDialog.setArguments(bundle);
                                    customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                }

                            } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {

                                if (Integer.parseInt(ordseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("customer_id", customer_id);
                                    bundle.putString("transaction_id", transaction_id);
                                    bundle.putString("orderNumber", orderNumber);
                                    bundle.putString("isPage", "addNew");
                                    customerTypeDialog.setArguments(bundle);
                                    customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                }
                            } else {
                                if (Integer.parseInt(ordseqnew) == 0) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                            getResources().getString(R.string.ok), "", "sequence_error", null);
                                } else {
                                    Intent intent = new Intent(CollectionActivity.this, CollectionDetailActivity.class);
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("payment_type", cusData.getRcs_CusType());
                                    intent.putExtra("isPage", "addNew");
                                    intent.putExtra("orderNumber", orderNumber);
                                    startActivity(intent);
                                }

                            }
                            relAddNew.setEnabled(true);

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                }
            });

            relSuggested.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    relSuggested.startAnimation(fadeInAnimation);
                    TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalOrderStatusTableAdapter.deleteApprovalTable();
                    PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                    // mis-clicking prevention, using threshold of 1000 ms
                    if (SystemClock.elapsedRealtime() - mLastClickTime < 1000) {
                        return;
                    }
                    mLastClickTime = SystemClock.elapsedRealtime();
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    String ordseqnew = RouteTableAdapter.GetNextOrdSequence();
                    //relAddNew.setEnabled(false);
//                if (relSuggested.isEnabled()) {
                    if (relSuggested.getVisibility() == View.VISIBLE) {
                        relSuggested.setEnabled(false);
                        deleteSalesTable();
//                    callSuggestedOrderReqItems();
//                    rlSuggestedOrder.setEnabled(true);
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

                        if (cusData.getRcs_CusType().contains("CS")) {
//
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CashTypeFragment customerTypeDialog = new CashTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("isPage", "suggestedOrder");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }

                        } else if (cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) {
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("isPage", "suggestedOrder");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else {
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                Intent intent = new Intent(CollectionActivity.this, CollectionDetailActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("isPage", "suggestedOrder");
                                intent.putExtra("payment_type", cusData.getRcs_CusType());
                                intent.putExtra("orderNumber", orderNumber);
                                startActivity(intent);
                            }
                        }
                        relSuggested.setEnabled(true);


                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            });
            relRecent.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    relRecent.startAnimation(fadeInAnimation);
                    TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                    PriceChangeTempTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalOrderStatusTableAdapter.deleteApprovalTable();
                    PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                    // mis-clicking prevention, using threshold of 1000 ms
                    if (SystemClock.elapsedRealtime() - mLastClickTime < 1000) {
                        return;
                    }
                    mLastClickTime = SystemClock.elapsedRealtime();
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    String ordseqnew = RouteTableAdapter.GetNextOrdSequence();
//                if (relRecent.isEnabled()) {
                    if (relRecent.getVisibility() == View.VISIBLE) {
                        relRecent.setEnabled(false);
                        deleteSalesTable();
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (cusData.getRcs_CusType().contains("CS")) {
//
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CashTypeFragment customerTypeDialog = new CashTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("isPage", "recent");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("isPage", "recent");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else {
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                Intent intent = new Intent(CollectionActivity.this, RecentOrdersHomeActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", cusData.getRcs_CusType());
                                intent.putExtra("isPage", "recent");
                                startActivity(intent);
                            }
                        }
                        relRecent.setEnabled(true);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            });
            relSample.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    relSample.startAnimation(fadeInAnimation);
                    if (SystemClock.elapsedRealtime() - mLastClickTime < 1000) {
                        return;
                    }
                    mLastClickTime = SystemClock.elapsedRealtime();
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                    PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalOrderStatusTableAdapter.deleteApprovalTable();
                    String ordseqnew = RouteTableAdapter.GetNextOrdSequence();
                    if (relSample.isEnabled()) {
                        relSample.setEnabled(false);
                        deleteSalesTable();
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (cusData.getRcs_CusType().contains("CS")) {

                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CashTypeFragment customerTypeDialog = new CashTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("isPage", "freeSample");
                                bundle.putString("orderNumber", orderNumber);
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }

                        } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {

                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("orderNumber", orderNumber);
                                bundle.putString("isPage", "freeSample");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else {
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                Intent intent = new Intent(CollectionActivity.this, CollectionDetailActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", cusData.getRcs_CusType());
                                intent.putExtra("isPage", "freeSample");
                                intent.putExtra("orderNumber", orderNumber);
                                startActivity(intent);
                            }

                        }
                        relSample.setEnabled(true);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            });
            relOutOfStock.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    relOutOfStock.startAnimation(fadeInAnimation);
                    if (SystemClock.elapsedRealtime() - mLastClickTime < 1000) {
                        return;
                    }
                    mLastClickTime = SystemClock.elapsedRealtime();
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                    PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                    PriceChangeApprovalOrderStatusTableAdapter.deleteApprovalTable();
                    String ordseqnew = RouteTableAdapter.GetNextOrdSequence();
                    if (relOutOfStock.isEnabled()) {
                        relOutOfStock.setEnabled(false);
                        deleteSalesTable();
                        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                        if (cusData.getRcs_CusType().contains("CS")) {

                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CashTypeFragment customerTypeDialog = new CashTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("isPage", "OOS");
                                bundle.putString("orderNumber", orderNumber);
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }

                        } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {

                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("orderNumber", orderNumber);
                                bundle.putString("isPage", "OOS");
                                customerTypeDialog.setArguments(bundle);
                                customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            }
                        } else {
                            if (Integer.parseInt(ordseqnew) == 0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                        getResources().getString(R.string.ok), "", "sequence_error", null);
                            } else {
                                Intent intent = new Intent(CollectionActivity.this, OrderOutOfStockItemsActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", cusData.getRcs_CusType());
                                intent.putExtra("isPage", "addNew");
                                intent.putExtra("orderNumber", orderNumber);
                                startActivity(intent);

                            }

                        }
                        relOutOfStock.setEnabled(true);

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void delete(int pos) {
//        showAlertDialog("Alert","Do you want to continue","Yes","No","delete",pos);

    }

    @Override
    public void viewPdf(int pos,String type) {
        try {
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(CollectionActivity.this, PdfCreatorActivity.class);
                if (type.equals("O")) {
                    intent.putExtra("pkey", String.valueOf(newCollection_list.get(pos).getpKey()));
                } else {
                    intent.putExtra("pkey", String.valueOf(draft_list.get(pos).getpKey()));
                }
                intent.putExtra("custid", customer_id);
                intent.putExtra("pageFlag", "orderRequest");
                startActivity(intent);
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
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                            getResources().getString(R.string.ok), "", "", null);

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

    @Override
    public void edit(int pos, int pkey, String clrNo,String type) {

        if(type.equals("O")) {
            showAlertDialog(clrNo, getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", pos);
        }
        else
        {
            showAlertDialog(clrNo, getResources().getString(R.string.Do_you_want_to_delete), getResources().getString(R.string.yes), getResources().getString(R.string.no), "deletedraft", pos);

        }
    }


    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("CreditLimitPercentage")) {
                LoginSharedPref.setMustSellId("0");
                // mis-clicking prevention, using threshold of 1000 ms
                if (SystemClock.elapsedRealtime() - mLastClickTime < 1000) {
                    return;
                }
                mLastClickTime = SystemClock.elapsedRealtime();
                progressBar.setCancelable(false);
                if (!progressBar.isShowing()) {
                    progressBar.show();
                }
                TemporaryOrderRequestTableAdapter.deleteTempOrderRequestTable();
                PriceChangeTempOrderTableAdapter.deletePriceChangeTable();
                PriceChangeApprovalOrderStatusTableAdapter.deleteApprovalTable();
                String ordseqnew = RouteTableAdapter.GetNextOrdSequence();
                //relAddNew.setEnabled(false);
                if (relAddNew.isEnabled()) {
                    relAddNew.setEnabled(false);
                    deleteSalesTable();
                    cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                    if (cusData.getRcs_CusType().contains("CS")) {
//


                        if (Integer.parseInt(ordseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            CashTypeFragment customerTypeDialog = new CashTypeFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("transaction_id", transaction_id);
                            bundle.putString("isPage", "addNew");
                            bundle.putString("orderNumber", orderNumber);
                            customerTypeDialog.setArguments(bundle);
                            customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                        }

                    } else if ((cusData.getRcs_CusType().contains("CR") && cusData.getCashPayEnable().equals("Y")) || cusData.getRcs_CusType().contains("TC")) {

                        if (Integer.parseInt(ordseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            CustomerTypeFragment customerTypeDialog = new CustomerTypeFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("transaction_id", transaction_id);
                            bundle.putString("orderNumber", orderNumber);
                            bundle.putString("isPage", "addNew");
                            customerTypeDialog.setArguments(bundle);
                            customerTypeDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                        }
                    } else {
                        if (Integer.parseInt(ordseqnew) == 0) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                                    getResources().getString(R.string.ok), "", "sequence_error", null);
                        } else {
                            Intent intent = new Intent(CollectionActivity.this, CollectionDetailActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("payment_type", cusData.getRcs_CusType());
                            intent.putExtra("isPage", "addNew");
                            intent.putExtra("orderNumber", orderNumber);
                            startActivity(intent);
                        }

                    }
                    relAddNew.setEnabled(true);

                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            if (String.valueOf(tag).equals("sequence_error")) {
                return;
            }
            if (String.valueOf(tag).equals("delete")) {
                boolean success = false;
                android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();
                dbOuter.beginTransaction();
                try {
                    int pos = (int) supplementaryValues;
                    int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLastDb(dbOuter, String.valueOf(newCollection_list.get(pos).getCreate_date()),
                            customer_id);
                    //CustomerID=ar_list.get(pos).getCusID();
    //                if (count == 0) {
                        // NewCollectionHeaderTableAdapter.deleteCollection(newCollection_list.get(pos).getpKey());
                        NewCollectionHeaderTableAdapter.updatevoidflagDb(dbOuter, newCollection_list.get(pos).getpKey());
                        Double orderamt = NewCollectionHeaderTableAdapter.getCollectionTotalAmountDb(dbOuter, newCollection_list.get(pos).getpKey());
                        //CustomerTableAdapter.updateUsedOrderCreditAmtvoid(customer_id,String.valueOf(orderamt));

                        if (newCollection_list.get(pos).getPayment_type().equals("CR")) {
                            CusOrderAmtTableAdapter.updateOrderAmountDb(dbOuter, customer_id, -orderamt);
                        }
                        if (cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {
                            RecentOrderDeliveryHeaderTableAdapter.updateStatusDb(dbOuter, newCollection_list.get(pos).getClr_collection_number(), "R");
                        }
                        
                        dbOuter.setTransactionSuccessful();
                        success = true;

    //                } else {
    //                    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
    //                            getResources().getString(R.string.ok), "", "", "");
    //                }
                } catch (Exception e) {
                    e.printStackTrace();
                    android.util.Log.e("deleteTransaction", "Transaction exception: " + e.getLocalizedMessage());
                } finally {
                    if (dbOuter.inTransaction()) {
                        dbOuter.endTransaction();
                    }
                }
                if (success) {
                    getNewCollectiondata();
                    Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();
                }

            }

            if (String.valueOf(tag).equals("deletedraft")) {

                int pos = (int) supplementaryValues;
                if (NewCollectionHeaderTableAdapter.IsOnline(draft_list.get(pos).getpKey()).equals("1")) {
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        new CustomVolleyRequest.Builder()
                                .with(this)
                                .setUrl(URLNEW + Constants.voidDraftReqPHP)
                                .setKeys(voidDraftReqKeys)
                                .setValues(new String[]{
                                        draft_list.get(pos).getClr_collection_number()
                                })
                                .setTag(voidDraftReqTag)
                                .setListener(this)
                                .setSupplementary(pos)
                                .setLogfile(true)
                                .start();
                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();


                    }
                } else {
                    boolean success = false;
                    android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();
                    dbOuter.beginTransaction();
                    try {
                        NewCollectionHeaderTableAdapter.updatevoidflagDb(dbOuter, draft_list.get(pos).getpKey());
                        Double orderamt = NewCollectionHeaderTableAdapter.getCollectionTotalAmountDb(dbOuter, draft_list.get(pos).getpKey());
                        //CustomerTableAdapter.updateUsedOrderCreditAmtvoid(customer_id,String.valueOf(orderamt));
    
                        if (draft_list.get(pos).getPayment_type().equals("CR")) {
                            CusOrderAmtTableAdapter.updateQuotationAmountDb(dbOuter, customer_id, -orderamt);
                        }
                        
                        dbOuter.setTransactionSuccessful();
                        success = true;
                    } catch (Exception e) {
                        e.printStackTrace();
                        android.util.Log.e("deleteDraft", "Transaction exception: " + e.getLocalizedMessage());
                    } finally {
                        if (dbOuter.inTransaction()) {
                            dbOuter.endTransaction();
                        }
                    }
                    if (success) {
                        getNewCollectiondata();
                        Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();
                    }
                }

//            int pos = (int) supplementaryValues;
//            int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(draft_list.get(pos).getCreate_date()),
//                    customer_id);
//            //CustomerID=ar_list.get(pos).getCusID();
//            if (count == 0) {
//                // NewCollectionHeaderTableAdapter.deleteCollection(newCollection_list.get(pos).getpKey());
//                NewCollectionHeaderTableAdapter.updatevoidflag(draft_list.get(pos).getpKey());
//                Double orderamt=NewCollectionHeaderTableAdapter.getCollectionTotalAmount(draft_list.get(pos).getpKey());
//                //CustomerTableAdapter.updateUsedOrderCreditAmtvoid(customer_id,String.valueOf(orderamt));
//
//                if(draft_list.get(pos).getPayment_type().equals("CR"))
//                {
//                    CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, -orderamt);
//                }
//                getNewCollectiondata();
//                Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();
//
//            }
//            else
//            {
//                showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                        getResources().getString(R.string.ok), "", "", "");
//            }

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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void deleteTransaction(int pos) {
//        showAlertDialog("Alert","Do you want to continue","Yes","No","delete",pos);
    }

    @Override
    public void editPage(int pos, int pkey) {
        try {
            Log.d("pos", String.valueOf(pos));
            Log.d("rem", newCollection_list.get(pos).getOrd_coll_remarks());
            Intent intent = new Intent(CollectionActivity.this, CollectionDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("isPage", "edit");
            intent.putExtra("comments", newCollection_list.get(pos).getOrd_coll_remarks());
            intent.putExtra("pkey", String.valueOf(pkey));
            intent.putExtra("payment_type", payment_type);
            startActivity(intent);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void callSuggestedOrderReqItems() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + suggestedOrReqPHP)
                    .setListener(this)
                    .setKeys(suggestedOrReqRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),
                            customer_id,
                            getString(R.string.datakey)
                    })
                    .setTag(suggestedOrReqTag)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            relSuggested.setEnabled(true);
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(RecentOrdersCusTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {

                    relRecent.setEnabled(false);
                    relRecent.setAlpha(0.5f);
                } else {

                    relRecent.setEnabled(true);
                    relRecent.setAlpha(1.0f);
                    RecentOrdersTableAdapter.insertRecentOrderData(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.RecentOrdersCusJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                }

            } else if (String.valueOf(tag).equals(suggestedOrReqTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    relSuggested.setEnabled(false);
                    relSuggested.setAlpha(0.5f);

                } else {
                    try {
                        SuggestedOrderReqTableAdapter.deleteSuggestedOrderReqItems();
                        key = SuggestedOrderReqTableAdapter.insertAllSuggestOrderReqItems(
                                CustomVolleyRequest.returnResponse(
                                        response,
                                        suggestedOrReqJson,
                                        Constants.JSON_ARRAY_RESULT
                                )
                        );
                        relSuggested.setEnabled(true);
                        relSuggested.setAlpha(1.0f);
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.suggestedOrReqPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }


            } else if (String.valueOf(tag).equals(voidDraftReqTag)) {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidDraftReqJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if (Integer.parseInt(res[0][0]) > 0) {

                            android.database.sqlite.SQLiteDatabase dbOuterNew = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(this).getWritableDatabase();
                            dbOuterNew.beginTransaction();
                            try{
                            NewCollectionHeaderTableAdapter.updatedraftvoidflagAHDb(dbOuterNew,String.valueOf(draft_list.get(sup).getClr_collection_number()), "", "");

                            if (draft_list.get(sup).getPayment_type().equals("CR")) {
                                CusOrderAmtTableAdapter.updateQuotationAmountDb(dbOuterNew,customer_id, -Double.parseDouble(draft_list.get(sup).getTotalAmount()));
                            }
                            dbOuterNew.setTransactionSuccessful();
                            } catch (Exception e) {
                                e.printStackTrace();
                                android.util.Log.e("deleteDraft", "Transaction exception: " + e.getLocalizedMessage());
                            } finally {
                                if (dbOuterNew.inTransaction()) {
                                    dbOuterNew.endTransaction();
                                }
                            }

                            getNewCollectiondata();
                            Toast.makeText(this, getResources().getString(R.string.Transaction_is_canceled_successfully), Toast.LENGTH_SHORT).show();

                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.voidDraftReqPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(suggestedOrReqTag)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.suggestedOrReqPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Ok), "", "suggestedOrder", "");
            }
            relAddNew.setEnabled(true);
            relRecent.setEnabled(true);
            relSuggested.setEnabled(true);
            relSample.setEnabled(true);

            if (String.valueOf(tag).equals(voidDraftReqTag)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.voidDraftReqPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Ok), "", "voidDraftReqTag", "");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
}