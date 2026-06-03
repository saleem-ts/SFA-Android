package com.product.sfa.customer.customeroperation.arcollection;

import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ArCollectionDetailActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionTabletTempAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyModel;
import com.product.sfa.utils.sqlite.adapter.master.CurrencyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARRequestsKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARTag;

import org.checkerframework.checker.nullness.qual.NonNull;

public class ArCollectionDashboardActivity extends AppCompact implements ArCollectionListener,
        CustomAlertDialog.OnAlertButtonClickListeners, PrintMIP480.PrintCallBack, Rp4Printer.Rp4PrinterCallBack,CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    private ArrayList<ArCollectionHomeArrayList> ar_list = new ArrayList<>();

    private RecyclerView rvArCollectionList;
    ImageView ivBack, iv_menu, iv_customer_menu;
    TextView tvActivityTitle, tvAddNew, tvArCount,tvArAmount,tvAmount, tvCustomerCode, tvCustomerName;
    RelativeLayout rl_title, relAddNewCollection,rlBack, rl_customer_info;
    View albView,viewPopUp;
    private ArrayList<ArCollectionMasterModel> masterList1 = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList2 = new ArrayList<>();
    Animation fadeInAnimation;
    private String customer_id, transaction_id, totalAmt,key="",pass="";
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    private ArrayList<ARCollectionHeaderDataModel> collectedData;
    private static ArCollectionHomeActivity activity;
    private LogFile logFile;
    CustomerDataModel cusData;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    ProgressBar progressBar;
    private ArCollectionHomeNewAdapter arAdapter;
    LanguageManager languageManager;
    LinearLayout llAddNew, ll_download_outstanding;

    String[] arNumber = {"M1245853","M1245854","M1245855","M1245856"};
    String[] arDate = {"21 Feb 2021","21 Feb 2021","21 Feb 2021","21 Feb 2021"};
    String[] arTime = {"10.30 AM","10.30 AM","10.30 AM","10.30 AM"};
    String[] totalAmount = {"3000.00","1500.00","5500.00","5000.00"};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_ar_collection_dashboard);
            ARCollectionTabletTempAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            ARCollectionDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CustomerTransactionMasterTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            RouteTableAdapter.init(this);
            CurrencyTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            listeners();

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
        try {
            super.onResume();
            getCustomerARDataFromDB(customer_id);
            getArCollectedData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@org.checkerframework.checker.nullness.qual.NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);

    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void getArCollectedData() {
        try {
            clearData();
            collectedData = ARCollectionHeaderTableAdapter.getAllArCollectionHeaderData(transaction_id, customer_id);
            double total = 0.0;
            String amt;
            for (int i = 0; i < collectedData.size(); i++) {
                ArCollectionHomeArrayList model = new ArCollectionHomeArrayList();
                CurrencyModel currencyData;


                amt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(collectedData.get(i).getTotalCollectedAmount()));
                //   model.setArNumber(collectedData.get(i).getArCollectionID() + " - "+ StartEndDayProcessSharedPref.getCurrency()+" " + amt);
//            model.setArNumber(collectedData.get(i).getArCollectionID() + " - "+ StartEndDayProcessSharedPref.getCurrency()+" " );
                if (collectedData.get(i).getSelectedCurrency().equals("")) {
                    model.setArNumber(collectedData.get(i).getArCollectionID() + " - " + LoginSharedPref.getBaseCurrency() + " ");
                    currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(LoginSharedPref.getBaseCurrency());

                } else {
                    model.setArNumber(collectedData.get(i).getArCollectionID() + " - " + collectedData.get(i).getSelectedCurrency() + " ");
                    currencyData = CurrencyTableAdapter.getSingleCurrencyDetails(collectedData.get(i).getSelectedCurrency());

                }
                model.setTotalAmount(amt);
                model.setDecimalCount(currencyData.getDecimalPlaces());
                model.setStatus(collectedData.get(i).getStatus());
                model.setpKey(collectedData.get(i).getpKey());
                model.setVoidFlag(collectedData.get(i).getVoidFlag());
                model.setCreateddate(collectedData.get(i).getCreatedDate());
                model.setBankName(collectedData.get(i).getBankName());
                model.setChequeNo(collectedData.get(i).getChequeNo());
                model.setChequeDate(collectedData.get(i).getChequeDate());
                model.setPaymentMode(collectedData.get(i).getPaymentMode());
                model.setComment(collectedData.get(i).getComment());
//            model.setCustomerCode(collectedData.get(i).getCustomerCode());
                model.setTransactionId(collectedData.get(i).getTransactionID());
                model.setTotalCollectedAmount(collectedData.get(i).getTotalCollectedAmount());
                model.setCreateddate(collectedData.get(i).getCreatedDate());
                model.setPaymentModeSubType(collectedData.get(i).getCashSubType());
                model.setStatus(collectedData.get(i).getStatus());
                model.setBaseamount(collectedData.get(i).getBaseAmt());
//            model.setDecimalCount(AppConfigurationTableAdapter.getDecimalCount());
//            model.setCurrency(AppConfigurationTableAdapter.getCurrency());
                DateTimeModel dateModel = new DateTimeModel();
                String date = collectedData.get(i).getCreatedDate();
                dateModel.setValue(date);
                dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateModel.setToFormat(DateTimeModel.DD_MMM_YYYY);
                String dateNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                model.setArDate(dateNewFormat);
                DateTimeModel timeModel = new DateTimeModel();
                timeModel.setValue(collectedData.get(i).getCreatedDate());
                timeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                timeModel.setToFormat(DateTimeModel.HH_MM_A_1);
                String mode = collectedData.get(i).getPaymentMode();
                if (collectedData.get(i).getPaymentMode().equals("C")) {
                    model.setArTime(DateTimeUtils.parseTwoDateFormats(timeModel) + " | " + getResources().getString(R.string.cash) + "-" + collectedData.get(i).getCashSubType());
                } else {
                    model.setArTime(DateTimeUtils.parseTwoDateFormats(timeModel) + " | " + getResources().getString(R.string.cheque));
                }

                double collectedAmt = Double.parseDouble(collectedData.get(i).getTotalCollectedAmount());
                total = total + collectedAmt;
                model.setSelectedCurrency(collectedData.get(i).getSelectedCurrency());
                ar_list.add(model);
            }
            tvArAmount.setText(String.format(Locale.US, "%,.2f", total));
//            totalAmt = String.format("%"+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total);
            totalAmt = String.format(Locale.US, "%.2f", total);

            tvArCount.setText(String.valueOf(ar_list.size()));
            arAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }



    //    private void getcustomerdata() {
//
//        ar_list.clear();
//        for (int i = 0; i < arNumber.length; i++) {
//            ArCollectionHomeArrayList model = new ArCollectionHomeArrayList();
//            model.setArNumber(arNumber[i]);
//            model.setArDate(arDate[i]);
//            model.setArTime(arTime[i]);
//            model.setTotalAmount(totalAmount[i]);
//
//            ar_list.add(model);
//
//        }
//        arAdapter.notifyDataSetChanged();
//
//    }
    private void getCustomerARDataFromDB(String cusID) {
        try {
            masterList.clear();
            masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void clearData() {
        ar_list.clear();
        arAdapter.notifyDataSetChanged();
    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_title);
            iv_menu = findViewById(R.id.iv_menu);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvAddNew = findViewById(R.id.tv_add_new_order_request_home);
            rl_title = albView.findViewById(R.id.rl_title);
            tvArCount = findViewById(R.id.tv_ar_collection_count_ar_collection_home);
            tvArAmount = findViewById(R.id.tv_collected_total_ar_collection_home);
            relAddNewCollection = findViewById(R.id.rl_add_ar_collection_home);

            llAddNew = findViewById(R.id.ll_add_new);
            ll_download_outstanding = findViewById(R.id.ll_download_outstanding);
            iv_customer_menu = findViewById(R.id.iv_customer_menu);
            tvCustomerCode = findViewById(R.id.tv_customer_code);
            tvCustomerName = findViewById(R.id.tv_customer_name);
            rl_customer_info = findViewById(R.id.rl_customer_info);
            
            progressBar = new ProgressBar(this);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            logFile = new LogFile(this);
            languageManager = new LanguageManager(this);

            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        iv_menu.setVisibility(View.GONE); // Hide old app bar menu, mapped to iv_customer_menu now
        String name;
        if (languageManager.getLang().equals("en")) {
            name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("2");

        }
        else {
            name = CustomerTransactionMasterTableAdapter.getTRN_Arabic_NameFromId("2");

        }
        tvActivityTitle.setText(name);

        try {
            if (languageManager.getLang().equals("en")) {
                tvCustomerCode.setText(CustomerTableAdapter.getCustomerCode(customer_id));
                tvCustomerName.setText(CustomerTableAdapter.getCustomerName(customer_id));
            } else {
                tvCustomerCode.setText(CustomerTableAdapter.getCustomerCode(customer_id));
                tvCustomerName.setText(CustomerTableAdapter.getSingleCustomerNameArabic(customer_id));
            }

        } catch (Exception e) {
            e.printStackTrace();
            tvCustomerCode.setText(customer_id);
            tvCustomerName.setText("");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvArCollectionList = findViewById(R.id.rv_add_ar_collection_home);
            setCustomerLayoutManager();
            arAdapter = new ArCollectionHomeNewAdapter(this, ar_list, customer_id);
            rvArCollectionList.setAdapter(arAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void setCustomerLayoutManager() {
        rvArCollectionList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });

            iv_customer_menu.setOnClickListener(v -> {
                if(ll_download_outstanding.getVisibility() == View.VISIBLE) {
                    ll_download_outstanding.setVisibility(View.GONE);
                    rl_customer_info.setBackgroundResource(0);
                } else {
                    ll_download_outstanding.setVisibility(View.VISIBLE);
                    rl_customer_info.setBackgroundResource(R.drawable.bg_customer_info_expanded);
                }
            });

            ll_download_outstanding.setOnClickListener(v -> {
                ll_download_outstanding.setVisibility(View.GONE);
                rl_customer_info.setBackgroundResource(0);
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    masterList1.clear();
                    masterList1 = ARCollectionTabletTempAdapter.getARMasterDataDB(customer_id);
                    float invoiceCount = InvoiceHeaderTableAdapter.getInvoiceCount(transaction_id);
                    float arCount = ARCollectionHeaderTableAdapter.getARCount(transaction_id);
                    float OrderCount = NewCollectionHeaderTableAdapter.getCollectionCountCusOptn(transaction_id);
                    float advPaymentCount = AdvancePaymentHeaderTableAdapter.getDoneCount(transaction_id);
                    if (invoiceCount > 0 || arCount > 0 || OrderCount > 0 || advPaymentCount > 0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_done_some_transactions_on_these_visit), getResources().getString(R.string.ok), "", "downloados", "");
                    } else if (masterList1.size() > 0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_manually_allocated), getResources().getString(R.string.ok), "", "downloados", "");
                    } else {
                        getDownloadedData();
                    }
                }
            });
            llAddNew.setOnClickListener(v -> {
                llAddNew.startAnimation(fadeInAnimation);

                ARCollectionTabletTempAdapter.delete();
                String arseqnew = RouteTableAdapter.GetNextArSequence();
                if (Integer.parseInt(arseqnew) == 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Sequence_no_error),
                            getResources().getString(R.string.ok), "", "sequence_error", null);
                } else {
                    LoginSharedPref.setArChecked("N");
                    Intent intent = new Intent(ArCollectionDashboardActivity.this, com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ArCollectionDetailNewActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    startActivity(intent);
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

    private void getDownloadedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            if(!progressBar.isShowing()) {

                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCustomerRouteWiseARPHP)
                    .setTag(GetCustomerRouteWiseARTag)
                    .setListener(this)
                    .setKeys(GetCustomerRouteWiseARRequestsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void deleteArCollection(int Pos, String arNo) {
        showAlertDialog(arNo, getResources().getString(R.string.Do_you_want_to_delete),  getResources().getString(R.string.yes),  getResources().getString(R.string.no), "delete", Pos);


    }

    @Override
    public void viewPdfArCollection(int Pos, String arNo) {
        try {
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(ArCollectionDashboardActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", String.valueOf(ar_list.get(Pos).getpKey()));
                intent.putExtra("custid", customer_id);
                intent.putExtra("pageFlag", "ar");
                startActivity(intent);
            } else {

                DateTimeModel model = new DateTimeModel();
                model.setValue(ar_list.get(Pos).getCreateddate());
                //2024-03-31-22-26-18-915
                model.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                model.setToFormat(DateTimeModel.DD_MM_YYYY_2);
                String parsedDate = DateTimeUtils.parseTwoDateFormats(model);


                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus(String.valueOf(ar_list.get(Pos).getpKey()));

                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                        progressBar.show();
                        PrintMIP480 print = new PrintMIP480(ArCollectionDashboardActivity.this, String.valueOf(ar_list.get(Pos).getpKey()), customer_id, ArCollectionDashboardActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport", printerlist.get(0).getPrinterModel());
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                        progressBar.show();
                        PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(ArCollectionDashboardActivity.this, String.valueOf(ar_list.get(Pos).getpKey()), customer_id, ArCollectionDashboardActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport", printerlist.get(0).getPrinterModel());
                        print.printData();
                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                        progressBar.setCancelable(false);
                        progressBar.setTitle("");
                        progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                        progressBar.show();
                        String macAdd = printerlist.get(0).getMacID();
                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                        Rp4Printer printer = new Rp4Printer(ArCollectionDashboardActivity.this, path, macAdd, "ar", String.valueOf(ar_list.get(Pos).getpKey()), customer_id, dupl_status);
                        printer.print();
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                            getResources().getString(R.string.ok), "", "", null);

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

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {

            if (String.valueOf(tag).equals("downloados")) {
                return;
            }
            if (String.valueOf(tag).equals("downloados_finish")) {
                return;
            }

            if (String.valueOf(tag).equals("sequence_error")) {
                return;
            }
            if (String.valueOf(tag).equals("delete")) {
                int pos = (int) supplementaryValues;
                int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(ar_list.get(pos).getCreateddate()),
                        customer_id);
                //CustomerID=ar_list.get(pos).getCusID();
//                if (count == 0) {
                ArrayList<ARCollectionDetailDataModel> arList = new ArrayList<>(ARCollectionDetailTableAdapter.getAllArCollectionDetailData(String.valueOf(ar_list.get(pos).getpKey())));
                String PaymentMode = ARCollectionHeaderTableAdapter.getPaymentModeFormCollectionHeader(ar_list.get(pos).getpKey());
                masterListWithAllStatus.clear();
                masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(customer_id);
                for (int i = 0; i < masterListWithAllStatus.size(); i++) {
                    for (int j = 0; j < arList.size(); j++) {
                        if (masterListWithAllStatus.get(i).getInvId().equals(arList.get(j).getInvId())) {
                            Loggable.d("Match Found, Master: " + masterListWithAllStatus.get(i).getInvId() + "Pos: " + i + "DetailTb: " + arList.get(j).getInvId() + " Pos:" + j);
                            Double masterBal = 0.00;
                            masterBal = Double.parseDouble(masterListWithAllStatus.get(i).getInvBalance());
//                        if(masterListWithAllStatus.get(i).getStatus().equals("1"))
//                        {
//                            masterBal url= Double.parseDouble(masterListWithAllStatus.get(i).getInvBalance());
//                        }
//                        else {

                            //                       }
                            Double detailBal = Double.parseDouble(arList.get(j).getAllocatedAmt());
                            Double revertedBal = 0.00;
                            if (masterListWithAllStatus.get(i).getStatus().equals("1")) {
                                revertedBal = masterBal;
                            } else {
                                revertedBal = masterBal + detailBal;
                            }
                            masterListWithAllStatus.get(i).setInvBalance(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(String.valueOf(revertedBal))));
                            //long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvId(), masterListWithAllStatus.get(i).getInvBalance());
                            //long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvId(), String.valueOf(revertedBal), detailBal,PaymentMode);
                            long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvNumber(), String.valueOf(revertedBal), detailBal, PaymentMode);

                            Loggable.d("Reverted master row pKey: " + masterListWithAllStatus.get(i).getpKey() + ", no.of row updated: " + row);
                        }
                    }
                }
//            ARCollectionDetailTableAdapter.deleteArCollectionDetailWithHeaderID(String.valueOf(ar_list.get(pos).getpKey()));
                String amount = ARCollectionHeaderTableAdapter.getCollectedCashAmount(ar_list.get(pos).getpKey());
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                double usedcreditlimit = Double.parseDouble(cusData.getRcs_UsedCreditLimit());
                double finalamount = usedcreditlimit + Double.parseDouble(amount);
                CustomerTableAdapter.updateUsedCreditLimit(customer_id, String.valueOf(finalamount));
                //ARCollectionHeaderTableAdapter.deleteArCollection(ar_list.get(pos).getpKey());
                ARCollectionHeaderTableAdapter.updatevoidflag(ar_list.get(pos).getpKey(), key, pass);


                if (logFile != null) {
                    logFile.generateHeadLineLog("ArCollection data(Void)");
                    logFile.generateKeyValueLog("pkey", String.valueOf(ar_list.get(pos).getpKey()));
                    logFile.generateKeyValueLog("TransactionID", transaction_id);
                    logFile.generateKeyValueLog("CustomerID", customer_id);
                    logFile.generateKeyValueLog("Status", "Deleted");
                }
                getArCollectedData();

//                } else {
//                    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                            getResources().getString(R.string.ok), "", "", "");
//                }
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
                Intent intent = new Intent(ArCollectionDashboardActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "ARReport");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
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

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "", "");
            }
        });
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetCustomerRouteWiseARTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        try {
                            ARCollectionTableMasterAdapter.DeleteARCollectionDataByCusID(customer_id);
                            masterList2.clear();
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerRouteWiseARJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                ArCollectionMasterModel model = new ArCollectionMasterModel();
                                if (res[i][0].equals("O")) {
                                    model.setInvIdNew((res[i][0] + i));
                                } else
                                    model.setInvIdNew(res[i][0]);
                                model.setInvId(res[i][0]);
                                model.setInvNumber(res[i][1]);
                                model.setDate(res[i][2]);
                                model.setInvTotalAmt(res[i][3]);
                                model.setInvBalance(res[i][4]);
                                model.setCusID(res[i][5]);
                                model.setPdcAmount(res[i][7]);
                                masterList2.add(model);
//                        masterListWithAllStatus.add(model);
                                ARCollectionTableMasterAdapter.insertArCollectionDataByCustomer(model, i + 1);
                            }


                            progressBar.dismiss();
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Outstanding_updated_successfully), getResources().getString(R.string.ok), "", "downloados_finish", null);
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetCustomerRouteWiseARPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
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

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.GetCustomerRouteWiseARTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetCustomerRouteWiseARPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
    }
}
