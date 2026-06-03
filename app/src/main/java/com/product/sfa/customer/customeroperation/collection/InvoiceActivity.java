package com.product.sfa.customer.customeroperation.collection;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryArrayList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import java.util.ArrayList;

public class InvoiceActivity extends AppCompatActivity {

    private ArrayList<InvoiceSummaryArrayList> summaryList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvSalesValue, tvSalesDiscount, tvSalesVat, tvSalesSubTotal;
    TextView tvGrValue, tvGrDiscount, tvGrVat, tvGrSubTotal;
    TextView tvBrValue, tvBrDiscount, tvBrVat, tvBrSubToatl;
    TextView tvFocValue, tvFocDiscount, tvFocVat, tvFocSubToatl, tvTotalInvoiceAmt;

    ImageView ivDot, ivFilter;
    Button btnProceed;
    RelativeLayout rlTitle, rlBack;
    EditText etSearch;
    TextView tvActivityTitle, tvNoData;
    View albView, albView2;
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private InvoiceAdapter invoiceSummaryAdapter;
    public ProgressBar progressBar;
    String customer_id, transaction_id, isPage, payment_type, salID;
    LanguageManager languageManager;
    CustomerDataModel cusData;
    String[] itemName = {"Storke Toffifee 400g", "Storke Toffifee 400g", "Storke Toffifee 400g", "Storke Toffifee 400g", "Storke Toffifee 400g"};
    String[] upc = {"10", "10", "10", "10", "10"};
    String[] invoiceType = {"Sales", "Sales", "B RTN", "FOC", "G RTN"};
    String[] lineTotal = {"45.00", "45.00", "45.00", "45.00", "45.00"};
    String[] casePrice = {"10.00", "10.00", "10.00", "10.00", "10.00"};
    String[] piecePrice = {"2.00", "2.00", "2.00", "2.00", "2.00"};
    String[] caseQty = {"8", "2", "1", "2", "2"};
    String[] pieceQty = {"2", "2", "2", "2", "2",};

    //    filter
    String[] name = {"Fresh Food", "Fresh Food", "Beverages", "Frozen Food", "oil & Ghee", "Readt to Eat"};

    String[] subName = {"Cheese", "Dairy,Egg & Cheese", "Bakery"};

    private FusedLocationProviderClient client;
    private LogFile logFile;
    String stvSalesSubTotal, stvGrSubTotal, stvBrSubToatl;

    DrawerLayout dl_filter;
    View filter_layout;
    ImageView ivFilterClose;
    RecyclerView rvFilterByCategory;
    ConstraintLayout clFooter;
    Handler handler = new Handler();
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<CategoryDataModel> cat_list = new ArrayList<>();
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private ArrayList<SubCategoryDataModel> subCat_list = new ArrayList<>();
    private FilterByCategoryAdapter filterByCategoryAdapter;
    TextView tvClearAll, tvApplyFilter;


    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_invoice);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            albView2 = findViewById(R.id.rl_transaction_details);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_invoice_summary);
            etSearch = findViewById(R.id.et_search_invoice_summary);
            ivClear = findViewById(R.id.iv_clear_invoice_summary);
            btnProceed = findViewById(R.id.btn_proceed_order_request_details);
            ivDot = findViewById(R.id.iv_greendot_invoice_summary);
            ivFilter = findViewById(R.id.iv_filter_invoice_summary);
            tvNoData = findViewById(R.id.tv_nodata_invoice_summary);
            rlTitle = albView.findViewById(R.id.rl_title);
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
            clFooter = findViewById(R.id.const_total);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            if (logFile == null)
                logFile = new LogFile(this);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            //        filter

            filter_layout = findViewById(R.id.go_filter);
            dl_filter = findViewById(R.id.layout_invoice_summary);
            ivFilterClose = filter_layout.findViewById(R.id.iv_close_filter);
            rvFilterByCategory = filter_layout.findViewById(R.id.rv_filter_by_category);
            tvClearAll = filter_layout.findViewById(R.id.tv_clearall_filter);
            tvApplyFilter = filter_layout.findViewById(R.id.tv_apply_filter);
            filterBySubCategoryArrayLists = new ArrayList<>();
            filterByCategoryArrayLists = new ArrayList<>();
            if (logFile == null)
                logFile = new LogFile(InvoiceActivity.this);

            new DismissKeyboard(this, findViewById(R.id.layout_invoice_summary));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            isPage = getIntent().getStringExtra("isPage");
            if (isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
            }
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
        try {

            tvActivityTitle.setText(getText(R.string.invoice_summary));
            setFilterByCategoryAdapterLayoutManager();
            dl_filter.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setFilterByCategoryAdapterLayoutManager() {
        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
        rvFilterByCategory.setLayoutManager(layoutManager);
        filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists);
        rvFilterByCategory.setAdapter(filterByCategoryAdapter);
    }


    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_invoice_summary);
            setCustomerLayoutManager();
            invoiceSummaryAdapter = new InvoiceAdapter(this, summaryList);
            rvItems.setAdapter(invoiceSummaryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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

}