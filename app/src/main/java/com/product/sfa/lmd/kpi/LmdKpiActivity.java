package com.product.sfa.lmd.kpi;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.LegendEntry;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.interfaces.datasets.IBarDataSet;
import com.product.sfa.InvoiceHeaderLMDDeliveryTableAdapter;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.MyValueFormatter;
import com.product.sfa.KPIs.TargetNdGoals.IntegerValueFormatter;
import com.product.sfa.KPIs.TotalChequeAdapter;
import com.product.sfa.KPIs.custimeduration.CustomerTimeDurationActivity;
import com.product.sfa.R;
import com.product.sfa.lmd.action_history.AHHomeActivity;
import com.product.sfa.lmd.kpi.Return.KPIReturnActivity;
import com.product.sfa.lmd.kpi.delivery.KpiDeliveryHeaderActivity;
import com.product.sfa.lmd.kpi.loadIn.KpiLoadInHeaderActivity;
import com.product.sfa.lmd.kpi.loadOut.KPILoadOutActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.WebViewActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderLMDTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.InvoiceHeaderLMDDeliveryTableAdapter;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.KPIGetLoadCountTag;
import static com.product.sfa.utils.volley.Constants.SelARCount;
import static com.product.sfa.utils.volley.Constants.SelARCountRequestKeys;
import static com.product.sfa.utils.volley.Constants.SelARCountTag;
import static com.product.sfa.utils.volley.Constants.SelSalesSummeryCount;
import static com.product.sfa.utils.volley.Constants.SelSalesSummeryCountKeys;
import static com.product.sfa.utils.volley.Constants.SelSalesSummeryCountTag;
import static com.product.sfa.utils.volley.Constants.selTimeDurationCount;
import static com.product.sfa.utils.volley.Constants.selTimeDurationCountKeys;
import static com.product.sfa.utils.volley.Constants.selTimeDurationCountTag;

public class LmdKpiActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private TextView tv_activity_title;
    RelativeLayout rl_title, rlBack,rl_load_in_report_parent,rl_delivery_report_parent,rl_load_out_report_parent,rl_return_report_parent;
    Animation fadeInAnimation;
    private RelativeLayout cv_action_history,cv_return;
    LanguageManager languageManager;
    TextView tv_load_out_return_value,tv_pending_return_value,tv_load_out_part_del_value, //load out
            tv_load_out_part_del_pending_value,
            tv_lo_bad_return_total_value,tv_load_out_bad_return_value,tv_load_out_bad_return_pending_value,
            tv_load_out_not_delivered_value,tv_load_out_not_delivered_pending_value,tv_load_out_not_processed_value,tv_load_out_not_procecssed_pending_value,
            tv_lo_good_return_total_value,tv_load_out_part_del_total_value,tv_load_out_not_delivered_total_value,tv_load_out_not_processed_delivered_total_value,
            tv_carry_forward_not_delivered_value,tv_carry_forward_not_processed_value;
    TextView tv_total_loadin_count,tv_completed_loadin_count,tv_loadin_pending_approval_count,//load in
            tv_loadin_not_processed_count,tv_loadin_rejected_count;
    TextView tv_delivery_total_loadin_count,tv_not_processed_delivered_count,tv_fully_delivered_count,tv_partially_delivered_count,
            tv_not_delivered_count,tv_lo_not_processed_delivered_count,tv_lo_not_delivered_count,tv_lo_partially_delivered_count; //delivery
    TextView tv_return_with_Inv,tv_return_withOut_Inv,tv_total_returns; //scheduled rtn

    String li_completed,li_not_processed,li_pending_approval,li_rejected,li_total_count; //load in counts
    String delivery_total_loadin_count,not_processed_delivered_count,fully_delivered_count,partially_delivered_count,not_delivered_count,lo_not_processed_delivered_count,lo_not_delivered_count,lo_partially_delivered_count; // delievred count
    String good_return_lo_count,good_return_pending_count,good_return_total_count,pd_lo_count,pd_pending_count,pd_total_count,nd_lo_count,nd_pending_count,
            nd_cf_count,np_cf_count,nd_total_count,np_lo_count,np_pending_count,np_total_amount,
            bad_return_lo_count,bad_return_pending_count,bad_return_total_count;
    String SchRtnWithInv,SchRtnWithInvCompleted,SchRtnWithoutInv,SchRtnWithoutInvCompleted,totSchRtnCompleted,totSchRtn,pendingSchRtnWithInv,pendingSchRtnWithoutInv;

    private TextView tv_total_cash_settlemnt, tv_total_collected_amt, tv_total_variance_Amt,
            tv_total_hard_cash_settlemnt, tv_hard_cash_collected_amt, tv_hard_cash_variance_Amt, tv_total_online_pay_cash_settlemnt,
            tv_online_pay_collected_amt, tv_online_pay_variance_Amt, tv_total_pos_cash_settlemnt, tv_pos_collected_amt, tv_pos_variance_Amt,
            tv_total_cheque_amt, tv_no_of_total_cheque, tv_nodata;  //Settlement

    private TextView tv_total_time_hr_value, tv_total_time_min_value, tv_start_day_value, tv_spend_time_customer_value;
    LinearLayout li_duration,li_view_timeline,li_timeline;  /// Time Duration UI
    private TextView tv_total_inv_amount, tv_no_of_invoice_hard_cash, tv_total_hard_cash, tv_total_pos_cash, tv_no_of_invoice_pos_cash,
            tv_total_online_pay_cash, tv_no_of_invoice_online_pay, tv_total_credit_cash, tv_no_of_invoice_credit_cash;
    RelativeLayout rl_total_invoice_payment_type;

    private TextView tv_no_of_total_ar,tv_total_ar_value,tv_ar_hard_cash_value,tv_no_of_ar_hard_cash,tv_total_pos_cash_ar_report,tv_no_of_ar_pos_cash,
            tv_total_online_pay_cash_ar_report,tv_no_of_ar_online_pay,tv_ar_cheque_value,tv_no_of_ar_cheque; //AR


    ProgressBar progressBar;
    private LogFile logFile;
    private PieChart pie_loadin_report,pie_delivery_report;
    private BarChart bar_load_out_report,bar_return_report;
    String frompage,customer_id;
    RecyclerView rv_cheque;
    private TotalChequeAdapter totalChequeAdapter;
    private ArrayList<ARCollectionHeaderDataModel> paymentList = new ArrayList<>();






    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
            InvoiceHeaderLMDTableAdapter.init(this);
            InvoiceHeaderLMDDeliveryTableAdapter.init(this);

            setContentView(R.layout.activity_kpi_lmd);
        cast();
        getIntentValues();
        initValuestoViews();
        listener();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    @Override
    protected void onResume() {
//        try{
        super.onResume();
        getLoadInCount();
        getDeliveryCount();
        getLoadOutCount();
        setUpSalesJobReport();
        getDashBoardARCount();

        getScheduledRtnCount();
        setUpTimeDurationReport();

        if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                settlementDetailPhpCall();
        }
        else {
                settlementDetailLocalData();
                chequeDetailLocalData();
        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }



    }
    private void getIntentValues() {
        if (getIntent().hasExtra("frompage")) {
            frompage = getIntent().getStringExtra("frompage");
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            throw new RuntimeException("No data has been send via intent");
        }
    }

    private void getScheduledRtnCount() {
//        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if(!frompage.equals("insideCustomer"))
            customer_id="";
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.KPIGetScheduledRtnCountPHP)
                    .setTag(Constants.KPIGetScheduledRtnCountTag)
                    .setListener(this)
                    .setKeys(Constants.KPIGetScheduledRtnCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }

    }
    //ArRecDetail
    private void getDashBoardARCount() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelARCount)
                    .setTag(SelARCountTag)
                    .setListener(this)
                    .setKeys(SelARCountRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void setUpSalesJobReport() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelSalesSummeryCount)
                    .setTag(SelSalesSummeryCountTag)
                    .setListener(this)
                    .setKeys(SelSalesSummeryCountKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    private void getDeliveryCount() {
        try{
        if(!frompage.equals("insideCustomer"))
            customer_id="";

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.KPIGetDeliveryCountPHP)
                    .setTag(Constants.KPIGetDeliveryCountTag)
                    .setListener(this)
                    .setKeys(Constants.KPIGetDeliveryCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getLoadInCount() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.KPIGetLoadInCountPHP)
                    .setTag(Constants.KPIGetLoadInCountTag)
                    .setListener(this)
                    .setKeys(Constants.KPIGetLoadInCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listener() {
        try{
        rlBack.setOnClickListener(v ->
                finish()
        );
        li_timeline.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    li_timeline.startAnimation(fadeInAnimation);
                    Intent intent = new Intent(LmdKpiActivity.this, WebViewActivity.class);
                    String  URL="http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA";
                    intent.putExtra("url", "http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA");
                    startActivity(intent);
                }
        });
        li_duration.setOnClickListener(v -> {
                li_duration.startAnimation(fadeInAnimation);

                Intent intent = new Intent(LmdKpiActivity.this, CustomerTimeDurationActivity.class);
                startActivity(intent);
            });
        cv_action_history.setOnClickListener(v -> {
            cv_action_history.startAnimation(fadeInAnimation);
            Intent intent;
//            if(LoginSharedPref.getRouteType().equals("DO"))
                intent = new Intent(LmdKpiActivity.this, AHHomeActivity.class);
//            else
//                intent = new Intent(LmdKpiActivity.this, ActionHistoryCustomerOperationDynamicActivity.class);
            startActivity(intent);

        });
        rl_load_in_report_parent.setOnClickListener(v -> {
            Intent intent = new Intent(LmdKpiActivity.this, KpiLoadInHeaderActivity.class);
            intent.putExtra("dispatch_li_completed", li_completed);
            intent.putExtra("dispatch_li_not_processed", li_not_processed);
            intent.putExtra("dispatch_li_pending_value", li_pending_approval);
            intent.putExtra("li_total_count", li_total_count);
            intent.putExtra("liRejected", li_rejected);
            startActivity(intent);
        });
        rl_load_out_report_parent.setOnClickListener(v -> {
            Intent intent = new Intent(LmdKpiActivity.this, KPILoadOutActivity.class);
            startActivity(intent);
        });
        cv_return.setOnClickListener(v -> {
            Intent intent = new Intent(LmdKpiActivity.this, KPIReturnActivity.class);
            intent.putExtra("frompage", frompage);
            intent.putExtra("customer_id", customer_id);


            startActivity(intent);
        });
        rl_return_report_parent.setOnClickListener(v -> {
            Intent intent = new Intent(LmdKpiActivity.this, KPIReturnActivity.class);
            intent.putExtra("frompage", frompage);
            intent.putExtra("customer_id", customer_id);


            startActivity(intent);
        });
        rl_delivery_report_parent.setOnClickListener(v -> {
            Intent intent = new Intent(LmdKpiActivity.this, KpiDeliveryHeaderActivity.class);
            intent.putExtra("delivery_total_loadin_count", delivery_total_loadin_count);
            intent.putExtra("not_processed_delivered_count", not_processed_delivered_count);
            intent.putExtra("fully_delivered_count", fully_delivered_count);
            intent.putExtra("partially_delivered_count", partially_delivered_count);
            intent.putExtra("not_delivered_count", not_delivered_count);
            intent.putExtra("lo_not_processed_delivered_count", lo_not_processed_delivered_count);
            intent.putExtra("lo_not_delivered_count", lo_not_delivered_count);
            intent.putExtra("lo_partially_delivered_count", lo_partially_delivered_count);
            intent.putExtra("frompage", frompage);
            intent.putExtra("customer_id", customer_id);
            startActivity(intent);

        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void cast() {
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        View abl_title_layout = findViewById(R.id.abl_title_layout);
        tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
        rl_title = abl_title_layout.findViewById(R.id.rl_title);
        rlBack = abl_title_layout.findViewById(R.id.rl_back);
        rl_load_in_report_parent =findViewById(R.id.rl_load_report_parent);
        rl_load_out_report_parent =findViewById(R.id.rl_load_out_report_parent);
        rl_delivery_report_parent =findViewById(R.id.rl_delivery_report_parent);
        rl_return_report_parent =findViewById(R.id.rl_return_report_parent);
        progressBar=new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);

        //layouts
        View first_row_card_layout = findViewById(R.id.first_row_card_layout);
        View rl_load_in_report_layout = findViewById(R.id.dispatch_report_layout);
        View rl_load_out = findViewById(R.id.load_out_layout);
        View rl_delivery_report_layout = findViewById(R.id.delivery_report_layout);
        View rl_return_report_layout = findViewById(R.id.return_report_layout);
        View settlement_report_layout = findViewById(R.id.settlement_report_layout);
        View time_duration_report_layout = findViewById(R.id.time_duration_layout);
        View total_invoice_report_layout = findViewById(R.id.total_invoice_report_layout);
        View rl_ar_report_layout = findViewById(R.id.ar_report_layout);



        //load out - layout views
        tv_load_out_part_del_value = rl_load_out.findViewById(R.id.tv_load_out_part_del_value);
        tv_load_out_part_del_pending_value = rl_load_out.findViewById(R.id.tv_load_out_part_del_pending_value);
        tv_load_out_not_delivered_value = rl_load_out.findViewById(R.id.tv_load_out_not_delivered_value);
        tv_load_out_not_delivered_pending_value = rl_load_out.findViewById(R.id.tv_load_out_not_delivered_pending_value);
        tv_carry_forward_not_delivered_value = rl_load_out.findViewById(R.id.tv_carry_forward_not_delivered_value);
        tv_load_out_not_processed_value = rl_load_out.findViewById(R.id.tv_load_out_not_processed_value);
        tv_load_out_not_procecssed_pending_value = rl_load_out.findViewById(R.id.tv_load_out_not_procecssed_value);
        tv_carry_forward_not_processed_value = rl_load_out.findViewById(R.id.tv_carry_forward_not_processed_value);
        tv_load_out_return_value = rl_load_out.findViewById(R.id.tv_load_out_good_return_value);
        tv_pending_return_value = rl_load_out.findViewById(R.id.tv_load_out_good_return_pending_value);
        tv_lo_good_return_total_value = rl_load_out.findViewById(R.id.tv_lo_good_return_total_value);
        tv_lo_bad_return_total_value = rl_load_out.findViewById(R.id.tv_lo_bad_return_total_value);
        tv_load_out_bad_return_value = rl_load_out.findViewById(R.id.tv_load_out_bad_return_value);
        tv_load_out_bad_return_pending_value = rl_load_out.findViewById(R.id.tv_load_out_bad_return_pending_value);
        tv_load_out_part_del_total_value = rl_load_out.findViewById(R.id.tv_load_out_part_del_total_value);
        tv_load_out_not_delivered_total_value = rl_load_out.findViewById(R.id.tv_load_out_not_delivered_total_value);
        tv_load_out_not_processed_delivered_total_value = rl_load_out.findViewById(R.id.tv_load_out_not_processed_delivered_total_value);
        bar_load_out_report = rl_load_out.findViewById(R.id.bar_load_out_report);
        // first row card views
        cv_action_history = first_row_card_layout.findViewById(R.id.cv_card_1);
        cv_return = first_row_card_layout.findViewById(R.id.cv_card_5);

        // load in - layout views
        tv_total_loadin_count = rl_load_in_report_layout.findViewById(R.id.tv_total_load_value);
        tv_completed_loadin_count = rl_load_in_report_layout.findViewById(R.id.tv_dispatch_li_completed_value);
        tv_loadin_pending_approval_count = rl_load_in_report_layout.findViewById(R.id.tv_dispatch_li_pending_value);
        tv_loadin_not_processed_count = rl_load_in_report_layout.findViewById(R.id.tv_li_not_processed_value);
        tv_loadin_rejected_count = rl_load_in_report_layout.findViewById(R.id.tv_load_li_rejected_value);
        pie_loadin_report = rl_load_in_report_layout.findViewById(R.id.pie_load_report);

        //delivery - layout views
        tv_delivery_total_loadin_count = rl_delivery_report_layout.findViewById(R.id.tv_total_load_in_value);
        tv_not_processed_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_not_processed_value);
        tv_fully_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_delivery_fully_value);
        tv_partially_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_delivery_partial_value);
        tv_not_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_delivery_not_value);
        tv_lo_not_processed_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_LO_nt_processed_value);
        tv_lo_not_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_delivery_load_out_not_del_value);
        tv_lo_partially_delivered_count = rl_delivery_report_layout.findViewById(R.id.tv_LO_partially_delivered_value);
        pie_delivery_report = rl_delivery_report_layout.findViewById(R.id.pie_delivery_report);

        //Scheduled rtn layout views
        tv_total_returns = rl_return_report_layout.findViewById(R.id.tv_total_count_value);
        tv_return_with_Inv = rl_return_report_layout.findViewById(R.id.tv_return_good_return_value);
        tv_return_withOut_Inv = rl_return_report_layout.findViewById(R.id.tv_return_bad_return);
        bar_return_report = rl_return_report_layout.findViewById(R.id.bar_return_report);

        //settlement
        tv_total_cash_settlemnt = settlement_report_layout.findViewById(R.id.tv_total_cash_settlemnt);
        tv_total_collected_amt = settlement_report_layout.findViewById(R.id.tv_total_collected_amt);
        tv_total_variance_Amt = settlement_report_layout.findViewById(R.id.tv_total_variance_Amt);
        tv_total_hard_cash_settlemnt = settlement_report_layout.findViewById(R.id.tv_total_hard_cash_settlemnt);
        tv_hard_cash_collected_amt = settlement_report_layout.findViewById(R.id.tv_hard_cash_collected_amt);
        tv_hard_cash_variance_Amt = settlement_report_layout.findViewById(R.id.tv_hard_cash_variance_Amt);
        tv_total_online_pay_cash_settlemnt = settlement_report_layout.findViewById(R.id.tv_total_online_pay_cash_settlemnt);
        tv_online_pay_collected_amt = settlement_report_layout.findViewById(R.id.tv_online_pay_collected_amt);
        tv_online_pay_variance_Amt = settlement_report_layout.findViewById(R.id.tv_online_pay_variance_Amt);
        tv_total_pos_cash_settlemnt = settlement_report_layout.findViewById(R.id.tv_total_pos_cash_settlemnt);
        tv_pos_collected_amt = settlement_report_layout.findViewById(R.id.tv_pos_collected_amt);
        tv_pos_variance_Amt = settlement_report_layout.findViewById(R.id.tv_pos_variance_Amt);
        tv_total_cheque_amt = settlement_report_layout.findViewById(R.id.tv_total_cheque_amt);
        tv_no_of_total_cheque = settlement_report_layout.findViewById(R.id.tv_no_of_total_cheque);
        rv_cheque = settlement_report_layout.findViewById(R.id.rv_cheque);
        tv_nodata = settlement_report_layout.findViewById(R.id.tv_nodata);

        /// Time Duration UI cast
        tv_total_time_hr_value = time_duration_report_layout.findViewById(R.id.tv_total_time_hr_value);
        tv_total_time_min_value = time_duration_report_layout.findViewById(R.id.tv_total_time_min_value);
        tv_start_day_value = time_duration_report_layout.findViewById(R.id.tv_start_day_value);
        tv_spend_time_customer_value = time_duration_report_layout.findViewById(R.id.tv_spend_time_customer_value);
        li_timeline = time_duration_report_layout.findViewById(R.id.li_timeline);
        li_duration = time_duration_report_layout.findViewById(R.id.li_duration);
        li_view_timeline = time_duration_report_layout.findViewById(R.id.ll_view_timeline);

        ///Total Invoice UI
        tv_total_inv_amount = total_invoice_report_layout.findViewById(R.id.tv_total_inv_amount);
        tv_no_of_invoice_hard_cash = total_invoice_report_layout.findViewById(R.id.tv_no_of_invoice_hard_cash);
        tv_total_hard_cash = total_invoice_report_layout.findViewById(R.id.tv_total_hard_cash);
        tv_total_pos_cash = total_invoice_report_layout.findViewById(R.id.tv_total_pos_cash);
        tv_no_of_invoice_pos_cash = total_invoice_report_layout.findViewById(R.id.tv_no_of_invoice_pos_cash);
        tv_total_online_pay_cash = total_invoice_report_layout.findViewById(R.id.tv_total_online_pay_cash);
        tv_no_of_invoice_online_pay = total_invoice_report_layout.findViewById(R.id.tv_no_of_invoice_online_pay);
        tv_total_credit_cash = total_invoice_report_layout.findViewById(R.id.tv_total_credit_cash);
        tv_no_of_invoice_credit_cash = total_invoice_report_layout.findViewById(R.id.tv_no_of_invoice_credit_cash);
        rl_total_invoice_payment_type = total_invoice_report_layout.findViewById(R.id.rl_total_invoice_payment_type);

        //AR data
        tv_no_of_total_ar = rl_ar_report_layout.findViewById(R.id.tv_no_of_total_ar);
        tv_total_ar_value = rl_ar_report_layout.findViewById(R.id.tv_total_ar_value);
        tv_ar_hard_cash_value = rl_ar_report_layout.findViewById(R.id.tv_ar_hard_cash_value);
        tv_no_of_ar_hard_cash = rl_ar_report_layout.findViewById(R.id.tv_no_of_ar_hard_cash);
        tv_total_pos_cash_ar_report = rl_ar_report_layout.findViewById(R.id.tv_total_pos_cash_ar_report);
        tv_no_of_ar_pos_cash = rl_ar_report_layout.findViewById(R.id.tv_no_of_ar_pos_cash);
        tv_total_online_pay_cash_ar_report = rl_ar_report_layout.findViewById(R.id.tv_total_online_pay_cash_ar_report);
        tv_no_of_ar_online_pay = rl_ar_report_layout.findViewById(R.id.tv_no_of_ar_online_pay);
        tv_ar_cheque_value = rl_ar_report_layout.findViewById(R.id.tv_ar_cheque_value);
        tv_no_of_ar_cheque = rl_ar_report_layout.findViewById(R.id.tv_no_of_ar_cheque);

        languageManager = new LanguageManager(this);
    }

    private void initValuestoViews() {
            String name;
            if(languageManager.getLang().equals("en"))
                name= CustomerTransactionMasterTableAdapter.getTRN_NameFromId("11");
            else
                name= CustomerTransactionMasterTableAdapter.getArabicTRN_NameFromId("11");
            tv_activity_title.setText(name);

    }
    private void initCustomerRecyclerView() {
        rv_cheque.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        totalChequeAdapter = new TotalChequeAdapter(this, paymentList);
        rv_cheque.setAdapter(totalChequeAdapter);
    }

    private void getLoadOutCount() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.KPIGetLoadCountPHP)
                    .setTag(KPIGetLoadCountTag)
                    .setListener(this)
                    .setKeys(Constants.KPIGetLoadCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void settlementDetailPhpCall() {
        progressBar.setCancelable(false);
        // progressBar.show();
        String routeID = LoginSharedPref.getRouteId();
        String udpID = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.SettlementKpiPHP)
                    .setKeys(Constants.SettlementKpiRequestKeys)
                    .setValues(new String[]{routeID, udpID, datakey})
                    .setTag(Constants.SettlementKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            settlementDetailLocalData();
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void settlementDetailLocalData() {
        String totalHcAmount = InvoiceHeaderLMDDeliveryTableAdapter.getTotalHcAmount();
        tv_total_hard_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalHcAmount)));
        String totalPOSAmount = InvoiceHeaderLMDDeliveryTableAdapter.getTotalPOSAmount();
        tv_total_pos_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalPOSAmount)));
        String totalOPAmount = InvoiceHeaderLMDDeliveryTableAdapter.getTotalOPAmount();
        tv_total_online_pay_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalOPAmount)));
        Double totalCash = Double.parseDouble(totalHcAmount) + Double.parseDouble(totalPOSAmount) + Double.parseDouble(totalOPAmount);
        tv_total_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCash));

    }

    private void chequeDetailPhpCall() {
        progressBar.setCancelable(false);
        //progressBar.show();
        String udpID = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.ChequeDetailsKpiPHP)
                    .setKeys(Constants.ChequeDetailsKpiRequestKeys)
                    .setValues(new String[]{udpID, datakey})
                    .setTag(Constants.ChequeDetailsKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            chequeDetailLocalData();
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void chequeDetailLocalData() {
        try {


            paymentList.clear();
            paymentList.addAll(ARCollectionHeaderTableAdapter.getAllCollectionChequeDetailsKpiData());
            totalChequeAdapter.notifyDataSetChanged();

            if (paymentList.size() > 0) {
                tv_nodata.setVisibility(View.GONE);
            } else {
                tv_nodata.setVisibility(View.VISIBLE);
            }

            int totalChequeCount = ARCollectionHeaderTableAdapter.getTotalChequeCount();
            tv_no_of_total_cheque.setText(String.valueOf(totalChequeCount));

            float totalChequeAmount = ARCollectionHeaderTableAdapter.getTotalChequeAmount();
            tv_total_cheque_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalChequeAmount));
        }
        catch (Exception ex)
        {

        }

    }
    private void setUpTimeDurationReport() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + selTimeDurationCount)
                    .setTag(selTimeDurationCountTag)
                    .setListener(this)
                    .setKeys(selTimeDurationCountKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        try{
        switch (String.valueOf(tag)) {
            case KPIGetLoadCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.KPIGetLoadCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        good_return_lo_count = res[i][6]; // good return
                        good_return_pending_count=res[i][8];
                        good_return_total_count=String.valueOf(Integer.parseInt(res[i][6]) + Integer.parseInt(res[i][8]));

                        bad_return_lo_count = res[i][7]; // bad return
                        bad_return_pending_count=res[i][9];
                        bad_return_total_count=String.valueOf(Integer.parseInt(res[i][7]) + Integer.parseInt(res[i][9]));

                        pd_lo_count=res[i][4]; //partial delivery
                        pd_pending_count=res[i][5];
                        pd_total_count=String.valueOf(Integer.parseInt(res[i][4])+Integer.parseInt(res[i][5]));

                        nd_lo_count=res[i][2];  //not delivered
                        nd_pending_count=res[i][3];
                        nd_cf_count=res[i][10];
                        nd_total_count=String.valueOf(Integer.parseInt(res[i][2])+Integer.parseInt(res[i][3])+Integer.parseInt(res[i][10]));

                        np_lo_count=res[i][0];  //not processed
                        np_pending_count=res[i][1];
                        np_cf_count=res[i][11];
                        np_total_amount=String.valueOf(Integer.parseInt(res[i][0])+Integer.parseInt(res[i][1])+Integer.parseInt(res[i][11]));

                        setUpLoadOutBarchart();


                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
            case Constants.KPIGetLoadInCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.KPIGetLoadInCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        li_completed=res[i][3];
                        li_not_processed=res[i][0];
                        li_pending_approval=res[i][1];
                        li_rejected=res[i][2];
                        li_total_count=res[i][4];

                        setUpLoadInReport();

                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
            case Constants.KPIGetDeliveryCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.KPIGetDeliveryCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        fully_delivered_count=res[i][3];
                        lo_not_delivered_count=res[i][0];
                        lo_not_processed_delivered_count=res[i][1];
                        partially_delivered_count=res[i][2];
                        not_processed_delivered_count=res[i][4];
                        not_delivered_count=res[i][5];
                        delivery_total_loadin_count=res[i][6];
                        lo_partially_delivered_count=res[i][7];

                        setUpDeliveryBarChartOnline();
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
            case Constants.KPIGetScheduledRtnCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.KPIGetScheduledRtnCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        SchRtnWithInv=res[i][0];
                        SchRtnWithInvCompleted=res[i][1];
                        SchRtnWithoutInv=res[i][2];
                        SchRtnWithoutInvCompleted=res[i][3];
                        totSchRtn=res[i][4];
                        totSchRtnCompleted=res[i][5];

                         pendingSchRtnWithInv=String.valueOf(Integer.parseInt(res[i][0])-Integer.parseInt(res[i][1]));
                         pendingSchRtnWithoutInv=String.valueOf(Integer.parseInt(res[i][2])-Integer.parseInt(res[i][3]));

                        setUpReturnBarchart();
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
            case Constants.SettlementKpiTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
                else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SettlementKpiJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        double total = 0.00;
                        double totalCollected = 0.00;
                        double totalVariance = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            if (res[i][3].equals("HC")) {
                                tv_hard_cash_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][0]))));
                                if (res[i][1].equals("") || res[i][1].equals("0")) {
                                    tv_hard_cash_variance_Amt.setText("0.00");
                                } else {
                                    tv_hard_cash_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                }
                                tv_total_hard_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
//
                            } else if (res[i][3].equals("OP")) {
                                tv_online_pay_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][0]))));
                                if (res[i][1].equals("") || res[i][1].equals("0")) {
                                    tv_online_pay_variance_Amt.setText("0.00");
                                } else {
                                    tv_online_pay_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                }
                                tv_total_online_pay_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                            } else if (res[i][3].equals("POS")) {
                                tv_pos_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][0]))));
                                if (res[i][1].equals("") || res[i][1].equals("0")) {
                                    tv_pos_variance_Amt.setText("0.00");
                                } else {
                                    tv_pos_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                                }
                                tv_total_pos_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                            }

                            total = total + Double.valueOf(res[i][2]);
                            totalCollected = totalCollected + Double.valueOf(res[i][0]);
                            if (res[i][1].equals("") || res[i][1].equals("0")) {
                                totalVariance = 0.00;
                                tv_total_variance_Amt.setText("0.00");

                            } else {
                                totalVariance = totalVariance + Double.valueOf(res[i][1]);
                                tv_total_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalVariance));
                            }
                            tv_total_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCollected));
                            tv_total_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                        }

                        if (StartEndDayProcessSharedPref.getIsSettlementDone()) {

                            chequeDetailPhpCall();
                        }
                        else {

                            chequeDetailLocalData();
                        }

                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
            case Constants.ChequeDetailsKpiTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tv_nodata.setVisibility(View.VISIBLE);
                }
                else {
                    tv_nodata.setVisibility(View.GONE);

                    Double chqT = 0.0;

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ChequeDetailsKpiJson,
                            Constants.JSON_ARRAY_RESULT);
                    paymentList.clear();
                    for (int i = 0; i < res.length; i++) {
                        ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                        model.setChequeNo(res[i][0]);
                        model.setTotalCollectedAmount(res[i][1]);
                        model.setChequeDate(res[i][2]);
                        model.setBankName(res[i][3]);

                        paymentList.add(model);
                        chqT = chqT + Double.parseDouble(res[i][1]);
                    }
                    tv_total_cheque_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chqT));
                    tv_no_of_total_cheque.setText(String.valueOf(paymentList.size()));
                    totalChequeAdapter.notifyDataSetChanged();

                }
                break;
            }
            case Constants.selTimeDurationCountTag: {
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.selTimeDurationCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    Log.d("VolleyResponse", "Response: " + response);


                    tv_total_time_hr_value.setText(res[0][0]);
                    tv_start_day_value.setText(res[0][1]);
                    tv_spend_time_customer_value.setText(res[0][2]);
                }
                break;
            }
            case Constants.SelSalesSummeryCountTag: {
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelSalesSummeryCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    Log.d("VolleyResponse", "Response: " + response);
//                    TotInvoiceAmt=res[0][1];
//                    TotHardCashAmt=res[0][10];
//                    TotPOSAmt=res[0][11];
//                    TotOnlinePayAmt=res[0][12];
//                    TotCreditAmt=res[0][13];
//                    InvoiceHCCount=res[0][6];
//                    InvoiceOnlinePayCount=res[0][8];
//                    InvoicePOSCount=res[0][7];
//                    InvoiceCreditCount=res[0][9];
//
//                    tv_sales_total_invoice_value.setText(res[0][0]);
                    tv_total_inv_amount.setText(res[0][1]);
//                    tv_sales_value.setText(res[0][2]);
//                    tv_sales_good_return_value.setText(res[0][3]);
//                    tv_sales_bad_return_value.setText(res[0][4]);
//                    tv_sales_free_cost_value.setText(res[0][5]);
                    tv_no_of_invoice_hard_cash.setText(res[0][6]);
                    tv_no_of_invoice_pos_cash.setText(res[0][7]);
                    tv_no_of_invoice_online_pay.setText(res[0][8]);
                    tv_no_of_invoice_credit_cash.setText(res[0][9]);
                    tv_total_hard_cash.setText(res[0][10]);
                    tv_total_pos_cash.setText(res[0][11]);
                    tv_total_online_pay_cash.setText(res[0][12]);
                    tv_total_credit_cash.setText(res[0][13]);

//                    salesCount=Integer.parseInt(res[0][2]);
//                    goodReturnCount=Integer.parseInt(res[0][3]);
//                    badReturnCount=Integer.parseInt(res[0][4]);
//                    freeCount=Integer.parseInt(res[0][5]);

                }

//                drawSalesSummaryReport();
                break;

            }
            case Constants.SelARCountTag:{
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelARCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    Log.d("VolleyResponse", "Response: " + response);
                    tv_ar_hard_cash_value.setText(res[0][0]);
                    tv_total_pos_cash_ar_report.setText(res[0][1]);
                    tv_total_online_pay_cash_ar_report.setText(res[0][2]);
                    tv_ar_cheque_value.setText(res[0][3]);
                    tv_no_of_total_ar.setText(res[0][4]);
                    tv_total_ar_value.setText(res[0][5]);
                    tv_no_of_ar_hard_cash.setText(res[0][6]);
                    tv_no_of_ar_online_pay.setText(res[0][7]);
                    tv_no_of_ar_pos_cash.setText(res[0][8]);
                    tv_no_of_ar_cheque.setText(res[0][9]);
                }
//                setPieArChartReport();
                break;

            }


        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
//        }

    }

    private void setUpReturnBarchart() {

        int goodReturn = Integer.parseInt(SchRtnWithInv);
        int badReturn = Integer.parseInt(SchRtnWithoutInv);

        tv_total_returns.setText(totSchRtnCompleted+"/"+totSchRtn);
        tv_return_with_Inv.setText(SchRtnWithInvCompleted+"/"+SchRtnWithInv);
        tv_return_withOut_Inv.setText(SchRtnWithoutInvCompleted+"/"+SchRtnWithoutInv);
//
//        if (goodReturn > 0 && badReturn > 0) {
//            ArrayList<BarEntry> entries = new ArrayList<>();
//            entries.add(new BarEntry(0f, goodReturn));
//            entries.add(new BarEntry(1f, badReturn));
//            String[] labels = {"WithI",
//                    "WoutI"};
//            drawBarchart(labels, entries, bar_return_report, "",
//                    getResources().getIntArray(R.array.return_colors));
//        } else if (goodReturn > 0 && badReturn == 0) {
//            ArrayList<BarEntry> entries = new ArrayList<>();
//            entries.add(new BarEntry(0f, goodReturn));
//            String[] labels = {"WithI"};
//            drawBarchart(labels, entries, bar_return_report, "",
//                    getResources().getIntArray(R.array.return_colors_red_only));
//        } else if (goodReturn == 0 && badReturn > 0) {
//            ArrayList<BarEntry> entries = new ArrayList<>();
//            entries.add(new BarEntry(1f, badReturn));
//            String[] labels = {"WoutI"};
//            drawBarchart(labels, entries, bar_return_report, "",
//                    getResources().getIntArray(R.array.return_colors_green_only));
//        }
//
//
//        bar_return_report.invalidate();

        ArrayList<BarEntry> values = new ArrayList<>();

        float withInvCompleted = Float.parseFloat(SchRtnWithInvCompleted);
        float withInvPending = Float.parseFloat(pendingSchRtnWithInv);
        float withoutInvCompleted = Float.parseFloat(SchRtnWithoutInvCompleted);
        float withoutInvPending = Float.parseFloat(pendingSchRtnWithoutInv);

        // ✅ Bars start at 0 and 1
        values.add(new BarEntry(0, new float[]{withInvPending, withInvCompleted}));
        values.add(new BarEntry(1, new float[]{withoutInvPending, withoutInvCompleted}));

        BarDataSet set1 = new BarDataSet(values, "");
        set1.setColors(new int[]{
                Color.parseColor("#D32F2F"), // dark red (completed)
                Color.parseColor("#f56764"), // light red (pending)
                 Color.parseColor("#388E3C"), // dark green (completed)
                Color.parseColor("#A5D6A7"), // light green (Pending)
        });
        set1.setStackLabels(new String[]{"Pending", "Completed"});
        set1.setValueTextColor(Color.BLACK);
        set1.setValueTextSize(12f);
        set1.setValueFormatter(new MyValueFormatter()); // Optional custom formatting

        BarData data = new BarData(set1);
        data.setBarWidth(0.4f);

        bar_return_report.setData(data);

        // ✅ Axis and label formatting
        String[] labels = new String[]{"WI", "WO"};
        XAxis xAxis = bar_return_report.getXAxis();
        xAxis.setGranularity(1f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(12f);

        YAxis leftAxis = bar_return_report.getAxisLeft();
        leftAxis.setAxisMinimum(0f);
        leftAxis.setGranularity(1f);
        leftAxis.setDrawGridLines(true);

        bar_return_report.getAxisRight().setEnabled(false);

        bar_return_report.getDescription().setEnabled(false);
        bar_return_report.getLegend().setEnabled(false); // custom legend on layout

        bar_return_report.animateY(1000);
        bar_return_report.setFitBars(true);
        bar_return_report.invalidate();

    }

    private void setUpLoadOutBarchart() {

        /**
         * Since this chart is a grouped bar chart,
         * drawBarchart function cannot be used, this chart will be
         * manually be drawn
         */

        tv_load_out_not_processed_value.setText(np_lo_count);
        tv_load_out_not_procecssed_pending_value.setText(np_pending_count);
        tv_load_out_not_processed_delivered_total_value.setText(np_total_amount);
        tv_carry_forward_not_processed_value.setText(np_cf_count);

        tv_load_out_not_delivered_value.setText(nd_lo_count);
        tv_load_out_not_delivered_pending_value.setText(nd_pending_count);
        tv_load_out_not_delivered_total_value.setText(nd_total_count);
        tv_carry_forward_not_delivered_value.setText(nd_cf_count);

        tv_load_out_part_del_value.setText(pd_lo_count);
        tv_load_out_part_del_pending_value.setText(pd_pending_count);
        tv_load_out_part_del_total_value.setText(pd_total_count);

        tv_load_out_return_value.setText(good_return_lo_count);
        tv_pending_return_value.setText(good_return_pending_count);
        tv_lo_good_return_total_value.setText(good_return_total_count);

        tv_lo_bad_return_total_value.setText(bad_return_total_count);
        tv_load_out_bad_return_value.setText(bad_return_lo_count);
        tv_load_out_bad_return_pending_value.setText(bad_return_pending_count);



        ArrayList<BarEntry> values = new ArrayList<>();


        values.add(new BarEntry(1,
                new float[]{Float.parseFloat(np_lo_count),
                        Float.parseFloat(np_pending_count),Float.parseFloat(np_cf_count)},
                getResources().getDrawable(R.drawable.add_plus_green)));
        values.add(new BarEntry(2,
                new float[]{Float.parseFloat(good_return_lo_count),
                        Float.parseFloat(good_return_pending_count),0f},
                getResources().getDrawable(R.drawable.add_plus_green)));
        values.add(new BarEntry(3,
                new float[]{Float.parseFloat(bad_return_lo_count),
                        Float.parseFloat(bad_return_pending_count),0f},
                getResources().getDrawable(R.drawable.add_plus_green)));

        values.add(new BarEntry(4,
                new float[]{Float.parseFloat(pd_lo_count),
                        Float.parseFloat(pd_pending_count),0f},
                getResources().getDrawable(R.drawable.add_plus_green)));
        values.add(new BarEntry(5,
                new float[]{Float.parseFloat(nd_lo_count),
                        Float.parseFloat(nd_pending_count),Float.parseFloat(nd_cf_count)},
                getResources().getDrawable(R.drawable.add_plus_green)));


        BarDataSet set1;

        if (bar_load_out_report.getData() != null &&
                bar_load_out_report.getData().getDataSetCount() > 0) {
            set1 = (BarDataSet) bar_load_out_report.getData().getDataSetByIndex(0);
            set1.setValues(values);
            bar_load_out_report.getData().notifyDataChanged();
            bar_load_out_report.notifyDataSetChanged();
        } else {
            set1 = new BarDataSet(values, "");
            set1.setDrawIcons(false);
            set1.setColors(getResources().getIntArray(R.array.load_out_colors));
            set1.setStackLabels(new String[]{"Load Out","CF","Pending"});

            ArrayList<IBarDataSet> dataSets = new ArrayList<>();
            dataSets.add(set1);

            BarData data = new BarData(dataSets);
            data.setValueFormatter(new MyValueFormatter());
            // data.setValueFormatter(new MyValueFormatter());
            data.setValueTextColor(Color.WHITE);

            bar_load_out_report.setData(data);
        }

        String[] labels = new String[]{"", "NP","GR", "BR", "PD", "ND"};
        Legend legend = bar_load_out_report.getLegend();
        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);
        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        legend.setDrawInside(false);

        List<LegendEntry> legenedEntries = new ArrayList<>();

        legend.setCustom(legenedEntries);

        legend.setYOffset(2f);
        legend.setXOffset(2f);
        legend.setYEntrySpace(0f);
        legend.setTextSize(5f);

        XAxis xAxis = bar_load_out_report.getXAxis();
        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);
        xAxis.setDrawGridLines(false);
        xAxis.setTextSize(9f);

        xAxis.setPosition(XAxis.XAxisPosition.TOP);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));

        bar_load_out_report.getDescription().setEnabled(false);
        bar_load_out_report.setFitBars(true);
        bar_load_out_report.invalidate();
    }


    private void setUpDeliveryBarChartOnline() {
        tv_delivery_total_loadin_count.setText(delivery_total_loadin_count);
        tv_not_processed_delivered_count.setText(not_processed_delivered_count);
        tv_fully_delivered_count.setText(fully_delivered_count);
        tv_partially_delivered_count.setText(partially_delivered_count);
        tv_not_delivered_count.setText(not_delivered_count);
        tv_lo_not_processed_delivered_count.setText(lo_not_processed_delivered_count);
        tv_lo_not_delivered_count.setText(lo_not_delivered_count);
        tv_lo_partially_delivered_count.setText(lo_partially_delivered_count);


        int fullyDel = Integer.parseInt(fully_delivered_count);// green_two
        int partialDel = Integer.parseInt(partially_delivered_count);// yellow_one
        int notDel = Integer.parseInt(not_delivered_count);//red_three
        int notProcessed = Integer.parseInt(not_processed_delivered_count);//green1
        int loadOutNotDelTotal = Integer.parseInt(lo_not_delivered_count);//blue_two
        int loadOutNotProcessedTotal = Integer.parseInt(lo_not_processed_delivered_count);//green2
        int loadOutPartiallyDeliveredTotal = Integer.parseInt(lo_partially_delivered_count);//green2


        ArrayList<PieEntry> entries = new ArrayList<>();

        if (fullyDel > 0)
            entries.add(new PieEntry(fullyDel, ""));
        if (partialDel > 0)
            entries.add(new PieEntry(partialDel, ""));
        if (notDel > 0)
            entries.add(new PieEntry(notDel, ""));
        if (loadOutNotDelTotal > 0)
            entries.add(new PieEntry(loadOutNotDelTotal, ""));
        if (notProcessed > 0)
            entries.add(new PieEntry(notProcessed, ""));
        if (loadOutNotProcessedTotal > 0)
            entries.add(new PieEntry(loadOutNotProcessedTotal, ""));
        if (loadOutPartiallyDeliveredTotal > 0)
            entries.add(new PieEntry(loadOutPartiallyDeliveredTotal, ""));

        if (!entries.isEmpty()) {
            drawPieChart(entries, pie_delivery_report, "",
                    getResources().getIntArray(R.array.delivery_colors_extended));
        }
        String[] labels = {
                "Fully \nDelivered",
                "Partially \nDelivered",
                "Not \nDelivered",
                "LO- Not \nDelivered",
                "Not \nProcessed",
                "LO- Not \nProcessed",
                "LO- Partially \nDelivered"
        };


        pie_delivery_report.invalidate();
    }

    private void setUpLoadInReport() {

        tv_loadin_not_processed_count.setText(li_not_processed);
        tv_loadin_pending_approval_count.setText(li_pending_approval);
        tv_loadin_rejected_count.setText(li_rejected);
        tv_completed_loadin_count.setText(li_completed);
        tv_total_loadin_count.setText(li_total_count);

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colorss));
        } else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) > 0) {

            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_yrr));
        } else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_grr));
        } else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_gyy));
        } else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_re));
        } else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_g));
        } else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_y));
        } else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_r));
        } else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_reject));
        }else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_CP));
        } else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_CNP));
        }else if (Integer.parseInt(li_completed) > 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_completed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_CREe));
        }else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_PNP));
        }else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) > 0 &&
                Integer.parseInt(li_not_processed) == 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_pending_approval), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_PREJj));
        }else if (Integer.parseInt(li_completed) == 0 && Integer.parseInt(li_pending_approval) == 0 &&
                Integer.parseInt(li_not_processed) > 0 && Integer.parseInt(li_rejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(li_not_processed), ""));
            entries.add(new PieEntry(Integer.parseInt(li_rejected), ""));
            drawPieChart(entries, pie_loadin_report, "",
                    getResources().getIntArray(R.array.load_colors_NPREJj));
        }
        pie_loadin_report.invalidate();
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == KPIGetLoadCountTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
        if (tag == Constants.KPIGetLoadInCountTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.KPIGetLoadInCountTag, null);
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.KPIGetLoadInCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.KPIGetDeliveryCountTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.KPIGetDeliveryCountTag, null);
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.KPIGetDeliveryCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.KPIGetScheduledRtnCountTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.KPIGetScheduledRtnCountTag, null);
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.KPIGetScheduledRtnCountPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.selTimeDurationCountTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.selTimeDurationCountTag, null);
            if (logFile != null) {
                logFile.generateHeadLineLog(Constants.selTimeDurationCount);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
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

    /**
     * @param entries,   values of each x axis labels,
     *                   Y axis labels will be displayed depending on the max values in the entries,
     *                   Entries should integer values
     * @param pieChart,  the respective barchart
     * @param chartName, Name of chart
     */
    private void drawPieChart(ArrayList<PieEntry> entries,
                              PieChart pieChart, String chartName, int[] colorArray) {


        PieDataSet pieDataSet = new PieDataSet(entries, chartName);

        PieData data = new PieData(pieDataSet);
        pieChart.setData(data); // set the data and list of labels into chart
        pieChart.getDescription().setText("");  // set the description
        pieDataSet.setColors(colorArray);
        pieChart.getLegend().setEnabled(false);
        data.setValueTextColor(Color.BLACK);
        data.setValueTextSize(15f);

        data.setValueFormatter(new IntegerValueFormatter());
        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);

    }
    /**
     * @param labels,    X axis labels, graph x axis names
     * @param entries,   values of each x axis labels,
     *                   Y axis labels will be displayed depending on the max values in the entries,
     *                   Entries should integer values
     * @param barChart,  the respective barchart
     * @param chartName, Name of chart
     */
    private void drawBarchart(String[] labels, ArrayList<BarEntry> entries,
                              BarChart barChart, String chartName, int[] colorArray) {


        BarDataSet bardataset = new BarDataSet(entries, chartName);

        BarData data = new BarData(bardataset);
        data.setValueFormatter(new MyValueFormatter());
        barChart.setData(data); // set the data and list of labels into chart
        barChart.getDescription().setText("");  // set the description
        bardataset.setColors(colorArray);

        barChart.getLegend().setEnabled(false);


    }
}