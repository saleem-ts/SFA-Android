package com.product.sfa.actionhistory.arcollection;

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
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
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
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FocTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.voidARKeys;
import static com.product.sfa.utils.volley.Constants.voidARTag;

public class ArCollectionHomeHistoryActivity extends AppCompact implements AHArCollectionListener, VoidListener,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, PrintMIP480.PrintCallBack,Rp4Printer.Rp4PrinterCallBack {

    ArrayList<ARCollectionHeaderDataModel> ARHeaderArrayList = new ArrayList<>();
    private RecyclerView rvCustomer;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNodata;
    RelativeLayout rl_title,rlBack;
    View albView;
    EditText etSearch;
    Spinner sectionSpinner;
    SpinnerAdapter spinnerAdapterSection;
    ArrayList<SpinnerDataModel> sectionList;
    ProgressBar progressBar;
    String CustomerID="",salno="",key1="",pass1="";
    private ArCollectionHomeHistoryAdapter ar_collection_Adapter;
    LanguageManager languageManager;
    String cus_id,transaction_id,fromPage;
    int indexValue;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    private static ArCollectionHomeHistoryActivity activity;
//445
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            ARCollectionHeaderTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            ARCollectionDetailTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            BankListTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ar_collection_home_history);
            intentValues();
            cast();
            initValuesToViews();

            initCustomerRecyclerView();
            //     getcustomerdata();
            listeners();
            setSpinnerSection();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    private void getcustomerdata() {

        ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();

        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
            ArrayList<ARCollectionHeaderDataModel> arArrayList = new ArrayList<>();
            ARHeaderArrayList.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderData(customerVisitStatusActivityList.get(i).getTransactionID()));
////            for ( int j = 0; j < arArrayList.size(); j++)
////            {
//                ARCollectionHeaderDataModel arArray = new ARCollectionHeaderDataModel();
//                arArray.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList.get(j).getCusID()));
//                arArray.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList.get(j).getCusID()));
//                arArray.setCreatedDate(arArrayList.get(j).getCreatedDate());
//                arArray.setpKey(arArrayList.get(j).getpKey());
//                arArray.setCusID(arArrayList.get(j).getCusID());
//                arArray.setPaymentMode(arArrayList.get(j).getPaymentMode());
//                arArray.setChequeNo(arArrayList.get(j).getChequeNo());
//                arArray.setBankName(arArrayList.get(j).getBankName());
//                arArray.setChequeDate(arArrayList.get(j).getChequeDate());
//                arArray.setTotalCollectedAmount(arArrayList.get(j).getTotalCollectedAmount());
//                arArray.setTransactionID(arArrayList.get(j).getTransactionID());
//                arArray.setComment(arArrayList.get(j).getComment());
//                ARHeaderArrayList.add(arArray);
//
////            }
        }
        ar_collection_Adapter.notifyDataSetChanged();

    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_ar_collection_home_history);
        etSearch = findViewById(R.id.tv_search_ar_collection_home_history);
        ivClear = findViewById(R.id.iv_clear_ar_collection_home_history);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        sectionList = new ArrayList<SpinnerDataModel>();
        sectionSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_collection_home_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(this);

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.AH_AR_Collection));
    }

    private void setSpinnerSection() {
        String[] sections = {getResources().getString(R.string.All),getResources().getString(R.string.Cash), getResources().getString(R.string.Cheque)};
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            sectionList.add(model);
        }
        spinnerAdapterSection = new SpinnerAdapter(ArCollectionHomeHistoryActivity.this, sectionList);
        sectionSpinner.setAdapter(spinnerAdapterSection);
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        ar_collection_Adapter = new ArCollectionHomeHistoryAdapter(this, ARHeaderArrayList);
        rvCustomer.setAdapter(ar_collection_Adapter);
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        ARHeaderArrayList.clear();
        ar_collection_Adapter.notifyDataSetChanged();
    }

    @Override
    protected void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(LBMAction,
                new IntentFilter("voidARBM"));

    }

    @Override
    protected void onDestroy() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(LBMAction);
        super.onDestroy();
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            sectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (sectionList.get(position).getName().equals(getResources().getString(R.string.All))) {
                        clearData();
    //                    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList1 = new ArrayList<>();
    //                    customerVisitStatusActivityList1.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());


                        //for (int i = 0; i < customerVisitStatusActivityList1.size(); i++) {

                            ArrayList<ARCollectionHeaderDataModel> arArrayList1 = new ArrayList<>();
                        if(fromPage.equals("ahHome")) {
                            arArrayList1.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderDataForAhHome());
                            for (int j = 0; j < arArrayList1.size(); j++) {
                                ARCollectionHeaderDataModel arArray1 = new ARCollectionHeaderDataModel();
                                if (languageManager.getLang().equals("en")) {
                                    arArray1.setBankName(BankListTableAdapter.getSingleBankName(arArrayList1.get(j).getBankID()));
                                    arArray1.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList1.get(j).getCusID()));
                                } else {
                                    arArray1.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList1.get(j).getBankID()));
                                    arArray1.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList1.get(j).getCusID()));
                                }
                                arArray1.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList1.get(j).getCusID()));
                                arArray1.setCreatedDate(arArrayList1.get(j).getCreatedDate());
                                arArray1.setpKey(arArrayList1.get(j).getpKey());
                                arArray1.setCusID(arArrayList1.get(j).getCusID());
                                arArray1.setBankID(arArrayList1.get(j).getBankID());
                                arArray1.setPaymentMode(arArrayList1.get(j).getPaymentMode());
                                arArray1.setChequeNo(arArrayList1.get(j).getChequeNo());
                                arArray1.setChequeDate(arArrayList1.get(j).getChequeDate());
                                arArray1.setTotalCollectedAmount(arArrayList1.get(j).getTotalCollectedAmount());
                                arArray1.setTransactionID(arArrayList1.get(j).getTransactionID());
                                arArray1.setComment(arArrayList1.get(j).getComment());
                                arArray1.setVoidFlag(arArrayList1.get(j).getVoidFlag());
                                arArray1.setStatus(arArrayList1.get(j).getStatus());
                                arArray1.setArCollectionID(arArrayList1.get(j).getArCollectionID());
                                arArray1.setPaymentModeSubType(arArrayList1.get(j).getPaymentModeSubType());
                                arArray1.setBaseAmt(arArrayList1.get(j).getBaseAmt());
                                arArray1.setSelectedCurrency(arArrayList1.get(j).getSelectedCurrency());
                                ARHeaderArrayList.add(arArray1);
                            }
                        }
                        else{
                            arArrayList1.addAll(ARCollectionHeaderTableAdapter.getAllArCollectionHeaderData(transaction_id));
                            for (int j = 0; j < arArrayList1.size(); j++) {
                                ARCollectionHeaderDataModel arArray1 = new ARCollectionHeaderDataModel();
                                if (languageManager.getLang().equals("en")) {
                                    arArray1.setBankName(BankListTableAdapter.getSingleBankName(arArrayList1.get(j).getBankID()));
                                    arArray1.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList1.get(j).getCusID()));
                                } else {
                                    arArray1.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList1.get(j).getBankID()));
                                    arArray1.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList1.get(j).getCusID()));
                                }
                                arArray1.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList1.get(j).getCusID()));
                                arArray1.setCreatedDate(arArrayList1.get(j).getCreatedDate());
                                arArray1.setpKey(arArrayList1.get(j).getpKey());
                                arArray1.setCusID(arArrayList1.get(j).getCusID());
                                arArray1.setBankID(arArrayList1.get(j).getBankID());
                                arArray1.setPaymentMode(arArrayList1.get(j).getPaymentMode());
                                arArray1.setChequeNo(arArrayList1.get(j).getChequeNo());
                                arArray1.setChequeDate(arArrayList1.get(j).getChequeDate());
                                arArray1.setTotalCollectedAmount(arArrayList1.get(j).getTotalCollectedAmount());
                                arArray1.setTransactionID(arArrayList1.get(j).getTransactionID());
                                arArray1.setComment(arArrayList1.get(j).getComment());
                                arArray1.setVoidFlag(arArrayList1.get(j).getVoidFlag());
                                arArray1.setStatus(arArrayList1.get(j).getStatus());
                                arArray1.setArCollectionID(arArrayList1.get(j).getArCollectionID());
                                arArray1.setPaymentModeSubType(arArrayList1.get(j).getPaymentModeSubType());
                                ARHeaderArrayList.add(arArray1);
                            }
                        }
                       // }
                        ar_collection_Adapter.notifyDataSetChanged();
                    } else if (sectionList.get(position).getName().equals(getResources().getString(R.string.Cash))) {
                        clearData();
                     //   ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList2 = new ArrayList<>();

                      //  customerVisitStatusActivityList2.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
                    //    for (int i = 0; i < customerVisitStatusActivityList2.size(); i++) {
                            ArrayList<ARCollectionHeaderDataModel> arArrayList2 = new ArrayList<>();
                            if (fromPage.equals("ahHome")){
                            arArrayList2.addAll(ARCollectionHeaderTableAdapter.getAllChequeDataforAhHome("C"));
                            for (int j = 0; j < arArrayList2.size(); j++) {
                                ARCollectionHeaderDataModel arArray2 = new ARCollectionHeaderDataModel();
                                if (languageManager.getLang().equals("en")) {
                                    arArray2.setBankName(BankListTableAdapter.getSingleBankName(arArrayList2.get(j).getBankID()));
                                    arArray2.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList2.get(j).getCusID()));
                                } else {
                                    arArray2.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList2.get(j).getBankID()));
                                    arArray2.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList2.get(j).getCusID()));
                                }
                                arArray2.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList2.get(j).getCusID()));
                                arArray2.setCreatedDate(arArrayList2.get(j).getCreatedDate());
                                arArray2.setpKey(arArrayList2.get(j).getpKey());
                                arArray2.setCusID(arArrayList2.get(j).getCusID());
                                arArray2.setBankID(arArrayList2.get(j).getBankID());
                                arArray2.setPaymentMode(arArrayList2.get(j).getPaymentMode());
                                arArray2.setChequeNo(arArrayList2.get(j).getChequeNo());
                                arArray2.setChequeDate(arArrayList2.get(j).getChequeDate());
                                arArray2.setTotalCollectedAmount(arArrayList2.get(j).getTotalCollectedAmount());
                                arArray2.setTransactionID(arArrayList2.get(j).getTransactionID());
                                arArray2.setComment(arArrayList2.get(j).getComment());
                                arArray2.setVoidFlag(arArrayList2.get(j).getVoidFlag());
                                arArray2.setStatus(arArrayList2.get(j).getStatus());
                                arArray2.setArCollectionID(arArrayList2.get(j).getArCollectionID());
                                arArray2.setPaymentModeSubType(arArrayList2.get(j).getPaymentModeSubType());
                                arArray2.setBaseAmt(arArrayList2.get(j).getBaseAmt());
                                ARHeaderArrayList.add(arArray2);
                            }
                            }
                            else{
                                arArrayList2.addAll(ARCollectionHeaderTableAdapter.getAllChequeData("C", transaction_id));
                                for (int j = 0; j < arArrayList2.size(); j++) {
                                    ARCollectionHeaderDataModel arArray2 = new ARCollectionHeaderDataModel();
                                    if (languageManager.getLang().equals("en")) {
                                        arArray2.setBankName(BankListTableAdapter.getSingleBankName(arArrayList2.get(j).getBankID()));
                                        arArray2.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList2.get(j).getCusID()));
                                    } else {
                                        arArray2.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList2.get(j).getBankID()));
                                        arArray2.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList2.get(j).getCusID()));
                                    }
                                    arArray2.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList2.get(j).getCusID()));
                                    arArray2.setCreatedDate(arArrayList2.get(j).getCreatedDate());
                                    arArray2.setpKey(arArrayList2.get(j).getpKey());
                                    arArray2.setCusID(arArrayList2.get(j).getCusID());
                                    arArray2.setBankID(arArrayList2.get(j).getBankID());
                                    arArray2.setPaymentMode(arArrayList2.get(j).getPaymentMode());
                                    arArray2.setChequeNo(arArrayList2.get(j).getChequeNo());
                                    arArray2.setChequeDate(arArrayList2.get(j).getChequeDate());
                                    arArray2.setTotalCollectedAmount(arArrayList2.get(j).getTotalCollectedAmount());
                                    arArray2.setTransactionID(arArrayList2.get(j).getTransactionID());
                                    arArray2.setComment(arArrayList2.get(j).getComment());
                                    arArray2.setVoidFlag(arArrayList2.get(j).getVoidFlag());
                                    arArray2.setStatus(arArrayList2.get(j).getStatus());
                                    arArray2.setArCollectionID(arArrayList2.get(j).getArCollectionID());
                                    arArray2.setPaymentModeSubType(arArrayList2.get(j).getPaymentModeSubType());
                                    arArray2.setBaseAmt(arArrayList2.get(j).getBaseAmt());

                                    ARHeaderArrayList.add(arArray2);
                                }
                            }
                  //      }
                        ar_collection_Adapter.notifyDataSetChanged();
                    } else if (sectionList.get(position).getName().equals(getResources().getString(R.string.Cheque))) {
                        clearData();
                    //    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList3 = new ArrayList<>();

                   //     customerVisitStatusActivityList3.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
                    //    for (int i = 0; i < customerVisitStatusActivityList3.size(); i++) {
                            ArrayList<ARCollectionHeaderDataModel> arArrayList3 = new ArrayList<>();
                            if (fromPage.equals("ahHome")){
                            arArrayList3.addAll(ARCollectionHeaderTableAdapter.getAllChequeDataforAhHome("CH"));
                            for (int j = 0; j < arArrayList3.size(); j++) {
                                ARCollectionHeaderDataModel arArray3 = new ARCollectionHeaderDataModel();
                                if (languageManager.getLang().equals("en")) {
                                    arArray3.setBankName(BankListTableAdapter.getSingleBankName(arArrayList3.get(j).getBankID()));
                                    arArray3.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList3.get(j).getCusID()));
                                } else {
                                    arArray3.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList3.get(j).getBankID()));
                                    arArray3.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList3.get(j).getCusID()));
                                }
                                arArray3.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList3.get(j).getCusID()));
                                arArray3.setCreatedDate(arArrayList3.get(j).getCreatedDate());
                                arArray3.setpKey(arArrayList3.get(j).getpKey());
                                arArray3.setCusID(arArrayList3.get(j).getCusID());
                                arArray3.setPaymentMode(arArrayList3.get(j).getPaymentMode());
                                arArray3.setChequeNo(arArrayList3.get(j).getChequeNo());
                                arArray3.setBankID(arArrayList3.get(j).getBankID());
                                arArray3.setChequeDate(arArrayList3.get(j).getChequeDate());
                                arArray3.setTotalCollectedAmount(arArrayList3.get(j).getTotalCollectedAmount());
                                arArray3.setTransactionID(arArrayList3.get(j).getTransactionID());
                                arArray3.setComment(arArrayList3.get(j).getComment());
                                arArray3.setVoidFlag(arArrayList3.get(j).getVoidFlag());
                                arArray3.setStatus(arArrayList3.get(j).getStatus());
                                arArray3.setArCollectionID(arArrayList3.get(j).getArCollectionID());
                                arArray3.setPaymentModeSubType(arArrayList3.get(j).getPaymentModeSubType());
                                arArray3.setBaseAmt(arArrayList3.get(j).getBaseAmt());
                                ARHeaderArrayList.add(arArray3);
                            }
                            }
                      //  }
                        else {
                                arArrayList3.addAll(ARCollectionHeaderTableAdapter.getAllChequeData("CH", transaction_id));
                                for (int j = 0; j < arArrayList3.size(); j++) {
                                    ARCollectionHeaderDataModel arArray3 = new ARCollectionHeaderDataModel();
                                    if (languageManager.getLang().equals("en")) {
                                        arArray3.setBankName(BankListTableAdapter.getSingleBankName(arArrayList3.get(j).getBankID()));
                                        arArray3.setCustomerName(CustomerTableAdapter.getSingleCustomerName(arArrayList3.get(j).getCusID()));
                                    } else {
                                        arArray3.setBankName(BankListTableAdapter.getSingleBankNameArabic(arArrayList3.get(j).getBankID()));
                                        arArray3.setCustomerName(CustomerTableAdapter.getSingleCustomerNameArabic(arArrayList3.get(j).getCusID()));
                                    }
                                    arArray3.setCustomerCode(CustomerTableAdapter.getSingleCustomerCode(arArrayList3.get(j).getCusID()));
                                    arArray3.setCreatedDate(arArrayList3.get(j).getCreatedDate());
                                    arArray3.setpKey(arArrayList3.get(j).getpKey());
                                    arArray3.setCusID(arArrayList3.get(j).getCusID());
                                    arArray3.setPaymentMode(arArrayList3.get(j).getPaymentMode());
                                    arArray3.setChequeNo(arArrayList3.get(j).getChequeNo());
                                    arArray3.setBankID(arArrayList3.get(j).getBankID());
                                    arArray3.setChequeDate(arArrayList3.get(j).getChequeDate());
                                    arArray3.setTotalCollectedAmount(arArrayList3.get(j).getTotalCollectedAmount());
                                    arArray3.setTransactionID(arArrayList3.get(j).getTransactionID());
                                    arArray3.setComment(arArrayList3.get(j).getComment());
                                    arArray3.setVoidFlag(arArrayList3.get(j).getVoidFlag());
                                    arArray3.setStatus(arArrayList3.get(j).getStatus());
                                    arArray3.setArCollectionID(arArrayList3.get(j).getArCollectionID());
                                    arArray3.setPaymentModeSubType(arArrayList3.get(j).getPaymentModeSubType());
                                    ARHeaderArrayList.add(arArray3);
                                }
                            }
                        ar_collection_Adapter.notifyDataSetChanged();
                    }

                    if (ARHeaderArrayList.size() > 0) {
                        tvNodata.setVisibility(View.GONE);
                    } else {
                        tvNodata.setVisibility(View.VISIBLE);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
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
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        ar_collection_Adapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        ar_collection_Adapter.updateList(ARHeaderArrayList);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public ArrayList<ARCollectionHeaderDataModel> filter(String searchKey) {
        ArrayList<ARCollectionHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < ARHeaderArrayList.size(); i++) {
            ARCollectionHeaderDataModel model = ARHeaderArrayList.get(i);
            if (model.getCustomerName().toLowerCase().contains(searchKey) || model.getCustomerCode().toLowerCase().contains(searchKey) || model.getTransactionID().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void viewPdfArCollection(int Pos, String arNo) {
        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
            Intent intent = new Intent(ArCollectionHomeHistoryActivity.this, PdfCreatorActivity.class);
            intent.putExtra("pkey", String.valueOf(ARHeaderArrayList.get(Pos).getpKey()));
            intent.putExtra("custid", ARHeaderArrayList.get(Pos).getCusID());
            intent.putExtra("pageFlag", "ar");
            startActivity(intent);
        }
        else{
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
            if (printerlist.size() == 1) {
                String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus(String.valueOf(ARHeaderArrayList.get(Pos).getpKey()));
                if (printerlist.get(0).getPrinterModel().equals("6824")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                    progressBar.show();
                    PrintMIP480 print = new PrintMIP480(ArCollectionHomeHistoryActivity.this, String.valueOf(ARHeaderArrayList.get(Pos).getpKey()),  ARHeaderArrayList.get(Pos).getCusID(), ArCollectionHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport",printerlist.get(0).getPrinterModel());
                    print.printData();
                }
                else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                    progressBar.show();
                    PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(ArCollectionHomeHistoryActivity.this, String.valueOf(ARHeaderArrayList.get(Pos).getpKey()),  ARHeaderArrayList.get(Pos).getCusID(), ArCollectionHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport",printerlist.get(0).getPrinterModel());
                    print.printData();
                }
                else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                    progressBar.show();
                    String macAdd = printerlist.get(0).getMacID();
                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                    Rp4Printer printer = new Rp4Printer(ArCollectionHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(ARHeaderArrayList.get(Pos).getpKey()), ARHeaderArrayList.get(Pos).getCusID(), dupl_status);
                    printer.print();
                }
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                        getResources().getString(R.string.ok), "", "", null);

            }
        }

    }

    @Override
    public void delete(int pos) {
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
        }else {
            indexValue = pos;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"),Context.RECEIVER_NOT_EXPORTED);
            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"));

//                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));
            }
//            registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"));
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(ArCollectionHomeHistoryActivity.this, "arCollectionAH", ArCollectionHomeHistoryActivity.activity);
                dataSynchronizing.callAllOfflineData();


            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("arCollectionAH")) {
                unregisterReceiver(broadcast_reciever);
               // int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(ARHeaderArrayList.get(indexValue).getCreatedDate()),
                //        ARHeaderArrayList.get(indexValue).getCusID());
                int count=0;

                CustomerID=ARHeaderArrayList.get(indexValue).getCusID();
               // String isexists=InvoiceHeaderTableAdapter.isdataexistwithcustomer(CustomerID);
                if (count == 0) {
//                    if (ARHeaderArrayList.get(indexValue).getStatus().equals("1")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(indexValue));
//                    } else {
//                        showAlertDialog("", getResources().getString(R.string.The_AR_transaction_not_found_please_check_whether_the_AR_is_synced_or_not),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
                }
                else
                {
                    //if(isexists.equals("1")) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
                                getResources().getString(R.string.ok), "", "", "");
                   // }
                   // else
                   // {
                   //     showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                   //             getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(indexValue));
                   // }
                }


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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(CustomerID);
                if(cusData.getCus_enforce_void().equals("Y")) {
                    if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                        sendahvoidApprovalPhp(Integer.parseInt((String) supplementaryValues));
                    }else {
                        VoidDialogFragment voidDialog = new VoidDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", CustomerID);
                        bundle.putString("feature_name", "Void");
                        bundle.putString("index", (String) supplementaryValues);
                        voidDialog.setArguments(bundle);
                        voidDialog.show(getSupportFragmentManager(), "Void");
                        return;
                    }

                }
                else {
                    callVoidPhp(Integer.parseInt((String) supplementaryValues));
                }
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }

    private void sendahvoidApprovalPhp(int indx) {

        try{
            salno = ARHeaderArrayList.get(indx).getArCollectionID();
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
                        .setValues(new String[]{ARHeaderArrayList.get(indx).getArCollectionID(),StartEndDayProcessSharedPref.getUdpId(),"AR",LoginSharedPref.getUsrId(),cus_id,LoginSharedPref.getRotCompanyCode()})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
                    .setUrl(URL + Constants.voidARPHP)
                    .setKeys(voidARKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            ARHeaderArrayList.get(pos).getArCollectionID(),"","",
                            getString(R.string.datakey)
                    })
                    .setTag(voidARTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidARTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidARJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (Integer.parseInt(res[0][0]) > 0) {
                  //      ARCollectionTableMasterAdapter.getUpdateInvoiceAmt(String.valueOf(ARHeaderArrayList.get(sup).getpKey()));
                        ARHeaderArrayList.get(sup).setVoidFlag("1");
                        ar_collection_Adapter.notifyItemChanged(sup);
                        voidInLocalDBAr(String.valueOf(ARHeaderArrayList.get(sup).getpKey()),key1,pass1);


                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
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
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case voidARTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            break;
            case InsAHVoidTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            break;
        }
    }

//    public void voidInLocalDBAr(String headid) {
//        ArrayList<ARCollectionDetailDataModel> model = ARCollectionDetailTableAdapter.getAllArCollectionDetailData(headid);
//        for (int i = 0; i < model.size(); i++) {
//            if (Double.parseDouble(model.get(i).getAllocatedAmt()) > 0.00) {
//                String invBal = ARCollectionTableMasterAdapter.getSingleInvoiceAmt(model.get(i).getInvId(), model.get(i).getCusID());
//                double total = Double.parseDouble(model.get(i).getAllocatedAmt()) + Double.parseDouble(invBal);
//                ARCollectionTableMasterAdapter.updateARCollectionBalanceAmount(model.get(i).getInvId(),
//                        model.get(i).getCusID(), String.valueOf(total));
//
//            }
//        }
//
//
//    }

    public void voidInLocalDBAr(String headid,String key,String pass){
/*
        ArrayList<ARCollectionDetailDataModel> arList = new ArrayList<>(ARCollectionDetailTableAdapter.getAllArCollectionDetailData(headid));
         ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>( ARCollectionTableMasterAdapter.getARMasterData(arList.get(0).getCusID()));
        for (int i = 0; i < masterList.size(); i++) {
            for (int j = 0; j < arList.size(); j++) {
                if (masterList.get(i).getInvId().equals(arList.get(j).getInvId())) {
                    Double masterBal = Double.parseDouble(masterList.get(i).getInvBalance());
                    Double detailBal = Double.parseDouble(arList.get(i).getAllocatedAmt());
                    Double revertedBal = masterBal + detailBal;
                    masterList.get(i).setInvBalance(String.format(Locale.US,"%"+StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(String.valueOf(revertedBal))));
                    long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterList.get(i).getInvId(), masterList.get(i).getInvBalance(),detailBal,"paymode");
                }
                String amount=ARCollectionHeaderTableAdapter.getCollectedCashAmount(Integer.parseInt(headid));
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(arList.get(0).getCusID());
                double usedcreditlimit=Double.parseDouble(cusData.getRcs_UsedCreditLimit());
                double finalamount=usedcreditlimit+Double.parseDouble(amount);
                CustomerTableAdapter.updateUsedCreditLimit(arList.get(0).getCusID(), String.valueOf(finalamount));
                ARCollectionHeaderTableAdapter.updatevoidflag(Integer.parseInt(headid),key,pass);
            }
        }

*/      try{
            ArrayList<ARCollectionDetailDataModel> arList = new ArrayList<>(ARCollectionDetailTableAdapter.getAllArCollectionDetailData(headid));
            String PaymentMode=ARCollectionHeaderTableAdapter.getPaymentModeFormCollectionHeader(Integer.parseInt(headid));
            masterListWithAllStatus.clear();
            masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(arList.get(0).getCusID());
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
                        if (masterListWithAllStatus.get(i).getStatus().equals("1"))
                        {
                            revertedBal = masterBal;
                        }
                        else {
                            revertedBal = masterBal + detailBal;
                        }
                        masterListWithAllStatus.get(i).setInvBalance(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(String.valueOf(revertedBal))));
                        //long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvId(), masterListWithAllStatus.get(i).getInvBalance());
                        //long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvId(), String.valueOf(revertedBal), detailBal,PaymentMode);
                        long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvNumber(), String.valueOf(revertedBal), detailBal,PaymentMode);

                        Loggable.d("Reverted master row pKey: " + masterListWithAllStatus.get(i).getpKey() + ", no.of row updated: " + row);
                    }
                }
            }

            String amount=ARCollectionHeaderTableAdapter.getCollectedCashAmount(Integer.parseInt(headid));
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(arList.get(0).getCusID());
            double usedcreditlimit=Double.parseDouble(cusData.getRcs_UsedCreditLimit());
            double finalamount=usedcreditlimit+Double.parseDouble(amount);
            CustomerTableAdapter.updateUsedCreditLimit(arList.get(0).getCusID(), String.valueOf(finalamount));
            ARCollectionHeaderTableAdapter.updatevoidflag(Integer.parseInt(headid),key,pass);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    private BroadcastReceiver LBMAction = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
           int pos = Integer.parseInt(intent.getStringExtra("pos"));
            ARHeaderArrayList.get(pos).setVoidFlag("1");
            ar_collection_Adapter.notifyItemChanged(pos);
        }
    };


    @Override
    public void callVoidPhpNew(int pos,String key,String pass) {
        try{
            key1=key;
            pass1=pass;
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidARPHP)
                    .setKeys(voidARKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            ARHeaderArrayList.get(pos).getArCollectionID(),key1,pass1,
                            getString(R.string.datakey)
                    })
                    .setTag(voidARTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void callback(String salno, String index) {
        int sup=Integer.parseInt(index);
            //      ARCollectionTableMasterAdapter.getUpdateInvoiceAmt(String.valueOf(ARHeaderArrayList.get(sup).getpKey()));
            ARHeaderArrayList.get(sup).setVoidFlag("1");
            ar_collection_Adapter.notifyItemChanged(Integer.parseInt(index));
            voidInLocalDBAr(String.valueOf(ARHeaderArrayList.get(sup).getpKey()),key1,pass1);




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
                //        "", "", "");
                Intent intent = new Intent(ArCollectionHomeHistoryActivity.this, BluetoothDevicesListActivity.class);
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
}