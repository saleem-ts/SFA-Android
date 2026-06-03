package com.product.sfa.actionhistory.salesjob.salesjobdetail;


import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.FilterActivity;
import com.product.sfa.Print;
import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqKeys;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;

public class InvoiceDetailsActivity extends AppCompact implements VoidListener,CustomAlertDialog.OnAlertButtonClickListeners,Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<SalesDetailDataModel> summaryList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    private static InvoiceDetailsActivity activity;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal,tvTotalInvAmt,tvDelnoteTag,tvInvoiceTag;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubTotal,tvLpoLabel,tvTransCurrency,tvTransCurrTotalAmt,tvTransCurrPaidAmt,tvTransCurrencyLabel,tvTransCurrTotalAmtLabel,tvTransCurrPaidAmtLabel;
    TextView tvStatus,tvSalesNo,tvDate,tvTime,tvVoid,tvCusCode,tvCusName,tvFocValue,tvFocDiscount,tvFocVat,tvFocSubTotal,tvPaymentType,tvPaymentSubType,tvPaymentDivider,tvTotalAmoutPaid,tvBalanceAmount;
    RelativeLayout rlTitle,rlPdf,rlBack;
    CardView cvPdf;
    EditText etSearch;
    String  pKeyGR = "0", pKeyBR = "0",printcustid="",printpkey="",transAmt,transCurrency,delNoteInvType;
    TextView tvActivityTitle,tvNoData,tvComments;
    LinearLayout liPreviwImage,ll_currency_value,ll_currency_text;
    View albView;
    private InvoiceDetailsAHAdapter invoiceSummaryAdapter;
    public ProgressBar progressBar;
    String cusCode,cusName,transactionDate,transactionTime,orderId,status,pos,key1 = "", pass1 = "",salesNumber,VoidID="",vat,subtotal,createdDate="",pKey,voidFlag,customer_id,totalInvAmt,totalSalesAmt,totalGdRtnAmt,totalBdRtnAmt,totalSalesVat,totalGdRtnVat,totalBdRtnVat,totalFreeSampleAmt,page,paymentType,amountPaid,LPONumber;
    Handler handler = new Handler();
    LanguageManager languageManager;
    RelativeLayout rl_view_file,rl_attachImage;
    ImageView ivSign,ivImageReceipt1,ivImageReceipt2;;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;

    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private ArrayList<BatchArrayList> salesBatchList = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList = new ArrayList<>();
    private LogFile logFile;


    String[] itemName = {"Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g","Storke Toffifee 400g"};
    String[] upc = {"10","10","10","10","10"};
    String[] invoiceType = {"Sales","Sales","B RTN","FOC","G RTN"};
    String[] lineTotal = {"45.00","45.00","45.00","45.00","45.00"};
    String[] casePrice = {"10.00","10.00","10.00","10.00","10.00"};
    String[] piecePrice = {"2.00","2.00","2.00","2.00","2.00"};
    String[] caseQty = {"8","2","1","2","2"};
    String[] pieceQty = {"2","2","2","2","2",};


    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InvoiceDetailTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            OrderARInvoiceImageAndPdfTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            FocTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_invoice_details);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();

            listener();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
    protected void onResume() {
        super.onResume();
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
                filteredData();
            }
        }, 1);
    }
    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("InvoiceHistory");
        finish();
//        showAlertDialog("Alert", "Do you want to exit", "Yes", "No", "back");
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("pKey")) {
            pKey = getIntent().getStringExtra("pKey");
            customer_id = getIntent().getStringExtra("customer_id");
            voidFlag = getIntent().getStringExtra("voidFlag");
            totalInvAmt = getIntent().getStringExtra("totalInvAmt");
            vat = getIntent().getStringExtra("vat");
            subtotal = getIntent().getStringExtra("subtotal");
            totalSalesAmt = getIntent().getStringExtra("totalSalesAmt");
            totalGdRtnAmt = getIntent().getStringExtra("totalGdRtnAmt");
            totalBdRtnAmt = getIntent().getStringExtra("totalBdRtnAmt");
            totalSalesVat = getIntent().getStringExtra("totalSalesVat");
            totalGdRtnVat = getIntent().getStringExtra("totalGdRtnVat");
            totalBdRtnVat = getIntent().getStringExtra("totalBdRtnVat");
            totalFreeSampleAmt = getIntent().getStringExtra("totalFreeSampleAmt");
            page = getIntent().getStringExtra("page");
            paymentType = getIntent().getStringExtra("paymentType");
            amountPaid = getIntent().getStringExtra("amountPaid");
            createdDate = getIntent().getStringExtra("createdDate");
            salesNumber = getIntent().getStringExtra("salesNumber");
            transactionDate = getIntent().getStringExtra("transactionDate");
            transactionTime = getIntent().getStringExtra("transactionTime");
            cusCode = getIntent().getStringExtra("cusCode");
            cusName = getIntent().getStringExtra("cusName");
            orderId = getIntent().getStringExtra("orderId");
            pos = getIntent().getStringExtra("pos");
            status = getIntent().getStringExtra("status");
            LPONumber = getIntent().getStringExtra("LPONumber");
            transCurrency = getIntent().getStringExtra("transCurrency");
            transAmt = getIntent().getStringExtra("transAmt");
            delNoteInvType = getIntent().getStringExtra("delNoteInvType");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        pKey = savedInstanceState.getString("pKey");
        customer_id = savedInstanceState.getString("customer_id");
        voidFlag = savedInstanceState.getString("voidFlag");
        totalInvAmt = savedInstanceState.getString("totalInvAmt");
        vat = savedInstanceState.getString("vat");
        subtotal = savedInstanceState.getString("subtotal");
        totalSalesAmt = savedInstanceState.getString("totalSalesAmt");
        totalGdRtnAmt = savedInstanceState.getString("totalGdRtnAmt");
        totalBdRtnAmt = savedInstanceState.getString("totalBdRtnAmt");
        totalSalesVat = savedInstanceState.getString("totalSalesVat");
        totalGdRtnVat = savedInstanceState.getString("totalGdRtnVat");
        totalBdRtnVat = savedInstanceState.getString("totalBdRtnVat");
        totalFreeSampleAmt = savedInstanceState.getString("totalFreeSampleAmt");
        page = savedInstanceState.getString("page");
        paymentType = savedInstanceState.getString("paymentType");
        amountPaid = savedInstanceState.getString("amountPaid");
        createdDate = savedInstanceState.getString("createdDate");
        salesNumber = savedInstanceState.getString("salesNumber");
        orderId = savedInstanceState.getString("orderId");
        pos = savedInstanceState.getString("pos");
        LPONumber = savedInstanceState.getString("LPONumber");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("pKey", pKey);
        outState.putString("customer_id", customer_id);
        outState.putString("voidFlag", voidFlag);
        outState.putString("totalInvAmt", totalInvAmt);
        outState.putString("vat", vat);
        outState.putString("subtotal", subtotal);
        outState.putString("totalSalesAmt", totalSalesAmt);
        outState.putString("totalGdRtnAmt", totalGdRtnAmt);
        outState.putString("totalBdRtnAmt", totalBdRtnAmt);
        outState.putString("totalSalesVat", totalSalesVat);
        outState.putString("totalGdRtnVat", totalGdRtnVat);
        outState.putString("totalBdRtnVat", totalBdRtnVat);
        outState.putString("totalFreeSampleAmt", totalFreeSampleAmt);
        outState.putString("page", page);
        outState.putString("paymentType", paymentType);
        outState.putString("amountPaid", amountPaid);
        outState.putString("createdDate", createdDate);
        outState.putString("salesNumber", salesNumber);
        outState.putString("orderId", orderId);
        outState.putString("pos", pos);
        outState.putString("LPONumber", LPONumber);
    }

    private void setCategorySpinner() {
        try{
            categoryList = new ArrayList<>();
            ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_category));
            categoryList.add(dataModel);
            for (int i = 0; i < cateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(cateList.get(i).getName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(cateList.get(i).getCatArabicName());
                }
                categoryList.add(data);
            }

            categoryAdapter = new SpinnerAdapter(InvoiceDetailsActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setsubCatSpinner() {
        try{
            subCatList = new ArrayList<>();
            ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_Subcategory));
            subCatList.add(dataModel);
            for (int i = 0; i < subCateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(subCateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(subCateList.get(i).getName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(subCateList.get(i).getSubArabicName());
                }
                subCatList.add(data);
            }

            subCatAdapter = new SpinnerAdapter(InvoiceDetailsActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getcustomerdata() {
        try{
            summaryList.clear();
            ArrayList<SalesDetailDataModel> invoiceList = new ArrayList<>();
            invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetails(pKey));
            Double Disc=0.0;
            for (int i = 0; i < invoiceList.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                if(languageManager.getLang().equals("en")){
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(invoiceList.get(i).getCld_itm_id()));}
                else {
                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(invoiceList.get(i).getCld_itm_id()));}
                model.setItm_code(RouteItemsTableAdapter.getSingleItemCode(invoiceList.get(i).getCld_itm_id()));
                model.setItmId(invoiceList.get(i).getCld_itm_id());
                model.setUpc(invoiceList.get(i).getUpc());
                model.setTransactionType(invoiceList.get(i).getTransactionType());
                model.setLineTotal(invoiceList.get(i).getLineTotal());
                model.setCasePrice(invoiceList.get(i).getCasePrice());
                model.setPiecePrice(invoiceList.get(i).getPiecePrice());
                model.setCaseQty(invoiceList.get(i).getCaseQty());
                model.setPieceQty(invoiceList.get(i).getPieceQty());
                model.setSelectedHigherUom(invoiceList.get(i).getSelectedHigherUom());
                model.setSelectedLowerUom(invoiceList.get(i).getSelectedLowerUom());
                model.setVatPercent(invoiceList.get(i).getVatPercent());
                model.setCatID(invoiceList.get(i).getCatID());
                model.setSubCatID(invoiceList.get(i).getSubCatID());
                model.setRetType(invoiceList.get(i).getRetType());
                model.setRet_Invoice_No(invoiceList.get(i).getRet_Invoice_No());
                model.setSpec(RouteItemsTableAdapter.getSpec(invoiceList.get(i).getCld_itm_id()));
                Disc=Disc+ Double.parseDouble(invoiceList.get(i).getDiscount());
                summaryList.add(model);
            }
            invoiceSummaryAdapter.notifyDataSetChanged();
            tvSalesValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalSalesAmt)));
            tvSalesVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalSalesVat)));
            Double subSalesTotal=Double.parseDouble(totalSalesAmt)+Double.parseDouble(totalSalesVat)-Disc;
            tvBrValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalBdRtnAmt)));
            tvBrVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalBdRtnVat)));
            tvSalesSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",subSalesTotal));
            tvSalesDiscount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Disc));
            Double subBrTotal=Double.parseDouble(totalBdRtnAmt)+Double.parseDouble(totalBdRtnVat);
            tvBrSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",subBrTotal));

            tvGrValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalGdRtnAmt)));
            tvGrVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalGdRtnVat)));
            Double subGrTotal=Double.parseDouble(totalGdRtnAmt)+Double.parseDouble(totalGdRtnVat);
            tvGrSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",subGrTotal));
            Double total = Double.parseDouble(totalInvAmt);
            tvTotalInvAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));

            tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
    //        tvFocSubTotal.setText(totalFreeSampleAmt);
            Double TotFreeSampleAmt = Double.parseDouble(totalFreeSampleAmt);

            tvFocSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",TotFreeSampleAmt));

            Double totalAmountPaid = Double.parseDouble(amountPaid);
            tvTotalAmoutPaid.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalAmountPaid));
            Double balAmount = Double.parseDouble(totalInvAmt)-Double.parseDouble(amountPaid);
            tvBalanceAmount.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",balAmount));

            if(paymentType.equals("HC")&&!LoginSharedPref.getBaseCurrency().equals(transCurrency)&&!transCurrency.equals("")&&!transCurrency.equals("null")) {
                ll_currency_text.setVisibility(View.VISIBLE);
                ll_currency_value.setVisibility(View.VISIBLE);
                tvTransCurrency.setVisibility(View.VISIBLE);
                tvTransCurrPaidAmt.setVisibility(View.VISIBLE);
                tvTransCurrTotalAmt.setVisibility(View.VISIBLE);
                tvTransCurrencyLabel.setVisibility(View.VISIBLE);
                tvTransCurrPaidAmtLabel.setVisibility(View.VISIBLE);
                tvTransCurrTotalAmtLabel.setVisibility(View.VISIBLE);
                tvTransCurrency.setText(transCurrency);
                tvTransCurrPaidAmt.setText(transAmt);
                tvTransCurrTotalAmt.setText(transAmt);
            }else{
                ll_currency_text.setVisibility(View.GONE);
                ll_currency_value.setVisibility(View.GONE);
                tvTransCurrency.setVisibility(View.GONE);
                tvTransCurrPaidAmt.setVisibility(View.GONE);
                tvTransCurrTotalAmt.setVisibility(View.GONE);
                tvTransCurrencyLabel.setVisibility(View.GONE);
                tvTransCurrPaidAmtLabel.setVisibility(View.GONE);
                tvTransCurrTotalAmtLabel.setVisibility(View.GONE);
            }

            if(paymentType.equals("HC")){
                tvPaymentType.setText(getResources().getString(R.string.cash));
                tvPaymentSubType.setText(getResources().getString(R.string.Hard_Cash));
                tvPaymentDivider.setVisibility(View.VISIBLE);
                liPreviwImage.setVisibility(View.INVISIBLE);
            }else if(paymentType.equals("POS")){
                tvPaymentType.setText(getResources().getString(R.string.cash));
                tvPaymentSubType.setText(getResources().getString(R.string.POS));
                tvPaymentDivider.setVisibility(View.VISIBLE);
                liPreviwImage.setVisibility(View.VISIBLE);
            }else if(paymentType.equals("OP")){
                tvPaymentType.setText(getResources().getString(R.string.cash));
                tvPaymentSubType.setText(getResources().getString(R.string.online_payment));
                tvPaymentDivider.setVisibility(View.VISIBLE);
                liPreviwImage.setVisibility(View.VISIBLE);
            }else{
                tvPaymentType.setText(getResources().getString(R.string.Credit));
                tvPaymentSubType.setVisibility(View.INVISIBLE);
                tvPaymentDivider.setVisibility(View.INVISIBLE);
                liPreviwImage.setVisibility(View.INVISIBLE);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            if(summaryList.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else{
                tvNoData.setVisibility(View.VISIBLE);
            }
            setCategorySpinner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        ivSearch = findViewById(R.id.iv_search_invoice_details);
        etSearch = findViewById(R.id.et_search_invoice_details);
        ivClear = findViewById(R.id.iv_clear_invoice_details);
        ivDot = findViewById(R.id.iv_greendot_invoice_details);
        ivFilter = findViewById(R.id.iv_filter_invoice_details);
        tvNoData = findViewById(R.id.tv_nodata_invoice_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        tvSalesValue = findViewById(R.id.tv_sales_value_invoice_details);
        tvSalesDiscount = findViewById(R.id.tv_sales_discount_invoice_details);
        tvSalesVat = findViewById(R.id.tv_sales_vat_invoice_details);
        tvTotalInvAmt = findViewById(R.id.tv_total_val_invoice_details);
        tvSalesSubTotal = findViewById(R.id.tv_sales_sub_total_invoice_details);
        tvGrValue = findViewById(R.id.tv_good_return_value_invoice_details);
        tvGrDiscount = findViewById(R.id.tv_good_return_discount_invoice_details);
        tvGrVat = findViewById(R.id.tv_good_return_vat_invoice_details);
        tvGrSubTotal = findViewById(R.id.tv_good_return_sub_total_invoice_details);
        tvBrValue = findViewById(R.id.tv_bad_return_value_invoice_details);
        tvBrDiscount = findViewById(R.id.tv_bad_return_discount_invoice_details);
        tvBrVat = findViewById(R.id.tv_bad_return_vat_invoice_details);
        tvBrSubTotal = findViewById(R.id.tv_bad_return_sub_total_invoice_details);
        tvFocValue = findViewById(R.id.tv_foc_value_invoice_details);
        tvFocDiscount = findViewById(R.id.tv_foc_discount_invoice_details);
        tvFocVat = findViewById(R.id.tv_foc_vat_invoice_details);
        tvFocSubTotal = findViewById(R.id.tv_foc_sub_total_invoice_details);
        tvPaymentType = findViewById(R.id.tv_payment_mode_value_request_details);
        tvPaymentSubType = findViewById(R.id.tv_payment_mode_sub_request_details);
        tvPaymentDivider = findViewById(R.id.tv_payment_mode_hypen_request_details);
        liPreviwImage = findViewById(R.id.li_preview_image);
        tvTotalAmoutPaid = findViewById(R.id.tv_paid_amnt_valueinvoice_details);
        tvBalanceAmount = findViewById(R.id.tv_Invoice_bal_value_valueinvoice_details);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tvVoid = findViewById(R.id.tv_void_flag_sub_request_details);
        tvSalesNo = findViewById(R.id.tv_invoice_number_invoice_list_adapter);
        tvStatus = findViewById(R.id.tv_void_invoice_list_adapter);
        tvDate = findViewById(R.id.tv_date_invoice_list_adapter);
        tvTime = findViewById(R.id.tv_time_invoice_list_adapter);
        tvCusCode = findViewById(R.id.tv_cus_code_invoice_list_adapter);
        tvCusName = findViewById(R.id.tv_customer_name_invoice_list_adapter);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.layout_invoice_details));
        languageManager = new LanguageManager(this);
        rl_view_file=findViewById(R.id.rl_view_file);
        ivSign=findViewById(R.id.iv_imageSignature);
        ivImageReceipt1=findViewById(R.id.iv_receipt_img1);
        ivImageReceipt2=findViewById(R.id.iv_receipt_img2);
        rl_attachImage=findViewById(R.id.rl_attach_img);
        tvComments=findViewById(R.id.tv_remark_text);
        tvLpoLabel=findViewById(R.id.tv_remark);
        ll_currency_value=findViewById(R.id.ll_trans_currency_row2);
        ll_currency_text=findViewById(R.id.ll_trans_currency_row1);
        tvTransCurrency=findViewById(R.id.tv_trans_curr_value);
        tvTransCurrencyLabel=findViewById(R.id.tv_trans_curr_heading);
        tvTransCurrTotalAmt=findViewById(R.id.tv_total_amount_value_tras_curr);
        tvTransCurrTotalAmtLabel=findViewById(R.id.tv_total_amount_tras_curr);
        tvTransCurrPaidAmt=findViewById(R.id.tv_paid_amt_val_trans_curr);
        tvTransCurrPaidAmtLabel=findViewById(R.id.tv_paid_amt_trans_curr);
        tvDelnoteTag= findViewById(R.id.tv_delnote);
        tvInvoiceTag = findViewById(R.id.tv_invoice_tag);

        if (logFile == null)
            logFile = new LogFile(this);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
        if(page.equals("invoiceKpi")){
            tvActivityTitle.setText(getResources().getString(R.string.invoices));
            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("0")) {
//                tvVoid.setText(getResources().getString(R.string.Active));
//                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
//                tvVoid.setText(getResources().getString(R.string.Void));
//                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                tvStatus.setText(getResources().getString(R.string.Void));
                tvStatus.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.INVISIBLE);
            }
        }else if(page.equals("invoicePaymentTypeKpi")) {
            tvActivityTitle.setText(getResources().getString(R.string.invoices));
            if (voidFlag.equals("0")) {
//                tvVoid.setText(getResources().getString(R.string.Active));
//                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
//                tvVoid.setText(getResources().getString(R.string.Void));
//                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                tvStatus.setText(getResources().getString(R.string.Void));
                tvStatus.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.INVISIBLE);
            }
            ivMenu.setVisibility(View.INVISIBLE);
        }
        else if(page.equals("invoiceAh")) {
            tvActivityTitle.setText(getResources().getString(R.string.AH_Sales_Job));
            ivMenu.setVisibility(View.VISIBLE);
            if (voidFlag.equals("0")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                ivMenu.setVisibility(View.INVISIBLE);
            }
            if (voidFlag.equals("0")) {
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));
                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvStatus.setText(getResources().getString(R.string.Void));
                tvStatus.setTextColor(Color.parseColor("#F7350A"));
                ivMenu.setVisibility(View.INVISIBLE);
            }
         //   ivMenu.setVisibility(View.VISIBLE);
            //Signature image
            String signImage = InvoiceHeaderTableAdapter.getSignatureImage(Integer.parseInt(pKey));
            try {
                Bitmap decodedBitmap = decodeBase64ToBitmap(signImage);

                if (decodedBitmap != null) {
                    ivSign.setImageBitmap(decodedBitmap);
                } else {
//                    Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
                    ivSign.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));

                }
            } catch (Exception e) {
                Log.e("BitmapDecode", "Decoding failed: " + e.getMessage());
            }

            }

        tvSalesNo.setText(salesNumber);
        tvDate.setText(transactionDate);
        tvTime.setText(transactionTime);
        tvCusCode.setText(cusCode);
        tvCusName.setText(cusName);

        //Comment
        String comment = InvoiceHeaderTableAdapter.getComment(Integer.parseInt(pKey));
        if(LPONumber.equals("")){
            tvComments.setVisibility(View.GONE);
            tvLpoLabel.setVisibility(View.GONE);
        }else {
            tvComments.setVisibility(View.VISIBLE);
            tvLpoLabel.setVisibility(View.VISIBLE);
            tvComments.setText(LPONumber);
        }
        if("INV".equals(delNoteInvType)){
            tvInvoiceTag.setVisibility(View.VISIBLE);
            tvDelnoteTag.setVisibility(View.INVISIBLE);
        }
        else if("DNS".equals(delNoteInvType)){
            tvDelnoteTag.setVisibility(View.VISIBLE);
            tvInvoiceTag.setVisibility(View.INVISIBLE);
        }

        }




    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_invoice_details);
        setCustomerLayoutManager();
        invoiceSummaryAdapter = new InvoiceDetailsAHAdapter(this, summaryList,pKey);
        rvItems.setAdapter(invoiceSummaryAdapter);
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        summaryList.clear();
        invoiceSummaryAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });

            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    invoiceSummaryAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            rl_view_file.setOnClickListener(view -> {
                byte[] attachment = OrderARInvoiceImageAndPdfTableAdapter.getAttachment(Integer.parseInt(pKey));
                if (attachment != null) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("image", attachment);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok), "", "", "");
                }
            });
    //        rlPdf.setOnClickListener(v -> {
    //
    //            cvPdf.setVisibility(View.VISIBLE);
    //        });
    //        cvPdf.setOnClickListener(v -> {
    //            cvPdf.setVisibility(View.GONE);
    //            Intent intent = new Intent(InvoiceDetailsActivity.this, PdfCreatorActivity.class);
    //            intent.putExtra("pkey",String.valueOf(pKey));
    //            intent.putExtra("custid",customer_id);
    //            intent.putExtra("pageFlag","invoice");
    //            startActivity(intent);
    //        });
            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);
                if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    // menuObject.inflate(R.menu.pdf_menu);
                    /////////////////////////////////////////////////////
                    pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                    pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                    ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                    BadStockList = BadStockTableAdapter.getAllItems();
                    ArrayList<StockDataModel> StockList = new ArrayList<>();
                    //StockList = StockTableAdapter.getAllItems();
                    StockList = StockTableAdapter.getAllItemstock();
                    ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                    LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                    //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                    if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                        menuObject.inflate(R.menu.my_options_void_menu);
                    } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                        if(StartEndDayProcessSharedPref.getAppProcessComplete()){
                            menuObject.inflate(R.menu.my_options_void_menu);
                        }
                        else {
                            menuObject.inflate(R.menu.my_options_void_pdf);
                        }
                    }
                    else
                    {
                        menuObject.inflate(R.menu.my_options_void_pdf);
                    }
                    ///////////////////////////////////////////////////////
    //                if(StartEndDayProcessSharedPref.getAppProcessComplete()){
    //                    menuObject.inflate(R.menu.my_options_void_menu);
    //                }
    //                else {
    //                    menuObject.inflate(R.menu.my_options_void_pdf);
    //                }
                }
                else{
                    //menuObject.inflate(R.menu.print_menu);
                    /////////////////////////////////////////////////////
                    pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                    pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                    ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                    BadStockList = BadStockTableAdapter.getAllItems();
                    ArrayList<StockDataModel> StockList = new ArrayList<>();
                    //StockList = StockTableAdapter.getAllItems();
                    StockList = StockTableAdapter.getAllItemstock();
                    ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                    LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                    //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                    if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                        menuObject.inflate(R.menu.my_options_print_menu);
                    }
    //                else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                    else if(StartEndDayProcessSharedPref.getAppProcessComplete()){
                            menuObject.inflate(R.menu.my_options_print_menu);
                    }
    //                    else {
    //                        //for benchmark
    //                        //menuObject.inflate(R.menu.my_options_menu_print_sales);
    //                        menuObject.inflate(R.menu.my_options_menu_print_upload);
    //                    }
    //                }
                    else
                    {
                        //for benchmark
                        menuObject.inflate(R.menu.my_options_menu_print_sales);
    //                    menuObject.inflate(R.menu.my_options_menu_print_upload);

                    }
                    ///////////////////////////////////////////////////////

    //                if(StartEndDayProcessSharedPref.getAppProcessComplete()){
    //                    menuObject.inflate(R.menu.my_options_print_menu);
    //                }
    //                else {
    //                    menuObject.inflate(R.menu.my_options_menu_print_sales);
    //                }
                }

                // Hide the document_upload menu item
                MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
                documentUploadItem.setVisible(false);  // Hide the menu item

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                    Intent intent = new Intent(InvoiceDetailsActivity.this, PdfCreatorActivity.class);
                                    intent.putExtra("pkey", String.valueOf(pKey));
                                    intent.putExtra("custid", customer_id);
                                    intent.putExtra("pageFlag", "invoice");
                                    startActivity(intent);
                                }
                                else{
                                    printerlist.clear();
                                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                                    if (printerlist.size() == 1) {
                                        String dupl_status = InvoiceHeaderTableAdapter.getDuplicateStatus(String.valueOf(pKey));
                                        if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                            progressBar.show();
                                            PrintMIP480 print = new PrintMIP480(InvoiceDetailsActivity.this, String.valueOf(pKey), customer_id, InvoiceDetailsActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                                            print.printData();

                                        }
                                        else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                            progressBar.show();
                                            PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(InvoiceDetailsActivity.this, String.valueOf(pKey), customer_id, InvoiceDetailsActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                                            print.printData();

                                        }
                                        else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                            progressBar.show();
                                            String macAdd = printerlist.get(0).getMacID();
                                            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                            Rp4Printer printer = new Rp4Printer(InvoiceDetailsActivity.this, path, macAdd, "inv", String.valueOf(pKey), customer_id, dupl_status);
                                            printer.print();
                                        }
                                    }
                                    else
                                    {
                                        printpkey=String.valueOf(pKey);
                                        printcustid=customer_id;
    //                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
    //                                            getResources().getString(R.string.ok), "", "Add_printer", null);
                                        Intent intent = new Intent(InvoiceDetailsActivity.this, BluetoothDevicesListActivity.class);
                                        intent.putExtra("Print", "InvoiceReport");
                                        intent.putExtra("printcustid", printcustid);
                                        intent.putExtra("printpkey", printpkey);
                                        startActivity(intent);
                                    }
                                }
                                return true;
                            case R.id.delete:
                                item_list.clear();
                                item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(pKey));
                                if (!getCalculatedBatchNew(item_list,pKey).equals("Y")) {
                                    BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                                    Bundle bundle = new Bundle();
                                    bundle.putString("isPage", "summary");
                                    bundle.putString("itemId", getCalculatedBatchNew(item_list,pKey));
                                    bundle.putString("isIssue", "finalQtyIssue");
                                    undoDialogFragment.setArguments(bundle);
                                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
                                }
                                else {
                                    ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                                    onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                                    if (onGoingTransaction_list.size() > 0) {
                                        showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
                                                getResources().getString(R.string.ok), "", "", "");
                                    } else {
                                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"),Context.RECEIVER_NOT_EXPORTED);
                                        } else {
                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));

//                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));
                                        }
                                        CheckNetworkStatus status = new CheckNetworkStatus(InvoiceDetailsActivity.this);
                                        if (status.isConnected() != null) {
                                            DataSynchronizing dataSynchronizing = new DataSynchronizing(InvoiceDetailsActivity.this, "salesAH", InvoiceDetailsActivity.activity);
                                            dataSynchronizing.callAllOfflineData();


                                        } else {
                                            //Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                                    getResources().getString(R.string.ok), "", "", "");
                                        }
                                        return true;
                                    }
                                }
                        }
                        return true;
                    }
                });
                menuObject.show();
            });

            ivFilter.setOnClickListener(v -> {
                //dl_filter.openDrawer(GravityCompat.END);
                Intent intent = new Intent(this, FilterActivity.class);
                intent.putExtra("fromPage","InvoiceHistory");
                intent.putExtra("customer_id","0");
                intent.putExtra("transaction_id","0");
                startActivity(intent);

            });
            liPreviwImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

//
                    ArrayList<String> base64List = new ArrayList<>();

                    String base64 = InvoiceHeaderTableAdapter.getSingleImage(Integer.parseInt(pKey));
                    String base64_2 = InvoiceHeaderTableAdapter.getSingleImage2(Integer.parseInt(pKey));
                    if(base64 != null) base64List.add(base64);
                    if(base64_2 != null) base64List.add(base64_2);
//
                    if (base64List != null && !base64List.isEmpty()) {
                        ReceiptPreviewFragmentOffline fragment = ReceiptPreviewFragmentOffline.newInstance(new ArrayList<>(base64List));
                        fragment.show(getSupportFragmentManager(), "ReceiptPreview");
                    }
                    else{
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                getResources().getString(R.string.ok), "", "", "");
                    }


                }
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

                    spinnerFilter(categoryList.get(position).getId(), "");
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            ivSign.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    String sign = InvoiceHeaderTableAdapter.getSignatureImage(Integer.parseInt(pKey));
                    if (sign != null) {
                        ShowImageDialogFragment2 showImageDialogFragment = new ShowImageDialogFragment2();
                        Bundle bundle = new Bundle();
                        bundle.putString("image", sign);
                        showImageDialogFragment.setArguments(bundle);
                        showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                getResources().getString(R.string.ok), "", "", "");
                    }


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
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            try {
                String action = intent.getAction();
                if (action.equals("salesAH")) {
                    unregisterReceiver(broadcast_reciever);
                    int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(createdDate,customer_id);
                    String isexists=ARCollectionHeaderTableAdapter.isdataexistwithcustomer(salesNumber);
                    //int count=0;
//                    if (count == 0) {
//                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
//                                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
//                    }else {
                        if(isexists.equals("1")) {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Ar_collected_for_this_invoice_you_cannot_delete),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                        else
                        {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                                    getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
                        }
//                    }

                }

            }
            catch(Exception ex)
            {

            }

        }
    };

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            SalesDetailDataModel model = summaryList.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatID())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatID()) && subCatId.equals(model.getSubCatID())) {
                    list.add(model);
                }
            }
        }
        invoiceSummaryAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if(list.size() == 0){
            tvNoData.setVisibility(View.VISIBLE);
        }else{
            tvNoData.setVisibility(View.GONE);
        }
    }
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

    private void filteredData() {
        try{
            if (FilterTableAdapter.getAllFiltersForPage("InvoiceHistory", getString(R.string.flt_type_cat)).size() > 0 ||
                    FilterTableAdapter.getAllFiltersForPage("InvoiceHistory", getString(R.string.flt_type_subcat)).size() > 0) {
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
    //                list.clear();
                for (int i = 0; i < summaryList.size(); i++) {
                    SalesDetailDataModel model = summaryList.get(i);
                    if (isCategoryExists(model.getCatID()) && isSubCategoryExists(model.getSubCatID())) {
                        list.add(model);
                    }
                }
                invoiceSummaryAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.VISIBLE);
            }
            else {
                invoiceSummaryAdapter.updateList(summaryList);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(summaryList.size() == 0){
                    tvNoData.setVisibility(View.VISIBLE);
                }else{
                    tvNoData.setVisibility(View.GONE);
                }
                ivDot.setVisibility(View.INVISIBLE);

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("InvoiceHistory", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("InvoiceHistory", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }
        public ArrayList<SalesDetailDataModel> filter (String searchKey){
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            SalesDetailDataModel model = summaryList.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey) || model.getItm_code().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                VoidID=(String) supplementaryValues;
                int checkisvoidenable = 1;
                ArrayList<SalesDetailDataModel> invoiceList = new ArrayList<>();
//                invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGR(String.valueOf(pkeynew1)));
                invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetailsForGRNew(String.valueOf(pKey)));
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
                        if (LoginSharedPref.getrot_OverrideOnline().equals("Y")) {
                            sendahvoidApprovalPhp(Integer.parseInt(pos));
                        } else {
                            VoidDialogFragment voidDialog = new VoidDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("customer_id", customer_id);
                            bundle.putString("feature_name", "Void");
                            bundle.putString("index", pos);
                            voidDialog.setArguments(bundle);
                            voidDialog.show(getSupportFragmentManager(), "Void");
                            return;
                        }

                    } else {
                        callVoidPhp(0);
                    }
                }else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_cannot_void_this_invoice_succient_stock),
                            getResources().getString(R.string.ok), "", "NotAllow", "");
                }
            } else {
               // Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    private void sendahvoidApprovalPhp(int indx) {

        try{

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
                        .setValues(new String[]{salesNumber,StartEndDayProcessSharedPref.getUdpId(),"SL",LoginSharedPref.getUsrId(),customer_id,LoginSharedPref.getRotCompanyCode()})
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
                Intent intent = new Intent(InvoiceDetailsActivity.this, BluetoothDevicesListActivity.class);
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
    public void callVoidPhp(int i) {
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
                            salesNumber, "", "",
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidSalesReqTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidSalesReqJson,
                            Constants.JSON_ARRAY_RESULT);

                    boolean shouldFinish = false;
                    android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
                    dbOuter.beginTransaction();

                    try {


                        if (Integer.parseInt(res[0][0]) > 0) {
                        String ordID = "0";
                        String weighing ="";
                        item_list.clear();
                        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(dbOuter,String.valueOf(pKey));
                        for (int i = 0; i < item_list.size(); i++) {
                            weighing =RouteItemsTableAdapter.getWeighingItem(dbOuter,item_list.get(i).getCld_itm_id());
                            ordID = item_list.get(i).getOrd_ID();
                            double qty = 0;
                            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                                qty = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                                qty = -qty;
                                FocTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qty,customer_id);
                            } else {
                                qty = Double.parseDouble(item_list.get(i).getOdd_TotalQty());


                            }

                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                            } else {
                                StockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                            }
                            if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR")  || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                batchList.clear();
                                if (item_list.get(i).getRetType().equals("RE")) {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(dbOuter,String.valueOf(pKey), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
                                } else {
                                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(dbOuter,String.valueOf(pKey), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
                                }
                                String batchQtyGR;
                                String batchQtyBR;
                                double batcQty = 0;
                                for (int j = 0; j < batchList.size(); j++) {
                                    if (batchList.get(j).getSpec().equals("Y")) {
                                        batchQtyGR = StockBatchTableAdapter.getBatchQtyId(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        batcQty = Double.parseDouble(batchList.get(j).getBatchQty());
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
                                                BadStockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                double batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQty;
                                                BadStockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//                                                BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        } else {
                                            if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
                                                StockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                            } else {
                                                double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQty;
                                                StockBatchTableAdapter.updateStockBatchQtyNew(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//                                                StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                                            }
                                        }
//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(pKey));
                                    } else {
                                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                                            BadStockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        } else {
                                            StockBatchTableAdapter.deleteBatch(dbOuter,item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                                        }
//                                        ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(pKey));
                                    }
                                    ReturnBatchDataTableAdapter.updateUploadFlag(dbOuter,"Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(pKey));

                                }
                            }
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                double Hqty = Double.parseDouble(ReturnItemsTableAdapter.getHUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                double Lqty =Double.parseDouble(ReturnItemsTableAdapter.getLUomQty(dbOuter,item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                double VoidHqty = Double.parseDouble(item_list.get(i).getCaseQty());
                                double VoidLqty = Double.parseDouble(item_list.get(i).getPieceQty());
                                double NewHQty = Hqty + VoidHqty;
                                double NewLQty = Lqty + VoidLqty;
                                ReturnItemsTableAdapter.updateQtyAdd(dbOuter,String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                        item_list.get(i).getRet_Invoice_No());
                            }
                        }

                        salesBatchList.clear();
                        salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(dbOuter,String.valueOf(pKey));
                        for (int j = 0; j < salesBatchList.size(); j++) {
                            //if (item_list.get(i).getTransactionType().equals(salesBatchList.get(j).getTransType())) {
                            String weighingitem = salesBatchList.get(j).getWeighingItem();

                            if (weighingitem == null || weighingitem.trim().isEmpty() || weighingitem.equals("")) {
                                weighingitem = RouteItemsTableAdapter.getWeighingItem(dbOuter,salesBatchList.get(j).getItemId());
                            }
                                if (salesBatchList.get(j).getSpec().equals("Y")) {
                                    StockBatchTableAdapter.update_Total_qty(dbOuter,salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), weighingitem);
                                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(pKey), salesBatchList.get(j).getDspSerialId());
                                } else {
                                    StockBatchTableAdapter.insertSerialData(dbOuter,salesBatchList.get(j));
                                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(pKey), salesBatchList.get(j).getDspSerialId());
                                }
                            //}
                        }
                        ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(dbOuter,salesNumber);
                        InvoiceHeaderTableAdapter.updatevoidflagAH(dbOuter,Integer.parseInt(pKey), key1, pass1);
                        RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(dbOuter,ordID, "N");
                        voidFlag = "1";
                        if (paymentType.equals("CR")) {
                            Double Orderamount = 0.0;
                            Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(dbOuter,customer_id, orderId));
                            if (Orderamount > 0) {
                                CusOrderAmtTableAdapter.updateOrderAmount(dbOuter,customer_id, Orderamount);
                            }
                        }

                            //insertVanStockPhp(Integer.parseInt(pos));
                            dbOuter.setTransactionSuccessful();
                            shouldFinish = true;
                        }
                        else {
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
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
                        insertVanStockPhp(Integer.parseInt(pos));
                    }
                    else
                    {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.try_again), "OK", "", "","");
                    }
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
                            bundle1.putString("cusId",customer_id);
                            bundle1.putString("TrnNumber",salesNumber);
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
            case InsVanStockTag: {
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
                            voidFlag = "1";
                            Intent intent = new Intent("voidInvoiceBM");
                            intent.putExtra("pos", pos);
                            LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
                            finish();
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
        switch (String.valueOf(tag)) {
            case voidSalesReqTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "voidsales", "");
            }
            break;
            case InsAHVoidTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            break;
            case InsVanStockTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "insStock", "");
            }
            break;
        }
    }
    public void insertVanStockPhp(int pos) {
        try{
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsVanStockPHP)
                    .setTag(InsVanStockTag)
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
    private String getVanStockItemsJson() {
            JSONObject obj;
            JSONArray jsonArray = new JSONArray();
            ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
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
                            salesNumber, key1, pass1,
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
    public void callback(String salno, String index) {
        int sup=Integer.parseInt(index);
        String ordID = "0";
        item_list.clear();
        String weighing ="";
        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(pKey));
        for (int i = 0; i < item_list.size(); i++) {
            weighing = RouteItemsTableAdapter.getWeighingItem(item_list.get(i).getCld_itm_id());
            ordID = item_list.get(i).getOrd_ID();
            double qty = 0;
            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                qty = Double.parseDouble(item_list.get(i).getOdd_TotalQty());
                qty = -qty;
                FocTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty,customer_id);
            } else {
                qty = Double.parseDouble(item_list.get(i).getOdd_TotalQty());


            }

            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
            } else {
                StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
            }

            if (item_list.get(i).getTransactionType().equals("GR") || item_list.get(i).getTransactionType().equals("BBFGR")  || item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                batchList.clear();
                if (item_list.get(i).getRetType().equals("RE")) {
                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(pKey), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType(), item_list.get(i).getRet_Invoice_No());
                } else {
                    batchList = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(pKey), item_list.get(i).getCld_itm_id(), item_list.get(i).getTransactionType());
                }
                String batchQtyGR;
                String batchQtyBR;
                double batcQty = 0;
                for (int j = 0; j < batchList.size(); j++) {
                    if (batchList.get(j).getSpec().equals("Y")) {
                        batchQtyGR = StockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        batchQtyBR = BadStockBatchTableAdapter.getBatchQtyId(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        batcQty = Double.parseDouble(batchList.get(j).getBatchQty());
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                            if (batchList.get(j).getBatchQty().equals(batchQtyBR)) {
                                BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                            } else {
                                double batchUpdateQty = Double.parseDouble(batchQtyBR) - batcQty;
                                BadStockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//                                                BadStockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                            }
                        } else {
                            if (batchList.get(j).getBatchQty().equals(batchQtyGR)) {
                                StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                            } else {
                                double batchUpdateQty = Double.parseDouble(batchQtyGR) - batcQty;
                                StockBatchTableAdapter.updateStockBatchQtyNew(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(batchUpdateQty));
//                                                StockBatchTableAdapter.updateStockBatchQty(Integer.parseInt(batchList.get(j).getItemId()), batcQty, batchList.get(j).getBatch_Code());
                            }
                        }
//                                    ReturnBatchDataTableAdapter.deleteBatch(batchList.get(j).getItemId(), batchList.get(j).getBatch_Code(), String.valueOf(pKey));
                    } else {
                        if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {

                            BadStockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        } else {
                            StockBatchTableAdapter.deleteBatch(item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code());
                        }
                    }

                    ReturnBatchDataTableAdapter.updateUploadFlag("Y", item_list.get(i).getCld_itm_id(), batchList.get(j).getBatch_Code(), String.valueOf(pKey));

                }
            }
            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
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
        salesBatchList.clear();
        salesBatchList = InvoiceBatchTableAdapter.getAllBatchUploadData(String.valueOf(pKey));
        for (int j = 0; j < salesBatchList.size(); j++) {
           // if (item_list.get(i).getTransactionType().equals(salesBatchList.get(j).getTransType())){

                String spec = salesBatchList.get(j).getSpec();

// If spec is null, get it from RouteItemTable
                if (spec == null) {
                    spec = RouteItemsTableAdapter.getSpec(
                            salesBatchList.get(j).getItemId()
                    );
                }
            String weighingitem = salesBatchList.get(j).getWeighingItem();

            if (weighingitem == null || weighingitem.trim().isEmpty() || weighingitem.equals("")) {
                weighingitem = RouteItemsTableAdapter.getWeighingItem(salesBatchList.get(j).getItemId());
            }

                if ("Y".equals(spec)) {
                    StockBatchTableAdapter.update_Total_qty(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), salesBatchList.get(j).getLiQty(), salesBatchList.get(j).getDspSerialId(), weighingitem);
                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(pKey), salesBatchList.get(j).getDspSerialId());
                } else {
                    StockBatchTableAdapter.insertSerialData(salesBatchList.get(j));
                    //InvoiceBatchTableAdapter.deleteBatch(salesBatchList.get(j).getItemId(), salesBatchList.get(j).getBatch_Code(), String.valueOf(pKey), salesBatchList.get(j).getDspSerialId());

                }
//            }
        }
        ARCollectionTableMasterAdapter.DeleteArCollectionDataByTransaction(salesNumber);
        InvoiceHeaderTableAdapter.updatevoidflagAH(Integer.parseInt(pKey), key1, pass1);
        RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(ordID, "N");
        voidFlag = "1";
        if (paymentType.equals("CR")) {
            Double Orderamount = 0.0;
            Orderamount = Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(customer_id, orderId));
            if (Orderamount > 0) {
                CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Orderamount);
            }
        }

        insertVanStockPhp(Integer.parseInt(pos));

    }

    private Bitmap decodeBase64ToBitmap(String base64ImageData) {
        byte[] decodedBytes = Base64.decode(base64ImageData, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
    private String getCalculatedBatchNew(ArrayList<SalesDetailDataModel> sales_details,String pos) {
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
                            model = ReturnBatchDataTableAdapter.getAllBatchDataVoid(String.valueOf(pKey), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType(), sales_details.get(i).getRet_Invoice_No());
                        } else {
                            model = ReturnBatchDataTableAdapter.getAllBatchDataVoidOP(String.valueOf(pKey), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType());
                        }
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getBatchQty()))));

                        }
                    }
                    else {
                        //model = InvoiceBatchTableAdapter.getAllBatchUploadDataWithHeadr(String.valueOf(pKey));
                        model = InvoiceBatchTableAdapter.getAllBatchUploadDataWithHeadrSummary(String.valueOf(pKey), sales_details.get(i).getCld_itm_id(), sales_details.get(i).getTransactionType());
                        for (int j = 0; j < model.size(); j++) {
                            batchTotal = batchTotal + Double.parseDouble(String.format(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(model.get(j).getLiQty()))));

                        }
                    }

                    if ((Double.parseDouble(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f",salesTotal))) == Double.parseDouble(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", batchTotal))) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = sales_details.get(i).getCld_itm_id();
                        } else {
                            itemId = itemId + "," + sales_details.get(i).getCld_itm_id();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Invoice Void AH Detail Item Level Qty And Batch Qty Mismatch");
                            logFile.generateKeyValueLog("Item Code",RouteItemsTableAdapter.getSingleItemCode(sales_details.get(i).getCld_itm_id()));
                            logFile.generateKeyValueLog("Item Total", String.valueOf(salesTotal));
                            logFile.generateKeyValueLog("Batch Total", String.valueOf(batchTotal));

                        }
                    }

                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert),String.valueOf(e), "OK", "", "","");
        }
        if(itemId.equals("")){
            return "Y";
        }
        else {
            return itemId;
        }

    }

}