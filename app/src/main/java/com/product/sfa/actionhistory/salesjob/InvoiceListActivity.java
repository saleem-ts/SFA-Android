package com.product.sfa.actionhistory.salesjob;

import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeSalesApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateDataKeys;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdatePHP;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqKeys;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;

public class InvoiceListActivity extends AppCompact implements AHSalesJobListener, VoidListener,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack {


    private static InvoiceListActivity activity;
//    ArrayList<DeliveryHeaderDataModel> deliveryHeaderArrayList = new ArrayList<>();
    ImageView ivBack, ivClear;
    ImageView ivSalesChecked, ivGdRtnChecked, ivBdRtnChecked, ivFocChecked;
    Boolean salesChecked = true, gdRtnChecked = true, bdRtnChecked = true, focChecked = true;
    TextView tvActivityTitle, tvNoData;
    RelativeLayout rl_title, rlBack;
    View albView;
    EditText etSearch;
    String CustomerID = "", key1 = "", pass1 = "",printcustid="",printpkey="";
    String salno="",VoidID = "";
    int pkeynew1 = 0;
    int indexValue;
    ProgressBar progressBar;
    LanguageManager languageManager;
    String cus_id, transaction_id, fromPage;
    private ArrayList<SalesHeaderDataModel> salesHeaderArrayList = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private RecyclerView rvSalesJobInvoicList;
    private InvoiceListAdapter invoiceListAdapter;

    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<BatchArrayList> salesBatchList = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            CustomerVisitStatusTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            FocTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            InvoiceBatchTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_invoice_list);
            intentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            progressBar = new ProgressBar(this);
            progressBar.setCancelable(false);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void intentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(LBMAction,
                new IntentFilter("voidInvoiceBM"));
    }

    @Override
    protected void onDestroy() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(LBMAction);
        super.onDestroy();
    }

    private void getcustomerdata() {
        try{
            clearData();
            ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

    //        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
    //        for (int i = 0; i < customerVisitStatusActivityList.size(); i++)
    //        {
            ArrayList<SalesHeaderDataModel> salesArrayList = new ArrayList<>();
            //salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoiceData(getWhereQuery(), transaction_id));

                if(fromPage.equals("ahHome")){
                salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoiceDataForAhHome(getWhereQuery()));

                for ( int j = 0; j < salesArrayList.size(); j++) {
                    SalesHeaderDataModel SalesArray = new SalesHeaderDataModel();
                    SalesArray.setCusCode(CustomerTableAdapter.getSingleCustomerCode(salesArrayList.get(j).getCusId()));
                    if (languageManager.getLang().equals("en")) {
                        SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerName(salesArrayList.get(j).getCusId()));
                    } else {
                        SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(salesArrayList.get(j).getCusId()));
                    }
                    SalesArray.setUsrId(salesArrayList.get(j).getUsrId());
                    SalesArray.setCusId(salesArrayList.get(j).getCusId());
                    cus_id=salesArrayList.get(j).getCusId();
                    SalesArray.setSaleNumber(salesArrayList.get(j).getSaleNumber());
                    SalesArray.setTransactionID(salesArrayList.get(j).getTransactionID());
                    SalesArray.setTransactionTime(salesArrayList.get(j).getTransactionTime());
                    SalesArray.setTransactiobDate(salesArrayList.get(j).getTransactiobDate());
                    SalesArray.setpKey(salesArrayList.get(j).getpKey());
                    SalesArray.setTotalInvoiceAmt(salesArrayList.get(j).getTotalInvoiceAmt());
                    SalesArray.setVat(salesArrayList.get(j).getVat());
                    SalesArray.setSubTotal(salesArrayList.get(j).getSubTotal());
                    SalesArray.setTotalSalesAmt(salesArrayList.get(j).getTotalSalesAmt());
                    SalesArray.setTotalBadReturnAmt(salesArrayList.get(j).getTotalBadReturnAmt());
                    SalesArray.setTotalGoodReturnAmt(salesArrayList.get(j).getTotalGoodReturnAmt());
                    SalesArray.setTotalFreeSampleAmt(salesArrayList.get(j).getTotalFreeSampleAmt());
                    SalesArray.setTotalSalesVatAmt(salesArrayList.get(j).getTotalSalesVatAmt());
                    SalesArray.setTotalBadReturnVatAmt(salesArrayList.get(j).getTotalBadReturnVatAmt());
                    SalesArray.setTotalGoodReturnVatAmt(salesArrayList.get(j).getTotalGoodReturnVatAmt());
                    SalesArray.setCreatedDate(salesArrayList.get(j).getCreatedDate());
                    SalesArray.setVoidFlag(salesArrayList.get(j).getVoidFlag());
                    SalesArray.setUploadStatus(salesArrayList.get(j).getUploadStatus());
                    SalesArray.setPayment_type(salesArrayList.get(j).getPayment_type());
                    SalesArray.setOrd_ID(salesArrayList.get(j).getOrd_ID());
                    SalesArray.setTotalAmoutPaid(salesArrayList.get(j).getTotalAmoutPaid());
                    SalesArray.setLPO_NUMBER(salesArrayList.get(j).getLPO_NUMBER());
                    SalesArray.setTransactionCurrency(salesArrayList.get(j).getTransactionCurrency());
                    SalesArray.setTransactionAmt(salesArrayList.get(j).getTransactionAmt());
                    SalesArray.setDelNoteInvoiceType(salesArrayList.get(j).getDelNoteInvoiceType());
                    salesHeaderArrayList.add(SalesArray);
                }
                }
                else{
                    salesArrayList.addAll(InvoiceHeaderTableAdapter.getInvoiceData(getWhereQuery(),transaction_id));

            for (int j = 0; j < salesArrayList.size(); j++) {
                SalesHeaderDataModel SalesArray = new SalesHeaderDataModel();
                SalesArray.setCusCode(CustomerTableAdapter.getSingleCustomerCode(salesArrayList.get(j).getCusId()));
                if (languageManager.getLang().equals("en")) {
                    SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerName(salesArrayList.get(j).getCusId()));
                } else {
                    SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(salesArrayList.get(j).getCusId()));
                }
                SalesArray.setUsrId(salesArrayList.get(j).getUsrId());
                SalesArray.setCusId(salesArrayList.get(j).getCusId());
                SalesArray.setSaleNumber(salesArrayList.get(j).getSaleNumber());
                SalesArray.setTransactionID(salesArrayList.get(j).getTransactionID());
                SalesArray.setTransactionTime(salesArrayList.get(j).getTransactionTime());
                SalesArray.setTransactiobDate(salesArrayList.get(j).getTransactiobDate());
                SalesArray.setpKey(salesArrayList.get(j).getpKey());
                SalesArray.setTotalInvoiceAmt(salesArrayList.get(j).getTotalInvoiceAmt());
                SalesArray.setVat(salesArrayList.get(j).getVat());
                SalesArray.setSubTotal(salesArrayList.get(j).getSubTotal());
                SalesArray.setTotalSalesAmt(salesArrayList.get(j).getTotalSalesAmt());
                SalesArray.setTotalBadReturnAmt(salesArrayList.get(j).getTotalBadReturnAmt());
                SalesArray.setTotalGoodReturnAmt(salesArrayList.get(j).getTotalGoodReturnAmt());
                SalesArray.setTotalFreeSampleAmt(salesArrayList.get(j).getTotalFreeSampleAmt());
                SalesArray.setTotalSalesVatAmt(salesArrayList.get(j).getTotalSalesVatAmt());
                SalesArray.setTotalBadReturnVatAmt(salesArrayList.get(j).getTotalBadReturnVatAmt());
                SalesArray.setTotalGoodReturnVatAmt(salesArrayList.get(j).getTotalGoodReturnVatAmt());
                SalesArray.setCreatedDate(salesArrayList.get(j).getCreatedDate());
                SalesArray.setVoidFlag(salesArrayList.get(j).getVoidFlag());
                SalesArray.setUploadStatus(salesArrayList.get(j).getUploadStatus());
                SalesArray.setPayment_type(salesArrayList.get(j).getPayment_type());
                SalesArray.setOrd_ID(salesArrayList.get(j).getOrd_ID());
                SalesArray.setTotalAmoutPaid(salesArrayList.get(j).getTotalAmoutPaid());
                SalesArray.setLPO_NUMBER(salesArrayList.get(j).getLPO_NUMBER());
                SalesArray.setTransactionCurrency(salesArrayList.get(j).getTransactionCurrency());
                SalesArray.setTransactionAmt(salesArrayList.get(j).getTransactionAmt());
                SalesArray.setDelNoteInvoiceType(salesArrayList.get(j).getDelNoteInvoiceType());
                salesHeaderArrayList.add(SalesArray);

            }
    //                for ( int j = 0; j < salesArrayList.size(); j++) {
    //                    SalesHeaderDataModel SalesArray = new SalesHeaderDataModel();
    //                    SalesArray.setCusCode(CustomerTableAdapter.getSingleCustomerCode(salesArrayList.get(j).getCusId()));
    //                    if (languageManager.getLang().equals("en")) {
    //                        SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerName(salesArrayList.get(j).getCusId()));
    //                    } else {
    //                        SalesArray.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(salesArrayList.get(j).getCusId()));
    //                    }
    //                    SalesArray.setUsrId(salesArrayList.get(j).getUsrId());
    //                    SalesArray.setCusId(salesArrayList.get(j).getCusId());
    //                    SalesArray.setSaleNumber(salesArrayList.get(j).getSaleNumber());
    //                    SalesArray.setTransactionID(salesArrayList.get(j).getTransactionID());
    //                    SalesArray.setTransactionTime(salesArrayList.get(j).getTransactionTime());
    //                    SalesArray.setTransactiobDate(salesArrayList.get(j).getTransactiobDate());
    //                    SalesArray.setpKey(salesArrayList.get(j).getpKey());
    //                    SalesArray.setTotalInvoiceAmt(salesArrayList.get(j).getTotalInvoiceAmt());
    //                    SalesArray.setVat(salesArrayList.get(j).getVat());
    //                    SalesArray.setSubTotal(salesArrayList.get(j).getSubTotal());
    //                    SalesArray.setTotalSalesAmt(salesArrayList.get(j).getTotalSalesAmt());
    //                    SalesArray.setTotalBadReturnAmt(salesArrayList.get(j).getTotalBadReturnAmt());
    //                    SalesArray.setTotalGoodReturnAmt(salesArrayList.get(j).getTotalGoodReturnAmt());
    //                    SalesArray.setTotalFreeSampleAmt(salesArrayList.get(j).getTotalFreeSampleAmt());
    //                    SalesArray.setTotalSalesVatAmt(salesArrayList.get(j).getTotalSalesVatAmt());
    //                    SalesArray.setTotalBadReturnVatAmt(salesArrayList.get(j).getTotalBadReturnVatAmt());
    //                    SalesArray.setTotalGoodReturnVatAmt(salesArrayList.get(j).getTotalGoodReturnVatAmt());
    //                    SalesArray.setCreatedDate(salesArrayList.get(j).getCreatedDate());
    //                    SalesArray.setVoidFlag(salesArrayList.get(j).getVoidFlag());
    //                    SalesArray.setUploadStatus(salesArrayList.get(j).getUploadStatus());
    //                    SalesArray.setPayment_type(salesArrayList.get(j).getPayment_type());
    //                    SalesArray.setOrd_ID(salesArrayList.get(j).getOrd_ID());
    //                    SalesArray.setTotalAmoutPaid(salesArrayList.get(j).getTotalAmoutPaid());
    //                    salesHeaderArrayList.add(SalesArray);
    //                }
                }

            invoiceListAdapter.notifyDataSetChanged();

            if (salesHeaderArrayList.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private BroadcastReceiver LBMAction = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            int pos = Integer.parseInt(intent.getStringExtra("pos"));
            salesHeaderArrayList.get(pos).setVoidFlag("1");
            invoiceListAdapter.notifyItemChanged(pos);
        }
    };

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvNoData = findViewById(R.id.tv_nodata_invoice_list);
        rvSalesJobInvoicList = findViewById(R.id.rv_invoice_list);
        ivSalesChecked = findViewById(R.id.iv_sales_checked_invoice_list);
        ivGdRtnChecked = findViewById(R.id.iv_gd_return_checked_invoice_list);
        ivBdRtnChecked = findViewById(R.id.iv_bd_return_checked_invoice_list);
        ivFocChecked = findViewById(R.id.iv_foc_checked_invoice_list);
        new DismissKeyboard(this, findViewById(R.id.rl_invoice_list));
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_Sales_Job));
        ivSalesChecked.setImageResource(R.drawable.selected);
        ivGdRtnChecked.setImageResource(R.drawable.selected);
        ivBdRtnChecked.setImageResource(R.drawable.selected);
        ivFocChecked.setImageResource(R.drawable.selected);
    }

    private void initCustomerRecyclerView() {
        rvSalesJobInvoicList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        invoiceListAdapter = new InvoiceListAdapter(this, salesHeaderArrayList);
        rvSalesJobInvoicList.setAdapter(invoiceListAdapter);
    }

    private void clearData() {
        salesHeaderArrayList.clear();
        invoiceListAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
    //        etSearch.addTextChangedListener(new TextWatcher() {
    //            @Override
    //            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
    //
    //            }
    //
    //            @Override
    //            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
    //                if (etSearch.getText().length() > 0) {
    //                    ivClear.setVisibility(View.VISIBLE);
    //                } else {
    //                    ivClear.setVisibility(View.INVISIBLE);
    //                }
    //            }
    //
    //            @Override
    //            public void afterTextChanged(Editable editable) {
    //                if (etSearch.getText().length() > 0) {
    //                    ivClear.setVisibility(View.VISIBLE);
    //                    invoiceListAdapter.updateList(filter(editable.toString().trim()));
    //                } else {
    //                    ivClear.setVisibility(View.INVISIBLE);
    //                    invoiceListAdapter.updateList(salesHeaderArrayList);
    //                }
    //            }
    //
    //        });
    //        ivClear.setOnClickListener(view -> {
    //            etSearch.setText("");
    //        });
            ivSalesChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (salesChecked) {
                        salesChecked = false;
                        ivSalesChecked.setImageResource(R.drawable.unselected);
                    } else {
                        salesChecked = true;
                        ivSalesChecked.setImageResource(R.drawable.selected);
                    }
                    getcustomerdata();
                }

            });
            ivBdRtnChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (bdRtnChecked) {
                        bdRtnChecked = false;
                        ivBdRtnChecked.setImageResource(R.drawable.unselected);
                    } else {
                        bdRtnChecked = true;
                        ivBdRtnChecked.setImageResource(R.drawable.selected);
                    }
                    getcustomerdata();
                }

            });
            ivGdRtnChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (gdRtnChecked) {
                        gdRtnChecked = false;
                        ivGdRtnChecked.setImageResource(R.drawable.unselected);
                    } else {
                        gdRtnChecked = true;
                        ivGdRtnChecked.setImageResource(R.drawable.selected);
                    }
                    getcustomerdata();
                }

            });
            ivFocChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (focChecked) {
                        focChecked = false;
                        ivFocChecked.setImageResource(R.drawable.unselected);
                    } else {
                        focChecked = true;
                        ivFocChecked.setImageResource(R.drawable.selected);
                    }
                    getcustomerdata();
                }

            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public ArrayList<SalesHeaderDataModel> filter(String searchKey) {
        ArrayList<SalesHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < salesHeaderArrayList.size(); i++) {
            SalesHeaderDataModel model = salesHeaderArrayList.get(i);
            if (model.getTransactionID().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void viewPDFInvoice(int pos, String invNo, String DelNoteInvoiceType) {
        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
        Intent intent = new Intent(InvoiceListActivity.this, PdfCreatorActivity.class);
        intent.putExtra("pkey",String.valueOf(salesHeaderArrayList.get(pos).getpKey()));
        intent.putExtra("custid",salesHeaderArrayList.get(pos).getCusId());

            if (DelNoteInvoiceType.equals("DNS"))
                intent.putExtra("pageFlag", "DelDelNote");
            else
                intent.putExtra("pageFlag","invoice");
        startActivity(intent);
       }
        else{
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
            if (printerlist.size() == 1) {
                String dupl_status = InvoiceHeaderTableAdapter.getDuplicateStatus(String.valueOf(salesHeaderArrayList.get(pos).getpKey()));
                if (printerlist.get(0).getPrinterModel().equals("6824")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                    progressBar.show();
                    PrintMIP480 print = new PrintMIP480(InvoiceListActivity.this, String.valueOf(salesHeaderArrayList.get(pos).getpKey()), salesHeaderArrayList.get(pos).getCusId(), InvoiceListActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                    print.printData();

                }
                else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                    progressBar.show();
                    PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(InvoiceListActivity.this, String.valueOf(salesHeaderArrayList.get(pos).getpKey()), salesHeaderArrayList.get(pos).getCusId(), InvoiceListActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                    print.printData();

                }
                else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                    progressBar.show();
                    String macAdd = printerlist.get(0).getMacID();
                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                    Rp4Printer printer = new Rp4Printer(InvoiceListActivity.this, path, macAdd, "inv", String.valueOf(salesHeaderArrayList.get(pos).getpKey()), salesHeaderArrayList.get(pos).getCusId(), dupl_status);
                    printer.print();
                }
            }
            else
            {

                printpkey=String.valueOf(salesHeaderArrayList.get(pos).getpKey());
                printcustid= salesHeaderArrayList.get(pos).getCusId();
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
//                            getResources().getString(R.string.ok), "", "Add_printer", null);
                Intent intent = new Intent(InvoiceListActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "InvoiceReport");
                intent.putExtra("printcustid", printcustid);
                intent.putExtra("printpkey", printpkey);
                startActivity(intent);
            }

        }


    }

    @Override
    public void delete(int pos) {
//        try{
            item_list.clear();
            item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(salesHeaderArrayList.get(pos).getpKey()));
            if (!getCalculatedBatchNew(item_list,pos).equals("Y")) {
                BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                Bundle bundle = new Bundle();
                bundle.putString("isPage", "summary");
                bundle.putString("itemId", getCalculatedBatchNew(item_list,pos));
                bundle.putString("isIssue", "finalQtyIssue");
                undoDialogFragment.setArguments(bundle);
                undoDialogFragment.show(getSupportFragmentManager(), "undo");
            }
            else {
                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                if (onGoingTransaction_list.size() > 0) {
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
                            .setPositiveButtonText(getResources().getString(R.string.ok))
                            .setTag("")
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                } else {
                    indexValue = pos;
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                        registerReceiver(broadcast_reciever, new IntentFilter("salesAH"),Context.RECEIVER_NOT_EXPORTED);
                    } else {
                        registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));

//                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));
                    }
                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        DataSynchronizing dataSynchronizing = new DataSynchronizing(InvoiceListActivity.this, "salesAH", InvoiceListActivity.activity);
                        dataSynchronizing.callAllOfflineData();


                    } else {
                       // Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                getResources().getString(R.string.ok), "", "", "");
                    }

                }
            }
//        }catch(Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("salesAH")) {
                unregisterReceiver(broadcast_reciever);
                cus_id=salesHeaderArrayList.get(indexValue).getCusId();
                int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(salesHeaderArrayList.get(indexValue).getCreatedDate()),
                        salesHeaderArrayList.get(indexValue).getCusId());
                String isexists=ARCollectionHeaderTableAdapter.isdataexistwithcustomer(salesHeaderArrayList.get(indexValue).getSaleNumber());
                //int count=0;
//                if (count == 0) {
////                    if (ARHeaderArrayList.get(indexValue).getStatus().equals("1")) {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
//                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(indexValue));
////                    } else {
////                        showAlertDialog("", getResources().getString(R.string.The_AR_transaction_not_found_please_check_whether_the_AR_is_synced_or_not),
////                                getResources().getString(R.string.ok), "", "", "");
////                    }
//                }
//                else
//                {
                    if(isexists.equals("1")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Ar_collected_for_this_invoice_you_cannot_delete),
                                getResources().getString(R.string.ok), "", "", "");
                    }
                    else
                    {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(indexValue));
                    }
//                }


            }
        }
    };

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
                .isCancelable(false)
                .show();
    }

    private String getWhereQuery() {
        // String qry = "'SL','GR','BR','FC'";
        String qry = "";
        if (salesChecked) {
            qry = "'SL'";
        }
        if (gdRtnChecked) {
            if (qry.length() == 0) {
                qry = "'GR'";
            } else {
                qry = qry + ",'GR'";
            }
        }
        if (bdRtnChecked) {
            if (qry.length() == 0) {
                qry = "'BR'";
            } else {
                qry = qry + ",'BR'";
            }
        }
        if (focChecked) {
            if (qry.length() == 0) {
                qry = "'FC'";
            } else {
                qry = qry + ",'FC'";
            }
        }
        return qry;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(cus_id);
                VoidID = (String) supplementaryValues;

                int checkisvoidenable = 1;
                ArrayList<SalesDetailDataModel> invoiceList = new ArrayList<>();
//                invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGR(String.valueOf(pkeynew1)));
                invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGRNew(String.valueOf(salesHeaderArrayList.get(Integer.parseInt((String) supplementaryValues)).getpKey())));
                for (int i = 0; i < invoiceList.size(); i++) {
                    String Itm_id = invoiceList.get(i).getCld_itm_id();
                    String TotalQty = invoiceList.get(i).getOdd_TotalQty();
                    String StockTotalQty = StockTableAdapter.getFinalQty(Itm_id);
                    if (Integer.parseInt(StockTotalQty) < Integer.parseInt(TotalQty)) {
                        checkisvoidenable = 0;
                        break;
                    }
                }
                if (checkisvoidenable == 1) {
                    if (cusData.getCus_enforce_void().equals("Y")) {
                        if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                            sendahvoidApprovalPhp(Integer.parseInt((String) supplementaryValues));
                        }else {

                            VoidDialogFragment voidDialog = new VoidDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", cus_id);
                            bundle.putString("feature_name", "Void");
                            bundle.putString("index", (String) supplementaryValues);
                            voidDialog.setArguments(bundle);
                            voidDialog.show(getSupportFragmentManager(), "Void");
                            return;
                        }
                        //return;

                    } else {


                        callVoidPhp(Integer.parseInt((String) supplementaryValues));
                    }
                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_cannot_void_this_invoice),
//                            getResources().getString(R.string.ok), "", "NotAllow", "");
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_cannot_void_this_invoice_succient_stock),
                            getResources().getString(R.string.ok), "", "NotAllow", "");
                }
            } else {
                //Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void callVoidPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidSalesReqPHP)
                    .setKeys(voidSalesReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            salesHeaderArrayList.get(pos).getSaleNumber(), "", "",
                            getString(R.string.datakey)
                    })
                    .setTag(voidSalesReqTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidSalesReqTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else
                {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidSalesReqJson,
                            Constants.JSON_ARRAY_RESULT);

                    boolean shouldFinish = false;
                    android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
                    dbOuter.beginTransaction();

                    try {
                    if (Integer.parseInt(res[0][0]) > 0)
                    {
                        String ordID="0";
                        item_list.clear();
                        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(dbOuter,String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                        for (int i = 0; i < item_list.size(); i++) {
                            ordID=item_list.get(i).getOrd_ID();
                            int qty = 0;
                            double qtyn = 0;
                            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                    qty = -qty;
                                    FocTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qty, cus_id);
                                }else{
                                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                    qtyn = -qtyn;
                                    FocTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn, cus_id);
                                }
                            }
                            else {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                }else {

                                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                }
                            }

                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                                }else{
                                    BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn);
                                }
                            } else {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    StockTableAdapter.updateStockQtySales(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());}
                                else{
                                    StockTableAdapter.updateStockQtySales(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item());
                                }
                            }
                            if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR")  || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                batchList.clear();
                                if (item_list.get(i).getRetType().equals("RE")) {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(dbOuter,String.valueOf(salesHeaderArrayList.get(sup).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
                                } else {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(dbOuter,String.valueOf(salesHeaderArrayList.get(sup).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
                                }
                                String batchQtyGR;
                                String batchQtyBR;
                                int batcQty = 0;
                                double batcQtyd = 0;
                                for (int j = 0; j < batchList.size(); j++) {
                                    if (batchList.get(j).getSpec().equals("Y")) {
                                        batchQtyGR = StockBatchTableAdapter.getBatchQtyId(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        if(item_list.get(i).getWeighing_item().equals("N")) {
                                            batcQty = Integer.parseInt(batchList.get(j).getBatchQty());
                                        }else {
                                            batcQtyd = Double.parseDouble(batchList.get(j).getBatchQty());
                                        }
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
                                                BadStockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                                    int batchUpdateQty = Integer.parseInt(batchQtyBR) - batcQty;
                                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
                                                }else{
                                                  double  batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQtyd;
                                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                                }
//                                                BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        } else {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
                                                StockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                if(batchList.get(j).getWeighingItem().equals("N")) {
                                                    int batchUpdateQty = Integer.parseInt(batchQtyGR) - batcQty;
                                                    StockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
                                                }else{
                                                    double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQtyd;
                                                    StockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                                }
//                                                StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        }

//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                                    }
                                    else
                                        {
                                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                                                BadStockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                StockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            }
//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                                        }

                                    ReturnBatchDataTableAdapter.updateUploadFlag(dbOuter,"Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));

                                }
                            }
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
                                    int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
                                    int NewHQty = Hqty + VoidHqty;
                                    int NewLQty = Lqty + VoidLqty;
                                    ReturnItemsTableAdapter.updateQtyAdd(dbOuter,String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                            item_list.get(i).getRet_Invoice_No());
                                }else{
                                    double Hqty = Double.parseDouble(ReturnItemsTableAdapter.getHUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    double Lqty = Double.parseDouble(ReturnItemsTableAdapter.getLUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                    double VoidHqty = Double.parseDouble(item_list.get(i).getCaseQty());
                                    double VoidLqty = Double.parseDouble(item_list.get(i).getPieceQty());
                                    double NewHQty = Hqty + VoidHqty;
                                    double NewLQty = Lqty + VoidLqty;
                                    ReturnItemsTableAdapter.updateQtyAdd(dbOuter,String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                            item_list.get(i).getRet_Invoice_No());
                                }
                            }
                        }

                        salesBatchList.clear();
                        salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(dbOuter,String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                        for (int j = 0; j < salesBatchList.size(); j++) {
                           // if (item_list.get(i).getTransactionType().equals(salesBatchList.get(j).getTransType())) {
                            String weighingitem = salesBatchList.get(j).getWeighingItem();
                            if (weighingitem == null || weighingitem.trim().isEmpty() || weighingitem.equals("")) {
                                weighingitem = RouteItemsTableAdapter.getWeighingItem(dbOuter,salesBatchList.get(j).getItemId());
                            }
                                if (RouteItemsTableAdapter.getSpec(dbOuter,salesBatchList.get(j).getItemId()).equals("Y")) {
                                    StockBatchTableAdapter.update_Total_qty(dbOuter,salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), weighingitem);
                                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()), salesBatchList.get(j).getDspSerialId());
                                } else {
                                    StockBatchTableAdapter.insertSerialData(dbOuter,salesBatchList.get(j));
                                    //  InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()), salesBatchList.get(j).getDspSerialId());
                                }
                            //}
                        }
                        ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(dbOuter,salesHeaderArrayList.get(sup).getSaleNumber());
                        InvoiceHeaderTableAdapter.updatevoidflagAH(dbOuter,salesHeaderArrayList.get(sup).getpKey(), key1, pass1);
                        RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter,ordID,"N");
                        salesHeaderArrayList.get(sup).setVoidFlag("1");
                        if (salesHeaderArrayList.get(sup).getPayment_type().equals("CR")) {
                            Double Orderamount = 0.0;
                            Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter,cus_id, salesHeaderArrayList.get(sup).getOrd_ID()));
                            if (Orderamount > 0) {
                                CusOrderAmtTableAdapter.updateOrderAmount(dbOuter,cus_id, Orderamount);
                            }
                        }

                        dbOuter.setTransactionSuccessful();
                        shouldFinish = true;

                        // insertVanStockPhp(sup);

                        //   invoiceListAdapter.notifyItemChanged(sup);


                    }
                    else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
//                                showAlertDialog(res[0][1], res[0][2],
//                                        getResources().getString(R.string.ok), "", "", "");
                      }

                    }
                    catch (Exception e) {
                    e.printStackTrace();
                    android.util.Log.e("InvoiceConfirmation", "Transaction failed", e);
                    } finally
                    {
                    if (dbOuter.inTransaction()) {
                        dbOuter.endTransaction();
                    }
                }

                if (shouldFinish) {
                    insertVanStockPhp(sup);
                }
                else
                {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.try_again), getResources().getString(R.string.ok), "", "","");
                }
//                  } catch (Exception e){
//                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                  }
                /////////////////////////////////////////////////////////////////////
              }
            }
            break;
            case Constants.InsAHVoidTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAHVoidJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            //int sup = (int) supplementary;
                            //invoiceListAdapter.notifyItemChanged(sup);
//                            AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                            AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId",cus_id);
                            bundle1.putString("TrnNumber",salno);
                            bundle1.putString("index",String.valueOf(sup));
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction =this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }

            }
            break;
            case Constants.InsVanStockTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            int sup = (int) supplementary;
                            invoiceListAdapter.notifyItemChanged(sup);
                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }
                break;
            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case Constants.InsVanStockTag:{
                    showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                            getResources().getString(R.string.ok), "", "", "");
            }
            case voidSalesReqTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            case InsAHVoidTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }

        }
    }


    public void insertVanStockPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsVanStockPHP)
                    .setTag(Constants.InsVanStockTag)
                    .setKeys(Constants.InsVanStockRequestKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .setSupplementary(pos)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private String getVanStockItemsJson() {
            JSONObject obj;
            JSONArray jsonArray = new JSONArray();
    //        ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    //        vanStock_list = StockTableAdapter.getAllItemsGRBR();
            vanStock_list = StockTableAdapter.getAllItemsGRBR();
            for (int i = 0; i < vanStock_list.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                    obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                    obj.put("vsn_Type", vanStock_list.get(i).getItemType());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
            }
            Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
            return String.valueOf(jsonArray);

    }
    private String getVanStockBatchJson() {
            String type;
            JSONObject obj;
            JSONArray jsonArray = new JSONArray();
            HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

            for (int i = 0; i < vanStock_list.size(); i++) {
                type = vanStock_list.get(i).getItemType();
                ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

                for (int j = 0; j < vanStockList.size(); j++) {
                    BatchArrayList batch = vanStockList.get(j);
                    String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                    // Only add the batch if it hasn't been added before
                    if (!uniqueBatches.contains(uniqueKey)) {
                        uniqueBatches.add(uniqueKey);
                        obj = new JSONObject();
                        try {
                            obj.put("vsb_Code", batch.getBatch_Code());
                            obj.put("vsb_Qty", batch.getLiQty());
                            obj.put("vsb_prd_ID", batch.getItemId());
                            obj.put("vsb_Date", batch.getBatch_Date());
                            obj.put("baseUom", batch.getBatch_Uom());
                            obj.put("vsn_Type", batch.getType());
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        jsonArray.put(obj);
                    }
                }
            }

            Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
            return String.valueOf(jsonArray);

    }

    private void sendahvoidApprovalPhp(int indx) {
        try{

            salno = salesHeaderArrayList.get(indx).getSaleNumber();
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsAHVoidPHP)
                        .setTag(InsAHVoidTag)
                        .setKeys(InsAHVoidDataKeys)
                        .setValues(new String[]{salesHeaderArrayList.get(indx).getSaleNumber(),StartEndDayProcessSharedPref.getUdpId(),"SL",LoginSharedPref.getUsrId(),cus_id,LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(indx)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsAHVoidTag,"");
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
    public void callVoidPhpNew(int pos, String key, String pass) {
        try{
            key1 = key;
            pass1 = pass;
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidSalesReqPHP)
                    .setKeys(voidSalesReqKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            salesHeaderArrayList.get(pos).getSaleNumber(), key1, pass1,
                            getString(R.string.datakey)
                    })
                    .setTag(voidSalesReqTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void callback(String salno,String index) {

            int sup=Integer.parseInt(index);
            String ordID="0";
        item_list.clear();
        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
        for (int i = 0; i < item_list.size(); i++) {
            ordID=item_list.get(i).getOrd_ID();
            int qty = 0;
            double qtyn = 0;
            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                if(item_list.get(i).getWeighing_item().equals("N")) {
                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                    qty = -qty;
                    FocTableAdapter.updateStockQtyFOC(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty),item_list.get(i).getWeighing_item(),cus_id);
                } else{
                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                    qtyn = -qtyn;
                    FocTableAdapter.updateStockQtyFOC(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn),item_list.get(i).getWeighing_item(), cus_id);
                }
            } else {
                if(item_list.get(i).getWeighing_item().equals("N")) {
                    qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                }else {

                    qtyn = Double.parseDouble(item_list.get(i).getOdd_TotalQty());}




            }

            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                if(item_list.get(i).getWeighing_item().equals("N")) {
                    BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                }else{
                    BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qtyn);
                }
            } else {
                if(item_list.get(i).getWeighing_item().equals("N")) {
                    StockTableAdapter.updateStockQtySales(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qty), item_list.get(i).getWeighing_item());}
                else{
                    StockTableAdapter.updateStockQtySales(Integer.parseInt(item_list.get(i).getCld_itm_id()), String.valueOf(qtyn), item_list.get(i).getWeighing_item());
                }
            }

            if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR")  || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                batchList.clear();
                if (item_list.get(i).getRetType().equals("RE")) {
                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(salesHeaderArrayList.get(sup).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
                } else {
                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(salesHeaderArrayList.get(sup).getpKey()), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
                }
                String batchQtyGR;
                String batchQtyBR;
                int batcQty = 0;
                double batcQtyd = 0;
                for (int j = 0; j < batchList.size(); j++) {
                    if (batchList.get(j).getSpec().equals("Y")) {
                        batchQtyGR = StockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        if(item_list.get(i).getWeighing_item().equals("N")) {
                            batcQty = Integer.parseInt(batchList.get(j).getBatchQty());
                        }else {
                            batcQtyd = Double.parseDouble(batchList.get(j).getBatchQty());
                        }
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                            if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
                                BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                            } else {
                                if(item_list.get(i).getWeighing_item().equals("N")) {
                                    int batchUpdateQty = Integer.parseInt(batchQtyBR) - batcQty;
                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
                                }else{
                                    double  batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQtyd;
                                    BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                }
//                                                BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                            }
                        } else {
                            if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
                                StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                            } else {
                                if(batchList.get(j).getWeighingItem().equals("N")) {
                                    int batchUpdateQty = Integer.parseInt(batchQtyGR) - batcQty;
                                    StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
                                }else{
                                    double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQtyd;
                                    StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));

                                }
//                                                StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                            }
                        }
//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                    } else {
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                            BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        } else {
                            StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        }
//                        ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                    }

                    ReturnBatchDataTableAdapter.updateUploadFlag("Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()));
                }
            }
            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                if(item_list.get(i).getWeighing_item().equals("N")) {
                    int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                    int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                    int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
                    int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
                    int NewHQty = Hqty + VoidHqty;
                    int NewLQty = Lqty + VoidLqty;
                    ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                            item_list.get(i).getRet_Invoice_No());
                }else{
                    double Hqty = Double.parseDouble(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                    double Lqty = Double.parseDouble(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                    double VoidHqty = Double.parseDouble(item_list.get(i).getCaseQty());
                    double VoidLqty = Double.parseDouble(item_list.get(i).getPieceQty());
                    double NewHQty = Hqty + VoidHqty;
                    double NewLQty = Lqty + VoidLqty;
                    ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                            item_list.get(i).getRet_Invoice_No());
                }
            }
        }
        salesBatchList.clear();
        salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(String.valueOf(salesHeaderArrayList.get(sup).getpKey()));

        for (int j = 0; j < salesBatchList.size(); j++) {
           // if (item_list.get(i).getTransactionType().equals(salesBatchList.get(j).getTransType())) {

                String spec = salesBatchList.get(j).getSpec();
                String weighingitem = salesBatchList.get(j).getWeighingItem();

                // if spec is null, take from RouteItemTableAdapter
                if (spec == null) {
                    spec = RouteItemsTableAdapter.getSpec(salesBatchList.get(j).getItemId());
                }
            if (weighingitem == null || weighingitem.trim().isEmpty() || weighingitem.equals("")) {
                    weighingitem = RouteItemsTableAdapter.getWeighingItem(salesBatchList.get(j).getItemId());
                }


//                    if(salesBatchList.get(j).getSpec().equals("Y")) {
                if ("Y".equals(spec)) {
                    StockBatchTableAdapter.update_Total_qty(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), weighingitem);
                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()), salesBatchList.get(j).getDspSerialId());
                } else {
                    StockBatchTableAdapter.insertSerialData(salesBatchList.get(j));
                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(salesHeaderArrayList.get(sup).getpKey()), salesBatchList.get(j).getDspSerialId());
                }
//            }
        }
        ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(salesHeaderArrayList.get(sup).getSaleNumber());
        InvoiceHeaderTableAdapter.updatevoidflagAH(salesHeaderArrayList.get(sup).getpKey(), key1, pass1);
        RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(ordID,"N");
        salesHeaderArrayList.get(sup).setVoidFlag("1");
        if (salesHeaderArrayList.get(sup).getPayment_type().equals("CR")) {
            Double Orderamount = 0.0;
            Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(cus_id, salesHeaderArrayList.get(sup).getOrd_ID()));
            if (Orderamount > 0) {
                CusOrderAmtTableAdapter.updateOrderAmount(cus_id, Orderamount);
            }
        }

        insertVanStockPhp(sup);
            //   invoiceListAdapter.notifyItemChanged(sup);



    }

    @Override
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
//                        "", "","");
                Intent intent = new Intent(InvoiceListActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "InvoiceReport");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);
            }
        });
    }


    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });
    }
    private String getCalculatedBatchNew(ArrayList<SalesDetailDataModel> sales_details,int pos) {
        String itemId="";
        try {
            for (int i = 0; i < sales_details.size(); i++) {
                if ((sales_details.get(i).getSpec().equals("Y"))) {
                    //  double upcHDb = Double.parseDouble(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(sales_details.get(i).getHigherUpc())));
                    // double upcLDb = Double.parseDouble(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(sales_details.get(i).getLowerUpc())));
                    double upcHDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedHigherUom()));
                    double upcLDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(sales_details.get(i).getCld_itm_id(),sales_details.get(i).getSelectedLowerUom()));
                    Double batchTotal = 0.00;
                    ArrayList<BatchArrayList> model;
                    Double salesTotal = Double.parseDouble(sales_details.get(i).getCaseQty()) * upcHDb + Double.parseDouble(sales_details.get(i).getPieceQty())*upcLDb;
                    if (sales_details.get(i).getTransactionType().equals("GR") || sales_details.get(i).getTransactionType().equals("BBFGR")  || sales_details.get(i).getTransactionType().equals("BR") || sales_details.get(i).getTransactionType().equals("BBFBR")) {

                        batchList.clear();
                        if (sales_details.get(i).getRetType().equals("RE")) {
                            model = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(salesHeaderArrayList.get(pos).getpKey()), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType(), sales_details.get(i).getRet_Invoice_No());
                        } else {
                            model = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(salesHeaderArrayList.get(pos).getpKey()), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType());
                        }
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getBatchQty()))));

                        }
                    }
                    else {
                        model = InvoiceBatchTableAdapter.getAllBatchUploadDataWithHeadrSummary(String.valueOf(salesHeaderArrayList.get(pos).getpKey()),sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType());
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getLiQty()))));

                        }
                    }

                    if ((Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",salesTotal))) == Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", batchTotal))) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = sales_details.get(i).getCld_itm_id();
                        } else {
                            itemId = itemId + "," + sales_details.get(i).getCld_itm_id();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Invoice Void AH Header Item Level Qty And Batch Qty Mismatch");
                            logFile.generateKeyValueLog("Item Code",RouteItemsTableAdapter.getSingleItemCode(sales_details.get(i).getCld_itm_id()));
                            logFile.generateKeyValueLog("Item Total", String.valueOf(salesTotal));
                            logFile.generateKeyValueLog("Batch Total", String.valueOf(batchTotal));

                        }
                    }

                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "","");
        }
        if(itemId.equals("")){
            return "Y";
        }
        else {
            return itemId;
        }

    }

}