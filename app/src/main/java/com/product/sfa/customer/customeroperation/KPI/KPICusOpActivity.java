package com.product.sfa.customer.customeroperation.KPI;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.aplastthirty.AdvanceLastThirtyActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.IWLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iworderlastthirty.OrderIWLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.advanceheader.AdvancePaymentLVHeaderActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.arlastthirty.ArLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.orderheaderlastthirty.OrderRequestLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.salesheaderlasttthirty.SalesInvoiceLastThirtyActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ARLastVisitHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwiseOrder.OrderIWLastVistHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVistHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv.OrderRequestLVHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv.SalesInvoiceLVActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.LastThirtyDaysPHP;
import static com.product.sfa.utils.volley.Constants.LastThirtyDaysTag;
import static com.product.sfa.utils.volley.Constants.LastVisitTag;
import static com.product.sfa.utils.volley.Constants.MonthTillDatePHP;
import static com.product.sfa.utils.volley.Constants.MonthTillDateTag;

public class KPICusOpActivity extends AppCompact implements CustInsightDynamicListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    ProgressBar progressBar;
    Animation fadeInAnimation;
    RecyclerView.LayoutManager layoutManager;
    String customer_id;
    ImageView iv_back;
    CardView cvDateTime,cvSales,cvSalesMtDate,cvSalesLastThirtyDays,cvOrderRequest,cvOrderRequestMtDate,cvOrderRequesThirtyDays;
    CardView cvAr,cvArMtDate,cvArLastThirtyDays,cvAdvance,cvAdvanceMtDate,cvAdvanceThirtyDays;
    TextView tvNoData,tvSalesLV,tvOrderLV,tvAdvanceLV,tvArLV,tvSalesMtDate,tvOrderMtDate,tvAdvanceMtDate,tvArMtDate,tvSalesLastThirty,
            tvOrderLastThirty,tvAdvanceLastThirty,tvArLastThirty,tvDate,tvTime,tv_title,tvLastVisit,tvMnthTill,tvLastDays;
    RelativeLayout rl_title,rlBack;
    RecyclerView rvLastVisit,rvMonthTillDate,rvLastMonth;
    DynamicKPICusOpAdapter dynamicLastVisitAdapter;
    DynamicKPICusOpAdapter dynamicMonthTillDateAdapter;
    DynamicKPICusOpAdapter dynamicLastMonthAdapter;
    private ArrayList<DynamicArrayListCusInsight> dynamicLastVisitArraylists = new ArrayList<>();
    private ArrayList<DynamicArrayListCusInsight> dynamicMonthTillDateAdapterArrayLists = new ArrayList<>();
    private ArrayList<DynamicArrayListCusInsight> dynamicLastMonthAdapterArrayLists = new ArrayList<>();
    private LogFile logFile;
    View albView;
    CustomerDataModel cusData;
    LanguageManager languageManager;


    public void setDynamicLastVisitRv() {
//        Log.d("count",CusInsight);
//        Log.d("count","CusInsight");
        rvLastVisit = findViewById(R.id.rv_last_visit_details);
        layoutManager = new GridLayoutManager(this, 2) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {

                return true;
            }
        };
        rvLastVisit.setHasFixedSize(true);
        rvLastVisit.setLayoutManager(layoutManager);

//        if (dynamicLastVisitArraylists != null && !dynamicLastVisitArraylists.isEmpty()) {
//            rvMonthTillDate.setVisibility(View.VISIBLE);
            dynamicLastVisitAdapter = new DynamicKPICusOpAdapter(this, dynamicLastVisitArraylists);
            rvLastVisit.setAdapter(dynamicLastVisitAdapter);
//        } else {
//            rvLastVisit.setVisibility(View.INVISIBLE);
//            tvLastVisit.setVisibility(View.INVISIBLE);
//            cvDateTime.setVisibility(View.INVISIBLE);
//        }


    }



    private ArrayList<DynamicArrayListCusInsight> filterByLastVisit() {
        ArrayList<DynamicArrayListCusInsight> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicLastVisitArraylists.size(); i++) {
            if (dynamicLastVisitArraylists.get(i).isVisible) {
                Alist.add(dynamicLastVisitArraylists.get(i));
            }
        }
        return Alist;
    }
    public void setDynamicMonthTillDateRv() {
        rvMonthTillDate = findViewById(R.id.rv_mnth_till_date);
        layoutManager = new GridLayoutManager(this, 2) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {

                return true;
            }
        };
        rvMonthTillDate.setHasFixedSize(true);
        rvMonthTillDate.setLayoutManager(layoutManager);
//        if (dynamicMonthTillDateAdapterArrayLists != null && !dynamicMonthTillDateAdapterArrayLists.isEmpty()) {
//            rvMonthTillDate.setVisibility(View.VISIBLE);
            dynamicMonthTillDateAdapter = new DynamicKPICusOpAdapter(this, dynamicMonthTillDateAdapterArrayLists);
            rvMonthTillDate.setAdapter(dynamicMonthTillDateAdapter);
//        } else {
//            rvMonthTillDate.setVisibility(View.INVISIBLE);
//            tvMnthTill.setVisibility(View.INVISIBLE);
//        }

    }



    private ArrayList<DynamicArrayListCusInsight> filterByMonthTillDate() {
        ArrayList<DynamicArrayListCusInsight> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicMonthTillDateAdapterArrayLists.size(); i++) {
            if (dynamicMonthTillDateAdapterArrayLists.get(i).isVisible) {
                Alist.add(dynamicMonthTillDateAdapterArrayLists.get(i));
            }
        }
        return Alist;
    }
    public void setDynamicLastDaysRv() {
        rvLastMonth = findViewById(R.id.rv_last_thirty_days);
        layoutManager = new GridLayoutManager(this, 2) {
            @Override
            public boolean checkLayoutParams(RecyclerView.LayoutParams lp) {

                return true;
            }
        };
        rvLastMonth.setHasFixedSize(true);
        rvLastMonth.setLayoutManager(layoutManager);
//        if (dynamicLastMonthAdapterArrayLists != null && !dynamicLastMonthAdapterArrayLists.isEmpty()) {
//            rvLastMonth.setVisibility(View.VISIBLE);
            dynamicLastMonthAdapter = new DynamicKPICusOpAdapter(this, dynamicLastMonthAdapterArrayLists                                     );
            rvLastMonth.setAdapter(dynamicLastMonthAdapter);
//        } else {
//            rvLastMonth.setVisibility(View.INVISIBLE);
//            tvLastDays.setVisibility(View.INVISIBLE);
//        }

    }



    private ArrayList<DynamicArrayListCusInsight> filterByLastDate() {
        ArrayList<DynamicArrayListCusInsight> Alist = new ArrayList<>();
        for (int i = 0; i < dynamicLastMonthAdapterArrayLists.size(); i++) {
            if (dynamicLastMonthAdapterArrayLists.get(i).isVisible) {
                Alist.add(dynamicLastMonthAdapterArrayLists.get(i));
            }
        }
        return Alist;
    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            CustomerTransactionMasterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
//        setContentView(R.layout.activity_k_p_i);
            setContentView(R.layout.activity_customer_insight);
            getIntentValues();
            cast();
            initValuesToViews();
            Listeners();
            getLastVisitData();
            getMonthTillDate();
            getLastThirtyDays();
            setDynamicLastVisitRv();
            setDynamicMonthTillDateRv();
            setDynamicLastDaysRv();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onResume() {
        try {
            super.onResume();

            getLastVisitData();
            getMonthTillDate();
            getLastThirtyDays();
            setInitforLastVisitData();
            setInitforMonthTillData();
            setInitforLastDaysData();
            enableButton();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void setInitforLastVisitData() {
        try {
            dynamicLastVisitArraylists.clear();
            String[] name = {getResources().getString(R.string.Sales_Invoices)
                    , getResources().getString(R.string.Order_Request), getResources().getString(R.string.Advance_Payment), getResources().getString(R.string.AR_collection), getResources().getString(R.string.Item_Wise), getResources().getString(R.string.Item_Wise_order)};
            String[] id = {"1", "2", "3", "4", "13", "16"};
            String[] count = {"0", "0", "0", "0", "0", "0"};
            int[] img = {R.drawable.summary, R.drawable.orderreq, R.drawable.advance, R.drawable.ar, R.drawable.itemwise, R.drawable.itemwise};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayListCusInsight list = new DynamicArrayListCusInsight();
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setCount(count[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicLastVisitArraylists.add(list);
            }
            if (dynamicLastVisitAdapter == null) {
                dynamicLastVisitAdapter = new DynamicKPICusOpAdapter(this, dynamicLastVisitArraylists);
                rvLastVisit.setAdapter(dynamicLastVisitAdapter);
                tvLastVisit.setVisibility(View.INVISIBLE);
                cvDateTime.setVisibility(View.INVISIBLE);
            }
            dynamicLastVisitAdapter.updateList(filterByLastVisit());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
//        enableButton();
    }

    private void setInitforMonthTillData() {
        try {
            dynamicMonthTillDateAdapterArrayLists.clear();
            String[] name = {getResources().getString(R.string.Sales_Invoices)
                    , getResources().getString(R.string.Order_Request), getResources().getString(R.string.Advance_Payment), getResources().getString(R.string.AR_collection), getResources().getString(R.string.Item_Wise), getResources().getString(R.string.Item_Wise_order)};
            String[] id = {"5", "6", "7", "8", "14", "17"};
            String[] count = {"0", "0", "0", "0", "0", "0"};
            int[] img = {R.drawable.summary, R.drawable.orderreq, R.drawable.advance, R.drawable.ar, R.drawable.itemwise, R.drawable.itemwise};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayListCusInsight list = new DynamicArrayListCusInsight();
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setCount(count[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicMonthTillDateAdapterArrayLists.add(list);
            }

            if (dynamicMonthTillDateAdapter == null) {
                dynamicMonthTillDateAdapter = new DynamicKPICusOpAdapter(this, dynamicMonthTillDateAdapterArrayLists);
                rvMonthTillDate.setAdapter(dynamicMonthTillDateAdapter);
                tvMnthTill.setVisibility(View.INVISIBLE);
            }

            dynamicMonthTillDateAdapter.updateList(filterByMonthTillDate());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void setInitforLastDaysData() {
        try {
            dynamicLastMonthAdapterArrayLists.clear();
            String[] name = {getResources().getString(R.string.Sales_Invoices)
                    , getResources().getString(R.string.Order_Request), getResources().getString(R.string.Advance_Payment), getResources().getString(R.string.AR_collection), getResources().getString(R.string.Item_Wise), getResources().getString(R.string.Item_Wise_order)};
            String[] id = {"9", "10", "11", "12", "15", "18"};
            String[] count = {"0", "0", "0", "0", "0", "0"};
            int[] img = {R.drawable.summary, R.drawable.orderreq, R.drawable.advance, R.drawable.ar, R.drawable.itemwise, R.drawable.itemwise};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayListCusInsight list = new DynamicArrayListCusInsight();
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setCount(count[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicLastMonthAdapterArrayLists.add(list);
            }
            if (dynamicLastMonthAdapter == null) {
                dynamicLastMonthAdapter = new DynamicKPICusOpAdapter(this, dynamicLastMonthAdapterArrayLists);
                rvLastMonth.setAdapter(dynamicLastMonthAdapter);
                tvLastDays.setVisibility(View.INVISIBLE);
            }
            dynamicLastMonthAdapter.updateList(filterByLastDate());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {
                    Intent intent = new Intent(KPICusOpActivity.this, SalesInvoiceLVActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "salesLastVisit");
                    startActivity(intent);
                }
                break;
                case "2": {
                    Intent intent = new Intent(KPICusOpActivity.this, OrderRequestLVHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("isPage", "orderLastVisit");
                    startActivity(intent);
                }
                break;
                case "3": {
                    Intent intent = new Intent(KPICusOpActivity.this, AdvancePaymentLVHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "arLastVisit");
                    startActivity(intent);
                }
                break;
                case "4": {
                    Intent intent = new Intent(KPICusOpActivity.this, ARLastVisitHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "apLastVisit");
                    startActivity(intent);
                }
                break;
                case "5": {
                    Intent intent = new Intent(KPICusOpActivity.this, SalesInvoiceLastThirtyActivity.class);
                    intent.putExtra("page", "salesMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "6": {
                    Intent intent = new Intent(KPICusOpActivity.this, OrderRequestLastThirtyHeaderActivity.class);
                    intent.putExtra("isPage", "orderMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "7": {
                    Intent intent = new Intent(KPICusOpActivity.this, AdvanceLastThirtyActivity.class);
                    intent.putExtra("page", "arMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                }
                break;
                case "8": {
                    Intent intent = new Intent(KPICusOpActivity.this, ArLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "apMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "9": {
                    Intent intent = new Intent(KPICusOpActivity.this, SalesInvoiceLastThirtyActivity.class);
                    intent.putExtra("page", "salesLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "10": {
                    Intent intent = new Intent(KPICusOpActivity.this, OrderRequestLastThirtyHeaderActivity.class);
                    intent.putExtra("isPage", "orderLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "11": {
                    Intent intent = new Intent(KPICusOpActivity.this, AdvanceLastThirtyActivity.class);
                    intent.putExtra("page", "arLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "12": {
                    Intent intent = new Intent(KPICusOpActivity.this, ArLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "apLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "13": {
                    Intent intent = new Intent(KPICusOpActivity.this, IWLastVistHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "IWLastVisit");
                    startActivity(intent);
                }
                break;
                case "14": {
                    Intent intent = new Intent(KPICusOpActivity.this, IWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "15": {
                    Intent intent = new Intent(KPICusOpActivity.this, IWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "16": {
                    Intent intent = new Intent(KPICusOpActivity.this, OrderIWLastVistHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "IWLastVisit");
                    startActivity(intent);
                }
                break;
                case "17": {
                    Intent intent = new Intent(KPICusOpActivity.this, OrderIWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "18": {
                    Intent intent = new Intent(KPICusOpActivity.this, OrderIWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                default:
                    break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void enableButton(){
        try {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CusInsight = (cusData.getRcs_InsightCustomerSettings());
            if (CusInsight.contains("SL")) {
                dynamicLastVisitArraylists.get(0).setVisible(true);
                dynamicLastVisitArraylists.get(0).setEnable(true);
                dynamicMonthTillDateAdapterArrayLists.get(0).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(0).setEnable(true);
                dynamicLastMonthAdapterArrayLists.get(0).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(0).setEnable(true);
            } else {
                dynamicLastVisitArraylists.get(0).setVisible(false);
                dynamicLastVisitArraylists.get(0).setEnable(false);
                dynamicMonthTillDateAdapterArrayLists.get(0).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(0).setEnable(false);
                dynamicLastMonthAdapterArrayLists.get(0).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(0).setEnable(false);
            }
            if (CusInsight.contains("OR")) {
                dynamicLastVisitArraylists.get(1).setVisible(true);
                dynamicLastVisitArraylists.get(1).setEnable(true);
                dynamicMonthTillDateAdapterArrayLists.get(1).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(1).setEnable(true);
                dynamicLastMonthAdapterArrayLists.get(1).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(1).setEnable(true);
            } else {
                dynamicLastVisitArraylists.get(1).setVisible(false);
                dynamicLastVisitArraylists.get(1).setEnable(false);
                dynamicMonthTillDateAdapterArrayLists.get(1).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(1).setEnable(false);
                dynamicLastMonthAdapterArrayLists.get(1).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(1).setEnable(false);
            }
            if (CusInsight.contains("AP")) {
                dynamicLastVisitArraylists.get(2).setVisible(true);
                dynamicLastVisitArraylists.get(2).setEnable(true);
                dynamicMonthTillDateAdapterArrayLists.get(2).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(2).setEnable(true);
                dynamicLastMonthAdapterArrayLists.get(2).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(2).setEnable(true);
            } else {
                dynamicLastVisitArraylists.get(2).setVisible(false);
                dynamicLastVisitArraylists.get(2).setEnable(false);
                dynamicMonthTillDateAdapterArrayLists.get(2).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(2).setEnable(false);
                dynamicLastMonthAdapterArrayLists.get(2).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(2).setEnable(false);
            }
            if (CusInsight.contains("AR")) {
                dynamicLastVisitArraylists.get(3).setVisible(true);
                dynamicLastVisitArraylists.get(3).setEnable(true);
                dynamicMonthTillDateAdapterArrayLists.get(3).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(3).setEnable(true);
                dynamicLastMonthAdapterArrayLists.get(3).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(3).setEnable(true);
            } else {
                dynamicLastVisitArraylists.get(3).setVisible(false);
                dynamicLastVisitArraylists.get(3).setEnable(false);
                dynamicMonthTillDateAdapterArrayLists.get(3).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(3).setEnable(false);
                dynamicLastMonthAdapterArrayLists.get(3).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(3).setEnable(false);
            }
            if (CusInsight.contains("IW")) {
                dynamicLastVisitArraylists.get(4).setVisible(true);
                dynamicLastVisitArraylists.get(4).setEnable(true);
                dynamicMonthTillDateAdapterArrayLists.get(4).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(4).setEnable(true);
                dynamicLastMonthAdapterArrayLists.get(4).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(4).setEnable(true);
            } else {
                dynamicLastVisitArraylists.get(4).setVisible(false);
                dynamicLastVisitArraylists.get(4).setEnable(false);
                dynamicMonthTillDateAdapterArrayLists.get(4).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(4).setEnable(false);
                dynamicLastMonthAdapterArrayLists.get(4).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(4).setEnable(false);
            }
            if (CusInsight.contains("IWO")) {
                dynamicLastVisitArraylists.get(5).setVisible(true);
                dynamicLastVisitArraylists.get(5).setEnable(true);
                dynamicMonthTillDateAdapterArrayLists.get(5).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(5).setEnable(true);
                dynamicLastMonthAdapterArrayLists.get(5).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(5).setEnable(true);
            } else {
                dynamicLastVisitArraylists.get(5).setVisible(false);
                dynamicLastVisitArraylists.get(5).setEnable(false);
                dynamicMonthTillDateAdapterArrayLists.get(5).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(5).setEnable(false);
                dynamicLastMonthAdapterArrayLists.get(5).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(5).setEnable(false);
            }
            dynamicLastVisitAdapter.updateList(filterByLastVisit());
            dynamicMonthTillDateAdapter.updateList(filterByMonthTillDate());
            dynamicLastMonthAdapter.updateList(filterByLastDate());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }


    private void Listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }

    private void initValuesToViews() {
        try {
            String name;
            if (languageManager.getLang().equals("en"))
                name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("9");
            else
                name = CustomerTransactionMasterTableAdapter.getTRN_Arabic_NameFromId("9");
            tv_title.setText(name);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getLastThirtyDays() {
        try {
            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.minusDays(30);
            DateTimeModel model = new DateTimeModel();
            model.setValue(String.valueOf(now));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model);
            DateTimeModel model2 = new DateTimeModel();
            model.setValue(String.valueOf(firstDay));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.LastThirtyDaysPHP)
                        .setKeys(Constants.LastThirtyDaysRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(Constants.LastThirtyDaysTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), Constants.LastThirtyDaysTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            iv_back = albView.findViewById(R.id.iv_back);
            rl_title = albView.findViewById(R.id.rl_title);
            tv_title = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
            tvDate = findViewById(R.id.tv_date_KPI_cusOp);
            tvTime = findViewById(R.id.tv_time_KPI_cusOp);
            tvSalesLV = findViewById(R.id.tv_sales_count_LV_KPI_cusOp);
            tvOrderLV = findViewById(R.id.tv_order_count_LV_KPI_cusOp);
            tvAdvanceLV = findViewById(R.id.tv_count_advance_LV_KPI_cusOp);
            tvArLV = findViewById(R.id.tv_count_ar_LV_KPI_cusOp);
            tvSalesMtDate = findViewById(R.id.tv_sales_count_MT_KPI_cusOp);
            tvOrderMtDate = findViewById(R.id.tv_order_count_MT_KPI_cusOp);
            tvAdvanceMtDate = findViewById(R.id.tv_advance_count_MT_KPI_cusOp);
            tvArMtDate = findViewById(R.id.tv_ar_count_MT_KPI_cusOp);
            tvSalesLastThirty = findViewById(R.id.tv_sales_count_Lthirty_KPI_cusOp);
            tvOrderLastThirty = findViewById(R.id.tv_order_count_Lthirty_KPI_cusOp);
            tvAdvanceLastThirty = findViewById(R.id.tv_count_advance_Lthirty_KPI_cusOp);
            tvArLastThirty = findViewById(R.id.tv_count_ar_Lthirty_KPI_cusOp);
            cvSales = findViewById(R.id.cv_sales_invoices_last_visit);
            cvSalesMtDate = findViewById(R.id.cv_kpis_customer_operation);
            cvDateTime = findViewById(R.id.cv_exit_customer_opearation2);
            cvSalesLastThirtyDays = findViewById(R.id.cv_sales_invoice_last_30days);
            cvOrderRequest = findViewById(R.id.cv_order_request_last_visit);
            cvOrderRequestMtDate = findViewById(R.id.cv_order_month_till_date);
            cvOrderRequesThirtyDays = findViewById(R.id.cv_order_last_30days);
            cvAr = findViewById(R.id.cv_ar_last_visit);
            cvArLastThirtyDays = findViewById(R.id.cv_ar_last_30days);
            cvArMtDate = findViewById(R.id.cv_ar_moth_till_report);
            cvAdvance = findViewById(R.id.cv_advance_customer_operation);
            cvAdvanceThirtyDays = findViewById(R.id.cv_advance_last_30days);
            cvAdvanceMtDate = findViewById(R.id.cv_advance_pay_moth_till_date);
            tvLastVisit = findViewById(R.id.tv_last_visit);
            tvMnthTill = findViewById(R.id.tv_mnth_till_date);
            tvLastDays = findViewById(R.id.tv_last_thirty_days);
            tvNoData = findViewById(R.id.tv_nodata_collection_detail);
            languageManager = new LanguageManager(this);

            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getMonthTillDate() {
        try {

            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.with(TemporalAdjusters.firstDayOfMonth());
            DateTimeModel model = new DateTimeModel();
            model.setValue(String.valueOf(now));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model);
            DateTimeModel model2 = new DateTimeModel();
            model.setValue(String.valueOf(firstDay));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.MonthTillDatePHP)
                        .setKeys(Constants.MonthTillDateRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(Constants.MonthTillDateTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.MonthTillDateTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);

    }

    private void getLastVisitData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LastVisitPHP)
                    .setKeys(Constants.LastVisitRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),customer_id,getString(R.string.datakey)})
                    .setTag(Constants.LastVisitTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), Constants.LastVisitTag, null);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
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
        try {
            switch ((String) tag) {
                case LastVisitTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.LastVisitPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        progressBar.dismiss();

                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LastVisitJson,
                                Constants.JSON_ARRAY_RESULT);
                        dynamicLastVisitArraylists.get(0).setCount(res[0][0]);
                        dynamicLastVisitArraylists.get(1).setCount(res[0][1]);
                        dynamicLastVisitArraylists.get(2).setCount(res[0][2]);
                        dynamicLastVisitArraylists.get(3).setCount(res[0][3]);
                        dynamicLastVisitArraylists.get(4).setCount(res[0][6]);
                        dynamicLastVisitArraylists.get(5).setCount(res[0][7]);
                        dynamicLastVisitAdapter.notifyDataSetChanged();
                        tvDate.setText(res[0][4]);
                        tvTime.setText(res[0][5]);
                        progressBar.dismiss();
                    }
                }
                break;

                case MonthTillDateTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        progressBar.dismiss();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(MonthTillDatePHP);
                            logFile.generateKeyValueLog("Response", response);
                        }
                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.MonthTillDateJson,
                                Constants.JSON_ARRAY_RESULT);
                        dynamicMonthTillDateAdapterArrayLists.get(0).setCount(res[0][0]);
                        dynamicMonthTillDateAdapterArrayLists.get(1).setCount(res[0][1]);
                        dynamicMonthTillDateAdapterArrayLists.get(2).setCount(res[0][2]);
                        dynamicMonthTillDateAdapterArrayLists.get(3).setCount(res[0][3]);
                        dynamicMonthTillDateAdapterArrayLists.get(4).setCount(res[0][4]);
                        dynamicMonthTillDateAdapterArrayLists.get(5).setCount(res[0][5]);
                        dynamicMonthTillDateAdapter.notifyDataSetChanged();

                        progressBar.dismiss();
                    }
                }
                break;
                case LastThirtyDaysTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        showAlertDialog("", getResources().getString(R.string.no_data_available), getResources().getString(R.string.ok), "", "", "");

                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.LastThirtyDaysPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        progressBar.dismiss();

                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LastThirtyDaysJson,
                                Constants.JSON_ARRAY_RESULT);
                        dynamicLastMonthAdapterArrayLists.get(0).setCount(res[0][0]);
                        dynamicLastMonthAdapterArrayLists.get(1).setCount(res[0][1]);
                        dynamicLastMonthAdapterArrayLists.get(2).setCount(res[0][2]);
                        dynamicLastMonthAdapterArrayLists.get(3).setCount(res[0][3]);
                        dynamicLastMonthAdapterArrayLists.get(4).setCount(res[0][4]);
                        dynamicLastMonthAdapterArrayLists.get(5).setCount(res[0][5]);
                        dynamicLastMonthAdapter.notifyDataSetChanged();

                        progressBar.dismiss();
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case LastVisitTag: {

                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.LastVisitPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
                progressBar.dismiss();
            }
            case MonthTillDateTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
                if(logFile != null){
                    logFile.generateHeadLineLog( MonthTillDatePHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                progressBar.dismiss();
            }
            case LastThirtyDaysTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "","");
                if(logFile != null){
                    logFile.generateHeadLineLog( LastThirtyDaysPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                progressBar.dismiss();
            }

        }
    }
}