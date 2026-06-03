package com.product.sfa;

import androidx.appcompat.app.AppCompatActivity;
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

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.product.sfa.ActionHistoryHomeDynamic.ActionHistoryCustomerOperationDynamicActivity;
import com.product.sfa.KPIs.JourneyPlan.JourneyPlanActivity;
import com.product.sfa.KPIs.KPIOrder;
import com.product.sfa.KPIs.MyValueFormatter;
import com.product.sfa.KPIs.RouteDeliveriesActivity;
import com.product.sfa.KPIs.TargetNdGoals.TargetAndGoalsActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.targetandgoals.TargetAndGoalsActivityNew;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.WebViewActivity;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class MerchandisingActivity extends AppCompatActivity {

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

    // Customer Visit UIs
    // Scheduled Section
    private TextView tv_total_scheduled_visit_value, tv_scheduled_prod_visit_value, tv_scheduled_non_prod_visit_value;
    private PieChart pie_sch_visit_report;
    // Visit Section
    private TextView tv_total_visit_value, tv_unscheduled_non_prod_visit_value, tv_unscheduled_prod_visit_value;
    RelativeLayout rl_planned_visits, rl_actual_visits;
    LinearLayout ll_visit_layout;
    private PieChart pie_visit_report;
    // Productive Visit UI
    private PieChart pie_prod_visit_report;
    private TextView tv_total_product_value, tv_prod_scheduled_prod_visit_value,
            tv_prod_unscheduled_prod_visit_value;
    private TextView tv_total_non_productive_visit, tv_non_prod_scheduled_prod_visit_value,
            tv_non_prod_unscheduled_prod_visit_value;
    RelativeLayout rl_total_productive_visit, rl_total_non_productive_visit,rlMerchandisingDashboard;
    /// Time Duration UI
    private TextView tv_total_time_hr_value, tv_total_time_min_value, tv_start_day_value, tv_spend_time_customer_value;
    LinearLayout li_duration,li_view_timeline;
    /// Card Layout
    private CardView cv_action_history, cv_target_goals, cv_merchandising,cv_journey_plan, cv_Route_deliveries,cv_Standardprice,cv_Stampedcopy, cv_Merchandising,cv_Outstanding,cv_Special_pricing,cv_Order_status,cv_Promotions;
    private ImageView iv_action_history, iv_target_goals, iv_journey_plan;
    private TextView tv_title_card_1, tv_title_card_2, tv_title_card_3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_merchandising);
        ARCollectionHeaderTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        ARCollectionTableMasterAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);
        InvoiceHeaderTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        LoadOutBadDetailsTableAdapter.init(this);
        LoadOutDetailsTableAdapter.init(this);
        AdvancePaymentHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        cast();
        initActivityData();
        initListener();
        initValuesToViews();
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuesToViews() {
        tv_activity_title.setText(getResources().getString(R.string.merchandising_kpi));

    }

    private void cast() {
        View abl_title_layout = findViewById(R.id.abl_title_layout);
        tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
        rl_title = abl_title_layout.findViewById(R.id.rl_title);
        rlBack = abl_title_layout.findViewById(R.id.rl_back);

        rl_action_history = findViewById(R.id.rl_action_history);
        rl_target_goals = findViewById(R.id.rl_target_goals);
        progressBar = new ProgressBar(this);

        /// Layout Parent Views
        View first_row_card_view_layout = findViewById(R.id.first_row_card_view_layout);
        View customer_visit_merch_layout = findViewById(R.id.customer_visit_merch_layout);
        View productive_visit_merch_layout = findViewById(R.id.productive_visit_merch_layout);
        View time_duration_merch_layout = findViewById(R.id.time_duration_merch_report_layout);


        // Customer Visit UI cast
        tv_total_scheduled_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_total_scheduled_visit_value);
        tv_scheduled_prod_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_scheduled_prod_visit_value);
        tv_scheduled_non_prod_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_scheduled_non_prod_visit_value);
        tv_total_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_total_visit_value);
        tv_unscheduled_prod_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_unscheduled_prod_visit_value);
        tv_unscheduled_non_prod_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_unscheduled_non_prod_visit_value);
        rl_planned_visits = customer_visit_merch_layout.findViewById(R.id.rl_planned_visits);
        rl_actual_visits = customer_visit_merch_layout.findViewById(R.id.rl_actual_visits);
        ll_visit_layout = customer_visit_merch_layout.findViewById(R.id.ll_visit_layout);

        tv_total_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_total_visit_value);
        tv_unscheduled_non_prod_visit_value = customer_visit_merch_layout.findViewById(R.id.tv_unscheduled_non_prod_visit_value);
        pie_visit_report = customer_visit_merch_layout.findViewById(R.id.pie_visit_report);
        pie_sch_visit_report = customer_visit_merch_layout.findViewById(R.id.pie_sch_visit_report);

        /// Productive Visit UI cast
        tv_total_product_value = productive_visit_merch_layout.findViewById(R.id.tv_total_product_value);
        tv_prod_scheduled_prod_visit_value = productive_visit_merch_layout.findViewById(R.id.tv_prod_scheduled_prod_visit_value);
        tv_prod_unscheduled_prod_visit_value = productive_visit_merch_layout.findViewById(R.id.tv_prod_unscheduled_prod_visit_value);
        tv_total_non_productive_visit = productive_visit_merch_layout.findViewById(R.id.tv_total_non_productive_visit);
        tv_non_prod_scheduled_prod_visit_value = productive_visit_merch_layout.findViewById(R.id.tv_planned_non_productive_visit);
        tv_non_prod_unscheduled_prod_visit_value = productive_visit_merch_layout.findViewById(R.id.tv_unplanned_non_productive_visit);
        rl_total_productive_visit = productive_visit_merch_layout.findViewById(R.id.rl_total_productive_visit);
        rl_total_non_productive_visit = productive_visit_merch_layout.findViewById(R.id.rl_total_non_productive_visit);
        //  pie_prod_visit_report = productive_visit_merch_layout.findViewById(R.id.pie_prod_visit_report);

        /// Time Duration UI cast
        tv_total_time_hr_value = time_duration_merch_layout.findViewById(R.id.tv_total_time_hr_value);
        tv_total_time_min_value = time_duration_merch_layout.findViewById(R.id.tv_total_time_min_value);
        tv_start_day_value = time_duration_merch_layout.findViewById(R.id.tv_start_day_value);
        tv_spend_time_customer_value = time_duration_merch_layout.findViewById(R.id.tv_spend_time_customer_value);
        li_timeline = time_duration_merch_layout.findViewById(R.id.li_timeline);
        li_duration = time_duration_merch_layout.findViewById(R.id.li_duration);
        li_view_timeline = time_duration_merch_layout.findViewById(R.id.ll_view_timeline);

        /// First row card layout
        cv_action_history = first_row_card_view_layout.findViewById(R.id.cv_card_1);
        cv_journey_plan = first_row_card_view_layout.findViewById(R.id.cv_card_2);
        cv_merchandising = first_row_card_view_layout.findViewById(R.id.cv_card_3);
        iv_action_history = first_row_card_view_layout.findViewById(R.id.iv_card_1);
        iv_target_goals = first_row_card_view_layout.findViewById(R.id.iv_card_2);
        iv_journey_plan = first_row_card_view_layout.findViewById(R.id.iv_card_3);

        tv_title_card_1 = first_row_card_view_layout.findViewById(R.id.tv_card_1);
        tv_title_card_2 = first_row_card_view_layout.findViewById(R.id.tv_card_2);
        tv_title_card_3 = first_row_card_view_layout.findViewById(R.id.tv_card_3);


    }
    private void initListener() {
        rlBack.setOnClickListener(v ->
                finish()
        );
        li_timeline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MerchandisingActivity.this, WebViewActivity.class);
                String  URL="http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA";
                intent.putExtra("url", "http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA");
                startActivity(intent);
            }
        });

        cv_action_history.setOnClickListener(v -> {

            Intent intent = new Intent(MerchandisingActivity.this, ActionHistoryCustomerOperationDynamicActivity.class);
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

        cv_journey_plan.setOnClickListener(v -> {
            Intent intent = new Intent(MerchandisingActivity.this, JourneyPlanActivity.class);
            startActivity(intent);
        });


    }

    private void initActivityData() {

        setUpCustomerVisitReport();
        setUpTimeDurationReport();

    }

    private void setUpCustomerVisitReport() {
        int totalVisitCount = CustomerVisitStatusTableAdapter.getTotalVisitCount();
        int totalScheduledCus = CustomerTableAdapter.getScheduledCustomerCount();

        int totalScheduledVisits = CustomerVisitStatusTableAdapter.getScheduledVisitCount();
        int totalUnScheduledVisits = CustomerVisitStatusTableAdapter.getUnScheduledVisitCount();

        int pendingScheduledVisits = CustomerVisitStatusTableAdapter.getPendingVisitCount();


        int scheduledProductiveVisits = InvoiceHeaderTableAdapter.getScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());
        int unScheduledProductiveVisits = InvoiceHeaderTableAdapter.getUnScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());

        int scheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveScheduledVisitCount(LoginSharedPref.getRotProdmodes());
        int unScheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveUnScheduledVisitCount(LoginSharedPref.getRotProdmodes());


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

}