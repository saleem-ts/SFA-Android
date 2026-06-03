package com.product.sfa.actionhistory;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.OutOfStkAhHeaderActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.ImgCaptureAHHeader.ImageCaptureAhHomeActivity;
import com.product.sfa.actionhistory.VanToVanTransfer.VanToVanTransferAHActivity;
import com.product.sfa.actionhistory.advpayment.AdvPaymentHomeHistoryActivity;
import com.product.sfa.actionhistory.ahloadout.AhLoadOutActivity;
import com.product.sfa.actionhistory.ahloadrequest.AhLoadRequestHeaderActivity;
import com.product.sfa.actionhistory.arcollection.ArCollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.collection.CollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.cusInvAhHeader.CustomerInventoryAhHomeHeaderActivity;
import com.product.sfa.actionhistory.AHitemAvailabilty.ItemAvailabilityAhHomeHeaderActivity;
import com.product.sfa.actionhistory.itemPricingAhHeader.ItemPricingHeaderAhHomeActivity;
import com.product.sfa.actionhistory.loadin.LoadInHomeActionHistoryActivity;
import com.product.sfa.actionhistory.opportunity.OpportunityHeaderActivity;
import com.product.sfa.actionhistory.salesjob.InvoiceListActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesListingActivity;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementHomeActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderActivity;
import com.product.sfa.merchandisingothers.tasks.taskheader.TaskHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;

public class ActionHistoryHomeActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack{


    CardView cvLoadIn, cvLoadOut,cvInventory, cvLoadRequest, cvLoadTransfer, cvCusOpportunity, cvMerchandisingOthers, cvAdavancePayment  , cvArCollections, cvOrder, cvSales,
    cvCustomerVisit, cvOutOfStock, cv_item_pricing, cvCusActivity, cvCusRequest, cvComplaints, cv_survey, cv_asset_tracking, cv_competitor,
            cv_display_agreement, cv_task, cv_Img_capture, cvItemAvailability,cvVanToVan;
    TextView tvActivityTitle,tvCusVisitsCount,tvOpportunityCount;
    RelativeLayout rlTitle,rlBack;
    View albView;
    RecyclerView rvCustomerList;
    EditText etSearch;
    ImageView ivClear;
    public ProgressBar progressBar;

    private AhCustomerListAdapter customer_adapter;
    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> customer_list = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadRequestHeaderTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            TransferInHeaderTableAdapter.init(this);
            TransferOutHeaderTableAdapter.init(this);
            setContentView(R.layout.activity_ah_home);
            cast();
            initValuesToViews();
            listeners();
            getcustomerdata();
            getOpportunityData();
            enableButton();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getcustomerdata(){
        customerVisitStatusActivityList.clear();
        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getCustomerSelectionActionHistory("Y"));
        tvCusVisitsCount.setText(String.valueOf(customerVisitStatusActivityList.size()));
    }


//    private void initCustomerRecyclerView() {
//        setCustomerLayoutManager();
//        customer_adapter = new AhCustomerListAdapter(this, customerVisitStatusActivityList);
//        rvCustomerList.setAdapter(customer_adapter);
//    }
//    private void setCustomerLayoutManager() {
//        rvCustomerList.setLayoutManager(
//                new LinearLayoutManager(
//                        this,
//                        LinearLayoutManager.VERTICAL,
//                        false
//                )
//        );
//    }

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(ActionHistoryHomeActivity.this, KPIsActivity.class);
        startActivity(intent);
            finish();

    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, KPIsActivity.class);
                startActivity(intent);
                finish();
            });
            cvLoadIn.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, LoadInHomeActionHistoryActivity.class);
                startActivity(intent);

            });
            cvLoadOut.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, AhLoadOutActivity.class);
                intent.putExtra("isPage", "ahInventoryLoadOut");
                startActivity(intent);

            });

            cvLoadRequest.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, AhLoadRequestHeaderActivity.class);
                startActivity(intent);
            });
            cvLoadTransfer.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, AhLoadOutActivity.class);
                intent.putExtra("isPage", "ahInventoryTransfer");
                startActivity(intent);
            });

            cvVanToVan.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, VanToVanTransferAHActivity.class);
                startActivity(intent);
            });



            cvCusOpportunity.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, OpportunityHeaderActivity.class);
                startActivity(intent);
            });
            cvCustomerVisit.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, AhCustomerListActivity.class);
                startActivity(intent);
                finish();
            });
            cvAdavancePayment.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, AdvPaymentHomeHistoryActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            });
            cvArCollections.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, ArCollectionHomeHistoryActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            });
            cvOrder.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, CollectionHomeHistoryActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            });
            cvSales.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, InvoiceListActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            });
            cvOutOfStock.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, OutOfStkAhHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            });
            cv_item_pricing.setOnClickListener(view -> {
                Intent intent = new Intent(ActionHistoryHomeActivity.this, ItemPricingHeaderAhHomeActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            });
            cvCusActivity.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, CustomerActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cvCusRequest.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, CustomerRequestActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cvInventory.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, CustomerInventoryAhHomeHeaderActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cvComplaints.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, CustomerComplaintsListActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_survey.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, SurveyHeaderActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_asset_tracking.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, CoolersActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_competitor.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, CompetitorActivitiesListingActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_display_agreement.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, DisplayAgreementHomeActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_task.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, TaskHeaderActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
            cv_Img_capture.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, ImageCaptureAhHomeActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("custID", " ");
                    intent.putExtra("transaction_id", " ");
                    intent.putExtra("intentFlag", "before");
                    startActivity(intent);
                }
            });
            cvItemAvailability.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ActionHistoryHomeActivity.this, ItemAvailabilityAhHomeHeaderActivity.class);
                    intent.putExtra("fromPage", "ahHome");
                    intent.putExtra("customer_id", " ");
                    intent.putExtra("transaction_id", " ");
                    startActivity(intent);
                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void cast() {

        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        cvLoadIn = findViewById(R.id.cv_loadin_action_history);
        cvLoadOut = findViewById(R.id.cv_loadout_action_history);
        cvInventory = findViewById(R.id.cv_inventory_home);
        cvLoadRequest = findViewById(R.id.cv_load_request_action_history);
        cvLoadTransfer = findViewById(R.id.cv_load_transfer_action_history);
        cvVanToVan = findViewById(R.id.cv_VanToVan);
        etSearch = findViewById(R.id.et_search);
        ivClear = findViewById(R.id.iv_clear);
        tvCusVisitsCount = findViewById(R.id.tv_customer_Visit_count);
//        rvCustomerList = findViewById(R.id.rv_customers_ah);
        cvCusOpportunity = findViewById(R.id.cv_customer_opportunity);
        tvOpportunityCount = findViewById(R.id.tv_opportunity_count);
        cvCustomerVisit = findViewById(R.id.cv_customer_Visit);
        cvArCollections = findViewById(R.id.cv_order);
        cvSales = findViewById(R.id.cv_sales);
        cvOrder = findViewById(R.id.cv_ar);
        cvAdavancePayment = findViewById(R.id.cv_advance);
        cvOutOfStock = findViewById(R.id.cv_out_of_stk);
        cv_item_pricing = findViewById(R.id.cv_item_pricing);
        cvComplaints = findViewById(R.id.cv_Customer_compalints);
        cv_survey = findViewById(R.id.cv_survey);
        cv_asset_tracking = findViewById(R.id.cv_asset_tracking);
        cv_competitor = findViewById(R.id.cv_competitor);
        cv_display_agreement = findViewById(R.id.cv_display_agreement);
        cv_task = findViewById(R.id.cv_task);
        cv_Img_capture = findViewById(R.id.cv_Img_capture);
        cvCusActivity = findViewById(R.id.cv_Customer_activity);
        cvCusRequest = findViewById(R.id.cv_cus_request);
        cvItemAvailability = findViewById(R.id.cv_item_availability);
        progressBar = new ProgressBar(this);


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.action_history));
        String settings=LoginSharedPref.getRotInvtrans();

        if (LoginSharedPref.getEnableOptCreation().equals("Y")) {
            cvCusOpportunity.setVisibility(View.VISIBLE);
        }
        else {
            cvCusOpportunity.setVisibility(View.GONE);
        }
        if(settings.contains("VT") )
        {
            cvVanToVan.setAlpha(1.f);
            cvVanToVan.setEnabled(true);
            cvVanToVan.setVisibility(View.VISIBLE);

        }
        else
        {
            cvVanToVan.setAlpha(0.5f);
            cvVanToVan.setEnabled(false);
            cvVanToVan.setVisibility(View.GONE);
        }
    }


    private void enableButton(){

        ArrayList<LoadHeaderDataModel> loadInList = new ArrayList<>();
        loadInList.addAll(LoadHeaderTableAdapter.getAllLoadHeaderData());
        if(loadInList.size() == 0){
            cvLoadIn.setEnabled(false);
            cvLoadIn.setAlpha(0.5f);
        }else {
            cvLoadIn.setEnabled(true);
            cvLoadIn.setAlpha(1f);
        }

        ArrayList<LoadOutHeaderDataModel> loadOutGood = new ArrayList<>();
        loadOutGood.addAll(LoadOutHeaderTableAdapter.getAllLoadOutHeaderData());
        ArrayList<LoadOutBadHeaderDataModel> loadOutBad = new ArrayList<>();
        loadOutBad.addAll(LoadOutBadHeaderTableAdapter.getAllLoadOutBadHeaderData());
        if(loadOutGood.size() == 0 && loadOutBad.size() == 0){
            cvLoadOut.setEnabled(false);
            cvLoadOut.setAlpha(0.5f);
        }else {
            cvLoadOut.setEnabled(true);
            cvLoadOut.setAlpha(1f);
        }


        ArrayList<LoadOutBadHeaderDataModel> loadTransferBList = new ArrayList<>();
        loadTransferBList.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
        ArrayList<LoadOutHeaderDataModel> loadTransferGList = new ArrayList<>();
        loadTransferGList.addAll(LoadOutHeaderTableAdapter.getAllLoadTransferGoodHeaderData());
        if(loadTransferBList.size() == 0 && loadTransferGList.size() == 0){
            cvLoadTransfer.setEnabled(false);
            cvLoadTransfer.setAlpha(0.5f);
        }else {
            cvLoadTransfer.setEnabled(true);
            cvLoadTransfer.setAlpha(1f);
        }


        ArrayList<LoadRequestHeaderDataModel> loadRequestList = new ArrayList<>();
        loadRequestList.addAll(LoadRequestHeaderTableAdapter.getAllLoadRequestHeaderHistoryData("c"));
        if(loadRequestList.size() == 0){
            cvLoadRequest.setEnabled(false);
            cvLoadRequest.setAlpha(0.5f);
        }else {
            cvLoadRequest.setEnabled(true);
            cvLoadRequest.setAlpha(1f);
        }


        ArrayList<VanTransferDataModel> TranIn = new ArrayList<>();
        TranIn.addAll(TransferInHeaderTableAdapter.getAllTransferInAHHeaderData());
        ArrayList<VanTransferDataModel> TranOut = new ArrayList<>();
        TranOut.addAll(TransferOutHeaderTableAdapter.getAllTransferOutAHHeaderData());
        if(TranOut.size() == 0 && TranIn.size() == 0){
            cvVanToVan.setEnabled(false);
            cvVanToVan.setAlpha(0.5f);
        }else {
            cvVanToVan.setEnabled(true);
            cvVanToVan.setAlpha(1f);
        }


        ArrayList<CollectionHeaderDataModel> collectionArrayList = new ArrayList<>();
        collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataForAhHome());
        if (collectionArrayList.size() == 0) {
            cvOrder.setEnabled(false);
            cvOrder.setAlpha(0.5f);
        } else {
            cvOrder.setEnabled(true);
            cvOrder.setAlpha(1f);
        }
        ArrayList<AdvPaymentHeaderDataModel> arArrayList2 = new ArrayList<>();
        arArrayList2.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvancePaymentHeaderDataForAhHome());
        if (arArrayList2.size() == 0) {
            cvAdavancePayment.setEnabled(false);
            cvAdavancePayment.setAlpha(0.5f);
        } else {
            cvAdavancePayment.setEnabled(true);
            cvAdavancePayment.setAlpha(1f);
        }
        ArrayList<ARCollectionHeaderDataModel> arArrayList1 = new ArrayList<>();
        arArrayList1.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderDataForAhHome());
        if (arArrayList1.size() == 0) {
            cvArCollections.setEnabled(false);
            cvArCollections.setAlpha(0.5f);
        } else {
            cvArCollections.setEnabled(true);
            cvArCollections.setAlpha(1f);
        }
        ArrayList<SalesHeaderDataModel> salesArrayList = new ArrayList<>();
        salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoiceDataForAhHome("'SL','GR','BR','FC'"));
        if (salesArrayList.size() == 0) {
            cvSales.setEnabled(false);
            cvSales.setAlpha(0.5f);
        } else {
            cvSales.setEnabled(true);
            cvSales.setAlpha(1f);
        }


        //Merchendiser Transactions

        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAh()){
            cv_survey.setEnabled(true);
            cv_survey.setAlpha(1f);
        }else{
            cv_survey.setEnabled(false);
            cv_survey.setAlpha(0.5f);
        }
        if(CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            cv_task.setEnabled(true);
            cv_task.setAlpha(1f);
        }else{
            cv_task.setEnabled(false);
            cv_task.setAlpha(0.5f);
        }
        if(OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            cvOutOfStock.setEnabled(true);
            cvOutOfStock.setAlpha(1f);
        }else{
            cvOutOfStock.setEnabled(false);
            cvOutOfStock.setAlpha(0.5f);
        }

        if(CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome("before")){
            cv_Img_capture.setEnabled(true);
            cv_Img_capture.setAlpha(1f);
        }else{
            cv_Img_capture.setEnabled(false);
            cv_Img_capture.setAlpha(0.5f);
        }


        if(InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            cvInventory.setEnabled(true);
            cvInventory.setAlpha(1f);
        }else{
            cvInventory.setEnabled(false);
            cvInventory.setAlpha(0.5f);
        }

        float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCountForAhHome( "DA");
        if (DisplayAgreementCount > 0) {
            cv_display_agreement.setEnabled(true);
            cv_display_agreement.setAlpha(1f);
        }else {
            cv_display_agreement.setEnabled(false);
            cv_display_agreement.setAlpha(0.5f);
        }

        if(CusActivityDetailTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            cvCusActivity.setEnabled(true);
            cvCusActivity.setAlpha(1f);
        }else{
            cvCusActivity.setEnabled(false);
            cvCusActivity.setAlpha(0.5f);
        }

        if(NewRequestTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            cvCusRequest.setEnabled(true);
            cvCusRequest.setAlpha(1f);
        }else{
            cvCusRequest.setEnabled(false);
            cvCusRequest.setAlpha(0.5f);
        }


        if (ItemPricingTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            cv_item_pricing.setEnabled(true);
            cv_item_pricing.setAlpha(1f);
        } else {
            cv_item_pricing.setEnabled(false);
            cv_item_pricing.setAlpha(0.5f);
        }
        if (ItemAvilabiltyTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            cvItemAvailability.setEnabled(true);
            cvItemAvailability.setAlpha(1f);
        } else {
            cvItemAvailability.setEnabled(false);
            cvItemAvailability.setAlpha(0.5f);
        }
        if (CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            cvComplaints.setEnabled(true);
            cvComplaints.setAlpha(1f);
        } else {
            cvComplaints.setEnabled(false);
            cvComplaints.setAlpha(0.5f);
        }
        if (CompetitorActivitiesTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            cv_competitor.setEnabled(true);
            cv_competitor.setAlpha(1f);
        } else {
            cv_competitor.setEnabled(false);
            cv_competitor.setAlpha(0.5f);
        }
        if (CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot()) {
            cv_asset_tracking.setEnabled(true);
            cv_asset_tracking.setAlpha(1f);
        } else {
            cv_asset_tracking.setEnabled(false);
            cv_asset_tracking.setAlpha(0.5f);
        }

    }


    private void getOpportunityData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.OpportunityHeaderPHP)
                        .setTag(Constants.OpportunityHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.OpportunityHeaderRequestKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                cvCusOpportunity.setEnabled(false);
                cvCusOpportunity.setAlpha(0.5f);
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
        if (String.valueOf(tag).equals(Constants.OpportunityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                cvCusOpportunity.setEnabled(false);
                cvCusOpportunity.setAlpha(0.5f);
                tvOpportunityCount.setText("0");
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OpportunityHeaderJson, Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                    model.setId(res[i][0]);
                    customer_list.add(model);
                }
                tvOpportunityCount.setText(String.valueOf(customer_list.size()));
                cvCusOpportunity.setEnabled(true);
                cvCusOpportunity.setAlpha(1f);
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.OpportunityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvCusOpportunity.setEnabled(false);
            cvCusOpportunity.setAlpha(0.5f);
        }
    }


//    private void getLoadReqData() {
//
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + AhLoadRequestHeaderPHP)
//                    .setListener(this)
//                    .setKeys(AhLoadRequestHeaderRequestKeys)
//                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),getString(R.string.datakey)})
//                    .setTag(AhLoadRequestHeaderTag)
//                    .start();
//        } else {
//           cvLoadRequest.setEnabled(false);
//           cvLoadRequest.setAlpha(0.5f);
//        }
//
//    }
//
//    @Override
//    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        if (String.valueOf(tag).equals(Constants.AhLoadRequestHeaderTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            if (response.contains(Constants.JSON_NO_DATA)) {
//
//                cvLoadRequest.setEnabled(false);
//                cvLoadRequest.setAlpha(0.5f);
//            } else {
//
//                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AhLoadRequestHeaderJson, Constants.JSON_ARRAY_RESULT);
//                if (res.length > 0) {
//                    cvLoadRequest.setEnabled(true);
//                    cvLoadRequest.setAlpha(1f);
//                } else {
//                    cvLoadRequest.setEnabled(false);
//                    cvLoadRequest.setAlpha(0.5f);
//                }
//            }
//        }
//    }
//
//    @Override
//    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        if (String.valueOf(tag).equals(Constants.AhLoadRequestHeaderTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            cvLoadRequest.setEnabled(false);
//            cvLoadRequest.setAlpha(0.5f);
//        }
//    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }
}