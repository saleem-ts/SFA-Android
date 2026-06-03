package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.OutOfStkAhHeaderActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.CreditNote.CreditNoteHeaderActivity;
import com.product.sfa.actionhistory.ImgCaptureAHHeader.ImageCaptureAhHomeActivity;
import com.product.sfa.actionhistory.ReturnRequest.ReturnRequestAHHeaderActivity;
import com.product.sfa.actionhistory.ahcompetitor.AHCompetitorActivitiesListingActivity;
import com.product.sfa.actionhistory.ahcustomercomplaint.AHCustomerComplaintsListActivity;
import com.product.sfa.actionhistory.cusInvAhHeader.CustomerInventoryAhHomeHeaderActivity;
import com.product.sfa.actionhistory.disputeRequest.DisputeRequestActivity;
import com.product.sfa.actionhistory.AHitemAvailabilty.ItemAvailabilityAhHomeHeaderActivity;
import com.product.sfa.actionhistory.itemPricingAhHeader.ItemPricingHeaderAhHomeActivity;
import com.product.sfa.actionhistory.surveyah.SurveyAHHeaderActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.coolertracking.CoolersActivity;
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

import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerActivityTableAdapter;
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
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetDisputeRequestHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestTag;
import static com.product.sfa.utils.volley.Constants.SelCreditNoteHeaderTag;
import static com.product.sfa.utils.volley.Constants.displayAgreementCountRequestKeys;
import static com.product.sfa.utils.volley.Constants.displayAgreementCountTag;

public class MerchandisingCustomerServiceActivity extends AppCompatActivity implements
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,DynamicListener{
    TextView tvSurveyCount,tvTaskCount,tvCusActivityCount,tvCusReqCount,tvDisplayAgreementCount,tvAppBarTitle;
    View inventView;
    RelativeLayout rlBack,rlSurvey,rlCusActivity,rlCusRequest,rlDisplayAgreement,rlTask;
    ProgressBar progressBar;

    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicMerchandiserAdapter dynamicHomeAdaptor;
    String value = LoginSharedPref.getRotMerchtrans();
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
        dynamicArrayLists.clear();
        String[] name = {"Total Survey", "Active Display Agreements" ,
                "Task", "Customer Activity",
                "Customer Requests", "Customer Complaints",
                "Competitor Activities", "Item Pricing",
                "Item Availability", "Out of Stock",
                "Customer Inventory", "Brochure",
                "Image Capture", "Asset Tracking","Dispute Note Requests","Return Requests","Credit Note Requests"};
        String[] id = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14","15","16","17"};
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
                getResources().getString(R.string.Customer_Request), "Asset Tracking","Request disagreement or conflict","Schedule with or without invoices return","Request credit note against items"};
        int[] img = {R.drawable.survey, R.drawable.displayagreement1,  R.drawable.task1,
                R.drawable.activity, R.drawable.request,
                R.drawable.badreview,
                R.drawable.competitor, R.drawable.pricing,R.drawable.itemavailability1, R.drawable.outofstock,
                R.drawable.inventoryy, R.drawable.brochure, R.drawable.initial,
                R.drawable.asset,R.drawable.dr,R.drawable.srrr,R.drawable.cnr};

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

        //  setButtonDisable();




//       {
//
//            if (value.contains("IP")) {
//                dynamicArrayLists.get(0).setEnable(true);
//                dynamicArrayLists.get(0).setVisible(true);
//            } else {
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
//            }
//            if (value.contains("IA")) {
//                dynamicArrayLists.get(1).setEnable(true);
//                dynamicArrayLists.get(1).setVisible(true);
//            } else {
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//            }
//
//            if (value.contains("CC")) {
//                dynamicArrayLists.get(2).setEnable(true);
//                dynamicArrayLists.get(2).setVisible(true);
//            } else {
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
//            }
//            if (value.contains("CA")) {
//                dynamicArrayLists.get(3).setEnable(true);
//                dynamicArrayLists.get(3).setVisible(true);
//            } else {
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
//            }
//
//
//            if (value.contains("S")) {
//                dynamicArrayLists.get(4).setEnable(true);
//                dynamicArrayLists.get(4).setVisible(true);
//            } else {
//                dynamicArrayLists.get(4).setEnable(false);
//                dynamicArrayLists.get(4).setVisible(false);
//            }
//
//            if (value.contains("T")) {
//                dynamicArrayLists.get(5).setEnable(true);
//                dynamicArrayLists.get(5).setVisible(true);
//            } else {
//                dynamicArrayLists.get(5).setEnable(false);
//                dynamicArrayLists.get(5).setVisible(false);
//            }
//
//            if (value.contains("OOS")) {
//                dynamicArrayLists.get(6).setEnable(true);
//                dynamicArrayLists.get(6).setVisible(true);
//            } else {
//                dynamicArrayLists.get(6).setEnable(false);
//                dynamicArrayLists.get(6).setVisible(false);
//            }
//
//            if (value.contains("CIY")) {
//                dynamicArrayLists.get(7).setEnable(true);
//                dynamicArrayLists.get(7).setVisible(true);
//            } else {
//                dynamicArrayLists.get(7).setEnable(false);
//                dynamicArrayLists.get(7).setVisible(false);
//            }
//            if (value.contains("B")) {
//                dynamicArrayLists.get(8).setEnable(true);
//                dynamicArrayLists.get(8).setVisible(true);
//            } else {
//                dynamicArrayLists.get(8).setEnable(false);
//                dynamicArrayLists.get(8).setVisible(false);
//            }
//            if (value.contains("IC")) {
//                dynamicArrayLists.get(9).setEnable(true);
//                dynamicArrayLists.get(9).setVisible(true);
//            } else {
//                dynamicArrayLists.get(9).setEnable(false);
//                dynamicArrayLists.get(9).setVisible(false);
//            }
//
//            if (value.contains("DA")) {
//                dynamicArrayLists.get(10).setEnable(true);
//                dynamicArrayLists.get(10).setVisible(true);
//            } else {
//                dynamicArrayLists.get(10).setEnable(false);
//                dynamicArrayLists.get(10).setVisible(false);
//            }
//
//            if (value.contains("A")) {
//                dynamicArrayLists.get(11).setEnable(true);
//                dynamicArrayLists.get(11).setVisible(true);
//            } else {
//                dynamicArrayLists.get(11).setEnable(false);
//                dynamicArrayLists.get(11).setVisible(false);
//            }
//
//            if (value.contains("R")) {
//                dynamicArrayLists.get(12).setEnable(true);
//                dynamicArrayLists.get(12).setVisible(true);
//            } else {
//                dynamicArrayLists.get(12).setEnable(false);
//                dynamicArrayLists.get(12).setVisible(false);
//            }
//            if (value.contains("AT")) {
//                dynamicArrayLists.get(13).setEnable(true);
//                dynamicArrayLists.get(13).setVisible(true);
//            } else {
//                dynamicArrayLists.get(13).setEnable(false);
//                dynamicArrayLists.get(13).setVisible(false);
//            }
//        }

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
        super.onCreate(savedInstanceState);
        InvoiceHeaderTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        ARCollectionHeaderTableAdapter.init(this);
        AdvancePaymentHeaderTableAdapter.init(this);
        ItemPricingTableAdapter.init(this);
        ItemAvilabiltyTableAdapter.init(this);
        TransactionIDTableAdapter.init(this);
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
        CustomerTransactionMasterTableAdapter.init(this);
        CustomerActivityTableAdapter.init(this);
        setContentView(R.layout.activity_merchandising_k_p_i_dynamic);
        cast();
        initViewsToViews();
        setDynamicRv();
        setInitData();
        getMerchandisingData();
        getReturnRequestData();
        getCreditNoteData();
        getDisputeRequestData();
        listeners();
    }



    private void initViewsToViews() {
        String name= CustomerTransactionMasterTableAdapter.getTRN_NameFromId("6");
        tvAppBarTitle.setText(name);
    }


    private void cast() {
        inventView =findViewById(R.id.abl_customer_selection);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
//        tvSurveyCount = findViewById(R.id.tv_survey_count);
//        tvDisplayAgreementCount = findViewById(R.id.tv_count_display_agreement_survey_report);
//        tvTaskCount = findViewById(R.id.tv_count_completed_tasks_survey_report);
//        tvCusActivityCount= findViewById(R.id.tv_count_customer_activity_survey_report);
//        tvCusReqCount= findViewById(R.id.tv_count_customer_requests_survey_report);
//        rlSurvey= findViewById(R.id.rl_survey);
//        rlDisplayAgreement= findViewById(R.id.rl_display_agreement_survey_report);
//        rlTask= findViewById(R.id.rl_completed_tasks_survey_report);
//        rlCusActivity= findViewById(R.id.rl_customer_activity_survey_report);
//        rlCusRequest= findViewById(R.id.rl_customer_requests_survey_report);
        progressBar = new ProgressBar(this);
    }
    private void getMerchandisingData() {
        String date_time_string = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY);
        String date = "";
        String[] dateTimeParts = date_time_string.split("\\|");
        date = dateTimeParts[0].trim();
        int cusRequestCount = NewRequestTableAdapter.getCount(date);
       // int cusRequestCount = NewRequestTableAdapter.getcusRequestCount();

        if (cusRequestCount>0){

            if (value.contains("R")) {
                dynamicArrayLists.get(4).setEnable(true);
                dynamicArrayLists.get(4).setVisible(true);
            } else {
                dynamicArrayLists.get(4).setEnable(false);
                dynamicArrayLists.get(4).setVisible(false);
            }
        } else {
            dynamicArrayLists.get(4).setEnable(false);
            dynamicArrayLists.get(4).setVisible(false);
        }
        if (CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNotForAhHome()) {
            if (value.contains("CC")) {
                dynamicArrayLists.get(5).setVisible(true);
                dynamicArrayLists.get(5).setEnable(true);}
            else{
                dynamicArrayLists.get(5).setVisible(false);
                dynamicArrayLists.get(5).setEnable(false);
            }
        }else{
            dynamicArrayLists.get(5).setVisible(false);
            dynamicArrayLists.get(5).setEnable(false);
        }
        dynamicHomeAdaptor.updateList(filterByVisibility());



    }

    @Override
    public void OnClick(String id) {

        switch (id)
        {
            case "1": {
                Intent intent = new Intent(this, SurveyAHHeaderActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }break;

            case "2": {
                Intent intent = new Intent(this, DisplayAgreementHomeActivity.class);
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                intent.putExtra("fromPage", "kpi");
                startActivity(intent);
            }break;

            case "3": {
                Intent intent = new Intent(this, TaskHeaderActivity.class);
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                intent.putExtra("fromPage", "kpi");
                startActivity(intent);
            }
            break;

            case "4": {
                Intent intent = new Intent(this, CustomerActivity.class);
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                intent.putExtra("fromPage", "kpi");
                startActivity(intent);
            }
            break;

            case "5": {
                Intent intent = new Intent(this, CustomerRequestActivity.class);
                intent.putExtra("customer_id", "");
                intent.putExtra("transaction_id", "");
                intent.putExtra("fromPage", "kpi");
                startActivity(intent);
            }break;

            case "6":{
                Intent intent = new Intent(this, AHCustomerComplaintsListActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;


            case "7":{
                Intent intent = new Intent(this, AHCompetitorActivitiesListingActivity.class);

                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;


            case "9":{
                Intent intent = new Intent(this, ItemAvailabilityAhHomeHeaderActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "8":{
                Intent intent = new Intent(this, ItemPricingHeaderAhHomeActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;



            case "10":{
                Intent intent = new Intent(this, OutOfStkAhHeaderActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

            case "11":{
                Intent intent = new Intent(this, CustomerInventoryAhHomeHeaderActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

            case "12":{
//            Intent intent = new Intent(this, OutOfStkAhHeaderActivity.class);
//            intent.putExtra("fromPage", "ahHome");
//            intent.putExtra("customer_id", " ");
//            intent.putExtra("transaction_id", " ");
//            startActivity(intent);
            }
            break;

            case "13":{
                Intent intent = new Intent(this, ImageCaptureAhHomeActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("custID", " ");
                intent.putExtra("transaction_id", " ");
                intent.putExtra("intentFlag", "before");
                startActivity(intent);
            }
            break;

            case "14":{
                Intent intent = new Intent( this, CoolersActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

            case "15":{
                Intent intent = new Intent( this, DisputeRequestActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

            case "16":{
                Intent intent = new Intent( this, ReturnRequestAHHeaderActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;
            case "17":{
                Intent intent = new Intent( this, CreditNoteHeaderActivity.class);
                intent.putExtra("fromPage", "kpi");
                intent.putExtra("customer_id", " ");
                intent.putExtra("transaction_id", " ");
                startActivity(intent);
            }
            break;

        }

    }

    private void getDisplayAgreementCount() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.displayAgreementCountPHP)
                    .setKeys(displayAgreementCountRequestKeys)
                    .setValues(new String[]{
                            StartEndDayProcessSharedPref.getUdpId(),
                            getString(R.string.datakey)
                    })
                    .setTag(displayAgreementCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.ok), "", "");
        }
    }


    private void getReturnRequestData() {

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
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), "", ""})
                    .setLogfile(true)
                    .start();

        }
        else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.ok), "", "");
        }
    }
    private void getCreditNoteData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelCreditNoteHeaderPHP)
                    .setTag(SelCreditNoteHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.SelCreditNoteHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),"",""})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.ok), "", "");

        }

    }
    private void getDisputeRequestData() {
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
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.ok), "", "");
        }
    }
    private void listeners() {
        rlBack.setOnClickListener(v ->
                finish()
        );
//        rlCusActivity.setOnClickListener(v -> {
//            Intent intent = new Intent(this, CustomerActivity.class);
//            intent.putExtra("customer_id", "");
//            intent.putExtra("transaction_id", "");
//            intent.putExtra("fromPage", "kpi");
//            startActivity(intent);
//        });
//        rlCusRequest.setOnClickListener(v -> {
//            Intent intent = new Intent(this, CustomerRequestActivity.class);
//            intent.putExtra("customer_id", "");
//            intent.putExtra("transaction_id", "");
//            intent.putExtra("fromPage", "kpi");
//            startActivity(intent);
//        });
//        rlTask.setOnClickListener(v -> {
//            Intent intent = new Intent(this, TaskHeaderActivity.class);
//            intent.putExtra("customer_id", "");
//            intent.putExtra("transaction_id", "");
//            intent.putExtra("fromPage", "kpi");
//            startActivity(intent);
//        });
//        rlDisplayAgreement.setOnClickListener(v -> {
//            Intent intent = new Intent(this, DisplayAgreementHomeActivity.class);
//            intent.putExtra("customer_id", "");
//            intent.putExtra("transaction_id", "");
//            intent.putExtra("fromPage", "kpi");
//            startActivity(intent);
//        });
//        rlSurvey.setOnClickListener(v -> {
//            Intent intent = new Intent(this, SurveyHeaderKPIActivity.class);
//            startActivity(intent);
//        });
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag.equals(displayAgreementCountTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.displayAgreementCountJson, Constants.JSON_ARRAY_RESULT);
                if(res[0][0].equals("")||res[0][0].equals("0")){
                    // tvDisplayAgreementCount.setText("0");

                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);

                }
                else {
                    String displayAgreementCount = res[0][0];
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                    // tvDisplayAgreementCount.setText(String.valueOf(displayAgreementCount));
                }
                dynamicHomeAdaptor.updateList(filterByVisibility());
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
       else if(tag.equals(GetReturnRequestTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestJson, Constants.JSON_ARRAY_RESULT);
                if(res.length>0)
                {
                    // tvDisplayAgreementCount.setText("0");
                    dynamicArrayLists.get(15).setEnable(true);
                    dynamicArrayLists.get(15).setVisible(true);


                }
                else {
                    dynamicArrayLists.get(15).setEnable(false);
                    dynamicArrayLists.get(15).setVisible(false);

                    // tvDisplayAgreementCount.setText(String.valueOf(displayAgreementCount));
                }
                dynamicHomeAdaptor.updateList(filterByVisibility());
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            }
        }
        else if(tag.equals(SelCreditNoteHeaderTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCreditNoteHeaderJson, Constants.JSON_ARRAY_RESULT);
                if(res.length>0)
                {
                    dynamicArrayLists.get(16).setEnable(true);
                    dynamicArrayLists.get(16).setVisible(true);
                }
                else {
                    dynamicArrayLists.get(16).setEnable(false);
                    dynamicArrayLists.get(16).setVisible(false);
                }
                dynamicHomeAdaptor.updateList(filterByVisibility());
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
        else if(tag.equals(GetDisputeRequestHeaderTag)){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            } else {
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetDisputeRequestHeaderJson, Constants.JSON_ARRAY_RESULT);
                if(res.length>0)
                {
                    dynamicArrayLists.get(14).setEnable(true);
                    dynamicArrayLists.get(14).setVisible(true);
                }
                else {
                    dynamicArrayLists.get(14).setEnable(false);
                    dynamicArrayLists.get(14).setVisible(false);
                }
                dynamicHomeAdaptor.updateList(filterByVisibility());
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.displayAgreementCountTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
    }


}