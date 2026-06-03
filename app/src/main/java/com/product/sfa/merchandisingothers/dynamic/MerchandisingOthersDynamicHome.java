package com.product.sfa.merchandisingothers.dynamic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.MerchandisingOthersHome;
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
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ProductLocationMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CusActivityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockCaptureImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.OutOfStockHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrochureDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CompleteTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerTasksDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductLocationDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class MerchandisingOthersDynamicHome extends AppCompact implements DynamicListener{

    TextView tvTitle;
    ImageView iv_back;
    View albView;
    RelativeLayout rl_title,rlBack;
    CardView cvSurvey, cvTask, cvOutStock, cvCusInventory, cvBrochure, cvImageCapture, cvDisplayAgreement, cvCusActivity,cvCusRequest;
    String customer_id, transaction_id, fromPage,taskId;
    ImageView  ivCheckedOutOfStock,   ivCheckedInventory,
            ivCheckedSurvey,   ivCheckedDisplayAgreement, ivCheckedTasks, ivCheckedImageCapture,ivCusActivity,ivCusRequest;
    boolean  isOosMAnd = false,isIMAnd = false, isSMAnd = false,  isDaMAnd = false, isTMAnd = false, isIcMAnd = false , isCaMand = false ,isCrMand = false;
    CustomerDataModel cusData;

// 0   Survey
//  1          Task
//  2  Out of Stock
//   3 Customer Inventory
//   4 Brochure
//   5 Image Capture
//   6 Display Agreements
//   7 Customer Activity
//   8 Customer Requests



    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicMerchandiserOthersAdapter dynamicHomeAdaptor;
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
        dynamicHomeAdaptor = new DynamicMerchandiserOthersAdapter(this, dynamicArrayLists);
        rv_dynamic.setAdapter(dynamicHomeAdaptor);
    }


    private void setInitData() {
        dynamicArrayLists.clear();
        String[] name = {"Survey", "Task", "Out of Stock", "Customer Inventory","Brochure",
                "Image Capture","Display Agreements","Customer Activity","Customer Requests"};
        String[] id = {"1", "2", "3", "4","5","6","7","8","9"};
        String[] desc = {getResources().getString(R.string.Survey_desc),
                getResources().getString(R.string.Task_desc),
                getResources().getString(R.string.Out_of_Stock_desc),
                getResources().getString(R.string.Customer_Inventory_desc),
                getResources().getString(R.string.Brochure_desc),
                getResources().getString(R.string.Image_Capture_desc),
                getResources().getString(R.string.Display_Agreements_desc),
                getResources().getString(R.string.Customer_Activity),
                getResources().getString(R.string.Customer_Request)};
        int[] img = {R.drawable.survey, R.drawable.task1, R.drawable.outofstock,
                R.drawable.inventoryy, R.drawable.brochure, R.drawable.initial,
                R.drawable.displayagreement1, R.drawable.activity, R.drawable.request};

        for (int i = 0; i < id.length; i++) {
            DynamicArrayList list = new DynamicArrayList();
            list.setDone(false);
            list.setMand(false);
            list.setEnable(false);
            list.setVisible(true);
            list.setFnName(name[i]);
            list.setDesc(desc[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            dynamicArrayLists.add(list);
        }
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        //  setButtonDisable();
        String value =(cusData.getRcs_MerchFeatures());

        String[] mand = value.split("\\s*-\\s*");



        if (value.contains("S")){
            dynamicArrayLists.get(0).setEnable(true);
            dynamicArrayLists.get(0).setVisible(true);
        }
        else{
            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(false);
        }

        if (value.contains("T")){
            dynamicArrayLists.get(1).setEnable(true);
            dynamicArrayLists.get(1).setVisible(true);
        }
        else{
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(false);
        }

        if (value.contains("OOS")){
            dynamicArrayLists.get(2).setEnable(true);
            dynamicArrayLists.get(2).setVisible(true);
        }
        else{
            dynamicArrayLists.get(2).setEnable(false);
            dynamicArrayLists.get(2).setVisible(false);
        }

        if (value.contains("I")){
            dynamicArrayLists.get(3).setEnable(true);
            dynamicArrayLists.get(3).setVisible(true);
        }
        else{
            dynamicArrayLists.get(3).setEnable(false);
            dynamicArrayLists.get(3).setVisible(false);
        }
        if (value.contains("B")){
            dynamicArrayLists.get(4).setEnable(true);
            dynamicArrayLists.get(4).setVisible(true);
        }
        else{
            dynamicArrayLists.get(4).setEnable(false);
            dynamicArrayLists.get(4).setVisible(false);
        }
        if (value.contains("IC")){
            dynamicArrayLists.get(5).setEnable(true);
            dynamicArrayLists.get(5).setVisible(true);
        }
        else{
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(5).setVisible(false);
        }

        if (value.contains("DA")){
            dynamicArrayLists.get(6).setEnable(true);
            dynamicArrayLists.get(6).setVisible(true);
        }
        else{
            dynamicArrayLists.get(6).setEnable(false);
            dynamicArrayLists.get(6).setVisible(false);
        }

        if (value.contains("A")){
            dynamicArrayLists.get(7).setEnable(true);
            dynamicArrayLists.get(7).setVisible(true);
        }
        else{
            dynamicArrayLists.get(7).setEnable(false);
            dynamicArrayLists.get(7).setVisible(false);
        }

        if (value.contains("R")){
            dynamicArrayLists.get(8).setEnable(true);
            dynamicArrayLists.get(8).setVisible(true);
        }
        else{
            dynamicArrayLists.get(8).setEnable(false);
            dynamicArrayLists.get(8).setVisible(false);
        }

        dynamicHomeAdaptor.updateList(filterByVisibility());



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
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandising_others_dynamic_home);
        getIntentValues();
        cast();
        initValuesToViews();
        listeners();
        setDynamicRv();
//        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//        setButtonDisable();
//        setButtonEnable(cusData.getRcs_MerchFeatures());
        if(fromPage.equals("ah")){
            enableButton();
        }
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        setInitData();
        checkMandatoryDone();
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
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        cvSurvey = findViewById(R.id.cv_survey);
        cvTask = findViewById(R.id.cv_task);
        cvOutStock = findViewById(R.id.cv_out_of_stock);
        cvCusInventory = findViewById(R.id.cv_cus_inventory);
        cvBrochure = findViewById(R.id.cv_brochure);
        cvImageCapture = findViewById(R.id.cv_image_Capture);
        cvDisplayAgreement = findViewById(R.id.cv_display_agreement);
        ivCheckedDisplayAgreement = findViewById(R.id.iv_check_dispagg);
        ivCheckedImageCapture = findViewById(R.id.iv_check_imgcap);
        ivCheckedInventory = findViewById(R.id.iv_check_invtory);
        ivCheckedOutOfStock = findViewById(R.id.iv_check_oos);
        ivCheckedTasks = findViewById(R.id.iv_check_task);
        ivCheckedSurvey = findViewById(R.id.iv_check_survey);
        cvCusActivity = findViewById(R.id.cv_cus_Activity);
        cvCusRequest = findViewById(R.id.cv_cus_request);
        ivCusActivity = findViewById(R.id.iv_check_act);
        ivCusRequest = findViewById(R.id.iv_check_request);
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
//        cvImageCapture.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, CaptureImageMerchandisingActivity.class);
//                intent.putExtra("intentFlag", "before");
//                intent.putExtra("custID", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
//        cvBrochure.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, BrochureActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                startActivity(intent);
//            }
//        });
//        cvTask.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (transaction_id.equals("0")) {
//                } else {
//                    Intent intent = new Intent(MerchandisingOthersHome.this, TaskHeaderActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("fromPage", fromPage);
//                    startActivity(intent);
//                }
//            }
//        });
//
//        cvDisplayAgreement.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, DisplayAgreementHomeActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage",fromPage);
//                startActivity(intent);
//            }
//        });
//        cvCusInventory.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, InventoryLocationActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
//
//        cvSurvey.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, SurveyHeaderActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
//                startActivity(intent);
//            }
//        });
//        cvOutStock.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, OutOfStockHomeActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage",fromPage);
//                startActivity(intent);
//            }
//        });
//
//        cvCusActivity.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, CustomerActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage",fromPage);
//                startActivity(intent);
//            }
//        });
//        cvCusRequest.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Intent intent = new Intent(MerchandisingOthersHome.this, CustomerRequestActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage",fromPage);
//                startActivity(intent);
//            }
//        });
//

    }


    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Merch_Others));
        setMandatory(CustomerTableAdapter.getSingleCustomerMandatory(customer_id));

    }

    private void enableButton() {
        // 0   Survey

        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//            cvSurvey.setEnabled(true);
//            cvSurvey.setAlpha(1f);
            dynamicArrayLists.get(0).setEnable(true);
            dynamicArrayLists.get(0).setVisible(true);
        }else{
//            cvSurvey.setEnabled(false);
//            cvSurvey.setAlpha(0.5f);
            dynamicArrayLists.get(0).setEnable(false);
            dynamicArrayLists.get(0).setVisible(false);
        }

        //  1          Task
        if(CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//            cvTask.setEnabled(true);
//            cvTask.setAlpha(1f);
            dynamicArrayLists.get(1).setEnable(true);
            dynamicArrayLists.get(1).setVisible(true);
        }else{
//            cvTask.setEnabled(false);
//            cvTask.setAlpha(0.5f);
            dynamicArrayLists.get(1).setEnable(false);
            dynamicArrayLists.get(1).setVisible(false);
        }
        //  2  Out of Stock
        if(OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//            cvOutStock.setEnabled(true);
//            cvOutStock.setAlpha(1f);
            dynamicArrayLists.get(2).setEnable(true);
            dynamicArrayLists.get(2).setVisible(true);
        }else{
//            cvOutStock.setEnabled(false);
//            cvOutStock.setAlpha(0.5f);
            dynamicArrayLists.get(2).setEnable(false);
            dynamicArrayLists.get(2).setVisible(false);
        }

//   5 Image Capture

        if(CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before")){
//            cvImageCapture.setEnabled(true);
//            cvImageCapture.setAlpha(1f);
            dynamicArrayLists.get(5).setEnable(true);
            dynamicArrayLists.get(5).setVisible(true);
        }else{
//            cvImageCapture.setEnabled(false);
//            cvImageCapture.setAlpha(0.5f);
            dynamicArrayLists.get(5).setEnable(false);
            dynamicArrayLists.get(5).setVisible(false);
        }


//   4 Brochure



        ArrayList<BrochureDataModel> brochure_list = BrochureTableAdapter.getAllBrochure(customer_id);
        if(brochure_list.size() == 0){
//            cvBrochure.setEnabled(false);
//            cvBrochure.setAlpha(0.5f);
            dynamicArrayLists.get(4).setEnable(true);
            dynamicArrayLists.get(4).setVisible(true);
        }else {
//            cvBrochure.setEnabled(true);
//            cvBrochure.setAlpha(1f);
            dynamicArrayLists.get(4).setEnable(false);
            dynamicArrayLists.get(4).setVisible(false);
        }

        //   3 Customer Inventory
        if(InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//            cvCusInventory.setEnabled(true);
//            cvCusInventory.setAlpha(1f);
            dynamicArrayLists.get(3).setEnable(true);
            dynamicArrayLists.get(3).setVisible(true);
        }else{
//            cvCusInventory.setEnabled(false);
//            cvCusInventory.setAlpha(0.5f);
            dynamicArrayLists.get(3).setEnable(false);
            dynamicArrayLists.get(3).setVisible(false);
        }
//   6 Display Agreements
        float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DA");
        if (DisplayAgreementCount > 0) {
//            cvDisplayAgreement.setEnabled(true);
//            cvDisplayAgreement.setAlpha(1f);
            dynamicArrayLists.get(6).setEnable(true);
            dynamicArrayLists.get(6).setVisible(true);
        }else {
//            cvDisplayAgreement.setEnabled(false);
//            cvDisplayAgreement.setAlpha(0.5f);

            dynamicArrayLists.get(6).setEnable(false);
            dynamicArrayLists.get(6).setVisible(false);
        }
        dynamicHomeAdaptor.updateList(filterByVisibility());

//   7 Customer Activity
//   8 Customer Requests
//        dynamicArrayLists.get(7).setEnable(true);
//        dynamicArrayLists.get(7).setVisible(true);
//        dynamicArrayLists.get(0).setEnable(false);
//        dynamicArrayLists.get(0).setVisible(false);
    }


    public void setButtonDisable() {

        cvOutStock.setEnabled(false);
        cvOutStock.setAlpha(0.5f);
        cvCusInventory.setEnabled(false);
        cvCusInventory.setAlpha(0.5f);
        cvSurvey.setEnabled(false);
        cvSurvey.setAlpha(0.5f);
        cvDisplayAgreement.setEnabled(false);
        cvDisplayAgreement.setAlpha(0.5f);
        cvTask.setEnabled(false);
        cvTask.setAlpha(0.5f);
        cvImageCapture.setEnabled(false);
        cvImageCapture.setAlpha(0.5f);
        cvCusActivity.setEnabled(false);
        cvCusActivity.setAlpha(0.5f);
        cvCusRequest.setEnabled(false);
        cvCusRequest.setAlpha(0.5f);

    }
    public void setButtonEnable(String value) {
        String[] mand = value.split("\\s*-\\s*");
        for (int i = 0; i < mand.length; i++) {
            switch (mand[i]) {
                case "OOS":
                    cvOutStock.setEnabled(true);
                    cvOutStock.setAlpha(1.0f);
                    break;

                case "I":
                    cvCusInventory.setEnabled(true);
                    cvCusInventory.setAlpha(1.0f);
                    break;

                case "S":
                    cvSurvey.setEnabled(true);
                    cvSurvey.setAlpha(1.0f);
                    break;


                case "DA":
                    cvDisplayAgreement.setEnabled(true);
                    cvDisplayAgreement.setAlpha(1.0f);
                    break;
                case "T":
                    cvTask.setEnabled(true);
                    cvTask.setAlpha(1.0f);
                    break;
                case "IC":
                    cvImageCapture.setEnabled(true);
                    cvImageCapture.setAlpha(1.0f);
                    break;

                case "A":
                    cvCusActivity.setEnabled(true);
                    cvCusActivity.setAlpha(1.0f);
                    break;

                case "R":
                    cvCusRequest.setEnabled(true);
                    cvCusRequest.setAlpha(1.0f);
                    break;

            }
        }
    }


    public void setMandatory(String value) {
        String[] mand = value.split("\\s*-\\s*");
        for (int i = 0; i < mand.length; i++) {
            switch (mand[i]) {

                case "OOS":
                    isOosMAnd = true;
                    break;

                case "I":
                    isIMAnd = true;
                    break;

                case "S":
                    isSMAnd = true;
                    break;


                case "DA":
                    isDaMAnd = true;
                    break;
                case "T":
                    isTMAnd = true;
                    break;
                case "IC":
                    isIcMAnd = true;
                    break;
                case "A":
                    isCaMand = true;
                    break;
                case "R":
                    isCrMand = true;
                    break;

            }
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


    public void checkMandatoryDone() {
//survey
        if (isSMAnd) {
            if (checkMandatorySurveyIsDone()) {
//                ivCheckedSurvey.setVisibility(View.VISIBLE);
//                ivCheckedSurvey.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(0).setDone(true);
            } else {
//                ivCheckedSurvey.setVisibility(View.VISIBLE);
//                ivCheckedSurvey.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(0).setMand(true);
            }
        } else {
            if (checkMandatorySurveyIsDone()) {
//                ivCheckedSurvey.setVisibility(View.VISIBLE);
//                ivCheckedSurvey.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(0).setDone(true);

            } else {
//                ivCheckedSurvey.setVisibility(View.GONE);
                dynamicArrayLists.get(0).setDone(false);
                dynamicArrayLists.get(0).setMand(false);
            }
        }

//task

        if (isTMAnd) {
            if (checkMandatoryTaskIsDone()) {
//                ivCheckedTasks.setVisibility(View.VISIBLE);
//                ivCheckedTasks.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(1).setDone(true);

            } else {
//                ivCheckedTasks.setVisibility(View.VISIBLE);
//                ivCheckedTasks.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(1).setMand(true);
            }
        } else {
            if(CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)){
//                ivCheckedTasks.setVisibility(View.VISIBLE);
//                ivCheckedTasks.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(1).setDone(true);
            }else{
              //  ivCheckedTasks.setVisibility(View.GONE);
                dynamicArrayLists.get(1).setDone(false);
                dynamicArrayLists.get(1).setMand(false);
            }
        }

        //out of stock
        float OuOfStockItemCount = OuOfStockItemPricingHeaderTableAdapter.getItemCount(transaction_id);
        float OutOfStockCaptureImageCount = OutOfStockCaptureImageTableAdapter.getImageCount(transaction_id);
        if (OuOfStockItemCount > 0 || OutOfStockCaptureImageCount > 0) {
//            ivCheckedOutOfStock.setVisibility(View.VISIBLE);
//            ivCheckedOutOfStock.setImageDrawable(getResources().getDrawable(R.drawable.checked));
            dynamicArrayLists.get(2).setDone(true);
        } else {
            if (isOosMAnd) {
//                ivCheckedOutOfStock.setVisibility(View.VISIBLE);
//                ivCheckedOutOfStock.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(2).setMand(true);
            } else {
               // ivCheckedOutOfStock.setVisibility(View.GONE);
                dynamicArrayLists.get(2).setDone(false);
                dynamicArrayLists.get(2).setMand(false);
            }
        }

// customer inventory
        if (isIMAnd) {
            if (checkMandatoryCustomerInventoryIsDone()) {
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//                ivCheckedInventory.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(3).setDone(true);
            }else{
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//                ivCheckedInventory.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(3).setMand(true);
            }

        }else{
            if (checkMandatoryCustomerInventoryIsDone()) {
//                ivCheckedInventory.setVisibility(View.VISIBLE);
//                ivCheckedInventory.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                dynamicArrayLists.get(3).setDone(true);
            }else{
               // ivCheckedInventory.setVisibility(View.GONE);
                dynamicArrayLists.get(3).setDone(false);
                dynamicArrayLists.get(3).setMand(false);
            }
        }

//img capture

        float ImagCaptureCount = CaptureImageMerchandisingTableAdapter.getInvoiceCount(transaction_id);
        if (ImagCaptureCount > 0) {
//            ivCheckedImageCapture.setVisibility(View.VISIBLE);
//            ivCheckedImageCapture.setImageDrawable(getResources().getDrawable(R.drawable.checked));
            dynamicArrayLists.get(5).setDone(true);
        } else {
            if (isIcMAnd) {
//                ivCheckedImageCapture.setVisibility(View.VISIBLE);
//                ivCheckedImageCapture.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(5).setMand(true);
            } else {
               // ivCheckedImageCapture.setVisibility(View.GONE);
                dynamicArrayLists.get(5).setDone(false);
                dynamicArrayLists.get(5).setMand(false);
            }
        }

        //display aggrement
        float DisplayAgreementCount = TransactionIDTableAdapter.getInvoiceCount(transaction_id, "DA");
        if (DisplayAgreementCount > 0) {
//            ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//            ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.checked));
            dynamicArrayLists.get(6).setDone(true);
        } else {
            if (isDaMAnd) {
//                ivCheckedDisplayAgreement.setVisibility(View.VISIBLE);
//                ivCheckedDisplayAgreement.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(6).setMand(true);
            } else {
              //  ivCheckedDisplayAgreement.setVisibility(View.GONE);
                dynamicArrayLists.get(6).setDone(false);
                dynamicArrayLists.get(6).setMand(false);
            }
        }

//        taskId = CustomerActivityTableAdapter.getTaskId(customer_id);
        int cusActivityCount = CusActivityDetailTableAdapter.getIsCusActivityDone(transaction_id);
        if (cusActivityCount > 0) {
//            ivCusActivity.setVisibility(View.VISIBLE);
//            ivCusActivity.setImageDrawable(getResources().getDrawable(R.drawable.checked));
            dynamicArrayLists.get(7).setDone(true);
        } else {
            if (isCaMand) {
//                ivCusActivity.setVisibility(View.VISIBLE);
//                ivCusActivity.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(7).setMand(true);
            } else {
               // ivCusActivity.setVisibility(View.GONE);
                dynamicArrayLists.get(7).setDone(false);
                dynamicArrayLists.get(7).setMand(false);
            }
        }


        if(NewRequestTableAdapter.IsDataAlreadyInDBorNot(transaction_id)){
//            ivCusRequest.setVisibility(View.VISIBLE);
//            ivCusRequest.setImageDrawable(getResources().getDrawable(R.drawable.checked));
            dynamicArrayLists.get(8).setDone(true);
        }else{
            if (isCrMand) {
//                ivCusRequest.setVisibility(View.VISIBLE);
//                ivCusRequest.setImageDrawable(getResources().getDrawable(R.drawable.mandatory));
                dynamicArrayLists.get(8).setMand(true);
            } else {
               // ivCusRequest.setVisibility(View.GONE);
                dynamicArrayLists.get(8).setDone(false);
                dynamicArrayLists.get(8).setMand(false);
            }
        }
        dynamicHomeAdaptor.updateList(filterByVisibility());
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

    @Override
    public void OnClick(String id) {
        switch (id) {
            case "1": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, SurveyHeaderActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            } break;
            case "2": {
                if (transaction_id.equals("0")) {
                } else {
                    Intent intent = new Intent(MerchandisingOthersDynamicHome.this, TaskHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            } break;
            case "3": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, OutOfStockHomeActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage",fromPage);
                startActivity(intent);
            } break;
            case "4": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, InventoryLocationActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            } break;
            case "5": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, BrochureActivity.class);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            } break;
            case "6": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, CaptureImageMerchandisingActivity.class);
                intent.putExtra("intentFlag", "before");
                intent.putExtra("custID", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }break;
            case "7": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, DisplayAgreementHomeActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage",fromPage);
                startActivity(intent);
            }break;
            case "8": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, CustomerActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage",fromPage);
                startActivity(intent);
            }break;
            case "9": {
                Intent intent = new Intent(MerchandisingOthersDynamicHome.this, CustomerRequestActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage",fromPage);
                startActivity(intent);
            }break;
        }

    }
}

