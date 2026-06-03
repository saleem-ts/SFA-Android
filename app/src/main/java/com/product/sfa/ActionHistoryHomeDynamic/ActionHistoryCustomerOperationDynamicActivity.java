package com.product.sfa.ActionHistoryHomeDynamic;

import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.AHCustomerActivity.AHCustomerActivityHeaderActivity;
import com.product.sfa.actionhistory.AHCustomerActivity.AHCustomerActivityHeaderAdapter;
import com.product.sfa.actionhistory.AHSplPrice.AHSpecialPriceHeaderActivity;
import com.product.sfa.actionhistory.AHSplPrice.AHSpecialPriceHeaderAdapter;
import com.product.sfa.actionhistory.AhCustomerListActivity;
import com.product.sfa.actionhistory.CreditNote.CreditNoteHeaderActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.ServiceRequestActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.AllServiceJobActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetAddingRequest.AssetAddingRequestActivity;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AssetRemoving.AssetRemovingActivity;
import com.product.sfa.actionhistory.ImgCaptureAHHeader.ImageCaptureAhHomeActivity;
import com.product.sfa.actionhistory.ItemExpiryAH.ExpiryAlertAHActivity;
import com.product.sfa.actionhistory.ReturnRequest.ReturnRequestAHHeaderActivity;
import com.product.sfa.actionhistory.VanToVanTransfer.VanToVanTransferAHActivity;
import com.product.sfa.actionhistory.advpayment.AdvPaymentHomeHistoryActivity;
import com.product.sfa.actionhistory.ahAsset.AHAssetDynamicActivity;
import com.product.sfa.actionhistory.ahCouponCollection.AHCouponCollectionActivity;
import com.product.sfa.actionhistory.ahCouponIssuing.AHIssuedCouponHeaderAcitvity;
import com.product.sfa.actionhistory.ahCouponRedeem.CouponRedeemAhHeaderActivity;
import com.product.sfa.actionhistory.ahCouponReturn.AHCouponReturnActivity;
import com.product.sfa.actionhistory.ahcustomercomplaint.AHCustomerComplaintsListActivity;
import com.product.sfa.actionhistory.ahcustomerfoc.AHCustomerFOCActivity;
import com.product.sfa.actionhistory.ahfeedback.AHFeedbackHeaderActivity;
import com.product.sfa.actionhistory.ahloadout.AhLoadOutActivity;
import com.product.sfa.actionhistory.ahloadrequest.AhLoadRequestHeaderActivity;
import com.product.sfa.actionhistory.ahreturnemptybottle.AHReturnEmptyBottleHeaderActivity;
import com.product.sfa.actionhistory.arcollection.ArCollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.assetLoadIn.AssetLoadInAHActivity;
import com.product.sfa.actionhistory.assetLoadOut.AssetLoadoutActivity;
import com.product.sfa.actionhistory.collection.CollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.cusInvAhHeader.CustomerInventoryAhHomeHeaderActivity;
import com.product.sfa.actionhistory.disputeRequest.DisputeRequestActivity;
import com.product.sfa.actionhistory.invreconfirmation.InvReconfirmationHeaderAhActivity;
import com.product.sfa.actionhistory.AHitemAvailabilty.ItemAvailabilityAhHomeHeaderActivity;
import com.product.sfa.actionhistory.itemPricingAhHeader.ItemPricingHeaderAhHomeActivity;
import com.product.sfa.actionhistory.loadin.LoadInHomeActionHistoryActivity;
import com.product.sfa.actionhistory.opportunity.OpportunityHeaderActivity;
import com.product.sfa.actionhistory.outofstkah.AHOutOfStockHeaderActivity;
import com.product.sfa.actionhistory.planogram.PlanogramHeaderActivity;
import com.product.sfa.actionhistory.salesjob.InvoiceListActivity;
import com.product.sfa.actionhistory.surveyah.SurveyAHHeaderActivity;
import com.product.sfa.actionhistory.ahcompetitor.AHCompetitorActivitiesListingActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLONotProcessedActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceHeaderActivity;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementHomeActivity;
import com.product.sfa.merchandisingothers.tasks.taskheader.TaskHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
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
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListTag;
import static com.product.sfa.utils.volley.Constants.AHExpiryNotificationKeys;
import static com.product.sfa.utils.volley.Constants.AHExpiryNotificationPhp;
import static com.product.sfa.utils.volley.Constants.AHExpiryNotificationTag;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderTag;
import static com.product.sfa.utils.volley.Constants.AHSelCouponReturnEmptyBottleHeaderTag;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderTag;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERKeys;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERPHP;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERTag;
import static com.product.sfa.utils.volley.Constants.GetDeliveredAssetDetailsPHP;
import static com.product.sfa.utils.volley.Constants.GetDeliveredAssetDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetDisputeRequestHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetFeedbackHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetFeedbackHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetPlanogramHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestTag;
import static com.product.sfa.utils.volley.Constants.SelAssetActionHistoryLoadInTag;
import static com.product.sfa.utils.volley.Constants.SelAssetLODataInAHKeys;
import static com.product.sfa.utils.volley.Constants.SelAssetLODataInAHTag;
import static com.product.sfa.utils.volley.Constants.SelAssetReturnDataInAHPHP;
import static com.product.sfa.utils.volley.Constants.SelAssetReturnDataInAHTag;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.getCustomerActvityHeaderTag;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestTag;

public class ActionHistoryCustomerOperationDynamicActivity extends AppCompact implements ActionHistoryDynamicListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners {
    TextView tvCard1,tvCard2,tvMerchTransaction,tvActivityTitle,tvInvTransactn,tvCusTransactn,tvMerchTransactn,tvMerchTransactn2,tvMerchTransactn3,tvOpportunityCount,tvFieldServiceTransaction;
    ImageView ivCard1,ivCard2,ivExpandArrow,ivExpandArrow1;
    CardView cvCustomerOpportunity,cvCustomerVisit;
    CardView cvItmAvailability,cvItemPricing,cvComplaints,cvCompetitor,cvAssettracking;
    RecyclerView rvMerchDetails,rvCustDynamic,rvMerchDynamic;
    RelativeLayout rlTitle,rlBack;
    View albView;
    SwitchCompat sw_on_call;
    LanguageManager languageManager;
    boolean LO_CouVisibility = false;
    String customer_id, customer_code, customer_name, transaction_count, transaction_id, transaction_id_backup, customer_arabic,cus_start_datetime, cus_end_datetime;
    RecyclerView rv_dynamic,rv_customer_trans,rv_Merch_trans,rv_Merch_trans3,rv_Merch_trans2,rvFieldServiceTrans;
    RecyclerView.LayoutManager layoutManager;
    Animation fadeInAnimation;
    DynamicHomeAdapter dynamicHomeAdapter;
    DynamicHomeAdapter dynamicCustomerTransactionAdapter;
    DynamicHomeAdapter dynamicMerchTransactionAdapter;
    DynamicHomeAdapter dynamicMerchTransactionAdapter2;
    DynamicHomeAdapter dynamicMerchTransactionAdapter3;
    DynamicHomeAdapter dynamicFieldServiceTransactionAdapter;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();
    private ArrayList<DynamicArrayList> dynamicCustomerTransactionArraylists = new ArrayList<>();
    private ArrayList<DynamicArrayList> dynamicMerchTransactionArraylists = new ArrayList<>();
    private ArrayList<DynamicArrayList> dynamicMerchTransactionArraylists2 = new ArrayList<>();
    private ArrayList<DynamicArrayList> dynamicMerchTransactionArraylists3 = new ArrayList<>();
    private ArrayList<DynamicArrayList> dynamicFieldServiceTransactionArraylists = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> customer_list = new ArrayList<>();
    public ProgressBar progressBar;
//    String InvTransaction = "LI-LO-LT-LR-VT-IV-AST-ALO";
    String InvTransaction = LoginSharedPref.getRotInvtrans();
    String CusTransaction = LoginSharedPref.getRotCustrans();
    String MerchTransaction = LoginSharedPref.getRotMerchtrans();
    String FieldServiceTransaction = LoginSharedPref.getFieldServicetrans();
    private boolean hasNPData = false;
    private boolean hasNDData = false;
    private boolean hasRTNData = false;


    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_merch_details);
        layoutManager = new GridLayoutManager(this, 4) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 40;
//                lp.width = (getWidth() / getSpanCount()) - 30;
                return true;
            }
        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicHomeAdapter = new DynamicHomeAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdapter);
    }



    private ArrayList<DynamicArrayList> filterByVisibility() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible()) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }


    public void setDynamicCustRv() {
        rv_customer_trans = findViewById(R.id.rv_cus_trans_details);
        layoutManager = new GridLayoutManager(this, 4) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 40;
//                lp.width = (getWidth() / getSpanCount()) - 30;
                return true;
            }
        };
        rv_customer_trans.setHasFixedSize(true);
        rv_customer_trans.setLayoutManager(layoutManager);
        dynamicCustomerTransactionAdapter = new DynamicHomeAdapter(this, dynamicCustomerTransactionArraylists);
        rv_customer_trans.setAdapter(dynamicCustomerTransactionAdapter);
    }



    private ArrayList<DynamicArrayList> filterByCusTransaction() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicCustomerTransactionArraylists.size(); i++) {
            if (dynamicCustomerTransactionArraylists.get(i).isVisible()) {
                Alist.add(dynamicCustomerTransactionArraylists.get(i));
            }
        }
        return Alist;
    }

    public void setDynamicMerchRv() {
        rv_Merch_trans = findViewById(R.id.rv_merch_transactions);
        layoutManager = new GridLayoutManager(this, 4) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 10;
//                lp.width = (getWidth() / getSpanCount()) - 10;
                return true;
            }
        };
        rv_Merch_trans.setHasFixedSize(true);
        rv_Merch_trans.setLayoutManager(layoutManager);
        dynamicMerchTransactionAdapter = new DynamicHomeAdapter(this, dynamicMerchTransactionArraylists);
        rv_Merch_trans.setAdapter(dynamicMerchTransactionAdapter);
    }
    public void setDynamicMerchRv2() {
        rv_Merch_trans2 = findViewById(R.id.rv_merch_transactions2);
        layoutManager = new GridLayoutManager(this, 4) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 10;
//                lp.width = (getWidth() / getSpanCount()) - 10;
                return true;
            }
        };
        rv_Merch_trans2.setHasFixedSize(true);
        rv_Merch_trans2.setLayoutManager(layoutManager);
        dynamicMerchTransactionAdapter2 = new DynamicHomeAdapter(this, dynamicMerchTransactionArraylists2);
        rv_Merch_trans2.setAdapter(dynamicMerchTransactionAdapter2);
    }
    public void setDynamicMerchRv3() {
        rv_Merch_trans3 = findViewById(R.id.rv_merch_transactions3);
        layoutManager = new GridLayoutManager(this, 4) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 10;
//                lp.width = (getWidth() / getSpanCount()) - 10;
                return true;
            }
        };
        rv_Merch_trans3.setHasFixedSize(true);
        rv_Merch_trans3.setLayoutManager(layoutManager);
        dynamicMerchTransactionAdapter3 = new DynamicHomeAdapter(this, dynamicMerchTransactionArraylists3);
        rv_Merch_trans3.setAdapter(dynamicMerchTransactionAdapter3);
    }





    private ArrayList<DynamicArrayList> filterByMerchTransaction() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicMerchTransactionArraylists.size(); i++) {
            if (dynamicMerchTransactionArraylists.get(i).isVisible()) {
                Alist.add(dynamicMerchTransactionArraylists.get(i));
            }
        }
        return Alist;
    }
    private ArrayList<DynamicArrayList> filterByMerchTransaction2() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicMerchTransactionArraylists2.size(); i++) {
            if (dynamicMerchTransactionArraylists2.get(i).isVisible()) {
                Alist.add(dynamicMerchTransactionArraylists2.get(i));
            }
        }
        return Alist;
    }
    private ArrayList<DynamicArrayList> filterByMerchTransaction3() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicMerchTransactionArraylists3.size(); i++) {
            if (dynamicMerchTransactionArraylists3.get(i).isVisible()) {
                Alist.add(dynamicMerchTransactionArraylists3.get(i));
            }
        }
        return Alist;
    }

    public void setDynamicFieldServiceRv() {
        rvFieldServiceTrans = findViewById(R.id.rv_field_sevice_transactions);
        layoutManager = new GridLayoutManager(this, 4) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 10;
//                lp.width = (getWidth() / getSpanCount()) - 10;
                return true;
            }
        };
        rvFieldServiceTrans.setHasFixedSize(true);
        rvFieldServiceTrans.setLayoutManager(layoutManager);
        dynamicFieldServiceTransactionAdapter = new DynamicHomeAdapter(this, dynamicFieldServiceTransactionArraylists);
        rvFieldServiceTrans.setAdapter(dynamicFieldServiceTransactionAdapter);
    }

    private ArrayList<DynamicArrayList> filterByFieldServiceTransaction() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicFieldServiceTransactionArraylists.size(); i++) {
            if (dynamicFieldServiceTransactionArraylists.get(i).isVisible()) {
                Alist.add(dynamicFieldServiceTransactionArraylists.get(i));
            }
        }
        return Alist;
    }








    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InvoiceHeaderTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            LoadRequestHeaderTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolersTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            BrochureTableAdapter.init(this);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            InvReconfirmationHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            TransferInHeaderTableAdapter.init(this);
            TransferOutHeaderTableAdapter.init(this);
            LoaoutCouponHeaderTable.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_action_history_merch_dynamic);
            //  intentValues();
            cast();
            initValuesToViews();
            listeners();
            getOpportunityData();

            setDynamicRv();
            setDynamicCustRv();
            setDynamicMerchRv();
            setDynamicMerchRv2();
            setDynamicMerchRv3();
            setDynamicFieldServiceRv();

            setInitforFieldServiceTransactionData();
            getAssetLOReturnData();
            getReturnRequestData();
            getCreditNoteData();
            getDisputeRequestData();
            getPlanogramData();
            getCustomerFOCData();
            getFeedbackData();
            getExpiryData(" ");
            getCollectedCouponData();
            getReturnedCouponData();
            getIssuedCouponData();
            getAssetLoadInData();
            getBottleReturnLO();
            getOOSData();
            getReturnedEmptyBottleData();
            getCouponRedeemData();
            getSPecialPricedata();


            getcustomeractivitydata();
            getAssetData();
            getServiceRequestData();
            getServiceJobData();

            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getSPecialPricedata() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ConstantsNew.AHSelSpecialPriceRequestPHP)
                    .setKeys(AHSelSpecialPriceRequestKeys)
                    .setValues(new String[]{"",LoginSharedPref.getRouteId(),""})
                    .setTag(AHSelSpecialPriceRequestTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            //showAlertDialog("",  getResources().getString(R.string.alert),  getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", "");
        }
    }

    private void getcustomeractivitydata() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.getCustomerActvityHeaderPHP)
                        .setKeys(getCustomerActvityHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),"",""})
                        .setTag(getCustomerActvityHeaderTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
               // showAlertDialog("",  getResources().getString(R.string.alert),  getResources().getString(R.string.No_internet_connection),
              //          getResources().getString(R.string.ok), "", "");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getCouponRedeemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHSelCouponRedeemedHeaderPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponRedeemedHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),"",""})
                        .setTag(AHSelCouponRedeemedHeaderTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    protected void onResume() {
        super.onResume();

        tvInvTransactn.setVisibility(View.GONE);
        tvCusTransactn.setVisibility(View.GONE);
        tvMerchTransactn.setVisibility(View.GONE);
        tvMerchTransactn2.setVisibility(View.GONE);
        tvMerchTransactn3.setVisibility(View.GONE);
        tvFieldServiceTransaction.setVisibility(View.GONE);
        setInitData(); //for inventory transaction
        setInitforCustomerTransactionData();
        setInitforMerchandiserTransactionData();
        setInitforMerchandiserTransactionData2();  //outlet activity
        setInitforMerchandiserTransactionData3();
//        setInitforFieldServiceTransactionData();
        enableButton();
//        getAssetAddingData();
//        getAssetRemovingData();

        getReturnRequestData();
        getItemAvailData();
        getCreditNoteData();
        getDisputeRequestData();
        getPlanogramData();
        getCustomerFOCData();
        getFeedbackData();
        getExpiryData("");
        getSPecialPricedata();

        getOOSData();
        getCollectedCouponData();
        getReturnedCouponData();
        getBottleReturnLO();
        getReturnedEmptyBottleData();
        getCouponRedeemData();
        getIssuedCouponData();
        getAssetLoadInData();
        //getAssetLONPData();
        getAssetLOReturnData();

        getcustomeractivitydata();
         getAssetData();

    }

    private void setInitData() {
        dynamicArrayLists.clear();
        String[] name = {getResources().getString(R.string.load_report)
                ,getResources().getString(R.string.load_transfer), getResources().getString(R.string.Van_To_Van_Transfer), getResources().getString(R.string.load_request), getResources().getString(R.string.load_out),getResources().getString(R.string.inv_reconfirmation),
                getResources().getString(R.string.coupon_collection),getResources().getString(R.string.coupon_return),getResources().getString(R.string.Asset_LoadIn),getResources().getString(R.string.Asset_load_out)};
        String[] id = {"1", "2", "3", "4", "5","22","35","36","40","41"};
        int[] img = {R.drawable.loadin, R.drawable.transfer, R.drawable.loadout, R.drawable.lr, R.drawable.loadout,R.drawable.irc
                ,R.drawable.collectionnn,R.drawable.returnnn,R.drawable.asset_loadin,R.drawable.asset_loadout};

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }

        dynamicHomeAdapter.updateList(filterByVisibility());
        // initValuesToViews();
    }

    public void OnClick(String id) {
        switch (id) {
            case "1": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, LoadInHomeActionHistoryActivity.class);
                startActivity(intent);
            }
            break;
            case "2": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AhLoadOutActivity.class);
                intent.putExtra("isPage", "ahInventoryTransfer");
                startActivity(intent);
            }
            break;
            case "3": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, VanToVanTransferAHActivity.class);
                startActivity(intent);
            }
            break;
            case "4": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AhLoadRequestHeaderActivity.class);
                startActivity(intent);
            }
            break;
            case "5": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AhLoadOutActivity.class);
                intent.putExtra("isPage", "ahInventoryLoadOut");
                startActivity(intent);
            }
            break;
            case "6": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, InvoiceListActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "7": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CollectionHomeHistoryActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "8": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ArCollectionHomeHistoryActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "9": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AdvPaymentHomeHistoryActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("cus_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

            case "10":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHOutOfStockHeaderActivity.class);

//                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, OutOfStkAhHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }

            break;
            case "11": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ItemAvailabilityAhHomeHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "12":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ItemPricingHeaderAhHomeActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }

            break;
            case "13": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CustomerInventoryAhHomeHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "14": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHCustomerComplaintsListActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "15": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, SurveyAHHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

//            case "16":{
//                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CoolersActivity.class);
//                intent.putExtra("fromPage", "ahHome");
//                intent.putExtra("customer_id", " ");
//                intent.putExtra("transaction_id", " ");
//                startActivity(intent);
//            }
//            break;
            case "16": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHCompetitorActivitiesListingActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "17": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, DisplayAgreementHomeActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "18": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, TaskHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "19": {
//                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CustomerActivity.class);
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHCustomerActivityHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "20": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CustomerRequestActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "21": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ImageCaptureAhHomeActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("custID", " ");
                intent.putExtra("transaction_id", " ");
                intent.putExtra("intentFlag", "before");
                startActivity(intent);
            }
            break;

            case "22": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, InvReconfirmationHeaderAhActivity.class);
                startActivity(intent);
            }
            break;
//            case "23": {
//                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AssetAddingRequestActivity.class);
//                intent.putExtra("fromPage", "ahHome");
//                intent.putExtra("custID", "");
//                startActivity(intent);
//            }
//            break;
//            case "24": {
//                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AssetRemovingActivity.class);
//                intent.putExtra("fromPage", "ahHome");
//                intent.putExtra("custID", "");
//
//                startActivity(intent);
//            }
//            break;
            case "23": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ServiceRequestActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("custID", "");
                intent.putExtra("transaction_id", " ");
                intent.putExtra("intentFlag", "before");
                startActivity(intent);
            }
            break;
            case "24": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AllServiceJobActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("custID", "");
                startActivity(intent);
            }
            break;
            case "25": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHAssetDynamicActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }

            break;
            case "28": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ReturnRequestAHHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", " ");

                startActivity(intent);
            }
            break;
            case "29": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, DisputeRequestActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;

            case "30": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CreditNoteHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "31": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, PlanogramHeaderActivity.class);
                intent.putExtra("fromPage", "ahHome");
                startActivity(intent);
            }
            break;
            case "32": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHCustomerFOCActivity.class);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "33": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHFeedbackHeaderActivity.class);
                intent.putExtra("fromPage", "acthis");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "34": {
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, ExpiryAlertAHActivity.class);
                startActivity(intent);
            }
            break;
            case "35":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHCouponCollectionActivity.class);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "36":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHCouponReturnActivity.class);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "37":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHIssuedCouponHeaderAcitvity.class);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "39":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, CouponRedeemAhHeaderActivity.class);
                intent.putExtra("fromPage", "");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;

            case "38":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHReturnEmptyBottleHeaderActivity.class);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;
            case "40":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AssetLoadInAHActivity.class);
                startActivity(intent);
            }
            break;
            case "41":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AssetLoadoutActivity.class);
                startActivity(intent);
            }
            break;
            case "42":{
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AHSpecialPriceHeaderActivity.class);
                intent.putExtra("fromPage", "acthis");
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                startActivity(intent);
            }
            break;

        default:
        break;
    }
    }


    private void setInitforCustomerTransactionData() {
        dynamicCustomerTransactionArraylists.clear();
        String[] name = {getResources().getString(R.string.Sales_Invoices), getResources().getString(R.string.order_request), getResources().getString(R.string.AR_collection), getResources().getString(R.string.Advance_Payment),getResources().getString(R.string.coupon_issuing),getResources().getString(R.string.Bottle_return),getResources().getString(R.string.coupon_redeem)};
        String[] id = {"6", "7", "8", "9","37","38","39"};
        int[] img = {R.drawable.sales, R.drawable.orderreq, R.drawable.ar2, R.drawable.advance2,R.drawable.coupon,R.drawable.bottles,R.drawable.redeem};

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicCustomerTransactionArraylists.add(list);
        }

//




        dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());
        // initValuesToViews();
    }

    public void OnClickCustomer(String id) {
        switch (id){



            default:
                break;
        }
    }


    String[] name2 = {"Out Of Stock10", "Item\nAvailability11",
            "Item Pricing12", "Customer\nInventory13",
            "Customer\nComplaints14", "Survey15",
            "Competitor\nActivities16", "Display\nAgreements17",
            "Task18", "Customer\nActivity19",
            "Request20", "Image Capture21"};
    String[] id2 = {"10", "11",
            "12","13",
            "14","15",
            "16","17",
            "18","19",
            "20","21"};

    private void setInitforMerchandiserTransactionData() {
        dynamicMerchTransactionArraylists.clear();
        String[] name = {getResources().getString(R.string.Item_Pricing), getResources().getString(R.string.Item_Availability),
                getResources().getString(R.string.Out_Of_Stock),getResources().getString(R.string.Customer_Inventory),

        };
        String[] id = {"12", "11",
                "10","13"
        };

        int[] img = {R.drawable.pricing, R.drawable.itemavailability1, R.drawable.outofstock, R.drawable.inventory};

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicMerchTransactionArraylists.add(list);
        }

        dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());

    }
    private void setInitforMerchandiserTransactionData2() {
        dynamicMerchTransactionArraylists2.clear();

        String[] name = {getResources().getString(R.string.Competitor_Activities),getResources().getString(R.string.Survey),
                getResources().getString(R.string.Task),getResources().getString(R.string.Image_Capture),

                getResources().getString(R.string.Display_Agreement),
                getResources().getString(R.string.Customer_Activity),getResources().getString(R.string.Planogram),
        };
        String[] id = {"16","15",
                "18","21",
                "17","19","31",
        };
        int[] img = {R.drawable.competitor, R.drawable.survey,
                R.drawable.task1, R.drawable.initial,
                R.drawable.displayagreement1,
                R.drawable.activity,R.drawable.planogram};

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicMerchTransactionArraylists2.add(list);
        }

        dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());

    }
    private void setInitforMerchandiserTransactionData3() {
        dynamicMerchTransactionArraylists3.clear();
        String[] name = {getResources().getString(R.string.Customer_Complaints),
                getResources().getString(R.string.requests),getResources().getString(R.string.ReturnRequest),getResources().getString(R.string.dispute_request),getResources().getString(R.string.credit_note_request),getResources().getString(R.string.foc_request),getResources().getString(R.string.feedback),getResources().getString(R.string.Expiry_alert),getResources().getString(R.string.Special_Price_Request)};
        String[] id = {
                "14","20",
                "28","29",
                "30","32","33","34","42"};
        int[] img = {R.drawable.badreview, R.drawable.request,
                R.drawable.srrr, R.drawable.dr,R.drawable.cnr,R.drawable.freegood,R.drawable.feed,R.drawable.expiry,R.drawable.cnr};

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicMerchTransactionArraylists3.add(list);
        }

        dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());

    }

    public void OnClickMerchandiser(String id) {
        switch (id){

            default:
                break;
        }
    }

    private void setInitforFieldServiceTransactionData() {
        dynamicFieldServiceTransactionArraylists.clear();
//        String[] name = {getResources().getString(R.string.asset_adding_requests)
//                , getResources().getString(R.string.asset_remove_request),
//                getResources().getString(R.string.service_request), getResources().getString(R.string.service_job),getResources().getString(R.string.asset_tracking),getResources().getString(R.string.assets)};
//        String[] id = {"23", "24", "25","26","27","28"};
//        int[] img = {R.drawable.adding, R.drawable.remove1, R.drawable.sr, R.drawable.sj, R.drawable.asset,R.drawable.asset};

        String[] name = {getResources().getString(R.string.service_request), getResources().getString(R.string.service_job),getResources().getString(R.string.assets)};
        String[] id = {"23", "24", "25"};
        int[] img = {R.drawable.sr, R.drawable.service_job_new, R.drawable.asset };

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicFieldServiceTransactionArraylists.add(list);
        }





        dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

    }

    public void OnClickFieldService(String id) {
        switch (id){




            default:
                break;
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.action_history);
        if (LoginSharedPref.getEnableOptCreation().equals("Y")) {
            cvCustomerOpportunity.setVisibility(View.VISIBLE);
        }
        else {
            cvCustomerOpportunity.setVisibility(View.GONE);
        }
//        tvCusCode.setText(customer_code);
//        if (languageManager.getLang().equals("en")){
//            tvCsName.setText(customer_name);}
//        else{
//            tvCsName.setText(customer_arabic);}
//
//        DateTimeModel dateTimeModel = new DateTimeModel();
//        dateTimeModel.setValue(cus_start_datetime);
//        dateTimeModel.setFromFormat("yyyyMMdd HH:mm:ss");
//        dateTimeModel.setToFormat("HH:mm");
//        DateTimeModel dateTimeModel2 = new DateTimeModel();
//        tvStartTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));
//
//        try {
//            dateTimeModel2.setValue(cus_end_datetime);
//            dateTimeModel2.setFromFormat("yyyyMMdd HH:mm:ss");
//            dateTimeModel2.setToFormat("HH:mm");
//
//            tvExitTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));
//
//            if(cus_end_datetime.equals(""))
//            {
//                tvExit.setVisibility(View.GONE);
//                cvExit.setVisibility(View.GONE);
//                tvExitTime.setVisibility(View.GONE);
//            }
//        }
//        catch (Exception ex)
//        {
//            tvExit.setVisibility(View.GONE);
//            cvExit.setVisibility(View.GONE);
//            tvExitTime.setVisibility(View.GONE);
//        }



    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();

            });

            cvCustomerVisit.setOnClickListener(view -> {
                cvCustomerVisit.startAnimation(fadeInAnimation);
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, AhCustomerListActivity.class);
                startActivity(intent);
                finish();
            });
            cvCustomerOpportunity.setOnClickListener(view -> {
                cvCustomerOpportunity.startAnimation(fadeInAnimation);
                Intent intent = new Intent(ActionHistoryCustomerOperationDynamicActivity.this, OpportunityHeaderActivity.class);
                startActivity(intent);
            });


    //        cvOrderRequest.setOnClickListener(view -> {
    //            Intent intent = new Intent(Ah_Customer_Operation_Activity.this, CollectionHomeHistoryActivity.class);
    //            intent.putExtra("transaction_id",transaction_id);
    //            intent.putExtra("cus_id",cus_id);
    //            intent.putExtra("fromPage","CusOp");
    //            startActivity(intent);
    //
    //        });
    //
    //        cvArCollection.setOnClickListener(view -> {
    //            Intent intent = new Intent(Ah_Customer_Operation_Activity.this, ArCollectionHomeHistoryActivity.class);
    //            intent.putExtra("transaction_id",transaction_id);
    //            intent.putExtra("cus_id",cus_id);
    //            intent.putExtra("fromPage","CusOp");
    //            startActivity(intent);
    //        });
    //
    //        cvSalesJob.setOnClickListener(view -> {
    //            Intent intent = new Intent(Ah_Customer_Operation_Activity.this, InvoiceListActivity.class);
    //            intent.putExtra("transaction_id",transaction_id);
    //            intent.putExtra("cus_id",cus_id);
    //            intent.putExtra("fromPage","CusOp");
    //            startActivity(intent);
    //        });
    //
    //        cvAdavancePayment.setOnClickListener(view -> {
    //            Intent intent = new Intent(Ah_Customer_Operation_Activity.this, AdvPaymentHomeHistoryActivity.class);
    //            intent.putExtra("transaction_id",transaction_id);
    //            intent.putExtra("cus_id",cus_id);
    //            intent.putExtra("fromPage","CusOp");
    //            startActivity(intent);
    //        });
    //        cvMerchandising.setOnClickListener(view -> {
    //            Intent intent = new Intent(Ah_Customer_Operation_Activity.this, MerchandisingHomeActivity.class);
    //            intent.putExtra("customer_id",cus_id);
    //            intent.putExtra("transaction_id",transaction_id);
    //            intent.putExtra("fromPage","ah");
    //
    //            startActivity(intent);
    //        });
    //        cvMerchandisingOthers.setOnClickListener(view -> {
    //            Intent intent = new Intent(Ah_Customer_Operation_Activity.this, AhMerchOthersActivity.class);
    //            intent.putExtra("customer_id",cus_id);
    //            intent.putExtra("transaction_id",transaction_id);
    //            intent.putExtra("fromPage","ah");
    //            startActivity(intent);
    //        });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
           // showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void enableButton(){

        ArrayList<LoadHeaderDataModel> loadInList = new ArrayList<>();
        loadInList.addAll(LoadHeaderTableAdapter.getAllLoadHeaderData());
        if(loadInList.size() == 0){
//            cvLoadIn.setEnabled(false);
//            cvLoadIn.setAlpha(0.5f);
            dynamicArrayLists.get(0).setVisible(false);
            dynamicArrayLists.get(0).setEnable(false);

        }else {
//            cvLoadIn.setEnabled(true);
//            cvLoadIn.setAlpha(1f);

            if (InvTransaction.contains("LI")) {
                dynamicArrayLists.get(0).setVisible(true);
                dynamicArrayLists.get(0).setEnable(true);
            }
            else {
                dynamicArrayLists.get(0).setVisible(false);
                dynamicArrayLists.get(0).setEnable(false);
            }

        }



        ArrayList<LoadOutHeaderDataModel> loadOutGood = new ArrayList<>();
        loadOutGood.addAll(LoadOutHeaderTableAdapter.getAllLoadOutHeaderData());
        ArrayList<LoadOutBadHeaderDataModel> loadOutBad = new ArrayList<>();
        loadOutBad.addAll(LoadOutBadHeaderTableAdapter.getAllLoadOutBadHeaderData());
        if(loadOutGood.size() == 0 && loadOutBad.size() == 0){
//            cvLoadOut.setEnabled(false);
//            cvLoadOut.setAlpha(0.5f);
            dynamicArrayLists.get(4).setVisible(false);
            dynamicArrayLists.get(4).setEnable(false);
            LO_CouVisibility = false;

        }else {
//            cvLoadOut.setEnabled(true);
//            cvLoadOut.setAlpha(1f);
            if (InvTransaction.contains("LO")) {
                dynamicArrayLists.get(4).setVisible(true);
                dynamicArrayLists.get(4).setEnable(true);
                LO_CouVisibility = true;

            }
            else {
                dynamicArrayLists.get(4).setVisible(false);
                dynamicArrayLists.get(4).setEnable(false);
            }

        }


        ArrayList<LoadOutBadHeaderDataModel> loadTransferBList = new ArrayList<>();
        loadTransferBList.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
        ArrayList<LoadOutHeaderDataModel> loadTransferGList = new ArrayList<>();
        loadTransferGList.addAll(LoadOutHeaderTableAdapter.getAllLoadTransferGoodHeaderData());
        ArrayList<LoadOutHeaderDataModel> loadTransferbottleList = new ArrayList<>();
        loadTransferbottleList.addAll(LoaoutCouponHeaderTable.getAllLoadTransferGoodHeaderData());

        if(loadTransferBList.size() == 0 && loadTransferGList.size() == 0 && loadTransferbottleList.size() ==0){
//            cvLoadTransfer.setEnabled(false);
//            cvLoadTransfer.setAlpha(0.5f);
            dynamicArrayLists.get(1).setVisible(false);
            dynamicArrayLists.get(1).setEnable(false);


        }else {
//            cvLoadTransfer.setEnabled(true);
//            cvLoadTransfer.setAlpha(1f);
            if (InvTransaction.contains("LT")) {
                dynamicArrayLists.get(1).setVisible(true);
                dynamicArrayLists.get(1).setEnable(true);

            }
            else {
                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
            }

        }



        ArrayList<LoadRequestHeaderDataModel> loadRequestList = new ArrayList<>();
        loadRequestList.addAll(LoadRequestHeaderTableAdapter.getAllLoadRequestHeaderHistoryData("c"));
        if(loadRequestList.size() == 0){
//            cvLoadRequest.setEnabled(false);
//            cvLoadRequest.setAlpha(0.5f);
            dynamicArrayLists.get(3).setVisible(false);
            dynamicArrayLists.get(3).setEnable(false);

        }else {
//            cvLoadRequest.setEnabled(true);
//            cvLoadRequest.setAlpha(1f);
            if (InvTransaction.contains("LR")) {
                dynamicArrayLists.get(3).setVisible(true);
                dynamicArrayLists.get(3).setEnable(true);

            }
            else {
                dynamicArrayLists.get(3).setVisible(false);
                dynamicArrayLists.get(3).setEnable(false);
            }

        }


        ArrayList<VanTransferDataModel> TranIn = new ArrayList<>();
        TranIn.addAll(TransferInHeaderTableAdapter.getAllTransferInAHHeaderData());
        ArrayList<VanTransferDataModel> TranOut = new ArrayList<>();
        TranOut.addAll(TransferOutHeaderTableAdapter.getAllTransferOutAHHeaderData());
        if(TranOut.size() == 0 && TranIn.size() == 0){
//            cvVanToVan.setEnabled(false);
//            cvVanToVan.setAlpha(0.5f);
            dynamicArrayLists.get(2).setVisible(false);
            dynamicArrayLists.get(2).setEnable(false);

        }else {
//            cvVanToVan.setEnabled(true);
//            cvVanToVan.setAlpha(1f);

            if (InvTransaction.contains("VT")) {
                dynamicArrayLists.get(2).setVisible(true);
                dynamicArrayLists.get(2).setEnable(true);

            }
            else {
                dynamicArrayLists.get(2).setVisible(false);
                dynamicArrayLists.get(2).setEnable(false);
            }

        }

        ArrayList<InvReconfirmDataModel> invList = new ArrayList<>();
        invList.addAll(InvReconfirmationHeaderTableAdapter.getAllHeaderData());
        if(invList.size() == 0){

            dynamicArrayLists.get(5).setVisible(false);
            dynamicArrayLists.get(5).setEnable(false);


        }else {
            if (InvTransaction.contains("IV")) {
                dynamicArrayLists.get(5).setVisible(true);
                dynamicArrayLists.get(5).setEnable(true);

            }
            else {
                dynamicArrayLists.get(5).setVisible(false);
                dynamicArrayLists.get(5).setEnable(false);
            }

        }

//        CustomerTransaction

        ArrayList<CollectionHeaderDataModel> collectionArrayList = new ArrayList<>();
        //collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataForAhHome());
        collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataForAhHomeNew());
        if (collectionArrayList.size() == 0) {
//            cvOrder.setEnabled(false);
//            cvOrder.setAlpha(0.5f);
            dynamicCustomerTransactionArraylists.get(1).setVisible(false);
            dynamicCustomerTransactionArraylists.get(1).setEnable(false);
        } else {
//            cvOrder.setEnabled(true);
//            cvOrder.setAlpha(1f);
            if (CusTransaction.contains("OR")) {
                dynamicCustomerTransactionArraylists.get(1).setVisible(true);
                dynamicCustomerTransactionArraylists.get(1).setEnable(true);

            }
            else {
                dynamicCustomerTransactionArraylists.get(1).setVisible(false);
                dynamicCustomerTransactionArraylists.get(1).setEnable(false);
            }
        }
        ArrayList<AdvPaymentHeaderDataModel> arArrayList2 = new ArrayList<>();
        arArrayList2.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvancePaymentHeaderDataForAhHome());
        if (arArrayList2.size() == 0) {
//            cvAdavancePayment.setEnabled(false);
//            cvAdavancePayment.setAlpha(0.5f);
            dynamicCustomerTransactionArraylists.get(3).setVisible(false);
            dynamicCustomerTransactionArraylists.get(3).setEnable(false);
        } else {
//            cvAdavancePayment.setEnabled(true);
//            cvAdavancePayment.setAlpha(1f);
            if (CusTransaction.contains("AD")) {
                dynamicCustomerTransactionArraylists.get(3).setVisible(true);
                dynamicCustomerTransactionArraylists.get(3).setEnable(true);

            }
            else {
                dynamicCustomerTransactionArraylists.get(3).setVisible(false);
                dynamicCustomerTransactionArraylists.get(3).setEnable(false);
            }
        }
        ArrayList<ARCollectionHeaderDataModel> arArrayList1 = new ArrayList<>();
        arArrayList1.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderDataForAhHome());
        if (arArrayList1.size() == 0) {
//            cvArCollections.setEnabled(false);
//            cvArCollections.setAlpha(0.5f);
            dynamicCustomerTransactionArraylists.get(2).setVisible(false);
            dynamicCustomerTransactionArraylists.get(2).setEnable(false);
        } else {
//            cvArCollections.setEnabled(true);
//            cvArCollections.setAlpha(1f);
            if (CusTransaction.contains("AR")) {
                dynamicCustomerTransactionArraylists.get(2).setVisible(true);
                dynamicCustomerTransactionArraylists.get(2).setEnable(true);

            }
            else {
                dynamicCustomerTransactionArraylists.get(2).setVisible(false);
                dynamicCustomerTransactionArraylists.get(2).setEnable(false);
            }
        }
        ArrayList<SalesHeaderDataModel> salesArrayList = new ArrayList<>();
        salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoiceDataForAhHome("'SL','GR','BR','FC'"));
        if (salesArrayList.size() == 0) {
//            cvSales.setEnabled(false);
//            cvSales.setAlpha(0.5f);
            dynamicCustomerTransactionArraylists.get(0).setVisible(false);
            dynamicCustomerTransactionArraylists.get(0).setEnable(false);
        } else {
            if (CusTransaction.contains("SJ")) {
                dynamicCustomerTransactionArraylists.get(0).setVisible(true);
                dynamicCustomerTransactionArraylists.get(0).setEnable(true);

            }
            else {
                dynamicCustomerTransactionArraylists.get(0).setVisible(false);
                dynamicCustomerTransactionArraylists.get(0).setEnable(false);
            }
        }


        if (ItemPricingTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            if (MerchTransaction.contains("ITP")) {
                dynamicMerchTransactionArraylists.get(0).setVisible(true);//
                dynamicMerchTransactionArraylists.get(0).setEnable(true);//

            }
            else {
                dynamicMerchTransactionArraylists.get(0).setVisible(false);//
                dynamicMerchTransactionArraylists.get(0).setEnable(false);//
            }
        }else{
            dynamicMerchTransactionArraylists.get(0).setVisible(false);//
            dynamicMerchTransactionArraylists.get(0).setEnable(false);//
        }


//        if (ItemAvilabiltyTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
//            if (MerchTransaction.contains("ITA")) {
//                dynamicMerchTransactionArraylists.get(1).setVisible(true);
//                dynamicMerchTransactionArraylists.get(1).setEnable(true);
//
//            }
//            else {
//                dynamicMerchTransactionArraylists.get(1).setVisible(false);
//                dynamicMerchTransactionArraylists.get(1).setEnable(false);
//            }
//        }else{
//            dynamicMerchTransactionArraylists.get(1).setVisible(false);
//            dynamicMerchTransactionArraylists.get(1).setEnable(false);
//        }

        if(OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            if (MerchTransaction.contains("OOS")) {
                dynamicMerchTransactionArraylists.get(2).setVisible(true);//
                dynamicMerchTransactionArraylists.get(2).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists.get(2).setVisible(false);
                dynamicMerchTransactionArraylists.get(2).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists.get(2).setVisible(false);
            dynamicMerchTransactionArraylists.get(2).setEnable(false);
        }
//        if(OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
//            if (MerchTransaction.contains("OOS")) {
//                dynamicMerchTransactionArraylists.get(2).setVisible(true);//
//                dynamicMerchTransactionArraylists.get(2).setEnable(true);
//
//            }
//            else {
//                dynamicMerchTransactionArraylists.get(2).setVisible(false);
//                dynamicMerchTransactionArraylists.get(3).setEnable(false);
//            }
//        }else{
//            dynamicMerchTransactionArraylists.get(2).setVisible(false);
//            dynamicMerchTransactionArraylists.get(2).setEnable(false);
//        }

        if(InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            if (MerchTransaction.contains("CUI")) {
                dynamicMerchTransactionArraylists.get(3).setVisible(true);
                dynamicMerchTransactionArraylists.get(3).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists.get(3).setVisible(false);
                dynamicMerchTransactionArraylists.get(3).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists.get(3).setVisible(false);
            dynamicMerchTransactionArraylists.get(3).setEnable(false);
        }


//        String[] name2 = {"Out Of Stock10", "Item\nAvailability11",
//                "Item Pricing12", "Customer\nInventory13",
//                "Customer\nComplaints14", "Survey15",
//                "Competitor\nActivities16", "Display\nAgreements17",
//                "Task18", "Customer\nActivity19",
//                "Request20", "Image Capture21"};
//        String[] name = {"Competitor\nActivities","Survey",
//                "Task","Image Capture",
//
//                "Display\nAgreements",
//                "Customer\nActivity",
//        };
//
        if (CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            if (MerchTransaction.contains("CUC")) {
                dynamicMerchTransactionArraylists3.get(0).setVisible(true);
                dynamicMerchTransactionArraylists3.get(0).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists3.get(0).setVisible(false);
                dynamicMerchTransactionArraylists3.get(0).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists3.get(0).setVisible(false);
            dynamicMerchTransactionArraylists3.get(0).setEnable(false);
        }
        String date_time_string = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY);
        String date = "";
        String[] dateTimeParts = date_time_string.split("\\|");
        date = dateTimeParts[0].trim();
       // if(NewRequestTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
        if(NewRequestTableAdapter.getCount(date)>0){
            if (MerchTransaction.contains("CUR")) {
                dynamicMerchTransactionArraylists3.get(1).setVisible(true);
                dynamicMerchTransactionArraylists3.get(1).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists3.get(1).setVisible(false);
                dynamicMerchTransactionArraylists3.get(1).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists3.get(1).setVisible(false);
            dynamicMerchTransactionArraylists3.get(1).setEnable(false);
        }


//        if (CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot()) {
//            if (MerchTransaction.contains("AT")) {
//                dynamicMerchTransactionArraylists.get(6).setVisible(true);
//                dynamicMerchTransactionArraylists.get(6).setEnable(true);
//
//            }
//            else {
//                dynamicMerchTransactionArraylists.get(6).setVisible(false);
//                dynamicMerchTransactionArraylists.get(6).setEnable(false);
//            }
//        }else{
//            dynamicMerchTransactionArraylists.get(6).setVisible(false);
//            dynamicMerchTransactionArraylists.get(6).setEnable(false);
//        }
        if (CompetitorActivitiesTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            if (MerchTransaction.contains("COA")) {
                dynamicMerchTransactionArraylists2.get(0).setVisible(true);
                dynamicMerchTransactionArraylists2.get(0).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists2.get(0).setVisible(false);
                dynamicMerchTransactionArraylists2.get(0).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists2.get(0).setVisible(false);
            dynamicMerchTransactionArraylists2.get(0).setEnable(false);
        }
        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNotForAh()){
            if (MerchTransaction.contains("SUY")) {
                dynamicMerchTransactionArraylists2.get(1).setVisible(true);
                dynamicMerchTransactionArraylists2.get(1).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists2.get(1).setVisible(false);
                dynamicMerchTransactionArraylists2.get(1).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists2.get(1).setVisible(false);
            dynamicMerchTransactionArraylists2.get(1).setEnable(false);
        }

        if(CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
            if (MerchTransaction.contains("TAS")) {
                dynamicMerchTransactionArraylists2.get(2).setVisible(true);
                dynamicMerchTransactionArraylists2.get(2).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists2.get(2).setVisible(false);
                dynamicMerchTransactionArraylists2.get(2).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists2.get(2).setVisible(false);
            dynamicMerchTransactionArraylists2.get(2).setEnable(false);
        }




        if(CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome("before")){
            if (MerchTransaction.contains("IMC")) {
                dynamicMerchTransactionArraylists2.get(3).setVisible(true);
                dynamicMerchTransactionArraylists2.get(3).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists2.get(3).setVisible(false);
                dynamicMerchTransactionArraylists2.get(3).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists2.get(3).setVisible(false);
            dynamicMerchTransactionArraylists2.get(3).setEnable(false);
        }

        float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCountForAhHome( "DA");
        if (DisplayAgreementCount > 0) {
            if (MerchTransaction.contains("DIA")) {
                dynamicMerchTransactionArraylists2.get(4).setVisible(true);
                dynamicMerchTransactionArraylists2.get(4).setEnable(true);

            }
            else {
                dynamicMerchTransactionArraylists2.get(4).setVisible(false);
                dynamicMerchTransactionArraylists2.get(4).setEnable(false);
            }
        }else{
            dynamicMerchTransactionArraylists2.get(4).setVisible(false);
            dynamicMerchTransactionArraylists2.get(4).setEnable(false);
        }

//        if(CusActivityDetailTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()){
//            if (MerchTransaction.contains("CUA")) {
//                dynamicMerchTransactionArraylists2.get(5).setVisible(true);
//                dynamicMerchTransactionArraylists2.get(5).setEnable(true);
//
//            }
//            else {
//                dynamicMerchTransactionArraylists2.get(5).setVisible(false);
//                dynamicMerchTransactionArraylists2.get(5).setEnable(false);
//            }
//        }else{
//            dynamicMerchTransactionArraylists2.get(5).setVisible(false);
//            dynamicMerchTransactionArraylists2.get(5).setEnable(false);
//        }
//

        dynamicHomeAdapter.updateList(filterByVisibility());
        dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());
        dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());
        dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
        dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());
        if (CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot()) {
            //  if (MerchTransaction.contains("AT")) {
            dynamicFieldServiceTransactionArraylists.get(2).setVisible(true);
            dynamicFieldServiceTransactionArraylists.get(2).setEnable(true);

//            }
//            else {
//                dynamicFieldServiceTransactionArraylists.get(4).setVisible(false);
//                dynamicFieldServiceTransactionArraylists.get(4).setEnable(false);
//            }
        }else{
            dynamicFieldServiceTransactionArraylists.get(2).setVisible(false);
            dynamicFieldServiceTransactionArraylists.get(2).setEnable(false);
        }


        dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());
        for (int i=0;i<dynamicArrayLists.size();i++){
            if (dynamicArrayLists.get(i).isVisible){
                tvInvTransactn.setVisibility(View.VISIBLE);
                break;
            }
        }
        for (int i=0;i<dynamicMerchTransactionArraylists.size();i++){    //inventory monitoring
            if (dynamicMerchTransactionArraylists.get(i).isVisible){
                tvMerchTransactn.setVisibility(View.VISIBLE);
                break;
            }
        }
        for (int i=0;i<dynamicMerchTransactionArraylists2.size();i++){
            if (dynamicMerchTransactionArraylists2.get(i).isVisible){
                tvMerchTransactn2.setVisibility(View.VISIBLE);
                break;
            }
        }
        for (int i=0;i<dynamicMerchTransactionArraylists3.size();i++){
            if (dynamicMerchTransactionArraylists3.get(i).isVisible){
                tvMerchTransactn3.setVisibility(View.VISIBLE);
                break;
            }
        }
        for (int i=0;i<dynamicCustomerTransactionArraylists.size();i++){
            if (dynamicCustomerTransactionArraylists.get(i).isVisible){
                tvCusTransactn.setVisibility(View.VISIBLE);
                break;
            }
        }

    }





    private void intentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            customer_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            cus_start_datetime = getIntent().getStringExtra("cus_start_datetime");
            cus_end_datetime = getIntent().getStringExtra("cus_end_datetime");
            customer_name = getIntent().getStringExtra("customer_name");
            customer_code = getIntent().getStringExtra("customer_code");
            customer_arabic = getIntent().getStringExtra("cus_Arabic");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }


    private void cast(){
        tvCard1=findViewById(R.id.tv_card_1);
        tvCard2=findViewById(R.id.tv_card_2);
        tvInvTransactn=findViewById(R.id.tv_merch_transaction);
        tvCusTransactn=findViewById(R.id.tv_cus_transaction);
        tvMerchTransactn=findViewById(R.id.tv_merch_transactions);
        tvMerchTransactn2=findViewById(R.id.tv_merch_transactions2);
        tvMerchTransactn3=findViewById(R.id.tv_merch_transactions3);
        tvFieldServiceTransaction=findViewById(R.id.tv_field_transactions);
        tvInvTransactn=findViewById(R.id.tv_merch_transaction);
        ivCard1=findViewById(R.id.iv_card_1);
        ivCard2=findViewById(R.id.iv_card_2);
        ivExpandArrow=findViewById(R.id.iv_expand_arrow);
        ivExpandArrow1=findViewById(R.id.iv_expand_arrow1);
        cvCustomerOpportunity=findViewById(R.id.cv_customer_opportunity);
        cvCustomerVisit=findViewById(R.id.cv_customer_visit);
        rvMerchDetails=findViewById(R.id.rv_merch_details);
        albView = findViewById(R.id.abl_customer_selection);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        rvCustDynamic=findViewById(R.id.rv_cus_trans_details);
        rv_Merch_trans = findViewById(R.id.rv_merch_transactions);
        rvFieldServiceTrans = findViewById(R.id.rv_field_sevice_transactions);
        tvOpportunityCount = findViewById(R.id.tv_opportunity_count);
        progressBar = new ProgressBar(this);
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);

    }
    private void getDisputeRequestData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetDisputeRequestHeaderPHP)
                        .setTag(GetDisputeRequestHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetDisputeRequestHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),"",""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            dynamicMerchTransactionArraylists3.get(3).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(3).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getPlanogramData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetPlanogramHeaderPHP)
                        .setTag(GetPlanogramHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetPlanogramHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),"",""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            dynamicMerchTransactionArraylists3.get(3).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(3).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getCreditNoteData(){
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelCreditNoteHeaderPHP)
                        .setTag(Constants.SelCreditNoteHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.SelCreditNoteHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),"",""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            dynamicMerchTransactionArraylists3.get(4).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(4).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
           // showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getCustomerFOCData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHCustomerFOCListPHP)
                        .setTag(AHCustomerFOCListTag)
                        .setListener(this)
                        .setKeys(Constants.AHCustomerFOCListKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),"",""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            dynamicMerchTransactionArraylists3.get(3).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(3).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getFeedbackData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetFeedbackHeaderPHP)
                        .setKeys(GetFeedbackHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),"",""})
                        .setTag(GetFeedbackHeaderTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
    //            dynamicMerchTransactionArraylists3.get(3).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(3).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getExpiryData(String sectionValue) {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHExpiryNotificationPhp)
                        .setListener(this)
                        .setKeys(AHExpiryNotificationKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),sectionValue,LoginSharedPref.getRotCompanyCode()})
                        .setTag(AHExpiryNotificationTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getOOSData() {
        try{
            String customerId,cseID;

                customerId = "";
                cseID = "";
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GETAHOOSHEADERPHP)
                        .setListener(this)
                        .setKeys(GETAHOOSHEADERKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId,cseID})
                        .setTag(GETAHOOSHEADERTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)   //(CustomAlertDialog.OnAlertButtonClickListeners)
                .isCancelable(true)
                .show();
    }




    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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
                cvCustomerOpportunity.setEnabled(false);
                cvCustomerOpportunity.setAlpha(0.5f);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getAssetAddingData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetAssetAddRequestAHPHP)
                        .setTag(Constants.GetAssetAddRequestAHTag)
                        .setListener(this)
                        .setKeys(Constants.GetAssetAddRequestAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {


            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getAssetRemovingData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetAssetRemoveRequestAHPHP)
                        .setTag(Constants.GetAssetRemoveRequestAHTag)
                        .setListener(this)
                        .setKeys(Constants.GetAssetRemoveRequestAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {


            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getServiceRequestData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetServiceRequestHeaderAHPHP)
                        .setTag(Constants.GetServiceRequestHeaderAHTag)
                        .setListener(this)
                        .setKeys(Constants.GetServiceRequestHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicFieldServiceTransactionArraylists.get(2).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(2).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getServiceJobData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetServiceJobHeaderAHPHP)
                        .setTag(Constants.GetServiceJobHeaderAHTag)
                        .setListener(this)
                        .setKeys(Constants.GetServiceJobHeaderAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicFieldServiceTransactionArraylists.get(3).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(3).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getAssetDeliveryData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetDeliveredAssetDetailsPHP)
                        .setKeys(Constants.GetDeliveredAssetDetailsKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),"",""})
                        .setTag(GetDeliveredAssetDetailsTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
            else {
                dynamicFieldServiceTransactionArraylists.get(5).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(5).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getAssetReturnData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelAssetReturnDataInAHPHP)
                        .setKeys(Constants.SelAssetReturnDataInAHKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),"",""})
                        .setTag(SelAssetReturnDataInAHTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
            else {
                dynamicFieldServiceTransactionArraylists.get(5).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(5).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getReturnRequestData() {
        try{
    //        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
    //        Log.d("cseID",cseID);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
    //            progressBar.setCancelable(false);
    //            progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetReturnRequestPHP)
                        .setTag(GetReturnRequestTag)
                        .setListener(this)
                        .setKeys(Constants.GetReturnRequestKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),"",""})
                        .setLogfile(true)
                        .start();

            } else {
    //            dynamicMerchTransactionArraylists3.get(2).setVisible(false);
    //            dynamicMerchTransactionArraylists3.get(2).setEnable(false);
    //            dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getCollectedCouponData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponCollectionHeaderPhp)
                        .setTag(Constants.AHSelCouponCollectionHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponCollectionHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getReturnedCouponData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponReturnHeaderPhp)
                        .setTag(Constants.AHSelCouponReturnHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponReturnHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getBottleReturnLO() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponLOEmptyBottlesPhp)
                        .setTag(Constants.AHSelCouponLOEmptyBottlesTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponLOEmptyBottlesKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                if(!LO_CouVisibility) {
                    dynamicArrayLists.get(4).setVisible(false);
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicHomeAdapter.updateList(filterByVisibility());
                }

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
           // showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getIssuedCouponData() {
        try{
            String cseId="";
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelIssuedCouponHeader)
                        .setTag(Constants.AHSelIssuedCouponHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelIssuedCouponHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),"",LoginSharedPref.getRouteId(),cseId})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicCustomerTransactionArraylists.get(4).setVisible(false);
                dynamicCustomerTransactionArraylists.get(4).setEnable(false);
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getReturnedEmptyBottleData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponReturnEmptyBottleHeaderPhp)
                        .setTag(AHSelCouponReturnEmptyBottleHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponReturnEmptyBottleHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), "", LoginSharedPref.getRotCompanyCode(), LoginSharedPref.getRouteId(), ""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicCustomerTransactionArraylists.get(5).setVisible(false);
                dynamicCustomerTransactionArraylists.get(5).setEnable(false);
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getItemAvailData() {
        try{

    //        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + AHSelItemAvailabilityHeaderPhp)
                        .setTag(AHSelItemAvailabilityHeaderTag)
                        .setListener(this)
                        .setKeys(AHSelItemAvailabilityHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),"", LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getRouteId(),""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
          //  showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getAssetLoadInData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelAssetActionHistoryLoadInPHP)
                        .setTag(SelAssetActionHistoryLoadInTag)
                        .setListener(this)
                        .setKeys(Constants.SelAssetActionHistoryLoadInKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void getAssetLOReturnData() {
        try{
        callService("NP", SelAssetLODataInAHTag + "_NP");
        callService("ND", SelAssetLODataInAHTag + "_ND");
        callService("RTN", SelAssetLODataInAHTag + "_RTN");
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void callService(String type, String tag) {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelAssetLODataInAHPHP)
                        .setTag(tag)
                        .setListener(this)
                        .setKeys(SelAssetLODataInAHKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),"","",type})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                dynamicArrayLists.get(9).setVisible(false);
                dynamicArrayLists.get(9).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
         //   showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getAssetData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelAssetActionHistoryCountPHP)
                        .setTag(Constants.SelAssetActionHistoryCountTag)
                        .setListener(this)
                        .setKeys(Constants.SelAssetActionHistoryCountKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),"",""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            ahCustomerDynamicArrayLists.get(13).setVisible(false);
    //            ahCustomerDynamicArrayLists.get(13).setEnable(false);
    //            ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
        //    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private boolean processResponse(String response) {
        if (response.contains(Constants.JSON_NO_DATA)) {
            return false;
        } else {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelAssetLODataInAHJson, Constants.JSON_ARRAY_RESULT);
            return res.length > 0 && InvTransaction.contains("AST");
        }
    }

    private void updateDynamicItemStatus() {
        if (hasNPData || hasNDData || hasRTNData) {
            tvInvTransactn.setVisibility(View.VISIBLE);
            dynamicArrayLists.get(9).setVisible(true);
            dynamicArrayLists.get(9).setEnable(true);
        } else {
            dynamicArrayLists.get(9).setVisible(false);
            dynamicArrayLists.get(9).setEnable(false);
        }
        dynamicHomeAdapter.updateList(filterByVisibility());
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.OpportunityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                cvCustomerOpportunity.setEnabled(false);
                cvCustomerOpportunity.setAlpha(0.5f);
                tvOpportunityCount.setText("0");
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.OpportunityHeaderJson, Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                    model.setId(res[i][0]);
                    customer_list.add(model);
                }
                tvOpportunityCount.setText(String.valueOf(customer_list.size()));
                cvCustomerOpportunity.setEnabled(true);
                cvCustomerOpportunity.setAlpha(1f);
            }
        }   else if (String.valueOf(tag).equals(Constants.GetServiceRequestHeaderAHTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicFieldServiceTransactionArraylists.get(0).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(0).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());
//                getServiceJobData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (FieldServiceTransaction.contains("SR")) {
                        dynamicFieldServiceTransactionArraylists.get(0).setVisible(true);
                        dynamicFieldServiceTransactionArraylists.get(0).setEnable(true);
                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);

                    } else {
                        dynamicFieldServiceTransactionArraylists.get(0).setVisible(false);
                        dynamicFieldServiceTransactionArraylists.get(0).setEnable(false);
                    }
                }
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());
            }
        } else if (String.valueOf(tag).equals(Constants.GetServiceJobHeaderAHTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicFieldServiceTransactionArraylists.get(1).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(1).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (FieldServiceTransaction.contains("SJ")) {
                        dynamicFieldServiceTransactionArraylists.get(1).setVisible(true);
                        dynamicFieldServiceTransactionArraylists.get(1).setEnable(true);
                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);
                    } else {
                        dynamicFieldServiceTransactionArraylists.get(1).setVisible(false);
                        dynamicFieldServiceTransactionArraylists.get(1).setEnable(false);
                    }
                }
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());
                tvFieldServiceTransaction.setVisibility(View.VISIBLE);

            }
        }  else if (String.valueOf(tag).equals(Constants.GetReturnRequestTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(2).setVisible(false);
                dynamicMerchTransactionArraylists3.get(2).setEnable(false);
                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getReturnRequestData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
//                    if (MerchTransaction.contains("SRR")) {
                    dynamicMerchTransactionArraylists3.get(2).setVisible(true);
                    dynamicMerchTransactionArraylists3.get(2).setEnable(true);
                    tvMerchTransactn3.setVisibility(View.VISIBLE);

//                    }
                } else {
                    dynamicMerchTransactionArraylists3.get(2).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(2).setEnable(false);
                }

                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getReturnRequestData();


            }
        } else if (String.valueOf(tag).equals(Constants.SelCreditNoteHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(4).setVisible(false);
                dynamicMerchTransactionArraylists3.get(4).setEnable(false);
                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelCreditNoteHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists3.get(4).setVisible(true);
                    dynamicMerchTransactionArraylists3.get(4).setEnable(true);
                    tvMerchTransactn3.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists3.get(4).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(4).setEnable(false);
                }

                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getCreditNoteData();
            }
        } else if (String.valueOf(tag).equals(Constants.GetDisputeRequestHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(3).setVisible(false);
                dynamicMerchTransactionArraylists3.get(3).setEnable(false);
                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getDisputeRequestData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetDisputeRequestHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists3.get(3).setVisible(true);
                    dynamicMerchTransactionArraylists3.get(3).setEnable(true);
                    tvMerchTransactn3.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists3.get(3).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(3).setEnable(false);
                }

                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
            }
        } else if (String.valueOf(tag).equals(Constants.GetPlanogramHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists2.get(6).setVisible(false);
                dynamicMerchTransactionArraylists2.get(6).setEnable(false);
                dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetPlanogramHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists2.get(6).setVisible(true);
                    dynamicMerchTransactionArraylists2.get(6).setEnable(true);
                    tvMerchTransactn2.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists2.get(6).setVisible(false);
                    dynamicMerchTransactionArraylists2.get(6).setEnable(false);
                }

                dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());

            }
        } else if (String.valueOf(tag).equals(Constants.AHCustomerFOCListTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(5).setVisible(false);
                dynamicMerchTransactionArraylists3.get(5).setEnable(false);
                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHCustomerFOCListJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists3.get(5).setVisible(true);
                    dynamicMerchTransactionArraylists3.get(5).setEnable(true);
                    tvMerchTransactn3.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists3.get(5).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(5).setEnable(false);
                }

                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
            }
        } else if (String.valueOf(tag).equals(Constants.GetFeedbackHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(6).setVisible(false);
                dynamicMerchTransactionArraylists3.get(6).setEnable(false);
                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetFeedbackHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists3.get(6).setVisible(true);
                    dynamicMerchTransactionArraylists3.get(6).setEnable(true);
                    tvMerchTransactn3.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists3.get(6).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(6).setEnable(false);
                }

                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
            }
        } else if (String.valueOf(tag).equals(Constants.AHExpiryNotificationTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(7).setVisible(false);
                dynamicMerchTransactionArraylists3.get(7).setEnable(false);
//                dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());
//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHExpiryNotificationJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (MerchTransaction.contains("EXA")) {
                        dynamicMerchTransactionArraylists3.get(7).setVisible(true);
                        dynamicMerchTransactionArraylists3.get(7).setEnable(true);
                        tvMerchTransactn3.setVisibility(View.VISIBLE); // 👈 Move here

                    } else {
                        dynamicMerchTransactionArraylists3.get(7).setVisible(false);
                        dynamicMerchTransactionArraylists3.get(7).setEnable(false);
                    }

                    dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
                } else {
                    dynamicMerchTransactionArraylists3.get(7).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(7).setEnable(false);
                }
            }
        } else if (String.valueOf(tag).equals(Constants.AHSelCouponCollectionHeaderTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(6).setVisible(false);
                dynamicArrayLists.get(6).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponCollectionHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (InvTransaction.contains("CC")) {
                        dynamicArrayLists.get(6).setVisible(true);
                        dynamicArrayLists.get(6).setEnable(true);
                        dynamicHomeAdapter.updateList(filterByVisibility());
                        tvInvTransactn.setVisibility(View.VISIBLE);

                    } else {
                        dynamicArrayLists.get(6).setVisible(false);
                        dynamicArrayLists.get(6).setEnable(false);
                    }
                }
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        } else if (String.valueOf(tag).equals(Constants.AHSelCouponReturnHeaderTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(7).setVisible(false);
                dynamicArrayLists.get(7).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponReturnHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (InvTransaction.contains("CR")) {
                        dynamicArrayLists.get(7).setVisible(true);
                        dynamicArrayLists.get(7).setEnable(true);
                        tvInvTransactn.setVisibility(View.VISIBLE);

                    } else {
                        dynamicArrayLists.get(7).setVisible(false);
                        dynamicArrayLists.get(7).setEnable(false);
                    }
                }
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        } else if (String.valueOf(tag).equals(Constants.SelAssetActionHistoryLoadInTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicArrayLists.get(8).setVisible(false);
                dynamicArrayLists.get(8).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAssetActionHistoryLoadInJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (InvTransaction.contains("AST")) {
                        dynamicArrayLists.get(8).setVisible(true);
                        dynamicArrayLists.get(8).setEnable(true);
                        tvInvTransactn.setVisibility(View.VISIBLE);

                    } else {
                        dynamicArrayLists.get(8).setVisible(false);
                        dynamicArrayLists.get(8).setEnable(false);
                    }
                }
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        }
        else if (tag.equals(SelAssetLODataInAHTag + "_NP")) {
            hasNPData = processResponse(response);
            updateDynamicItemStatus();
        } else if (tag.equals(SelAssetLODataInAHTag + "_ND")) {
            hasNDData = processResponse(response);
            updateDynamicItemStatus();
        } else if (tag.equals(SelAssetLODataInAHTag + "_RTN")) {
            hasRTNData = processResponse(response);
            updateDynamicItemStatus();
        }

        //if (String.valueOf(tag).equals(SelAssetLODataInAHTag)) {

//            if (response.contains(Constants.JSON_NO_DATA)) {
//                dynamicArrayLists.get(9).setVisible(false);
//                dynamicArrayLists.get(9).setEnable(false);
//                dynamicHomeAdapter.updateList(filterByVisibility());
//
//            }else {
//                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAssetLODataInAHJson, Constants.JSON_ARRAY_RESULT);
//                if (res.length > 0) {
//                    if (InvTransaction.contains("ALO")) {
//                        dynamicArrayLists.get(9).setVisible(true);
//                        dynamicArrayLists.get(9).setEnable(true);
//                        tvInvTransactn.setVisibility(View.VISIBLE);
//
//                    }
//                    else {
//                        dynamicArrayLists.get(9).setVisible(false);
//                        dynamicArrayLists.get(9).setEnable(false);
//                    }
//                }
//                dynamicHomeAdapter.updateList(filterByVisibility());

    else if (String.valueOf(tag).equals(Constants.AHSelCouponLOEmptyBottlesTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (!LO_CouVisibility) {
                    dynamicArrayLists.get(4).setVisible(false);
                    dynamicArrayLists.get(4).setEnable(false);
                    dynamicHomeAdapter.updateList(filterByVisibility());
                }

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponLOEmptyBottlesJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (InvTransaction.contains("LO")) {
                        dynamicArrayLists.get(4).setVisible(true);
                        dynamicArrayLists.get(4).setEnable(true);
                        tvInvTransactn.setVisibility(View.VISIBLE);

                    }
                    else {
                        if (!LO_CouVisibility) {
                            dynamicArrayLists.get(4).setVisible(false);
                            dynamicArrayLists.get(4).setEnable(false);
                        }
                    }
                }
                dynamicHomeAdapter.updateList(filterByVisibility());

            }
        }
        else if (String.valueOf(tag).equals(Constants.AHSelIssuedCouponHeaderTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicCustomerTransactionArraylists.get(4).setVisible(false);
                dynamicCustomerTransactionArraylists.get(4).setEnable(false);
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelIssuedCouponHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    String settings=LoginSharedPref.getRotInvtrans();
                    if(settings.contains("CC") || settings.contains("CR")){
                        dynamicCustomerTransactionArraylists.get(4).setVisible(true);
                        dynamicCustomerTransactionArraylists.get(4).setEnable(true);
                        tvCusTransactn.setVisibility(View.VISIBLE);

                    }
                    else {
                        dynamicCustomerTransactionArraylists.get(4).setVisible(false);
                        dynamicCustomerTransactionArraylists.get(4).setEnable(false);
                    }
                }
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

            }
        }
        else if (String.valueOf(tag).equals(Constants.GETAHOOSHEADERTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                dynamicMerchTransactionArraylists.get(2).setVisible(false);
                dynamicMerchTransactionArraylists.get(2).setEnable(false);
//                tvMerchTransactn.setVisibility(View.VISIBLE);
                dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());

//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GETAHOOSHEADERJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists.get(2).setVisible(true);
                    dynamicMerchTransactionArraylists.get(2).setEnable(true);
                    tvMerchTransactn.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists.get(2).setVisible(false);
                    dynamicMerchTransactionArraylists.get(2).setEnable(false);
                }

                dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.getCustomerActvityHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                dynamicMerchTransactionArraylists2.get(5).setVisible(false);
                dynamicMerchTransactionArraylists2.get(5).setEnable(false);
                dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());

//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.getCustomerActvityHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (MerchTransaction.contains("CUA")) {

                        dynamicMerchTransactionArraylists2.get(5).setVisible(true);
                       dynamicMerchTransactionArraylists2.get(5).setEnable(true);

                }} else {
                    dynamicMerchTransactionArraylists2.get(5).setVisible(false);
                    dynamicMerchTransactionArraylists2.get(5).setEnable(false);
                }

                dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());
                tvMerchTransactn2.setVisibility(View.VISIBLE);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
        else if (String.valueOf(tag).equals(AHSelCouponReturnEmptyBottleHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicCustomerTransactionArraylists.get(5).setVisible(false);
                dynamicCustomerTransactionArraylists.get(5).setEnable(false);
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponReturnEmptyBottleHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (CusTransaction.contains("REB")) {
                        dynamicCustomerTransactionArraylists.get(5).setVisible(true);
                        dynamicCustomerTransactionArraylists.get(5).setEnable(true);
                        tvCusTransactn.setVisibility(View.VISIBLE);

                    }
                    else {
                        dynamicCustomerTransactionArraylists.get(5).setVisible(false);
                        dynamicCustomerTransactionArraylists.get(5).setEnable(false);
                    }
                }
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());
            }
        }
        else if (String.valueOf(tag).equals(AHSelCouponRedeemedHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicCustomerTransactionArraylists.get(6).setVisible(false);
                dynamicCustomerTransactionArraylists.get(6).setEnable(false);
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
//                    if (CusTransaction.contains("REB")) {
                        dynamicCustomerTransactionArraylists.get(6).setVisible(true);
                        dynamicCustomerTransactionArraylists.get(6).setEnable(true);
                    tvCusTransactn.setVisibility(View.VISIBLE);

//                    }
//                    else {
//                        dynamicCustomerTransactionArraylists.get(6).setVisible(false);
//                        dynamicCustomerTransactionArraylists.get(6).setEnable(false);
//                    }
                }
                dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());
            }
        }
        else if (String.valueOf(tag).equals(Constants.AHSelItemAvailabilityHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists.get(1).setVisible(false);
                dynamicMerchTransactionArraylists.get(1).setEnable(false);
                dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelItemAvailabilityHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (MerchTransaction.contains("ITA")) {
                        dynamicMerchTransactionArraylists.get(1).setVisible(true);
                        dynamicMerchTransactionArraylists.get(1).setEnable(true);
                        tvMerchTransactn.setVisibility(View.VISIBLE);  //inventory monitoring heading
                    }
                    else {
                        dynamicMerchTransactionArraylists.get(1).setVisible(false);
                        dynamicMerchTransactionArraylists.get(1).setEnable(false);
                    }
                }
                dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());

            }
        }
        else if (String.valueOf(tag).equals(ConstantsNew.AHSelSpecialPriceRequestTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicMerchTransactionArraylists3.get(8).setVisible(false);
                dynamicMerchTransactionArraylists3.get(8).setEnable(false);
                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
//                getCreditNoteData();
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.AHSelSpecialPriceRequestJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    dynamicMerchTransactionArraylists3.get(8).setVisible(true);
                    dynamicMerchTransactionArraylists3.get(8).setEnable(true);
                    tvMerchTransactn3.setVisibility(View.VISIBLE);

                } else {
                    dynamicMerchTransactionArraylists3.get(8).setVisible(false);
                    dynamicMerchTransactionArraylists3.get(8).setEnable(false);
                }

                dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());
            }
        }
        else if (String.valueOf(tag).equals(Constants.SelAssetActionHistoryCountTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                dynamicFieldServiceTransactionArraylists.get(2).setVisible(false);
                dynamicFieldServiceTransactionArraylists.get(2).setEnable(false);
                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());
//                getAssetRemovingData();

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAssetActionHistoryCountJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if( (!res[0][0].equals("0")) || (!res[0][1].equals("0")) || (!res[0][2].equals("0")) || (!res[0][3].equals("0")) || (!res[0][4].equals("0"))){
                        dynamicFieldServiceTransactionArraylists.get(2).setVisible(true);
                        dynamicFieldServiceTransactionArraylists.get(2).setEnable(true);
                        tvFieldServiceTransaction.setVisibility(View.VISIBLE);

                    }
//                    else if (!res[0][1].equals("0")) {
//                        dynamicFieldServiceTransactionArraylists.get(4).setVisible(true);
//                        dynamicFieldServiceTransactionArraylists.get(4).setEnable(true);
//                    } else if (!res[0][2].equals("0")) {
//                        dynamicFieldServiceTransactionArraylists.get(4).setVisible(true);
//                        dynamicFieldServiceTransactionArraylists.get(4).setEnable(true);
//                    } else if (!res[0][3].equals("0")) {
//                        dynamicFieldServiceTransactionArraylists.get(4).setVisible(true);
//                        dynamicFieldServiceTransactionArraylists.get(4).setEnable(true);
//                    } else if (!res[0][4].equals("0")) {
//                        dynamicFieldServiceTransactionArraylists.get(4).setVisible(true);
//                        dynamicFieldServiceTransactionArraylists.get(4).setEnable(true);
//                    }

                }

                dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());
//                getAssetData();
            }


        }

        }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.OpportunityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            cvCustomerOpportunity.setEnabled(false);
            cvCustomerOpportunity.setAlpha(0.5f);
        }  else if (String.valueOf(tag).equals(Constants.GetServiceRequestHeaderAHTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            dynamicFieldServiceTransactionArraylists.get(2).setVisible(false);
            dynamicFieldServiceTransactionArraylists.get(2).setEnable(false);
            dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

        } else if (String.valueOf(tag).equals(Constants.GetServiceJobHeaderAHTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            dynamicFieldServiceTransactionArraylists.get(2).setVisible(false);
            dynamicFieldServiceTransactionArraylists.get(2).setEnable(false);
            dynamicFieldServiceTransactionAdapter.updateList(filterByFieldServiceTransaction());

        } else if (String.valueOf(tag).equals(Constants.GetReturnRequestTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            dynamicMerchTransactionArraylists3.get(2).setVisible(false);
            dynamicMerchTransactionArraylists3.get(2).setEnable(false);
            dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());

        } else if (String.valueOf(tag).equals(Constants.SelCreditNoteHeaderTag)) {
            dynamicMerchTransactionArraylists3.get(4).setVisible(false);
            dynamicMerchTransactionArraylists3.get(4).setEnable(false);
            dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());

        } else if (String.valueOf(tag).equals(Constants.GetDisputeRequestHeaderTag)) {
            dynamicMerchTransactionArraylists3.get(3).setVisible(false);
            dynamicMerchTransactionArraylists3.get(3).setEnable(false);
            dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());

        } else if (String.valueOf(tag).equals(Constants.GetPlanogramHeaderTag)) {
            dynamicMerchTransactionArraylists2.get(6).setVisible(false);
            dynamicMerchTransactionArraylists2.get(6).setEnable(false);
            dynamicMerchTransactionAdapter2.updateList(filterByMerchTransaction2());

        } else if (String.valueOf(tag).equals(Constants.AHCustomerFOCListTag)) {
            dynamicMerchTransactionArraylists.get(4).setVisible(false);
            dynamicMerchTransactionArraylists.get(4).setEnable(false);
            dynamicMerchTransactionAdapter3.updateList(filterByMerchTransaction3());

        } else if (String.valueOf(tag).equals(Constants.GetFeedbackHeaderTag)) {
            dynamicMerchTransactionArraylists.get(4).setVisible(false);
            dynamicMerchTransactionArraylists.get(4).setEnable(false);
            dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction2());

        } else if (String.valueOf(tag).equals(Constants.AHSelCouponCollectionHeaderPhp)) {
            dynamicArrayLists.get(6).setVisible(false);
            dynamicArrayLists.get(6).setEnable(false);
            dynamicHomeAdapter.updateList(filterByVisibility());

        } else if (String.valueOf(tag).equals(Constants.GetFeedbackHeaderTag)) {
            dynamicArrayLists.get(7).setVisible(false);
            dynamicArrayLists.get(7).setEnable(false);
            dynamicHomeAdapter.updateList(filterByVisibility());

        }else if (String.valueOf(tag).equals(Constants.SelAssetActionHistoryLoadInTag)) {
            dynamicArrayLists.get(8).setVisible(false);
            dynamicArrayLists.get(8).setEnable(false);
            dynamicHomeAdapter.updateList(filterByVisibility());

        }else if (String.valueOf(tag).equals(Constants.SelAssetLODataInAHTag)) {
            dynamicArrayLists.get(9).setVisible(false);
            dynamicArrayLists.get(9).setEnable(false);
            dynamicHomeAdapter.updateList(filterByVisibility());

        } else if (String.valueOf(tag).equals(Constants.AHSelCouponLOEmptyBottlesTag)) {
            if (!LO_CouVisibility) {
                dynamicArrayLists.get(4).setVisible(false);
                dynamicArrayLists.get(4).setEnable(false);
                dynamicHomeAdapter.updateList(filterByVisibility());
            }

        } else if (String.valueOf(tag).equals(Constants.AHSelIssuedCouponHeaderTag)) {
            dynamicCustomerTransactionArraylists.get(4).setVisible(false);
            dynamicCustomerTransactionArraylists.get(4).setEnable(false);
            dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

        } else if (String.valueOf(tag).equals(GETAHOOSHEADERTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            dynamicMerchTransactionArraylists.get(2).setVisible(false);
            dynamicMerchTransactionArraylists.get(2).setEnable(false);
            dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());

        } else if (String.valueOf(tag).equals(AHSelCouponReturnEmptyBottleHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            dynamicCustomerTransactionArraylists.get(5).setVisible(false);
            dynamicCustomerTransactionArraylists.get(5).setEnable(false);
            dynamicCustomerTransactionAdapter.updateList(filterByCusTransaction());

        } else if (String.valueOf(tag).equals(Constants.AHSelItemAvailabilityHeaderTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            dynamicMerchTransactionArraylists.get(1).setVisible(false);
            dynamicMerchTransactionArraylists.get(1).setEnable(false);
            dynamicMerchTransactionAdapter.updateList(filterByMerchTransaction());

        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}