package com.product.sfa.merchandising.home.merchandisingDynamic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.AHitemAvailabilty.AHItemAvailabilityDetailActivity;
import com.product.sfa.actionhistory.AHitemAvailabilty.ItemAvailabilityAhHomeHeaderActivity;
import com.product.sfa.actionhistory.AhCustomerDynamicListener;
import com.product.sfa.actionhistory.outofstkah.AHOutOfStockHeaderActivity;
import com.product.sfa.creditNoteRequest.CreditNoteRequestHeaderActivity;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.DisputeRequest.DisputeRequestHomeActivity;
import com.product.sfa.merchandising.ItemPricing.ItemPricingActivity;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesListingActivity;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.merchandising.home.ItemAvailability.ItemAvailabilityActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderActivity;
import com.product.sfa.merchandisingothers.InStoreInventory.LocationActivity;
import com.product.sfa.merchandisingothers.brochure.BrochureActivity;
import com.product.sfa.merchandisingothers.captureimagemerchandizing.CaptureImageMerchandisingActivity;
import com.product.sfa.merchandisingothers.customerActivity.CustomerActivity;
import com.product.sfa.merchandisingothers.customerinventory.inventorylocation.InventoryLocationActivity;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestActivity;
import com.product.sfa.merchandisingothers.displayagreement.DisplayAgreementHomeActivity;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeActivity;
import com.product.sfa.merchandisingothers.survey.SurveyHeaderActivity;
import com.product.sfa.merchandisingothers.tasks.taskheader.TaskHeaderActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;

import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrochureDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemAvailabilityDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.File;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderTag;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERKeys;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERPHP;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERTag;

/// Inventory monitoring Activity

public class MerchandisingHomeDynamicActivity extends AppCompact implements DynamicListener, CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title, rlBack;
    CardView cvInitial, cvFinal, cvComplaints, cvCompetitor, cvAssettracking, cvMessage, cvStart, cvExit,
            cvSurvey, cvOutOfStock, cvBrochure, cvItemPricing, cvBrochure2, cvSurvey2, cvInventory, cv_item_availablity;
    String customer_id, transaction_id, fromPage,taskId,pageName;

    boolean  isOosMAnd = false,isIMAnd = false, isSMAnd = false,  isDaMAnd = false, isTMAnd = false, isIcMAnd = false , isCaMand = false ,isCrMand = false,isDisMand=false,isCnrMand=false,isSrrMand=false;
    CardView cvItmAvailability;

    ImageView ivCheckedItmAvailability, ivCheckedItmPricing, ivCheckedCusComplaints,
            ivCheckedAssetTracking, ivCheckedCompetitor;
    boolean isIaMAnd = false, isIpMAnd = false, isCcMAnd = false,
            isAtMAnd = false, isCaMAnd = false;
    CustomerDataModel cusData;
    LanguageManager languageManager;

//    String MerchTransaction = LoginSharedPref.getRotMerchtrans();
    String MerchTransaction = "ITP-ITA-CUC-COA-SUY-TAS-OOS-CUI-B-IMC-DIA-CUA-CUR-ISI";
    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicMerchandiserAdapter dynamicHomeAdaptor;
    private ArrayList<DynamicArrayList> dynamicArrayLists = new ArrayList<>();

    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new LinearLayoutManager(this,
                LinearLayoutManager.VERTICAL,
                false) {
//            @Override
//            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
//                lp.height = (getHeight() / getSpanCount()) - 40;
//                lp.width = (getWidth() / getSpanCount()) - 30;
//                return true;
//            }
        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        dynamicHomeAdaptor = new DynamicMerchandiserAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }

    private void setInitData() {
        try {
            dynamicArrayLists.clear();
            String[] name = {getResources().getString(R.string.Item_Pricing),
                    getResources().getString(R.string.Item_Availability),
                    getResources().getString(R.string.Customer_Complaints),
                    getResources().getString(R.string.Competitor_Activities),
                    getResources().getString(R.string.Survey),
                    getResources().getString(R.string.Task),
                    getResources().getString(R.string.Out_Of_Stock),
                    getResources().getString(R.string.Customer_Inventory),
                    getResources().getString(R.string.Brochure),
                    getResources().getString(R.string.Image_Capture),
                    getResources().getString(R.string.Display_Agreement),
                    getResources().getString(R.string.Customer_Activity),
                    getResources().getString(R.string.Customer_Request),
                    getResources().getString(R.string.Asset_Tracking),
                    getResources().getString(R.string.ReturnRequest),
                    getResources().getString(R.string.dispute_request),
                    getResources().getString(R.string.credit_note_request), getResources().getString(R.string.Instore_Inventory)};
            String[] id = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18"};
            String[] desc = {getResources().getString(R.string.Item_Pricing_desc),
                    getResources().getString(R.string.Item_Availability_desc),
                    getResources().getString(R.string.Customer_Complaints_desc),
                    getResources().getString(R.string.Competitor_Activities_desc),
                    getResources().getString(R.string.Survey_desc),
                    getResources().getString(R.string.Task_desc),
                    getResources().getString(R.string.Out_of_Stock_desc),
                    getResources().getString(R.string.Customer_Inventory_desc),
                    getResources().getString(R.string.Brochure_desc),
                    getResources().getString(R.string.Image_Capture_desc),
                    getResources().getString(R.string.Display_Agreements_desc),
                    getResources().getString(R.string.Customer_Activity),
                    getResources().getString(R.string.Customer_Request),
                    getResources().getString(R.string.Asset_Tracking_desc),
                    getResources().getString(R.string.return_request_desc),
                    getResources().getString(R.string.dispute_request_desc),
                    getResources().getString(R.string.credit_note_request_desc), getResources().getString(R.string.Instore_Inventory)};
            int[] img = {R.drawable.pricing, R.drawable.itemavailability1, R.drawable.badreview,
                    R.drawable.competitor, R.drawable.survey, R.drawable.task1, R.drawable.outofstock,
                    R.drawable.inventoryy, R.drawable.brochure, R.drawable.initial,
                    R.drawable.displayagreement1, R.drawable.activity, R.drawable.request, R.drawable.asset, R.drawable.srrr, R.drawable.dr, R.drawable.cnr, R.drawable.cnr};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayList list = new DynamicArrayList();
                list.setDone(false);
                list.setMand(false);
                list.setEnable(false);
                list.setVisible(false);
                list.setFnName(name[i]);
                list.setDesc(desc[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicArrayLists.add(list);
            }

            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            //  setButtonDisable();
            String value = (cusData.getRcs_MerchFeatures());

            String[] mand = value.split("\\s*-\\s*");
            if (!fromPage.equals("ah")) {

//            if (value.contains("ITP")) {
                if (value.contains("ITP") && MerchTransaction.contains("ITP")) {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                } else {
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                }
//            if (value.contains("ITA")) {
                if (value.contains("ITA") && MerchTransaction.contains("ITA")) {
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                } else {
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                }
//            if (value.contains("OOS")) {
                if (value.contains("OOS") && MerchTransaction.contains("OOS")) {
                    dynamicArrayLists.get(6).setEnable(true);
                    dynamicArrayLists.get(6).setVisible(true);
                } else {
                    dynamicArrayLists.get(6).setEnable(false);
                    dynamicArrayLists.get(6).setVisible(false);
                }

//            if (value.contains("CUI")){
                if (value.contains("CUI") && MerchTransaction.contains("CUI")) {
                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                } else {
                    dynamicArrayLists.get(7).setEnable(false);
                    dynamicArrayLists.get(7).setVisible(false);
                }
                //       if (value.contains("CUI")){
                if (value.contains("ISI") && MerchTransaction.contains("ISI")) {
                    dynamicArrayLists.get(17).setEnable(true);
                    dynamicArrayLists.get(17).setVisible(true);
                } else {
                    dynamicArrayLists.get(17).setEnable(false);
                    dynamicArrayLists.get(17).setVisible(false);
                }
                // }
            } else {
                enableButton();
            }
            dynamicHomeAdaptor.updateList(filterByVisibility());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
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

    private ArrayList<DynamicArrayList> filterByVisibility() {
        ArrayList<DynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicArrayLists.size(); i++) {
            if (dynamicArrayLists.get(i).isVisible) {
                Alist.add(dynamicArrayLists.get(i));
            }
        }
        return Alist;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            BrochureTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            TransactionIDTableAdapter.init(this);
            CustomerSurveyTableAdapter.init(this);
            CustomerTasksTableAdapter.init(this);
            ProductLocationMasterAdapter.init(this);
            InventoryLocationTable.init(this);
            OuOfStockItemPricingHeaderTableAdapter.init(this);
            OutOfStockCaptureImageTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            CustomerActivityTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            ItemAvilabiltyTableAdapterTemp.init(this);
            super.onCreate(savedInstanceState);
            ItemPricingTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            CustomerCoolersTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            setContentView(R.layout.activity_merchandising_home_dynamic);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            setDynamicRv();
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            // setButtonDisable();
            //   setButtonEnable(cusData.getRcs_MerchFeatures());
            if (fromPage.equals("ah")) {
                setInitData();
                enableButton();
            }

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
    public void onBackPressed() {
        finish();
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            pageName = getIntent().getStringExtra("pageName");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            rl_title = albView.findViewById(R.id.rl_title);
            tvTitle = albView.findViewById(R.id.tv_activity_title);
            iv_back = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            cvAssettracking = findViewById(R.id.cv_asset_tracking);
            cvComplaints = findViewById(R.id.cv_complaints);
            cvCompetitor = findViewById(R.id.cv_competitor);
            cvItemPricing = findViewById(R.id.cv_item_pricing);
            cvItmAvailability = findViewById(R.id.cv_item_availability);
            ivCheckedItmPricing = findViewById(R.id.iv_check_itemPricing);
            ivCheckedItmAvailability = findViewById(R.id.iv_check_itemAvail);
            ivCheckedCusComplaints = findViewById(R.id.iv_check_custCompl);
            ivCheckedCompetitor = findViewById(R.id.iv_check_compitActivity);
            ivCheckedAssetTracking = findViewById(R.id.iv_check_assetTracking);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//        cvAssettracking.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CoolersActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
//
//        cvItmAvailability.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ItemAvailabilityActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
//
//        cvCompetitor.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CompetitorActivitiesListingActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
//        cvComplaints.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CustomerComplaintsListActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });

//        cvItemPricing.setOnClickListener(v -> {
//
//            Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ItemPricingActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("fromPage", fromPage);
//            startActivity(intent);
//
//
//        });


//        cvCooler.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CoolersActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//
//            }
//        });
//        cvComplaints.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CustomerComplaintsListActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//
//
//            }
//        });
//        cvCompetitor.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CompetitorActivitiesListingActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//
//
//            }
//        });
//        cvMessage.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, MessageBroadcastingListActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//
//
//            }
//        });

//        cvSurvey.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, DynamicSurveyActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//
//
//            }
//        });

//        cvItemPricing.setOnClickListener(v -> {
//
//            Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ItemPricingActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("fromPage", fromPage);
//            startActivity(intent);
//
//
//        });

//        cvBrochure.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                viewPDF();
//            }
//        });
//
//        cvBrochure2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (transaction_id.equals("0")) {
//                } else {
//                    if (isBrochureExits) {
//                        viewPDF();
//                    }
//
//                }
//            }
//        });
//        cvInventory.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (transaction_id.equals("0")) {
////
//                } else {
//                    Intent intent = new Intent(com.turbosoft.merchandiser.customeroperations.CustomerOperationsActivity.this, InventoryListActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("fromPage", fromPage);
//                    startActivity(intent);
//                }
//            }
//        });


//        cvSurvey2.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (transaction_id.equals("0")) {
////                    new CustomAlertDialog.Builder()
////                            .with(CustomerOperationsActivity.this)
////                            .setTitle("Alert")
////                            .setDescription("Customer Start Not Done")
////                            .setPositiveButtonText("OK")
////                            .isCancelable(true)
////                            .setListener(CustomerOperationsActivity.this)
////                            .show();
//                } else {
//                    if (isSurveyExits) {
//                        Intent intent = new Intent(com.turbosoft.merchandiser.customeroperations.CustomerOperationsActivity.this, DynamicSurveyActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        intent.putExtra("transaction_id", transaction_id);
//                        intent.putExtra("fromPage", fromPage);
//                        startActivity(intent);
//                    }
//
//                }
//            }
//        });
//        cv_item_availablity.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (transaction_id.equals("0")) {
////                    new CustomAlertDialog.Builder()
////                            .with(CustomerOperationsActivity.this)
////                            .setTitle("Alert")
////                            .setDescription("Customer Start Not Done")
////                            .setPositiveButtonText("OK")
////                            .isCancelable(true)
////                            .setListener(CustomerOperationsActivity.this)
////                            .show();
//                } else {
//
//                        Intent intent = new Intent(com.turbosoft.merchandiser.customeroperations.CustomerOperationsActivity.this, ItemAvailabilityActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        intent.putExtra("transaction_id", transaction_id);
//                        intent.putExtra("fromPage", fromPage);
//                        startActivity(intent);
//                }
//            }
//        });

    }

    private void initValuesToViews() {
        try {
            String name;
            if (languageManager.getLang().equals("en"))
                name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("4");
            else
                name = CustomerTransactionMasterTableAdapter.getArabicTRN_NameFromId("4");

            tvTitle.setText(name);
//        String str = LoginSharedPref.getMerchTransName();
//        String[] names = str.split(",");
//
//        int positionToCheck = 4; // The position you want to check (0-based index)
//        if (positionToCheck < names.length) {
//            // Get the value at the specified position
//            String valueAtPosition = names[positionToCheck].trim();
//
//            tvTitle.setText(valueAtPosition);
//        }
            setMandatory(CustomerTableAdapter.getSingleCustomerMandatory(customer_id));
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
        try {
            if (fromPage.equals("ah")) {
                setInitData();
                enableButton();
            } else {
                setInitData();
                checkMandatoryDone();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public void viewPDF() {
        try {
            //     File pdfFile = new File(Environment.getExternalStorageDirectory().toString() + "/Merchandiser" + "/PDF/" + CustomerTableAdapter.getCustomerNameFromID(customer_id) + ".pdf");  // -> filename = maven.pdf
            File pdfFile = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath()
                    + "/SFA Merchandiser/PDF/" + CustomerTableAdapter.getSingleCustomerName(customer_id) + ".pdf");  // -> filename = maven.pdf
            Uri path = Uri.fromFile(pdfFile);
            Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
            //  pdfIntent.setDataAndType(path, "application/pdf");
            pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            Uri apkURI = FileProvider.getUriForFile(
                    this,
                    this.getApplicationContext()
                            .getPackageName() + ".fileprovider", pdfFile);
            pdfIntent.setDataAndType(apkURI, "application/pdf");
            pdfIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            try {
                startActivity(pdfIntent);
            } catch (ActivityNotFoundException e) {
                Toast.makeText(this, getResources().getString(R.string.No_Application_available_to_view_PDF), Toast.LENGTH_SHORT).show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void enableButton() {
        try {
            getOOSData();
            // Item pricing
            getItemAvailData();

            if (ItemPricingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {

                if (MerchTransaction.contains("ITP")) {
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                } else {
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                }
            } else {
//            cvItemPricing.setEnabled(false);
//            cvItemPricing.setAlpha(0.5f);
                dynamicArrayLists.get(0).setEnable(false);
                dynamicArrayLists.get(0).setVisible(false);
            }
            // item availability

//        if (ItemAvilabiltyTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
//
//            if (MerchTransaction.contains("ITA")) {
//                dynamicArrayLists.get(1).setEnable(true);
//                dynamicArrayLists.get(1).setVisible(true);
//            } else {
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//            }
//        } else {
//
//            dynamicArrayLists.get(1).setEnable(false);
//            dynamicArrayLists.get(1).setVisible(false);
//        }

            //  Out of Stock
            if (OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
//            cvOutStock.setEnabled(true);
//            cvOutStock.setAlpha(1f);
                if (MerchTransaction.contains("OOS")) {
                    dynamicArrayLists.get(6).setEnable(true);
                    dynamicArrayLists.get(6).setVisible(true);
                } else {
                    dynamicArrayLists.get(6).setEnable(false);
                    dynamicArrayLists.get(6).setVisible(false);
                }
            } else {
//            cvOutStock.setEnabled(false);
//            cvOutStock.setAlpha(0.5f);
                dynamicArrayLists.get(6).setEnable(false);
                dynamicArrayLists.get(6).setVisible(false);
            }

            // Customer Inventory
            if (InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
//            cvCusInventory.setEnabled(true);
//            cvCusInventory.setAlpha(1f);
                if (MerchTransaction.contains("CUI")) {
                    dynamicArrayLists.get(7).setEnable(true);
                    dynamicArrayLists.get(7).setVisible(true);
                } else {
                    dynamicArrayLists.get(7).setEnable(false);
                    dynamicArrayLists.get(7).setVisible(false);
                }
            } else {
//            cvCusInventory.setEnabled(false);
//            cvCusInventory.setAlpha(0.5f);
                dynamicArrayLists.get(7).setEnable(false);
                dynamicArrayLists.get(7).setVisible(false);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public void setButtonDisable() {
        try {

            cvItmAvailability.setEnabled(false);
            cvItmAvailability.setAlpha(0.5f);
            cvItemPricing.setEnabled(false);
            cvItemPricing.setAlpha(0.5f);
            cvComplaints.setEnabled(false);
            cvComplaints.setAlpha(0.5f);
            cvAssettracking.setEnabled(false);
            cvAssettracking.setAlpha(0.5f);
            cvCompetitor.setEnabled(false);
            cvCompetitor.setAlpha(0.5f);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public void setButtonEnable(String value) {
        try {
            String[] mand = value.split("\\s*-\\s*");
            for (int i = 0; i < mand.length; i++) {
                switch (mand[i]) {
                    case "ITA":
                        cvItmAvailability.setEnabled(true);
                        cvItmAvailability.setAlpha(1.0f);
                        break;
                    case "ITP":
                        cvItemPricing.setEnabled(true);
                        cvItemPricing.setAlpha(1.0f);
                        break;
                    case "CUC":
                        cvComplaints.setEnabled(true);
                        cvComplaints.setAlpha(1.0f);
                        break;
                    case "AT":
                        cvAssettracking.setEnabled(true);
                        cvAssettracking.setAlpha(1.0f);
                        break;
                    case "CA":
                        cvCompetitor.setEnabled(true);
                        cvCompetitor.setAlpha(1.0f);
                        break;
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

    public void setMandatory(String value) {
        try {
            String[] mand = value.split("\\s*-\\s*");
            for (int i = 0; i < mand.length; i++) {
                switch (mand[i]) {
                    case "ITA":     //Item availability
                        isIaMAnd = true;
                        break;
                    case "ITP":      //Item Pricing
                        isIpMAnd = true;
                        break;
                    case "CUC":     //Customer Complaints
                        isCcMAnd = true;
                        break;
//                case "AT":
//                    isAtMAnd = true;
//                    break;
                    case "COA":     //Competitor Activities
                        isCaMAnd = true;
                        break;

                    case "OOS":     //Out of Stock
                        isOosMAnd = true;
                        break;

                    case "CUI":     //Customer Inventory
                        isIMAnd = true;
                        break;

                    case "SUY":     //Survey
                        isSMAnd = true;
                        break;

                    case "DIA":     //Display Agreements
                        isDaMAnd = true;
                        break;
                    case "TAS":     //Task
                        isTMAnd = true;
                        break;
                    case "IMC":     //Image Capture
                        isIcMAnd = true;
                        break;
                    case "CUA":     //Customer Activity
                        isCaMand = true;
                        break;
                    case "CUR":     //customer Request
                        isCrMand = true;
                        break;
                    case "SRR":     //Scheduled Return Request
                        isSrrMand = true;
                        break;
                    case "DIS":     //Dispute Request
                        isDisMand = true;
                        break;
                    case "CNR":     //Credit note Request
                        isCnrMand = true;
                        break;
                }
            }

            // if any cooler is mandatory
            ArrayList<CustomerCoolersDataModel> mandatoryAssetList = new ArrayList<>();
            mandatoryAssetList.addAll(CustomerCoolersTableAdapter.getListOfMandatoryCoolers(customer_id));
            if (mandatoryAssetList.size() > 0) {
                isAtMAnd = true;
            }

            ArrayList<CustomerSurveyDataModel> mandatorySurveyList = new ArrayList<>();
            mandatorySurveyList.addAll(CustomerSurveyTableAdapter.getMandSurveyheaderDetails(customer_id));
            ArrayList<CustomerSurveyHeaderDataModel> surveyDoneList = new ArrayList<>();
            for (int i = 0; i < mandatorySurveyList.size(); i++) {
                surveyDoneList.addAll(CustomerSurveyHeaderTableAdapter.getSurveyHeaderIsDone(transaction_id, mandatorySurveyList.get(i).getSrm_ID()));
            }
            if (surveyDoneList.size() != 0) {
                isSMAnd = true;
            }


            ArrayList<CustomerTasksDataModel> mandatoryTaskList = new ArrayList<>();
            mandatoryTaskList.addAll(CustomerTasksTableAdapter.getAllMandatoryTask(customer_id));
            if (mandatoryTaskList.size() > 0) {
                isTMAnd = true;
            }

            ArrayList<ProductLocationDataModel> mandatoryProductLocationList = new ArrayList<>();
            mandatoryProductLocationList.addAll(ProductLocationMasterAdapter.getAllMandatoryInvLocation(customer_id));
            if (mandatoryProductLocationList.size() > 0) {
                isIMAnd = true;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

      //  dynamicHomeAdaptor.updateList(filterByVisibility());
    }

    public void checkMandatoryDone() {
//item avil
        try {
            float ItmAvailabilityCount = ItemAvilabiltyTableAdapter.getInvoiceCount(transaction_id);
            //float PrdCount = RouteItemsTableAdapter.getItemAvailabilityCount(customer_id);
            if (isIaMAnd) {
                if (ItmAvailabilityCount > 0) {
//                ivCheckedItmAvailability.setVisibility(View.VISIBLE);
//                ivCheckedItmAvailability.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(1).setDone(true);

                } else {
//                ivCheckedItmAvailability.setVisibility(View.VISIBLE);
//                ivCheckedItmAvailability.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(1).setMand(true);
                }
            } else if (ItmAvailabilityCount > 0) {
//            ivCheckedItmAvailability.setVisibility(View.VISIBLE);
//            ivCheckedItmAvailability.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(1).setDone(true);
            } else {
                //   ivCheckedItmAvailability.setVisibility(View.GONE);
                dynamicArrayLists.get(1).setDone(false);
                dynamicArrayLists.get(1).setMand(false);
            }

//itm price
            float ItmAPricingCount = ItemPricingTableAdapter.getInvoiceCount(transaction_id);
            if (isIpMAnd) {
                if (ItmAPricingCount > 0) {

                    dynamicArrayLists.get(0).setDone(true);
//                ivCheckedItmPricing.setVisibility(View.VISIBLE);
//                ivCheckedItmPricing.setImageDrawable(getResources().getDrawable(R.drawable.checked));

                } else {
//                ivCheckedItmPricing.setVisibility(View.VISIBLE);
//                ivCheckedItmPricing.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(0).setMand(true);
                }
            } else if (ItmAPricingCount > 0) {
//            ivCheckedItmPricing.setVisibility(View.VISIBLE);
//            ivCheckedItmPricing.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(0).setDone(true);
            } else {
                // ivCheckedItmPricing.setVisibility(View.GONE);
                dynamicArrayLists.get(0).setDone(false);
                dynamicArrayLists.get(0).setMand(false);
            }

//cust compl

            float CusCountCount = CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
            if (CusCountCount > 0) {

                dynamicArrayLists.get(2).setDone(true);
//            ivCheckedCusComplaints.setVisibility(View.VISIBLE);
//            ivCheckedCusComplaints.setImageDrawable(getResources().getDrawable(R.drawable.checked));

            } else {

                if (isCcMAnd) {
//                ivCheckedCusComplaints.setVisibility(View.VISIBLE);
//                ivCheckedCusComplaints.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(2).setMand(true);
                } else {
                    // ivCheckedCusComplaints.setVisibility(View.GONE);
                    dynamicArrayLists.get(2).setDone(false);
                    dynamicArrayLists.get(2).setMand(false);
                }
            }


            //Compt act

            float CompetitorActivitiesCount = CompetitorActivitiesTableAdapter.getInvoiceCount(transaction_id);
            if (CompetitorActivitiesCount > 0) {
                //1    Item Pricing
// 2   Item Availability
//  3  Customer Complaints
//   4 Competitor Activities

                dynamicArrayLists.get(3).setDone(true);
//            ivCheckedCompetitor.setVisibility(View.VISIBLE);
//            ivCheckedCompetitor.setImageDrawable(getResources().getDrawable(R.drawable.checked));


            } else {
                if (isCaMAnd) {
//                ivCheckedCompetitor.setVisibility(View.VISIBLE);
//                ivCheckedCompetitor.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(3).setMand(true);
                } else {
                    //ivCheckedCompetitor.setVisibility(View.GONE);
                    dynamicArrayLists.get(3).setDone(false);
                    dynamicArrayLists.get(3).setMand(false);
                }
            }
//asset tracking
//        if (isAtMAnd) {
//            if (checkMandatoryAssetTrackingIsDone()) {
//                ivCheckedAssetTracking.setVisibility(View.VISIBLE);
//                ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.checked));
//
//            } else {
//                ivCheckedAssetTracking.setVisibility(View.VISIBLE);
//                ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
//
//            }
//        } else {
//
//            if (checkMandatoryAssetTrackingIsDone()) {
//                ivCheckedAssetTracking.setVisibility(View.VISIBLE);
//                ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.checked));
//
//            } else {
//
//                if (CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
//                    ivCheckedAssetTracking.setVisibility(View.VISIBLE);
//                    ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.checked));
//
//                } else {
//                    ivCheckedAssetTracking.setVisibility(View.GONE);
//                }
//
//
//            }
//
//        }


//survey
            if (isSMAnd) {
                if (checkMandatorySurveyIsDone()) {
//                ivCheckedSurvey.setVisibility(View.VISIBLE);
//                ivCheckedSurvey.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(4).setDone(true);
                } else {
//                ivCheckedSurvey.setVisibility(View.VISIBLE);
//                ivCheckedSurvey.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(4).setMand(true);
                }
            } else {
                if (checkMandatorySurveyIsDone()) {
//                ivCheckedSurvey.setVisibility(View.VISIBLE);
//                ivCheckedSurvey.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(4).setDone(true);

                } else {
//                ivCheckedSurvey.setVisibility(View.GONE);
                    dynamicArrayLists.get(4).setDone(false);
                    dynamicArrayLists.get(4).setMand(false);
                }
            }
            //task
            if (isTMAnd) {
                if (checkMandatoryTaskIsDone()) {
//                ivCheckedTasks.setVisibility(View.VISIBLE);
//                ivCheckedTasks.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(5).setDone(true);

                } else {
//                ivCheckedTasks.setVisibility(View.VISIBLE);
//                ivCheckedTasks.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(5).setMand(true);
                }
            } else {
                if (CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
//                ivCheckedTasks.setVisibility(View.VISIBLE);
//                ivCheckedTasks.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(5).setDone(true);
                } else {
                    //  ivCheckedTasks.setVisibility(View.GONE);
                    dynamicArrayLists.get(5).setDone(false);
                    dynamicArrayLists.get(5).setMand(false);
                }
            }

            //out of stock
            float OuOfStockItemCount = OuOfStockItemPricingHeaderTableAdapter.getItemCount(transaction_id);
            float OutOfStockCaptureImageCount = OutOfStockCaptureImageTableAdapter.getImageCount(transaction_id);
            if (OuOfStockItemCount > 0 || OutOfStockCaptureImageCount > 0) {
//            ivCheckedOutOfStock.setVisibility(View.VISIBLE);
//            ivCheckedOutOfStock.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(6).setDone(true);
            } else {
                if (isOosMAnd) {
//                ivCheckedOutOfStock.setVisibility(View.VISIBLE);
//                ivCheckedOutOfStock.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(6).setMand(true);
                } else {
                    // ivCheckedOutOfStock.setVisibility(View.GONE);
                    dynamicArrayLists.get(6).setDone(false);
                    dynamicArrayLists.get(6).setMand(false);
                }
            }

// customer inventory
            if (isIMAnd) {
                if (checkMandatoryCustomerInventoryIsDone()) {
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//                ivCheckedInventory.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(7).setDone(true);
                } else {
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//                ivCheckedInventory.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(7).setMand(true);
                }

            } else {
                if (checkMandatoryCustomerInventoryIsDone()) {
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//                ivCheckedInventory.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                    dynamicArrayLists.get(7).setDone(true);
                } else {
                    // ivCheckedInventory.setVisibility(View.GONE);
                    dynamicArrayLists.get(7).setDone(false);
                    dynamicArrayLists.get(7).setMand(false);
                }
            }

//img capture

            float ImagCaptureCount = CaptureImageMerchandisingTableAdapter.getInvoiceCount(transaction_id);
            if (ImagCaptureCount > 0) {
//            ivCheckedImageCapture.setVisibility(View.VISIBLE);
//            ivCheckedImageCapture.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(9).setDone(true);
            } else {
                if (isIcMAnd) {
//                ivCheckedImageCapture.setVisibility(View.VISIBLE);
//                ivCheckedImageCapture.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(9).setMand(true);
                } else {
                    // ivCheckedImageCapture.setVisibility(View.GONE);
                    dynamicArrayLists.get(9).setDone(false);
                    dynamicArrayLists.get(9).setMand(false);
                }
            }

            //display aggrement
            float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DA");
            if (DisplayAgreementCount > 0) {
//            ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//            ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(10).setDone(true);
            } else {
                if (isDaMAnd) {
//                ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//                ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(10).setMand(true);
                } else {
                    //  ivCheckedDisplayAgreement.setVisibility(View.GONE);
                    dynamicArrayLists.get(10).setDone(false);
                    dynamicArrayLists.get(10).setMand(false);
                }
            }

//            taskId = CustomerActivityTableAdapter.getTaskId(customer_id);
            int cusActivityCount = CusActivityDetailTableAdapter.getIsCusActivityDone(transaction_id);
            if (cusActivityCount > 0) {
//            ivCusActivity.setVisibility(View.VISIBLE);
//            ivCusActivity.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(11).setDone(true);
            } else {
                if (isCaMand) {
//                ivCusActivity.setVisibility(View.VISIBLE);
//                ivCusActivity.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(11).setMand(true);
                } else {
                    // ivCusActivity.setVisibility(View.GONE);
                    dynamicArrayLists.get(11).setDone(false);
                    dynamicArrayLists.get(11).setMand(false);
                }
            }


            if (NewRequestTableAdapter.IsDataAlreadyInDBorNot(transaction_id)) {
//            ivCusRequest.setVisibility(View.VISIBLE);
//            ivCusRequest.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(12).setDone(true);
            } else {
                if (isCrMand) {
//                ivCusRequest.setVisibility(View.VISIBLE);
//                ivCusRequest.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(12).setMand(true);
                } else {
                    // ivCusRequest.setVisibility(View.GONE);
                    dynamicArrayLists.get(12).setDone(false);
                    dynamicArrayLists.get(12).setMand(false);
                }
            }
            //return request
            float ReturnRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "SHWOI");
            if (ReturnRequestCount > 0) {
//            ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//            ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(14).setDone(true);
            } else {
                if (isSrrMand) {
//                ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//                ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(14).setMand(true);
                } else {
                    //  ivCheckedDisplayAgreement.setVisibility(View.GONE);
                    dynamicArrayLists.get(14).setDone(false);
                    dynamicArrayLists.get(14).setMand(false);
                }
            }
            //dispute request
            float DisputeRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DSR");
            if (DisputeRequestCount > 0) {
//            ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//            ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(15).setDone(true);
            } else {
                if (isDisMand) {
//                ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//                ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(15).setMand(true);
                } else {
                    //  ivCheckedDisplayAgreement.setVisibility(View.GONE);
                    dynamicArrayLists.get(15).setDone(false);
                    dynamicArrayLists.get(15).setMand(false);
                }
            }

            //credit note request
            float CreditNoteRequestCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "CRN");
            if (CreditNoteRequestCount > 0) {
//            ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//            ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(16).setDone(true);
            } else {
                if (isCnrMand) {
//                ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//                ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                    dynamicArrayLists.get(16).setMand(true);
                } else {
                    //  ivCheckedDisplayAgreement.setVisibility(View.GONE);
                    dynamicArrayLists.get(16).setDone(false);
                    dynamicArrayLists.get(16).setMand(false);
                }
            }


            dynamicHomeAdaptor.updateList(filterByVisibility());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    public boolean checkMandatorySurveyIsDone() {

        ArrayList<CustomerSurveyDataModel> mandatorySurveyList = new ArrayList<>();
        mandatorySurveyList.addAll(CustomerSurveyTableAdapter.getMandSurveyheaderDetails(customer_id));
//        mandatorySurveyList.addAll(CustomerSurveyTableAdapter.getSurveyHeaderId(customer_id));
        if (mandatorySurveyList.size() != 0) {
            ArrayList<CustomerSurveyHeaderDataModel> surveyDoneList = new ArrayList<>();
            for (int i = 0; i < mandatorySurveyList.size(); i++) {
                surveyDoneList.clear();
                surveyDoneList.addAll(CustomerSurveyHeaderTableAdapter.getSurveyHeaderIsDone(transaction_id, mandatorySurveyList.get(i).getSrm_ID()));
                if (surveyDoneList.size() == 0) {
                    return false;
                }
            }
        }else{

            String tranid = CustomerSurveyHeaderTableAdapter.GetTransaction(transaction_id);
            if(tranid.equals("")){
                return false;
            }

        }

        return true;
    }

    public boolean checkMandatoryTaskIsDone() {

        ArrayList<CustomerTasksDataModel> mandatoryTaskList = new ArrayList<>();
        mandatoryTaskList.addAll(CustomerTasksTableAdapter.getAllMandatoryTask(customer_id));
        if (mandatoryTaskList.size() == 0) {
            return false;
        }
        for (int i = 0; i < mandatoryTaskList.size(); i++) {
            ArrayList<CompleteTasksDataModel> updatedList = new ArrayList<>();
            updatedList.addAll(CompletedTaskTableAdapter.getSingleTask(transaction_id, mandatoryTaskList.get(i).getCst_ID()));
            if (updatedList.size() == 0) {
                return false;
            }
        }
        return true;
    }

    public boolean checkMandatoryCustomerInventoryIsDone() {

        ArrayList<ProductLocationDataModel> mandatoryProductLocationList = new ArrayList<>();
        mandatoryProductLocationList.addAll(ProductLocationMasterAdapter.getAllMandatoryInvLocation(customer_id));
        if (mandatoryProductLocationList.size() != 0) {
        for (int i = 0; i < mandatoryProductLocationList.size(); i++) {
            ArrayList<InventoryHeaderDataModel> inventoryDoneList = new ArrayList<>();
            inventoryDoneList.addAll(InventoryLocationTable.getSingleDoneInvData(transaction_id, mandatoryProductLocationList.get(i).getCil_ID()));
            if (inventoryDoneList.size() == 0) {
                return false;
            }
        }
    }else {
            String tranid = InventoryLocationTable.GetTransaction(transaction_id);
            if(tranid.equals("")){
                return false;
            }
        }
        return true;
    }


    public boolean checkMandatoryAssetTrackingIsDone() {

        ArrayList<CustomerCoolersDataModel> mandatoryAssetList = new ArrayList<>();
        mandatoryAssetList.addAll(CustomerCoolersTableAdapter.getListOfMandatoryCoolers(customer_id));
        if (mandatoryAssetList.size() == 0) {
            return false;
        }
        for (int i = 0; i < mandatoryAssetList.size(); i++) {
            ArrayList<CustomCoolerUpdateDataModel> updatedList = new ArrayList<>();
            updatedList.addAll(CustomerCoolerUpdateTableAdapter.getAllCoolerUpdatedData(transaction_id, mandatoryAssetList.get(i).getClmID()));
            if (updatedList.size() == 0) {
                return false;
            }
        }
        return true;

    }

    @Override
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ItemPricingActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "2": {
                    if (fromPage.equals("ah")) {
                        Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ItemAvailabilityAhHomeHeaderActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);
                    } else {
                        ItemAvilabiltyTableAdapterTemp.deleteRecord(transaction_id);
                        LoginSharedPref.setDeselect("Y");
                        Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ItemAvailabilityActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);
                    }
                }
                break;
                case "3": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CustomerComplaintsListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "4": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CompetitorActivitiesListingActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;


                case "5": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, SurveyHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "6": {
                    if (transaction_id.equals("0")) {
                    } else {
                        Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, TaskHeaderActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);
                    }
                }
                break;
                case "7": {
                    if (fromPage.equals("ah")) {
                        Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, AHOutOfStockHeaderActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);

                    } else {
                        Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, OutOfStockHomeActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("fromPage", fromPage);
                        startActivity(intent);
                    }
                }
                break;
                case "8": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, InventoryLocationActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "9": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, BrochureActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "10": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CaptureImageMerchandisingActivity.class);
                    intent.putExtra("intentFlag", "before");
                    intent.putExtra("custID", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "11": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, DisplayAgreementHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "12": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CustomerActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "13": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CustomerRequestActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "14": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CoolersActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "15": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, ReturnRequestHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "16": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, DisputeRequestHomeActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
                case "17": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, CreditNoteRequestHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;

                case "18": {
                    Intent intent = new Intent(MerchandisingHomeDynamicActivity.this, LocationActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
                break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void getOOSData() {
        String cseID;

        cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GETAHOOSHEADERPHP)
                    .setListener(this)
                    .setKeys(GETAHOOSHEADERKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id,cseID})
                    .setTag(GETAHOOSHEADERTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void getItemAvailData() {

        String cseID;
        cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + AHSelItemAvailabilityHeaderPhp)
                    .setTag(AHSelItemAvailabilityHeaderTag)
                    .setListener(this)
                    .setKeys(AHSelItemAvailabilityHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customer_id, LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getRouteId(),cseID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(Constants.GETAHOOSHEADERTag)) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    dynamicHomeAdaptor.updateList(filterByVisibility());
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GETAHOOSHEADERJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        dynamicArrayLists.get(6).setVisible(true);
                        dynamicArrayLists.get(6).setEnable(true);

                    }
                    dynamicHomeAdaptor.updateList(filterByVisibility());
                }
            } else if (String.valueOf(tag).equals(Constants.AHSelItemAvailabilityHeaderTag)) {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    dynamicArrayLists.get(1).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicHomeAdaptor.updateList(filterByVisibility());
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelItemAvailabilityHeaderJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (MerchTransaction.contains("ITA")) {
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(1).setEnable(true);
                        } else {
                            dynamicArrayLists.get(1).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                        }

                    }
                    dynamicHomeAdaptor.updateList(filterByVisibility());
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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(Constants.AHSelItemAvailabilityHeaderTag)) {

                dynamicArrayLists.get(1).setVisible(false);
                dynamicArrayLists.get(1).setEnable(false);
                dynamicHomeAdaptor.updateList(filterByVisibility());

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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}