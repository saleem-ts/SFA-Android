package com.product.sfa.KPIs.InvoicesKPI;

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

//import androidx.annotation.NonNull;
//import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.ShowImageDialogFragment3;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.PrintMIP480;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.InvoiceDetailsAdapter;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ReceiptPreviewFragment;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ShowImageDialogFragment2;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ShowImageDialogInvoiceFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.KPIBatchDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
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
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetail;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailKeys;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTag;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTypeWise;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTypeWiseKeys;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTypeWiseTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqKeys;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;

public class KpiInvoiceDetailsActivity extends AppCompact implements VoidListener,CustomAlertDialog.OnAlertButtonClickListeners,Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<SalesDetailDataModel> summaryList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    private static KpiInvoiceDetailsActivity activity;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal,tvTotalInvAmt;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal,tvDelnoteTag,tvInvoiceTag;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubTotal;
    TextView tvStatus,tvSalesNo,tvDate,tvTime,tvVoid,tvCusCode,tvCusName,tvFocValue,tvFocDiscount,tvFocVat,tvFocSubTotal,tvPaymentType,tvPaymentSubType,tvPaymentDivider,tvTotalAmoutPaid,tvBalanceAmount;
    RelativeLayout rlTitle,rlPdf,rlBack;
    CardView cvPdf;
    EditText etSearch;
    String  pKeyGR = "0", pKeyBR = "0",delNoteInvType;
    TextView tvActivityTitle,tvNoData,tvComments,tvTransCurrency,tvTransCurrTotalAmt,tvTransCurrPaidAmt,tvTransCurrencyLabel,tvTransCurrTotalAmtLabel,tvTransCurrPaidAmtLabel;
    LinearLayout liPreviwImage;
    View albView;
    private kpiInvoiceDetailsAdapter invoiceSummaryAdapter;
    public ProgressBar progressBar;
    String cusCode,cusName,signature,attachment,transactionDate,transaction_id,transactionTime,orderId,status,pos,key1 = "", pass1 = "",salesNumber,VoidID="",vat,subtotal,createdDate="",pKey,voidFlag,customer_id,totalInvAmt,totalSalesAmt,totalGdRtnAmt,totalBdRtnAmt,totalSalesVat,totalGdRtnVat,totalBdRtnVat,totalFreeSampleAmt,page,paymentType,amountPaid,LPONumber;
    Handler handler = new Handler();
    LanguageManager languageManager;
    RelativeLayout rl_view_file,rl_attachImage;
    ImageView ivSign,ivImageReceipt1,ivImageReceipt2;;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    List<String> receiptImageList = new ArrayList<>();


    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        InvoiceDetailTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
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
        ARCollectionHeaderTableAdapter.init(this);
        KPIBatchDetailsTableAdapter.init(this);

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_invoice_details);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
        getFooterData();

        listener();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            voidFlag = getIntent().getStringExtra("voidFlag");
            totalInvAmt = getIntent().getStringExtra("totalInvAmt");
            transaction_id = getIntent().getStringExtra("transaction_id");
            page = getIntent().getStringExtra("page");
            paymentType = getIntent().getStringExtra("paymentType");
            amountPaid = getIntent().getStringExtra("amountPaid");
            salesNumber = getIntent().getStringExtra("salesNumber");
            transactionDate = getIntent().getStringExtra("transactionDate");
            transactionTime = getIntent().getStringExtra("transactionTime");
            cusCode = getIntent().getStringExtra("cusCode");
            cusName = getIntent().getStringExtra("cusName");
            signature = getIntent().getStringExtra("signature");
            attachment = getIntent().getStringExtra("attachment");
            delNoteInvType = getIntent().getStringExtra("delNoteInvType");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        voidFlag = savedInstanceState.getString("voidFlag");
        totalInvAmt = savedInstanceState.getString("totalInvAmt");
        transaction_id = savedInstanceState.getString("transaction_id");
        page = savedInstanceState.getString("page");
        paymentType = savedInstanceState.getString("paymentType");
        amountPaid = savedInstanceState.getString("amountPaid");
        salesNumber = savedInstanceState.getString("salesNumber");
        transactionDate = savedInstanceState.getString("transactionDate");
        transactionTime = savedInstanceState.getString("transactionTime");
        cusCode = savedInstanceState.getString("cusCode");
        cusName = savedInstanceState.getString("cusName");
        signature = savedInstanceState.getString("signature");
        attachment = savedInstanceState.getString("attachment");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("voidFlag", voidFlag);
        outState.putString("totalInvAmt", totalInvAmt);
        outState.putString("transaction_id", transaction_id);
        outState.putString("page", page);
        outState.putString("paymentType", paymentType);
        outState.putString("amountPaid", amountPaid);
        outState.putString("salesNumber", salesNumber);
        outState.putString("transactionDate", transactionDate);
        outState.putString("transactionTime", transactionTime);
        outState.putString("cusCode", cusCode);
        outState.putString("cusName", cusName);
        outState.putString("signature", signature);
        outState.putString("attachment", attachment);

    }
    private void getFooterData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelectInvoiceDetailTypeWise)
                    .setTag(SelectInvoiceDetailTypeWiseTag)
                    .setListener(this)
                    .setKeys(SelectInvoiceDetailTypeWiseKeys)
                    .setValues(new String[]{transaction_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    private void setCategorySpinner() {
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

        categoryAdapter = new SpinnerAdapter(KpiInvoiceDetailsActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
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

        subCatAdapter = new SpinnerAdapter(KpiInvoiceDetailsActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }


    private void getcustomerdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelectInvoiceDetail)
                    .setTag(SelectInvoiceDetailTag)
                    .setListener(this)
                    .setKeys(SelectInvoiceDetailKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),transaction_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        summaryList.clear();
//        ArrayList<SalesDetailDataModel> invoiceList = new ArrayList<>();
//        invoiceList.addAll(InvoiceDetailTableAdapter.getAllSalesDetails(pKey));
//        Double Disc=0.0;
//        for (int i = 0; i < invoiceList.size(); i++) {
//            SalesDetailDataModel model = new SalesDetailDataModel();
//            if(languageManager.getLang().equals("en")){
//            model.setItm_name(RouteItemsTableAdapter.getSingleItemName(invoiceList.get(i).getCld_itm_id()));}
//            else {
//            model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(invoiceList.get(i).getCld_itm_id()));}
//            model.setItm_code(RouteItemsTableAdapter.getSingleItemCode(invoiceList.get(i).getCld_itm_id()));
//            model.setUpc(invoiceList.get(i).getUpc());
//            model.setTransactionType(invoiceList.get(i).getTransactionType());
//            model.setLineTotal(invoiceList.get(i).getLineTotal());
//            model.setCasePrice(invoiceList.get(i).getCasePrice());
//            model.setPiecePrice(invoiceList.get(i).getPiecePrice());
//            model.setCaseQty(invoiceList.get(i).getCaseQty());
//            model.setPieceQty(invoiceList.get(i).getPieceQty());
//            model.setSelectedHigherUom(invoiceList.get(i).getSelectedHigherUom());
//            model.setSelectedLowerUom(invoiceList.get(i).getSelectedLowerUom());
//            model.setVatPercent(invoiceList.get(i).getVatPercent());
//            model.setCatID(invoiceList.get(i).getCatID());
//            model.setSubCatID(invoiceList.get(i).getSubCatID());
//            model.setRetType(invoiceList.get(i).getRetType());
//            Disc=Disc+ Double.parseDouble(invoiceList.get(i).getDiscount());
//            summaryList.add(model);
//        }
//        invoiceSummaryAdapter.notifyDataSetChanged();
//
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//
//        if(summaryList.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else{
//            tvNoData.setVisibility(View.VISIBLE);
//        }
//        setCategorySpinner();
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
        tvTransCurrency=findViewById(R.id.tv_trans_curr_value);
        tvTransCurrencyLabel=findViewById(R.id.tv_trans_curr_heading);
        tvTransCurrTotalAmt=findViewById(R.id.tv_total_amount_value_tras_curr);
        tvTransCurrTotalAmtLabel=findViewById(R.id.tv_total_amount_tras_curr);
        tvTransCurrPaidAmt=findViewById(R.id.tv_paid_amt_val_trans_curr);
        tvDelnoteTag=findViewById(R.id.tv_delnote);
        tvInvoiceTag=findViewById(R.id.tv_invoice_tag);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
        if("INV".equals(delNoteInvType)){
            tvInvoiceTag.setVisibility(View.VISIBLE);
            tvDelnoteTag.setVisibility(View.INVISIBLE);
        }else if("DNS".equals(delNoteInvType)){
            tvDelnoteTag.setVisibility(View.VISIBLE);
            tvInvoiceTag.setVisibility(View.INVISIBLE);
        }
        if(page.equals("invoiceKpi")){
            tvActivityTitle.setText(getResources().getString(R.string.invoices));
            ivMenu.setVisibility(View.INVISIBLE);
            if (voidFlag.equals("Active")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                tvStatus.setText(getResources().getString(R.string.Void));
                tvStatus.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.INVISIBLE);
            }

        }
        else if(page.equals("invoicePaymentTypeKpi")) {
            tvActivityTitle.setText(getResources().getString(R.string.invoices));
            if (voidFlag.equals("Active")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));
//                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                tvStatus.setText(getResources().getString(R.string.Void));
                tvStatus.setTextColor(Color.parseColor("#F7350A"));
//                ivMenu.setVisibility(View.INVISIBLE);
            }
            ivMenu.setVisibility(View.INVISIBLE);
        }
        else if(page.equals("invoiceAh")) {
            tvActivityTitle.setText(getResources().getString(R.string.AH_Sales_Job));
            ivMenu.setVisibility(View.VISIBLE);
            if (voidFlag.equals("Active")) {
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                ivMenu.setVisibility(View.VISIBLE);
            } else {
                tvVoid.setText(getResources().getString(R.string.Void));
                tvVoid.setTextColor(Color.parseColor("#F7350A"));
                ivMenu.setVisibility(View.INVISIBLE);
            }
            if (voidFlag.equals("Active")) {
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
            try {
                    if (!signature.isEmpty()) {
                        Picasso.get()
                                .load(signature)  // Load image from URL
                                .into(ivSign);  // Set image into ImageView
                    } else {
                        ivSign.setVisibility(View.GONE);  // Hide ImageView if URL is empty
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
        String signImage = signature;
        if (!signature.isEmpty()) {
            Picasso.get()
                    .load(signature)  // Load image from URL
                    .into(ivSign);  // Set image into ImageView
        } else {
//            ivSign.setVisibility(View.GONE);  // Hide ImageView if URL is empty
        }
//        try {
//            Bitmap decodedBitmap = decodeBase64ToBitmap(signImage);
//
//            if (decodedBitmap != null) {
//                ivSign.setImageBitmap(decodedBitmap);
//            } else {
////                    Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
//                ivSign.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
//
//            }
//        } catch (Exception e) {
//            Log.e("BitmapDecode", "Decoding failed: " + e.getMessage());
//        }

        //Comment
//        String comment = InvoiceHeaderTableAdapter.getComment(Integer.parseInt(pKey));
//        tvComments.setText(LPONumber);

//        tvSalesValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalSalesAmt)));
//        tvSalesVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalSalesVat)));
//        Double subSalesTotal=Double.parseDouble(totalSalesAmt)+Double.parseDouble(totalSalesVat)-Disc;
//        tvBrValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalBdRtnAmt)));
//        tvBrVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalBdRtnVat)));
//        tvSalesSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",subSalesTotal));
//        tvSalesDiscount.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Disc));
//        Double subBrTotal=Double.parseDouble(totalBdRtnAmt)+Double.parseDouble(totalBdRtnVat);
//        tvBrSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",subBrTotal));

//        tvGrValue.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalGdRtnAmt)));
//        tvGrVat.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",Double.parseDouble(totalGdRtnVat)));
//        Double subGrTotal=Double.parseDouble(totalGdRtnAmt)+Double.parseDouble(totalGdRtnVat);
//        tvGrSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",subGrTotal));
        Double total = Double.parseDouble(totalInvAmt);
        tvTotalInvAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));

//        tvFocSubTotal.setText(totalFreeSampleAmt);
//        Double TotFreeSampleAmt = Double.parseDouble(totalFreeSampleAmt);

//        tvFocSubTotal.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",TotFreeSampleAmt));

        Double totalAmountPaid = Double.parseDouble(amountPaid);
        tvTotalAmoutPaid.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalAmountPaid));
        Double balAmount = Double.parseDouble(totalInvAmt)-Double.parseDouble(amountPaid);
        tvBalanceAmount.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",balAmount));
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

        }




    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_invoice_details);
        setCustomerLayoutManager();
        invoiceSummaryAdapter = new kpiInvoiceDetailsAdapter(this, summaryList);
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
//            byte[] attachment = OrderARInvoiceImageAndPdfTableAdapter.getAttachment(Integer.parseInt(pKey));

            if (attachment != null) {
                ShowImageDialogFragment3 showImageDialogFragment = new ShowImageDialogFragment3();
                Bundle bundle = new Bundle();
                bundle.putString("image", attachment);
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
                                Intent intent = new Intent(KpiInvoiceDetailsActivity.this, PdfCreatorActivity.class);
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
                                        PrintMIP480 print = new PrintMIP480(KpiInvoiceDetailsActivity.this, String.valueOf(pKey), customer_id, KpiInvoiceDetailsActivity.activity, dupl_status, printerlist.get(0).getMacID(), "InvoiceReport",printerlist.get(0).getPrinterModel());
                                        print.printData();

                                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                        progressBar.setCancelable(false);
                                        progressBar.setTitle("");
                                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                        progressBar.show();
                                        String macAdd = printerlist.get(0).getMacID();
                                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                        Rp4Printer printer = new Rp4Printer(KpiInvoiceDetailsActivity.this, path, macAdd, "inv", String.valueOf(pKey), customer_id, dupl_status);
                                        printer.print();
                                    }
                                }
                                else
                                {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                            getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                            return true;
                        case R.id.delete:
                            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                            if(onGoingTransaction_list.size() > 0){
                                showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
                                        getResources().getString(R.string.ok), "", "", "");
                            }
                            else {

                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    registerReceiver(broadcast_reciever, new IntentFilter("salesAH"),Context.RECEIVER_NOT_EXPORTED);

                                } else {
                                    registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));

                                }
                                CheckNetworkStatus status = new CheckNetworkStatus(KpiInvoiceDetailsActivity.this);
                                if (status.isConnected() != null) {
                                    DataSynchronizing dataSynchronizing = new DataSynchronizing(KpiInvoiceDetailsActivity.this, "salesAH", KpiInvoiceDetailsActivity.activity);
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

//                String base64 = InvoiceHeaderTableAdapter.getSingleImage(Integer.parseInt(pKey));
//                if(base64 != null){
//                    ShowImageDialogInvoiceFragment showImageDialogInvoiceFragment = new ShowImageDialogInvoiceFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("image", base64);
//                    showImageDialogInvoiceFragment.setArguments(bundle);
//                    showImageDialogInvoiceFragment.show(getSupportFragmentManager(), "showImage");
//                }else{
//                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
//                            getResources().getString(R.string.ok), "", "", "");
//                }

                if (receiptImageList != null && !receiptImageList.isEmpty()) {

                    ReceiptPreviewFragment fragment =
                            ReceiptPreviewFragment.newInstance(new ArrayList<>(receiptImageList));

                    fragment.show(getSupportFragmentManager(), "ReceiptPreview");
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
//                String sign = InvoiceHeaderTableAdapter.getSignatureImage(Integer.parseInt(pKey));
                if (signature != null) {
                    ShowImageDialogFragment3 showImageDialogFragment = new ShowImageDialogFragment3();
                    Bundle bundle = new Bundle();
                    bundle.putString("image", signature);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok), "", "", "");
                }


            }
        });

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
                .isCancelable(true)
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
        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                VoidID=(String) supplementaryValues;
                if(cusData.getCus_enforce_void().equals("Y")) {
//                    VoidDialogFragment voidDialog = new VoidDialogFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("customer_id", customer_id);
//                    bundle.putString("feature_name", "Void");
//                    bundle.putString("index", pos);
//                    voidDialog.setArguments(bundle);
//                    voidDialog.show(getSupportFragmentManager(), "Void");
//                    return;

                    sendahvoidApprovalPhp(Integer.parseInt(pos));

                }
                else {
                    callVoidPhp(0);
                }
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }

    private void sendahvoidApprovalPhp(int indx) {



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

                    if (Integer.parseInt(res[0][0]) > 0) {
                        String ordID = "0";
                        item_list.clear();
                        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(pKey));
                        for (int i = 0; i < item_list.size(); i++) {
                            ordID = item_list.get(i).getOrd_ID();
                            int qty = 0;
                            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                                qty = -qty;
                                FocTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty,customer_id);
                            } else {
                                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());


                            }

                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                                BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                            } else {
                                StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
                            }
                            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                                int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                                int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
                                int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
                                int NewHQty = Hqty + VoidHqty;
                                int NewLQty = Lqty + VoidLqty;
                                ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                                        item_list.get(i).getRet_Invoice_No());
                            }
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

                        //   invoiceListAdapter.notifyItemChanged(sup);


                    } else {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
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
            case SelectInvoiceDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    invoiceSummaryAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    summaryList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectInvoiceDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        try {
                            for (String[] re : res) {
                                SalesDetailDataModel model = new SalesDetailDataModel();
                                model.setTransactionId(transaction_id);
                                model.setItmId(re[0]);
                                model.setItm_code(re[1]);
                                model.setItm_name(re[2]);
                                model.setLuomname(re[3]);
                                model.setHuomname(re[4]);
                                model.setL_uom_qty(re[5]);
                                model.setH_uom_qty(re[6]);
                                model.setAmount(re[7]);
                                model.setTransactionType(re[8]);
                                model.setRetType(re[9]);
                                model.setHuomprice(re[10]);
                                model.setLuomprice(re[11]);
                                model.setSpec(re[12]);
                                model.setItm_name_arabic(re[14]);
                                summaryList.add(model);
                                batchDetail(re[13], re[0],re[12]);
                            }
                            invoiceSummaryAdapter.notifyDataSetChanged();
                        }catch (Exception e) {
                            Log.e("Error", "Exception in processing response: " + e.getMessage());
                        }
                    }else {
                        Log.d("LoopCheck", "No data found in res array");
                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    setCategorySpinner();

                }
            }
            break;
            case SelectInvoiceDetailTypeWiseTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
//                    invoiceSummaryAdapter.notifyDataSetChanged();

                } else {
//                    tvNoData.setVisibility(View.GONE);
//                    summaryList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectInvoiceDetailTypeWiseJson,
                            Constants.JSON_ARRAY_RESULT);
//                    for (int i = 0; i < res.length; i++) {
//                        SalesDetailDataModel model = new SalesDetailDataModel();
//                        model.setItmId(res[i][0]);
//
//                    }
//                    invoiceSummaryAdapter.notifyDataSetChanged();
//                    String receiptImgString = response.getString("RecieptImg");

                    tvSalesValue.setText(res[0][0]);
                    tvSalesDiscount.setText(res[0][1]);
                    tvSalesVat.setText(res[0][2]);
                    tvSalesSubTotal.setText(res[0][3]);
                    tvBrValue.setText(res[0][4]);
                    tvBrDiscount.setText(res[0][5]);
                    tvBrVat.setText(res[0][6]);
                    tvBrSubTotal.setText(res[0][7]);
                    tvGrValue.setText(res[0][8]);
                    tvGrDiscount.setText(res[0][9]);
                    tvGrVat.setText(res[0][10]);
                    tvGrSubTotal.setText(res[0][11]);
                    tvFocValue.setText(res[0][12]);
                    tvFocDiscount.setText(res[0][13]);
                    tvFocVat.setText(res[0][14]);
                    tvFocSubTotal.setText(res[0][15]);
                    if(paymentType.equals("HC")&&!LoginSharedPref.getBaseCurrency().equals(res[0][16])&&!res[0][16].equals("")) {
                        tvTransCurrency.setVisibility(View.VISIBLE);
                        tvTransCurrPaidAmt.setVisibility(View.VISIBLE);
                        tvTransCurrTotalAmt.setVisibility(View.VISIBLE);
                        tvTransCurrencyLabel.setVisibility(View.VISIBLE);
//                        tvTransCurrPaidAmtLabel.setVisibility(View.VISIBLE);
                        tvTransCurrTotalAmtLabel.setVisibility(View.VISIBLE);
                        tvTransCurrency.setText(res[0][16]);
                        tvTransCurrPaidAmt.setText(res[0][17]);
                        tvTransCurrTotalAmt.setText(res[0][17]);
                    }else{
                        tvTransCurrency.setVisibility(View.GONE);
                        tvTransCurrPaidAmt.setVisibility(View.GONE);
                        tvTransCurrTotalAmt.setVisibility(View.GONE);
                        tvTransCurrencyLabel.setVisibility(View.GONE);
//                        tvTransCurrPaidAmtLabel.setVisibility(View.GONE);
                        tvTransCurrTotalAmtLabel.setVisibility(View.GONE);
                    }
                    String receiptImgString = res[0][18];
                    if (receiptImgString != null && !receiptImgString.isEmpty()) {
                        String[] urls = receiptImgString.split(",");
                        receiptImageList = Arrays.asList(urls);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    setCategorySpinner();

                }
            }
            break;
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
        if (tag == SelectInvoiceDetailTag) {
            if(progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelectInvoiceDetailTag);
        }
    }
    public void insertVanStockPhp(int pos) {

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .setSupplementary(pos)
                .start();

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
    }

    @Override
    public void callback(String salno, String index) {
        int sup=Integer.parseInt(index);
        String ordID = "0";
        item_list.clear();
        item_list = InvoiceDetailTableAdapter.getAllSalesDetails(String.valueOf(pKey));
        for (int i = 0; i < item_list.size(); i++) {
            ordID = item_list.get(i).getOrd_ID();
            int qty = 0;
            if (item_list.get(i).getTransactionType().equals("SL") || item_list.get(i).getTransactionType().equals("FC") || item_list.get(i).getTransactionType().equals("FG")) {
                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());
                qty = -qty;
                FocTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty,customer_id);
            } else {
                qty = Integer.parseInt(item_list.get(i).getOdd_TotalQty());


            }

            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("BBFBR")) {
                BadStockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
            } else {
                StockTableAdapter.updateStockQty(Integer.parseInt(item_list.get(i).getCld_itm_id()), qty);
            }
            if (item_list.get(i).getTransactionType().equals("BR") || item_list.get(i).getTransactionType().equals("GR")) {
                int Hqty = Integer.parseInt(ReturnItemsTableAdapter.getHUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                int Lqty = Integer.parseInt(ReturnItemsTableAdapter.getLUomQty(item_list.get(i).getRet_Invoice_No(), item_list.get(i).getCld_itm_id()));
                int VoidHqty = Integer.parseInt(item_list.get(i).getCaseQty());
                int VoidLqty = Integer.parseInt(item_list.get(i).getPieceQty());
                int NewHQty = Hqty + VoidHqty;
                int NewLQty = Lqty + VoidLqty;
                ReturnItemsTableAdapter.updateQtyAdd(String.valueOf(NewHQty), String.valueOf(NewLQty), item_list.get(i).getCld_itm_id(),
                        item_list.get(i).getRet_Invoice_No());
            }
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

    private void batchDetail(String batchJsonString,String item_id,String spec) {
        try {
            String batchJson = "{\"BatchSerial\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetSelectInvoiceBatchJson, Constants.JSON_ARRAY_BATCH);
            for (String[] res : resNew) {
                BatchArrayList model = new BatchArrayList();
                model.setItemId(item_id);
                model.setBatchID(res[0]);
                model.setInd_ID(res[1]);
                model.setInvoiceNumber(res[2]);
                model.setBatch_Code(res[3]);
                model.setBatch_Date(res[4]);
                model.setBatch_Uom(res[5]);
                model.setSysQty(res[6]);
                model.setAdj_Qty(res[7]);
                model.setLiQty(res[8]);
                model.setSpec(spec);
                batchArray.add(model);

            }
            KPIBatchDetailsTableAdapter.insertAllBatch(batchArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }
}