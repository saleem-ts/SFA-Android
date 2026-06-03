package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.HomeActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.TypeMenuFragment;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositArrayList;
import com.product.sfa.customer.customeroperation.salesjob.BadReturnHomeDynamic.BadReturnHomeDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.GoodReturnHomeDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.FreeGoodActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapterSL;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnFreeDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.ReturnFreeDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;

public class NewSalesJobDynamicActivity extends AppCompact implements DynamicListener, CustomAlertDialogOld.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    CardView cvSales, cvGoodReturn, cvBadReturn, cvFreeGood, cvInvoiceSummary;
    RelativeLayout rlTitle,rl_info_layout,rlBack;
    View albView;
    String cusId,transactionId,payment_type;
    String isPage = "",headIdRecent="",salID="",invoiceMode = "";
    TextView tvActivityTitle;
    BroadcastReceiver broadcastReceiver;
    CustomerDataModel cusData;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubToatl;
    TextView tvFocValue,tvFocDiscount,tvFocVat,tvFocSubToatl,tvTotalInvoiceAmt;
    private ArrayList<SalesDetailDataModel> rtnApprovalList = new ArrayList<>();
    LanguageManager languageManager;
    Double DiscNew=0.0;
    Double DiscNewGR=0.0;
    Double DiscNewBR=0.0;
    String pKey = "0";
    String pkey ;
    public ProgressBar progressBar,progressBarNew;

    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_listForBBF = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItem_list = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();


    RecyclerView rv_dynamic;
    RecyclerView.LayoutManager layoutManager;
    DynamicMerchandiserAdapter dynamicHomeAdaptor;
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

        try {


            //String[] name = {"Sales Invoice", "Good Return", "Bad Return", "Free Good", "Invoice Summary"};
            String[] name;
            String[] desc;
            if (LoginSharedPref.getRouteType().equals("DL")) {
                name = new String[]{getResources().getString(R.string.sales), getResources().getString(R.string.good_return),
                        getResources().getString(R.string.bad_return), getResources().getString(R.string.free_good),
                        getResources().getString(R.string.return_summary)};
                desc = new String[]{getResources().getString(R.string.sales_dec),
                        getResources().getString(R.string.good_return_dec),
                        getResources().getString(R.string.bad_return_dec),
                        getResources().getString(R.string.free_good_dec),
                        getResources().getString(R.string.return_summary_dec)};
            } else {
                name = new String[]{getResources().getString(R.string.sales), getResources().getString(R.string.good_return),
                        getResources().getString(R.string.bad_return), getResources().getString(R.string.free_good),
                        getResources().getString(R.string.invoice_summary)};
                desc = new String[]{getResources().getString(R.string.sales_dec),
                        getResources().getString(R.string.good_return_dec),
                        getResources().getString(R.string.bad_return_dec),
                        getResources().getString(R.string.free_good_dec),
                        getResources().getString(R.string.invoice_summary_dec)};
            }
//            dynamicArrayLists.get(0).setEnable(true);
//            dynamicArrayLists.get(0).setVisible(true);
            String[] id = {"1", "2", "3", "4", "5"};

            int[] img = {R.drawable.sales, R.drawable.gr1, R.drawable.br1, R.drawable.freegood, R.drawable.summary};

            for (int i = 0; i < id.length; i++) {
                DynamicArrayList list = new DynamicArrayList();
                list.setDone(false);
                list.setMand(false);
                list.setEnable(true);
                list.setVisible(true);
                list.setFnName(name[i]);
                list.setDesc(desc[i]);
                list.setId(id[i]);
                list.setImg(img[i]);
                dynamicArrayLists.add(list);
            }
            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            //  setButtonDisable();
            String value = (cusData.getRcs_MerchFeatures());

            String[] mand = value.split("\\s*-\\s*");

//
//        if (value.contains("IP")){
//            dynamicArrayLists.get(0).setEnable(true);
//            dynamicArrayLists.get(0).setVisible(true);
//        }
//        else{
//            dynamicArrayLists.get(0).setEnable(false);
//            dynamicArrayLists.get(0).setVisible(false);
//        }
//        if (value.contains("IA")){
//            dynamicArrayLists.get(1).setEnable(true);
//            dynamicArrayLists.get(1).setVisible(true);
//        }
//        else{
//            dynamicArrayLists.get(1).setEnable(false);
//            dynamicArrayLists.get(1).setVisible(false);
//        }
//
//        if (value.contains("CC")){
//            dynamicArrayLists.get(2).setEnable(true);
//            dynamicArrayLists.get(2).setVisible(true);
//        }
//        else{
//            dynamicArrayLists.get(2).setEnable(false);
//            dynamicArrayLists.get(2).setVisible(false);
//        }
//        if (value.contains("CA")){
//            dynamicArrayLists.get(3).setEnable(true);
//            dynamicArrayLists.get(3).setVisible(true);
//        }
//        else{
//            dynamicArrayLists.get(3).setEnable(false);
//            dynamicArrayLists.get(3).setVisible(false);
//        }

            dynamicArrayLists.get(4).setEnable(true);
            dynamicArrayLists.get(4).setVisible(true);
            dynamicHomeAdaptor.updateList(filterByVisibility());

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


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

        try {
            SalesTransactionHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            ReturnFreeDetailsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            FocTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            PromotionDetailAssignmentTableAdapterSL.init(this);
            PromotionDetailQualificationTableAdapterSL.init(this);
            PriceChangeTempTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
            PendingReturnTableAdapter.init(this);
            PendingReturnDetailTableAdapter.init(this);
            PriceChangeApprovalStatusTableAdapter.init(this);
            FreeGoodTempBatchAdapter.init(this);
            TempOpenReturnBatchTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            TempScheduledReturnBatchTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);
            SalesBatchTableAdapter.init(this);
            FOCTempBatchTableAdapter.init(this);
            FreeGoodTempPromoTableAdapter.init(this);
            TempReturnListTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            CouponSecurityDetailTableAdapter.init(this);
            CouponSecurityHeaderTableAdapter.init(this);

            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_new_sales_job_dynamic);

            getIntentValues();
            cast();
            initValuesToViews();
            //deleteSalesTable();
            setDynamicRv();
            listeners();
            getitemdetails();
            getFooterData();
            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }

    }

    private void getitemdetails() {
        summaryList.clear();
        DiscNew=0.0;
        DiscNewGR=0.0;
        DiscNewBR=0.0;
        long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transactionId);
        item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
        for (int i = 0; i < item_list.size(); i++) {
            InvoiceSummaryArrayList model = new InvoiceSummaryArrayList();
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getCld_itm_id()));
            if(languageManager.getLang().equals("en")){
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getCld_itm_id()));}
            else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(item_list.get(i).getCld_itm_id()));}
            model.setUpc(item_list.get(i).getUpc());
            model.setInvoiceType(item_list.get(i).getTransactionType());
            model.setLineTotal(item_list.get(i).getLineTotal());
            Double tot=Double.parseDouble(item_list.get(i).getLineTotal());
            Double vatper=Double.parseDouble(item_list.get(i).getVatPercent());
            Double vat=tot*vatper/100;
            model.setVat(String.format(Locale.US,"%.2f", vat));
            if(item_list.get(i).getTransactionType().equals("SL")) {
                DiscNew = DiscNew + Double.parseDouble(item_list.get(i).getDiscount());
            }
            if(item_list.get(i).getTransactionType().equals("GR")) {
                DiscNewGR = DiscNewGR + Double.parseDouble(item_list.get(i).getDiscount());
            }
            if(item_list.get(i).getTransactionType().equals("BR")) {
                DiscNewBR = DiscNewBR + Double.parseDouble(item_list.get(i).getDiscount());
            }
            model.setCasePrice(item_list.get(i).getH_uom_price());
            model.setPiecePrice(item_list.get(i).getL_uom_price());
            model.setCaseQty(item_list.get(i).getH_uom_qty());
            model.setPieceQty(item_list.get(i).getL_uom_qty());
            model.setTotpcsqty(item_list.get(i).getOdd_TotalQty());
            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(item_list.get(i).getH_uom_id()));
            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(item_list.get(i).getL_uom_id()));
            model.setCatId(item_list.get(i).getCatID());
            model.setCatId(item_list.get(i).getSubCatID());
            model.setIsPriceChange(item_list.get(i).getIsPriceChange());
            summaryList.add(model);
        }
    }


    private void getFooterData() {
        item_header_list= SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transactionId);
        for (int i = 0; i < item_header_list.size(); i++) {

            // tvSalesValue.setText(item_header_list.get(i).getTotalSalesAmt().toString());
            tvSalesValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalSalesAmt()));
            //tvSalesVat.setText(item_header_list.get(i).getTotalSalesVatAmt().toString());


            Double disc=0.0;
            Double discGR=0.0;
            Double discBR=0.0;
            disc=DiscNew;
            discGR=DiscNewGR;
            discBR=DiscNewBR;
            //disc=item_header_list.get(i).getTotalSalesAmt()-
            //        item_header_list.get(i).getSubTotal();
            tvSalesDiscount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", disc));
            tvSalesVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalSalesVatAmt()));
            Double subSalesTotal=item_header_list.get(i).getTotalSalesAmt()+item_header_list.get(i).getTotalSalesVatAmt()-
                    disc ;
            //tvSalesSubTotal.setText(subSalesTotal.toString());
            tvSalesSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subSalesTotal));

            //tvGrValue.setText(item_header_list.get(i).getTotalGoodReturnAmt().toString());
            tvGrValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalGoodReturnAmt()+discGR));
            tvGrDiscount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", discGR));
            //tvGrVat.setText(item_header_list.get(i).getTotalGoodReturnVatAmt().toString());
            tvGrVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalGoodReturnVatAmt()));
            Double subGrTotal=item_header_list.get(i).getTotalGoodReturnAmt()+item_header_list.get(i).getTotalGoodReturnVatAmt();
            //tvGrSubTotal.setText(subGrTotal.toString());
            tvGrSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subGrTotal));

            //tvBrValue.setText(item_header_list.get(i).getTotalBadReturnAmt().toString());
            tvBrValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalBadReturnAmt()+ +discBR));
            tvBrDiscount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", discBR));

            //tvBrVat.setText(item_header_list.get(i).getTotalBadReturnVatAmt().toString());
            tvBrVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", item_header_list.get(i).getTotalBadReturnVatAmt()));
            Double subBrTotal=item_header_list.get(i).getTotalBadReturnAmt()+item_header_list.get(i).getTotalBadReturnVatAmt();

            tvFocValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocSubToatl.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

            //tvBrSubToatl.setText(subBrTotal.toString());
            tvBrSubToatl.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subBrTotal));
            Double TotalInvoice=subSalesTotal+subGrTotal+subBrTotal;
            //tvTotalInvoiceAmt.setText("AED "+TotalInvoice.toString());
            tvTotalInvoiceAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" "+ String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", TotalInvoice));
            SalesTransactionHeaderTableAdapter.updateInvoiceAmount(transactionId,TotalInvoice);
        }
    }


    @Override
    public void onBackPressed() {
      //  if(languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit_New), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
//        }else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit_New), getResources().getString(R.string.no),getResources().getString(R.string.yes), "backA", "");
//        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            pkey = getIntent().getStringExtra("pKey");
            isPage = getIntent().getStringExtra("isPage");
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
                headIdRecent = getIntent().getStringExtra("headIdRecent");
            }
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");
        isPage = savedInstanceState.getString("isPage");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
            headIdRecent = savedInstanceState.getString("headIdRecent");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);
        outState.putString("payment_type", payment_type);
        outState.putString("isPage", isPage);
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
            outState.putString("headIdRecent", headIdRecent);
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        try {
            setInitData();
            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            invoiceMode = CustomerTableAdapter.getInvoiceMode(cusId);
            Log.d("Hi", cusData.getCustCategoryType());
            Log.d("invoiceMode", invoiceMode);
            if (cusData.getCustCategoryType().equals("NC")) {

                if (cusData.getIsInvoicing_GR().equals("Y")) {
//                cvGoodReturn.setEnabled(true);
//                cvGoodReturn.setAlpha(1.0f);
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                } else {
//                cvGoodReturn.setEnabled(false);
//                cvGoodReturn.setAlpha(0.5f);
                    dynamicArrayLists.get(1).setEnable(false);
                    dynamicArrayLists.get(1).setVisible(false);
                }
                if (cusData.getIsInvoicing_BR().equals("Y")) {
//                cvBadReturn.setEnabled(true);
//                cvBadReturn.setAlpha(1.0f);
                    dynamicArrayLists.get(2).setEnable(true);
                    dynamicArrayLists.get(2).setVisible(true);
                } else {
//                cvBadReturn.setEnabled(false);
//                cvBadReturn.setAlpha(0.5f);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                }
                if (cusData.getIsInvoicing_FG().equals("Y")) {
//                cvFreeGood.setEnabled(true);
//                cvFreeGood.setAlpha(1.0f);
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
                } else {
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
                    dynamicArrayLists.get(3).setEnable(false);
                    dynamicArrayLists.get(3).setVisible(false);
                }
                if (cusData.getIsInvoicing_Sales().equals("Y")) {
//                cvSales.setEnabled(true);
//                cvSales.setAlpha(1.0f);
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                } else {
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                }
            } else {
                if (!isPage.equals("orderDelivery")) {
                    if (cusData.getIsInvoicing_GR().equals("Y")) {
//                    cvGoodReturn.setEnabled(true);
//                    cvGoodReturn.setAlpha(1.0f);

                        dynamicArrayLists.get(1).setEnable(true);
                        dynamicArrayLists.get(1).setVisible(true);
                    } else {
//                    cvGoodReturn.setEnabled(false);
//                    cvGoodReturn.setAlpha(0.5f);

                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(1).setVisible(false);
                    }
                    if (cusData.getIsInvoicing_BR().equals("Y")) {
//                    cvBadReturn.setEnabled(true);
//                    cvBadReturn.setAlpha(1.0f);

                        dynamicArrayLists.get(2).setEnable(true);
                        dynamicArrayLists.get(2).setVisible(true);
                    } else {
//                    cvBadReturn.setEnabled(false);
//                    cvBadReturn.setAlpha(0.5f);

                        dynamicArrayLists.get(2).setEnable(true);
                        dynamicArrayLists.get(2).setVisible(true);
                    }
                    if (cusData.getIsInvoicing_FG().equals("Y")) {
//                    cvFreeGood.setEnabled(true);
//                    cvFreeGood.setAlpha(1.0f);

                        dynamicArrayLists.get(3).setEnable(true);
                        dynamicArrayLists.get(3).setVisible(true);
                    } else {
//                    cvFreeGood.setEnabled(false);
//                    cvFreeGood.setAlpha(0.5f);

                        dynamicArrayLists.get(3).setEnable(false);
                        dynamicArrayLists.get(3).setVisible(false);
                    }
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);

                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                } else {
//                cvGoodReturn.setEnabled(false);
//                cvGoodReturn.setAlpha(0.5f);
//                cvBadReturn.setEnabled(false);
//                cvBadReturn.setAlpha(0.5f);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
//                cvSales.setEnabled(true);
//                cvSales.setAlpha(1.0f);

                    dynamicArrayLists.get(0).setEnable(false);
                    dynamicArrayLists.get(0).setVisible(false);
                    dynamicArrayLists.get(1).setEnable(true);
                    dynamicArrayLists.get(1).setVisible(true);
                    dynamicArrayLists.get(2).setEnable(false);
                    dynamicArrayLists.get(2).setVisible(false);
                    dynamicArrayLists.get(3).setEnable(false);
                    dynamicArrayLists.get(3).setVisible(false);
                }
            }

            if (invoiceMode.equals("S")) {
                pKey = SalesTransactionHeaderTableAdapter.getId(transactionId);
                String invoiceData = SalesTransactionDetailTableAdapter.getInvoiceData(pKey, "'FC','GR','SL','BR'");
                if (invoiceData.equals("SL")) {
//                cvSales.setEnabled(true);
//                cvSales.setAlpha(1.0f);
//                cvBadReturn.setAlpha(0.5f);
//                cvBadReturn.setEnabled(false);
//                cvGoodReturn.setEnabled(false);
//                cvGoodReturn.setAlpha(0.5f);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
                    ///
                    if (cusData.getCustCategoryType().equals("NC")) {

                        if (cusData.getIsInvoicing_GR().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_BR().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_FG().equals("Y")) {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(true);
                        } else {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
//                    if(cusData.getIsInvoicing_Sales().equals("Y")) {
//                        dynamicArrayLists.get(0).setEnable(true);
//                        dynamicArrayLists.get(0).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(0).setEnable(false);
//                        dynamicArrayLists.get(0).setVisible(false);
//                    }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
                            if (cusData.getIsInvoicing_GR().equals("Y")) {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(true);
                            } else {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(false);
                            }
                            if (cusData.getIsInvoicing_BR().equals("Y")) {
                                dynamicArrayLists.get(2).setEnable(false);
                                dynamicArrayLists.get(2).setVisible(true);
                            } else {
                                dynamicArrayLists.get(2).setEnable(true);
                                dynamicArrayLists.get(2).setVisible(true);
                            }
                            if (cusData.getIsInvoicing_FG().equals("Y")) {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(true);
                            } else {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(false);
                            }

//                        dynamicArrayLists.get(0).setEnable(false);
//                        dynamicArrayLists.get(0).setVisible(false);
                        } else {
//                        dynamicArrayLists.get(0).setEnable(false);
//                        dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }


                } else if (invoiceData.equals("GR")) {
//                cvGoodReturn.setEnabled(true);
//                cvGoodReturn.setAlpha(1.0f);
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
//                cvBadReturn.setAlpha(0.5f);
//                cvBadReturn.setEnabled(false);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
                    ///
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
                    if (LoginSharedPref.getIsapprovedReturnGr().equals("Y")) {
                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(1).setVisible(true);
                    } else {
                        dynamicArrayLists.get(1).setEnable(true);
                        dynamicArrayLists.get(1).setVisible(true);
                    }
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
                    //
                    if (cusData.getCustCategoryType().equals("NC")) {

//                    if(cusData.getIsInvoicing_GR().equals("Y")) {
//                        dynamicArrayLists.get(1).setEnable(false);
//                        dynamicArrayLists.get(1).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(1).setEnable(false);
//                        dynamicArrayLists.get(1).setVisible(false);
//                    }
                        if (cusData.getIsInvoicing_BR().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_FG().equals("Y")) {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(true);
                        } else {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_Sales().equals("Y")) {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(true);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
//                        if(cusData.getIsInvoicing_GR().equals("Y")) {
//                            dynamicArrayLists.get(1).setEnable(false);
//                            dynamicArrayLists.get(1).setVisible(true);
//                        }
//                        else
//                        {
//                            dynamicArrayLists.get(1).setEnable(false);
//                            dynamicArrayLists.get(1).setVisible(false);
//                        }
                            if (cusData.getIsInvoicing_BR().equals("Y")) {
                                dynamicArrayLists.get(2).setEnable(false);
                                dynamicArrayLists.get(2).setVisible(true);
                            } else {
                                dynamicArrayLists.get(2).setEnable(true);
                                dynamicArrayLists.get(2).setVisible(true);
                            }
                            if (cusData.getIsInvoicing_FG().equals("Y")) {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(true);
                            } else {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(false);
                            }

                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
//                        dynamicArrayLists.get(1).setEnable(false);
//                        dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }

                } else if (invoiceData.equals("BR")) {
//                cvBadReturn.setEnabled(true);
//                cvBadReturn.setAlpha(1.0f);
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
//                cvGoodReturn.setAlpha(0.5f);
//                cvGoodReturn.setEnabled(false);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
                    if (LoginSharedPref.getIsapprovedReturnBr().equals("Y")) {
                        dynamicArrayLists.get(2).setEnable(false);
                        dynamicArrayLists.get(2).setVisible(true);
                    } else {
                        dynamicArrayLists.get(2).setEnable(true);
                        dynamicArrayLists.get(2).setVisible(true);
                    }
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
                    ////
                    if (cusData.getCustCategoryType().equals("NC")) {

                        if (cusData.getIsInvoicing_GR().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(false);
                        }
//                    if(cusData.getIsInvoicing_BR().equals("Y")) {
//                        dynamicArrayLists.get(2).setEnable(false);
//                        dynamicArrayLists.get(2).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(2).setEnable(false);
//                        dynamicArrayLists.get(2).setVisible(false);
//                    }
                        if (cusData.getIsInvoicing_FG().equals("Y")) {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(true);
                        } else {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_Sales().equals("Y")) {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(true);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
                            if (cusData.getIsInvoicing_GR().equals("Y")) {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(true);
                            } else {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(false);
                            }
//                        if(cusData.getIsInvoicing_BR().equals("Y")) {
//                            dynamicArrayLists.get(2).setEnable(false);
//                            dynamicArrayLists.get(2).setVisible(true);
//                        }
//                        else
//                        {
//                            dynamicArrayLists.get(2).setEnable(true);
//                            dynamicArrayLists.get(2).setVisible(true);
//                        }
                            if (cusData.getIsInvoicing_FG().equals("Y")) {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(true);
                            } else {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(false);
                            }

                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }
                } else if (invoiceData.equals("FC")) {
//                cvFreeGood.setEnabled(true);
//                cvFreeGood.setAlpha(1.0f);
//                cvBadReturn.setEnabled(false);
//                cvBadReturn.setAlpha(0.5f);
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
//                cvGoodReturn.setAlpha(0.5f);
//                cvGoodReturn.setEnabled(false);
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
                    ///
                    if (cusData.getCustCategoryType().equals("NC")) {

                        if (cusData.getIsInvoicing_GR().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_BR().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                        }
//                    if(cusData.getIsInvoicing_FG().equals("Y")) {
//                        dynamicArrayLists.get(3).setEnable(false);
//                        dynamicArrayLists.get(3).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(3).setEnable(false);
//                        dynamicArrayLists.get(3).setVisible(false);
//                    }
                        if (cusData.getIsInvoicing_Sales().equals("Y")) {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(true);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
                            if (cusData.getIsInvoicing_GR().equals("Y")) {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(true);
                            } else {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(false);
                            }
                            if (cusData.getIsInvoicing_BR().equals("Y")) {
                                dynamicArrayLists.get(2).setEnable(false);
                                dynamicArrayLists.get(2).setVisible(true);
                            } else {
                                dynamicArrayLists.get(2).setEnable(true);
                                dynamicArrayLists.get(2).setVisible(true);
                            }
//                        if(cusData.getIsInvoicing_FG().equals("Y")) {
//                            dynamicArrayLists.get(3).setEnable(false);
//                            dynamicArrayLists.get(3).setVisible(true);
//                        }
//                        else
//                        {
//                            dynamicArrayLists.get(3).setEnable(false);
//                            dynamicArrayLists.get(3).setVisible(false);
//                        }

                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }

                }
            } else if (invoiceMode.equals("SF")) {
                pKey = SalesTransactionHeaderTableAdapter.getId(transactionId);
                String invoiceData = SalesTransactionDetailTableAdapter.getInvoiceData(pKey, "'FC','GR','SL','BR'");
                if (invoiceData.equals("SL")) {
//                cvSales.setEnabled(true);
//                cvSales.setAlpha(1.0f);
//                cvBadReturn.setAlpha(0.5f);
//                cvBadReturn.setEnabled(false);
//                cvGoodReturn.setEnabled(false);
//                cvGoodReturn.setAlpha(0.5f);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
                    dynamicArrayLists.get(0).setEnable(true);
                    dynamicArrayLists.get(0).setVisible(true);
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
                    ///
                    if (cusData.getCustCategoryType().equals("NC")) {

                        if (cusData.getIsInvoicing_GR().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_BR().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_FG().equals("Y")) {
                            dynamicArrayLists.get(3).setEnable(true);
                            dynamicArrayLists.get(3).setVisible(true);
                        } else {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
//                    if(cusData.getIsInvoicing_Sales().equals("Y")) {
//                        dynamicArrayLists.get(0).setEnable(true);
//                        dynamicArrayLists.get(0).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(0).setEnable(false);
//                        dynamicArrayLists.get(0).setVisible(false);
//                    }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
                            if (cusData.getIsInvoicing_GR().equals("Y")) {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(true);
                            } else {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(false);
                            }
                            if (cusData.getIsInvoicing_BR().equals("Y")) {
                                dynamicArrayLists.get(2).setEnable(false);
                                dynamicArrayLists.get(2).setVisible(true);
                            } else {
                                dynamicArrayLists.get(2).setEnable(true);
                                dynamicArrayLists.get(2).setVisible(true);
                            }
                            if (cusData.getIsInvoicing_FG().equals("Y")) {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(true);
                            } else {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(false);
                            }

//                        dynamicArrayLists.get(0).setEnable(false);
//                        dynamicArrayLists.get(0).setVisible(false);
                        } else {
//                        dynamicArrayLists.get(0).setEnable(false);
//                        dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
//                        dynamicArrayLists.get(3).setEnable(false);
//                        dynamicArrayLists.get(3).setVisible(false);
                        }
                    }


                } else if (invoiceData.equals("GR")) {
//                cvGoodReturn.setEnabled(true);
//                cvGoodReturn.setAlpha(1.0f);
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
//                cvBadReturn.setAlpha(0.5f);
//                cvBadReturn.setEnabled(false);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
                    ///
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
                    if (LoginSharedPref.getIsapprovedReturnGr().equals("Y")) {
                        dynamicArrayLists.get(1).setEnable(false);
                        dynamicArrayLists.get(1).setVisible(true);
                    } else {
                        dynamicArrayLists.get(1).setEnable(true);
                        dynamicArrayLists.get(1).setVisible(true);
                    }
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
                    //
                    if (cusData.getCustCategoryType().equals("NC")) {

//                    if(cusData.getIsInvoicing_GR().equals("Y")) {
//                        dynamicArrayLists.get(1).setEnable(false);
//                        dynamicArrayLists.get(1).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(1).setEnable(false);
//                        dynamicArrayLists.get(1).setVisible(false);
//                    }
                        if (cusData.getIsInvoicing_BR().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_FG().equals("Y")) {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(true);
                        } else {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_Sales().equals("Y")) {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(true);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
//                        if(cusData.getIsInvoicing_GR().equals("Y")) {
//                            dynamicArrayLists.get(1).setEnable(false);
//                            dynamicArrayLists.get(1).setVisible(true);
//                        }
//                        else
//                        {
//                            dynamicArrayLists.get(1).setEnable(false);
//                            dynamicArrayLists.get(1).setVisible(false);
//                        }
                            if (cusData.getIsInvoicing_BR().equals("Y")) {
                                dynamicArrayLists.get(2).setEnable(false);
                                dynamicArrayLists.get(2).setVisible(true);
                            } else {
                                dynamicArrayLists.get(2).setEnable(true);
                                dynamicArrayLists.get(2).setVisible(true);
                            }
                            if (cusData.getIsInvoicing_FG().equals("Y")) {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(true);
                            } else {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(false);
                            }

                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
//                        dynamicArrayLists.get(1).setEnable(false);
//                        dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }

                } else if (invoiceData.equals("BR")) {
//                cvBadReturn.setEnabled(true);
//                cvBadReturn.setAlpha(1.0f);
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
//                cvGoodReturn.setAlpha(0.5f);
//                cvGoodReturn.setEnabled(false);
//                cvFreeGood.setEnabled(false);
//                cvFreeGood.setAlpha(0.5f);
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
                    if (LoginSharedPref.getIsapprovedReturnBr().equals("Y")) {
                        dynamicArrayLists.get(2).setEnable(false);
                        dynamicArrayLists.get(2).setVisible(true);
                    } else {
                        dynamicArrayLists.get(2).setEnable(true);
                        dynamicArrayLists.get(2).setVisible(true);
                    }
//                dynamicArrayLists.get(3).setEnable(false);
//                dynamicArrayLists.get(3).setVisible(false);
                    ////
                    if (cusData.getCustCategoryType().equals("NC")) {

                        if (cusData.getIsInvoicing_GR().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(false);
                        }
//                    if(cusData.getIsInvoicing_BR().equals("Y")) {
//                        dynamicArrayLists.get(2).setEnable(false);
//                        dynamicArrayLists.get(2).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(2).setEnable(false);
//                        dynamicArrayLists.get(2).setVisible(false);
//                    }
                        if (cusData.getIsInvoicing_FG().equals("Y")) {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(true);
                        } else {
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_Sales().equals("Y")) {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(true);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
                            if (cusData.getIsInvoicing_GR().equals("Y")) {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(true);
                            } else {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(false);
                            }
//                        if(cusData.getIsInvoicing_BR().equals("Y")) {
//                            dynamicArrayLists.get(2).setEnable(false);
//                            dynamicArrayLists.get(2).setVisible(true);
//                        }
//                        else
//                        {
//                            dynamicArrayLists.get(2).setEnable(true);
//                            dynamicArrayLists.get(2).setVisible(true);
//                        }
                            if (cusData.getIsInvoicing_FG().equals("Y")) {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(true);
                            } else {
                                dynamicArrayLists.get(3).setEnable(false);
                                dynamicArrayLists.get(3).setVisible(false);
                            }

                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }
                } else if (invoiceData.equals("FC")) {
//                cvFreeGood.setEnabled(true);
//                cvFreeGood.setAlpha(1.0f);
//                cvBadReturn.setEnabled(false);
//                cvBadReturn.setAlpha(0.5f);
//                cvSales.setEnabled(false);
//                cvSales.setAlpha(0.5f);
//                cvGoodReturn.setAlpha(0.5f);
//                cvGoodReturn.setEnabled(false);
//                dynamicArrayLists.get(0).setEnable(false);
//                dynamicArrayLists.get(0).setVisible(false);
//                dynamicArrayLists.get(1).setEnable(false);
//                dynamicArrayLists.get(1).setVisible(false);
//                dynamicArrayLists.get(2).setEnable(false);
//                dynamicArrayLists.get(2).setVisible(false);
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
                    ///
                    if (cusData.getCustCategoryType().equals("NC")) {

                        if (cusData.getIsInvoicing_GR().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(false);
                        }
                        if (cusData.getIsInvoicing_BR().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                        }
//                    if(cusData.getIsInvoicing_FG().equals("Y")) {
//                        dynamicArrayLists.get(3).setEnable(false);
//                        dynamicArrayLists.get(3).setVisible(true);
//                    }
//                    else
//                    {
//                        dynamicArrayLists.get(3).setEnable(false);
//                        dynamicArrayLists.get(3).setVisible(false);
//                    }
                        if (cusData.getIsInvoicing_Sales().equals("Y")) {
                            dynamicArrayLists.get(0).setEnable(true);
                            dynamicArrayLists.get(0).setVisible(true);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        }
                    } else {
                        if (!isPage.equals("orderDelivery")) {
                            if (cusData.getIsInvoicing_GR().equals("Y")) {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(true);
                            } else {
                                dynamicArrayLists.get(1).setEnable(false);
                                dynamicArrayLists.get(1).setVisible(false);
                            }
                            if (cusData.getIsInvoicing_BR().equals("Y")) {
                                dynamicArrayLists.get(2).setEnable(false);
                                dynamicArrayLists.get(2).setVisible(true);
                            } else {
                                dynamicArrayLists.get(2).setEnable(true);
                                dynamicArrayLists.get(2).setVisible(true);
                            }
//                        if(cusData.getIsInvoicing_FG().equals("Y")) {
//                            dynamicArrayLists.get(3).setEnable(false);
//                            dynamicArrayLists.get(3).setVisible(true);
//                        }
//                        else
//                        {
//                            dynamicArrayLists.get(3).setEnable(false);
//                            dynamicArrayLists.get(3).setVisible(false);
//                        }

                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                        } else {
                            dynamicArrayLists.get(0).setEnable(false);
                            dynamicArrayLists.get(0).setVisible(false);
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(false);
                            dynamicArrayLists.get(3).setEnable(false);
                            dynamicArrayLists.get(3).setVisible(false);
                        }
                    }

                }
            } else {

                pKey = SalesTransactionHeaderTableAdapter.getId(transactionId);
                rtnApprovalList = SalesTransactionDetailTableAdapter.getSalesDetailsReturnApprovalType(pKey, "'GR','BR'");
                for (int i = 0; i < rtnApprovalList.size(); i++) {
                    if (rtnApprovalList.get(i).getTransactionType().equals("GR")) {
                        if (LoginSharedPref.getIsapprovedReturnGr().equals("Y")) {
                            dynamicArrayLists.get(1).setEnable(false);
                            dynamicArrayLists.get(1).setVisible(true);
                        } else {
                            dynamicArrayLists.get(1).setEnable(true);
                            dynamicArrayLists.get(1).setVisible(true);
                        }
                    } else if (rtnApprovalList.get(i).getTransactionType().equals("BR")) {
                        if (LoginSharedPref.getIsapprovedReturnBr().equals("Y")) {
                            dynamicArrayLists.get(2).setEnable(false);
                            dynamicArrayLists.get(2).setVisible(true);
                        } else {
                            dynamicArrayLists.get(2).setEnable(true);
                            dynamicArrayLists.get(2).setVisible(true);
                        }
                    }
                }

            }
            dynamicHomeAdaptor.updateList(filterByVisibility());
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                this.registerReceiver(broadcastReceiver, new IntentFilter("endSummary"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                this.registerReceiver(broadcastReceiver, new IntentFilter("endSummary"));

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(broadcastReceiver);
        if(progressBarNew.isShowing()){
            progressBarNew.dismiss();
        }
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            languageManager = new LanguageManager(this);
            rlTitle = albView.findViewById(R.id.rl_title);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_info_layout = albView.findViewById(R.id.rl_info_layout);
            cvSales = findViewById(R.id.cv_sales_new_sales_job);
            cvGoodReturn = findViewById(R.id.cv_good_return_new_sales_job);
            cvBadReturn = findViewById(R.id.cv_bad_return_new_sales_job);
            cvFreeGood = findViewById(R.id.cv_free_good_new_sales_job);
            cvInvoiceSummary = findViewById(R.id.cv_invoice_summary_new_sales_job);
            tvSalesValue = findViewById(R.id.tv_sales_value_invoice_summary);
            tvSalesDiscount = findViewById(R.id.tv_sales_discount_invoice_summary);
            tvSalesVat = findViewById(R.id.tv_sales_vat_invoice_summary);
            tvSalesSubTotal = findViewById(R.id.tv_sales_sub_total_invoice_summary);
            tvGrValue = findViewById(R.id.tv_good_return_value_invoice_summary);
            tvGrDiscount = findViewById(R.id.tv_good_return_discount_invoice_summary);
            tvGrVat = findViewById(R.id.tv_good_return_vat_invoice_summary);
            tvGrSubTotal = findViewById(R.id.tv_good_return_sub_total_invoice_summary);
            tvBrValue = findViewById(R.id.tv_bad_return_value_invoice_summary);
            tvBrDiscount = findViewById(R.id.tv_bad_return_discount_invoice_summary);
            tvBrVat = findViewById(R.id.tv_bad_return_vat_invoice_summary);
            tvBrSubToatl = findViewById(R.id.tv_bad_return_sub_total_invoice_summary);
            tvFocValue = findViewById(R.id.tv_foc_value_invoice_summary);
            tvFocDiscount = findViewById(R.id.tv_foc_discount_invoice_summary);
            tvFocVat = findViewById(R.id.tv_foc_vat_invoice_summary);
            tvFocSubToatl = findViewById(R.id.tv_foc_sub_total_invoice_summary);
            tvTotalInvoiceAmt = findViewById(R.id.tv_total_val_order_request_details);
            progressBar = new ProgressBar(this);
            progressBarNew = new ProgressBar(NewSalesJobDynamicActivity.this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        if(LoginSharedPref.getRouteType().equals("DL")){
            tvActivityTitle.setText(getText(R.string.Return));
        }
        else {
            tvActivityTitle.setText(getText(R.string.ac_SalesJob));
        }
        rl_info_layout.setVisibility(View.VISIBLE);


    }

    @Override
    public void OnClick(String id) {
        try {
            switch (id) {
                case "1": {
                    progressBarNew.setCancelable(false);
                    progressBarNew.setDescription(getResources().getString(R.string.Initialising_Items));

                    if (!progressBarNew.isShowing()) {
                        progressBarNew.show();
                    }

                    ArrayList<StockDataModel> stockList = StockTableAdapter.getStockDataChecking();
                    if (stockList.isEmpty()) {
                        if (progressBarNew != null && progressBarNew.isShowing()) {
                            progressBarNew.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok), "", "start", null);
                    } else {
                        String priceChangeApprovalStatus = PriceChangeApprovalStatusTableAdapter.IsPriceChangeApprovedForSales();
                        if ("A".equals(priceChangeApprovalStatus) || "R".equals(priceChangeApprovalStatus)) {
                            if (progressBarNew != null && progressBarNew.isShowing()) {
                                progressBarNew.dismiss();
                            }
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.editing_not_possible), getResources().getString(R.string.ok), "", "", "");
                        } else {
//                            PriceChangeTempTableAdapter.deletePriceChangeTable();
//                            PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                            Intent intent = new Intent(NewSalesJobDynamicActivity.this, SalesActivity.class);
                            intent.putExtra("customer_id", cusId);
                            intent.putExtra("transaction_id", transactionId);
                            intent.putExtra("payment_type", payment_type);
                            if ("orderDelivery".equals(isPage)) {
                                intent.putExtra("isPage", "orderDelivery");
                                intent.putExtra("salID", salID);
                                intent.putExtra("headIdRecent", headIdRecent);
                            } else {
                                intent.putExtra("isPage", "salesNew");
                            }
                            startActivity(intent);
                            finish();
                        }
                    }
                }
                break;
                case "2": {
                    if (LoginSharedPref.getReturnType().equals("CR")) {
                        //  Intent intent = new Intent(NewSalesJobDynamicActivity.this, GoodReturnHomeActivity.class);
                        Intent intent = new Intent(NewSalesJobDynamicActivity.this, GoodReturnHomeDynamicActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    } else {
                        //  Intent intent = new Intent(NewSalesJobDynamicActivity.this, GoodReturnHomeActivity.class);
                        Intent intent = new Intent(NewSalesJobDynamicActivity.this, GoodReturnHomeDynamicActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    }
                }
                break;
                case "3": {
                    if (LoginSharedPref.getReturnType().equals("CR")) {
                        // Intent intent = new Intent(NewSalesJobDynamicActivity.this, BadReturnHomeActivity.class);
                        Intent intent = new Intent(NewSalesJobDynamicActivity.this, BadReturnHomeDynamicActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "BR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    } else {
                        //Intent intent = new Intent(NewSalesJobDynamicActivity.this, BadReturnHomeActivity.class);
                        Intent intent = new Intent(NewSalesJobDynamicActivity.this, BadReturnHomeDynamicActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "BR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();

                    }
                }
                break;
                case "4": {
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
//                cvFreeGood.setAlpha(0.3f);
//                cvFreeGood.setEnabled(false);
                    dynamicArrayLists.get(3).setEnable(false);
                    dynamicArrayLists.get(3).setVisible(false);
                    dynamicHomeAdaptor.updateList(filterByVisibility());
                    Intent intent = new Intent(NewSalesJobDynamicActivity.this, FreeGoodActivity.class);
                    intent.putExtra("customer_id", cusId);
                    intent.putExtra("transaction_id", transactionId);
                    intent.putExtra("payment_type", payment_type);
                    startActivity(intent);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                cvFreeGood.setAlpha(1.0f);
//                cvFreeGood.setEnabled(true);
                    dynamicArrayLists.get(3).setEnable(true);
                    dynamicArrayLists.get(3).setVisible(true);
                    dynamicHomeAdaptor.updateList(filterByVisibility());
                    finish();
                }
                break;
                case "5": {
                    Intent intent = new Intent(NewSalesJobDynamicActivity.this, InvoiceSummaryActivity.class);
                    intent.putExtra("customer_id", cusId);
                    intent.putExtra("transaction_id", transactionId);
                    intent.putExtra("payment_type", payment_type);
                    if (isPage.equals("orderDelivery")) {
                        intent.putExtra("isPage", "orderDelivery");
                        intent.putExtra("salID", salID);
                    } else {
                        intent.putExtra("isPage", "salesNew");
                    }
                    startActivity(intent);
                    finish();
                }
                break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listeners(){
        try {

            rlBack.setOnClickListener(view -> {
                //if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit_New), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit_New), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA", "");
//                }
            });

            rl_info_layout.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                    TypeMenuFragment menuDialog = new TypeMenuFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", cusId);
                    menuDialog.setArguments(bundle);
                    menuDialog.show(getSupportFragmentManager(), "MenuAlert");

                }
            });


//        broadcast_reciever = new BroadcastReceiver() {
//            @Override
//            public void onReceive(Context arg0, Intent intent) {
//                String action = intent.getAction();
//                if (action.equals("endsummary")) {
//                    //if (!item_id.equals(intent.getStringExtra("item_id"))) {
//                        finish();
//                    //}
//                }
//            }
//        };
            broadcastReceiver = new BroadcastReceiver() {
                @Override
                public void onReceive(Context context, Intent intent) {
                    String receiver = intent.getAction();
                    if (receiver.equals("endSummary")) {
                        finish();
                    }
                }
            };
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

//        cvSales.setOnClickListener(v -> {
//            PriceChangeTempTableAdapter.deletePriceChangeTable();
//
//            ArrayList<StockDataModel> StockList = new ArrayList<>();
//            StockList = StockTableAdapter.getStockDataChecking();
//            ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
//            //BadStockList = BadStockTableAdapter.getAllItems();
//            if(StockList.size() == 0){
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
//                        "", "start", null);
//            }
//            else {
//                progressBar.setCancelable(false);
//                if (!progressBar.isShowing()) {
//                    progressBar.show();
//                }
//                cvSales.setAlpha(0.3f);
//                cvSales.setEnabled(false);
//                Intent intent = new Intent(NewSalesJobDynamicActivity.this, SalesActivity.class);
//                intent.putExtra("customer_id", cusId);
//                intent.putExtra("transaction_id", transactionId);
//                if (isPage.equals("orderDelivery")) {
//                    intent.putExtra("isPage", "orderDelivery");
//                    intent.putExtra("salID", salID);
//                    intent.putExtra("headIdRecent", headIdRecent);
//                } else {
//                    intent.putExtra("isPage", "salesNew");
//                }
//                intent.putExtra("payment_type", payment_type);
//                startActivity(intent);
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
//                cvSales.setAlpha(1.0f);
//                cvSales.setEnabled(true);
//                finish();
//            }
//        });
//        cvGoodReturn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if (LoginSharedPref.getReturnType().equals("CR")) {
//                    Intent intent = new Intent(NewSalesJobDynamicActivity.this, GoodReturnHomeActivity.class);
//                    intent.putExtra("customer_id", cusId);
//                    intent.putExtra("transaction_id", transactionId);
//                    //intent.putExtra("isPage", "addNew");
//                    intent.putExtra("PageName", "GR");
//                    intent.putExtra("payment_type", payment_type);
//                    startActivity(intent);
//                    finish();
//                }else {
//                    Intent intent = new Intent(NewSalesJobDynamicActivity.this, GoodReturnHomeActivity.class);
//                    intent.putExtra("customer_id", cusId);
//                    intent.putExtra("transaction_id", transactionId);
//                    //intent.putExtra("isPage", "addNew");
//                    intent.putExtra("PageName", "GR");
//                    intent.putExtra("payment_type", payment_type);
//                    startActivity(intent);
//                    finish();
//                }
//
//
//            }
//        });
//        cvBadReturn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                if (LoginSharedPref.getReturnType().equals("CR")) {
//                    Intent intent = new Intent(NewSalesJobDynamicActivity.this, BadReturnHomeActivity.class);
//                    intent.putExtra("customer_id", cusId);
//                    intent.putExtra("transaction_id", transactionId);
//                    //intent.putExtra("isPage", "addNew");
//                    intent.putExtra("PageName", "BR");
//                    intent.putExtra("payment_type", payment_type);
//                    startActivity(intent);
//                    finish();
//                } else {
//                    Intent intent = new Intent(NewSalesJobDynamicActivity.this, BadReturnHomeActivity.class);
//                    intent.putExtra("customer_id", cusId);
//                    intent.putExtra("transaction_id", transactionId);
//                    //intent.putExtra("isPage", "addNew");
//                    intent.putExtra("PageName", "BR");
//                    intent.putExtra("payment_type", payment_type);
//                    startActivity(intent);
//                    finish();
//
//                }
//            }
//        });

//        cvFreeGood.setOnClickListener(v -> {
//            progressBar.setCancelable(false);
//            if (!progressBar.isShowing()) {
//                progressBar.show();
//            }
//            cvFreeGood.setAlpha(0.3f);
//            cvFreeGood.setEnabled(false);
//            Intent intent = new Intent(NewSalesJobDynamicActivity.this, FreeGoodActivity.class);
//            intent.putExtra("customer_id", cusId);
//            intent.putExtra("transaction_id", transactionId);
//            intent.putExtra("payment_type", payment_type);
//            startActivity(intent);
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            cvFreeGood.setAlpha(1.0f);
//            cvFreeGood.setEnabled(true);
//            finish();
//        });
//        cvInvoiceSummary.setOnClickListener(v -> {
//            Intent intent = new Intent(NewSalesJobDynamicActivity.this, InvoiceSummaryActivity.class);
//            intent.putExtra("customer_id", cusId);
//            intent.putExtra("transaction_id", transactionId);
//            intent.putExtra("payment_type", payment_type);
//            if(isPage.equals("orderDelivery")) {
//                intent.putExtra("isPage", "orderDelivery");
//                intent.putExtra("salID", salID);
//            }
//            else
//            {
//                intent.putExtra("isPage", "salesNew");
//            }
//            startActivity(intent);
//            finish();
//        });
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
        try {
            if (String.valueOf(tag).equals("back")) {
                ScheduledReturnTableAdapter.update_status_for_sales(cusId);
                PendingReturnTableAdapter.deletetrxnhdr();
                PendingReturnDetailTableAdapter.deletetrxnhdr();
                FreeGoodTempBatchAdapter.deleteBatchTable();
                FreeGoodTempPromoTableAdapter.deleteBatchTable();
                TempOpenReturnBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                RRTempInvoiceBatchTableAdapter.deleteTempTableBatch();
                SalesBatchTableAdapter.deleteBatchTable();
                FOCTempBatchTableAdapter.deleteBatchTable();
                TempReturnListTableAdapter.deletePReturnListTable();
                LoginSharedPref.setIsapprovedReturnGr("N");
                LoginSharedPref.setIsapprovedReturnBr("N");
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("backA")) {
                ScheduledReturnTableAdapter.update_status_for_sales(cusId);
                PendingReturnTableAdapter.deletetrxnhdr();
                PendingReturnDetailTableAdapter.deletetrxnhdr();
                FreeGoodTempBatchAdapter.deleteBatchTable();
                FreeGoodTempPromoTableAdapter.deleteBatchTable();
                TempOpenReturnBatchTableAdapter.deleteTempTable();
                TempRestrictedReturnBatchTableAdapter.deleteTempTable();
                TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
                TempBuyBackReturnBatchTableAdapter.deleteTempTableBatch();
                SalesBatchTableAdapter.deleteBatchTable();
                FOCTempBatchTableAdapter.deleteBatchTable();
                LoginSharedPref.setIsapprovedReturnGr("N");
                LoginSharedPref.setIsapprovedReturnBr("N");
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getRtnBottleHeaderData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityHeaderPHP)
                    .setTag(GetCouponSecurityHeaderTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityHeaderKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void getRtnBottleDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCouponSecurityDetailsPHP)
                    .setTag(Constants.GetCouponSecurityDetailsTag)
                    .setKeys(Constants.GetCouponSecurityDetailsKeys)
                    .setValues(new String[]{cusId})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityDetailsTag, null);
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {

                case GetCouponSecurityHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        CouponSecurityHeaderTableAdapter.deleteCustomerData();
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }


                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CouponSecurityHeaderTableAdapter.insertData(String.valueOf(resultArray));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        getRtnBottleDetailData();
                    }
                }
                break;
                case Constants.GetCouponSecurityDetailsTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        CouponSecurityDetailTableAdapter.deleteCustomerData();
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        CouponSecurityDetailTableAdapter.deleteCustomerData();
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CouponSecurityDetailTableAdapter.insertData(String.valueOf(resultArray));
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetCouponSecurityHeaderTag: {
                    showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                            getResources().getString(R.string.ok), "", Constants.GetCouponSecurityHeaderTag, null);

                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
                case GetCouponSecurityDetailsTag: {
                    showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                            getResources().getString(R.string.ok), "", Constants.GetCouponSecurityDetailsTag, null);

                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
}