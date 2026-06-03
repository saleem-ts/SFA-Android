package com.product.sfa.merchandising.home;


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

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.AhMerchOthersActivity;
import com.product.sfa.merchandising.ItemPricing.ItemPricingActivity;
import com.product.sfa.merchandising.competitoractivities.CompetitorActivitiesListingActivity;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
import com.product.sfa.merchandising.customercomplaints.CustomerComplaintsListActivity;
import com.product.sfa.merchandising.home.ItemAvailability.ItemAvailabilityActivity;
import com.product.sfa.merchandisingothers.customerinventory.inventorylocation.InventoryLocationActivity;
import com.product.sfa.merchandisingothers.outofstk.OutOfStockHomeActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;

import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerCoolersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompetitorActivitiesTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerCoolerUpdateTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomCoolerUpdateDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolersDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.File;
import java.util.ArrayList;


public class MerchandisingHomeActivity extends AppCompact {

    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title, rlBack;
    CardView cvInitial, cvFinal, cvoutofstock, cvCompetitor, cvAssettracking,cvCusInventory, cvMessage, cvStart, cvExit,
            cvSurvey, cvOutOfStock, cvBrochure, cvItemPricing, cvBrochure2, cvSurvey2, cvInventory, cv_item_availablity;
    String customer_id, transaction_id, fromPage;

    CardView cvItmAvailability;

    ImageView ivCheckedItmAvailability, ivCheckedItmPricing, ivCheckedCusComplaints,
             ivCheckedAssetTracking, ivCheckedCompetitor;
    boolean isIaMAnd = false, isIpMAnd = false,  isCcMAnd = false,
            isAtMAnd = false, isCaMAnd = false;
    CustomerDataModel cusData;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        ItemPricingTableAdapter.init(this);
        ItemAvilabiltyTableAdapter.init(this);
        CustomerGenComplaintsTableAdapter.init(this);
        CompetitorActivitiesTableAdapter.init(this);
        CustomerCoolerUpdateTableAdapter.init(this);
        CustomerCoolersTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        CustomerTransactionMasterTableAdapter.init(this);
        InventoryHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_merchandising_home);
        getIntentValues();
        cast();
        initValuesToViews();
        listeners();
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        setButtonDisable();
        setButtonEnable(cusData.getRcs_MerchFeatures());
        if (fromPage.equals("ah")) {
            enableButton();
        }

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        albView = findViewById(R.id.abl_customer_selection);
        rl_title = albView.findViewById(R.id.rl_title);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        cvAssettracking = findViewById(R.id.cv_asset_tracking);
        cvoutofstock = findViewById(R.id.cv_complaints);
        cvCusInventory = findViewById(R.id.cv_competitor);
        cvItemPricing = findViewById(R.id.cv_item_pricing);
        cvItmAvailability = findViewById(R.id.cv_item_availability);
        ivCheckedItmPricing = findViewById(R.id.iv_check_itemPricing);
        ivCheckedItmAvailability = findViewById(R.id.iv_check_itemAvail);
        ivCheckedCusComplaints = findViewById(R.id.iv_check_custCompl);
        ivCheckedCompetitor = findViewById(R.id.iv_check_compitActivity);
        ivCheckedAssetTracking = findViewById(R.id.iv_check_assetTracking);

    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        cvAssettracking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MerchandisingHomeActivity.this, CoolersActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
        });

        cvItmAvailability.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MerchandisingHomeActivity.this, ItemAvailabilityActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
        });

//        cvCompetitor.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeActivity.this, CompetitorActivitiesListingActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
        cvoutofstock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MerchandisingHomeActivity.this, OutOfStockHomeActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
        });

        cvItemPricing.setOnClickListener(v -> {

            Intent intent = new Intent(MerchandisingHomeActivity.this, ItemPricingActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("fromPage", fromPage);
            startActivity(intent);


        });
        cvCusInventory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MerchandisingHomeActivity.this, InventoryLocationActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
        });


//        cvCooler.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingHomeActivity.this, CoolersActivity.class);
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
//                Intent intent = new Intent(MerchandisingHomeActivity.this, CustomerComplaintsListActivity.class);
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
//                Intent intent = new Intent(MerchandisingHomeActivity.this, CompetitorActivitiesListingActivity.class);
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
//                Intent intent = new Intent(MerchandisingHomeActivity.this, MessageBroadcastingListActivity.class);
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
//                Intent intent = new Intent(MerchandisingHomeActivity.this, DynamicSurveyActivity.class);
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
//            Intent intent = new Intent(MerchandisingHomeActivity.this, ItemPricingActivity.class);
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
        String name= CustomerTransactionMasterTableAdapter.getTRN_NameFromId("8");
       tvTitle.setText(name);
//        tvTitle.setText(getResources().getString(R.string.Merchandising));
        setMandatory(CustomerTableAdapter.getSingleCustomerMandatory(customer_id));

    }

    @Override
    protected void onResume() {
        super.onResume();
        checkMandatoryDone();
    }

    public void viewPDF() {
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

    private void enableButton() {

        if (ItemPricingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
            cvItemPricing.setEnabled(true);
            cvItemPricing.setAlpha(1f);
        } else {
            cvItemPricing.setEnabled(false);
            cvItemPricing.setAlpha(0.5f);
        }
        if (ItemAvilabiltyTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
            cvItmAvailability.setEnabled(true);
            cvItmAvailability.setAlpha(1f);
        } else {
            cvItmAvailability.setEnabled(false);
            cvItmAvailability.setAlpha(0.5f);
        }
        if(OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvoutofstock.setEnabled(true);
            cvoutofstock.setAlpha(1f);
        }else{
            cvoutofstock.setEnabled(false);
            cvoutofstock.setAlpha(0.5f);
        }

        if (CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)) {
            cvAssettracking.setEnabled(true);
            cvAssettracking.setAlpha(1f);
        } else {
            cvAssettracking.setEnabled(false);
            cvAssettracking.setAlpha(0.5f);
        }
        if(InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
            cvCusInventory.setEnabled(true);
            cvCusInventory.setAlpha(1f);
        }else{
            cvCusInventory.setEnabled(false);
            cvCusInventory.setAlpha(0.5f);
        }

    }

    public void setButtonDisable() {

        cvItmAvailability.setEnabled(false);
        cvItmAvailability.setAlpha(0.5f);
        cvItemPricing.setEnabled(false);
        cvItemPricing.setAlpha(0.5f);
        cvoutofstock.setEnabled(false);
        cvoutofstock.setAlpha(0.5f);
        cvAssettracking.setEnabled(false);
        cvAssettracking.setAlpha(0.5f);
//        cvCompetitor.setEnabled(false);
//        cvCompetitor.setAlpha(0.5f);

    }
    public void setButtonEnable(String value) {
        String[] mand = value.split("\\s*-\\s*");
        for (int i = 0; i < mand.length; i++) {
            switch (mand[i]) {
                case "IA":
                    cvItmAvailability.setEnabled(true);
                    cvItmAvailability.setAlpha(1.0f);
                    break;
                case "IP":
                    cvItemPricing.setEnabled(true);
                    cvItemPricing.setAlpha(1.0f);
                    break;
                case "CC":
                    cvoutofstock.setEnabled(true);
                    cvoutofstock.setAlpha(1.0f);
                    break;
                case "AT":
                    cvAssettracking.setEnabled(true);
                    cvAssettracking.setAlpha(1.0f);
                    break;
//                case "CA":
//                    cvCompetitor.setEnabled(true);
//                    cvCompetitor.setAlpha(1.0f);
//                    break;
            }
        }
    }
        public void setMandatory(String value) {
        String[] mand = value.split("\\s*-\\s*");
        for (int i = 0; i < mand.length; i++) {
            switch (mand[i]) {
                case "IA":
                    isIaMAnd = true;
                    break;
                case "IP":
                    isIpMAnd = true;
                    break;
                case "CC":
                    isCcMAnd = true;
                    break;
                case "AT":
                    isAtMAnd = true;
                    break;
                case "CA":
                    isCaMAnd = true;
                    break;

            }
        }

        // if any cooler is mandatory
        ArrayList<CustomerCoolersDataModel> mandatoryAssetList = new ArrayList<>();
        mandatoryAssetList.addAll(CustomerCoolersTableAdapter.getListOfMandatoryCoolers(customer_id));
        if (mandatoryAssetList.size() > 0) {
            isAtMAnd = true;
        }

    }

    public void checkMandatoryDone() {
//item avil
        float ItmAvailabilityCount = ItemAvilabiltyTableAdapter.getInvoiceCount(transaction_id);
        //float PrdCount = RouteItemsTableAdapter.getItemAvailabilityCount(customer_id);
        if (isIaMAnd) {
            if (ItmAvailabilityCount > 0) {
                ivCheckedItmAvailability.setVisibility(View.VISIBLE);
                ivCheckedItmAvailability.setImageDrawable(getResources().getDrawable(R.drawable.checked));

            } else {
                ivCheckedItmAvailability.setVisibility(View.VISIBLE);
                ivCheckedItmAvailability.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));

            }
        } else if (ItmAvailabilityCount > 0) {
            ivCheckedItmAvailability.setVisibility(View.VISIBLE);
            ivCheckedItmAvailability.setImageDrawable(getResources().getDrawable(R.drawable.checked));

        } else {
            ivCheckedItmAvailability.setVisibility(View.GONE);
        }

//itm price
        float ItmAPricingCount = ItemPricingTableAdapter.getInvoiceCount(transaction_id);
        if (isIpMAnd) {
            if (ItmAPricingCount > 0) {
                ivCheckedItmPricing.setVisibility(View.VISIBLE);
                ivCheckedItmPricing.setImageDrawable(getResources().getDrawable(R.drawable.checked));

            } else {
                ivCheckedItmPricing.setVisibility(View.VISIBLE);
                ivCheckedItmPricing.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));

            }
        } else if (ItmAPricingCount > 0) {
            ivCheckedItmPricing.setVisibility(View.VISIBLE);
            ivCheckedItmPricing.setImageDrawable(getResources().getDrawable(R.drawable.checked));

        } else {
            ivCheckedItmPricing.setVisibility(View.GONE);
        }

//cust compl

        float CusCountCount = CustomerGenComplaintsTableAdapter.getInvoiceCount(transaction_id);
        if (CusCountCount > 0) {
            ivCheckedCusComplaints.setVisibility(View.VISIBLE);
            ivCheckedCusComplaints.setImageDrawable(getResources().getDrawable(R.drawable.checked));

        } else {

            if (isCcMAnd) {
                ivCheckedCusComplaints.setVisibility(View.VISIBLE);
                ivCheckedCusComplaints.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));

            } else {
                ivCheckedCusComplaints.setVisibility(View.GONE);
            }
        }


  //Compt act

        float CompetitorActivitiesCount = CompetitorActivitiesTableAdapter.getInvoiceCount(transaction_id);
        if (CompetitorActivitiesCount > 0) {
            ivCheckedCompetitor.setVisibility(View.VISIBLE);
            ivCheckedCompetitor.setImageDrawable(getResources().getDrawable(R.drawable.checked));


        } else {
            if (isCaMAnd) {
                ivCheckedCompetitor.setVisibility(View.VISIBLE);
                ivCheckedCompetitor.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));

            } else {
                ivCheckedCompetitor.setVisibility(View.GONE);
            }
        }
//asset tracking
        if (isAtMAnd) {
            if (checkMandatoryAssetTrackingIsDone()) {
                ivCheckedAssetTracking.setVisibility(View.VISIBLE);
                ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.checked));

            } else {
                ivCheckedAssetTracking.setVisibility(View.VISIBLE);
                ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));

            }
        } else {

            if (checkMandatoryAssetTrackingIsDone()) {
                ivCheckedAssetTracking.setVisibility(View.VISIBLE);
                ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.checked));

            } else {

                if(CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
                    ivCheckedAssetTracking.setVisibility(View.VISIBLE);
                    ivCheckedAssetTracking.setImageDrawable(getResources().getDrawable(R.drawable.checked));

                }else{
                    ivCheckedAssetTracking.setVisibility(View.GONE);
                }


            }

        }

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
}