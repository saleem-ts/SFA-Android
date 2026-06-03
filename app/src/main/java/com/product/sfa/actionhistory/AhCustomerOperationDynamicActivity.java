package com.product.sfa.actionhistory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.ActionHistoryHomeDynamic.DynamicArrayList;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHFieldServiceDynamicActivity;
import com.product.sfa.actionhistory.advpayment.AdvPaymentHomeHistoryActivity;
import com.product.sfa.actionhistory.ahAsset.AHAssetDynamicActivity;
import com.product.sfa.actionhistory.ahCouponRedeem.AHCouponRedeemBottleActivity;
import com.product.sfa.actionhistory.ahCouponRedeem.CouponRedeemAhHeaderActivity;
import com.product.sfa.actionhistory.ahreturnemptybottle.AHReturnEmptyBottleHeaderActivity;
import com.product.sfa.actionhistory.arcollection.ArCollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.collection.CollectionHomeHistoryActivity;
import com.product.sfa.actionhistory.salesjob.InvoiceListActivity;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.customer.customeroperation.Dynamic.DynamicHomeAdaptor;
import com.product.sfa.customer.customeroperation.KPI.KPICusOpActivity;
import com.product.sfa.customer.customeroperation.advancepayment.AdvancePaymentHomeActivity;
import com.product.sfa.customer.customeroperation.arcollection.ArCollectionHomeActivity;
import com.product.sfa.customer.customeroperation.collection.CollectionActivity;
import com.product.sfa.customer.customeroperation.customerprofile.CustomerProfileActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.ActivityManagement.ActivityManagementActivity;
import com.product.sfa.customer.customeroperation.merchandisingnew.CustomerService.CustomerServiceActivity;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.fieldservice.dynamic.FieldServiceDynamicActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.home.MerchandisingHomeActivity;
import com.product.sfa.merchandising.home.merchandisingDynamic.MerchandisingHomeDynamicActivity;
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
import com.product.sfa.utils.sqlite.adapter.FeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ProductFeedbackImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusMapHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedSalesReqTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.BrochureTableAdapter;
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
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHCustomerFOCListTag;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedHeaderTag;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderPhp;
import static com.product.sfa.utils.volley.Constants.AHSelItemAvailabilityHeaderTag;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERKeys;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERPHP;
import static com.product.sfa.utils.volley.Constants.GETAHOOSHEADERTag;
import static com.product.sfa.utils.volley.Constants.GetDisputeRequestHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetPlanogramHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestTag;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.AHSelSpecialPriceRequestTag;

public class AhCustomerOperationDynamicActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,AhCustomerDynamicListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    TextView tvCusCode, tvExit,tvCsName, tvStartTime, tvExitTime, tvTitle;
    View albView, custView;
    ImageView iv_back,cvExit;
    RelativeLayout rl_title,rlBack;
    SwitchCompat sw_on_call;
    CardView cvOrderRequest, cvSalesJob, cvArCollection, cvAdavancePayment, cvMerchandising, cvMerchandisingOthers;
    String cus_id, transaction_id, cus_start_datetime, cus_end_datetime, customer_name, customer_code,
            cus_Arabic,CusVisit;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private ArrayList<CustomerDataModel> cusList = new ArrayList<>();
     int couponredeem=0,couponissue=0;

    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    AhCustomerOperationDynamicAdapter ahCustomerOperationDynamicAdapter;
    private ArrayList<AhCustomerDynamicArrayList> ahCustomerDynamicArrayLists = new ArrayList<>();

    public void setDynamicRv() {
        rv_dynamic = findViewById(R.id.rv_dynamic);
        layoutManager = new GridLayoutManager(this, 3) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {
                lp.height = (getHeight() / getSpanCount()) - 50;
                lp.width = (getWidth() / getSpanCount()) - 50;
                return true;
            }
        };
        rv_dynamic.setHasFixedSize(true);
        rv_dynamic.setLayoutManager(layoutManager);
        ahCustomerOperationDynamicAdapter = new AhCustomerOperationDynamicAdapter(this, ahCustomerDynamicArrayLists);
        rv_dynamic.setAdapter(ahCustomerOperationDynamicAdapter);
    }



    private ArrayList<AhCustomerDynamicArrayList> filterByVisibility() {
        ArrayList<AhCustomerDynamicArrayList> Alist = new ArrayList<>();
        for (int i = 0; i < ahCustomerDynamicArrayLists.size(); i++) {
            if (ahCustomerDynamicArrayLists.get(i).isVisible()) {
                Alist.add(ahCustomerDynamicArrayLists.get(i));
            }
        }
        return Alist;
    }

    public void OnClick(String id) {
        switch (id) {
            case "1": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, InvoiceListActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("cus_id", cus_id);
                intent.putExtra("fromPage", "CusOp");
                startActivity(intent);
            }
            break;
            case "2": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, CollectionHomeHistoryActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("cus_id", cus_id);
                intent.putExtra("fromPage", "CusOp");
                startActivity(intent);
            }
            break;
            case "3": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, ArCollectionHomeHistoryActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("cus_id", cus_id);
                intent.putExtra("fromPage", "CusOp");
                startActivity(intent);
            }
            break;
            case "4": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, AdvPaymentHomeHistoryActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("cus_id", cus_id);
                intent.putExtra("fromPage", "CusOp");
                startActivity(intent);
            }
            break;

            case "5": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, MerchandisingHomeDynamicActivity.class);
                intent.putExtra("customer_id", cus_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("pageName", "AH-Merchandising");

                startActivity(intent);
            }
            break;
            case "6": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, ActivityManagementActivity.class);
                intent.putExtra("customer_id", cus_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("pageName", "AH-Merchandising");

                startActivity(intent);
            }
            break;
            case "7": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, CustomerServiceActivity.class);
                intent.putExtra("customer_id", cus_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("fromPage", "ah");
                intent.putExtra("pageName", "AH-Merchandising");
                intent.putExtra("CusVisit", "CusVisit");

                startActivity(intent);
            }
            break;
//            case "6":{
//                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
//                            "", "start", null);
//                } else {
////                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingOthersHome.class);
//                   Intent intent = new Intent(CustomerOperationDynamicActivity.this, MerchandisingOthersDynamicHome.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("fromPage", "customerOperation");
//                    startActivity(intent);
//                }
//            }
//            break;
            case "8": {
                if (transaction_id.equals("0") && !sw_on_call.isChecked()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Customer_start_not_done), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
//                    Intent intent = new Intent(CustomerOperationDynamicActivity.this, FieldServiceActivity.class);
//                    Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, FieldServiceDynamicActivity.class);
                    Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, AHFieldServiceDynamicActivity.class);
                    intent.putExtra("customer_id", cus_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", "customerOperation");
                    startActivity(intent);
                }
            }
            break;
            case "9": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, AHCustomerCouponHomeActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("customer_id", cus_id);
                startActivity(intent);
            }
            break;

            case "13": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, AHReturnEmptyBottleHeaderActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("customer_id", cus_id);
                intent.putExtra("fromPage", "CusOp");
                startActivity(intent);
            }
            break;
            case "14": {
                Intent intent = new Intent(AhCustomerOperationDynamicActivity.this, AHAssetDynamicActivity.class);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("customer_id", cus_id);
                intent.putExtra("fromPage", "CusOp");
                startActivity(intent);
            }
            break;





            default:
                break;
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InvoiceHeaderTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            ItemPricingTableAdapter.init(this);
            SuggestedSalesReqTableAdapter.init(this);
            ItemAvilabiltyTableAdapter.init(this);
            CustomerGenComplaintsTableAdapter.init(this);
            CompetitorActivitiesTableAdapter.init(this);
            CustomerCoolerUpdateTableAdapter.init(this);
            BrochureTableAdapter.init(this);
            CustomerSurveyHeaderTableAdapter.init(this);
            CompletedTaskTableAdapter.init(this);
            OutOfStockHeaderTableAdapter.init(this);
            CaptureImageMerchandisingTableAdapter.init(this);
            InventoryHeaderTableAdapter.init(this);
            CusActivityDetailTableAdapter.init(this);
            NewRequestTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            FeedbackImageTableAdapter.init(this);
            ProductFeedbackImageTableAdapter.init(this);

            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ah_customer_operation_dynamic);
            intentValues();
            cast();
            initValuesToViews();
            listeners();
            setDynamicRv();
            getAssetData();
            getReturnedEmptyBottleData();
            getCreditNoteData();
            getItemAvailabilityData();
            getFieldServiceData();
            getDisputeRequestData();
            getReturnRequestData();
            getCustomerFOCData();
            getOOSData();
           getCouponRedeemData();
            getIssuedCouponData();
            getSPecialPricedata();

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

    private void getCouponRedeemData() {
        try{
          String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    new CustomVolleyRequest.Builder()
                            .with(this)
                            .setUrl(URLNEW + AHSelCouponRedeemedHeaderPhp)
                            .setListener(this)
                            .setKeys(AHSelCouponRedeemedHeaderKeys)
                            .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),cus_id,cseID})
                            .setTag(AHSelCouponRedeemedHeaderTag)
                            .setLogfile(true)
                            .start();

                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
    //                if (progressBar.isShowing()) {
    //                    progressBar.dismiss();
    //                }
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
    protected void onResume() {
        super.onResume();
        setInitData();
        enableButton();
        getAssetData();
        getReturnedEmptyBottleData();
        getFieldServiceData();
        getCreditNoteData();
        getReturnRequestData();
        getDisputeRequestData();
        getCustomerFOCData();
        getPlanogramData();
        getOOSData();
        getCouponRedeemData();
        getIssuedCouponData();
        getSPecialPricedata();


    }
    private void getIssuedCouponData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelIssuedCouponHeader)
                        .setTag(Constants.AHSelIssuedCouponHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelIssuedCouponHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),cus_id,LoginSharedPref.getRouteId(),cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                ahCustomerDynamicArrayLists.get(10).setVisible(false);
                ahCustomerDynamicArrayLists.get(10).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getAssetData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelAssetActionHistoryCountPHP)
                        .setTag(Constants.SelAssetActionHistoryCountTag)
                        .setListener(this)
                        .setKeys(Constants.SelAssetActionHistoryCountKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),cus_id,cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                ahCustomerDynamicArrayLists.get(13).setVisible(false);
                ahCustomerDynamicArrayLists.get(13).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setInitData() {
        ahCustomerDynamicArrayLists.clear();
        cusList = CustomerTransactionMasterTableAdapter.getSingleCustomerType();
        String[] name = new String[cusList.size()];
        for (int i = 0; i < cusList.size(); i++) {
            if(languageManager.getLang().equals("en")) {

                name[i] = cusList.get(i).getTrn_Name();
            }
            else
            {
                name[i] = cusList.get(i).getTrn_arName();

            }
        }
        //  String[] name = {"Sales job", "Order Request", "AR Collection", "Advance Payment", "Merchandising", "Field Service"};
        String[] id = {"1", "2", "3", "4", "5", "6","7","8","9","10","11","12","13","14"};
        int[] img = {R.drawable.salesjob2, R.drawable.orderreq2, R.drawable.ar2, R.drawable.advance2, R.drawable.merch2, R.drawable.am_mer, R.drawable.cs_mer,R.drawable.others2,R.drawable.coupon,R.drawable.bottles,R.drawable.bottles,R.drawable.bottles,R.drawable.bottles, R.drawable.asset};

        for (int i = 0; i < id.length; i++) {
            AhCustomerDynamicArrayList list = new AhCustomerDynamicArrayList();
            list.setDone(false);
            list.setEnable(false);
            list.setVisible(false);
            list.setFnName(name[i]);
            list.setId(id[i]);
            list.setImg(img[i]);
            ahCustomerDynamicArrayLists.add(list);
        }

        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(cus_id);
        if (cusData.getCustCategoryType().equals("NC")) {
            ahCustomerDynamicArrayLists.get(1).setVisible(false);
            ahCustomerDynamicArrayLists.get(1).setEnable(false);

        }
        else {
            if (cusData.getIsSalesOrder().equals("Y")) {
                ahCustomerDynamicArrayLists.get(1).setVisible(true);
                ahCustomerDynamicArrayLists.get(1).setEnable(true);

//                        cvOrderRequest.setEnabled(true);
//                        cvOrderRequest.setAlpha(1.0f);
            } else {
                ahCustomerDynamicArrayLists.get(1).setVisible(false);
                ahCustomerDynamicArrayLists.get(1).setEnable(false);

//                        cvOrderRequest.setEnabled(false);
//                        cvOrderRequest.setAlpha(0.5f);
            }
        }

        ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
        // initValuesToViews();
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.action_history));
        tvCusCode.setText(customer_code);
        if (languageManager.getLang().equals("en")){
            tvCsName.setText(customer_name);}
        else{
            tvCsName.setText(cus_Arabic);}

        DateTimeModel dateTimeModel = new DateTimeModel();
        dateTimeModel.setValue(cus_start_datetime);
        dateTimeModel.setFromFormat("yyyyMMdd HH:mm:ss");
        dateTimeModel.setToFormat("HH:mm");
        DateTimeModel dateTimeModel2 = new DateTimeModel();
        tvStartTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel));

        try {
            dateTimeModel2.setValue(cus_end_datetime);
            dateTimeModel2.setFromFormat("yyyyMMdd HH:mm:ss");
            dateTimeModel2.setToFormat("HH:mm");

            tvExitTime.setText(DateTimeUtils.parseTwoDateFormats(dateTimeModel2));

            if(cus_end_datetime.equals(""))
            {
                tvExit.setVisibility(View.GONE);
                cvExit.setVisibility(View.GONE);
                tvExitTime.setVisibility(View.GONE);
            }
        }
        catch (Exception ex)
        {
            tvExit.setVisibility(View.GONE);
            cvExit.setVisibility(View.GONE);
            tvExitTime.setVisibility(View.GONE);
        }



    }
    private void getOOSData() {
        try{
            String cseID;

            cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GETAHOOSHEADERPHP)
                        .setListener(this)
                        .setKeys(GETAHOOSHEADERKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_id,cseID})
                        .setTag(GETAHOOSHEADERTag)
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getReturnedEmptyBottleData() {
        try{
            String cseID;

            cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponReturnEmptyBottleHeaderPhp)
                        .setTag(Constants.AHSelCouponReturnEmptyBottleHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponReturnEmptyBottleHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_id,LoginSharedPref.getRotCompanyCode(),LoginSharedPref.getRouteId(),cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            ahCustomerDynamicArrayLists.get(8).setVisible(false);
    //            ahCustomerDynamicArrayLists.get(8).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getCustomerFOCData() {
        try{
            String cseID;

                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHCustomerFOCListPHP)
                        .setTag(AHCustomerFOCListTag)
                        .setListener(this)
                        .setKeys(Constants.AHCustomerFOCListKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),StartEndDayProcessSharedPref.getUdpId(),cus_id,cseID})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getDisputeRequestData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetDisputeRequestHeaderPHP)
                        .setTag(GetDisputeRequestHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetDisputeRequestHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_id,cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            ahCustomerDynamicArrayLists.get(6).setVisible(false);
    //            ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getCreditNoteData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelCreditNoteHeaderPHP)
                        .setTag(Constants.SelCreditNoteHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.SelCreditNoteHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_id,cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
    //            ahCustomerDynamicArrayLists.get(6).setVisible(false);
    //            ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getItemAvailabilityData() {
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void enableButton() {
        ArrayList<SalesHeaderDataModel> saleJobList = new ArrayList<>();
        saleJobList.addAll(InvoiceHeaderTableAdapter.getInvoiceData("'SL','GR','BR','FC'",transaction_id));
        if(saleJobList.size() == 0){
//            cvSalesJob.setEnabled(false);
//            cvSalesJob.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(0).setVisible(false);
            ahCustomerDynamicArrayLists.get(0).setEnable(false);

        }else {
//            cvSalesJob.setEnabled(true);
//            cvSalesJob.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(0).setVisible(true);
            ahCustomerDynamicArrayLists.get(0).setEnable(true);

        }

        ArrayList<CollectionHeaderDataModel> orderReqList = new ArrayList<>();
        // orderReqList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderData(transaction_id));
        orderReqList.addAll(NewCollectionHeaderTableAdapter.getAllCollectionHeaderDataNew(transaction_id));
        if(orderReqList.size() == 0){
//            cvOrderRequest.setEnabled(false);
//            cvOrderRequest.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(1).setVisible(false);
            ahCustomerDynamicArrayLists.get(1).setEnable(false);

        }else {
//            cvOrderRequest.setEnabled(true);
//            cvOrderRequest.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(1).setVisible(true);
            ahCustomerDynamicArrayLists.get(1).setEnable(true);

        }

        ArrayList<ARCollectionHeaderDataModel> ArList = new ArrayList<>();
        ArList.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderData(transaction_id));
        if(ArList.size() == 0){
//            cvArCollection.setEnabled(false);
//            cvArCollection.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(2).setVisible(false);
            ahCustomerDynamicArrayLists.get(2).setEnable(false);

        }else {
//            cvArCollection.setEnabled(true);
//            cvArCollection.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(2).setVisible(true);
            ahCustomerDynamicArrayLists.get(2).setEnable(true);

        }

        ArrayList<AdvPaymentHeaderDataModel> advanceList = new ArrayList<>();
        advanceList.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvPaymentHeaderData(transaction_id));
        if(advanceList.size() == 0){
//            cvAdavancePayment.setEnabled(false);
//            cvAdavancePayment.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(3).setVisible(false);
            ahCustomerDynamicArrayLists.get(3).setEnable(false);

        }else {
//            cvAdavancePayment.setEnabled(true);
//            cvAdavancePayment.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(3).setVisible(true);
            ahCustomerDynamicArrayLists.get(3).setEnable(true);

        }


        if(ItemPricingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                ItemAvilabiltyTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                OutOfStockHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                InventoryHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)

        )
        {
//            cvMerchandising.setEnabled(true);
//            cvMerchandising.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(4).setVisible(true);
            ahCustomerDynamicArrayLists.get(4).setEnable(true);

        }else{
//            cvMerchandising.setEnabled(false);
//            cvMerchandising.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(4).setVisible(false);
            ahCustomerDynamicArrayLists.get(4).setEnable(false);

        }
        if(     CompetitorActivitiesTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                // CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
                CaptureImageMerchandisingTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id,"before") ||
                CusActivityDetailTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)
//                ||
//                TransactionIDTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)
)

        {
//            cvMerchandising.setEnabled(true);
//            cvMerchandising.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(5).setVisible(true);
            ahCustomerDynamicArrayLists.get(5).setEnable(true);

        }else{
//            cvMerchandising.setEnabled(false);
//            cvMerchandising.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(5).setVisible(false);
            ahCustomerDynamicArrayLists.get(5).setEnable(false);

        }
        float gfbcount =  FeedbackImageTableAdapter.getInvoiceCount(transaction_id);
        float pfbc =  ProductFeedbackImageTableAdapter.getInvoiceCount(transaction_id);
        if(NewRequestTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||

                CustomerGenComplaintsTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id)|| gfbcount > 0 || pfbc>0

            // CustomerCoolerUpdateTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) |
        )
        {
//            cvMerchandising.setEnabled(true);
//            cvMerchandising.setAlpha(1f);
            ahCustomerDynamicArrayLists.get(6).setVisible(true);
            ahCustomerDynamicArrayLists.get(6).setEnable(true);

        }else{
//            cvMerchandising.setEnabled(false);
//            cvMerchandising.setAlpha(0.5f);
            ahCustomerDynamicArrayLists.get(6).setVisible(false);
            ahCustomerDynamicArrayLists.get(6).setEnable(false);

        }





//        ArrayList<BrochureDataModel> brochure_list = BrochureTableAdapter.getAllBrochure(cus_id);
//        if(CustomerSurveyHeaderTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) || CompletedTaskTableAdapter.CheckIsDataAlreadyInDBorNot(transaction_id) ||
//               brochure_list.size() != 0){

        ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

    }

    private void intentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            cus_start_datetime = getIntent().getStringExtra("cus_start_datetime");
            cus_end_datetime = getIntent().getStringExtra("cus_end_datetime");
            customer_name = getIntent().getStringExtra("customer_name");
            customer_code = getIntent().getStringExtra("customer_code");
            cus_Arabic = getIntent().getStringExtra("cus_Arabic");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        custView = findViewById(R.id.customer_operation_container);
        tvCusCode = custView.findViewById(R.id.tv_customer_id);
        tvCsName = custView.findViewById(R.id.tv_customer_name);
        albView = findViewById(R.id.abl_customer_selection);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        iv_back = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rl_title = albView.findViewById(R.id.rl_title);
        tvCsName = findViewById(R.id.tv_customer_name);
        tvStartTime = findViewById(R.id.tv_start_time);
        tvExitTime = findViewById(R.id.tv_exit_time);
        cvExit = findViewById(R.id.iv_exit);
        tvExit = findViewById(R.id.tv_exit);


        cvOrderRequest = findViewById(R.id.cv_order_request_action_history);
        cvSalesJob = findViewById(R.id.cv_sales_job_action_history);
        cvArCollection = findViewById(R.id.cv_ar_collection_action_history);
        cvMerchandising = findViewById(R.id.cv_merchandising_action_history);
        cvMerchandisingOthers = findViewById(R.id.cv_merchandising_others_action_history);
        cvAdavancePayment = findViewById(R.id.cv_advance_payment_action_history);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }
    private void getFieldServiceData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GettFieldServiceCountAHPHP)
                        .setTag(Constants.GettFieldServiceCountAHTag)
                        .setListener(this)
                        .setKeys(Constants.GettFieldServiceCountAHKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_id,cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            } else {
                ahCustomerDynamicArrayLists.get(7).setVisible(false);
                ahCustomerDynamicArrayLists.get(7).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getReturnRequestData() {
        try{

    //        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
    //        Log.d("cseID",cseID);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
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
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),cus_id,cseID})
                        .setLogfile(true)
                        .start();

            }
            else {
    //            ahCustomerDynamicArrayLists.get(6).setVisible(false);
    //            ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getSPecialPricedata() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + ConstantsNew.AHSelSpecialPriceRequestPHP)
                    .setKeys(AHSelSpecialPriceRequestKeys)
                    .setValues(new String[]{cus_id,LoginSharedPref.getRouteId(),cseID})
                    .setTag(AHSelSpecialPriceRequestTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert),  getResources().getString(R.string.alert),  getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }
    }

    private void getPlanogramData() {
        try{
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetPlanogramHeaderPHP)
                        .setTag(GetPlanogramHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.GetPlanogramHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),cus_id,cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }else {
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.GettFieldServiceCountAHTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
                ahCustomerDynamicArrayLists.get(7).setVisible(false);
                ahCustomerDynamicArrayLists.get(7).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GettFieldServiceCountAHJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
//                    if (!res[0][0].equals("0")) {
//                        ahCustomerDynamicArrayLists.get(7).setVisible(true);
//                        ahCustomerDynamicArrayLists.get(7).setEnable(true);
//                    } else if (!res[0][1].equals("0")) {
//                        ahCustomerDynamicArrayLists.get(7).setVisible(true);
//                        ahCustomerDynamicArrayLists.get(7).setEnable(true);
//                    }
                    if (!res[0][2].equals("0")) {
                        ahCustomerDynamicArrayLists.get(7).setVisible(true);
                        ahCustomerDynamicArrayLists.get(7).setEnable(true);
                    }
                    else if (!res[0][3].equals("0")) {
                        ahCustomerDynamicArrayLists.get(7).setVisible(true);
                        ahCustomerDynamicArrayLists.get(7).setEnable(true);
                    }
//                    else if (!res[0][4].equals("0")) {
//                        ahCustomerDynamicArrayLists.get(7).setVisible(true);
//                        ahCustomerDynamicArrayLists.get(7).setEnable(true);
//                    }

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        } else if (String.valueOf(tag).equals(Constants.GetReturnRequestTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
//                ahCustomerDynamicArrayLists.get(6).setVisible(false);
//                ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0)
                {
                    ahCustomerDynamicArrayLists.get(6).setVisible(true);
                    ahCustomerDynamicArrayLists.get(6).setEnable(true);


                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }
        if (String.valueOf(tag).equals(Constants.SelCreditNoteHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
//                ahCustomerDynamicArrayLists.get(6).setVisible(false);
//                ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelCreditNoteHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    ahCustomerDynamicArrayLists.get(6).setVisible(true);
                    ahCustomerDynamicArrayLists.get(6).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.GetDisputeRequestHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
//                ahCustomerDynamicArrayLists.get(6).setVisible(false);
//                ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetDisputeRequestHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    ahCustomerDynamicArrayLists.get(6).setVisible(true);
                    ahCustomerDynamicArrayLists.get(6).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.AHCustomerFOCListTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHCustomerFOCListJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    ahCustomerDynamicArrayLists.get(6).setVisible(true);
                    ahCustomerDynamicArrayLists.get(6).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.GetPlanogramHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
//                ahCustomerDynamicArrayLists.get(6).setVisible(false);
//                ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetPlanogramHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    ahCustomerDynamicArrayLists.get(5).setVisible(true);
                    ahCustomerDynamicArrayLists.get(5).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.GETAHOOSHEADERTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GETAHOOSHEADERJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    ahCustomerDynamicArrayLists.get(4).setVisible(true);
                    ahCustomerDynamicArrayLists.get(4).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.AHSelCouponReturnEmptyBottleHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
//                ahCustomerDynamicArrayLists.get(6).setVisible(false);
//                ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponReturnEmptyBottleHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {

                    ahCustomerDynamicArrayLists.get(12).setVisible(true);
                    ahCustomerDynamicArrayLists.get(12).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.AHSelCouponRedeemedHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                couponredeem=1;
//                ahCustomerDynamicArrayLists.get(8).setVisible(false);
//                ahCustomerDynamicArrayLists.get(8).setEnable(false);
//                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
//                if (res.length > 0) {
//
//                    ahCustomerDynamicArrayLists.get(8).setVisible(true);
//                    ahCustomerDynamicArrayLists.get(8).setEnable(true);
//
//                }
//                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
                checkCouponTileVisibility();

            }
        }
        if (String.valueOf(tag).equals(Constants.AHSelIssuedCouponHeaderTag)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                couponissue=1;
//                ahCustomerDynamicArrayLists.get(8).setVisible(false);
//                ahCustomerDynamicArrayLists.get(8).setEnable(false);
//                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelIssuedCouponHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                checkCouponTileVisibility();
//                if (res.length > 0) {
//
//                    ahCustomerDynamicArrayLists.get(8).setVisible(true);
//                    ahCustomerDynamicArrayLists.get(8).setEnable(true);
//
//                }
//                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }
        if (String.valueOf(tag).equals(Constants.AHSelItemAvailabilityHeaderPhp)) {

            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                ahCustomerDynamicArrayLists.get(4).setVisible(false);
                ahCustomerDynamicArrayLists.get(4).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelItemAvailabilityHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (res.length > 0) {

                    ahCustomerDynamicArrayLists.get(4).setVisible(true);
                    ahCustomerDynamicArrayLists.get(4).setEnable(true);

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
        if (String.valueOf(tag).equals(Constants.SelAssetActionHistoryCountTag)) {  // Enable asset tile

            if (response.contains(Constants.JSON_NO_DATA)) {
                ahCustomerDynamicArrayLists.get(13).setVisible(false);
                ahCustomerDynamicArrayLists.get(13).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelAssetActionHistoryCountJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (!res[0][0].equals("0")) {
                        ahCustomerDynamicArrayLists.get(13).setVisible(true);
                        ahCustomerDynamicArrayLists.get(13).setEnable(true);
                    } else if (!res[0][1].equals("0")) {
                        ahCustomerDynamicArrayLists.get(13).setVisible(true);
                        ahCustomerDynamicArrayLists.get(13).setEnable(true);
                    } else if (!res[0][2].equals("0")) {
                        ahCustomerDynamicArrayLists.get(13).setVisible(true);
                        ahCustomerDynamicArrayLists.get(13).setEnable(true);
                    } else if (!res[0][3].equals("0")) {
                        ahCustomerDynamicArrayLists.get(13).setVisible(true);
                        ahCustomerDynamicArrayLists.get(13).setEnable(true);
                    } else if (!res[0][4].equals("0")) {
                        ahCustomerDynamicArrayLists.get(13).setVisible(true);
                        ahCustomerDynamicArrayLists.get(13).setEnable(true);
                    }

                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            }
        }
         if (String.valueOf(tag).equals(ConstantsNew.AHSelSpecialPriceRequestTag)) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            if (response.contains(Constants.JSON_NO_DATA)) {
//                ahCustomerDynamicArrayLists.get(6).setVisible(false);
//                ahCustomerDynamicArrayLists.get(6).setEnable(false);
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.AHSelSpecialPriceRequestJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0)
                {
                    ahCustomerDynamicArrayLists.get(6).setVisible(true);
                    ahCustomerDynamicArrayLists.get(6).setEnable(true);


                }
                ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

            }
        }

    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.GettFieldServiceCountAHTag)) {
            ahCustomerDynamicArrayLists.get(7).setVisible(false);
            ahCustomerDynamicArrayLists.get(7).setEnable(false);
            ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

        }
        if (String.valueOf(tag).equals(Constants.AHSelCouponReturnEmptyBottleHeaderTag)) {
            ahCustomerDynamicArrayLists.get(12).setVisible(false);
            ahCustomerDynamicArrayLists.get(12).setEnable(false);
            ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

        }
//        else if (String.valueOf(tag).equals(Constants.AHSelIssuedCouponHeaderTag)) {
//            ahCustomerDynamicArrayLists.get(8).setVisible(false);
//            ahCustomerDynamicArrayLists.get(8).setEnable(false);
//            ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
//
//        }
        else if (String.valueOf(tag).equals(Constants.AHSelItemAvailabilityHeaderTag)) {
            ahCustomerDynamicArrayLists.get(4).setVisible(false);
            ahCustomerDynamicArrayLists.get(4).setEnable(false);
            ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
        }
        else if (String.valueOf(tag).equals(Constants.SelAssetActionHistoryCountTag)) {
            ahCustomerDynamicArrayLists.get(13).setVisible(false);
            ahCustomerDynamicArrayLists.get(13).setEnable(false);
            ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());
        }
    }
    private void checkCouponTileVisibility() {
        if (couponissue == 1 && couponredeem == 1) {
            ahCustomerDynamicArrayLists.get(8).setVisible(false);
            ahCustomerDynamicArrayLists.get(8).setEnable(false);

        }
        else {
            ahCustomerDynamicArrayLists.get(8).setVisible(true);
            ahCustomerDynamicArrayLists.get(8).setEnable(true);
        }
        ahCustomerOperationDynamicAdapter.updateList(filterByVisibility());

    }
}