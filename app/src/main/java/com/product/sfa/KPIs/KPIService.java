package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;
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
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.CombinedChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.product.sfa.ActionHistoryHomeDynamic.ActionHistoryCustomerOperationDynamicActivity;
import com.product.sfa.KPIs.FieldserviceKpi.AssetAddingRequestKpi.AssetAddingRequestKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.AssetRemovalKpi.AssetRemovalRequestActivity;
import com.product.sfa.KPIs.FieldserviceKpi.AssetTrackingHeaderKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.ActualJobSeviceKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.PlannedServiceJobKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.ServiceJobKpi.ServiceJobKpiActivity;
import com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestKpiActivity;
import com.product.sfa.KPIs.LoadIn.LoadInActivity;
import com.product.sfa.KPIs.TargetNdGoals.IntegerValueFormatter;
import com.product.sfa.KPIs.VantoVan.VanToVanActivity;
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
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderServiceJobTableAdapter;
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

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;

public class KPIService extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    public ProgressBar progressBar;
    Animation fadeInAnimation;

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
    //Service job
    private PieChart pie_visit_report;
    RelativeLayout rl_Service_job, rl_ActualService_job, rl_PlannedService_job;
    private TextView tv_planned_count,tv_actual_count;
    //asset tracking layout
    RelativeLayout rl_asset_track,rl_asset_adding_request,rl_asset_removal_request;
    private TextView tv_asset_tracking_visited_count,rl_asset_tracking,tv_asst_removal_request_count,tv_asset_adding_requests_count,tv_asset_tracking_tracked_count,tv_asset_tracking_not_tracked_count;
    // service request layout
    private TextView tv_service_request_count;
    private TextView tv_service_request_closed_count;
    RelativeLayout rl_service_request;
    CardView cvOpenService,cvClosedService;
    /// Settlement Report UI
    private TextView tv_invoice_total_collected_count, tv_invoice_total_value, tv_settlement_cash_count,
            tv_settlement_total_cash_value, tv_settlement_credit_invoice_count, tv_settlement_credit_invoice_total_value;
    private TextView tv_total_cash_settlemnt, tv_total_collected_amt, tv_total_variance_Amt,
            tv_total_hard_cash_settlemnt, tv_hard_cash_collected_amt, tv_hard_cash_variance_Amt, tv_total_online_pay_cash_settlemnt,
            tv_online_pay_collected_amt, tv_online_pay_variance_Amt, tv_total_pos_cash_settlemnt, tv_pos_collected_amt, tv_pos_variance_Amt,
            tv_total_cheque_amt, tv_no_of_total_cheque, tv_nodata;

    private TotalChequeAdapter totalChequeAdapter;



    /// Card Layout
    private CardView cv_action_history, cv_Service_job;

    private ImageView iv_action_history, iv_target_goals, iv_journey_plan;
    private TextView tv_title_card_1, tv_title_card_2;

    private ArrayList<ARCollectionHeaderDataModel> paymentList = new ArrayList<>();


    /// Order Request UI
    private TextView  tv_sales_order_count,tv_quotation_count;
    private RelativeLayout rl_sales_orders,rl_quotation,rlAsset,rlAssetKpi;



    private ArrayList<RecentSalesHomeModel> recent_list1 = new ArrayList<>();
    private ArrayList<RecentSalesHomeModel> recent_list2 = new ArrayList<>();
    private ArrayList<RecentSalesHomeModel> recent_list3 = new ArrayList<>();
    private ArrayList<RecentSalesHomeModel> recent_list4 = new ArrayList<>();
    int FD,PD,ND;

    String  Completed,PendingValue;
    String   Unplanned,Planned;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_k_p_i_service);
        ARCollectionHeaderTableAdapter.init(this);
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
        InvReconfirmationHeaderTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        InvoiceHeaderServiceJobTableAdapter.init(this);
        CustomerTransactionMasterTableAdapter.init(this);
        cast();
        progressBar.setCancelable(false);
        progressBar.show();
        initListener();
        initActivityData();




    }

    private void initActivityData() {
        Log.d("Asset",LoginSharedPref.getRotEnableKpiAstTracking());
        Log.d("Service",LoginSharedPref.getRotEnableKpiServReq());
        if (LoginSharedPref.getRotEnableKpiAstTracking().equals("N")){
            rlAsset.setVisibility(View.GONE);
        }
        if (LoginSharedPref.getRotEnableKpiServReq().equals("N")){
            rlAssetKpi.setVisibility(View.GONE);
        }
        initPageTitle();
        initCustomerRecyclerView();
        setUpTimeDurationReport();
        setUpSalesJobReport();
        settlementDetailLocalData();
        chequeDetailLocalData();
        settlementDetailPhpCall();
        LoadCountPhpCall();

        ServiceJObCountPhpCall();
        AttendedServiceJobsCountPhpCall();
        //Vantransfercount
        setUpVanReport();
        //        Inventory Reconfirmation
        setInventoryReconfirmation();


        if (progressBar.isShowing()) {
               progressBar.dismiss();
            }
    }

    private void initCustomerRecyclerView() {
        rv_cheque.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        totalChequeAdapter = new TotalChequeAdapter(this, paymentList);
        rv_cheque.setAdapter(totalChequeAdapter);
    }
    private void setInventoryReconfirmation() {
        ArrayList<InvReconfirmDataModel> invList = new ArrayList<>();
        invList= InvReconfirmationHeaderTableAdapter.getAllHeaderData();
        tv_inventory_reconfirmation_good_stock_value.setText(String.valueOf(invList.size()));

    }
    private void setUpVanReport(){
        ArrayList<VanTransferDataModel> TransferIn=new ArrayList<>();
        TransferIn= TransferInHeaderTableAdapter.getAllTransferInAHHeaderData();
        tv_vantovan_transfer_in_value.setText(String.valueOf(TransferIn.size()));
        ArrayList<VanTransferDataModel> Transferout=new ArrayList<>();
        Transferout= TransferOutHeaderTableAdapter.getAllTransferOutAHHeaderData();
        tv_vantovan_transfer_out_value.setText(String.valueOf(Transferout.size()));

    }
    private void setUpSalesJobReport() {
//        int salesCount = InvoiceHeaderTableAdapter.getSaleJobCount("SL");
//        int goodReturnCount = InvoiceHeaderTableAdapter.getSaleJobCount("GR");
//        int badReturnCount = InvoiceHeaderTableAdapter.getSaleJobCount("BR");
//        int freeCount = InvoiceHeaderTableAdapter.getSaleJobCount("FC");
//        int totalSales = InvoiceHeaderTableAdapter.getSaleJobCount("");
//
//        tv_sales_total_invoice_value.setText(String.valueOf(totalSales));
//        tv_sales_value.setText(String.valueOf(salesCount));
//        tv_sales_good_return_value.setText(String.valueOf(goodReturnCount));
//        tv_sales_bad_return_value.setText(String.valueOf(badReturnCount));
//        tv_sales_free_cost_value.setText(String.valueOf(freeCount));

        float totalAmout = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmount();
        tv_total_inv_amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmout));


        int HcCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("HC");
        int POSCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("POS");
        int onlinePayCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("OP");
        int creditCount = InvoiceHeaderServiceJobTableAdapter.getPaymentTypeCount("CR");


        tv_no_of_invoice_hard_cash.setText(String.valueOf(HcCount));
        tv_no_of_invoice_pos_cash.setText(String.valueOf(POSCount));
        tv_no_of_invoice_online_pay.setText(String.valueOf(onlinePayCount));
        tv_no_of_invoice_credit_cash.setText(String.valueOf(creditCount));

        float HcTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("HC");
        float POSTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("POS");
        float onlinePayTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("OP");
        float creditTotalAmt = InvoiceHeaderServiceJobTableAdapter.getInvoiceTotalAmountwithType("CR");

        tv_total_hard_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", HcTotalAmt));
        tv_total_pos_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", POSTotalAmt));
        tv_total_online_pay_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", onlinePayTotalAmt));
        tv_total_credit_cash.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", creditTotalAmt));


//        ArrayList<BarEntry> entries = new ArrayList<>();
//        entries.add(new BarEntry(0f, salesCount));
//        entries.add(new BarEntry(1f, goodReturnCount));
//        entries.add(new BarEntry(2f, badReturnCount));
//        entries.add(new BarEntry(3f, freeCount));
//
//
//        String[] labels = {getString(R.string.Sales), getString(R.string.GR),
//                getString(R.string.BR), getString(R.string.FC)};
//
//        drawBarchart(labels, entries, bar_sales_job_report, "",
//                getResources().getIntArray(R.array.sales_colors));

    }

    private void initPageTitle() {
        String name= CustomerTransactionMasterTableAdapter.getTRN_NameFromId("10");
        tv_activity_title.setText(name);
//        tv_activity_title.setText(R.string.kpi_full);

        tv_title_card_1.setText(getText(R.string.action_history));
        tv_title_card_2.setText(getText(R.string.service_jobs));

    }

    private void initListener() {
        rlBack.setOnClickListener(v ->
                finish()
        );

        li_duration.setOnClickListener(v -> {
            li_duration.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, CustomerTimeDurationActivity.class);
            startActivity(intent);
        });
        rl_load_out_good_stock.setOnClickListener(v -> {
            rl_load_out_good_stock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, LoadOutGdHeaderKpiActivity.class);
            intent.putExtra("page", "loadOutGd");
            startActivity(intent);
        });
        rl_load_out_bad_stock.setOnClickListener(v -> {
            rl_load_out_bad_stock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, LoadOutGdHeaderKpiActivity.class);
            intent.putExtra("page", "loadOutBd");
            startActivity(intent);
        });

        cv_Service_job.setOnClickListener(v -> {
            cv_Service_job.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, ServiceJobKpiActivity.class);
            intent.putExtra("customer_id","");
            intent.putExtra("transaction_id","");
            startActivity(intent);
        });
//        rl_Service_job.setOnClickListener(v -> {
//            rl_Service_job.startAnimation(fadeInAnimation);
//            Intent intent = new Intent(KPIService.this, ServiceJobKpiActivity.class);
//            intent.putExtra("customer_id","");
//            intent.putExtra("transaction_id","");
//            startActivity(intent);
//        });
        rl_PlannedService_job.setOnClickListener(v -> {
            rl_PlannedService_job.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, PlannedServiceJobKpiActivity.class);
            intent.putExtra("customer_id","");
            intent.putExtra("transaction_id","");
            startActivity(intent);
        });
        rl_ActualService_job.setOnClickListener(v -> {
            rl_ActualService_job.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, ActualJobSeviceKpiActivity.class);
            intent.putExtra("customer_id","");
            intent.putExtra("transaction_id","");
            startActivity(intent);
        });
        cvOpenService.setOnClickListener(v -> {
            cvOpenService.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, ServiceRequestKpiActivity.class);
            intent.putExtra("customer_id","");
            intent.putExtra("transaction_id","");
            startActivity(intent);
        });
        cvClosedService.setOnClickListener(v -> {
            cvClosedService.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, ServiceRequestClosedKPIActivity.class);
            intent.putExtra("customer_id","");
            intent.putExtra("transaction_id","");
            startActivity(intent);
        });

        rl_asset_track.setOnClickListener(v -> {
            rl_asset_track.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, AssetTrackingHeaderKpiActivity.class);
            startActivity(intent);
        });
        rl_asset_adding_request.setOnClickListener(v -> {
            rl_asset_adding_request.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, AssetAddingRequestKpiActivity.class);

            startActivity(intent);
        }); rl_asset_removal_request.setOnClickListener(v -> {
            rl_asset_removal_request.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, AssetRemovalRequestActivity.class);

            startActivity(intent);
        });
        rl_vantovan_transfer_in.setOnClickListener(v->{
            rl_vantovan_transfer_in.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, VanToVanActivity.class);
            startActivity(intent);
        });
        rl_vantovan_transfer_out.setOnClickListener(v->{
            rl_vantovan_transfer_out.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, VanToVanActivity.class);
            startActivity(intent);
        });
        //        Inventory Reconfirmation
        rl_inventory_reconfirmation_header.setOnClickListener(v->{
            rl_inventory_reconfirmation_header.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, InvReconfirmationActivity.class);
            startActivity(intent);
        });
        rl_total_invoice_payment_type.setOnClickListener(v -> {
            rl_total_invoice_payment_type.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, TotalInvoiceServiceJobKPIActivity.class);
            startActivity(intent);
        });
        cv_action_history.setOnClickListener(v -> {
            cv_action_history.startAnimation(fadeInAnimation);
            Intent intent = new Intent(KPIService.this, ActionHistoryCustomerOperationDynamicActivity.class);
            startActivity(intent);
            finish();

        });
        ll_dispatch_total.setOnClickListener(v -> {
            ll_dispatch_total.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, LoadInActivity.class);
            intent.putExtra("liCompleted", liCompleted);
            intent.putExtra("liNotProcessed", liNotProcessed);
            intent.putExtra("liPending", liPending);
            intent.putExtra("liRejected", liRejected);
            startActivity(intent);
        });

        rl_load_transfer_bad_stock.setOnClickListener(v -> {
            rl_load_transfer_bad_stock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, LoadTansferHeaderKpiActivity.class);
            intent.putExtra("page", "LtBdKpi");
            startActivity(intent);
        });

        rl_load_transfer_good_stock.setOnClickListener(v -> {
            rl_load_transfer_good_stock.startAnimation(fadeInAnimation);

            Intent intent = new Intent(KPIService.this, LoadTansferHeaderKpiActivity.class);
            intent.putExtra("page", "LtGdKpi");
            startActivity(intent);
        });

    }

    private void cast() {
        fadeInAnimation= AnimationUtils.loadAnimation(this,R.anim.dim_and_restore);
        View abl_title_layout = findViewById(R.id.abl_title_layout);
        tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
        rl_title = abl_title_layout.findViewById(R.id.rl_title);
        rlBack = abl_title_layout.findViewById(R.id.rl_back);

        rl_action_history = findViewById(R.id.rl_action_history);
        rl_target_goals = findViewById(R.id.rl_target_goals);
        rlAsset = findViewById(R.id.rl_asset_tracking_parent);
        rlAssetKpi = findViewById(R.id.rl_service_request_parent);
        progressBar = new ProgressBar(this);

        /// Layout Parent Views
//        View customer_visit_layout = findViewById(R.id.customer_visit_layout);
        View load_report_layout = findViewById(R.id.load_report_layout);
        View load_out_layout = findViewById(R.id.load_out_layout);
        View total_invoice_report_layout = findViewById(R.id.total_invoice_report_layout);
        View load_transfer_report_layout = findViewById(R.id.load_transfer_report_layout);
        View van_transfer_report_layout=findViewById(R.id.van_transfer_report_layout);
        View time_duration_report_layout = findViewById(R.id.time_duration_report_layout);
        View settlement_report_layout = findViewById(R.id.settlement_report_layout);
        View first_row_card_layout = findViewById(R.id.first_row_card_layout);
        View service_job_layout = findViewById(R.id.service_job_layout);
        View asset_tracking_layout = findViewById(R.id.asset_tracking_layout);
        View service_request_layout = findViewById(R.id.service_request_layout);
        View inventory_reconfirmation_report_layout = findViewById(R.id.inventory_reconfirmation_report_layout);

        //service job layout
        tv_planned_count = service_job_layout.findViewById(R.id.tv_total_visit_value);
        tv_actual_count = service_job_layout.findViewById(R.id.tv_total_scheduled_visit_value);
        pie_visit_report = service_job_layout.findViewById(R.id.pie_visit_report);
        pie_sch_visit_report = service_job_layout.findViewById(R.id.pie_sch_visit_report);
        rl_Service_job = service_job_layout.findViewById(R.id.rl_service_job);
        rl_PlannedService_job=service_job_layout.findViewById(R.id.rl_planned_service_jobs);
        rl_ActualService_job=service_job_layout.findViewById(R.id.rl_actual_visits);

        //asset tracking layout
        tv_asset_tracking_visited_count = asset_tracking_layout.findViewById(R.id.tv_visited_label);
        tv_asset_tracking_tracked_count = asset_tracking_layout.findViewById(R.id.tv_tracked_total);
        tv_asset_tracking_not_tracked_count = asset_tracking_layout.findViewById(R.id.tv_not_tracked_total);
        tv_asset_adding_requests_count = asset_tracking_layout.findViewById(R.id.tv_asset_removal_count);
        tv_asst_removal_request_count = asset_tracking_layout.findViewById(R.id.tv_asset_adding_count);
        rl_asset_track = asset_tracking_layout.findViewById(R.id.rl_service_request_tracking);
        rl_asset_adding_request = asset_tracking_layout.findViewById(R.id.rl_asset_adding_request);
        rl_asset_removal_request = asset_tracking_layout.findViewById(R.id.rl_asset_removal_request);

        // service request layout
        tv_service_request_count = service_request_layout.findViewById(R.id.tv_card_1);
        tv_service_request_closed_count = service_request_layout.findViewById(R.id.tv_card_2);
        rl_service_request = service_request_layout.findViewById(R.id.rl_service_request);
        cvOpenService = service_request_layout.findViewById(R.id.cv_card_1);
        cvClosedService = service_request_layout.findViewById(R.id.cv_card_2);


//        // Customer Visit UI cast
//        tv_total_scheduled_visit_value = customer_visit_layout.findViewById(R.id.tv_total_scheduled_visit_value);
//        tv_scheduled_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_scheduled_prod_visit_value);
//        tv_scheduled_non_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_scheduled_non_prod_visit_value);
//        tv_total_visit_value = customer_visit_layout.findViewById(R.id.tv_total_visit_value);
//        tv_unscheduled_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_unscheduled_prod_visit_value);
//        tv_unscheduled_non_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_unscheduled_non_prod_visit_value);
//        pie_sch_visit_report = customer_visit_layout.findViewById(R.id.pie_sch_visit_report);
//        rl_planned_visits = customer_visit_layout.findViewById(R.id.rl_planned_visits);
//        rl_actual_visits = customer_visit_layout.findViewById(R.id.rl_actual_visits);
//        ll_visit_layout = customer_visit_layout.findViewById(R.id.ll_visit_layout);
//
//        tv_total_visit_value = customer_visit_layout.findViewById(R.id.tv_total_visit_value);
//        tv_unscheduled_non_prod_visit_value = customer_visit_layout.findViewById(R.id.tv_unscheduled_non_prod_visit_value);
//        pie_visit_report = customer_visit_layout.findViewById(R.id.pie_visit_report);


        /// Load UI cast
        pie_load_report = load_report_layout.findViewById(R.id.pie_load_report);
        tv_total_load_value = load_report_layout.findViewById(R.id.tv_total_load_value);
        tv_load_li_completed_value = load_report_layout.findViewById(R.id.tv_load_li_completed_value);
        tv_load_li_pending_value = load_report_layout.findViewById(R.id.tv_load_li_pending_value);
        tv_load_li_not_processed_value = load_report_layout.findViewById(R.id.tv_load_li_not_processed_value);
        ll_dispatch_total = load_report_layout.findViewById(R.id.ll_dispatch_total);
        tv_label_status_LoadIn = load_report_layout.findViewById(R.id.tv_label_status_LoadIn);
        tv_load_li_rejected_value = load_report_layout.findViewById(R.id.tv_load_li_rejected_value);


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
        //        Inventory Reconfirmation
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




        /// First row card layout
        cv_action_history = first_row_card_layout.findViewById(R.id.cv_card_1_action_history);
        cv_Service_job = first_row_card_layout.findViewById(R.id.cv_card_2_service_job);



        tv_title_card_1 = first_row_card_layout.findViewById(R.id.tv_card_1);
        tv_title_card_2 = first_row_card_layout.findViewById(R.id.tv_card_2);


    }

    //Time Duration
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
    //ServiceJob
    /**
     * @param entries,   values of each x axis labels,
     *                   Y axis labels will be displayed depending on the max values in the entries,
     *                   Entries should integer values
     * @param pieChart,  the respective barchart
     * @param chartName, Name of chart
     */
    private void PlannedPieChart(ArrayList<PieEntry> entries,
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
    private void setPieChartPlanned() {

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        try {
            if (Integer.parseInt(PendingValue) > 0 &&
                    Integer.parseInt(Completed) > 0){
                entries.add(new PieEntry(Integer.parseInt(PendingValue), ""));
                entries.add(new PieEntry(Integer.parseInt(Completed), ""));
                PlannedPieChart(entries, pie_visit_report, "",
                        getResources().getIntArray(R.array.service_colors_yrO));
            } else if (Integer.parseInt(PendingValue) == 0 &&
                    Integer.parseInt(Completed) > 0 ) {


                entries.add(new PieEntry(Integer.parseInt(Completed), ""));
                PlannedPieChart(entries, pie_visit_report, "",
                        getResources().getIntArray(R.array.service_colors_complete));
            }else if (Integer.parseInt(PendingValue) > 0 &&
                    Integer.parseInt(Completed) == 0 ) {
                entries.add(new PieEntry(Integer.parseInt(PendingValue), ""));
                PlannedPieChart(entries, pie_visit_report, "",
                        getResources().getIntArray(R.array.service_colors_pending));
            }
            pie_visit_report.invalidate();
        }catch (Exception e){}
    }

    private void ActualPieChart(ArrayList<PieEntry> entries,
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
    private void setPieChartActual() {

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        try {
            if (Integer.parseInt(Planned) > 0 &&
                    Integer.parseInt(Unplanned) > 0){
                entries.add(new PieEntry(Integer.parseInt(Planned), ""));
                entries.add(new PieEntry(Integer.parseInt(Unplanned), ""));
                ActualPieChart(entries, pie_sch_visit_report, "",
                        getResources().getIntArray(R.array.service_colors_Actual));
            } else if (Integer.parseInt(Planned) == 0 &&
                    Integer.parseInt(Unplanned) > 0 ) {


                entries.add(new PieEntry(Integer.parseInt(Unplanned), ""));
                ActualPieChart(entries, pie_sch_visit_report, "",
                        getResources().getIntArray(R.array.service_colors_unplanned));
            }else if (Integer.parseInt(Planned) > 0 &&
                    Integer.parseInt(Unplanned) == 0 ) {
                entries.add(new PieEntry(Integer.parseInt(Planned), ""));
                ActualPieChart(entries, pie_sch_visit_report, "",
                        getResources().getIntArray(R.array.service_colors_planned));
            }
            pie_sch_visit_report.invalidate();
        }catch (Exception e){}
    }


    //ServiceJObCount
    private void ServiceJObCountPhpCall() {
//        progressBar.setCancelable(false);
//        progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

//        String routeID = LoginSharedPref.getRouteId();
//        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetServiceJobsCountPHP)
                    .setKeys(Constants.GetServiceJobsCountRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(Constants.GetServiceJobsCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void AttendedServiceJobsCountPhpCall() {
       // progressBar.setCancelable(false);
       // progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

//        String routeID = LoginSharedPref.getRouteId();
//        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAttendedServiceJobsCountPHP)
                    .setKeys(Constants.GetAttendedServiceJobsCountRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(Constants.GetAttendedServiceJobsCountTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void InvoiceAmountServiceJobsPhpCall() {
       // progressBar.setCancelable(false);
       // progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

//        String routeID = LoginSharedPref.getRouteId();
//        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetInvoiceAmountServiceJobsPHP)
                    .setKeys(Constants.GetInvoiceAmountServiceJobsRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(Constants.GetInvoiceAmountServiceJobsTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void InvoiceCountsServiceJobsPhpCall() {
       // progressBar.setCancelable(false);
       // progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

//        String rotID  = LoginSharedPref.getRouteId();
//        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetInvoiceCountsServiceJobsPHP)
                    .setKeys(Constants.GetInvoiceCountsServiceJobsRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(Constants.GetInvoiceCountsServiceJobsTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void AssetsCountsPhpCall() {
       // progressBar.setCancelable(false);
       // progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

//        String routeID = LoginSharedPref.getRouteId();
//        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAllAssetsCountsPHP)
                    .setKeys(Constants.GetAllAssetsCountsRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(Constants.GetAllAssetsCountsTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void AssetsAddRemoveReqCountsPhpCall() {
       // progressBar.setCancelable(false);
       // progressBar.show();

        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        String date = format.format(new Date());

//        String routeID = LoginSharedPref.getRouteId();
//        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetAssetsAddRemoveReqCountsPHP)
                    .setKeys(Constants.GetAssetsAddRemoveReqCountsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setTag(Constants.GetAssetsAddRemoveReqCountsTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void settlementDetailPhpCall() {
       // progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            settlementDetailLocalData();
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

    //Loadin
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
    private void setUpLoadReport() {
        tv_load_li_completed_value.setText(liCompleted);
        tv_load_li_not_processed_value.setText(liNotProcessed);
        tv_total_load_value.setText(liCount);
        tv_load_li_pending_value.setText(liPending);
      //  tv_load_li_rejected_value.setText(liRejected);

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colorss));
        } else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {

            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_yrr));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_grr));
        } else if (Integer.parseInt(liCompleted) > 0 && Integer.parseInt(liPending) > 0 &&
                Integer.parseInt(liNotProcessed) == 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liCompleted), ""));
            entries.add(new PieEntry(Integer.parseInt(liPending), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_gyy));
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
                    getResources().getIntArray(R.array.load_colors_CREe));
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
                    getResources().getIntArray(R.array.load_colors_PREJj));
        }else if (Integer.parseInt(liCompleted) == 0 && Integer.parseInt(liPending) == 0 &&
                Integer.parseInt(liNotProcessed) > 0 && Integer.parseInt(liRejected) > 0) {
            entries.add(new PieEntry(Integer.parseInt(liNotProcessed), ""));
            entries.add(new PieEntry(Integer.parseInt(liRejected), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors_NPREJj));
        }
        pie_load_report.invalidate();

    }

    private void LoadCountPhpCall() {
        //progressBar.setCancelable(false);
       // progressBar.show();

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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            tv_label_status_LoadIn.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void LoadOutGdCountPhpCall() {
       // progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            tv_label_status_visit_report.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void LoadOutBdCountPhpCall() {
       // progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            tv_label_status_visit_report.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void setUpLoadTransferBdCount() {
        //progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            tv_label_status_Load_transfer.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void setUpLoadTransferGdCount() {
        //progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            tv_label_status_Load_transfer.setVisibility(View.VISIBLE);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    private void FetchMonthlyTargetPhpCall() {
        //progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    private void chequeDetailPhpCall() {
        //progressBar.setCancelable(false);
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
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
            chequeDetailLocalData();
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
        if (tag == Constants.GetServiceJobsCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobsCountJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

                    tv_planned_count.setText(res[i][0]);

                    Completed = res[i][1];
                    PendingValue = res[i][2];
                }
//                progressBar.dismiss();
                setPieChartPlanned();
                AttendedServiceJobsCountPhpCall();
            }
            else   AttendedServiceJobsCountPhpCall();

        }else if (tag == Constants.GetAttendedServiceJobsCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAttendedServiceJobsCountJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

                    tv_actual_count.setText(res[i][0]);

                    Planned = res[i][1];
                    Unplanned = res[i][2];
                }
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                setPieChartActual();
                InvoiceAmountServiceJobsPhpCall();

            }
        }else if (tag == Constants.GetInvoiceAmountServiceJobsTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvoiceAmountServiceJobsJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

//                    tv_total_inv_amount.setText(res[i][0]);
//                    tv_total_credit_cash.setText(res[i][1]);
//                    tv_total_online_pay_cash.setText(res[i][2]);
//                    tv_total_pos_cash.setText(res[i][3]);
//                    tv_total_hard_cash.setText(res[i][4]);
                }
                InvoiceCountsServiceJobsPhpCall();
            }
        }else if (tag == Constants.GetInvoiceCountsServiceJobsTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvoiceCountsServiceJobsJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

//                    tv_no_of_invoice_credit_cash.setText(res[i][0]);
//                    tv_no_of_invoice_hard_cash.setText(res[i][1]);
//                    tv_no_of_invoice_online_pay.setText(res[i][2]);
//                    tv_no_of_invoice_pos_cash.setText(res[i][3]);

                }
                AssetsCountsPhpCall();
            }
        }else if (tag == Constants.GetAllAssetsCountsTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAllAssetsCountsJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

                    tv_asset_tracking_visited_count.setText(res[i][0]);
                    tv_asset_tracking_tracked_count.setText(res[i][1]);
                    tv_asset_tracking_not_tracked_count.setText(res[i][2]);
                    AssetsAddRemoveReqCountsPhpCall();

                }

            }
            else{
                AssetsAddRemoveReqCountsPhpCall();
            }
        }else if (tag == Constants.GetAssetsAddRemoveReqCountsTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetsAddRemoveReqCountsJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {

                    tv_asset_adding_requests_count.setText(res[i][0]);
                    tv_asst_removal_request_count.setText(res[i][1]);
                    tv_service_request_count.setText(res[i][3]);
                    tv_service_request_closed_count.setText(res[i][4]);

                }
            }
        }else if (tag == Constants.LoadTransferGdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferGdCountJson,
                        Constants.JSON_ARRAY_RESULT);
                tv_load_transfer_good_stock_value.setText(res[0][2]);

                setUpLoadTransferBdCount();
            }
        }else if (tag == Constants.LoadTransferBdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferBdCountJson,
                        Constants.JSON_ARRAY_RESULT);
                tv_load_transfer_bad_stock_value.setText(res[0][2]);
                FetchMonthlyTargetPhpCall();

            }
        } else if (tag == Constants.LoadOutGdCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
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
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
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
        }else if (tag == Constants.LoadCountTag) {
            if (!response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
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
        else if (String.valueOf(tag).equals(Constants.SettlementKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }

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

//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
            }
        } else if (String.valueOf(tag).equals(Constants
                .ChequeDetailsKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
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
        }
    }



    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.GetServiceJobsCountTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.GetAttendedServiceJobsCountTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.GetInvoiceAmountServiceJobsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.GetInvoiceCountsServiceJobsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.GetAllAssetsCountsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        if (tag == Constants.GetAssetsAddRemoveReqCountsTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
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
}