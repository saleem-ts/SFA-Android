package com.product.sfa.KPIs;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.CombinedData;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.product.sfa.ActionHistoryHomeDynamic.ActionHistoryCustomerOperationDynamicActivity;
import com.product.sfa.KPIs.ARCollectionKPI.ARCollectionKPIActivity;
import com.product.sfa.KPIs.ActualVisit.ActualVisitActivity;
import com.product.sfa.KPIs.InvoicesKPI.InvoiceKPIActivity;
import com.product.sfa.KPIs.JourneyPlan.JourneyPlanActivity;
import com.product.sfa.KPIs.LoadIn.LoadInActivity;
import com.product.sfa.KPIs.Orders.OrderKPIActivity;
import com.product.sfa.KPIs.OutstandingKpi.OustandingDOActivity;
import com.product.sfa.KPIs.PlannedVisits.PlanningVisitActivity;
import com.product.sfa.KPIs.PromotionNormal.PromotionActivity;
import com.product.sfa.KPIs.SpecialPricing.KPISpecialPricingActivity;
import com.product.sfa.KPIs.TargetNdGoals.IntegerValueFormatter;
import com.product.sfa.KPIs.TargetNdGoals.TargetAndGoalsActivity;
import com.product.sfa.KPIs.VantoVan.VanToVanActivity;
import com.product.sfa.KPIs.adavancekpi.AdvanceCollectionKpi;
import com.product.sfa.KPIs.custimeduration.CustomerTimeDurationActivity;
import com.product.sfa.KPIs.loadoutkpi.gdstockkpi.LoadOutGdHeaderKpiActivity;
import com.product.sfa.KPIs.loadtransfer.LoadTansferHeaderKpiActivity;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.WebViewActivity;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import com.product.sfa.utils.multilanguage.AppCompact;

import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;




import static com.product.sfa.utils.MyApplication.URL;

public class KPIDeliveryActivity extends AppCompact implements
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
        Animation fadeInAnimaion;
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
        /// Load Report UI
        private TextView tv_total_load_value, tv_load_li_completed_value, tv_load_li_pending_value, tv_label_status_LoadIn,
                tv_load_li_not_processed_value,tv_load_li_rejected_value;
        LinearLayout ll_dispatch_total,li_on_call_layout;
        ///Total Invoice UI
        private PieChart pie_load_report;
        /// Sales Job UI
        private TextView tv_sales_total_invoice_value, tv_sales_value, tv_sales_good_return_value, tv_sales_bad_return_value,
                tv_sales_free_cost_value;
        private BarChart bar_sales_job_report;
        private TextView tv_total_inv_amount, tv_no_of_invoice_hard_cash, tv_total_hard_cash, tv_total_pos_cash, tv_no_of_invoice_pos_cash,
                tv_total_online_pay_cash, tv_no_of_invoice_online_pay, tv_total_credit_cash, tv_no_of_invoice_credit_cash;
        RelativeLayout rl_total_invoice_payment_type;
        /// Order Report UI
        private TextView tv_order_count,tv_quatation_count;
        private RelativeLayout rl_orders;
        // AR report UI
        private TextView tv_total_ar_value, tv_no_of_total_ar, tv_total_amount_value, tv_ar_hard_cash_value, tv_no_of_ar_hard_cash, tv_ar_cheque_value,
                tv_no_of_ar_cheque, tv_total_online_pay_cash_ar_report, tv_no_of_ar_online_pay, tv_total_pos_cash_ar_report, tv_no_of_ar_pos_cash;
        private PieChart pie_ar_report;
        // Advance Payment report UI
        private TextView tv_adv_layout_title, tv_total_adv_value, tv_no_of_total_adv, tv_adv_total_amount_value,
                tv_adv_hard_cash_value, tv_no_of_adv_hard_cash, tv_adv_cheque_value, tv_no_of_adv_cheque, tv_total_online_pay_cash_adv_report, tv_no_of_adv_online_pay, tv_total_pos_cash_adv_report, tv_no_of_adv_pos_cash, tv_ar_amt_sep;
        private PieChart pie_adv_report;
        /// Load Transfer UIs
        private TextView tv_load_transfer_good_stock_value, tv_load_transfer_bad_stock_value, tv_label_status_Load_transfer;
        private RelativeLayout rl_load_transfer_good_stock, rl_load_transfer_bad_stock;
        //VantoVanTransfer
        private TextView tv_vantovan_transfer_in_value, tv_vantovan_transfer_out_value;
        private RelativeLayout rl_vantovan_transfer_in, rl_vantovan_transfer_out;
        //    Inventory Reconfirmation
        private TextView tv_inventory_reconfirmation_good_stock_value;
        private RelativeLayout rl_inventory_reconfirmation_header;
        /// LoadOut Report Layout
        private TextView tv_label_status_visit_report, tv_load_out_good_stock_value, tv_load_out_bad_stock_value;
        private PieChart pie_load_out_good_stock_report, pie_load_out_bad_stock_report;
        private ImageView iv_end_stock_good, iv_end_stock_good_n, iv_offload_good_p, iv_offload_good_n, iv_adj_good, iv_adj_good_n, iv_load_out_gd, iv_no_load_out_gd, iv_no_load_out_bd, iv_load_out_bd;
        private ImageView iv_offload_bad, iv_offload_bad_n, iv_adj_bad, iv_adj_bad_n;
        RelativeLayout rl_load_out_good_stock, rl_load_out_bad_stock;
        /// Time Duration UI
        private TextView tv_total_time_hr_value, tv_total_time_min_value, tv_start_day_value, tv_spend_time_customer_value;
        LinearLayout li_duration,li_view_timeline;
        /// Settlement Report UI
        private TextView tv_invoice_total_collected_count, tv_invoice_total_value, tv_settlement_cash_count,
                tv_settlement_total_cash_value, tv_settlement_credit_invoice_count, tv_settlement_credit_invoice_total_value;
        private TextView tv_total_cash_settlemnt, tv_total_collected_amt, tv_total_variance_Amt,
                tv_total_hard_cash_settlemnt, tv_hard_cash_collected_amt, tv_hard_cash_variance_Amt, tv_total_online_pay_cash_settlemnt,
                tv_online_pay_collected_amt, tv_online_pay_variance_Amt, tv_total_pos_cash_settlemnt, tv_pos_collected_amt, tv_pos_variance_Amt,
                tv_total_cheque_amt, tv_no_of_total_cheque, tv_nodata;

        private TotalChequeAdapter totalChequeAdapter;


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
        /// Card Layout
        private CardView cv_action_history,cvAttachSignCopy, cv_target_goals, cv_journey_plan, cv_Route_deliveries,cv_Standardprice,cv_Stampedcopy, cv_Merchandising,cv_Outstanding,cv_Special_pricing,cv_Order_status,cv_Promotions;
        private ImageView iv_action_history, iv_target_goals, iv_journey_plan;
        private TextView tv_title_card_1, tv_title_card_2, tv_title_card_3;

        private ArrayList<ARCollectionHeaderDataModel> paymentList = new ArrayList<>();

        /// Outstanding layout
        TextView  tv_view_outstanding_detail_report,tv_due_amount,tv_overdue_value,tv_total_outstanding_amount;
        private PieChart pie_load_report_outstanding;
        LinearLayout ll_sales_out, ll_good_return_out;
        RelativeLayout rl_outstanding_parent;

        /// Deliveries layout
        TextView tv_planned_deliveries_amount,tv_deliveries_amount,tv_not_delivery_value,tv_view_delivery_detail_report;
        private PieChart pie_load_report_deliveries;
        TextView tv_PD_count;
        RelativeLayout rl_deliveries_parent,rl_detail_delivery;

        /// Order Request UI
        private TextView  tv_sales_order_count,tv_quotation_count;
        private RelativeLayout rl_sales_orders,rl_quotation;

        /// Ar receivable
        private TextView  tv_ar_rec_total_invoice_value,tv_ar_rec_hard_cash_value,tv_ar_rec_online_payment_value,tv_ar_rec_pos_value,tv_ar_rec_cheque_value
                ;
        private RelativeLayout rl_ar_rec_parent;
        private PieChart pie_load_report_ar_rec;
        int HC,POS,OP,CH;
        double HCamt,POSamt,OPamt,CHamt;


        private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
        private ArrayList<ARCollectionHeaderDataModel> arRecList = new ArrayList<>();
        private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
        int Due,Overdue;
        double OverdueAmt,DueAmt;


        private ArrayList<RecentSalesHomeModel> recent_list1 = new ArrayList<>();
        private ArrayList<RecentSalesHomeModel> recent_list2 = new ArrayList<>();
        private ArrayList<RecentSalesHomeModel> recent_list3 = new ArrayList<>();
        private ArrayList<RecentSalesHomeModel> recent_list4 = new ArrayList<>();
        int FD,PD,ND;





        @RequiresApi(api = Build.VERSION_CODES.O)
@Override
protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_k_p_i_delivery);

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
        RecentOrderDeliveryHeaderTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        CustomerTransactionMasterTableAdapter.init(this);
        cast();
        initListener();
        InvReconfirmationHeaderTableAdapter.init(this);
        initActivityData();
        getCustomerArRecDetailFromDB();
        getCustomerARDataFromDB();
        getRoutedeliveries();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
}

        private void getRoutedeliveries() {

                recent_list1.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("FD"));
                recent_list2.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("PD"));
                recent_list3.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("OP"));
                recent_list4.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("ND"));
                FD = recent_list1.size();
                PD = recent_list2.size();
                ND = recent_list3.size() + recent_list4.size();
//FD=5;
//PD=0;
//ND=5;
                tv_deliveries_amount.setText(String.valueOf(FD));
                tv_PD_count.setText(String.valueOf(PD));
                tv_not_delivery_value .setText(String.valueOf(ND));
                tv_planned_deliveries_amount .setText(String.valueOf(ND+FD+PD));


                setPieChartReportDelivery();
        }


        private void setPieChartReportDelivery() {

                ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
                //     try {
                if (Float.parseFloat(String.valueOf(FD)) > 0 && Float.parseFloat(String.valueOf(ND)) > 0 &&
                        Float.parseFloat(String.valueOf(PD)) > 0 ) {
                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(FD)), ""));
                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(ND)), ""));
                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(PD)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors11));
                }
                else if (Float.parseFloat(String.valueOf(FD)) <= 0 && Float.parseFloat(String.valueOf(ND)) > 0 && Float.parseFloat(String.valueOf(PD)) > 0 ) {

                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(ND)), ""));
                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(PD)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors21));
                }
                else if (Float.parseFloat(String.valueOf(FD)) <= 0 && Float.parseFloat(String.valueOf(ND)) <= 0 && Float.parseFloat(String.valueOf(PD)) > 0 ) {


                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(PD)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors22));
                }
                else if (Float.parseFloat(String.valueOf(ND)) <= 0 && Float.parseFloat(String.valueOf(FD)) > 0 && Float.parseFloat(String.valueOf(PD)) > 0 ) {

                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(FD)), ""));
                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(PD)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors41));
                }
                else if (Float.parseFloat(String.valueOf(PD)) <= 0 && Float.parseFloat(String.valueOf(ND)) <= 0 && Float.parseFloat(String.valueOf(FD)) > 0 ) {


                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(FD)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors51));
                }
                else if (Float.parseFloat(String.valueOf(PD)) <= 0 && Float.parseFloat(String.valueOf(FD)) > 0 && Float.parseFloat(String.valueOf(ND)) > 0 ) {

                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(FD)), ""));
                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(ND)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors61));
                }
                else if (Float.parseFloat(String.valueOf(PD)) <= 0 && Float.parseFloat(String.valueOf(FD)) <= 0 && Float.parseFloat(String.valueOf(ND)) > 0 ) {


                        entries.add(new PieEntry(Float.parseFloat(String.valueOf(ND)), ""));
                        drawPieChart(entries, pie_load_report_deliveries, "",
                                getResources().getIntArray(R.array.load_colors31));
                }
                pie_load_report_deliveries.invalidate();

//        }catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
//
//        }

        }


        //Outstanding
        @RequiresApi(api = Build.VERSION_CODES.O)
        private void getCustomerARDataFromDB() {
                masterList.clear();
                masterList = ARCollectionTableMasterAdapter.getARMasterData1();
                //masterListOrderByBal.clear();
                //masterListOrderByBal = ARCollectionTableMasterAdapter.getARMasterDataOrderByBal(cusID);
                getCustomerData();
//        tvAmount.setText(String.format("%s %s", getString(R.string.aed), getTotalBalance()));

        }
        @RequiresApi(api = Build.VERSION_CODES.O)
        private void getCustomerData() {
//        clearData();
                for (int i = 0; i < masterList.size(); i++) {
                        ArCollectionArrayList model = new ArCollectionArrayList();
//
                        if (CheckDueDays(Long.parseLong(masterList.get(i).getCustomer_credit_days()),masterList.get(i).getDate())) {
                                model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                        }else {
                                model.setDueOverDueStatus(getResources().getString(R.string.Due));

                        }
                        model.setBalAmount(masterList.get(i).getInvBalance());
                        item_list.add(model);
                }
                getCustomerARDataFromDB1();



        }
        private void getCustomerARDataFromDB1(){
                double totalDueAmt = 0.0;
                double totalOverdueAmt = 0.0;
                for (int i=0; i<item_list.size();i++){
                        if (item_list.get(i).getDueOverDueStatus().equals(getResources().getString(R.string.Due))){
//                DueAmt=Double.parseDouble(item_list.get(i).getBalAmount());
                                double dueAmount = Double.parseDouble(item_list.get(i).getBalAmount());
                                totalDueAmt += dueAmount;
                                Due++;
                        }
                        else {
//                OverdueAmt=Double.parseDouble(item_list.get(i).getBalAmount());
                                double overdueAmount = Double.parseDouble(item_list.get(i).getBalAmount());
                                totalOverdueAmt += overdueAmount;
                                Overdue++;

                        }
                }
                double total= totalDueAmt+totalOverdueAmt;



                tv_due_amount.setText(Due+"/"+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalDueAmt));
                tv_overdue_value.setText(Overdue+"/"+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalOverdueAmt));
                tv_total_outstanding_amount.setText(Due+Overdue + "/" + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));


                setPieChartReport();
        }

        private void drawPieChartOutstanding(ArrayList<PieEntry> entries,
                                             PieChart pieChart, String chartName, int[] colorArray) {


                PieDataSet pieDataSet = new PieDataSet(entries, chartName);

                PieData data = new PieData(pieDataSet);
                pieChart.setData(data); // set the data and list of labels into chart
                // bardatasetsetStackLabels(labels);
                pieChart.getDescription().setText("");  // set the description
                pieDataSet.setColors(colorArray);
                pieChart.getLegend().setEnabled(false);
                data.setValueTextColor(Color.BLACK);
                data.setValueTextSize(10f);

//        Legend legend = barChart.getLegend();
//        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
                // PieData pieData = new PieData(pieDataSet);

//        data.setValueFormatter(new MyValueFormatter());
                data.setValueFormatter(new IntegerValueFormatter());

                pieChart.setData(data);
                pieChart.getDescription().setEnabled(false);

        }
        private void setPieChartReport() {

                ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
                try {
                        if (Integer.parseInt(String.valueOf(Overdue)) > 0 &&
                                Integer.parseInt(String.valueOf(Due)) > 0){
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Overdue)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Due)), ""));
                                drawPieChartOutstanding(entries, pie_load_report_outstanding, "",
                                        getResources().getIntArray(R.array.load_colors_yrO));
                        } else if (Integer.parseInt(String.valueOf(Overdue)) == 0 &&
                                Integer.parseInt(String.valueOf(Due)) > 0 ) {


                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Due)), ""));
                                drawPieChartOutstanding(entries, pie_load_report_outstanding, "",
                                        getResources().getIntArray(R.array.load_colors_yrDue));
                        }else if (Integer.parseInt(String.valueOf(Overdue)) > 0 &&
                                Integer.parseInt(String.valueOf(Due)) == 0 ) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Overdue)), ""));
                                drawPieChartOutstanding(entries, pie_load_report_outstanding, "",
                                        getResources().getIntArray(R.array.load_colors_yrOverDue));
                        }
                        pie_load_report_outstanding.invalidate();
                }catch (Exception e){}
        }

        @RequiresApi(api = Build.VERSION_CODES.O)
        private boolean CheckDueDays(long credilitlimitdays,String date) {

                boolean exceeded = false;

                if (masterList.size() > 0) {
                        String invdate = "";
                        DateTimeModel model1 = new DateTimeModel();
                        model1.setValue(date);
                        model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                        model1.setToFormat("dd MMM yyyy");
                        invdate = invdate + DateTimeUtils.parseTwoDateFormats(model1);


                        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("dd MMM yyyy", Locale.US);
                        Date date1 = null;
                        try {
                                date1 = sdf.parse(invdate);
                        } catch (ParseException e) {
                                e.printStackTrace();
                        }
                        Date date2 = Calendar.getInstance().getTime(); // Get the current date

                        // Calculate the difference in days
                        long diff = date2.getTime() - date1.getTime();
                        long daysBetween = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                        if (credilitlimitdays < daysBetween) {
                                exceeded = true;
                        }
                        String s = "";

                        return exceeded;
                } else {
                        return exceeded;
                }
        }

        @RequiresApi(api = Build.VERSION_CODES.O)

        //ArRecDetail
        private void getCustomerArRecDetailFromDB() {
                arRecList.clear();
                arRecList = ARCollectionHeaderTableAdapter.getArRecDetail();

                for (int i=0; i<arRecList.size();i++){
                        if (arRecList.get(i).getCashSubType().equals("HC")){
                                HC++;
                                HCamt=Double.parseDouble(arRecList.get(i).getTotalCollectedAmount());
                        }
                        else if(arRecList.get(i).getCashSubType().equals("OP")){
                                OP++;
                                OPamt=Double.parseDouble(arRecList.get(i).getTotalCollectedAmount());
                        }else if(arRecList.get(i).getCashSubType().equals("POS")){
                                POS++;
                                POSamt=Double.parseDouble(arRecList.get(i).getTotalCollectedAmount());
                        }else if(arRecList.get(i).getCashSubType().equals("CH")){
                                CH++;
                                CHamt=Double.parseDouble(arRecList.get(i).getTotalCollectedAmount());
                        }
                }
                double total= HCamt+OPamt+POSamt+CHamt;
                DecimalFormat df = new DecimalFormat("#.##");
                total = Double.parseDouble(df.format(total));

                tv_ar_rec_hard_cash_value.setText(HC+"/"+HCamt);
                tv_ar_rec_online_payment_value.setText(OP+"/"+OPamt);
                tv_ar_rec_pos_value.setText(POS+"/"+POSamt);
                tv_ar_rec_cheque_value.setText(CH+"/"+CHamt);
                tv_ar_rec_total_invoice_value.setText(HC+OP+POS+CH + "/" +total);

                setPieArChartReport();
        }

        private void drawPieArChart(ArrayList<PieEntry> entries,
                                    PieChart pieChart, String chartName, int[] colorArray) {


                PieDataSet pieDataSet = new PieDataSet(entries, chartName);

                PieData data = new PieData(pieDataSet);
                pieChart.setData(data); // set the data and list of labels into chart
                // bardatasetsetStackLabels(labels);
                pieChart.getDescription().setText("");  // set the description
                pieDataSet.setColors(colorArray);
                pieChart.getLegend().setEnabled(false);
                data.setValueTextColor(Color.BLACK);
                data.setValueTextSize(10f);

//        Legend legend = barChart.getLegend();
//        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
                // PieData pieData = new PieData(pieDataSet);
//        data.setValueFormatter(new MyValueFormatter());
                data.setValueFormatter(new IntegerValueFormatter());
                pieChart.setData(data);
                pieChart.getDescription().setEnabled(false);

        }
        private void setPieArChartReport() {

                ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
                try {
                        if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors));
                        } else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) > 0) {

                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_yr));
                        } else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(CH)) > 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_gr));
                        } else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_gy));
                        } else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_re));
                        } else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_g));
                        } else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_y));
                        } else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_r));
                        } else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_reject));
                        }else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_CP));
                        } else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_CNP));
                        }else if (Integer.parseInt(String.valueOf(OP)) > 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(OP)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_CRE));
                        }else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) == 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_PNP));
                        }else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) > 0 &&
                                Integer.parseInt(String.valueOf(HC)) == 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(POS)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_PREJ));
                        }else if (Integer.parseInt(String.valueOf(OP)) == 0 && Integer.parseInt(String.valueOf(POS)) == 0 &&
                                Integer.parseInt(String.valueOf(HC)) > 0 && Integer.parseInt(String.valueOf(CH)) > 0) {
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(HC)), ""));
                                entries.add(new PieEntry(Integer.parseInt(String.valueOf(CH)), ""));
                                drawPieArChart(entries, pie_load_report_ar_rec, "",
                                        getResources().getIntArray(R.array.load_colors_NPREJ));
                        }
                        pie_load_report_ar_rec.invalidate();

                }catch (Exception e){}

        }


        @Override
        public void onBackPressed() {
                finish();
        }

        private void cast() {
                fadeInAnimaion= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
                View abl_title_layout = findViewById(R.id.abl_title_layout);
                tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
                rl_title = abl_title_layout.findViewById(R.id.rl_title);
                rlBack = abl_title_layout.findViewById(R.id.rl_back);

                rl_action_history = findViewById(R.id.rl_action_history);
                rl_target_goals = findViewById(R.id.rl_target_goals);
                progressBar = new ProgressBar(this);

                /// Layout Parent Views
                View customer_visit_layout = findViewById(R.id.customer_visit_layout);
                View productive_visit_layout = findViewById(R.id.productive_visit_layout);
                View load_report_layout = findViewById(R.id.load_report_layout);
                View load_out_layout = findViewById(R.id.load_out_layout);
                View sales_job_report_layout = findViewById(R.id.sales_job_report_layout);
                View total_invoice_report_layout = findViewById(R.id.total_invoice_report_layout);
                View order_report_layout = findViewById(R.id.order_report_layout);
                View order_request_layout = findViewById(R.id.order_request_report_layout);
                View ar_report_layout = findViewById(R.id.ar_report_layout);
                View ar_rec_report_layout = findViewById(R.id.ar_rec_report_layout);
                View load_transfer_report_layout = findViewById(R.id.load_transfer_report_layout);
                View van_transfer_report_layout=findViewById(R.id.van_transfer_report_layout);
                View time_duration_report_layout = findViewById(R.id.time_duration_report_layout);
                View settlement_report_layout = findViewById(R.id.settlement_report_layout);
                View target_goal_report_layout = findViewById(R.id.target_goals_layout);
                View adv_payment_layout = findViewById(R.id.adv_payment_layout);
                View first_row_card_layout = findViewById(R.id.first_row_card_layout);
                View merchandising_layout = findViewById(R.id.merchandising_layout_kpi);
                View outstanding_layout = findViewById(R.id.outstanding_layout_kpi);
                View deliveries_layout = findViewById(R.id.deliveries_layout_kpi);
                View inventory_reconfirmation_report_layout = findViewById(R.id.inventory_reconfirmation_report_layout);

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
                //  pie_prod_visit_report = productive_visit_layout.findViewById(R.id.pie_prod_visit_report);

                /// Load UI cast
                pie_load_report = load_report_layout.findViewById(R.id.pie_load_report);
                tv_total_load_value = load_report_layout.findViewById(R.id.tv_total_load_value);
                tv_load_li_completed_value = load_report_layout.findViewById(R.id.tv_load_li_completed_value);
                tv_load_li_pending_value = load_report_layout.findViewById(R.id.tv_load_li_pending_value);
                tv_load_li_not_processed_value = load_report_layout.findViewById(R.id.tv_load_li_not_processed_value);
                ll_dispatch_total = load_report_layout.findViewById(R.id.ll_dispatch_total);
                tv_label_status_LoadIn = load_report_layout.findViewById(R.id.tv_label_status_LoadIn);
                tv_load_li_rejected_value = load_report_layout.findViewById(R.id.tv_load_li_rejected_value);

                /// Sales Job
                tv_sales_total_invoice_value = sales_job_report_layout.findViewById(R.id.tv_sales_total_invoice_value);
                tv_sales_value = sales_job_report_layout.findViewById(R.id.tv_sales_value);
                tv_sales_good_return_value = sales_job_report_layout.findViewById(R.id.tv_sales_good_return_value);
                tv_sales_bad_return_value = sales_job_report_layout.findViewById(R.id.tv_sales_bad_return_value);
                tv_sales_free_cost_value = sales_job_report_layout.findViewById(R.id.tv_sales_free_cost_value);
                bar_sales_job_report = sales_job_report_layout.findViewById(R.id.bar_sales_job_report);

                ll_sales = sales_job_report_layout.findViewById(R.id.ll_sales);
                ll_good_return = sales_job_report_layout.findViewById(R.id.ll_good_return);
                ll_bad_return = sales_job_report_layout.findViewById(R.id.ll_bad_return);
                ll_foc = sales_job_report_layout.findViewById(R.id.ll_foc);
                li_total_invoice_summary = sales_job_report_layout.findViewById(R.id.li_total_invoice_summary);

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

                /// Order Report
                tv_order_count = order_report_layout.findViewById(R.id.tv_order_request_sales_order);
//        tv_quatation_count = order_report_layout.findViewById(R.id.tv_order_request_quotation_value);
                rl_orders = order_report_layout.findViewById(R.id.rl_orders);

                /// Load Transfer

                rl_load_transfer_bad_stock = load_transfer_report_layout.findViewById(R.id.rl_load_transfer_bad_stock);
                rl_load_transfer_good_stock = load_transfer_report_layout.findViewById(R.id.rl_load_transfer_good_stock);
                tv_load_transfer_good_stock_value = load_transfer_report_layout.findViewById(R.id.tv_load_transfer_good_stock_value);
                tv_load_transfer_bad_stock_value = load_transfer_report_layout.findViewById(R.id.tv_load_transfer_bad_stock_value);
                tv_label_status_Load_transfer = load_transfer_report_layout.findViewById(R.id.tv_label_status_Load_transfer);


                // Van To Van Transfer Cast
                rl_vantovan_transfer_in = van_transfer_report_layout.findViewById(R.id.rl_vantovan_transfer_out_stock);
                rl_vantovan_transfer_out = van_transfer_report_layout.findViewById(R.id.rl_vantovan_transfer_in_stock);
                tv_vantovan_transfer_in_value = van_transfer_report_layout.findViewById(R.id.tv_vantovan_transfer_in_stock_value);
                tv_vantovan_transfer_out_value = van_transfer_report_layout.findViewById(R.id.tv_vantovan_transfer_out_stock_value);

                // Inventory Reconfirmation
                rl_inventory_reconfirmation_header = inventory_reconfirmation_report_layout.findViewById(R.id.rl_inventory_reconfirmation_header);
                tv_inventory_reconfirmation_good_stock_value=inventory_reconfirmation_report_layout.findViewById(R.id.tv_inventory_reconfirmation_good_stock_value);


                /// LoadOut UI Cast

//        tv_load_out_good_stock_value = load_out_layout.findViewById(R.id.tv_load_out_good_stock_value);
//        tv_load_out_bad_stock_value = load_out_layout.findViewById(R.id.tv_load_out_bad_stock_value);
//        pie_load_out_good_stock_report = load_out_layout.findViewById(R.id.pie_load_out_good_stock_report);
//        pie_load_out_bad_stock_report = load_out_layout.findViewById(R.id.pie_load_out_bad_stock_report);
                iv_end_stock_good = load_out_layout.findViewById(R.id.iv_end_stock_good);
                iv_end_stock_good_n = load_out_layout.findViewById(R.id.iv_end_stock_good_n);
                iv_offload_good_p = load_out_layout.findViewById(R.id.iv_offload_good_p);
                iv_offload_good_n = load_out_layout.findViewById(R.id.iv_offload_good_n);
                iv_adj_good = load_out_layout.findViewById(R.id.iv_adj_good);
                iv_adj_good_n = load_out_layout.findViewById(R.id.iv_adj_good_n);
                iv_offload_bad = load_out_layout.findViewById(R.id.iv_offload_bad);
                iv_offload_bad_n = load_out_layout.findViewById(R.id.iv_offload_bad_n);
                iv_adj_bad = load_out_layout.findViewById(R.id.iv_adj_bad);
                iv_adj_bad_n = load_out_layout.findViewById(R.id.iv_adj_bad_n);
                rl_load_out_good_stock = load_out_layout.findViewById(R.id.rl_load_out_good_stock);
                rl_load_out_bad_stock = load_out_layout.findViewById(R.id.rl_load_out_bad_stock);
                iv_load_out_gd = load_out_layout.findViewById(R.id.iv_load_out_gd);
                iv_no_load_out_gd = load_out_layout.findViewById(R.id.iv_no_load_out_gd);
                iv_no_load_out_bd = load_out_layout.findViewById(R.id.iv_no_load_out_bd);
                iv_load_out_bd = load_out_layout.findViewById(R.id.iv_load_out_bd);
                tv_label_status_visit_report = load_out_layout.findViewById(R.id.tv_label_status_visit_report);

                /// Time Duration UI cast
                tv_total_time_hr_value = time_duration_report_layout.findViewById(R.id.tv_total_time_hr_value);
                tv_total_time_min_value = time_duration_report_layout.findViewById(R.id.tv_total_time_min_value);
                tv_start_day_value = time_duration_report_layout.findViewById(R.id.tv_start_day_value);
                tv_spend_time_customer_value = time_duration_report_layout.findViewById(R.id.tv_spend_time_customer_value);
                li_timeline = time_duration_report_layout.findViewById(R.id.li_timeline);
                li_duration = time_duration_report_layout.findViewById(R.id.li_duration);
                li_view_timeline = time_duration_report_layout.findViewById(R.id.ll_view_timeline);

                /// Settlement UI cast
//        tv_invoice_total_collected_count = settlement_report_layout.findViewById(R.id.tv_invoice_total_collected_count);
//        tv_invoice_total_value = settlement_report_layout.findViewById(R.id.tv_invoice_total_value);
//        tv_settlement_cash_count = settlement_report_layout.findViewById(R.id.tv_settlement_cash_count);
//        tv_settlement_credit_invoice_count = settlement_report_layout.findViewById(R.id.tv_settlement_credit_invoice_count);
//        tv_settlement_credit_invoice_total_value = settlement_report_layout.findViewById(R.id.tv_settlement_credit_invoice_total_value);
//        tv_settlement_total_cash_value = settlement_report_layout.findViewById(R.id.tv_settlement_total_cash_value);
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


                /// Ar Report UI cast
                tv_total_ar_value = ar_report_layout.findViewById(R.id.tv_total_ar_value);
                tv_no_of_total_ar = ar_report_layout.findViewById(R.id.tv_no_of_total_ar);
                // tv_total_amount_value = ar_report_layout.findViewById(R.id.tv_total_amount_value);
                tv_ar_hard_cash_value = ar_report_layout.findViewById(R.id.tv_ar_hard_cash_value);
                tv_no_of_ar_hard_cash = ar_report_layout.findViewById(R.id.tv_no_of_ar_hard_cash);
                tv_ar_cheque_value = ar_report_layout.findViewById(R.id.tv_ar_cheque_value);
                tv_no_of_ar_cheque = ar_report_layout.findViewById(R.id.tv_no_of_ar_cheque);
                tv_total_online_pay_cash_ar_report = ar_report_layout.findViewById(R.id.tv_total_online_pay_cash_ar_report);
                tv_no_of_ar_online_pay = ar_report_layout.findViewById(R.id.tv_no_of_ar_online_pay);
                tv_total_pos_cash_ar_report = ar_report_layout.findViewById(R.id.tv_total_pos_cash_ar_report);
                tv_no_of_ar_pos_cash = ar_report_layout.findViewById(R.id.tv_no_of_ar_pos_cash);
                li_ar = ar_report_layout.findViewById(R.id.li_ar);
                //  pie_ar_report = ar_report_layout.findViewById(R.id.pie_ar_report);

                /// Advance Report UI cast
                tv_total_adv_value = adv_payment_layout.findViewById(R.id.tv_total_ar_value);
                tv_no_of_total_adv = adv_payment_layout.findViewById(R.id.tv_no_of_total_ar);
                //  tv_adv_total_amount_value = adv_payment_layout.findViewById(R.id.tv_total_amount_value);
                tv_adv_hard_cash_value = adv_payment_layout.findViewById(R.id.tv_ar_hard_cash_value);
                tv_no_of_adv_hard_cash = adv_payment_layout.findViewById(R.id.tv_no_of_ar_hard_cash);
                tv_adv_cheque_value = adv_payment_layout.findViewById(R.id.tv_ar_cheque_value);
                tv_no_of_adv_cheque = adv_payment_layout.findViewById(R.id.tv_no_of_ar_cheque);
                tv_total_online_pay_cash_adv_report = adv_payment_layout.findViewById(R.id.tv_total_online_pay_cash_ar_report);
                tv_no_of_adv_online_pay = adv_payment_layout.findViewById(R.id.tv_no_of_ar_online_pay);
                tv_total_pos_cash_adv_report = adv_payment_layout.findViewById(R.id.tv_total_pos_cash_ar_report);
                tv_no_of_adv_pos_cash = adv_payment_layout.findViewById(R.id.tv_no_of_ar_pos_cash);
                li_advance = adv_payment_layout.findViewById(R.id.li_ar);

                //  pie_adv_report = adv_payment_layout.findViewById(R.id.pie_ar_report);
                tv_adv_layout_title = adv_payment_layout.findViewById(R.id.tv_label_ar_report);
                // tv_ar_amt_sep = adv_payment_layout.findViewById(R.id.tv_ar_amt_sep);

                /// First row card layout
                cv_action_history = first_row_card_layout.findViewById(R.id.cv_card_1);
                cvAttachSignCopy = first_row_card_layout.findViewById(R.id.cv_card_4);
                cv_Route_deliveries = first_row_card_layout.findViewById(R.id.cv_card_2);
                cv_target_goals = first_row_card_layout.findViewById(R.id.cv_card_2);
                cv_journey_plan = first_row_card_layout.findViewById(R.id.cv_card_3);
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
                //merchandising dashboard
                rlMerchandisingDashboard = merchandising_layout.findViewById(R.id.rl_merchandising_dashboard_layout);

                //Outstanding Dashboard
                rl_outstanding_parent = outstanding_layout.findViewById(R.id.rl_outstanding_report);
                tv_total_outstanding_amount = outstanding_layout.findViewById(R.id.tv_outstanding_total_invoice_value);
                tv_due_amount = outstanding_layout.findViewById(R.id.tv_outstanding_due_value);
                tv_overdue_value = outstanding_layout.findViewById(R.id.tv_outstanding_overdue_value);
                tv_view_outstanding_detail_report = outstanding_layout.findViewById(R.id.tv_view_target_goal_report);
                ll_sales_out = outstanding_layout.findViewById(R.id.ll_outstanding_sales);
                ll_good_return_out = outstanding_layout.findViewById(R.id.ll_outstanding_overdue);
                pie_load_report_outstanding = outstanding_layout.findViewById(R.id.pie_load_report);


                //Deliveries Dashboard

                rl_detail_delivery = deliveries_layout.findViewById(R.id.rl_expanded_deliveries_details);

                rl_deliveries_parent = deliveries_layout.findViewById(R.id.rl_deliveries_report);
                tv_planned_deliveries_amount = deliveries_layout.findViewById(R.id.tv_planned_deliveries_value);
                tv_deliveries_amount = deliveries_layout.findViewById(R.id.tv_deliveries_value);
                tv_PD_count = deliveries_layout.findViewById(R.id.tv_partially_delivered_count);
                tv_not_delivery_value = deliveries_layout.findViewById(R.id.tv_not_delivery_value);
                tv_view_delivery_detail_report = deliveries_layout.findViewById(R.id.tv_view_target_goal_report);
                pie_load_report_deliveries = deliveries_layout.findViewById(R.id.pie_load_report_deliveries);
                //  tv_view_target_goal_report_outst = deliveries_layout.findViewById(R.id.tv_view_target_goal_report);

                /// Order Report
                tv_sales_order_count = order_request_layout.findViewById(R.id.tv_order_request_sales_order);
                tv_quotation_count = order_request_layout.findViewById(R.id.tv_order_request_quotation_value);
                rl_sales_orders = order_request_layout.findViewById(R.id.rl_order_request_sales_order);
                rl_quotation = order_request_layout.findViewById(R.id.rl_order_request_quotation);

                /// Ar receivable
                rl_ar_rec_parent = ar_rec_report_layout.findViewById(R.id.rl_ar_rec_report_parent);
                tv_ar_rec_total_invoice_value = ar_rec_report_layout.findViewById(R.id.tv_ar_rec_total_invoice_value);
                tv_ar_rec_hard_cash_value = ar_rec_report_layout.findViewById(R.id.tv_ar_rec_hard_cash_value);
                tv_ar_rec_online_payment_value = ar_rec_report_layout.findViewById(R.id.tv_ar_rec_online_payment_value);
                tv_ar_rec_pos_value = ar_rec_report_layout.findViewById(R.id.tv_ar_rec_pos_value);
                tv_ar_rec_cheque_value = ar_rec_report_layout.findViewById(R.id.tv_ar_rec_cheque_value);
                pie_load_report_ar_rec = ar_rec_report_layout.findViewById(R.id.pie_load_report);


        }


        private void initListener() {
                rlBack.setOnClickListener(v ->
                        finish()
                );

                li_timeline.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                                li_timeline.startAnimation(fadeInAnimaion);
                                Intent intent = new Intent(KPIDeliveryActivity.this, WebViewActivity.class);
                                String  URL="http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA";
                                intent.putExtra("url", "http://196.223.152.42:81/Home/ViewMap?id="+StartEndDayProcessSharedPref.getUdpId()+"&&mode=DIGITS-SFA");
                                startActivity(intent);
                        }
                });
                rl_sales_orders.setOnClickListener(v -> {
                        rl_sales_orders.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, OrderKPIActivity.class);
                        intent.putExtra("type","O");
                        startActivity(intent);
                });
                rl_quotation.setOnClickListener(v -> {
                        rl_quotation.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, OrderKPIActivity.class);
                        intent.putExtra("type","D");
                        startActivity(intent);
                });
//                cv_Standardprice.setOnClickListener(v -> {
//                        Intent intent = new Intent(KPIDeliveryActivity.this, StandardPricingActivity.class);
//                        intent.putExtra("customer_id","");
//                        intent.putExtra("transaction_id","");
//                        startActivity(intent);
//                });
//                cv_Stampedcopy.setOnClickListener(v -> {
//                        Intent intent = new Intent(KPIDeliveryActivity.this, DocumentUploadActivity.class);
//                        intent.putExtra("customer_id","");
//                        intent.putExtra("transaction_id","");
//                        startActivity(intent);
//                });

                li_total_invoice_summary.setOnClickListener(v -> {
                        li_total_invoice_summary.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, InvoiceKPIActivity.class);
                        startActivity(intent);
                });
                li_ar.setOnClickListener(v -> {
                        li_ar.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, ARCollectionKPIActivity.class);
                        startActivity(intent);
                });
                li_advance.setOnClickListener(v -> {
                        li_advance.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, AdvanceCollectionKpi.class);
                        startActivity(intent);
                });
//                cv_Special_pricing.setOnClickListener(v -> {
//                        Intent intent = new Intent(KPIDeliveryActivity.this, KPISpecialPricingActivity.class);
//                        startActivity(intent);
//                });

                rl_action_history.setOnClickListener(v -> {
//            Intent intent = new Intent(KPIsActivity.this, ActionHistoryHomeActivity.class);
//            startActivity(intent);
//            finish();
                });
                rl_detail_delivery .setOnClickListener(v -> {
                        rl_detail_delivery.startAnimation(fadeInAnimaion);
                        // Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
                        Intent intent = new Intent(KPIDeliveryActivity.this, RouteDeliveriesActivity.class);
                        startActivity(intent);
                });
                tv_view_target_goal_report.setOnClickListener(v -> {
                        tv_view_target_goal_report.startAnimation(fadeInAnimaion);
                        // Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
                        Intent intent = new Intent(KPIDeliveryActivity.this, TargetAndGoalsActivity.class);
                        startActivity(intent);
                });
                tv_view_outstanding_detail_report.setOnClickListener(v -> {
                        tv_view_outstanding_detail_report.startAnimation(fadeInAnimaion);
                        // Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
                        Intent intent = new Intent(KPIDeliveryActivity.this, OustandingDOActivity.class);
                        startActivity(intent);
                });

                rl_target_goals.setOnClickListener(v -> {
                        rl_target_goals.startAnimation(fadeInAnimaion);
                        // Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
                        Intent intent = new Intent(KPIDeliveryActivity.this, TargetAndGoalsActivity.class);
                        startActivity(intent);
                });

                rl_load_transfer_bad_stock.setOnClickListener(v -> {
                        rl_load_transfer_bad_stock.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, LoadTansferHeaderKpiActivity.class);
                        intent.putExtra("page", "LtBdKpi");
                        startActivity(intent);
                });

                rl_load_transfer_good_stock.setOnClickListener(v -> {
                        rl_load_transfer_good_stock.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, LoadTansferHeaderKpiActivity.class);
                        intent.putExtra("page", "LtGdKpi");
                        startActivity(intent);
                });

//                cv_target_goals.setOnClickListener(v -> {
////            Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
//                        Intent intent = new Intent(KPIDeliveryActivity.this, TargetAndGoalsActivity.class);
//                        startActivity(intent);
//                });
//                cv_Promotions.setOnClickListener(v -> {
////            Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
//                        Intent intent = new Intent(KPIDeliveryActivity.this, PromotionActivity.class);
//                        startActivity(intent);
//                });
//                cv_Outstanding.setOnClickListener(v -> {
////            Intent intent = new Intent(KPIsActivity.this, TargetAndGoalsActivityNew.class);
//                        Intent intent = new Intent(KPIDeliveryActivity.this, OustandingDOActivity.class);
//                        startActivity(intent);
//                });


                cv_action_history.setOnClickListener(v -> {
                        cv_action_history.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, ActionHistoryCustomerOperationDynamicActivity.class);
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

//                cv_journey_plan.setOnClickListener(v -> {
//                        Intent intent = new Intent(KPIDeliveryActivity.this, JourneyPlanActivity.class);
//                        startActivity(intent);
//                });
                rl_planned_visits.setOnClickListener(v -> {
                        rl_planned_visits.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, PlanningVisitActivity.class);
                        startActivity(intent);
                });
                rl_actual_visits.setOnClickListener(v -> {
                        rl_actual_visits.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, ActualVisitActivity.class);
                        intent.putExtra("page", "actual");
                        startActivity(intent);
                });
                rl_total_productive_visit.setOnClickListener(v -> {
                        rl_total_productive_visit.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, ActualVisitActivity.class);
                        intent.putExtra("page", "productive");
                        startActivity(intent);
                });
                rl_total_non_productive_visit.setOnClickListener(v -> {
                        rl_total_non_productive_visit.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, ActualVisitActivity.class);
                        intent.putExtra("page", "nonProductive");
                        startActivity(intent);
                });
                cv_Route_deliveries.setOnClickListener(v -> {
                        cv_Route_deliveries.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, RouteDeliveriesActivity.class);
                        startActivity(intent);
                });
                rl_total_invoice_payment_type.setOnClickListener(v -> {
                        rl_total_invoice_payment_type.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, TotalInvoiceKpiActivity.class);
                        startActivity(intent);
                });
                li_duration.setOnClickListener(v -> {
                        li_duration.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, CustomerTimeDurationActivity.class);
                        startActivity(intent);
                });
                ll_dispatch_total.setOnClickListener(v -> {
                        ll_dispatch_total.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, LoadInActivity.class);
                        intent.putExtra("liCompleted", liCompleted);
                        intent.putExtra("liNotProcessed", liNotProcessed);
                        intent.putExtra("liPending", liPending);
                        intent.putExtra("liRejected", liRejected);
                        startActivity(intent);
                });
                rl_load_out_good_stock.setOnClickListener(v -> {
                        rl_load_out_good_stock.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, LoadOutGdHeaderKpiActivity.class);
                        intent.putExtra("page", "loadOutGd");
                        startActivity(intent);
                });
                rl_load_out_bad_stock.setOnClickListener(v -> {
                        rl_load_out_bad_stock.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, LoadOutGdHeaderKpiActivity.class);
                        intent.putExtra("page", "loadOutBd");
                        startActivity(intent);
                });
//                Inventory Reconfirmation
                rl_inventory_reconfirmation_header.setOnClickListener(v->{
                        rl_inventory_reconfirmation_header.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, InvReconfirmationActivity.class);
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
                rlMerchandisingDashboard.setOnClickListener(v -> {
                        rlMerchandisingDashboard.startAnimation(fadeInAnimaion);
                        // Intent intent = new Intent(KPIsActivity.this, MerchandisingKPIActivity.class);
                        Intent intent = new Intent(KPIDeliveryActivity.this, MerchandisingKPIDynamicActivity.class);
                        startActivity(intent);
                });
                cvAttachSignCopy.setOnClickListener(v -> {
                        cvAttachSignCopy.startAnimation(fadeInAnimaion);

                        Intent intent = new Intent(KPIDeliveryActivity.this, DocumentUploadActivity.class);
                        intent.putExtra("customer_id","");
                        intent.putExtra("transaction_id","");
                        startActivity(intent);
                });
//                cv_Merchandising.setOnClickListener(v -> {
//                        Intent intent = new Intent(KPIDeliveryActivity.this, MerchandisingKPIDynamicActivity.class);
//                        startActivity(intent);
//                });
//                cv_Order_status.setOnClickListener(v -> {
//                        Intent intent = new Intent(KPIDeliveryActivity.this, OrderStatusHeaderActivity.class);
//                        startActivity(intent);
//                });
                rl_vantovan_transfer_in.setOnClickListener(v->{
                        rl_vantovan_transfer_in.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, VanToVanActivity.class);
                        startActivity(intent);
                });
                rl_vantovan_transfer_out.setOnClickListener(v->{
                        rl_vantovan_transfer_out.startAnimation(fadeInAnimaion);
                        Intent intent = new Intent(KPIDeliveryActivity.this, VanToVanActivity.class);
                        startActivity(intent);
                });

        }

        private void initActivityData() {
                initPageTitle();

                initCustomerRecyclerView();
                settlementDetailLocalData();
                chequeDetailLocalData();

                LoadCountPhpCall();
                //LoadOutGdCountPhpCall();

                //LoadOutBdCountPhpCall();
                setUpCustomerVisitReport();
                setUpSalesJobReport();
                setUpOrderReport();
                setUpArReport();
//        String[] label = {"May", "Jun", "Jul", "Aug", "Sep"};
//        drawCombinedChart(label);


//        setUpLoadTransferReport();
                // setUpLoadTransferGdCount();
                // setUpLoadTransferBdCount();
//        setUpLoadOut();
                setUpTimeDurationReport();
//        setUpSettlementReport();
                setUpAdvancePaymentReport();

                //Vantransfercount
                setUpVanReport();
                //        Inventory Reconfirmation
                setInventoryReconfirmation();

//        if (StartEndDayProcessSharedPref.getIsSettlementDone()) {
//            settlementDetailPhpCall();
//            chequeDetailPhpCall();
//        } else {
//            settlementDetailLocalData();
//            chequeDetailLocalData();
//        }

        }
        private void setUpVanReport(){
                ArrayList<VanTransferDataModel> TransferIn=new ArrayList<>();
                TransferIn= TransferInHeaderTableAdapter.getAllTransferInAHHeaderData();
                tv_vantovan_transfer_in_value.setText(String.valueOf(TransferIn.size()));
                ArrayList<VanTransferDataModel> Transferout=new ArrayList<>();
                Transferout= TransferOutHeaderTableAdapter.getAllTransferOutAHHeaderData();
                tv_vantovan_transfer_out_value.setText(String.valueOf(Transferout.size()));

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

        private void setUpCustomerVisitReport() {
                int totalVisitCount = CustomerVisitStatusTableAdapter.getTotalVisitCount();
                int totalScheduledCus = CustomerTableAdapter.getScheduledCustomerCount();

                int totalScheduledVisits = CustomerVisitStatusTableAdapter.getScheduledVisitCount();
                int totalUnScheduledVisits = CustomerVisitStatusTableAdapter.getUnScheduledVisitCount();

                int pendingScheduledVisits = CustomerVisitStatusTableAdapter.getPendingVisitCount();

//
//                int scheduledProductiveVisits = InvoiceHeaderTableAdapter.getScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());
//                int unScheduledProductiveVisits = InvoiceHeaderTableAdapter.getUnScheduledCustomerProductiveCount(LoginSharedPref.getRotProdmodes());
//
//                int scheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveScheduledVisitCount(LoginSharedPref.getRotProdmodes());
//                int unScheduledNonProductiveVisits = CustomerVisitStatusTableAdapter.getNonProductiveUnScheduledVisitCount(LoginSharedPref.getRotProdmodes());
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
                } else if (totalScheduledVisits > 0 && pendingScheduledVisits == 0) {
                        entries2.add(new PieEntry(totalScheduledVisits, ""));
                        drawPieChart(entries2, pie_visit_report, "",
                                getResources().getIntArray(R.array.visited));
                } else if (totalScheduledVisits == 0 && pendingScheduledVisits > 0) {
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
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors));
                } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {

                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_yr));
                } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_gr));
                } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_gy));
                } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_re));
                } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_g));
                } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_y));
                } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_r));
                } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_reject));
                }else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_CP));
                } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_CNP));
                }else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
                        entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_CRE));
                }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) == 0) {
                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_PNP));
                }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                        Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
                        entries.add(new PieEntry(Integer.parseInt(liPending), ""));
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_PREJ));
                }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                        Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
                        entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
                        entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
                        drawPieChart(entries, pie_load_report, "",
                                getResources().getIntArray(R.array.load_colors_NPREJ));
                }
                pie_load_report.invalidate();

        }

        private void setUpMonthlyTargetReport() {
//        if (dayTarget.isEmpty() || dayTargetAchieved.isEmpty()) {
//
//        }
//        if (monthTarget.isEmpty() || monthTargetAchieved.isEmpty()) {
//
//        }
                if (monthTarget.isEmpty()) {
                        monthTarget = "0.0";
                }
                if (monthTargetAchieved.isEmpty()) {
                        monthTargetAchieved = "0.0";
                }
                float monthlyTargetAmt = Float.parseFloat(monthTarget);
                float monthlyReachedTargetAmt = Float.parseFloat(monthTargetAchieved);
                float reachedPercent = (monthlyReachedTargetAmt / monthlyTargetAmt) * 100;
                float monthlyTargetPending = 100 - reachedPercent;

                Calendar c = Calendar.getInstance();
                int monthMaxDays = c.getActualMaximum(Calendar.DAY_OF_MONTH);

                float dailyTarget = (Float.parseFloat(monthTargetAchieved) / monthMaxDays);
                float invoiceAmt = InvoiceHeaderTableAdapter.getTotalInvoiceAmount();
                float reachedDailyTarget = (invoiceAmt / dailyTarget) * 100;
                float dailyTargetPending = 100 - reachedDailyTarget;


                ArrayList<PieEntry> entries = new ArrayList<>();
                entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", reachedPercent)), ""));
                entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", monthlyTargetPending)), ""));
                drawPieChart(entries, pie_monthly_report, "",
                        getResources().getIntArray(R.array.load_colors_gr));

                pie_monthly_report.invalidate();

                ArrayList<PieEntry> entries2 = new ArrayList<>();
                entries2.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", reachedDailyTarget)), ""));
                entries2.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", dailyTargetPending)), ""));
                drawPieChart(entries2, pie_daily_target_report, "",
                        getResources().getIntArray(R.array.load_colors_gr));

                pie_monthly_report.invalidate();
                pie_daily_target_report.invalidate();

        }

        private void setUpDailyTargetReport() {

                if (dayTarget.isEmpty()) {
                        dayTarget = "0.0";
                }
                if (dayTargetAchieved.isEmpty()) {
                        dayTargetAchieved = "0.0";
                }
                float dayTargetAmt = Float.parseFloat(dayTarget);
                float dayReachedTargetAmt = Float.parseFloat(dayTargetAchieved);
                float reachedPercent = (dayReachedTargetAmt / dayTargetAmt) * 100;
                float dayTargetPending = 100 - reachedPercent;

                ArrayList<PieEntry> entries2 = new ArrayList<>();
                entries2.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", reachedPercent)), ""));
                entries2.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", dayTargetPending)), ""));
                drawPieChart(entries2, pie_daily_target_report, "",
                        getResources().getIntArray(R.array.load_colors_gr));

                pie_daily_target_report.invalidate();

        }

        private void setUpSalesJobReport() {
                int salesCount = InvoiceHeaderTableAdapter.getSaleJobCount("SL");
                int goodReturnCount = InvoiceHeaderTableAdapter.getSaleJobCount("GR");
                int badReturnCount = InvoiceHeaderTableAdapter.getSaleJobCount("BR");
                int freeCount = InvoiceHeaderTableAdapter.getSaleJobCount("FC");
                int totalSales = InvoiceHeaderTableAdapter.getSaleJobCount("");

                tv_sales_total_invoice_value.setText(String.valueOf(totalSales));
                tv_sales_value.setText(String.valueOf(salesCount));
                tv_sales_good_return_value.setText(String.valueOf(goodReturnCount));
                tv_sales_bad_return_value.setText(String.valueOf(badReturnCount));
                tv_sales_free_cost_value.setText(String.valueOf(freeCount));

                float totalAmout = InvoiceHeaderTableAdapter.getInvoiceTotalAmount();
                tv_total_inv_amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmout));


                int HcCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("HC");
                int POSCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("POS");
                int onlinePayCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("OP");
                int creditCount = InvoiceHeaderTableAdapter.getPaymentTypeCount("CR");

                tv_no_of_invoice_hard_cash.setText(String.valueOf(HcCount));
                tv_no_of_invoice_pos_cash.setText(String.valueOf(POSCount));
                tv_no_of_invoice_online_pay.setText(String.valueOf(onlinePayCount));
                tv_no_of_invoice_credit_cash.setText(String.valueOf(creditCount));

                float HcTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("HC");
                float POSTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("POS");
                float onlinePayTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("OP");
                float creditTotalAmt = InvoiceHeaderTableAdapter.getInvoiceTotalAmountwithType("CR");

                tv_total_hard_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", HcTotalAmt));
                tv_total_pos_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", POSTotalAmt));
                tv_total_online_pay_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", onlinePayTotalAmt));
                tv_total_credit_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", creditTotalAmt));


                ArrayList<BarEntry> entries = new ArrayList<>();
                entries.add(new BarEntry(0f, salesCount));
                entries.add(new BarEntry(1f, goodReturnCount));
                entries.add(new BarEntry(2f, badReturnCount));
                entries.add(new BarEntry(3f, freeCount));


                String[] labels = {getString(R.string.Sales), getString(R.string.GR),
                        getString(R.string.BR), getString(R.string.FC)};

                drawBarchart(labels, entries, bar_sales_job_report, "",
                        getResources().getIntArray(R.array.sales_colors));

        }

        private void setUpOrderReport() {
                tv_sales_order_count.setText(String.valueOf(NewCollectionHeaderTableAdapter.getCountForType("O")));
                tv_quotation_count.setText(String.valueOf(NewCollectionHeaderTableAdapter.getCountForType("D")));
        }

        private void setUpTargetAndGoalReport() {

        }

        private void setUpArReport() {

//        float cashTotal = ARCollectionHeaderTableAdapter.getCollectedSum("C");
//        float chequeTotal = ARCollectionHeaderTableAdapter.getCollectedSum("CH");
//        float totalCollected = ARCollectionHeaderTableAdapter.getCollectedSum("");
                float totalARAmt = ARCollectionTableMasterAdapter.getARSum();
                float totalCollected = ARCollectionHeaderTableAdapter.getArTotalAmount();
                float chequeTotal = ARCollectionHeaderTableAdapter.getArTotalChequeAmount("CH");
                float hardCashTotal = ARCollectionHeaderTableAdapter.getArTotalCashAmountWithType("HC");
                float posTotal = ARCollectionHeaderTableAdapter.getArTotalCashAmountWithType("POS");
                float onlinePayTotal = ARCollectionHeaderTableAdapter.getArTotalCashAmountWithType("OP");
//

                //  tv_total_amount_value.setText(String.format(Locale.US,"%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalARAmt));
//        tv_ar_hard_cash_value.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", cashTotal));
                tv_total_ar_value.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCollected));
                tv_ar_cheque_value.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chequeTotal));
                tv_ar_hard_cash_value.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hardCashTotal));
                tv_total_pos_cash_ar_report.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", posTotal));
                tv_total_online_pay_cash_ar_report.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", onlinePayTotal));

                int totalCount = ARCollectionHeaderTableAdapter.getTotalCount();
                int HcArCount = ARCollectionHeaderTableAdapter.getPaymentTypeCountWithType("HC");
                int POSArCount = ARCollectionHeaderTableAdapter.getPaymentTypeCountWithType("POS");
                int onlinePayArCount = ARCollectionHeaderTableAdapter.getPaymentTypeCountWithType("OP");
                int chequArCount = ARCollectionHeaderTableAdapter.getChequeTypeCount("CH");

                tv_no_of_total_ar.setText(String.valueOf(totalCount));
                tv_no_of_ar_hard_cash.setText(String.valueOf(HcArCount));
                tv_no_of_ar_pos_cash.setText(String.valueOf(POSArCount));
                tv_no_of_ar_online_pay.setText(String.valueOf(onlinePayArCount));
                tv_no_of_ar_cheque.setText(String.valueOf(chequArCount));


//        ArrayList<PieEntry> entries = new ArrayList<>();
//        if (cashTotal > 0 && chequeTotal > 0) {
//            entries.add(new PieEntry(cashTotal, ""));
//            entries.add(new PieEntry(chequeTotal, ""));
//            drawPieChart(entries, pie_ar_report, "",
//                    getResources().getIntArray(R.array.ar_colors));
//        } else if (cashTotal > 0 && chequeTotal == 0) {
//            entries.add(new PieEntry(cashTotal, ""));
//            drawPieChart(entries, pie_ar_report, "",
//                    getResources().getIntArray(R.array.ar_colors_teal_only));
//        } else if (cashTotal == 0 && chequeTotal > 0) {
//            entries.add(new PieEntry(chequeTotal, ""));
//            drawPieChart(entries, pie_ar_report, "",
//                    getResources().getIntArray(R.array.ar_colors_yellow_only));
//        }
//
//
//        pie_ar_report.invalidate();
        }

        private void setUpAdvancePaymentReport() {

//        float cashTotal = AdvancePaymentHeaderTableAdapter.getCollectedSum("C");
//        float chequeTotal = AdvancePaymentHeaderTableAdapter.getCollectedSum("CH");
//        float totalCollected = AdvancePaymentHeaderTableAdapter.getCollectedSum("");
//        //   float totalARAmt = ARCollectionTableMasterAdapter.getARSum();

//        tv_total_adv_value.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCollected));
//        // tv_adv_total_amount_value.setVisibility(View.GONE);
//        //  tv_ar_amt_sep.setVisibility(View.GONE);
//        tv_adv_cash_value.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", cashTotal));
//        tv_adv_cheque_value.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chequeTotal));


//        ArrayList<PieEntry> entries = new ArrayList<>();
//        if (cashTotal > 0 && chequeTotal > 0) {
//            entries.add(new PieEntry(cashTotal, ""));
//            entries.add(new PieEntry(chequeTotal, ""));
//            drawPieChart(entries, pie_adv_report, "",
//                    getResources().getIntArray(R.array.ar_colors));
//        } else if (cashTotal > 0 && chequeTotal == 0) {
//            entries.add(new PieEntry(cashTotal, ""));
//            drawPieChart(entries, pie_adv_report, "",
//                    getResources().getIntArray(R.array.ar_colors_teal_only));
//        } else if (cashTotal == 0 && chequeTotal > 0) {
//            entries.add(new PieEntry(chequeTotal, ""));
//            drawPieChart(entries, pie_adv_report, "",
//                    getResources().getIntArray(R.array.ar_colors_yellow_only));
//        }
//
//
//        pie_adv_report.invalidate();

                float totalCollectedAdvance = AdvancePaymentHeaderTableAdapter.getArTotalAmount();
                float chequeTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalChequeAmount("CH");
                float hardCashTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalCashAmountWithType("HC");
                float posTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalCashAmountWithType("POS");
                float onlinePayTotalAdvance = AdvancePaymentHeaderTableAdapter.getArTotalCashAmountWithType("OP");
//

                //  tv_total_amount_value.setText(String.format(Locale.US,"%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalARAmt));
//        tv_ar_hard_cash_value.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", cashTotal));
                tv_total_adv_value.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalCollectedAdvance));
                tv_adv_cheque_value.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", chequeTotalAdvance));
                tv_adv_hard_cash_value.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hardCashTotalAdvance));
                tv_total_pos_cash_adv_report.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", posTotalAdvance));
                tv_total_online_pay_cash_adv_report.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", onlinePayTotalAdvance));

                int totalCountAdvance = AdvancePaymentHeaderTableAdapter.getTotalCount();
                int HcArCountAdvance = AdvancePaymentHeaderTableAdapter.getPaymentTypeCountWithType("HC");
                int POSArCountAdvance = AdvancePaymentHeaderTableAdapter.getPaymentTypeCountWithType("POS");
                int onlinePayArCountAdvance = AdvancePaymentHeaderTableAdapter.getPaymentTypeCountWithType("OP");
                int chequArCountAdvance = AdvancePaymentHeaderTableAdapter.getChequeTypeCount("CH");

                tv_no_of_total_adv.setText(String.valueOf(totalCountAdvance));
                tv_no_of_adv_hard_cash.setText(String.valueOf(HcArCountAdvance));
                tv_no_of_adv_pos_cash.setText(String.valueOf(POSArCountAdvance));
                tv_no_of_adv_online_pay.setText(String.valueOf(onlinePayArCountAdvance));
                tv_no_of_adv_cheque.setText(String.valueOf(chequArCountAdvance));
        }

//    private void setUpLoadTransferReport() {
//        int goodTransferCount = LoadOutHeaderTableAdapter.getGoodTransferCount();
//        int badTransferCount = LoadOutBadHeaderTableAdapter.getBadTransferCount();
//
//        tv_load_transfer_good_stock_value.setText(String.valueOf(goodTransferCount));
//        tv_load_transfer_bad_stock_value.setText(String.valueOf(badTransferCount));
//    }

        private void setUpLoadTransferGdCount() {
                progressBar.setCancelable(false);
                // progressBar.show();

                String routeID = LoginSharedPref.getRouteId();
                String datakey = getString(R.string.datakey);
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                tv_label_status_Load_transfer.setVisibility(View.INVISIBLE);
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
                        tv_label_status_Load_transfer.setVisibility(View.VISIBLE);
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
                        tv_label_status_Load_transfer.setVisibility(View.INVISIBLE);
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
                        tv_label_status_Load_transfer.setVisibility(View.VISIBLE);
                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
        }

        private void setUpLoadOut() {
                int offLoadGoodCount = LoadOutDetailsTableAdapter.loadOutGoodStockOffloadCount();
                int adjLoadGoodCount = LoadOutDetailsTableAdapter.loadOutGoodStockAdjCount();
                int endLoadGoodCount = LoadOutDetailsTableAdapter.loadOutGoodStockEndStockCount();

                int offLoadBadCount = LoadOutBadDetailsTableAdapter.loadOutBadStockOffloadCount();
                int adjLoadBadCount = LoadOutBadDetailsTableAdapter.loadOutBadStockAdjCount();

                ///Good
                if (endLoadGoodCount > 0) {
                        iv_end_stock_good.setVisibility(View.VISIBLE);
                        iv_end_stock_good_n.setVisibility(View.GONE);
                } else {
                        iv_end_stock_good.setVisibility(View.INVISIBLE);
                }

                if (offLoadGoodCount > 0) {
                        iv_offload_good_p.setVisibility(View.VISIBLE);
                } else {
                        iv_offload_good_p.setVisibility(View.INVISIBLE);
                }

                if (adjLoadGoodCount > 0) {
                        iv_adj_good.setVisibility(View.VISIBLE);
                } else {
                        iv_adj_good.setVisibility(View.INVISIBLE);
                }

                //Bad

                if (offLoadBadCount > 0) {
                        iv_offload_bad.setVisibility(View.VISIBLE);
                } else {
                        iv_offload_bad.setVisibility(View.INVISIBLE);
                }

                if (adjLoadBadCount > 0) {
                        iv_adj_bad.setVisibility(View.VISIBLE);
                } else {
                        iv_adj_bad.setVisibility(View.INVISIBLE);
                }

//        if (offLoadGoodCount > 0 || adjLoadGoodCount > 0 || endLoadGoodCount > 0) {
//            tv_load_out_good_stock_value.setText("1");
//        } else {
//            tv_load_out_good_stock_value.setText("0");
//        }
//
//        if (offLoadBadCount > 0 || adjLoadBadCount > 0) {
//            tv_load_out_bad_stock_value.setText("1");
//        } else {
//            tv_load_out_bad_stock_value.setText("0");
//        }


                ArrayList<PieEntry> entries1 = new ArrayList<>();

//        if (endLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//        }
//        else {
//            entries1.add(new PieEntry(0, ""));
//        }

//        if (offLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//        }
//        else {
//            entries1.add(new PieEntry(0, ""));
//        }

//        if (adjLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//        }
//        else {
//            entries1.add(new PieEntry(0, ""));
//        }

//        if (endLoadGoodCount > 0 && offLoadGoodCount > 0 && adjLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//            entries1.add(new PieEntry(1, ""));
//            entries1.add(new PieEntry(1, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors));
//        } else if (endLoadGoodCount == 0 && offLoadGoodCount > 0 && adjLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//            entries1.add(new PieEntry(1, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors_gr));
//        } else if (endLoadGoodCount > 0 && offLoadGoodCount == 0 && adjLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//            entries1.add(new PieEntry(1, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors_br));
//        } else if (endLoadGoodCount > 0 && offLoadGoodCount > 0 && adjLoadGoodCount == 0) {
//            entries1.add(new PieEntry(1, ""));
//            entries1.add(new PieEntry(1, ""));
//            // entries1.add(new PieEntry(0, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors_bg));
//        } else if (endLoadGoodCount > 0 && offLoadGoodCount == 0 && adjLoadGoodCount == 0) {
//            entries1.add(new PieEntry(1, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors_b));
//        } else if (endLoadGoodCount == 0 && offLoadGoodCount > 0 && adjLoadGoodCount == 0) {
//            entries1.add(new PieEntry(1, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors_g));
//        } else if (endLoadGoodCount == 0 && offLoadGoodCount == 0 && adjLoadGoodCount > 0) {
//            entries1.add(new PieEntry(1, ""));
//            drawPieChart(entries1, pie_load_out_good_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_good_colors_r));
//        }
//
//
//        ArrayList<PieEntry> entries2 = new ArrayList<>();
//
////        if (offLoadBadCount > 0) {
////            entries2.add(new PieEntry(1, ""));
////        } else {
////            entries2.add(new PieEntry(0, ""));
////        }
//
////        if (adjLoadBadCount > 0) {
////            entries2.add(new PieEntry(1, ""));
////        } else {
////            entries2.add(new PieEntry(0, ""));
////        }
//
//        if (adjLoadBadCount > 0 && offLoadBadCount > 0) {
//            entries2.add(new PieEntry(1, ""));
//            entries2.add(new PieEntry(1, ""));
//            drawPieChart(entries2, pie_load_out_bad_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_bad_colors));
//        } else if (adjLoadBadCount > 0 && offLoadBadCount == 0) {
//            entries2.add(new PieEntry(1, ""));
//            drawPieChart(entries2, pie_load_out_bad_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_bad_colors_red));
//        } else if (adjLoadBadCount == 0 && offLoadBadCount > 0) {
//            entries2.add(new PieEntry(1, ""));
//            drawPieChart(entries2, pie_load_out_bad_stock_report, "",
//                    getResources().getIntArray(R.array.load_out_bad_colors_dark_green));
//        }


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
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                String currentDate = sdf.format(date);
                java.text.SimpleDateFormat fromFormat = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

                java.text.SimpleDateFormat hhmmampmFormat = new java.text.SimpleDateFormat("HH:mm", Locale.US);
                try {

                        Date oneWayTripDate = fromFormat.parse(StartEndDayProcessSharedPref.getStartTime());                 // parse input
                        String startTime = hhmmampmFormat.format(oneWayTripDate);

                        java.text.SimpleDateFormat dateFormat = new java.text.SimpleDateFormat("dd MMM yy", Locale.US);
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

        private void setUpSettlementReport() {
                float totalInvoiceAmount = InvoiceHeaderTableAdapter.getTotalInvoiceAmount();
                int totalInvoiceCount = InvoiceHeaderTableAdapter.getSaleJobCountNew("'SL','GR','BR'");

                int cashCount = InvoiceHeaderTableAdapter.getCashInvoiceCount();
                int creditCount = InvoiceHeaderTableAdapter.getCreditInvoiceCount();
                float creditInvAmount = InvoiceHeaderTableAdapter.getCreditInvoiceAmount();
                float cashInvAmount = InvoiceHeaderTableAdapter.getCashInvoiceAmount();

//        tv_invoice_total_collected_count.setText(String.valueOf(totalInvoiceCount));
////        tv_invoice_total_value.setText(String.valueOf(totalInvoiceAmount));
//        tv_invoice_total_value.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalInvoiceAmount));
//        tv_settlement_cash_count.setText(String.valueOf(cashCount));
//        tv_settlement_credit_invoice_count.setText(String.valueOf(creditCount));
//        tv_settlement_credit_invoice_total_value.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",creditInvAmount));
//        tv_settlement_total_cash_value.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",cashInvAmount));


        }


        private void LoadCountPhpCall() {
                progressBar.setCancelable(false);
                progressBar.show();

                java.text.SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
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
                // bardatasetsetStackLabels(labels);
                barChart.getDescription().setText("");  // set the description
                bardataset.setColors(colorArray);

                barChart.getLegend().setEnabled(false);
                // Configuring Legend
//        Legend legend = barChart.getLegend();
//        legend.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);
//        legend.setHorizontalAlignment(Legend.LegendHorizontalAlignment.CENTER);
//        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
//        legend.setDrawInside(false);
//        List<LegendEntry> legendEntries = new ArrayList<>();

                //     legendEntries.add(new LegendEntry("2016", Legend.LegendForm.SQUARE, 8f, 8f, null, Color.RED));
                //  legendEntries.add(new LegendEntry("2017", Legend.LegendForm.SQUARE, 8f, 8f, null, Color.YELLOW));
//
//        legend.setCustom(legendEntries);
//
//        legend.setYOffset(2f);
//        legend.setXOffset(2f);
//        legend.setYEntrySpace(0f);
//        legend.setTextSize(5f);

                XAxis xAxis = barChart.getXAxis();
                xAxis.setGranularity(1f);
                xAxis.setGranularityEnabled(true);
                // xAxis.setCenterAxisLabels(true);
                xAxis.setDrawGridLines(false);
                xAxis.setTextSize(9f);

                xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
                xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));

                YAxis yAxis = barChart.getAxisRight();
                yAxis.setDrawLabels(false);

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

        private void initCustomerRecyclerView() {
                rv_cheque.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
                totalChequeAdapter = new TotalChequeAdapter(this, paymentList);
                rv_cheque.setAdapter(totalChequeAdapter);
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


        private void initPageTitle() {
                String name= CustomerTransactionMasterTableAdapter.getTRN_NameFromId("10");
                tv_activity_title.setText(name);

//                tv_activity_title.setText(R.string.kpi_full);
                tv_adv_layout_title.setText(R.string.adv_collection);
                tv_title_card_1.setText(getText(R.string.action_history));
//                tv_title_card_2.setText(getText(R.string.Targets_nd_Goals));
//                tv_title_card_3.setText(getText(R.string.journey_plan));

//                iv_action_history.setImageResource(R.drawable.actionhistory);
//                iv_target_goals.setImageResource(R.drawable.tg);
//                iv_journey_plan.setImageResource(R.drawable.jp);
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

                        } else if (tag == Constants.TargetCountTag) {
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

                        } else if (tag == Constants.DailyTargetCountTag) {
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


                        } else if (String.valueOf(tag).equals(Constants.SettlementKpiTag)) {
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
                                        totalChequeAdapter.notifyDataSetChanged();

                                }
                        } else if (tag == Constants.LoadTransferGdCountTag) {
                                if (!response.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                        }
                                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferGdCountJson,
                                                Constants.JSON_ARRAY_RESULT);
                                        tv_load_transfer_good_stock_value.setText(res[0][2]);

                                        setUpLoadTransferBdCount();
                                }
                        } else if (tag == Constants.LoadTransferBdCountTag) {
                                if (!response.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                        }
                                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferBdCountJson,
                                                Constants.JSON_ARRAY_RESULT);
                                        tv_load_transfer_bad_stock_value.setText(res[0][2]);
                                        FetchMonthlyTargetPhpCall();

                                }
                        } else if (tag == Constants.LoadOutGdCountTag) {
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
                        } else if (tag == Constants.LoadOutBdCountTag) {
                                if (!response.contains(Constants.JSON_NO_DATA)) {
                                        if (progressBar.isShowing()) {
                                                progressBar.dismiss();
                                        }
                                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutBdCountJson,
                                                Constants.JSON_ARRAY_RESULT);
                                        if (res[0][0].equals("1")) {
                                                iv_load_out_bd.setVisibility(View.VISIBLE);
                                                iv_no_load_out_bd.setVisibility(View.GONE);

                                        } else {
                                                iv_load_out_bd.setVisibility(View.GONE);
                                                iv_no_load_out_bd.setVisibility(View.VISIBLE);
                                        }

                                        if (res[0][1].equals("1")) {
                                                iv_offload_bad.setVisibility(View.VISIBLE);
                                                iv_offload_bad_n.setVisibility(View.GONE);
                                        } else {
                                                iv_offload_bad_n.setVisibility(View.VISIBLE);
                                                iv_offload_bad.setVisibility(View.GONE);
                                        }

                                        if (res[0][2].equals("1")) {
                                                iv_adj_bad.setVisibility(View.VISIBLE);
                                                iv_adj_bad_n.setVisibility(View.GONE);
                                        } else {
                                                iv_adj_bad_n.setVisibility(View.VISIBLE);
                                                iv_adj_bad.setVisibility(View.GONE);
                                        }
                                        setUpLoadTransferGdCount();

                                }
                        }
                }
                catch (Exception ex)
                {

                }

        }

        @Override
        public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
                if (progressBar.isShowing()) {
                        progressBar.dismiss();
                }
                if (tag == Constants.LoadCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                } else if (tag == Constants.TargetCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                } else if (tag == Constants.DailyTargetCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                } else if (tag == Constants.SettlementKpiTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"");
                } else if (tag == Constants.ChequeDetailsKpiTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                } else if (tag == Constants.LoadTransferGdCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                }else if (tag == Constants.LoadTransferBdCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                } else if (tag == Constants.LoadOutGdCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                } else if (tag == Constants.LoadOutBdCountTag) {
                        showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
                }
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
        private void setInventoryReconfirmation() {
                ArrayList<InvReconfirmDataModel> invList = new ArrayList<>();
                invList= InvReconfirmationHeaderTableAdapter.getAllHeaderData();
                tv_inventory_reconfirmation_good_stock_value.setText(String.valueOf(invList.size()));

        }
}