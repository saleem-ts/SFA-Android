package com.product.sfa.KPIs.previousinvoiceprint;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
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
import com.product.sfa.BluetoothDevicesListPreviousInvoiceActivity;
import com.product.sfa.FilterActivity;
import com.product.sfa.KPIs.InvoicesKPI.KpiInvoiceDetailsActivity;
import com.product.sfa.KPIs.InvoicesKPI.kpiInvoiceDetailsAdapter;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.ShowImageDialogFragment3;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintPreviousData;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ReceiptPreviewFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4PreviousInvoicePrinter;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.KPIBatchDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PreviousInvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PreviousInvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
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
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceDetailKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceDetailPhp;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceDetailTag;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetail;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailKeys;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTag;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTypeWise;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTypeWiseKeys;
import static com.product.sfa.utils.volley.Constants.SelectInvoiceDetailTypeWiseTag;
import static com.product.sfa.utils.volley.Constants.voidSalesReqKeys;
import static com.product.sfa.utils.volley.Constants.voidSalesReqTag;

public class PreviousInvoiceDetailActivity extends AppCompatActivity implements VoidListener, CustomAlertDialog.OnAlertButtonClickListeners, Rp4Printer.Rp4PrinterCallBack, PrintMIP480.PrintCallBack, CustomVolleyRequest.OnCustomVolleyRequestCallBack, PrintPreviousData.PrintCallBack, Rp4PreviousInvoicePrinter.Rp4PrinterCallBack{
    private ArrayList<SalesDetailDataModel> summaryList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> item_list = new ArrayList<>();
    ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    private RecyclerView rvItems;
    private static PreviousInvoiceHeaderActivity activity;
    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter,ivMenu;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal,tvTotalInvAmt;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubTotal;
    TextView tvStatus,tvSalesNo,tvDate,tvTime,tvVoid,tvCusCode,tvCusName,tvFocValue,tvFocDiscount,tvFocVat,tvFocSubTotal,tvPaymentType,tvPaymentSubType,tvPaymentDivider,tvTotalAmoutPaid,tvBalanceAmount;
    RelativeLayout rlTitle,rlPrint,rlBack;
    CardView cvPdf;
    EditText etSearch;
    String  pKeyGR = "0", pKeyBR = "0";
    TextView tvActivityTitle,tvNoData,tvComments;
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
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_previous_invoice_detail);
        FilterTableAdapter.init(this);
        KPIBatchDetailsTableAdapter.init(this);
        PreviousInvoiceHeaderTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        CategoryTableAdapter.init(this);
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
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }

    }


    @Override
    protected void onResume() {
        super.onResume();
        progressBar.setCancelable(false);
        progressBar.show();
        getcustomerdata();
//        handler.postDelayed(new Runnable() {
//            @Override
//            public void run() {
//                // loadItemMasterData();
//                filteredData();
//            }
//        }, 1);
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

        } else {
            throw new RuntimeException("No customerID has been send via intent");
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
                    .setUrl(URLNEW + SelectInvoiceDetailTypeWise)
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

        categoryAdapter = new SpinnerAdapter(PreviousInvoiceDetailActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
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

        subCatAdapter = new SpinnerAdapter(PreviousInvoiceDetailActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }
    }


    private void getcustomerdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelectInvoiceDetail)
                    .setTag(SelectInvoiceDetailTag)
                    .setListener(this)
                    .setKeys(SelectInvoiceDetailKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), transaction_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlPrint = albView.findViewById(R.id.rl_print);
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

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
        try{
            tvActivityTitle.setText(getResources().getString(R.string.invoices));
            ivMenu.setVisibility(View.INVISIBLE);
                tvVoid.setText(getResources().getString(R.string.Active));
                tvVoid.setTextColor(Color.parseColor("#33C81B"));
                tvStatus.setText(getResources().getString(R.string.Active));
                tvStatus.setTextColor(Color.parseColor("#33C81B"));



        tvSalesNo.setText(salesNumber);
        tvDate.setText(transactionDate);
        tvTime.setText(transactionTime);
        tvCusCode.setText(cusCode);
        tvCusName.setText(cusName);
        Double total = Double.parseDouble(totalInvAmt);
        tvTotalInvAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));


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
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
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
        rlPrint.setOnClickListener(v -> {
            getInvoicePrintData();
        });

        ivFilter.setOnClickListener(v -> {
            Intent intent = new Intent(this, FilterActivity.class);
            intent.putExtra("fromPage","InvoiceHistory");
            intent.putExtra("customer_id","0");
            intent.putExtra("transaction_id","0");
            startActivity(intent);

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
           liPreviwImage.setOnClickListener(new View.OnClickListener() {
               @Override
               public void onClick(View v) {
                   if (receiptImageList != null && !receiptImageList.isEmpty()) {
                       ReceiptPreviewFragment fragment = ReceiptPreviewFragment.newInstance(new ArrayList<>(receiptImageList));
                       fragment.show(getSupportFragmentManager(), "ReceiptPreview");
                   }


               }
           });
       }
       catch (Exception ex) {
           showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
       }


    }
    private void getInvoicePrintData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.setTitle("");
            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetSelPrevInvoiceDetailPhp)
                    .setTag(GetSelPrevInvoiceDetailTag)
                    .setListener(this)
                    .setKeys(GetSelPrevInvoiceDetailKeys)
                    .setValues(new String[]{transaction_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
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

        }
    }



    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }







    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        switch (String.valueOf(tag)) {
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
                                model.setSalId(transaction_id);
                                model.setItmId(re[0]);
                                model.setItm_code(re[1]);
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
                                //model.setCatID(re[15]);
                                //model.setSubCatID(re[16]);
                                if(languageManager.getLang().equals("en"))
                                {
                                    model.setItm_name(re[2]);

                                }else{
                                    model.setItm_name(re[14]);

                                }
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

                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectInvoiceDetailTypeWiseJson,
                            Constants.JSON_ARRAY_RESULT);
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

            case GetSelPrevInvoiceDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {

                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            PreviousInvoiceHeaderTableAdapter.deleteData();
                            PreviousInvoiceDetailTableAdapter.deleteData();
                            PreviousInvoiceHeaderTableAdapter.insertData(String.valueOf(resultArray));
                            //new Handler(Looper.getMainLooper()).postDelayed(() -> {

                            printerlist.clear();
                            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                            if (printerlist.size() == 1) {
                                String dupl_status = "Y";
                                if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                    if (!(isFinishing()) && !progressBar.isShowing() && progressBar!=null) {


                                        progressBar.setCancelable(false);
                                        progressBar.setTitle("");
                                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                        progressBar.show();
                                    }
                                    PrintPreviousData print = new PrintPreviousData(PreviousInvoiceDetailActivity.this, "0", "0", PreviousInvoiceDetailActivity.activity, "Y", printerlist.get(0).getMacID(), "InvoiceReportPrevious");
                                    print.printData();

                                    //finish();
                                } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                    //progressBar.setCancelable(false);
                                    //progressBar.setTitle("");
                                    //progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                    //progressBar.show();
                                    if (!(isFinishing()) && !progressBar.isShowing() && progressBar!=null) {


                                        progressBar.setCancelable(false);
                                        progressBar.setTitle("");
                                        progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                        progressBar.show();
                                    }
                                    String macAdd = printerlist.get(0).getMacID();
                                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                    Rp4PreviousInvoicePrinter printer = new Rp4PreviousInvoicePrinter(PreviousInvoiceDetailActivity.this, path, macAdd, "inv", "0", "0", "Y");
                                    printer.print();
                                }
                            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
//                        getResources().getString(R.string.ok), "", "", null);


                                //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                //        getResources().getString(R.string.ok), "", "Add_printer", null);
                                Intent intent = new Intent(PreviousInvoiceDetailActivity.this, BluetoothDevicesListPreviousInvoiceActivity.class);
                                intent.putExtra("Print", "InvoiceReportPrevious");
                                intent.putExtra("printcustid", "0");
                                intent.putExtra("printpkey", "0");
                                startActivity(intent);
                            }
                            //}, 5000); // 5 seconds delay
                            //getInvoiceData();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();


                    }
                }
            }
            break;
        }
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == SelectInvoiceDetailTag) {
            if(progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelectInvoiceDetailTag);
        }else if (tag == SelectInvoiceDetailTypeWiseTag) {
            if(progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
        }
        else if (tag == GetSelPrevInvoiceDetailTag) {
            if(progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelectInvoiceDetailTag);
        }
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


    }

    private void batchDetail(String batchJsonString,String item_id,String spec) {
        try {
            String batchJson = "{\"RequestDetail\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetSelectInvoiceBatchJson, Constants.JSON_ITEM_DETAIL);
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
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                //showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                //        "", "PrintError", "");
                Intent intent = new Intent(PreviousInvoiceDetailActivity.this, BluetoothDevicesListPreviousInvoiceActivity.class);
                intent.putExtra("Print", "InvoiceReportPrevious");
                intent.putExtra("printcustid", "0");
                intent.putExtra("printpkey", "0");
                startActivity(intent);

            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
//                        "", "", "");
                Intent intent = new Intent(PreviousInvoiceDetailActivity.this, BluetoothDevicesListPreviousInvoiceActivity.class);
                intent.putExtra("Print", "InvoiceReportPrevious");
                intent.putExtra("printcustid", "0");
                intent.putExtra("printpkey", "0");
                startActivity(intent);


            }
        });
    }
}