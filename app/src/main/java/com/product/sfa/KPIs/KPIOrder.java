package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.product.sfa.ActionHistoryHomeDynamic.ActionHistoryCustomerOperationDynamicActivity;
import com.product.sfa.KPIs.ActualVisit.ActualVisitActivity;
import com.product.sfa.KPIs.JourneyPlan.JourneyPlanActivity;
import com.product.sfa.KPIs.Orders.OrderKPIActivity;
import com.product.sfa.KPIs.PlannedVisits.PlanningVisitActivity;
import com.product.sfa.KPIs.PromotionNormal.PromotionActivity;
import com.product.sfa.KPIs.SpecialPricing.KPISpecialPricingActivity;
import com.product.sfa.KPIs.TargetNdGoals.TargetAndGoalsActivity;
import com.product.sfa.KPIs.custimeduration.CustomerTimeDurationActivity;
import com.product.sfa.KPIs.orderstatus.OrderStatusHeaderActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.targetandgoals.TargetAndGoalsActivityNew;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.WebViewActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

public class KPIOrder extends AppCompatActivity implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    public ProgressBar progressBar;
    String liNotProcessed, liCompleted, liPending, liCount, dayTarget,
            dayTargetAchieved, monthTarget, monthTargetAchieved, liRejected;
    LinearLayout li_timeline;
    LinearLayout ll_sales, ll_good_return, ll_bad_return, ll_foc,li_total_invoice_summary;
    LinearLayout li_ar;
    LinearLayout li_advance;
    RecyclerView rv_cheque;
    
    private RelativeLayout rl_title, rlBack;
    private TextView tv_activity_title;

    /// Parent Relative Layout
    private RelativeLayout rl_action_history, rl_order_report_parent, rl_settlement_report_parent, rl_target_goals;

    /// Card Layout
    private CardView cv_action_history, cv_target_goals, cv_journey_plan, cv_Route_deliveries,cv_Standardprice,cv_Stampedcopy, cv_Merchandising,cv_Outstanding,cv_Special_pricing,cv_Order_status,cv_Promotions;
    private ImageView iv_action_history, iv_target_goals, iv_journey_plan;
    private TextView tv_title_card_1, tv_title_card_2, tv_title_card_3;

    // Customer Visit UIs
    // Scheduled Section
    private TextView tv_total_scheduled_visit_value, tv_scheduled_prod_visit_value, tv_scheduled_non_prod_visit_value;
    private PieChart pie_sch_visit_report;
    // Visit Section
    private TextView tv_total_visit_value, tv_unscheduled_non_prod_visit_value, tv_unscheduled_prod_visit_value;
    RelativeLayout rl_planned_visits, rl_actual_visits;
    LinearLayout ll_visit_layout;
    private PieChart pie_visit_report;

//     Productive Visit UI
    private PieChart pie_prod_visit_report;
    private TextView tv_total_product_value, tv_prod_scheduled_prod_visit_value,
            tv_prod_unscheduled_prod_visit_value;
    private TextView tv_total_non_productive_visit, tv_non_prod_scheduled_prod_visit_value,
            tv_non_prod_unscheduled_prod_visit_value;
    RelativeLayout rl_total_productive_visit, rl_total_non_productive_visit,rlMerchandisingDashboard;


    /// Target And Goals Report UI
    private CombinedChart combinedChart_target_report;
    TextView tvCombChartLabel;
    SwitchCompat swTargetReport;
    String[] xLabelM;
    String[] xLabelD;
    String[] yLabel = {};
    ArrayList<Entry> combLineEntriesM = new ArrayList<>();
    ArrayList<Entry> combLineEntriesD = new ArrayList<>();
    ArrayList<BarEntry> combBarEntriesM = new ArrayList<>();
    ArrayList<BarEntry> combBarEntriesD = new ArrayList<>();

    private TextView tv_view_target_goal_report;
    private PieChart pie_daily_target_report;
    private PieChart pie_monthly_report;
    LinearLayout ll_dispatch_total,li_on_call_layout;

    /// Order Report UI
    private TextView tv_order_count;
    private RelativeLayout rl_orders;

    /// Order Request UI
    private TextView  tv_sales_order_count,tv_quotation_count;
    private RelativeLayout rl_sales_orders,rl_quotation;


    /// Time Duration UI
    private TextView tv_total_time_hr_value, tv_total_time_min_value, tv_start_day_value, tv_spend_time_customer_value;
    LinearLayout li_duration,li_view_timeline;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_k_p_i_order);
        CustomerVisitStatusTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);


        cast();
        initListener();
        initActivityData();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }


    }
    private void cast() {
        View abl_title_layout = findViewById(R.id.abl_title_layout);
        tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
        rl_title = abl_title_layout.findViewById(R.id.rl_title);
        rlBack = abl_title_layout.findViewById(R.id.rl_back);

        rl_target_goals = findViewById(R.id.rl_target_goals);
        progressBar = new ProgressBar(this);



        /// Layout Parent Views
        View first_row_card_layout = findViewById(R.id.first_row_card_layout);
        View customer_visit_layout = findViewById(R.id.kpi_order_customer_visit_layout);
        View productive_visit_layout = findViewById(R.id.productive_visit_layout);
        View target_goal_report_layout = findViewById(R.id.target_goals_layout);
//        View order_report_layout = findViewById(R.id.order_report_layout);
        View time_duration_report_layout = findViewById(R.id.time_duration_report_layout);
        View order_request_layout = findViewById(R.id.order_report_layout);

//        View load_report_layout = findViewById(R.id.load_report_layout);
//        View load_out_layout = findViewById(R.id.load_out_layout);
//        View sales_job_report_layout = findViewById(R.id.sales_job_report_layout);
//        View total_invoice_report_layout = findViewById(R.id.total_invoice_report_layout);
//        View ar_report_layout = findViewById(R.id.ar_report_layout);
//        View ar_rec_report_layout = findViewById(R.id.ar_rec_report_layout);
//        View load_transfer_report_layout = findViewById(R.id.load_transfer_report_layout);
//        View settlement_report_layout = findViewById(R.id.settlement_report_layout);
//        View adv_payment_layout = findViewById(R.id.adv_payment_layout);
//        View merchandising_layout = findViewById(R.id.merchandising_layout_kpi);
//        View outstanding_layout = findViewById(R.id.outstanding_layout_kpi);
//        View deliveries_layout = findViewById(R.id.deliveries_layout_kpi);

        /// First row card layout
        cv_action_history = first_row_card_layout.findViewById(R.id.cv_card_1);
        cv_target_goals = first_row_card_layout.findViewById(R.id.cv_card_2);
        cv_journey_plan = first_row_card_layout.findViewById(R.id.cv_card_3);
        cv_Route_deliveries = first_row_card_layout.findViewById(R.id.cv_card_4);
        cv_Standardprice=first_row_card_layout.findViewById(R.id.cv_card_5);
        cv_Stampedcopy=first_row_card_layout.findViewById(R.id.cv_card_6);
        cv_Merchandising=first_row_card_layout.findViewById(R.id.cv_card_7);
        cv_Outstanding=first_row_card_layout.findViewById(R.id.cv_card_8);
        cv_Special_pricing=first_row_card_layout.findViewById(R.id.cv_card_9);
        cv_Promotions=first_row_card_layout.findViewById(R.id.cv_card_10);
        cv_Order_status=first_row_card_layout.findViewById(R.id.cv_card_11);
        iv_action_history = first_row_card_layout.findViewById(R.id.iv_card_1);
        iv_target_goals = first_row_card_layout.findViewById(R.id.iv_card_2);
        iv_journey_plan = first_row_card_layout.findViewById(R.id.iv_card_3);

        tv_title_card_1 = first_row_card_layout.findViewById(R.id.tv_card_1);
        tv_title_card_2 = first_row_card_layout.findViewById(R.id.tv_card_2);
        tv_title_card_3 = first_row_card_layout.findViewById(R.id.tv_card_3);

        // Customer Visit UI cast
        tv_total_scheduled_visit_value = customer_visit_layout.findViewById(R.id.tv_total_scheduled_visit_value);
        tv_scheduled_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_scheduled_prod_visit_value);
        tv_scheduled_non_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_scheduled_non_prod_visit_value);
        tv_total_visit_value = customer_visit_layout.findViewById(R.id.tv_total_visit_value);
        tv_unscheduled_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_unscheduled_prod_visit_value);
        tv_unscheduled_non_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_unscheduled_non_prod_visit_value);
        pie_sch_visit_report = customer_visit_layout.findViewById(R.id.pie_sch_visit_report);
        rl_planned_visits = customer_visit_layout.findViewById(R.id.rl_planned_visits);
        rl_actual_visits = customer_visit_layout.findViewById(R.id.rl_actual_visits);
        ll_visit_layout = customer_visit_layout.findViewById(R.id.ll_visit_layout);
        tv_total_visit_value = customer_visit_layout.findViewById(R.id.tv_total_visit_value);
        tv_unscheduled_non_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_unscheduled_non_prod_visit_value);
        pie_visit_report = customer_visit_layout.findViewById(R.id.pie_visit_report);

        /// Productive Visit UI cast
        tv_total_product_value = productive_visit_layout.findViewById(R.id.tv_total_product_value);
        tv_prod_scheduled_prod_visit_value = productive_visit_layout.findViewById(R.id.tv_prod_scheduled_prod_visit_value);
        tv_prod_unscheduled_prod_visit_value = productive_visit_layout.findViewById(R.id.tv_prod_unscheduled_prod_visit_value);
        tv_total_non_productive_visit = productive_visit_layout.findViewById(R.id.tv_total_non_productive_visit);
        tv_non_prod_scheduled_prod_visit_value = productive_visit_layout.findViewById(R.id.tv_planned_non_productive_visit);
        tv_non_prod_unscheduled_prod_visit_value = productive_visit_layout.findViewById(R.id.tv_unplanned_non_productive_visit);
        rl_total_productive_visit = productive_visit_layout.findViewById(R.id.rl_total_productive_visit);
        rl_total_non_productive_visit = productive_visit_layout.findViewById(R.id.rl_total_non_productive_visit);


        /// Targets and Goals Graph cast
        pie_monthly_report = target_goal_report_layout.findViewById(R.id.pie_monthly_report);
        pie_daily_target_report = target_goal_report_layout.findViewById(R.id.pie_daily_target_report);
        tv_view_target_goal_report = target_goal_report_layout.findViewById(R.id.tv_view_target_goal_report);

        combinedChart_target_report = target_goal_report_layout.findViewById(R.id.combained_daily_target_report);
        swTargetReport = target_goal_report_layout.findViewById(R.id.sw_on_call);
        tvCombChartLabel = target_goal_report_layout.findViewById(R.id.tv_daily_target_label);
        li_on_call_layout = target_goal_report_layout.findViewById(R.id.li_on_call_layout);

        swTargetReport.setChecked(true);
        tvCombChartLabel.setText(R.string.Monthly_Target);

        //added by Hrishi on 10Mar23 for disble toggle btn and view monthly only
        li_on_call_layout.setVisibility(View.GONE);



        /// Time Duration UI cast
        tv_total_time_hr_value = time_duration_report_layout.findViewById(R.id.tv_total_time_hr_value);
        tv_total_time_min_value = time_duration_report_layout.findViewById(R.id.tv_total_time_min_value);
        tv_start_day_value = time_duration_report_layout.findViewById(R.id.tv_start_day_value);
        tv_spend_time_customer_value = time_duration_report_layout.findViewById(R.id.tv_spend_time_customer_value);
        li_timeline = time_duration_report_layout.findViewById(R.id.li_timeline);
        li_duration = time_duration_report_layout.findViewById(R.id.li_duration);
        li_view_timeline = time_duration_report_layout.findViewById(R.id.ll_view_timeline);

        /// Order Report
//        tv_order_count = order_report_layout.findViewById(R.id.tv_order_count);
//        rl_orders = order_report_layout.findViewById(R.id.rl_orders);

        /// Order Report
        tv_sales_order_count = order_request_layout.findViewById(R.id.tv_order_request_sales_order);
        tv_quotation_count = order_request_layout.findViewById(R.id.tv_order_request_quotation_value);
        rl_sales_orders = order_request_layout.findViewById(R.id.rl_order_request_sales_order);
        rl_quotation = order_request_layout.findViewById(R.id.rl_order_request_quotation);

    }
    public void onBackPressed() {
        finish();
    }
    private void initListener() {
        rlBack.setOnClickListener(v ->
                finish()
        );
        li_timeline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(KPIOrder.this, WebViewActivity.class);
                String  URL="http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA";
                intent.putExtra("url", "http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA");
                startActivity(intent);
            }
        });
        cv_target_goals.setOnClickListener(v -> {
//            Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
            Intent intent = new Intent(KPIOrder.this, TargetAndGoalsActivity.class);
            startActivity(intent);
        });
        cv_action_history.setOnClickListener(v -> {

            Intent intent = new Intent(KPIOrder.this, ActionHistoryCustomerOperationDynamicActivity.class);
            startActivity(intent);
            finish();

        });
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            cv_journey_plan.setEnabled(true);
            cv_journey_plan.setAlpha(1.0f);
        } else {
            cv_journey_plan.setEnabled(false);
            cv_journey_plan.setAlpha(0.5f);
        }
        rl_planned_visits.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, PlanningVisitActivity.class);
            startActivity(intent);
        });
        rl_actual_visits.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, ActualVisitActivity.class);
            intent.putExtra("page", "actual");
            startActivity(intent);
        });
        cv_journey_plan.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, JourneyPlanActivity.class);
            startActivity(intent);
        });
        tv_view_target_goal_report.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder .this, TargetAndGoalsActivity.class);
            startActivity(intent);
        });
        cv_Route_deliveries.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, PromotionActivity.class);
            startActivity(intent);
        });
        rl_target_goals.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, TargetAndGoalsActivity.class);
            startActivity(intent);
        });
        swTargetReport.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                try {

                    if (isChecked) {
                        drawCombinedChart(xLabelM, combLineEntriesM, combBarEntriesM);
                        tvCombChartLabel.setText(getResources().getString(R.string.Monthly_Target));
                    } else {
                        drawCombinedChart(xLabelD, combLineEntriesD, combBarEntriesD);
                        tvCombChartLabel.setText(getResources().getString(R.string.Daily_Target));
                    }
                }
                catch (Exception ex)
                {

                }
            }
        });
        cv_Standardprice.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, KPISpecialPricingActivity.class);
            startActivity(intent);
        });

        cv_Stampedcopy.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, OrderStatusHeaderActivity.class);
            startActivity(intent);
        });


        rl_sales_orders.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, OrderKPIActivity.class);
            intent.putExtra("type","O");
            startActivity(intent);
        });
        rl_quotation.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, OrderKPIActivity.class);
            intent.putExtra("type","D");
            startActivity(intent);
        });
        li_duration.setOnClickListener(v -> {
            Intent intent = new Intent(KPIOrder.this, CustomerTimeDurationActivity.class);
            startActivity(intent);
        });
    }
    private void initActivityData() {
        initPageTitle();
        setUpCustomerVisitReport();
        setUpTimeDurationReport();
        setUpOrderReport();
        FetchMonthlyTargetPhpCall();




    }

    private void initPageTitle() {
        tv_activity_title.setText(R.string.kpi_full);
        tv_title_card_1.setText(getText(R.string.action_history));
        tv_title_card_2.setText(getText(R.string.Targets_nd_Goals));
        tv_title_card_3.setText(getText(R.string.journey_plan));

        iv_action_history.setImageResource(R.drawable.actionhistory);
        iv_target_goals.setImageResource(R.drawable.tg);
        iv_journey_plan.setImageResource(R.drawable.jp);
    }
    private void setUpCustomerVisitReport() {
        int totalVisitCount = CustomerVisitStatusTableAdapter.getTotalVisitCount();
        int totalScheduledCus = CustomerTableAdapter.getScheduledCustomerCount();

        int totalScheduledVisits = CustomerVisitStatusTableAdapter.getScheduledVisitCount();
        int totalUnScheduledVisits = CustomerVisitStatusTableAdapter.getUnScheduledVisitCount();

        int pendingScheduledVisits = CustomerVisitStatusTableAdapter.getPendingVisitCount();


//        int scheduledProductiveVisits = InvoiceHeaderTableAdapter.getScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());
//        int unScheduledProductiveVisits = InvoiceHeaderTableAdapter.getUnScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());
//
//        int scheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveScheduledVisitCount(LoginSharedPref.getRotProdmodes());
//        int unScheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveUnScheduledVisitCount(LoginSharedPref.getRotProdmodes());


        int scheduledProductiveVisits = CustomerVisitStatusTableAdapter.getScheduledCustomerProductiveCount();
        int unScheduledProductiveVisits = CustomerVisitStatusTableAdapter.getUnScheduledCustomerProductiveCount();


        int scheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveScheduledVisitCount();
        int unScheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveUnScheduledVisitCount();


        tv_total_scheduled_visit_value.setText(String.valueOf(totalVisitCount));
        tv_total_visit_value.setText(String.valueOf(totalScheduledCus));
        int totalProdVisit = scheduledProductiveVisits + unScheduledProductiveVisits;
        //int totalNonProdVisit = totalVisitCount - totalProdVisit;
        int totalNonProdVisit = scheduledNonProductiveVisits + unScheduledNonProductiveVisits;
//      tv_total_product_schedule_value.setText(MessageFormat.format("{0}{1}", totalProdVisit, totalVisitCount));
        tv_total_non_productive_visit.setText(String.valueOf(totalNonProdVisit));
        tv_total_product_value.setText(String.valueOf(totalProdVisit));
        tv_prod_scheduled_prod_visit_value.setText(String.valueOf(scheduledProductiveVisits));
        tv_prod_unscheduled_prod_visit_value.setText(String.valueOf(unScheduledProductiveVisits));
        tv_non_prod_scheduled_prod_visit_value.setText(String.valueOf(scheduledNonProductiveVisits));
        tv_non_prod_unscheduled_prod_visit_value.setText(String.valueOf(unScheduledNonProductiveVisits));

        ArrayList<PieEntry> entries = new ArrayList<>(); // for schedule visit pie chart
        if (totalScheduledVisits > 0 && totalUnScheduledVisits > 0) {
            entries.add(new PieEntry(totalScheduledVisits, ""));
            entries.add(new PieEntry(totalUnScheduledVisits, ""));
            drawPieChart(entries, pie_sch_visit_report, "",
                    getResources().getIntArray(R.array.planned_colors));
        } else if (totalScheduledVisits > 0 && totalUnScheduledVisits == 0) {
            entries.add(new PieEntry(totalScheduledVisits, ""));
            drawPieChart(entries, pie_sch_visit_report, "",
                    getResources().getIntArray(R.array.planned));
        } else if (totalScheduledVisits == 0 && totalUnScheduledVisits > 0) {
            entries.add(new PieEntry(totalUnScheduledVisits, ""));
            drawPieChart(entries, pie_sch_visit_report, "",
                    getResources().getIntArray(R.array.unplanned));
        }

        ArrayList<PieEntry> entries2 = new ArrayList<>(); // for total visit pie chart
        if (totalScheduledVisits > 0 && pendingScheduledVisits > 0) {
            entries2.add(new PieEntry(totalScheduledVisits, ""));

            entries2.add(new PieEntry(pendingScheduledVisits, ""));

            drawPieChart(entries2, pie_visit_report, "",
                    getResources().getIntArray(R.array.plannedvisit_colors));
        }else if (totalScheduledVisits > 0 && pendingScheduledVisits == 0) {
            entries2.add(new PieEntry(totalScheduledVisits, ""));
            drawPieChart(entries2, pie_visit_report, "",
                    getResources().getIntArray(R.array.visited));
        }else if (totalScheduledVisits == 0 && pendingScheduledVisits > 0) {
            entries2.add(new PieEntry(pendingScheduledVisits, ""));
            drawPieChart(entries2, pie_visit_report, "",
                    getResources().getIntArray(R.array.pending));
        }

        ArrayList<PieEntry> entries3 = new ArrayList<>(); // for Productive visit pie chart
        if (scheduledProductiveVisits > 0 && unScheduledProductiveVisits > 0) {
            entries3.add(new PieEntry(scheduledProductiveVisits, ""));
            entries3.add(new PieEntry(unScheduledProductiveVisits, ""));
            // drawPieChart(entries3, pie_prod_visit_report, "",
            getResources().getIntArray(R.array.productive_colors);
        } else if (scheduledProductiveVisits > 0 && unScheduledProductiveVisits == 0) {
            entries3.add(new PieEntry(scheduledProductiveVisits, ""));

            // drawPieChart(entries3, pie_prod_visit_report, "",
            getResources().getIntArray(R.array.productive_colors_semi_green_only);
        } else if (scheduledProductiveVisits == 0 && unScheduledProductiveVisits > 0) {
            entries3.add(new PieEntry(unScheduledProductiveVisits, ""));

            //drawPieChart(entries3, pie_prod_visit_report, "",
            getResources().getIntArray(R.array.productive_colors_semi_blue_only);
        }
        //   pie_prod_visit_report.invalidate();
        pie_visit_report.invalidate();
        pie_sch_visit_report.invalidate();

    }
    private void setUpTimeDurationReport() {
//        int totalSec = CustomerVisitStatusTableAdapter.getTotalCustomerVisitTime();
//        int hours = totalSec / 3600;
//        int minutes = (totalSec % 3600) / 60;
//        // int seconds = totalSec % 60;
//
//        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);
//
//        SimpleDateFormat hhmmampmFormat = new SimpleDateFormat("HH:mm", Locale.US);
//        try {
//
//            Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
//            String startTime = hhmmampmFormat.format(oneWayTripDate);
//
//            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.US);
//            String startDate = dateFormat.format(oneWayTripDate);
//
//            tv_start_day_value.setText(startDate + " | " + startTime);
//
//        } catch (Exception e) {
//            tv_start_day_value.setText("..");
//            Loggable.d("Dashboard", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
//        }
//        tv_total_time_hr_value.setText(String.valueOf(hours));
//        tv_total_time_min_value.setText(String.valueOf(minutes));
//        tv_spend_time_customer_value.setText(String.format("%d hr(s) %d min(s)", hours, minutes));
        int totalSec = CustomerVisitStatusTableAdapter.getTotalCustomerVisitTime();
        int hours = totalSec / 3600;
        int minutes = (totalSec % 3600) / 60;

        Date date = Calendar.getInstance().getTime();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String currentDate = sdf.format(date);
        SimpleDateFormat fromFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

        SimpleDateFormat hhmmampmFormat = new SimpleDateFormat("HH:mm", Locale.US);
        try {

            Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
            String startTime = hhmmampmFormat.format(oneWayTripDate);

            SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yy", Locale.US);
            String startDate = dateFormat.format(oneWayTripDate);

            tv_start_day_value.setText(startDate + " | " + startTime);

            Date d1 = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());
            Date d2 = fromFormat.parse(currentDate);
            long difference_In_Time = d2.getTime() - d1.getTime();
            long difference_In_Minutes = (difference_In_Time / (1000 * 60)) % 60;
            long difference_In_Hours = (difference_In_Time / (1000 * 60 * 60)) % 24;

            tv_total_time_hr_value.setText(String.valueOf(difference_In_Hours));
            tv_total_time_min_value.setText(String.valueOf(difference_In_Minutes));

        } catch (Exception e) {
            tv_start_day_value.setText(" ..");
            Loggable.d("KPI", "TimeConvert Expc:: " + e + "  " + e.getLocalizedMessage());
        }
        tv_spend_time_customer_value.setText(String.format(Locale.US, "%d hr(s) %d min(s)", hours, minutes));
    }
    private void setUpOrderReport() {
        tv_sales_order_count.setText(String.valueOf(NewCollectionHeaderTableAdapter.getCountForType("O")));
        tv_quotation_count.setText(String.valueOf(NewCollectionHeaderTableAdapter.getCountForType("D")));
    }
    private void FetchDailyTargetPhpCall() {
        progressBar.setCancelable(false);
        //  progressBar.show();
        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.DailyTargetCountPHP)
                    .setKeys(Constants.DailyTargetCountRequestKeys)
                    .setValues(new String[]{routeID, datakey})
                    .setTag(Constants.DailyTargetCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void FetchMonthlyTargetPhpCall() {
        progressBar.setCancelable(false);
        // progressBar.show();
        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.TargetCountPHP)
                    .setKeys(Constants.TargetCountRequestKeys)
                    .setValues(new String[]{routeID, datakey})
                    .setTag(Constants.TargetCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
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
        // bardatasetsetStackLabels(labels);
        pieChart.getDescription().setText("");  // set the description
        pieDataSet.setColors(colorArray);
        pieChart.getLegend().setEnabled(false);
        data.setValueTextColor(Color.BLACK);
        data.setValueTextSize(15f);

//        Legend legend = barChart.getLegend();
//        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        // PieData pieData = new PieData(pieDataSet);
        data.setValueFormatter(new MyValueFormatter());
        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);

    }
    private void drawCombinedChart(String[] xAxisLabel, ArrayList<Entry> combLineEntries, ArrayList<BarEntry> combBarEntries) {

        combinedChart_target_report.getDescription().setEnabled(false);
        combinedChart_target_report.setBackgroundColor(Color.WHITE);
        combinedChart_target_report.setDrawGridBackground(false);
        combinedChart_target_report.setDrawBarShadow(false);
        combinedChart_target_report.setHighlightFullBarEnabled(false);

        combinedChart_target_report.setDrawOrder(new CombinedChart.DrawOrder[]{CombinedChart.DrawOrder.BAR, CombinedChart.DrawOrder.LINE});


        XAxis xAxis = combinedChart_target_report.getXAxis();
        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);
        xAxis.setDrawGridLines(true);
        xAxis.setCenterAxisLabels(true);
        xAxis.setTextSize(8f);
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularityEnabled(true);
        xAxis.setValueFormatter(new IndexAxisValueFormatter(xAxisLabel));
        xAxis.setAvoidFirstLastClipping(false);



        CombinedData data = new CombinedData();
        data.setData(generateLineData(combLineEntries));
        data.setData(generateBarData(combBarEntries));
        xAxis.setAxisMaximum(xAxisLabel.length);

        YAxis yAxis = combinedChart_target_report.getAxisRight();
        yAxis.setDrawLabels(false);

        combinedChart_target_report.setData(data);


        Legend l = combinedChart_target_report.getLegend();
        l.setWordWrapEnabled(true);
        l.setVerticalAlignment(Legend.LegendVerticalAlignment.BOTTOM);
        l.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
        l.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        l.setDrawInside(false);

        combinedChart_target_report.invalidate();


    }
    private LineData generateLineData(ArrayList<Entry> combLineEntries) {

        LineData d = new LineData();

        LineDataSet set = new LineDataSet(combLineEntries, "Achieved");
        set.setColor(Color.rgb(54, 162, 235));
        set.setLineWidth(2f);
        set.setCircleColor(Color.rgb(54, 162, 235));
        set.setCircleHoleColor(Color.rgb(54, 162, 235));
        set.setCircleRadius(3f);
        set.setFillColor(Color.rgb(54, 162, 235));
        set.setMode(LineDataSet.Mode.LINEAR);
        set.setDrawValues(false);
        set.setAxisDependency(YAxis.AxisDependency.RIGHT);

        d.addDataSet(set);

        return d;
    }
    private BarData generateBarData(ArrayList<BarEntry> combBarEntries) {

//        ArrayList<BarEntry> entries = new ArrayList<>();
//        //  ArrayList<BarEntry> entries2 = new ArrayList<>();
//
//        for (int index = 0; index < 5; index++) {
//            entries.add(new BarEntry(0, index + 5));
//
//            // stacked
//            //   entries2.add(new BarEntry(0, new float[]{index + 6, index + 6}));
//        }
        BarDataSet bardataset = new BarDataSet(combBarEntries, "Target");
        bardataset.setColor(Color.rgb(251, 132, 157));
        bardataset.setDrawValues(false);
        bardataset.setAxisDependency(YAxis.AxisDependency.RIGHT);

        BarData d = new BarData(bardataset);
        d.setBarWidth(0.75f);


//        BarData set1 = new BarData(entries1);
//        set1.setColor(Color.rgb(60, 220, 78));
//        set1.setDrawValues(false);
        // set1.setValueTextColor(Color.rgb(60, 220, 78));
        //    set1.setValueTextSize(10f);
        // set1.setAxisDependency(YAxis.AxisDependency.LEFT);

//        BarDataSet set2 = new BarDataSet(entries2, "");
//        set2.setStackLabels(new String[]{"Stack 1", "Stack 2"});
//        set2.setColors(Color.rgb(61, 165, 255), Color.rgb(23, 197, 255));
//        set2.setValueTextColor(Color.rgb(61, 165, 255));
//        set2.setValueTextSize(10f);
//        set2.setAxisDependency(YAxis.AxisDependency.LEFT);

//        float groupSpace = 0.06f;
//        float barSpace = 0.02f; // x2 dataset
//        float barWidth = 0.45f; // x2 dataset
        // (0.45 + 0.02) * 2 + 0.06 = 1.00 -> interval per "group"

//       BarData d = new BarData(set1);
//        d.setBarWidth(barWidth);

        // make this BarData object grouped
        //   d.groupBars(0, groupSpace, barSpace); // start at x = 0

        return d;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void setUpLoadReport() {
//        tv_load_li_completed_value.setText(liCompleted);
//        tv_load_li_not_processed_value.setText(liNotProcessed);
//        tv_total_load_value.setText(liCount);
//        tv_load_li_pending_value.setText(liPending);
//        tv_load_li_rejected_value.setText(liRejected);

//        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
//        if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors));
//        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
//
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_yr));
//        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_gr));
//        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_gy));
//        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_re));
//        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_g));
//        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_y));
//        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_r));
//        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_reject));
//        }else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_CP));
//        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_CNP));
//        }else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_CRE));
//        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_PNP));
//        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
//                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_PREJ));
//        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
//                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
//            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
//            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
//            drawPieChart(entries, pie_load_report, "",
//                    getResources().getIntArray(R.array.load_colors_NPREJ));
//        }
//        pie_load_report.invalidate();

    }

    private void LoadCountPhpCall() {
        progressBar.setCancelable(false);
        progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
         //   tv_label_status_LoadIn.setVisibility(View.INVISIBLE);
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadCountPHP)
                    .setKeys(Constants.LoadCountRequestKeys)
                    .setValues(new String[]{routeID, datakey})
                    .setTag(Constants.LoadCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
           // tv_label_status_LoadIn.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void LoadOutGdCountPhpCall() {
        progressBar.setCancelable(false);
        // progressBar.show();

        String udpId = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
           // tv_label_status_visit_report.setVisibility(View.INVISIBLE);
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadOutGdCountPHP)
                    .setKeys(Constants.LoadOutGdCountRequestKeys)
                    .setValues(new String[]{udpId, datakey})
                    .setTag(Constants.LoadOutGdCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            //tv_label_status_visit_report.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void LoadOutBdCountPhpCall() {
        progressBar.setCancelable(false);
        // progressBar.show();

        String udpId = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            tv_label_status_visit_report.setVisibility(View.INVISIBLE);
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadOutBdCountPHP)
                    .setKeys(Constants.LoadOutBdCountRequestKeys)
                    .setValues(new String[]{udpId, datakey})
                    .setTag(Constants.LoadOutBdCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
  //          tv_label_status_visit_report.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void chequeDetailLocalData() {
//        try {
//
//
//            paymentList.clear();
//            paymentList.addAll(ARCollectionHeaderTableAdapter.getAllCollectionChequeDetailsKpiData());
//            totalChequeAdapter.notifyDataSetChanged();
//
//            if (paymentList.size() > 0) {
//                tv_nodata.setVisibility(View.GONE);
//            } else {
//                tv_nodata.setVisibility(View.VISIBLE);
//            }
//
//            int totalChequeCount = ARCollectionHeaderTableAdapter.getTotalChequeCount();
//            tv_no_of_total_cheque.setText(String.valueOf(totalChequeCount));
//
//            float totalChequeAmount = ARCollectionHeaderTableAdapter.getTotalChequeAmount();
//            tv_total_cheque_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalChequeAmount));
//        }
//        catch (Exception ex)
//        {
//
//        }

    }

    private void settlementDetailLocalData() {
        String totalHcAmount = InvoiceHeaderTableAdapter.getTotalHcAmount();
      //  tv_total_hard_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalHcAmount)));
        String totalPOSAmount = InvoiceHeaderTableAdapter.getTotalPOSAmount();
        //tv_total_pos_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalPOSAmount)));
        String totalOPAmount = InvoiceHeaderTableAdapter.getTotalOPAmount();
        //tv_total_online_pay_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalOPAmount)));
        Double totalCash = Double.parseDouble(totalHcAmount) + Double.parseDouble(totalPOSAmount) + Double.parseDouble(totalOPAmount);
        //tv_total_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCash));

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
            chequeDetailLocalData();
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        if (tag == Constants.TargetCountTag) {
//            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
//                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.TargetCountJson,
//                        Constants.JSON_ARRAY_RESULT);
//                xLabelM = new String[res.length];
//                combLineEntriesM.clear();
//                combBarEntriesM.clear();
//                for (int i = 0; i < res.length; i++) {
//                    xLabelM[i] = res[i][0];
//                    if (res[i][4].length() == 0) {
//                        combLineEntriesM.add(new Entry(i + 0.5f, 0));
//                    } else {
//                        combLineEntriesM.add(new Entry(i + 0.5f, Float.parseFloat(res[i][4])));
//                    }
//
//                    if (res[i][2].length() == 0) {
//                        combBarEntriesM.add(new BarEntry(i + 0.5f, 0));
//                    } else {
//                        combBarEntriesM.add(new BarEntry(i + 0.5f, Float.parseFloat(res[i][2])));
//                    }
//
//                }
//                drawCombinedChart(xLabelM, combLineEntriesM, combBarEntriesM);
//            }
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//
//            FetchDailyTargetPhpCall();
//
//        }

        if (tag == Constants.LoadCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadCountJson,
                        Constants.JSON_ARRAY_RESULT);
                liNotProcessed = res[0][0];
                liCompleted = res[0][1];
                liPending = res[0][2];
                liCount = res[0][3];
                liRejected = res[0][4];


            }
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            setUpLoadReport();

            LoadOutGdCountPhpCall();

        }
        else if (tag == Constants.TargetCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.TargetCountJson,
                        Constants.JSON_ARRAY_RESULT);
                xLabelM = new String[res.length];
                combLineEntriesM.clear();
                combBarEntriesM.clear();
                for (int i = 0; i < res.length; i++) {
                    xLabelM[i] = res[i][0];
                    if (res[i][4].length() == 0) {
                        combLineEntriesM.add(new Entry(i + 0.5f, 0));
                    } else {
                        combLineEntriesM.add(new Entry(i + 0.5f, Float.parseFloat(res[i][4])));
                    }

                    if (res[i][2].length() == 0) {
                        combBarEntriesM.add(new BarEntry(i + 0.5f, 0));
                    } else {
                        combBarEntriesM.add(new BarEntry(i + 0.5f, Float.parseFloat(res[i][2])));
                    }

                }
                drawCombinedChart(xLabelM, combLineEntriesM, combBarEntriesM);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            FetchDailyTargetPhpCall();

        }
        else if (tag == Constants.DailyTargetCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DailyTargetCountJson,
                        Constants.JSON_ARRAY_RESULT);
                xLabelD = new String[res.length];
                combLineEntriesD.clear();
                combBarEntriesD.clear();
                for (int i = 0; i < res.length; i++) {
                    xLabelD[i] = res[i][0];
                    if (res[i][4].length() == 0) {
                        combLineEntriesD.add(new Entry(i + 0.5f, 0));
                    } else {
                        combLineEntriesD.add(new Entry(i + 0.5f, Float.parseFloat(res[i][4])));
                    }

                    if (res[i][2].length() == 0) {
                        combBarEntriesD.add(new BarEntry(i + 0.5f, 0));
                    } else {
                        combBarEntriesD.add(new BarEntry(i + 0.5f, Float.parseFloat(res[i][2])));
                    }

                }

                if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
                    settlementDetailPhpCall();

                } else {
                    settlementDetailLocalData();
                    chequeDetailLocalData();
                }


            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }


        }
        else if (String.valueOf(tag).equals(Constants.SettlementKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SettlementKpiJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    double total = 0.00;
                    double totalCollected = 0.00;
                    double totalVariance = 0.00;
                    for (int i = 0; i < res.length; i++) {
                        if (res[i][3].equals("HC")) {
                          //  tv_hard_cash_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][0]))));
                            if (res[i][1].equals("") || res[i][1].equals("0")) {
                            //    tv_hard_cash_variance_Amt.setText("0.00");
                            } else {
                              //  tv_hard_cash_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                            }
                            //tv_total_hard_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
//
                        } else if (res[i][3].equals("OP")) {
                            //tv_online_pay_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][0]))));
                            if (res[i][1].equals("") || res[i][1].equals("0")) {
                              //  tv_online_pay_variance_Amt.setText("0.00");
                            } else {
                                //tv_online_pay_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                            }
                           // tv_total_online_pay_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                        } else if (res[i][3].equals("POS")) {
                            //tv_pos_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][0]))));
                            if (res[i][1].equals("") || res[i][1].equals("0")) {
                              //  tv_pos_variance_Amt.setText("0.00");
                            } else {
                                //tv_pos_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][1]))));
                            }
                           // tv_total_pos_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                        }

                        total = total + Double.valueOf(res[i][2]);
                        totalCollected = totalCollected + Double.valueOf(res[i][0]);
                        if (res[i][1].equals("") || res[i][1].equals("0")) {
                            totalVariance = 0.00;
                           // tv_total_variance_Amt.setText("0.00");

                        } else {
                            totalVariance = totalVariance + Double.valueOf(res[i][1]);
                           // tv_total_variance_Amt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalVariance));
                        }
//                        tv_total_collected_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCollected));
//                        tv_total_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                    }

                    if (StartEndDayProcessSharedPref.getIsSettlementDone()) {

                        chequeDetailPhpCall();
                    } else {

                        chequeDetailLocalData();
                    }

                }

                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.ChequeDetailsKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
             //   tv_nodata.setVisibility(View.VISIBLE);
            } else {
               // tv_nodata.setVisibility(View.GONE);

                Double chqT = 0.0;

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ChequeDetailsKpiJson,
                        Constants.JSON_ARRAY_RESULT);
                //paymentList.clear();
                for (int i = 0; i < res.length; i++) {
                    ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                    model.setChequeNo(res[i][0]);
                    model.setTotalCollectedAmount(res[i][1]);
                    model.setChequeDate(res[i][2]);
                    model.setBankName(res[i][3]);

                  //  paymentList.add(model);
                    chqT = chqT + Double.parseDouble(res[i][1]);
                }
//                tv_total_cheque_amt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chqT));
//                tv_no_of_total_cheque.setText(String.valueOf(paymentList.size()));
//                totalChequeAdapter.notifyDataSetChanged();

            }
        }
        else if (tag == Constants.LoadTransferGdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferGdCountJson,
                        Constants.JSON_ARRAY_RESULT);
                //      tv_load_transfer_good_stock_value.setText(res[0][2]);

                setUpLoadTransferBdCount();
            }
        }
        else if (tag == Constants.LoadTransferBdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferBdCountJson,
                        Constants.JSON_ARRAY_RESULT);
                //  tv_load_transfer_bad_stock_value.setText(res[0][2]);
                FetchMonthlyTargetPhpCall();

            }
        }
        else if (tag == Constants.LoadOutGdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutGdCountJson,
                        Constants.JSON_ARRAY_RESULT);
//                if (res[0][0].equals("1")) {
//                    iv_load_out_gd.setVisibility(View.VISIBLE);
//                    iv_no_load_out_gd.setVisibility(View.GONE);
//
//                } else {
//                    iv_load_out_gd.setVisibility(View.GONE);
//                    iv_no_load_out_gd.setVisibility(View.VISIBLE);
//                }
//
//                if (res[0][1].equals("1")) {
//                    iv_end_stock_good.setVisibility(View.VISIBLE);
//                    iv_end_stock_good_n.setVisibility(View.GONE);
//                } else {
//                    iv_end_stock_good_n.setVisibility(View.VISIBLE);
//                    iv_end_stock_good.setVisibility(View.GONE);
//                }
//
//                if (res[0][2].equals("1")) {
//                    iv_offload_good_p.setVisibility(View.VISIBLE);
//                    iv_offload_good_n.setVisibility(View.GONE);
//                } else {
//                    iv_offload_good_n.setVisibility(View.VISIBLE);
//                    iv_offload_good_p.setVisibility(View.GONE);
//                }
//
//                if (res[0][3].equals("1")) {
//                    iv_adj_good.setVisibility(View.VISIBLE);
//                    iv_adj_good_n.setVisibility(View.GONE);
//                } else {
//                    iv_adj_good_n.setVisibility(View.VISIBLE);
//                    iv_adj_good.setVisibility(View.GONE);
//                }

                LoadOutBdCountPhpCall();


            }
        }
        else if (tag == Constants.LoadOutBdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutBdCountJson,
                        Constants.JSON_ARRAY_RESULT);
//                if (res[0][0].equals("1")) {
//                    iv_load_out_bd.setVisibility(View.VISIBLE);
//                    iv_no_load_out_bd.setVisibility(View.GONE);
//
//                } else {
//                    iv_load_out_bd.setVisibility(View.GONE);
//                    iv_no_load_out_bd.setVisibility(View.VISIBLE);
//                }
//
//                if (res[0][1].equals("1")) {
//                    iv_offload_bad.setVisibility(View.VISIBLE);
//                    iv_offload_bad_n.setVisibility(View.GONE);
//                } else {
//                    iv_offload_bad_n.setVisibility(View.VISIBLE);
//                    iv_offload_bad.setVisibility(View.GONE);
//                }
//
//                if (res[0][2].equals("1")) {
//                    iv_adj_bad.setVisibility(View.VISIBLE);
//                    iv_adj_bad_n.setVisibility(View.GONE);
//                } else {
//                    iv_adj_bad_n.setVisibility(View.VISIBLE);
//                    iv_adj_bad.setVisibility(View.GONE);
//                }
                setUpLoadTransferGdCount();

            }
        }
    }

    private void setUpLoadTransferGdCount() {
        progressBar.setCancelable(false);
        // progressBar.show();

        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
       // tv_label_status_Load_transfer.setVisibility(View.INVISIBLE);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadTransferGdCountPHP)
                    .setKeys(Constants.LoadTransferGdCountRequestKeys)
                    .setValues(new String[]{routeID, datakey})
                    .setTag(Constants.LoadTransferGdCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
         //   tv_label_status_Load_transfer.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void setUpLoadTransferBdCount() {
        progressBar.setCancelable(false);
        // progressBar.show();

        String routeID = LoginSharedPref.getRouteId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
           // tv_label_status_Load_transfer.setVisibility(View.INVISIBLE);
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadTransferBdCountPHP)
                    .setKeys(Constants.LoadTransferBdCountRequestKeys)
                    .setValues(new String[]{routeID, datakey})
                    .setTag(Constants.LoadTransferBdCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
          //  tv_label_status_Load_transfer.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}