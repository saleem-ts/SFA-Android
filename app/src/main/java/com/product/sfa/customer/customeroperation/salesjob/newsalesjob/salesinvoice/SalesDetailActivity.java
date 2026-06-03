package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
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
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.PrintMIP480;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.InvoiceDetailsActivity;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.InvoiceDetailsAdapter;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ReceiptPreviewFragmentOffline;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ShowImageDialogFragment2;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ShowImageDialogInvoiceFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class SalesDetailActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    private ArrayList<SalesDetailDataModel> summaryList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    private static InvoiceDetailsActivity activity;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal,tvTotalInvAmt;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubTotal;
    TextView tvStatus,tvSalesNo,tvDate,tvTime,tvVoid,tvCusCode,tvCusName,tvFocValue,tvFocDiscount,tvFocVat,tvFocSubTotal,tvPaymentType,tvPaymentSubType,tvPaymentDivider,tvTotalAmoutPaid,tvBalanceAmount;
    RelativeLayout rlTitle,rlPdf,rlBack,rlSignature,rlRemark,rlAttachment;
    CardView cvPdf;
    EditText etSearch;
    String  pKeyGR = "0", pKeyBR = "0";
    TextView tvActivityTitle,tvNoData,tvComments;
    LinearLayout liPreviwImage,llTransCurrDivider;
    View albView;
    private SalesDetailDetailsAdapter invoiceSummaryAdapter;
    public ProgressBar progressBar;
    String cusCode,cusName,transactionDate,transactionTime,orderId,pos,key1 = "", pass1 = "",salesNumber,VoidID="",vat,subtotal,createdDate="",pKey,voidFlag,customer_id,totalInvAmt,totalSalesAmt,totalGdRtnAmt,totalBdRtnAmt,totalSalesVat,totalGdRtnVat,totalBdRtnVat,totalFreeSampleAmt,page,paymentType,amountPaid;
    Handler handler = new Handler();
    LanguageManager languageManager;
    RelativeLayout rl_view_file,rl_attachImage;
    ImageView ivSign,ivImageReceipt1,ivImageReceipt2;;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;

    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String transaction_currency,transaction_currencyamt;
    TextView tvTransCurr,tvTransCurrAmt,tvTransCurrPaidamount,tvTransCurrhead,tvTranstotalamthead,tvTranspaidamthead;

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
        try {
            InvoiceDetailTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            OrderARInvoiceImageAndPdfTableAdapter.init(this);


            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_sales_detail);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            setCategorySpinner();

            listener();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
    protected void onResume() {
        super.onResume();
        getcustomerdata("","","");
    }
    @Override
    public void onBackPressed() {
        finish();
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
            transaction_currency = getIntent().getStringExtra("transaction_currency");
            transaction_currencyamt = getIntent().getStringExtra("transaction_currencyamt");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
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
    }

    private void setCategorySpinner() {
        try {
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

            categoryAdapter = new SpinnerAdapter(SalesDetailActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void setsubCatSpinner() {
        try {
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

            subCatAdapter = new SpinnerAdapter(SalesDetailActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getcustomerdata(String catId, String subCatId,String prdName) {
        try {
            summaryList.clear();
            String query = "";

            if (subCatId.equals("")) {
                subCatId = "0";
            }
            if (catId.equals("")) {
                catId = "0";
            }

            if (!prdName.equals("")) {
                if (query.equals("")) {
                    query = query + " (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                } else {
                    query = query + " and (prd_name LIKE '%" + prdName + "%' OR prd_code LIKE '%" + prdName + "%')";
                }
            }
            if (!catId.equals("0")) {
                if (query.equals("")) {
                    query = query + " b.prd_cat_id = " + catId;
                } else {
                    query = query + " and b.prd_cat_id = " + catId;
                }
            }
            if (Integer.parseInt(subCatId) > 0) {
                if (query.equals("")) {
                    query = query + " b.prd_sct_id = " + subCatId;
                } else {
                    query = query + " and b.prd_sct_id = " + subCatId;
                }
            }
            ArrayList<SalesDetailDataModel> invoiceList = new ArrayList<>();
            invoiceList.addAll(InvoiceDetailTableAdapter.getSalesDetailsConfirm(pKey, query));
            Double Disc = 0.0;
            for (int i = 0; i < invoiceList.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
//            if(languageManager.getLang().equals("en")){
//                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(invoiceList.get(i).getCld_itm_id()));}
//            else {
//                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(invoiceList.get(i).getCld_itm_id()));}
//            model.setItm_code(RouteItemsTableAdapter.getSingleItemCode(invoiceList.get(i).getCld_itm_id()));
                model.setItmId(invoiceList.get(i).getCld_itm_id());
                if (languageManager.getLang().equals("en")) {

                    model.setItm_name(invoiceList.get(i).getItm_name());

                } else {
                    model.setItm_name(invoiceList.get(i).getItm_name_arabic());

                }
                model.setItm_code(invoiceList.get(i).getItm_code());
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
                model.setSpec(invoiceList.get(i).getSpec());
                model.setRet_Invoice_No(invoiceList.get(i).getRet_Invoice_No());
                model.setTransaction_currency(invoiceList.get(i).getTransaction_currency());
                model.setTransaction_currencyamt(invoiceList.get(i).getTransaction_currencyamt());
                Disc = Disc + Double.parseDouble(invoiceList.get(i).getDiscount());
                summaryList.add(model);
            }
            invoiceSummaryAdapter.notifyDataSetChanged();
            tvSalesValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalSalesAmt)));
            tvSalesVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalSalesVat)));
            Double subSalesTotal = Double.parseDouble(totalSalesAmt) + Double.parseDouble(totalSalesVat) - Disc;
            tvBrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalBdRtnAmt)));
            tvBrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalBdRtnVat)));
            tvSalesSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subSalesTotal));
            tvSalesDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
            Double subBrTotal = Double.parseDouble(totalBdRtnAmt) + Double.parseDouble(totalBdRtnVat);
            tvBrSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subBrTotal));

            tvGrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalGdRtnAmt)));
            tvGrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalGdRtnVat)));
            Double subGrTotal = Double.parseDouble(totalGdRtnAmt) + Double.parseDouble(totalGdRtnVat);
            tvGrSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subGrTotal));
            Double total = Double.parseDouble(totalInvAmt);
            tvTotalInvAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));

            tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

            if (!LoginSharedPref.getBaseCurrency().equals(transaction_currency) && transaction_currency.length() > 0 && !transaction_currency.equals("null")) {
                transaction_currencyamt = transaction_currencyamt.replace(",", "");
                total = Double.parseDouble(transaction_currencyamt);
                llTransCurrDivider.setVisibility(View.VISIBLE);
                tvTransCurrhead.setVisibility(View.VISIBLE);
                tvTranstotalamthead.setVisibility(View.VISIBLE);
                tvTranspaidamthead.setVisibility(View.VISIBLE);
                tvTransCurr.setVisibility(View.VISIBLE);
                tvTransCurrAmt.setVisibility(View.VISIBLE);
                tvTransCurrPaidamount.setVisibility(View.VISIBLE);
                tvTransCurr.setText(transaction_currency);
                tvTransCurrAmt.setText(transaction_currency + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
                tvTransCurrPaidamount.setText(transaction_currency + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            }
//        tvFocSubTotal.setText(totalFreeSampleAmt);
            Double TotFreeSampleAmt = Double.parseDouble(totalFreeSampleAmt);
            tvFocValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));
            tvFocVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.0));

            tvFocSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotFreeSampleAmt));

            Double totalAmountPaid = Double.parseDouble(amountPaid);
            tvTotalAmoutPaid.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmountPaid));
            Double balAmount = Double.parseDouble(totalInvAmt) - Double.parseDouble(amountPaid);
            tvBalanceAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balAmount));
            if (paymentType.equals("HC")) {
                tvPaymentType.setText(getResources().getString(R.string.cash));
                tvPaymentSubType.setText(getResources().getString(R.string.Hard_Cash));
                tvPaymentDivider.setVisibility(View.VISIBLE);
                liPreviwImage.setVisibility(View.INVISIBLE);
            } else if (paymentType.equals("POS")) {
                tvPaymentType.setText(getResources().getString(R.string.cash));
                tvPaymentSubType.setText(getResources().getString(R.string.POS));
                tvPaymentDivider.setVisibility(View.VISIBLE);
                liPreviwImage.setVisibility(View.VISIBLE);
            } else if (paymentType.equals("OP")) {
                tvPaymentType.setText(getResources().getString(R.string.cash));
                tvPaymentSubType.setText(getResources().getString(R.string.online_payment));
                tvPaymentDivider.setVisibility(View.VISIBLE);
                liPreviwImage.setVisibility(View.VISIBLE);
            } else {
                tvPaymentType.setText(getResources().getString(R.string.Credit));
                tvPaymentSubType.setVisibility(View.INVISIBLE);
                tvPaymentDivider.setVisibility(View.INVISIBLE);
                liPreviwImage.setVisibility(View.INVISIBLE);
            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            if (summaryList.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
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
            tvTransCurr = findViewById(R.id.tv_trans_curr_value);
            tvTransCurrAmt = findViewById(R.id.tv_total_amount_value_tras_curr);
            tvTransCurrPaidamount = findViewById(R.id.tv_paid_amt_val_trans_curr);
            tvTransCurrhead = findViewById(R.id.tv_trans_curr_heading);
            tvTranstotalamthead = findViewById(R.id.tv_total_amount_tras_curr);
            tvTranspaidamthead = findViewById(R.id.tv_paid_amt_trans_curr);
            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.layout_invoice_details));
            languageManager = new LanguageManager(this);
            rl_view_file = findViewById(R.id.rl_view_file);
            ivSign = findViewById(R.id.iv_imageSignature);
            ivImageReceipt1 = findViewById(R.id.iv_receipt_img1);
            ivImageReceipt2 = findViewById(R.id.iv_receipt_img2);
            rl_attachImage = findViewById(R.id.rl_attach_img);
            tvComments = findViewById(R.id.tv_remark_text);
            rlSignature = findViewById(R.id.signature);
            rlRemark = findViewById(R.id.rl_remark);
            rlAttachment = findViewById(R.id.attachment);
            llTransCurrDivider = findViewById(R.id.lin_divider4);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
//        try
        {

            tvActivityTitle.setText(getResources().getString(R.string.invoices));
            tvSalesNo.setText(salesNumber);
            tvDate.setText(transactionDate);
            tvTime.setText(transactionTime);
            tvCusCode.setText(CustomerTableAdapter.getCustomerCode(customer_id));
            if (languageManager.getLang().equals("en")) {
                tvCusName.setText(CustomerTableAdapter.getCustomerName(customer_id));
            } else {
                tvCusName.setText(CustomerTableAdapter.getSingleCustomerNameArabic(customer_id));

            }
            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("0")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
            }

            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("0")) {
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));
            } else {
                tvStatus.setText(getResources().getString(R.string.Void));
                tvStatus.setTextColor(Color.parseColor("#F7350A"));
            }


            //   ivMenu.setVisibility(View.VISIBLE);
            //Signature image
            String signImage = InvoiceHeaderTableAdapter.getSignatureImage(Integer.parseInt(pKey));
            try {
                Bitmap decodedBitmap = decodeBase64ToBitmap(signImage);

                if (decodedBitmap != null) {
                    rlSignature.setVisibility(View.GONE);
                    ivSign.setImageBitmap(decodedBitmap);
                } else {
//                    Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
                    ivSign.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
                    rlSignature.setVisibility(View.GONE);

                }
            } catch (Exception e) {
                Log.e("BitmapDecode", "Decoding failed: " + e.getMessage());
            }

            byte[] attachment = OrderARInvoiceImageAndPdfTableAdapter.getAttachmentInvoice(salesNumber);
            if (attachment != null) {
                rlAttachment.setVisibility(View.GONE);
            } else {
                rlAttachment.setVisibility(View.GONE);
            }

            //Comment
            String comment = InvoiceHeaderTableAdapter.getComment(Integer.parseInt(pKey));
            if (comment.equals("")) {
                rlRemark.setVisibility(View.GONE);
            } else {
                rlRemark.setVisibility(View.GONE);
                tvComments.setText(comment);
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }

    }

    private Bitmap decodeBase64ToBitmap(String base64ImageData) {
        byte[] decodedBytes = Base64.decode(base64ImageData, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }




    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_invoice_details);
            setCustomerLayoutManager();
            invoiceSummaryAdapter = new SalesDetailDetailsAdapter(this, summaryList, pKey);
            rvItems.setAdapter(invoiceSummaryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        try {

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
//                invoiceSummaryAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());
                    }

                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
            rl_view_file.setOnClickListener(view -> {
                byte[] attachment = OrderARInvoiceImageAndPdfTableAdapter.getAttachmentInvoice(salesNumber);
                if (attachment != null) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("image", attachment);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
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
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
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

                        if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            menuObject.inflate(R.menu.my_options_void_menu);
                        } else {
                            menuObject.inflate(R.menu.my_options_void_pdf);
                        }
                    } else {
                        menuObject.inflate(R.menu.my_options_void_pdf);
                    }
                    ///////////////////////////////////////////////////////
//                if(StartEndDayProcessSharedPref.getAppProcessComplete()){
//                    menuObject.inflate(R.menu.my_options_void_menu);
//                }
//                else {
//                    menuObject.inflate(R.menu.my_options_void_pdf);
//                }
                } else {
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
                    } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                        if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                            menuObject.inflate(R.menu.my_options_print_menu);
                        } else {
                            //for benchmark
                            //menuObject.inflate(R.menu.my_options_menu_print_sales);
                            menuObject.inflate(R.menu.my_options_menu_print_upload);
                        }
                    } else {
                        //for benchmark
                        //menuObject.inflate(R.menu.my_options_menu_print_sales);
                        menuObject.inflate(R.menu.my_options_menu_print_upload);

                    }
                    ///////////////////////////////////////////////////////

//                if(StartEndDayProcessSharedPref.getAppProcessComplete()){
//                    menuObject.inflate(R.menu.my_options_print_menu);
//                }
//                else {
//                    menuObject.inflate(R.menu.my_options_menu_print_sales);
//                }
                }

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                    Intent intent = new Intent(SalesDetailActivity.this, PdfCreatorActivity.class);
                                    intent.putExtra("pkey", String.valueOf(pKey));
                                    intent.putExtra("custid", customer_id);
                                    intent.putExtra("pageFlag", "invoice");
                                    startActivity(intent);
                                } else {
                                    printerlist.clear();
                                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                                    if (printerlist.size() == 1) {
                                        String dupl_status = InvoiceHeaderTableAdapter.getDuplicateStatus(String.valueOf(pKey));
                                        if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                            progressBar.show();
                                            PrintMIP480 print = new PrintMIP480(SalesDetailActivity.this, String.valueOf(pKey), customer_id, SalesDetailActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport", printerlist.get(0).getPrinterModel());
                                            print.printData();

                                        } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                            progressBar.show();
                                            String macAdd = printerlist.get(0).getMacID();
                                            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                            Rp4Printer printer = new Rp4Printer(SalesDetailActivity.this, path, macAdd, "inv", String.valueOf(pKey), customer_id, dupl_status);
                                            printer.print();
                                        }
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                                getResources().getString(R.string.ok), "", "", null);
                                    }
                                }
                                return true;
                            case R.id.delete:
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

                                    }
                                    CheckNetworkStatus status = new CheckNetworkStatus(SalesDetailActivity.this);
                                    if (status.isConnected() != null) {
                                        DataSynchronizing dataSynchronizing = new DataSynchronizing(SalesDetailActivity.this, "salesAH", SalesDetailActivity.activity);
                                        dataSynchronizing.callAllOfflineData();


                                    } else {
                                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                    }
                                    return true;
                                }
                        }
                        return true;
                    }
                });
                menuObject.show();
            });

            liPreviwImage.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

//                    String base64 = InvoiceHeaderTableAdapter.getSingleImage(Integer.parseInt(pKey));
//                    if (base64 != null) {
//                        ShowImageDialogInvoiceFragment showImageDialogInvoiceFragment = new ShowImageDialogInvoiceFragment();
//                        Bundle bundle = new Bundle();
//                        bundle.putString("image", base64);
//                        showImageDialogInvoiceFragment.setArguments(bundle);
//                        showImageDialogInvoiceFragment.show(getSupportFragmentManager(), "showImage");
//                    } else {
//                        showAlertDialog("", getResources().getString(R.string.Image_not_found),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }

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
                        showAlertDialog("", getResources().getString(R.string.Image_not_found),
                                getResources().getString(R.string.ok), "", "", "");
                    }

                }
            });
            categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    setsubCatSpinner();

//                spinnerFilter(categoryList.get(position).getId(), "");
                    getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), "", etSearch.getText().toString());

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
                    getcustomerdata(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId(), etSearch.getText().toString());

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
                        showAlertDialog("", getResources().getString(R.string.Image_not_found),
                                getResources().getString(R.string.ok), "", "", "");
                    }


                }
            });
        }
        catch (Exception ex) {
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

                    if (count == 0) {
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
                    }else {
                        showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
                                getResources().getString(R.string.ok), "", "", "");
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
    };
    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            for (int i = 0; i < summaryList.size(); i++) {
                SalesDetailDataModel model = summaryList.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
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
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
                .isCancelable(false)
                .show();
    }

    private void filteredData() {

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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}