package com.product.sfa.customer.customeroperation.salesjob.newsalesjob;

import androidx.cardview.widget.CardView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.BadReturnHomeActivity;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.freegoodinvoice.FreeGoodActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.ReturnFreeDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class NewSalesJobActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    CardView cvSales, cvGoodReturn, cvBadReturn, cvFreeGood, cvInvoiceSummary;
    RelativeLayout rlTitle,rlBack;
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
    LanguageManager languageManager;
    Double DiscNew=0.0;
    Double DiscNewGR=0.0;
    Double DiscNewBR=0.0;
    String pKey = "0";
    String pkey ;
    public ProgressBar progressBar;
    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_listForBBF = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<ReturnFreeDetailsDataModel> ReturnFreeItem_list = new ArrayList<>();
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesTransactionHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            PendingReturnDetailTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
            PendingReturnTableAdapter.init(this);
            PendingReturnDetailTableAdapter.deletetrxnhdr();
            PriceChangeApprovalStatusTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_new_sales_job);
            getIntentValues();
            cast();
            initValuesToViews();
            //deleteSalesTable();
            listeners();
            getitemdetails();
            getFooterData();
            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            if (cusData.getCustCategoryType().equals("NC")) {

                if (cusData.getIsInvoicing_GR().equals("Y")) {
                    cvGoodReturn.setEnabled(true);
                    cvGoodReturn.setAlpha(1.0f);
                } else {
                    cvGoodReturn.setEnabled(false);
                    cvGoodReturn.setAlpha(0.5f);
                }
                if (cusData.getIsInvoicing_BR().equals("Y")) {
                    cvBadReturn.setEnabled(true);
                    cvBadReturn.setAlpha(1.0f);
                } else {
                    cvBadReturn.setEnabled(false);
                    cvBadReturn.setAlpha(0.5f);
                }
                if (cusData.getIsInvoicing_FG().equals("Y")) {
                    cvFreeGood.setEnabled(true);
                    cvFreeGood.setAlpha(1.0f);
                } else {
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                }
                if (cusData.getIsInvoicing_Sales().equals("Y")) {
                    cvSales.setEnabled(true);
                    cvSales.setAlpha(1.0f);
                } else {
                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                }
            } else {
                if (!isPage.equals("orderDelivery")) {
                    if (cusData.getIsInvoicing_GR().equals("Y")) {
                        cvGoodReturn.setEnabled(true);
                        cvGoodReturn.setAlpha(1.0f);
                    } else {
                        cvGoodReturn.setEnabled(false);
                        cvGoodReturn.setAlpha(0.5f);
                    }
                    if (cusData.getIsInvoicing_BR().equals("Y")) {
                        cvBadReturn.setEnabled(true);
                        cvBadReturn.setAlpha(1.0f);
                    } else {
                        cvBadReturn.setEnabled(false);
                        cvBadReturn.setAlpha(0.5f);
                    }
                    if (cusData.getIsInvoicing_FG().equals("Y")) {
                        cvFreeGood.setEnabled(true);
                        cvFreeGood.setAlpha(1.0f);
                    } else {
                        cvFreeGood.setEnabled(false);
                        cvFreeGood.setAlpha(0.5f);
                    }

                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                } else {
                    cvGoodReturn.setEnabled(false);
                    cvGoodReturn.setAlpha(0.5f);
                    cvBadReturn.setEnabled(false);
                    cvBadReturn.setAlpha(0.5f);
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                    cvSales.setEnabled(true);
                    cvSales.setAlpha(1.0f);
                }
            }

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


    private void getitemdetails() {
        try {
            summaryList.clear();
            DiscNew = 0.0;
            DiscNewGR = 0.0;
            DiscNewBR = 0.0;
            long headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(transactionId);
            item_list = SalesTransactionDetailTableAdapter.getAllSalesDetails(String.valueOf(headerkey));
            for (int i = 0; i < item_list.size(); i++) {
                InvoiceSummaryArrayList model = new InvoiceSummaryArrayList();
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(item_list.get(i).getCld_itm_id()));
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getCld_itm_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(item_list.get(i).getCld_itm_id()));
                }
                model.setUpc(item_list.get(i).getUpc());
                model.setInvoiceType(item_list.get(i).getTransactionType());
                model.setLineTotal(item_list.get(i).getLineTotal());
                Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                Double vat = tot * vatper / 100;
                model.setVat(String.format(Locale.US, "%.2f", vat));
                if (item_list.get(i).getTransactionType().equals("SL")) {
                    DiscNew = DiscNew + Double.parseDouble(item_list.get(i).getDiscount());
                }
                if (item_list.get(i).getTransactionType().equals("GR")) {
                    DiscNewGR = DiscNewGR + Double.parseDouble(item_list.get(i).getDiscount());
                }
                if (item_list.get(i).getTransactionType().equals("BR")) {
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
                summaryList.add(model);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getFooterData() {
        try {
            item_header_list = SalesTransactionHeaderTableAdapter.getAllSalesHeaderData(transactionId);
            for (int i = 0; i < item_header_list.size(); i++) {

                // tvSalesValue.setText(item_header_list.get(i).getTotalSalesAmt().toString());
                tvSalesValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalSalesAmt()));
                //tvSalesVat.setText(item_header_list.get(i).getTotalSalesVatAmt().toString());


                Double disc = 0.0;
                Double discGR = 0.0;
                Double discBR = 0.0;
                disc = DiscNew;
                discGR = DiscNewGR;
                discBR = DiscNewBR;
                //disc=item_header_list.get(i).getTotalSalesAmt()-
                //        item_header_list.get(i).getSubTotal();
                tvSalesDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));
                tvSalesVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalSalesVatAmt()));
                Double subSalesTotal = item_header_list.get(i).getTotalSalesAmt() + item_header_list.get(i).getTotalSalesVatAmt() -
                        disc;
                //tvSalesSubTotal.setText(subSalesTotal.toString());
                tvSalesSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subSalesTotal));

                //tvGrValue.setText(item_header_list.get(i).getTotalGoodReturnAmt().toString());
                tvGrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalGoodReturnAmt() + discGR));
                tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discGR));
                //tvGrVat.setText(item_header_list.get(i).getTotalGoodReturnVatAmt().toString());
                tvGrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalGoodReturnVatAmt()));
                Double subGrTotal = item_header_list.get(i).getTotalGoodReturnAmt() + item_header_list.get(i).getTotalGoodReturnVatAmt();
                //tvGrSubTotal.setText(subGrTotal.toString());
                tvGrSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subGrTotal));

                //tvBrValue.setText(item_header_list.get(i).getTotalBadReturnAmt().toString());
                tvBrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalBadReturnAmt() + +discBR));
                tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", discBR));

                //tvBrVat.setText(item_header_list.get(i).getTotalBadReturnVatAmt().toString());
                tvBrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", item_header_list.get(i).getTotalBadReturnVatAmt()));
                Double subBrTotal = item_header_list.get(i).getTotalBadReturnAmt() + item_header_list.get(i).getTotalBadReturnVatAmt();

                //tvBrSubToatl.setText(subBrTotal.toString());
                tvBrSubToatl.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subBrTotal));
                Double TotalInvoice = subSalesTotal + subGrTotal + subBrTotal;
                //tvTotalInvoiceAmt.setText("AED "+TotalInvoice.toString());
                tvTotalInvoiceAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotalInvoice));
                SalesTransactionHeaderTableAdapter.updateInvoiceAmount(transactionId, TotalInvoice);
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
    public void onBackPressed() {
      //  if(languageManager.getLang().equals("en")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
//        }else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.no),getResources().getString(R.string.yes), "backA", "");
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
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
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
            cusData = CustomerTableAdapter.getSingleCustomerType(cusId);
            if (cusData.getCustCategoryType().equals("NC")) {

                if (cusData.getIsInvoicing_GR().equals("Y")) {
                    cvGoodReturn.setEnabled(true);
                    cvGoodReturn.setAlpha(1.0f);
                } else {
                    cvGoodReturn.setEnabled(false);
                    cvGoodReturn.setAlpha(0.5f);
                }
                if (cusData.getIsInvoicing_BR().equals("Y")) {
                    cvBadReturn.setEnabled(true);
                    cvBadReturn.setAlpha(1.0f);
                } else {
                    cvBadReturn.setEnabled(false);
                    cvBadReturn.setAlpha(0.5f);
                }
                if (cusData.getIsInvoicing_FG().equals("Y")) {
                    cvFreeGood.setEnabled(true);
                    cvFreeGood.setAlpha(1.0f);
                } else {
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                }
                if (cusData.getIsInvoicing_Sales().equals("Y")) {
                    cvSales.setEnabled(true);
                    cvSales.setAlpha(1.0f);
                } else {
                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                }
            } else {
                if (!isPage.equals("orderDelivery")) {
                    if (cusData.getIsInvoicing_GR().equals("Y")) {
                        cvGoodReturn.setEnabled(true);
                        cvGoodReturn.setAlpha(1.0f);
                    } else {
                        cvGoodReturn.setEnabled(false);
                        cvGoodReturn.setAlpha(0.5f);
                    }
                    if (cusData.getIsInvoicing_BR().equals("Y")) {
                        cvBadReturn.setEnabled(true);
                        cvBadReturn.setAlpha(1.0f);
                    } else {
                        cvBadReturn.setEnabled(false);
                        cvBadReturn.setAlpha(0.5f);
                    }
                    if (cusData.getIsInvoicing_FG().equals("Y")) {
                        cvFreeGood.setEnabled(true);
                        cvFreeGood.setAlpha(1.0f);
                    } else {
                        cvFreeGood.setEnabled(false);
                        cvFreeGood.setAlpha(0.5f);
                    }
                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                } else {
                    cvGoodReturn.setEnabled(false);
                    cvGoodReturn.setAlpha(0.5f);
                    cvBadReturn.setEnabled(false);
                    cvBadReturn.setAlpha(0.5f);
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                    cvSales.setEnabled(true);
                    cvSales.setAlpha(1.0f);
                }
            }
            invoiceMode = CustomerTableAdapter.getInvoiceMode(cusId);
            if (invoiceMode.equals("S")) {
                pKey = SalesTransactionHeaderTableAdapter.getId(transactionId);
                String invoiceData = SalesTransactionDetailTableAdapter.getInvoiceData(pKey, "'FG','GR','SL','BR'");
                if (invoiceData.equals("SL")) {
                    cvSales.setEnabled(true);
                    cvSales.setAlpha(1.0f);
                    cvBadReturn.setAlpha(0.5f);
                    cvBadReturn.setEnabled(false);
                    cvGoodReturn.setEnabled(false);
                    cvGoodReturn.setAlpha(0.5f);
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                } else if (invoiceData.equals("GR")) {
                    if (LoginSharedPref.getIsapprovedReturnGr().equals("Y")) {
                        cvGoodReturn.setEnabled(false);
                        cvGoodReturn.setAlpha(0.5f);
                    } else {
                        cvGoodReturn.setEnabled(true);
                        cvGoodReturn.setAlpha(1.0f);
                    }
                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                    cvBadReturn.setAlpha(0.5f);
                    cvBadReturn.setEnabled(false);
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                } else if (invoiceData.equals("BR")) {
                    if (LoginSharedPref.getIsapprovedReturnBr().equals("Y")) {
                        cvBadReturn.setEnabled(false);
                        cvBadReturn.setAlpha(0.5f);
                    } else {
                        cvBadReturn.setEnabled(true);
                        cvBadReturn.setAlpha(1.0f);
                    }
                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                    cvGoodReturn.setAlpha(0.5f);
                    cvGoodReturn.setEnabled(false);
                    cvFreeGood.setEnabled(false);
                    cvFreeGood.setAlpha(0.5f);
                } else if (invoiceData.equals("FG")) {
                    cvFreeGood.setEnabled(true);
                    cvFreeGood.setAlpha(1.0f);
                    cvBadReturn.setEnabled(false);
                    cvBadReturn.setAlpha(0.5f);
                    cvSales.setEnabled(false);
                    cvSales.setAlpha(0.5f);
                    cvGoodReturn.setAlpha(0.5f);
                    cvGoodReturn.setEnabled(false);

                }
            }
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
    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            languageManager = new LanguageManager(this);
            rlTitle = albView.findViewById(R.id.rl_title);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.new_sales_job));
    }
    private void
    listeners(){
        try {

            rlBack.setOnClickListener(view -> {
                //if (languageManager.getLang().equals("en")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back", "");
//                } else {
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.no), getResources().getString(R.string.yes), "backA", "");
//                }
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

            cvSales.setOnClickListener(v -> {
                PriceChangeTempTableAdapter.deletePriceChangeTable();
                PriceChangeApprovalStatusTableAdapter.deleteApprovalTable();
                // TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmit();
                ArrayList<StockDataModel> StockList = new ArrayList<>();
                StockList = StockTableAdapter.getStockDataChecking();
                ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                //BadStockList = BadStockTableAdapter.getAllItems();
                if (StockList.size() == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.VanStock_Not_Availabile), getResources().getString(R.string.ok),
                            "", "start", null);
                } else {
                    progressBar.setCancelable(false);
                    if (!progressBar.isShowing()) {
                        progressBar.show();
                    }
                    cvSales.setAlpha(0.3f);
                    cvSales.setEnabled(false);
                    Intent intent = new Intent(NewSalesJobActivity.this, SalesActivity.class);
                    intent.putExtra("customer_id", cusId);
                    intent.putExtra("transaction_id", transactionId);
                    if (isPage.equals("orderDelivery")) {
                        intent.putExtra("isPage", "orderDelivery");
                        intent.putExtra("salID", salID);
                        intent.putExtra("headIdRecent", headIdRecent);
                    } else {
                        intent.putExtra("isPage", "salesNew");
                    }
                    intent.putExtra("payment_type", payment_type);
                    startActivity(intent);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    cvSales.setAlpha(1.0f);
                    cvSales.setEnabled(true);
                    finish();
                }
            });
            cvGoodReturn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (LoginSharedPref.getReturnType().equals("CR")) {
                        Intent intent = new Intent(NewSalesJobActivity.this, GoodReturnHomeActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(NewSalesJobActivity.this, GoodReturnHomeActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "GR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    }


                }
            });
            cvBadReturn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (LoginSharedPref.getReturnType().equals("CR")) {
                        Intent intent = new Intent(NewSalesJobActivity.this, BadReturnHomeActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "BR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(NewSalesJobActivity.this, BadReturnHomeActivity.class);
                        intent.putExtra("customer_id", cusId);
                        intent.putExtra("transaction_id", transactionId);
                        //intent.putExtra("isPage", "addNew");
                        intent.putExtra("PageName", "BR");
                        intent.putExtra("payment_type", payment_type);
                        startActivity(intent);
                        finish();

                    }
                }
            });

            cvFreeGood.setOnClickListener(v -> {
                progressBar.setCancelable(false);
                if (!progressBar.isShowing()) {
                    progressBar.show();
                }
                cvFreeGood.setAlpha(0.3f);
                cvFreeGood.setEnabled(false);
                Intent intent = new Intent(NewSalesJobActivity.this, FreeGoodActivity.class);
                intent.putExtra("customer_id", cusId);
                intent.putExtra("transaction_id", transactionId);
                intent.putExtra("payment_type", payment_type);
                startActivity(intent);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                cvFreeGood.setAlpha(1.0f);
                cvFreeGood.setEnabled(true);
                finish();
            });
            cvInvoiceSummary.setOnClickListener(v -> {
                Intent intent = new Intent(NewSalesJobActivity.this, InvoiceSummaryActivity.class);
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
            });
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("back")) {
                ScheduledReturnTableAdapter.update_status_for_sales(cusId);
                PendingReturnTableAdapter.deletetrxnhdr();
                PendingReturnDetailTableAdapter.deletetrxnhdr();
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
}