package com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv.salesdetails;

//import androidx.annotation.NonNull;
//import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailsSalesPHP;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailsSalesRequestKeys;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailsSalesTag;
import static com.product.sfa.utils.volley.Constants.salesSummaryPHP;
import static com.product.sfa.utils.volley.Constants.salesSummaryRequestKeys;
import static com.product.sfa.utils.volley.Constants.salesSummaryTag;


public class SalesInvoiceLVDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<SalesDetailDataModel> summaryList = new ArrayList<>();
    private RecyclerView rvItems;

    ImageView ivBack, ivSearch,ivClear,ivDot,ivFilter;
    TextView tvSalesValue,tvSalesDiscount,tvSalesVat,tvSalesSubTotal,tvTotalInvAmt;
    TextView tvGrValue,tvGrDiscount,tvGrVat,tvGrSubTotal;
    TextView tvBrValue,tvBrDiscount,tvBrVat,tvBrSubTotal;
    TextView tvFocValue,tvFocDiscount,tvFocVat,tvFocSubTotal;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    TextView tvActivityTitle,tvNoData;
    TextView tvinvoicenumber,tvtime,tvdate;
    View albView;
    private SalesInvoiceLVDetailAdapter salesInvoiceLastVisitDetailAdapter;
    public ProgressBar progressBar;
    String salId,page,invAmount,inv_id,time,date;
    private LogFile logFile;
    LanguageManager languageManager;



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_sales_invoice_last_visit_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLastVisitDetailData();
            listener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

//    @Override
//    protected void onResume() {
//        super.onResume();
//        getLastVisitDetailData();
//        getSalesSummaryData();
//    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("salId")) {
            salId = getIntent().getStringExtra("salId");
            page = getIntent().getStringExtra("page");
            invAmount = getIntent().getStringExtra("invAmount");
            inv_id = getIntent().getStringExtra("invoicenumber");
            time = getIntent().getStringExtra("time");
            date = getIntent().getStringExtra("date");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        salId = savedInstanceState.getString("salId");
        page = savedInstanceState.getString("page");
        invAmount = savedInstanceState.getString("invAmount");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("salId", salId);
        outState.putString("page", page);
        outState.putString("invAmount", invAmount);
    }

    private void getLastVisitDetailData() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + lastVisitDetailsSalesPHP)
                    .setListener(this)
                    .setKeys(lastVisitDetailsSalesRequestKeys)
                    .setValues(new String[]{salId,getString(R.string.datakey)})
                    .setTag(lastVisitDetailsSalesTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"","",null);
        }

    }
    private void getSalesSummaryData() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + salesSummaryPHP)
                        .setListener(this)
                        .setKeys(salesSummaryRequestKeys)
                        .setValues(new String[]{salId, getString(R.string.datakey)})
                        .setTag(salesSummaryTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", null);
            }
            Double total = Double.parseDouble(invAmount);
            tvTotalInvAmt.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

//        tvTotalInvAmt.setText(StartEndDayProcessSharedPref.getCurrency()+" "+invAmount);
       // tvTotalInvAmt.setText(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invAmount));
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlTitle = albView.findViewById(R.id.rl_title);
            ivSearch = findViewById(R.id.iv_search_invoice_details_last_visit);
            etSearch = findViewById(R.id.et_search_invoice_details_last_visit);
            ivClear = findViewById(R.id.iv_clear_invoice_details_last_visit);
            ivDot = findViewById(R.id.iv_greendot_invoice_details_last_visit);
            ivFilter = findViewById(R.id.iv_filter_invoice_details_last_visit);
            tvNoData = findViewById(R.id.tv_nodata_invoice_details_last_visit);
            tvSalesValue = findViewById(R.id.tv_sales_value_invoice_details_last_visit);
            tvSalesDiscount = findViewById(R.id.tv_sales_discount_invoice_details_last_visit);
            tvSalesVat = findViewById(R.id.tv_sales_vat_invoice_details_last_visit);
            tvTotalInvAmt = findViewById(R.id.tv_total_val_invoice_details_last_visit);
            tvSalesSubTotal = findViewById(R.id.tv_sales_sub_total_invoice_details_last_visit);
            tvGrValue = findViewById(R.id.tv_good_return_value_invoice_details_last_visit);
            tvGrDiscount = findViewById(R.id.tv_good_return_discount_invoice_details_last_visit);
            tvGrVat = findViewById(R.id.tv_good_return_vat_invoice_details_last_visit);
            tvGrSubTotal = findViewById(R.id.tv_good_return_sub_total_invoice_details_last_visit);
            tvBrValue = findViewById(R.id.tv_bad_return_value_invoice_details_last_visit);
            tvBrDiscount = findViewById(R.id.tv_bad_return_discount_invoice_details_last_visit);
            tvBrVat = findViewById(R.id.tv_bad_return_vat_invoice_details_last_visit);
            tvBrSubTotal = findViewById(R.id.tv_bad_return_sub_total_invoice_details_last_visit);
            tvFocValue = findViewById(R.id.tv_foc_value_invoice_details_last_visit);
            tvFocDiscount = findViewById(R.id.tv_foc_discount_invoice_details_last_visit);
            tvFocVat = findViewById(R.id.tv_foc_vat_invoice_details_last_visit);
            tvFocSubTotal = findViewById(R.id.tv_foc_sub_total_invoice_details_last_visit);
            tvinvoicenumber = findViewById(R.id.tv_invoice_number_invoice_list_adapter);
            tvtime = findViewById(R.id.tv_time_invoice_list_adapter);
            tvdate = findViewById(R.id.tv_date_invoice_list_adapter);
            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.rl_invoice_details_last_visit));
            languageManager = new LanguageManager(this);

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void initValuesToViews() {
        try {
            if (page.equals("salesLastVisit")) {
                tvActivityTitle.setText(getText(R.string.invoice_detail));
            } else if (page.equals("salesLastThirty")) {
                tvActivityTitle.setText(getText(R.string.invoice_detail));
            } else if (page.equals("salesMonthTillDate")) {
                tvActivityTitle.setText(getText(R.string.invoice_detail));
            }
            tvinvoicenumber.setText(inv_id);
            tvtime.setText(time);
            tvdate.setText(date);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
//        getSalesSummaryData();
//        getLastVisitDetailData();
    }

    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_invoice_details_last_visit);
            setCustomerLayoutManager();
            salesInvoiceLastVisitDetailAdapter = new SalesInvoiceLVDetailAdapter(this, summaryList);
            rvItems.setAdapter(salesInvoiceLastVisitDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
        salesInvoiceLastVisitDetailAdapter.notifyDataSetChanged();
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
                    salesInvoiceLastVisitDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public ArrayList<SalesDetailDataModel> filter (String searchKey){
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < summaryList.size(); i++) {
            SalesDetailDataModel model = summaryList.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues){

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(Constants.lastVisitDetailsSalesTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastVisitDetailsSalesPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastVisitDetailsSalesJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        for (int i = 0; i < res.length; i++) {
                            SalesDetailDataModel model = new SalesDetailDataModel();
                            if (languageManager.getLang().equals("en")) {
                                model.setItm_name(res[i][0]);
                            } else {
                                model.setItm_name(res[i][12]);
                            }
                            model.setUpc(res[i][2]);
                            model.setItm_code(res[i][1]);
                            model.setCasePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][5]))));
                            model.setCaseQty(res[i][6]);
                            model.setH_uom_name(res[i][7]);
                            model.setPiecePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][8]))));
                            model.setPieceQty((res[i][9]));
                            model.setL_uom_name((res[i][10]));
                            model.setTransactionType(res[i][11]);
                            summaryList.add(model);
                        }
                        salesInvoiceLastVisitDetailAdapter.notifyDataSetChanged();
                        getSalesSummaryData();

                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastVisitDetailsSalesPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        tvNoData.setVisibility(View.VISIBLE);
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                }
            } else if (String.valueOf(tag).equals(Constants.salesSummaryTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.salesSummaryPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }

                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.salesSummaryJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        for (int i = 0; i < res.length; i++) {
                            if (res[i][1].equals("SL")) {
                                tvSalesDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                tvSalesValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                                if (res[i][4].equals("")) {
                                    tvSalesVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    tvSalesVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                                }
                                tvSalesSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][5]))));
                            } else if (res[i][1].equals("BR")) {
                                if (res[i][3].equals("")) {
                                    tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else if (res[i][3].equals(".00")) {
                                    tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    tvBrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][3]))));
                                }
                                tvBrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][2]))));
                                if (res[i][4].equals("")) {
                                    tvBrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    tvBrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][4]))));
                                }
                                tvBrSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][5]))));
                            } else if (res[i][1].equals("GR")) {
                                if (res[i][3].equals("")) {
                                    tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else if (res[i][3].equals(".00")) {
                                    tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    tvGrDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][3]))));
                                }
                                tvGrValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][2]))));
                                if (res[i][4].equals("")) {
                                    tvGrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    tvGrVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][4]))));
                                }
                                tvGrSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", -(Double.parseDouble(res[i][5]))));
                            } else if (res[i][1].equals("FC")) {
                                tvFocDiscount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                                tvFocValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][2]))));
                                if (res[i][4].equals("")) {
                                    tvFocVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                                } else {
                                    tvFocVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                                }
                                tvFocSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][5]))));
                            }
//                        total = total + Double.valueOf(res[i][5]);
//
//                      tvTotalInvAmt.setText(String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total));
                        }

                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.salesSummaryPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(lastVisitDetailsSalesTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.lastVisitDetailsSalesPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
        else if (String.valueOf(tag).equals(salesSummaryTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.salesSummaryPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}