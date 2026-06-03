package com.product.sfa.customer.customeroperation.KPI;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.*;
import static com.product.sfa.utils.volley.Constants.GetLastVisitSalesHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetLastVisitSalesHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetLastVisitSalesHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetMnthTillDatenLastThirtyDaysHeaderTag;
import static com.product.sfa.utils.volley.Constants.LastThirtyDaysPHP;
import static com.product.sfa.utils.volley.Constants.LastThirtyDaysTag;
import static com.product.sfa.utils.volley.Constants.LastVisitTag;
import static com.product.sfa.utils.volley.Constants.MonthTillDatePHP;
import static com.product.sfa.utils.volley.Constants.MonthTillDateTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveBadItemsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveBadItemsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveBadItemsTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveGoodItemsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveGoodItemsTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveItemsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveItemsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveGoodItemsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveItemsTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveItemsJson;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveOrdItemsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveOrdItemsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.GetTopFiveOrdItemsTag;

import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.DatePicker;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.aplastthirty.AdvanceLastThirtyActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.arlastthirty.ArLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.IWLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iworderlastthirty.OrderIWLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.orderheaderlastthirty.OrderRequestLastThirtyHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.salesheaderlasttthirty.SalesInvoiceLastThirtyActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.advanceheader.AdvancePaymentLVHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ARLastVisitHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwiseOrder.OrderIWLastVistHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVistHeaderActivity;
import com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwisesales.IWLastVistHeaderAdapter;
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
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class KPICusOpActivityNew extends AppCompact implements CustInsightDynamicListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    ProgressBar progressBar;
    Animation fadeInAnimation;
    RecyclerView.LayoutManager layoutManager;
    RecyclerView rvIWList,rvIWListBad,rvIWListGood,rvIWListOrd;
    String customer_id;
    ImageView iv_back;
    CardView cvDateTime,cvSales,cvSalesMtDate,cvSalesLastThirtyDays,cvOrderRequest,cvOrderRequestMtDate,cvOrderRequesThirtyDays;
    CardView cvAr,cvArMtDate,cvArLastThirtyDays,cvAdvance,cvAdvanceMtDate,cvAdvanceThirtyDays;
    RelativeLayout cvlastvisit;
    TextView tvNoData,tvSalesLV,tvOrderLV,tvAdvanceLV,tvArLV,tvSalesMtDate,tvOrderMtDate,tvAdvanceMtDate,tvArMtDate,tvSalesLastThirty,
            tvOrderLastThirty,tvAdvanceLastThirty,tvArLastThirty,tvDate,tvTime,tv_title,tvLastVisit,tvMnthTill,tvLastDays,tv_Sales,tv_Good,tv_Bad,tv_Ord;
    RelativeLayout rl_title,rlBack;
    LinearLayout ll_start_end_date;
    RecyclerView rvLastVisit,rvMonthTillDate,rvLastMonth;
    DynamicKPICusOpAdapterNew dynamicLastVisitAdapter;
    DynamicKPICusOpAdapterNew dynamicMonthTillDateAdapter;
    DynamicKPICusOpAdapterNew dynamicLastMonthAdapter;
    private ArrayList<DynamicArrayListCusInsight> dynamicLastVisitArraylists = new ArrayList<>();
    private ArrayList<DynamicArrayListCusInsight> dynamicMonthTillDateAdapterArrayLists = new ArrayList<>();
    private ArrayList<DynamicArrayListCusInsight> dynamicLastMonthAdapterArrayLists = new ArrayList<>();
    private LogFile logFile;
    View albView;
    CustomerDataModel cusData;
    LanguageManager languageManager;
    String selected ="0";
    String page="IWLastVisit";
    CardView cvDate1,cvDate2;
    HorizontalScrollView hsvCarousel;
    int lastScrollX = -1;
    private IWLastVistHeaderAdapterNew iwLastVistHeaderAdapter;
    private IWLastVistHeaderAdapterNewGood iwLastVistHeaderAdapterGood;
    private IWLastVistHeaderAdapterNewBad iwLastVistHeaderAdapterBadd;
    private IWLastVistHeaderAdapterNewOrd iwLastVistHeaderAdapterOrd;
    private ArrayList<ARCollectionHeaderDataModel> iw_header_list = new ArrayList<>();
    private ArrayList<ARCollectionHeaderDataModel> iw_header_listGood = new ArrayList<>();
    private ArrayList<ARCollectionHeaderDataModel> iw_header_listBad = new ArrayList<>();
    private ArrayList<ARCollectionHeaderDataModel> iw_header_listOrd = new ArrayList<>();
    TextView  tvFromDate,tvToDate ;
    String fromDate ="",toDate ="";

    int datePickerFlag = 0;
RelativeLayout sale,ord,good,bad;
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
            dynamicLastVisitAdapter = new DynamicKPICusOpAdapterNew(this, dynamicLastVisitArraylists);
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
        rvMonthTillDate = findViewById(R.id.rv_last_visit_details);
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
            dynamicMonthTillDateAdapter = new DynamicKPICusOpAdapterNew(this, dynamicMonthTillDateAdapterArrayLists);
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
        rvLastMonth = findViewById(R.id.rv_last_visit_details);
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
            dynamicLastMonthAdapter = new DynamicKPICusOpAdapterNew(this, dynamicLastMonthAdapterArrayLists                                     );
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
//        try
        {
            super.onCreate(savedInstanceState);
            CustomerTransactionMasterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
//        setContentView(R.layout.activity_k_p_i);
            setContentView(R.layout.activity_customer_insight_new);
            getIntentValues();
            cast();
//            setCarouselWidth();
            initValuesToViews();
            initCustomerRecyclerView();
            Listeners();
            getLastVisitData();
            getLastVisitSaleData();
            getLastVisitSaleDataGood();
            getLastVisitSaleDataBad();
            setDynamicLastVisitRv();
//            setDynamicMonthTillDateRv();
//            setDynamicLastDaysRv();
            setupCarouselSnapping();


            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }

    }
    private void setCarouselWidth() {
        int screenWidth = getResources().getDisplayMetrics().widthPixels;
        int cardWidth = (int) (screenWidth * 0.95);
        setCardWidth(sale, cardWidth);
        setCardWidth(bad, cardWidth);
        setCardWidth(good, cardWidth);
        setCardWidth(ord, cardWidth);
    }
    private void setCardWidth(View view, int width) {
        if (view != null) {
            android.view.ViewGroup.LayoutParams lp = view.getLayoutParams();
            if (lp != null) {
                lp.width = width;
                view.setLayoutParams(lp);
            }
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onResume() {
        try {
            super.onResume();


           if (selected.equals("1") || selected.equals("0")){
               selected="1";
               page = "IWLastVisit";
               tvLastVisit.setBackground(getResources().getDrawable(R.drawable.ll_selected));
               tvLastVisit.setTextColor(ContextCompat.getColor(this, R.color.white));
               tvLastDays.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
               tvLastDays.setTextColor(ContextCompat.getColor(this, R.color.blue1));
               tvMnthTill.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
               tvMnthTill.setTextColor(ContextCompat.getColor(this, R.color.blue1));
               getLastVisitData();
               setDynamicLastVisitRv();
               setInitforLastVisitData();
               getLastVisitSaleData();
               getLastVisitSaleDataGood();
               getLastVisitSaleDataBad();

               cvlastvisit.setVisibility(View.VISIBLE);
               ll_start_end_date.setVisibility(View.GONE);
           }
           else if (selected.equals("2")){
               selected = "2";
               page = "IWLastThirty";
               tvLastDays.setBackground(getResources().getDrawable(R.drawable.ll_selected));
               tvLastDays.setTextColor(ContextCompat.getColor(this, R.color.white));
               tvMnthTill.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
               tvMnthTill.setTextColor(ContextCompat.getColor(this, R.color.blue1));
               tvLastVisit.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
               tvLastVisit.setTextColor(ContextCompat.getColor(this, R.color.blue1));
               getLastThirtyDays();

               setDynamicLastDaysRv();
               setInitforLastDaysData();
               getcustomerdata();

               cvlastvisit.setVisibility(View.GONE);
               ll_start_end_date.setVisibility(View.GONE);

           }
           else if (selected.equals("3")){
               selected="3";
               page = "IWMonthTillDate";
               tvMnthTill.setBackground(getResources().getDrawable(R.drawable.ll_selected));
               tvMnthTill.setTextColor(ContextCompat.getColor(this, R.color.white));
               tvLastDays.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
               tvLastDays.setTextColor(ContextCompat.getColor(this, R.color.blue1));
               tvLastVisit.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
               tvLastVisit.setTextColor(ContextCompat.getColor(this, R.color.blue1));
               getMonthTillDate();
               setDynamicMonthTillDateRv();
               setInitforMonthTillData();
               getcustomerdata();

               cvlastvisit.setVisibility(View.GONE);
               ll_start_end_date.setVisibility(View.VISIBLE);

           }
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
                    , getResources().getString(R.string.Order_Request), getResources().getString(R.string.Advance_Paymentnw), getResources().getString(R.string.AR_collection)};
            String[] id = {"1", "2", "3", "4"};
            String[] count = {"0", "0", "0", "0"};
            int[] img = {R.drawable.saleinsight, R.drawable.ornw, R.drawable.advancepayment, R.drawable.arinsight};
            int[] back = {R.drawable.bg_icon_blue, R.drawable.bg_icon_or, R.drawable.bg_icon_advance, R.drawable.bg_icon_ar};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayListCusInsight list = new DynamicArrayListCusInsight();
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setCount(count[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                list.setBg(back[i]);
                dynamicLastVisitArraylists.add(list);
            }
            if (dynamicLastVisitAdapter == null) {
                dynamicLastVisitAdapter = new DynamicKPICusOpAdapterNew(this, dynamicLastVisitArraylists);
                rvLastVisit.setAdapter(dynamicLastVisitAdapter);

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
                    , getResources().getString(R.string.Order_Request), getResources().getString(R.string.Advance_Paymentnw), getResources().getString(R.string.AR_collection)};
            String[] id = {"5", "6", "7", "8"};
            String[] count = {"0", "0", "0", "0"};
            int[] img = {R.drawable.saleinsight, R.drawable.ornw, R.drawable.advancepayment, R.drawable.arinsight};
            int[] back = {R.drawable.bg_icon_blue, R.drawable.bg_icon_or, R.drawable.bg_icon_advance, R.drawable.bg_icon_ar};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayListCusInsight list = new DynamicArrayListCusInsight();
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setCount(count[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                list.setBg(back[i]);
                dynamicMonthTillDateAdapterArrayLists.add(list);
            }

            if (dynamicMonthTillDateAdapter == null) {
                dynamicMonthTillDateAdapter = new DynamicKPICusOpAdapterNew(this, dynamicMonthTillDateAdapterArrayLists);
                rvMonthTillDate.setAdapter(dynamicMonthTillDateAdapter);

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
//        try
        {
            dynamicLastMonthAdapterArrayLists.clear();
            String[] name = {getResources().getString(R.string.Sales_Invoices)
                    , getResources().getString(R.string.Order_Request), getResources().getString(R.string.Advance_Paymentnw), getResources().getString(R.string.AR_collection)};
            String[] id = {"9", "10", "11", "12"};
            String[] count = {"0", "0", "0", "0"};
            int[] img = {R.drawable.saleinsight, R.drawable.ornw, R.drawable.advancepayment, R.drawable.arinsight};
            int[] back = {R.drawable.bg_icon_blue, R.drawable.bg_icon_or, R.drawable.bg_icon_advance, R.drawable.bg_icon_ar};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayListCusInsight list = new DynamicArrayListCusInsight();
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setCount(count[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                list.setBg(back[i]);
                dynamicLastMonthAdapterArrayLists.add(list);
            }
            if (dynamicLastMonthAdapter == null) {
                dynamicLastMonthAdapter = new DynamicKPICusOpAdapterNew(this, dynamicLastMonthAdapterArrayLists);
                rvLastMonth.setAdapter(dynamicLastMonthAdapter);
//                tvLastDays.setVisibility(View.INVISIBLE);
            }
            dynamicLastMonthAdapter.updateList(filterByLastDate());
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, SalesInvoiceLVActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "salesLastVisit");
                    startActivity(intent);
                }
                break;
                case "2": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, OrderRequestLVHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("isPage", "orderLastVisit");
                    startActivity(intent);
                }
                break;
                case "3": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, AdvancePaymentLVHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "arLastVisit");
                    startActivity(intent);
                }
                break;
                case "4": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, ARLastVisitHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "apLastVisit");
                    startActivity(intent);
                }
                break;
                case "5": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, SalesInvoiceLastThirtyActivity.class);
                    intent.putExtra("page", "salesMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "6": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, OrderRequestLastThirtyHeaderActivity.class);
                    intent.putExtra("isPage", "orderMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "7": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, AdvanceLastThirtyActivity.class);
                    intent.putExtra("page", "apMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "8": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, ArLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "arMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "9": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, SalesInvoiceLastThirtyActivity.class);
                    intent.putExtra("page", "salesLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "10": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, OrderRequestLastThirtyHeaderActivity.class);
                    intent.putExtra("isPage", "orderLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "11": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, AdvanceLastThirtyActivity.class);
                    intent.putExtra("page", "apLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "12": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, ArLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "arLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "13": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, IWLastVistHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "IWLastVisit");
                    startActivity(intent);
                }
                break;
                case "14": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, IWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "15": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, IWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWLastThirty");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "16": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, OrderIWLastVistHeaderActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("date", tvDate.getText().toString());
                    intent.putExtra("time", tvTime.getText().toString());
                    intent.putExtra("page", "IWLastVisit");
                    startActivity(intent);
                }
                break;
                case "17": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, OrderIWLastThirtyHeaderActivity.class);
                    intent.putExtra("page", "IWMonthTillDate");
                    intent.putExtra("customer_id", customer_id);
                    startActivity(intent);
                }
                break;
                case "18": {
                    Intent intent = new Intent(KPICusOpActivityNew.this, OrderIWLastThirtyHeaderActivity.class);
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
        //try
        {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CusInsight = (cusData.getRcs_InsightCustomerSettings());
            if (CusInsight.contains("SL")) {
                if (selected.equals("1") || selected.equals("0")){
                dynamicLastVisitArraylists.get(0).setVisible(true);
                dynamicLastVisitArraylists.get(0).setEnable(true);
                }
                else if (selected.equals("3")){
                dynamicMonthTillDateAdapterArrayLists.get(0).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(0).setEnable(true);
                }
                else if (selected.equals("2")){
                dynamicLastMonthAdapterArrayLists.get(0).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(0).setEnable(true);
                }
            } else {
                if (selected.equals("1") || selected.equals("0")){
                dynamicLastVisitArraylists.get(0).setVisible(false);
                dynamicLastVisitArraylists.get(0).setEnable(false);}
                else if (selected.equals("3")){
                dynamicMonthTillDateAdapterArrayLists.get(0).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(0).setEnable(false);}
                else if (selected.equals("2")){
                dynamicLastMonthAdapterArrayLists.get(0).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(0).setEnable(false);}
            }
            if (CusInsight.contains("OR")) {
                if (selected.equals("1") || selected.equals("0")){
                dynamicLastVisitArraylists.get(1).setVisible(true);
                dynamicLastVisitArraylists.get(1).setEnable(true);
                }
                else if (selected.equals("3")){
                dynamicMonthTillDateAdapterArrayLists.get(1).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(1).setEnable(true);
                }
                else if (selected.equals("2")){
                dynamicLastMonthAdapterArrayLists.get(1).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(1).setEnable(true);
                }
            }
            else {
               if (selected.equals("1") || selected.equals("0")){
                   dynamicLastVisitArraylists.get(1).setVisible(false);
                dynamicLastVisitArraylists.get(1).setEnable(false);
            }
            else if (selected.equals("3")){
                dynamicMonthTillDateAdapterArrayLists.get(1).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(1).setEnable(false);
            }
                else if (selected.equals("2")){
                dynamicLastMonthAdapterArrayLists.get(1).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(1).setEnable(false);
                }
            }
            if (CusInsight.contains("AP")) {
            if (selected.equals("0")|| selected.equals("1")){
                dynamicLastVisitArraylists.get(2).setVisible(true);
                dynamicLastVisitArraylists.get(2).setEnable(true); }
            else if (selected.equals("3")){
                dynamicMonthTillDateAdapterArrayLists.get(2).setVisible(true);
                dynamicMonthTillDateAdapterArrayLists.get(2).setEnable(true);
            }
            else if (selected.equals("2")){
                dynamicLastMonthAdapterArrayLists.get(2).setVisible(true);
                dynamicLastMonthAdapterArrayLists.get(2).setEnable(true);}
            } else {
                if (selected.equals("0")|| selected.equals("1")){
                dynamicLastVisitArraylists.get(2).setVisible(false);
                dynamicLastVisitArraylists.get(2).setEnable(false);
                }
                else if (selected.equals("3")){
                dynamicMonthTillDateAdapterArrayLists.get(2).setVisible(false);
                dynamicMonthTillDateAdapterArrayLists.get(2).setEnable(false);
                }
                else if (selected.equals("2")){
                dynamicLastMonthAdapterArrayLists.get(2).setVisible(false);
                dynamicLastMonthAdapterArrayLists.get(2).setEnable(false);
                }
            }
//            if (CusInsight.contains("AR")) {
//           if (selected.equals("0")||selected.equals("1")){
//                dynamicLastVisitArraylists.get(3).setVisible(true);
//                dynamicLastVisitArraylists.get(3).setEnable(true);}
//            else if (selected.equals("3")){
//                dynamicMonthTillDateAdapterArrayLists.get(3).setVisible(true);
//                dynamicMonthTillDateAdapterArrayLists.get(3).setEnable(true);
//            }
//            else if (selected.equals("2")){
//                dynamicLastMonthAdapterArrayLists.get(3).setVisible(true);
//                dynamicLastMonthAdapterArrayLists.get(3).setEnable(true);}
//            }
//            else {
//                if (selected.equals("0")||selected.equals("1")){
//                dynamicLastVisitArraylists.get(3).setVisible(false);
//                dynamicLastVisitArraylists.get(3).setEnable(false);}
//                else if (selected.equals("3")){
//                dynamicMonthTillDateAdapterArrayLists.get(3).setVisible(false);
//                dynamicMonthTillDateAdapterArrayLists.get(3).setEnable(false);}
//                else if (selected.equals("3")){
//                dynamicLastMonthAdapterArrayLists.get(3).setVisible(false);
//                dynamicLastMonthAdapterArrayLists.get(3).setEnable(false);}
//            }
//            if (CusInsight.contains("IW")) {
//                dynamicLastVisitArraylists.get(4).setVisible(true);
//                dynamicLastVisitArraylists.get(4).setEnable(true);
//                dynamicMonthTillDateAdapterArrayLists.get(4).setVisible(true);
//                dynamicMonthTillDateAdapterArrayLists.get(4).setEnable(true);
//                dynamicLastMonthAdapterArrayLists.get(4).setVisible(true);
//                dynamicLastMonthAdapterArrayLists.get(4).setEnable(true);
//            } else {
//                dynamicLastVisitArraylists.get(4).setVisible(false);
//                dynamicLastVisitArraylists.get(4).setEnable(false);
//                dynamicMonthTillDateAdapterArrayLists.get(4).setVisible(false);
//                dynamicMonthTillDateAdapterArrayLists.get(4).setEnable(false);
//                dynamicLastMonthAdapterArrayLists.get(4).setVisible(false);
//                dynamicLastMonthAdapterArrayLists.get(4).setEnable(false);
//            }
//            if (CusInsight.contains("IWO")) {
//                dynamicLastVisitArraylists.get(5).setVisible(true);
//                dynamicLastVisitArraylists.get(5).setEnable(true);
//                dynamicMonthTillDateAdapterArrayLists.get(5).setVisible(true);
//                dynamicMonthTillDateAdapterArrayLists.get(5).setEnable(true);
//                dynamicLastMonthAdapterArrayLists.get(5).setVisible(true);
//                dynamicLastMonthAdapterArrayLists.get(5).setEnable(true);
//            } else {
//                dynamicLastVisitArraylists.get(5).setVisible(false);
//                dynamicLastVisitArraylists.get(5).setEnable(false);
//                dynamicMonthTillDateAdapterArrayLists.get(5).setVisible(false);
//                dynamicMonthTillDateAdapterArrayLists.get(5).setEnable(false);
//                dynamicLastMonthAdapterArrayLists.get(5).setVisible(false);
//                dynamicLastMonthAdapterArrayLists.get(5).setEnable(false);
//            }}
                if (selected.equals("1")||selected.equals("1")){
            dynamicLastVisitAdapter.updateList(filterByLastVisit());}
                else if (selected.equals("3")){
            dynamicMonthTillDateAdapter.updateList(filterByMonthTillDate());}
                else if (selected.equals("2")){
            dynamicLastMonthAdapter.updateList(filterByLastDate());}
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }
    @Override
    public void onBackPressed() {
        finish();
    }


    private void Listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        tv_Ord.setOnClickListener(view -> {

            if (page.equals("IWLastVisit") || page.equals("IWLastThirty")){
            Intent intent = new Intent(this, OrderIWLastVistHeaderActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("date", tvDate.getText().toString());
            intent.putExtra("time", tvTime.getText().toString());
            intent.putExtra("page", page);
            startActivity(intent);
            }
            else{
                Intent intent = new Intent(this, OrderIWLastThirtyHeaderActivity.class);
                intent.putExtra("page", page);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            }
        });
        tv_Sales.setOnClickListener(view -> {

            if (page.equals("IWLastVisit") || page.equals("IWLastThirty")){
            Intent intent = new Intent(this, IWLastVistHeaderActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("date", tvDate.getText().toString());
            intent.putExtra("time", tvTime.getText().toString());
                intent.putExtra("page", page);
            startActivity(intent);
            }
            else{
                Intent intent = new Intent(this, IWLastThirtyHeaderActivity.class);
                intent.putExtra("page", page);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            }
        });
        tv_Bad.setOnClickListener(view -> {

            if (page.equals("IWLastVisit") || page.equals("IWLastThirty")){
            Intent intent = new Intent(this, IWLastVistHeaderActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("date", tvDate.getText().toString());
            intent.putExtra("time", tvTime.getText().toString());
                intent.putExtra("page", page);
            startActivity(intent);
            }
            else{
                Intent intent = new Intent(this, IWLastThirtyHeaderActivity.class);
                intent.putExtra("page", page);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            }
        });
        tv_Good.setOnClickListener(view -> {

            if (page.equals("IWLastVisit") || page.equals("IWLastThirty")){
            Intent intent = new Intent(this, IWLastVistHeaderActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("date", tvDate.getText().toString());
            intent.putExtra("time", tvTime.getText().toString());
                intent.putExtra("page", page);
            startActivity(intent);
            }
            else{
                Intent intent = new Intent(this, IWLastThirtyHeaderActivity.class);
                intent.putExtra("page", page);
                intent.putExtra("customer_id", customer_id);
                startActivity(intent);
            }
        });
        tvLastVisit.setOnClickListener(view -> {
            selected="1";
            page = "IWLastVisit";
            rvIWList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapter = new IWLastVistHeaderAdapterNew(this, iw_header_list, page);
            rvIWList.setAdapter(iwLastVistHeaderAdapter);
            rvIWListGood.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterGood = new IWLastVistHeaderAdapterNewGood(this, iw_header_listGood, page);
            rvIWListGood.setAdapter(iwLastVistHeaderAdapterGood);
            rvIWListBad.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterBadd = new IWLastVistHeaderAdapterNewBad(this, iw_header_listBad, page);
            rvIWListBad.setAdapter(iwLastVistHeaderAdapterBadd);
            rvIWListOrd.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterOrd = new IWLastVistHeaderAdapterNewOrd(this, iw_header_listOrd, page);
            rvIWListOrd.setAdapter(iwLastVistHeaderAdapterOrd);
            tvLastVisit.setBackground(getResources().getDrawable(R.drawable.ll_selected));
            tvLastVisit.setTextColor(ContextCompat.getColor(this, R.color.white));
            tvLastDays.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
            tvLastDays.setTextColor(ContextCompat.getColor(this, R.color.blue1));
            tvMnthTill.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
            tvMnthTill.setTextColor(ContextCompat.getColor(this, R.color.blue1));
            getLastVisitData();
            setInitforLastVisitData();
            setDynamicLastVisitRv();
            getLastVisitSaleData();
            getLastVisitSaleDataGood();
            getLastVisitSaleDataBad();
            if (LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OR") )
                getLastVisitOrdData();
            enableButton();
            cvlastvisit.setVisibility(View.VISIBLE);
            ll_start_end_date.setVisibility(View.GONE);
        });
        tvMnthTill.setOnClickListener(view -> {
            selected="3";
            page = "IWMonthTillDate";
            rvIWList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapter = new IWLastVistHeaderAdapterNew(this, iw_header_list, page);
            rvIWList.setAdapter(iwLastVistHeaderAdapter);


            rvIWListGood.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterGood = new IWLastVistHeaderAdapterNewGood(this, iw_header_listGood, page);
            rvIWListGood.setAdapter(iwLastVistHeaderAdapterGood);
            rvIWListBad.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterBadd = new IWLastVistHeaderAdapterNewBad(this, iw_header_listBad, page);
            rvIWListBad.setAdapter(iwLastVistHeaderAdapterBadd);

            rvIWListOrd.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterOrd = new IWLastVistHeaderAdapterNewOrd(this, iw_header_listOrd, page);
            rvIWListOrd.setAdapter(iwLastVistHeaderAdapterOrd);

            tvMnthTill.setBackground(getResources().getDrawable(R.drawable.ll_selected));
            tvMnthTill.setTextColor(ContextCompat.getColor(this, R.color.white));
            tvLastDays.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
            tvLastDays.setTextColor(ContextCompat.getColor(this, R.color.blue1));
            tvLastVisit.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
            tvLastVisit.setTextColor(ContextCompat.getColor(this, R.color.blue1));
            cvlastvisit.setVisibility(View.GONE);
            ll_start_end_date.setVisibility(View.VISIBLE);
            getMonthTillDate();

            setInitforMonthTillData();
            setDynamicMonthTillDateRv();
            getcustomerdata();

            enableButton();
        });
        tvLastDays.setOnClickListener(view -> {
            selected="2";
            page = "IWLastThirty";
            rvIWList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapter = new IWLastVistHeaderAdapterNew(this, iw_header_list, page);
            rvIWList.setAdapter(iwLastVistHeaderAdapter);


            rvIWListGood.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterGood = new IWLastVistHeaderAdapterNewGood(this, iw_header_listGood, page);
            rvIWListGood.setAdapter(iwLastVistHeaderAdapterGood);
            rvIWListBad.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterBadd = new IWLastVistHeaderAdapterNewBad(this, iw_header_listBad, page);
            rvIWListBad.setAdapter(iwLastVistHeaderAdapterBadd);

            rvIWListOrd.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterOrd = new IWLastVistHeaderAdapterNewOrd(this, iw_header_listOrd, page);
            rvIWListOrd.setAdapter(iwLastVistHeaderAdapterOrd);
            tvLastDays.setBackground(getResources().getDrawable(R.drawable.ll_selected));
            tvLastDays.setTextColor(ContextCompat.getColor(this, R.color.white));
            tvMnthTill.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
            tvMnthTill.setTextColor(ContextCompat.getColor(this, R.color.blue1));
            tvLastVisit.setBackground(getResources().getDrawable(R.drawable.ll_unselected));
            tvLastVisit.setTextColor(ContextCompat.getColor(this, R.color.blue1));
            getLastThirtyDays();

            setInitforLastDaysData();
            setDynamicLastDaysRv();
            getcustomerdata();

            cvlastvisit.setVisibility(View.GONE);
            ll_start_end_date.setVisibility(View.GONE);
            enableButton();
        });

        cvDate1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(tvFromDate, "start");
                tvFromDate.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        fromDate = tvFromDate.getText().toString();
                        getfromcustomerdata();
                    }
                });
            }
        });

        cvDate2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker(tvToDate, "end");
                tvToDate.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                    }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                        toDate = tvToDate.getText().toString();
                        gettocustomerdata();
                    }
                });
            }
        });

    }

    private void initValuesToViews() {
        //try
        {
            String name;
            if (languageManager.getLang().equals("en"))
                name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("9");
            else
                name = CustomerTransactionMasterTableAdapter.getTRN_Arabic_NameFromId("9");
            tv_title.setText(name);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }


    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getLastThirtyDays() {
        //try
        {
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
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    private void cast() {
//        try
        {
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
            tv_Sales = findViewById(R.id.tv_view_invoices);
            tv_Bad = findViewById(R.id.tv_view_invoices2);
            tv_Good = findViewById(R.id.tv_view_invoices3);
            tv_Ord = findViewById(R.id.tv_view_invoices4);
            tvNoData = findViewById(R.id.tv_nodata_collection_detail);
            languageManager = new LanguageManager(this);

            rvLastMonth = findViewById(R.id.rv_last_visit_details);
            rvLastVisit = findViewById(R.id.rv_last_visit_details);
            rvMonthTillDate = findViewById(R.id.rv_last_visit_details);
            cvlastvisit = findViewById(R.id.cvlastvisit);
            ll_start_end_date = findViewById(R.id.ll_start_end_date);

            rvIWList = findViewById(R.id.rv_iw_last_visit);
            rvIWListGood = findViewById(R.id.rv_iw_last_visit3);
            rvIWListBad = findViewById(R.id.rv_iw_last_visit2);
            rvIWListOrd = findViewById(R.id.rv_iw_last_visit4);
            cvDate1 = findViewById(R.id.cv_date_ar_mtd_header);
            cvDate2 = findViewById(R.id.cv_date2_ar_mtd_header);
            tvFromDate = findViewById(R.id.tv_start_day_text);
            tvToDate = findViewById(R.id.tv_end_date_text);
            sale = findViewById(R.id.sale);
            good = findViewById(R.id.good);
            bad = findViewById(R.id.bad);
            ord = findViewById(R.id.ord);
            hsvCarousel = findViewById(R.id.hsv_carousel);

            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            if (LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OA") )
            { sale.setVisibility(View.GONE);
                good.setVisibility(View.GONE);
                bad.setVisibility(View.GONE);}
            else{
                ord.setVisibility(View.GONE);}
        }

//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }

    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getMonthTillDate() {
        //try
        {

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
                        .setUrl(URL + MonthTillDatePHP)
                        .setKeys(MonthTillDateRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), fromDate, toDate, customer_id, getString(R.string.datakey)})
                        .setTag(MonthTillDateTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), MonthTillDateTag, null);
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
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
                    .setUrl(URL + LastVisitPHP)
                    .setKeys(LastVisitRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),customer_id,getString(R.string.datakey)})
                    .setTag(LastVisitTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), LastVisitTag, null);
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
//        try
        {
            switch ((String) tag) {
                case LastVisitTag: {
                    if (response.contains(JSON_NO_DATA)) {

                        if (logFile != null) {
                            logFile.generateHeadLineLog(LastVisitPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        progressBar.dismiss();

                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, LastVisitJson,
                                JSON_ARRAY_RESULT);
                        dynamicLastVisitArraylists.get(0).setCount(res[0][0]);
                        dynamicLastVisitArraylists.get(1).setCount(res[0][1]);
                        dynamicLastVisitArraylists.get(2).setCount(res[0][2]);
                        dynamicLastVisitArraylists.get(3).setCount(res[0][3]);
                        dynamicLastVisitArraylists.get(0).setAmount(res[0][8]);
                        dynamicLastVisitArraylists.get(1).setAmount(res[0][9]);
                        dynamicLastVisitArraylists.get(2).setAmount(res[0][10]);
                        dynamicLastVisitArraylists.get(3).setAmount(res[0][11]);
                        dynamicLastVisitAdapter.notifyDataSetChanged();
                        String input = res[0][4];

                        SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH);
                        SimpleDateFormat outputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);
                        try {
                        Date date = inputFormat.parse(input);
                        String result = outputFormat.format(date);

                            tvDate.setText(result);
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
//                        tvTime.setText(res[0][5]);

                        String time = (res[0][5]);

                        String[] parts = time.split("-");

                        tvTime.setText("Started : " + parts[0] + " • End : " + parts[1]);
                        progressBar.dismiss();
                    }
                }
                break;

                case MonthTillDateTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        progressBar.dismiss();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(MonthTillDatePHP);
                            logFile.generateKeyValueLog("Response", response);
                        }
                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, MonthTillDateJson,
                                JSON_ARRAY_RESULT);
                        dynamicMonthTillDateAdapterArrayLists.get(0).setCount(res[0][0]);
                        dynamicMonthTillDateAdapterArrayLists.get(1).setCount(res[0][1]);
                        dynamicMonthTillDateAdapterArrayLists.get(2).setCount(res[0][2]);
                        dynamicMonthTillDateAdapterArrayLists.get(3).setCount(res[0][3]);
                        dynamicMonthTillDateAdapterArrayLists.get(0).setAmount(res[0][6]);
                        dynamicMonthTillDateAdapterArrayLists.get(1).setAmount(res[0][7]);
                        dynamicMonthTillDateAdapterArrayLists.get(2).setAmount(res[0][8]);
                        dynamicMonthTillDateAdapterArrayLists.get(3).setAmount(res[0][9]);
                        dynamicMonthTillDateAdapter.notifyDataSetChanged();

                        progressBar.dismiss();
                    }
                }
                break;
                case LastThirtyDaysTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        showAlertDialog("", getResources().getString(R.string.no_data_available), getResources().getString(R.string.ok), "", "", "");

                        if (logFile != null) {
                            logFile.generateHeadLineLog(LastThirtyDaysPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        progressBar.dismiss();

                    } else {

                        String[][] res = CustomVolleyRequest.returnResponse(response, LastThirtyDaysJson,
                                JSON_ARRAY_RESULT);
                        dynamicLastMonthAdapterArrayLists.get(0).setCount(res[0][0]);
                        dynamicLastMonthAdapterArrayLists.get(1).setCount(res[0][1]);
                        dynamicLastMonthAdapterArrayLists.get(2).setCount(res[0][2]);
                        dynamicLastMonthAdapterArrayLists.get(3).setCount(res[0][3]);
                        dynamicLastMonthAdapterArrayLists.get(0).setAmount(res[0][6]);
                        dynamicLastMonthAdapterArrayLists.get(1).setAmount(res[0][7]);
                        dynamicLastMonthAdapterArrayLists.get(2).setAmount(res[0][8]);
                        dynamicLastMonthAdapterArrayLists.get(3).setAmount(res[0][9]);
                        dynamicLastMonthAdapter.notifyDataSetChanged();

                        progressBar.dismiss();
                    }
                }
                break;
                case GetTopFiveOrdItemsTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetTopFiveItemsPHP);
                            logFile.generateKeyValueLog("Response", response);
                        }

                        clearData();
                        if (tvNoData != null) {
                            tvNoData.setVisibility(View.GONE);
                        }
                    } else {
                        String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetTopFiveOrdItemsJson, JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (tvNoData != null) {
                                tvNoData.setVisibility(View.GONE);
                            }
                            clearData();
                            for (int i = 0; i < res.length; i++) {
                                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                                model.setItemID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][2]);
                                } else {
                                    model.setItemName(res[i][6]);

                                }
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                model.setTotalInvoice(res[i][5]);
                                model.setTotalQty(res[i][4]);
//                        model.setInvID(res[i][8]);
                                model.setCusID(customer_id);
                                if (i<5){
                                iw_header_listOrd.add(model);}

                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            iwLastVistHeaderAdapterOrd.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetLastVisitSalesHeaderPHP);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    }
                }
                break;
                case GetTopFiveGoodItemsTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetTopFiveGoodItemsPHP);
                            logFile.generateKeyValueLog("Response", response);
                        }

                        clearDataGood();
                        if (tvNoData != null) {
//                            tvNoData.setVisibility(View.VISIBLE);
                        }
                    } else {
                        String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetTopFiveGoodItemsJson, JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (tvNoData != null) {
                                tvNoData.setVisibility(View.GONE);
                            }
                            clearDataGood();
                            for (int i = 0; i < res.length; i++) {
                                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                                model.setItemID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][2]);
                                } else {
                                    model.setItemName(res[i][6]);

                                }
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                model.setTotalInvoice(res[i][5]);
                                model.setTotalQty(res[i][4]);
//                        model.setInvID(res[i][8]);
                                model.setCusID(customer_id);
                                if (i<5){
                                iw_header_listGood.add(model);}

                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            iwLastVistHeaderAdapterGood.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetLastVisitSalesHeaderPHP);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    }
                }
                break;
                case GetTopFiveBadItemsTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetTopFiveBadItemsPHP);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        iw_header_listBad.clear();
                        iwLastVistHeaderAdapterBadd.notifyDataSetChanged();


//                        clearDataBadd();
                        if (tvNoData != null) {
//                            tvNoData.setVisibility(View.VISIBLE);
                        }
                    } else {
                        String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetTopFiveBadItemsJson, JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (tvNoData != null) {
                                tvNoData.setVisibility(View.GONE);
                            }
                            iw_header_listBad.clear();
                            iwLastVistHeaderAdapterBadd.notifyDataSetChanged();
//                            clearDataBadd();
                            for (int i = 0; i < res.length; i++) {
                                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                                model.setItemID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][2]);
                                } else {
                                    model.setItemName(res[i][6]);

                                }
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                model.setTotalInvoice(res[i][5]);
                                model.setTotalQty(res[i][4]);
//                        model.setInvID(res[i][8]);
                                model.setCusID(customer_id);
                                if (i<5){
                                iw_header_listBad.add(model);}

                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            iwLastVistHeaderAdapterBadd.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetLastVisitSalesHeaderPHP);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    }
                }
                break;
                case GetTopFiveItemsTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetTopFiveItemsTag);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        iw_header_list.clear();
                        iwLastVistHeaderAdapter.notifyDataSetChanged();
//                        clearDataBadd();
                        if (tvNoData != null) {
                            tvNoData.setVisibility(View.GONE);
                        }
                    } else {
                        String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetTopFiveItemsJson, JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (tvNoData != null) {
                                tvNoData.setVisibility(View.GONE);
                            }
                            iw_header_list.clear();
                            iwLastVistHeaderAdapter.notifyDataSetChanged();
//                            clearDataBadd();
                            for (int i = 0; i < res.length; i++) {
                                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                                model.setItemID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][2]);
                                } else {
                                    model.setItemName(res[i][6]);

                                }
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                model.setTotalInvoice(res[i][5]);
                                model.setTotalQty(res[i][4]);
//                        model.setInvID(res[i][8]);
                                model.setCusID(customer_id);
                                if (i<5){
                                iw_header_list.add(model);}

                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            iwLastVistHeaderAdapter.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetLastVisitSalesHeaderPHP);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    }
                }
                break;

                case GetLastVisitSalesHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetLastVisitSalesHeaderPHP);
                            logFile.generateKeyValueLog("Response", response);
                        }

                        clearData();
                        if (tvNoData != null) {
                            tvNoData.setVisibility(View.GONE);
                        }
                    } else {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetLastVisitSalesHeaderJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (tvNoData != null) {
                                tvNoData.setVisibility(View.GONE);
                            }
                            clearData();
                            for (int i = 0; i < res.length; i++) {
                                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                                model.setItemID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][2]);
                                } else {
                                    model.setItemName(res[i][6]);

                                }
                                model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                model.setTotalInvoice(res[i][5]);
                                model.setTotalQty(res[i][4]);
//                        model.setInvID(res[i][8]);
                                model.setCusID(customer_id);
                                if (i<5){
                                iw_header_list.add(model);
//                                iw_header_listGood.add(model);
//                                iw_header_listBad.add(model);

                                }

                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                            iwLastVistHeaderAdapter.notifyDataSetChanged();
                            iwLastVistHeaderAdapterGood.notifyDataSetChanged();
                            iwLastVistHeaderAdapterBadd.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetLastVisitSalesHeaderPHP);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    }
                }
                break;
                case GetMnthTillDatenLastThirtyDaysHeaderTag: {
                    if (response.contains(JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(GetMnthTillDatenLastThirtyDaysHeaderPHP);
                            logFile.generateKeyValueLog("Response", response);
                        }
                        clearData();
                        tvNoData.setVisibility(View.GONE);
                    } else {

                        String res[][] = CustomVolleyRequest.returnResponse(response, GetMnthTillDatenLastThirtyDaysHeaderJson, JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            tvNoData.setVisibility(View.GONE);
                            clearData();
                            double total = 0.00;
                            for (int i = 0; i < res.length; i++) {
                                ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                                model.setItemID(res[i][0]);
                                model.setItemCode(res[i][1]);
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(res[i][2]);
                                } else {
                                    model.setItemName(res[i][7]);

                                }
                                model.setTotalInvoice(res[i][4]);
                                if (res[i][3] == null) {
                                    model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                }
                                model.setTotalQty(res[i][5]);
//                        model.setDate(res[i][6]);
//                        model.setTime(res[i][7]);
//                        model.setInvID(res[i][8]);
                                model.setCusID(customer_id);

                                iw_header_list.add(model);

                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            iwLastVistHeaderAdapter.notifyDataSetChanged();
                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetMnthTillDatenLastThirtyDaysHeaderPHP);
                                logFile.generateKeyValueLog("Response", response);

                            }
                        }
                    }
                }
                break;


            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case LastVisitTag: {

                if(logFile != null){
                    logFile.generateHeadLineLog( LastVisitPHP);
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
//    private void getLastVisitSaleData() {
//        try {
//
//            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URLNEW + GetLastVisitSalesHeaderPHP)
//                        .setListener(this)
//                        .setKeys(GetLastVisitSalesHeaderKeys)
//                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id})
//                        .setTag(GetLastVisitSalesHeaderTag)
//                        .setLogfile(true)
//                        .setFullResponsePrint(false)
//                        .setExcludePrinting("arp_Image1")
//                        .start();
//            } else {
//                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
//
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
//
//    }

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getLastVisitSaleData() {
        try {
    String input = tvDate.getText().toString().trim();

    // Input format
    SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);

    // Output format
    SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);

    Date date = inputFormat.parse(input);
    String result = outputFormat.format(date);

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetTopFiveItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id,result,result})
                        .setTag(GetTopFiveItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void getLastVisitOrdData() {
        try {
            String input = tvDate.getText().toString().trim();

// Input format
            SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);

// Output format
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);

            Date date = inputFormat.parse(input);
            String result = outputFormat.format(date);


            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetTopFiveOrdItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveOrdItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id,result,result})
                        .setTag(GetTopFiveOrdItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getLastVisitSaleDataGood() {
        try {
            String input = tvDate.getText().toString().trim();

// Input format
            SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);

// Output format
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);

            Date date = inputFormat.parse(input);
            String result = outputFormat.format(date);


            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetTopFiveGoodItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveGoodItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id,result,result})
                        .setTag(GetTopFiveGoodItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getLastVisitSaleDataBad() {
        try {
            String input = tvDate.getText().toString().trim();

// Input format
            SimpleDateFormat inputFormat = new SimpleDateFormat("MMM dd, yyyy", Locale.ENGLISH);

// Output format
            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyyMMdd", Locale.ENGLISH);

            Date date = inputFormat.parse(input);
            String result = outputFormat.format(date);


            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetTopFiveBadItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveBadItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id,result,result})
                        .setTag(GetTopFiveBadItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void clearData() {
        iw_header_list.clear();
        iwLastVistHeaderAdapter.notifyDataSetChanged();
    }
    private void clearDataGood() {
        iw_header_listGood.clear();
        iwLastVistHeaderAdapterGood.notifyDataSetChanged();
    }
    private void clearDataBadd() {
        iw_header_listBad.clear();
        iwLastVistHeaderAdapterBadd.notifyDataSetChanged();
    }

    private void initCustomerRecyclerView() {
        try {
            rvIWList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapter = new IWLastVistHeaderAdapterNew(this, iw_header_list, page);
            rvIWList.setAdapter(iwLastVistHeaderAdapter);


            rvIWListGood.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterGood = new IWLastVistHeaderAdapterNewGood(this, iw_header_listGood, page);
            rvIWListGood.setAdapter(iwLastVistHeaderAdapterGood);

            rvIWListBad.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterBadd = new IWLastVistHeaderAdapterNewBad(this, iw_header_listBad, page);
            rvIWListBad.setAdapter(iwLastVistHeaderAdapterBadd);


            rvIWListOrd.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwLastVistHeaderAdapterOrd = new IWLastVistHeaderAdapterNewOrd(this, iw_header_listOrd, page);
            rvIWListOrd.setAdapter(iwLastVistHeaderAdapterOrd);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void getcustomerdata() {
        try {
            if (page.equals("IWLastThirty")) {
                getLastThirtyDaysSale();
                getLastThirtyDaysSaleGood();
                getLastThirtyDaysSaleBad();
                if (LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OR") )
                    getLastThirtyDaysOrd();
            } else if (page.equals("IWMonthTillDate")) {
                getMonthTillDateSale();
                getMonthTillDateSaleGood();
                getMonthTillDateSaleBad();
                getMonthTillDateOrd();
                if (LoginSharedPref.getRouteType().equals("OR") || LoginSharedPref.getRouteType().equals("OR") )
                    getLastThirtyDaysOrd();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


//    @TargetApi(Build.VERSION_CODES.O)
//    @RequiresApi(api = Build.VERSION_CODES.O)
//    private void getLastThirtyDaysSale() {
//        try {
//            LocalDate now = LocalDate.now();
//
//            LocalDate firstDay = now.minusDays(30);
//            DateTimeModel model = new DateTimeModel();
//            model.setValue(String.valueOf(now));
//            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
//            model.setToFormat(DateTimeModel.YYYYMMDD);
//            String toDate = DateTimeUtils.parseTwoDateFormats(model);
//            DateTimeModel model2 = new DateTimeModel();
//            model.setValue(String.valueOf(firstDay));
//            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
//            model.setToFormat(DateTimeModel.YYYYMMDD);
//            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
//                        .setListener(this)
//                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
//                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
//                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
//                        .setLogfile(true)
//                        .setFullResponsePrint(false)
//                        .setExcludePrinting("arp_Image1")
//                        .start();
//
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
//    }
    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getLastThirtyDaysOrd() {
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
                        .setUrl(URLNEW + GetTopFiveOrdItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveOrdItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveOrdItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void getLastThirtyDaysSale() {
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
                        .setUrl(URLNEW + GetTopFiveItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void getLastThirtyDaysSaleGood() {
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
                        .setUrl(URLNEW + GetTopFiveGoodItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveGoodItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveGoodItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void getLastThirtyDaysSaleBad() {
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
                        .setUrl(URLNEW + GetTopFiveBadItemsPHP)
                        .setListener(this)
                        .setKeys(GetTopFiveBadItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveBadItemsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
//    @TargetApi(Build.VERSION_CODES.O)
//    @RequiresApi(api = Build.VERSION_CODES.O)
//    private void getMonthTillDateSale() {
//        try {
//
//            LocalDate now = LocalDate.now();
//
//            LocalDate firstDay = now.with(TemporalAdjusters.firstDayOfMonth());
//            DateTimeModel model = new DateTimeModel();
//            model.setValue(String.valueOf(now));
//            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
//            model.setToFormat(DateTimeModel.YYYYMMDD);
//            String toDate = DateTimeUtils.parseTwoDateFormats(model);
//            DateTimeModel model2 = new DateTimeModel();
//            model.setValue(String.valueOf(firstDay));
//            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
//            model.setToFormat(DateTimeModel.YYYYMMDD);
//            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
//                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
//                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
//                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
//                        .setListener(this)
//                        .setLogfile(true)
//                        .start();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
//            }
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }
//    }



 @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getMonthTillDateOrd() {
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
                        .setUrl(URLNEW + GetTopFiveOrdItemsPHP)
                        .setKeys(GetTopFiveOrdItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveOrdItemsTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void getMonthTillDateSale() {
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
                        .setUrl(URLNEW + GetTopFiveItemsPHP)
                        .setKeys(GetTopFiveItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveItemsTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void getMonthTillDateSaleGood() {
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
                        .setUrl(URLNEW + GetTopFiveGoodItemsPHP)
                        .setKeys(GetTopFiveGoodItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveGoodItemsTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void getMonthTillDateSaleBad() {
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
                        .setUrl(URLNEW + GetTopFiveBadItemsPHP)
                        .setKeys(GetTopFiveBadItemsKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetTopFiveBadItemsTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void showDatePicker(final TextView textView, String flag) {
        try {
            Calendar c = getInstance();
            final int mYear; //c.get(YEAR);
            final int mMonth; //c.get(MONTH);
            final int mDay;//c.get(DAY_OF_MONTH);
            // if (isEdit && !textView.getText().equals(R.string.dd_mm_yyyy)) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            try {
                java.util.Date date = simpleDateFormat.parse(textView.getText().toString());
                c.setTime(date);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            // }


            mYear = c.get(YEAR);
            mMonth = c.get(MONTH);
            mDay = c.get(DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(this,
                    AlertDialog.THEME_HOLO_LIGHT,
                    (view, year, monthOfYear, dayOfMonth) -> {
//                    if (languageManager.getLang().equals("ar")) {
//                        changeLanguage("ar");
//                    }
                        String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                                year, (monthOfYear + 1), dayOfMonth);
                        DateTimeModel model = new DateTimeModel();
                        model.setValue(dateTime);
                        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                        model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                        textView.setText(parsedDate);
                        if (textView.getId() == R.id.tv_date_ar_mtd_header) {
                            fromDate = parsedDate;
                            SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                            try {
                                Date date = inputFormat.parse(fromDate);
                                String formattedDate = outputFormat.format(date);
                                fromDate = formattedDate;
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }
                        } else if (textView.getId() == R.id.tv_date2_ar_mtd_header) {
                            toDate = parsedDate;
                            SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                            SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                            try {
                                Date date = inputFormat.parse(toDate);
                                String formattedDate = outputFormat.format(date);
                                toDate = formattedDate;
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }
                        }

//                    // Perform getItemData() if both StartDate and EndDate are selected
//                    if (!StartDate.isEmpty() && !EndDate.isEmpty()) {
//                        getItemData(assetTypeId, assetSerialNumber);
//                    }

                    }, mYear, mMonth, mDay);
            if (flag.equals("end")) {
                SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
                Date date;
                try {
                    date = format.parse(tvFromDate.getText().toString());
                    long c2 = date.getTime();
                    dialog.getDatePicker().setMinDate(c2);
                } catch (ParseException e) {
                    e.printStackTrace();
                }

            }

            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialogInterface) {

                }
            });
            dialog.show();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        try {
            DateTimeModel dateModel = new DateTimeModel();
            dateModel.setValue(dayOfMonth + "-" + (month + 1) + "-" + year);
            dateModel.setFromFormat("dd-MM-yyyy");
            dateModel.setToFormat("dd MMM yyyy");
            String fromDate = DateTimeUtils.parseTwoDateFormats(dateModel);
            if (datePickerFlag == 1) {
                tvFromDate.setText(fromDate);
            } else if (datePickerFlag == 2) {
                tvToDate.setText(fromDate);
            }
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
    private void getfromcustomerdata() {
        try {
            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.minusDays(30);
            DateTimeModel model = new DateTimeModel();
            model.setValue(String.valueOf(now));
            model.setFromFormat(DateTimeModel.YYYY_MM_DD);
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model);

            DateTimeModel model1 = new DateTimeModel();
            model1.setValue(tvFromDate.getText().toString());
            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY);
            model1.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model1);


            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
                        .setListener(this)
                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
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
    private void gettocustomerdata() {
        try {
            String dateString = tvFromDate.getText().toString();
            String expectedFormat = "dd-MMM-yyyy";
            SimpleDateFormat sdf = new SimpleDateFormat(expectedFormat);
            boolean isValidFormat = true;
            try {
                sdf.parse(dateString);
            } catch (ParseException e) {
                isValidFormat = false;
            }
            LocalDate now = LocalDate.now();

            LocalDate firstDay = now.minusDays(30);
            DateTimeModel model = new DateTimeModel();
            model.setValue(dateString);
            if (isValidFormat) {
                model.setFromFormat(DateTimeModel.DD_MMM_YYYY);
            } else {
                model.setFromFormat(DateTimeModel.DD_MMM_YYYY_1);
            }
            model.setToFormat(DateTimeModel.YYYYMMDD);
            String fromDate = DateTimeUtils.parseTwoDateFormats(model);
            DateTimeModel model1 = new DateTimeModel();
            model1.setValue(tvToDate.getText().toString());
            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY);
            model1.setToFormat(DateTimeModel.YYYYMMDD);
            String toDate = DateTimeUtils.parseTwoDateFormats(model1);


            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetMnthTillDatenLastThirtyDaysHeaderPHP)
                        .setListener(this)
                        .setKeys(GetMnthTillDatenLastThirtyDaysHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, fromDate, toDate})
                        .setTag(GetMnthTillDatenLastThirtyDaysHeaderTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .setExcludePrinting("arp_Image1")
                        .start();

            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetMnthTillDatenLastThirtyDaysHeaderTag, null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setupCarouselSnapping() {
        if (hsvCarousel == null) return;
        hsvCarousel.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP || event.getAction() == MotionEvent.ACTION_CANCEL) {
                lastScrollX = -1;
                startScrollCheck();
            }
            return false;
        });
    }

    private void startScrollCheck() {
        hsvCarousel.postDelayed(new Runnable() {
            @Override
            public void run() {
                int currentScrollX = hsvCarousel.getScrollX();
                if (currentScrollX == lastScrollX) {
                    snapToNearestCard();
                } else {
                    lastScrollX = currentScrollX;
                    hsvCarousel.postDelayed(this, 50);
                }
            }
        }, 50);
    }

    private void snapToNearestCard() {
        if (hsvCarousel == null) return;
        int scrollX = hsvCarousel.getScrollX();
        LinearLayout container = (LinearLayout) hsvCarousel.getChildAt(0);
        if (container == null) return;

        int nearestChildIndex = -1;
        int minDistance = Integer.MAX_VALUE;

        for (int i = 0; i < container.getChildCount(); i++) {
            View child = container.getChildAt(i);
            if (child.getVisibility() == View.VISIBLE) {
                int childX = child.getLeft();
                int distance = Math.abs(childX - scrollX);
                if (distance < minDistance) {
                    minDistance = distance;
                    nearestChildIndex = i;
                }
            }
        }

        if (nearestChildIndex != -1) {
            View nearestChild = container.getChildAt(nearestChildIndex);
            hsvCarousel.smoothScrollTo(nearestChild.getLeft(), 0);
        }
    }
}