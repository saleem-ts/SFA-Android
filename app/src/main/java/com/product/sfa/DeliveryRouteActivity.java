package com.product.sfa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.product.sfa.KPIs.MyValueFormatter;
import com.product.sfa.KPIs.TotalChequeAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;

public class DeliveryRouteActivity extends AppCompatActivity  implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    public ProgressBar progressBar;
    String liNotProcessed, liCompleted, liPending, liCount, dayTarget,
            dayTargetAchieved, monthTarget, monthTargetAchieved, liRejected;
    LinearLayout li_timeline;
    LinearLayout ll_sales, ll_good_return, ll_bad_return, ll_foc, li_total_invoice_summary;
    LinearLayout li_ar;
    LinearLayout li_advance;
    RecyclerView rv_cheque;
    private RelativeLayout rl_title, rlBack;
    private TextView tv_activity_title;
    /// Parent Relative Layout
    private RelativeLayout rl_action_history, rl_order_report_parent, rl_settlement_report_parent, rl_target_goals;

    /// Deliveries layout
    TextView tv_planned_deliveries_amount, tv_view_target_goal_report_delv, tv_deliveries_amount, tv_not_delivery_value;
    private PieChart pie_load_report_deliveries;
    LinearLayout ll_deliveries, ll_not_delivery;
    RelativeLayout rl_deliveries_parent;
    /// Sales Summary UI
    private TextView tv_sales_total_invoice_value, tv_sales_value, tv_sales_good_return_value, tv_sales_bad_return_value,
            tv_sales_free_cost_value;

    /// Load In Report
    private TextView tv_total_load_value, tv_load_li_completed_value, tv_load_li_pending_value, tv_label_status_LoadIn,
            tv_load_li_not_processed_value,tv_load_li_rejected_value;
    private PieChart pie_load_report;
    LinearLayout ll_dispatch_total,li_on_call_layout;
    /// Load Transfer UIs
    private TextView tv_load_transfer_good_stock_value, tv_load_transfer_bad_stock_value, tv_label_status_Load_transfer;
    private RelativeLayout rl_load_transfer_good_stock, rl_load_transfer_bad_stock;

    /// Time Duration UI
    private TextView tv_total_time_hr_value, tv_total_time_min_value, tv_start_day_value, tv_spend_time_customer_value;
    LinearLayout li_duration,li_view_timeline;

    ///Total Invoice
    private BarChart bar_sales_job_report;
    private TextView tv_total_inv_amount, tv_no_of_invoice_hard_cash, tv_total_hard_cash, tv_total_pos_cash, tv_no_of_invoice_pos_cash,
            tv_total_online_pay_cash, tv_no_of_invoice_online_pay, tv_total_credit_cash, tv_no_of_invoice_credit_cash;
    RelativeLayout rl_total_invoice_payment_type;

    /// LoadOut Report Layout
    private TextView tv_label_status_visit_report, tv_load_out_good_stock_value, tv_load_out_bad_stock_value;
    private PieChart pie_load_out_good_stock_report, pie_load_out_bad_stock_report;
    private ImageView iv_end_stock_good, iv_end_stock_good_n, iv_offload_good_p, iv_offload_good_n, iv_adj_good, iv_adj_good_n, iv_load_out_gd, iv_no_load_out_gd, iv_no_load_out_bd, iv_load_out_bd;
    private ImageView iv_offload_bad, iv_offload_bad_n, iv_adj_bad, iv_adj_bad_n;
    RelativeLayout rl_load_out_good_stock, rl_load_out_bad_stock;

    /// Card Layout
    private CardView cv_action_history, cv_target_goals;

    /// Settlement Report UI
    private TextView tv_invoice_total_collected_count, tv_invoice_total_value, tv_settlement_cash_count,
            tv_settlement_total_cash_value, tv_settlement_credit_invoice_count, tv_settlement_credit_invoice_total_value;
    private TextView tv_total_cash_settlemnt, tv_total_collected_amt, tv_total_variance_Amt,
            tv_total_hard_cash_settlemnt, tv_hard_cash_collected_amt, tv_hard_cash_variance_Amt, tv_total_online_pay_cash_settlemnt,
            tv_online_pay_collected_amt, tv_online_pay_variance_Amt, tv_total_pos_cash_settlemnt, tv_pos_collected_amt, tv_pos_variance_Amt,
            tv_total_cheque_amt, tv_no_of_total_cheque, tv_nodata;

    private ArrayList<ARCollectionHeaderDataModel> paymentList = new ArrayList<>();

    private DeliveryChequeAdapter deliveryChequeAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_route);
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
        initCustomerRecyclerView();
    }

    @Override
    public void onBackPressed() {
        finish();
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
        View deliveries_delivery_layout = findViewById(R.id.deliveries_layout_delivery);
        View first_row_card_view_layout = findViewById(R.id.first_row_card_view_layout);
        View sales_summary_delivery_layout = findViewById(R.id.sales_job_report_delivery_layout);
        View total_invoice_delivery_layout = findViewById(R.id.total_invoice_report_delivery_layout);
        View load_in_report_delivery_layout = findViewById(R.id.load_report_delivery_layout);
        View load_transfer_report_delivery_layout = findViewById(R.id.load_transfer_delivery_report_layout);
        View load_out_report_delivery_layout = findViewById(R.id.load_out_delv_layout);
        View time_duration_delivery_layout = findViewById(R.id.time_duration_delv_report_layout);
        View settlement_delivery_layout = findViewById(R.id.settlement_delv_report_layout);


        /// First row card layout
        cv_action_history = first_row_card_view_layout.findViewById(R.id.cv_card_1);
        cv_target_goals = first_row_card_view_layout.findViewById(R.id.cv_card_2);

        //Deliveries Dashboard

        ll_deliveries = deliveries_delivery_layout.findViewById(R.id.ll_deliveries);
        ll_not_delivery = deliveries_delivery_layout.findViewById(R.id.ll_not_delivery);
        rl_deliveries_parent = deliveries_delivery_layout.findViewById(R.id.rl_deliveries_report);
        tv_planned_deliveries_amount = deliveries_delivery_layout.findViewById(R.id.tv_planned_deliveries_value);
        tv_deliveries_amount = deliveries_delivery_layout.findViewById(R.id.tv_deliveries_value);
        tv_not_delivery_value = deliveries_delivery_layout.findViewById(R.id.tv_not_delivery_value);
        tv_view_target_goal_report_delv = deliveries_delivery_layout.findViewById(R.id.tv_view_target_goal_report);

        /// Sales Job
        tv_sales_total_invoice_value = sales_summary_delivery_layout.findViewById(R.id.tv_sales_total_invoice_value);
        tv_sales_value = sales_summary_delivery_layout.findViewById(R.id.tv_sales_value);
        tv_sales_good_return_value = sales_summary_delivery_layout.findViewById(R.id.tv_sales_good_return_value);
        tv_sales_bad_return_value = sales_summary_delivery_layout.findViewById(R.id.tv_sales_bad_return_value);
        tv_sales_free_cost_value = sales_summary_delivery_layout.findViewById(R.id.tv_sales_free_cost_value);
        bar_sales_job_report = sales_summary_delivery_layout.findViewById(R.id.bar_sales_job_report);

        ll_sales = sales_summary_delivery_layout.findViewById(R.id.ll_sales);
        ll_good_return = sales_summary_delivery_layout.findViewById(R.id.ll_good_return);
        ll_bad_return = sales_summary_delivery_layout.findViewById(R.id.ll_bad_return);
        ll_foc = sales_summary_delivery_layout.findViewById(R.id.ll_foc);
        li_total_invoice_summary = sales_summary_delivery_layout.findViewById(R.id.li_total_invoice_summary);

        ///Total Invoice UI
        tv_total_inv_amount = total_invoice_delivery_layout.findViewById(R.id.tv_total_inv_amount);
        tv_no_of_invoice_hard_cash = total_invoice_delivery_layout.findViewById(R.id.tv_no_of_invoice_hard_cash);
        tv_total_hard_cash = total_invoice_delivery_layout.findViewById(R.id.tv_total_hard_cash);
        tv_total_pos_cash = total_invoice_delivery_layout.findViewById(R.id.tv_total_pos_cash);
        tv_no_of_invoice_pos_cash = total_invoice_delivery_layout.findViewById(R.id.tv_no_of_invoice_pos_cash);
        tv_total_online_pay_cash = total_invoice_delivery_layout.findViewById(R.id.tv_total_online_pay_cash);
        tv_no_of_invoice_online_pay = total_invoice_delivery_layout.findViewById(R.id.tv_no_of_invoice_online_pay);
        tv_total_credit_cash = total_invoice_delivery_layout.findViewById(R.id.tv_total_credit_cash);
        tv_no_of_invoice_credit_cash = total_invoice_delivery_layout.findViewById(R.id.tv_no_of_invoice_credit_cash);
        rl_total_invoice_payment_type = total_invoice_delivery_layout.findViewById(R.id.rl_total_invoice_payment_type);

        /// Load In cast
        pie_load_report = load_in_report_delivery_layout.findViewById(R.id.pie_load_report);
        tv_total_load_value = load_in_report_delivery_layout.findViewById(R.id.tv_total_load_value);
        tv_load_li_completed_value = load_in_report_delivery_layout.findViewById(R.id.tv_load_li_completed_value);
        tv_load_li_pending_value = load_in_report_delivery_layout.findViewById(R.id.tv_load_li_pending_value);
        tv_load_li_not_processed_value = load_in_report_delivery_layout.findViewById(R.id.tv_load_li_not_processed_value);
        ll_dispatch_total = load_in_report_delivery_layout.findViewById(R.id.ll_dispatch_total);
        tv_label_status_LoadIn = load_in_report_delivery_layout.findViewById(R.id.tv_label_status_LoadIn);
        tv_load_li_rejected_value = load_in_report_delivery_layout.findViewById(R.id.tv_load_li_rejected_value);

        /// Load Transfer
        rl_load_transfer_bad_stock = load_transfer_report_delivery_layout.findViewById(R.id.rl_load_transfer_bad_stock);
        rl_load_transfer_good_stock = load_transfer_report_delivery_layout.findViewById(R.id.rl_load_transfer_good_stock);
        tv_load_transfer_good_stock_value = load_transfer_report_delivery_layout.findViewById(R.id.tv_load_transfer_good_stock_value);
        tv_load_transfer_bad_stock_value = load_transfer_report_delivery_layout.findViewById(R.id.tv_load_transfer_bad_stock_value);
        tv_label_status_Load_transfer = load_transfer_report_delivery_layout.findViewById(R.id.tv_label_status_Load_transfer);

        /// LoadOut UI Cast
//        tv_load_out_good_stock_value = load_out_layout.findViewById(R.id.tv_load_out_good_stock_value);
//        tv_load_out_bad_stock_value = load_out_layout.findViewById(R.id.tv_load_out_bad_stock_value);
//        pie_load_out_good_stock_report = load_out_layout.findViewById(R.id.pie_load_out_good_stock_report);
//        pie_load_out_bad_stock_report = load_out_layout.findViewById(R.id.pie_load_out_bad_stock_report);
        iv_end_stock_good = load_out_report_delivery_layout.findViewById(R.id.iv_end_stock_good);
        iv_end_stock_good_n = load_out_report_delivery_layout.findViewById(R.id.iv_end_stock_good_n);
        iv_offload_good_p = load_out_report_delivery_layout.findViewById(R.id.iv_offload_good_p);
        iv_offload_good_n = load_out_report_delivery_layout.findViewById(R.id.iv_offload_good_n);
        iv_adj_good = load_out_report_delivery_layout.findViewById(R.id.iv_adj_good);
        iv_adj_good_n = load_out_report_delivery_layout.findViewById(R.id.iv_adj_good_n);
        iv_offload_bad = load_out_report_delivery_layout.findViewById(R.id.iv_offload_bad);
        iv_offload_bad_n = load_out_report_delivery_layout.findViewById(R.id.iv_offload_bad_n);
        iv_adj_bad = load_out_report_delivery_layout.findViewById(R.id.iv_adj_bad);
        iv_adj_bad_n = load_out_report_delivery_layout.findViewById(R.id.iv_adj_bad_n);
        rl_load_out_good_stock = load_out_report_delivery_layout.findViewById(R.id.rl_load_out_good_stock);
        rl_load_out_bad_stock = load_out_report_delivery_layout.findViewById(R.id.rl_load_out_bad_stock);
        iv_load_out_gd = load_out_report_delivery_layout.findViewById(R.id.iv_load_out_gd);
        iv_no_load_out_gd = load_out_report_delivery_layout.findViewById(R.id.iv_no_load_out_gd);
        iv_no_load_out_bd = load_out_report_delivery_layout.findViewById(R.id.iv_no_load_out_bd);
        iv_load_out_bd = load_out_report_delivery_layout.findViewById(R.id.iv_load_out_bd);
        tv_label_status_visit_report = load_out_report_delivery_layout.findViewById(R.id.tv_label_status_visit_report);

        /// Time Duration UI cast
        tv_total_time_hr_value = time_duration_delivery_layout.findViewById(R.id.tv_total_time_hr_value);
        tv_total_time_min_value = time_duration_delivery_layout.findViewById(R.id.tv_total_time_min_value);
        tv_start_day_value = time_duration_delivery_layout.findViewById(R.id.tv_start_day_value);
        tv_spend_time_customer_value = time_duration_delivery_layout.findViewById(R.id.tv_spend_time_customer_value);
        li_timeline = time_duration_delivery_layout.findViewById(R.id.li_timeline);
        li_duration = time_duration_delivery_layout.findViewById(R.id.li_duration);
        li_view_timeline = time_duration_delivery_layout.findViewById(R.id.ll_view_timeline);

        /// Settlement UI cast
//        tv_invoice_total_collected_count = settlement_report_layout.findViewById(R.id.tv_invoice_total_collected_count);
//        tv_invoice_total_value = settlement_report_layout.findViewById(R.id.tv_invoice_total_value);
//        tv_settlement_cash_count = settlement_report_layout.findViewById(R.id.tv_settlement_cash_count);
//        tv_settlement_credit_invoice_count = settlement_report_layout.findViewById(R.id.tv_settlement_credit_invoice_count);
//        tv_settlement_credit_invoice_total_value = settlement_report_layout.findViewById(R.id.tv_settlement_credit_invoice_total_value);
//        tv_settlement_total_cash_value = settlement_report_layout.findViewById(R.id.tv_settlement_total_cash_value);
        tv_total_cash_settlemnt = settlement_delivery_layout.findViewById(R.id.tv_total_cash_settlemnt);
        tv_total_collected_amt = settlement_delivery_layout.findViewById(R.id.tv_total_collected_amt);
        tv_total_variance_Amt = settlement_delivery_layout.findViewById(R.id.tv_total_variance_Amt);
        tv_total_hard_cash_settlemnt = settlement_delivery_layout.findViewById(R.id.tv_total_hard_cash_settlemnt);
        tv_hard_cash_collected_amt = settlement_delivery_layout.findViewById(R.id.tv_hard_cash_collected_amt);
        tv_hard_cash_variance_Amt = settlement_delivery_layout.findViewById(R.id.tv_hard_cash_variance_Amt);
        tv_total_online_pay_cash_settlemnt = settlement_delivery_layout.findViewById(R.id.tv_total_online_pay_cash_settlemnt);
        tv_online_pay_collected_amt = settlement_delivery_layout.findViewById(R.id.tv_online_pay_collected_amt);
        tv_online_pay_variance_Amt = settlement_delivery_layout.findViewById(R.id.tv_online_pay_variance_Amt);
        tv_total_pos_cash_settlemnt = settlement_delivery_layout.findViewById(R.id.tv_total_pos_cash_settlemnt);
        tv_pos_collected_amt = settlement_delivery_layout.findViewById(R.id.tv_pos_collected_amt);
        tv_pos_variance_Amt = settlement_delivery_layout.findViewById(R.id.tv_pos_variance_Amt);
        tv_total_cheque_amt = settlement_delivery_layout.findViewById(R.id.tv_total_cheque_amt);
        tv_no_of_total_cheque = settlement_delivery_layout.findViewById(R.id.tv_no_of_total_cheque);
        rv_cheque = settlement_delivery_layout.findViewById(R.id.rv_cheque);
        tv_nodata = settlement_delivery_layout.findViewById(R.id.tv_nodata);

    }
    private void initActivityData() {
        setUpTimeDurationReport();
        LoadCountPhpCall();
        chequeDetailLocalData();
        settlementDetailPhpCall();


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
    private void setUpLoadReport() {
        tv_load_li_completed_value.setText(liCompleted);
        tv_load_li_not_processed_value.setText(liNotProcessed);
        tv_total_load_value.setText(liCount);
        tv_load_li_pending_value.setText(liPending);
        tv_load_li_rejected_value.setText(liRejected);


        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors));
        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {

            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_yr));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_gr));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_gy));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_re));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_g));
        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_y));
        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_r));
        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_reject));
        }else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_CP));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_CNP));
        }else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_CRE));
        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_PNP));
        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_PREJ));
        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChartLoadin(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_NPREJ));
        }
        pie_load_report.invalidate();

    }
    private void drawPieChartLoadin(ArrayList<PieEntry> entries,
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

    private void chequeDetailLocalData() {
        try {


            paymentList.clear();
            paymentList.addAll(ARCollectionHeaderTableAdapter.getAllCollectionChequeDetailsKpiData());
            deliveryChequeAdapter.notifyDataSetChanged();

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
    private void settlementDetailLocalData() {
        String totalHcAmount = InvoiceHeaderTableAdapter.getTotalHcAmount();
        tv_total_hard_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalHcAmount)));
        String totalPOSAmount = InvoiceHeaderTableAdapter.getTotalPOSAmount();
        tv_total_pos_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalPOSAmount)));
        String totalOPAmount = InvoiceHeaderTableAdapter.getTotalOPAmount();
        tv_total_online_pay_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalOPAmount)));
        Double totalCash = Double.parseDouble(totalHcAmount) + Double.parseDouble(totalPOSAmount) + Double.parseDouble(totalOPAmount);
        tv_total_cash_settlemnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCash));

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
            tv_label_status_LoadIn.setVisibility(View.INVISIBLE);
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
            tv_label_status_LoadIn.setVisibility(View.VISIBLE);
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }
    }
    private void LoadOutGdCountPhpCall() {
        progressBar.setCancelable(false);
        // progressBar.show();

        String udpId = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            tv_label_status_visit_report.setVisibility(View.INVISIBLE);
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
            tv_label_status_visit_report.setVisibility(View.VISIBLE);
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }
    }
    private void initCustomerRecyclerView() {
        rv_cheque.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        deliveryChequeAdapter = new DeliveryChequeAdapter(this, paymentList);
        rv_cheque.setAdapter(deliveryChequeAdapter);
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
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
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
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }
    }
    private void LoadOutBdCountPhpCall() {
        progressBar.setCancelable(false);
        // progressBar.show();

        String udpId = StartEndDayProcessSharedPref.getUdpId();
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            tv_label_status_visit_report.setVisibility(View.INVISIBLE);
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
            tv_label_status_visit_report.setVisibility(View.VISIBLE);
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String string, String string1, String string2, String s, String s1) {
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

            }else if (String.valueOf(tag).equals(Constants.SettlementKpiTag)) {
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
                        } else {

                            chequeDetailLocalData();
                        }

                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            } else if (String.valueOf(tag).equals(Constants
                    .ChequeDetailsKpiTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tv_nodata.setVisibility(View.VISIBLE);
                } else {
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
                    deliveryChequeAdapter.notifyDataSetChanged();

                }
            }else if (tag == Constants.LoadOutGdCountTag) {
                if (!response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutGdCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res[0][0].equals("1")) {
                        iv_load_out_gd.setVisibility(View.VISIBLE);
                        iv_no_load_out_gd.setVisibility(View.GONE);

                    } else {
                        iv_load_out_gd.setVisibility(View.GONE);
                        iv_no_load_out_gd.setVisibility(View.VISIBLE);
                    }

                    if (res[0][1].equals("1")) {
                        iv_end_stock_good.setVisibility(View.VISIBLE);
                        iv_end_stock_good_n.setVisibility(View.GONE);
                    } else {
                        iv_end_stock_good_n.setVisibility(View.VISIBLE);
                        iv_end_stock_good.setVisibility(View.GONE);
                    }

                    if (res[0][2].equals("1")) {
                        iv_offload_good_p.setVisibility(View.VISIBLE);
                        iv_offload_good_n.setVisibility(View.GONE);
                    } else {
                        iv_offload_good_n.setVisibility(View.VISIBLE);
                        iv_offload_good_p.setVisibility(View.GONE);
                    }

                    if (res[0][3].equals("1")) {
                        iv_adj_good.setVisibility(View.VISIBLE);
                        iv_adj_good_n.setVisibility(View.GONE);
                    } else {
                        iv_adj_good_n.setVisibility(View.VISIBLE);
                        iv_adj_good.setVisibility(View.GONE);
                    }

                    LoadOutBdCountPhpCall();


                }
            }

        }catch (Exception ex)
        {
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}