package com.product.sfa.actionhistory.advpayment;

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

import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BankListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.voidAdvPaymentKeys;
import static com.product.sfa.utils.volley.Constants.voidAdvPaymentTag;

public class AdvPaymentHomeHistoryActivity extends AppCompact implements AHAdvPaymentListener, VoidListener,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,Print.PrintCallBack,Rp4Printer.Rp4PrinterCallBack {

    ArrayList<AdvPaymentHeaderDataModel> APHeaderArrayList = new ArrayList<>();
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
    LanguageManager languageManager;
    String cus_id,transaction_id,key1="",pass1="", fromPage;
    int indexValue;
    private AdvPaymentHomeHistoryAdapter adv_payment_Adapter;
    private static AdvPaymentHomeHistoryActivity activity;
    String CustomerID="",salno="";
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            CustomerVisitStatusTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        LocalBroadcastManager.getInstance(this).registerReceiver(LBMAction,
                new IntentFilter("voidAPBM"));

    }

    @Override
    protected void onDestroy() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(LBMAction);
        super.onDestroy();
    }



    private void intentValues() {
        if (getIntent().hasExtra("transaction_id")) {
            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_ar_collection_home_history);
        etSearch = findViewById(R.id.tv_search_ar_collection_home_history);
        ivClear = findViewById(R.id.iv_clear_ar_collection_home_history);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        sectionList = new ArrayList<SpinnerDataModel>();
        sectionSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_collection_home_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(this);

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.AH_Advance_Payment));
    }

    private void setSpinnerSection() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.Cash), getResources().getString(R.string.Cheque)};
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            sectionList.add(model);
        }
        spinnerAdapterSection = new SpinnerAdapter(AdvPaymentHomeHistoryActivity.this, sectionList);
        sectionSpinner.setAdapter(spinnerAdapterSection);
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        adv_payment_Adapter = new AdvPaymentHomeHistoryAdapter(this, APHeaderArrayList,cus_id);
        rvCustomer.setAdapter(adv_payment_Adapter);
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
        APHeaderArrayList.clear();
        adv_payment_Adapter.notifyDataSetChanged();
    }



    private void listeners() {
        try{rlBack.setOnClickListener(view -> {
            finish();
        });
            sectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    if (sectionList.get(position).getName().equals(getResources().getString(R.string.All))) {
                        clearData();
                        //   ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList1 = new ArrayList<>();
                        //   customerVisitStatusActivityList1.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());

                        //     for (int i = 0; i < customerVisitStatusActivityList1.size(); i++) {
                        ArrayList<AdvPaymentHeaderDataModel> arArrayList1 = new ArrayList<>();
                        if (fromPage.equals("ahHome")){
                            arArrayList1.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvancePaymentHeaderDataForAhHome());
                            for (int j = 0; j < arArrayList1.size(); j++) {
                                AdvPaymentHeaderDataModel arArray1 = new AdvPaymentHeaderDataModel();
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
                                arArray1.setPaymentMode(arArrayList1.get(j).getPaymentMode());
                                arArray1.setChequeNo(arArrayList1.get(j).getChequeNo());
                                arArray1.setBankID(arArrayList1.get(j).getBankID());
                                arArray1.setChequeDate(arArrayList1.get(j).getChequeDate());
                                arArray1.setTotalCollectedAmount(arArrayList1.get(j).getTotalCollectedAmount());
                                arArray1.setTransactionID(arArrayList1.get(j).getTransactionID());
                                arArray1.setComment(arArrayList1.get(j).getComment());
                                arArray1.setVoidFlag(arArrayList1.get(j).getVoidFlag());
                                arArray1.setStatus(arArrayList1.get(j).getStatus());
                                arArray1.setAdvPaymentID(arArrayList1.get(j).getAdvPaymentID());
                                arArray1.setPaymentModeSub(arArrayList1.get(j).getPaymentModeSub());
                                APHeaderArrayList.add(arArray1);
                            }
                        }
                        else {
                            arArrayList1.addAll(AdvancePaymentHeaderTableAdapter.getAllAdvPaymentHeaderData(transaction_id));
                            for (int j = 0; j < arArrayList1.size(); j++) {
                                AdvPaymentHeaderDataModel arArray1 = new AdvPaymentHeaderDataModel();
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
                                arArray1.setPaymentMode(arArrayList1.get(j).getPaymentMode());
                                arArray1.setChequeNo(arArrayList1.get(j).getChequeNo());
                                arArray1.setBankID(arArrayList1.get(j).getBankID());
                                arArray1.setChequeDate(arArrayList1.get(j).getChequeDate());
                                arArray1.setTotalCollectedAmount(arArrayList1.get(j).getTotalCollectedAmount());
                                arArray1.setTransactionID(arArrayList1.get(j).getTransactionID());
                                arArray1.setComment(arArrayList1.get(j).getComment());
                                arArray1.setVoidFlag(arArrayList1.get(j).getVoidFlag());
                                arArray1.setStatus(arArrayList1.get(j).getStatus());
                                arArray1.setAdvPaymentID(arArrayList1.get(j).getAdvPaymentID());
                                arArray1.setPaymentModeSub(arArrayList1.get(j).getPaymentModeSub());
                                APHeaderArrayList.add(arArray1);
                            }

                        }
                        adv_payment_Adapter.notifyDataSetChanged();
                    } else if (sectionList.get(position).getName().equals(getResources().getString(R.string.Cash))) {
                        clearData();
                        //   ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList2 = new ArrayList<>();
                        //    customerVisitStatusActivityList2.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
                        //   for (int i = 0; i < customerVisitStatusActivityList2.size(); i++) {
                        ArrayList<AdvPaymentHeaderDataModel> arArrayList2 = new ArrayList<>();
                        if (fromPage.equals("ahHome")) {
                            arArrayList2.addAll(AdvancePaymentHeaderTableAdapter.getAllChequeDataForAhHome("C"));
                            arArrayList2.addAll(AdvancePaymentHeaderTableAdapter.getAllChequeData("C", transaction_id));
                            for (int j = 0; j < arArrayList2.size(); j++) {
                                AdvPaymentHeaderDataModel arArray2 = new AdvPaymentHeaderDataModel();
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
                                arArray2.setPaymentMode(arArrayList2.get(j).getPaymentMode());
                                arArray2.setChequeNo(arArrayList2.get(j).getChequeNo());
                                arArray2.setBankID(arArrayList2.get(j).getBankID());
                                arArray2.setChequeDate(arArrayList2.get(j).getChequeDate());
                                arArray2.setTotalCollectedAmount(arArrayList2.get(j).getTotalCollectedAmount());
                                arArray2.setTransactionID(arArrayList2.get(j).getTransactionID());
                                arArray2.setComment(arArrayList2.get(j).getComment());
                                arArray2.setVoidFlag(arArrayList2.get(j).getVoidFlag());
                                arArray2.setStatus(arArrayList2.get(j).getStatus());
                                arArray2.setAdvPaymentID(arArrayList2.get(j).getAdvPaymentID());
                                arArray2.setPaymentModeSub(arArrayList2.get(j).getPaymentModeSub());
                                APHeaderArrayList.add(arArray2);
                            }
                        }
                        else{
                            arArrayList2.addAll(AdvancePaymentHeaderTableAdapter.getAllChequeData("C", transaction_id));
                            for (int j = 0; j < arArrayList2.size(); j++) {
                                AdvPaymentHeaderDataModel arArray2 = new AdvPaymentHeaderDataModel();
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
                                arArray2.setPaymentMode(arArrayList2.get(j).getPaymentMode());
                                arArray2.setChequeNo(arArrayList2.get(j).getChequeNo());
                                arArray2.setBankID(arArrayList2.get(j).getBankID());
                                arArray2.setChequeDate(arArrayList2.get(j).getChequeDate());
                                arArray2.setTotalCollectedAmount(arArrayList2.get(j).getTotalCollectedAmount());
                                arArray2.setTransactionID(arArrayList2.get(j).getTransactionID());
                                arArray2.setComment(arArrayList2.get(j).getComment());
                                arArray2.setVoidFlag(arArrayList2.get(j).getVoidFlag());
                                arArray2.setStatus(arArrayList2.get(j).getStatus());
                                arArray2.setAdvPaymentID(arArrayList2.get(j).getAdvPaymentID());
                                arArray2.setPaymentModeSub(arArrayList2.get(j).getPaymentModeSub());
                                APHeaderArrayList.add(arArray2);
                            }
                        }
                        //   }
                        adv_payment_Adapter.notifyDataSetChanged();
                    } else if (sectionList.get(position).getName().equals(getResources().getString(R.string.Cheque))) {
                        clearData();
                        //  ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList3 = new ArrayList<>();

                        //    customerVisitStatusActivityList3.addAll(CustomerVisitStatusTableAdapter.getAllEndTransaction());
                        //    for (int i = 0; i < customerVisitStatusActivityList3.size(); i++) {
                        ArrayList<AdvPaymentHeaderDataModel> arArrayList3 = new ArrayList<>();
                        if (fromPage.equals("ahHome")){
                            arArrayList3.addAll(AdvancePaymentHeaderTableAdapter.getAllChequeDataForAhHome("CH"));
                            for (int j = 0; j < arArrayList3.size(); j++) {
                                AdvPaymentHeaderDataModel arArray3 = new AdvPaymentHeaderDataModel();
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
                                arArray3.setAdvPaymentID(arArrayList3.get(j).getAdvPaymentID());
                                arArray3.setPaymentModeSub(arArrayList3.get(j).getPaymentModeSub());
                                APHeaderArrayList.add(arArray3);
                            }
                        }
                        else {
                            arArrayList3.addAll(AdvancePaymentHeaderTableAdapter.getAllChequeData("CH", transaction_id));
                            for (int j = 0; j < arArrayList3.size(); j++) {
                                AdvPaymentHeaderDataModel arArray3 = new AdvPaymentHeaderDataModel();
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
                                arArray3.setAdvPaymentID(arArrayList3.get(j).getAdvPaymentID());
                                arArray3.setPaymentModeSub(arArrayList3.get(j).getPaymentModeSub());
                                APHeaderArrayList.add(arArray3);
                            }
                        }
                        // }
                        adv_payment_Adapter.notifyDataSetChanged();
                    }

                    if (APHeaderArrayList.size() > 0) {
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
                        adv_payment_Adapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        adv_payment_Adapter.updateList(APHeaderArrayList);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    public ArrayList<AdvPaymentHeaderDataModel> filter(String searchKey) {
        ArrayList<AdvPaymentHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < APHeaderArrayList.size(); i++) {
            AdvPaymentHeaderDataModel model = APHeaderArrayList.get(i);
            if (model.getCustomerName().toLowerCase().contains(searchKey) || model.getCustomerCode().toLowerCase().contains(searchKey) || model.getTransactionID().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void viewPdfArCollection(int Pos, String arNo) {
        if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
        Intent intent = new Intent(AdvPaymentHomeHistoryActivity.this, PdfCreatorActivity.class);
        intent.putExtra("pkey", String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
        intent.putExtra("custid", APHeaderArrayList.get(Pos).getCusID());
        intent.putExtra("pageFlag", "ap");
        startActivity(intent);
        }
        else{
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
            if (printerlist.size() == 1) {
//                String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
//                if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                    progressBar.setCancelable(false);
//                    progressBar.setTitle("");
//                    progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                    progressBar.show();
//                    Print print = new Print(AdvPaymentHomeHistoryActivity.this,  String.valueOf(APHeaderArrayList.get(Pos).getpKey()),  APHeaderArrayList.get(Pos).getCusID(), AdvPaymentHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                    print.printData();
//                } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                    progressBar.setCancelable(false);
//                    progressBar.setTitle("");
//                    progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                    progressBar.show();
//                    String macAdd = printerlist.get(0).getMacID();
//                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                    Rp4Printer printer = new Rp4Printer(AdvPaymentHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(APHeaderArrayList.get(Pos).getpKey()), APHeaderArrayList.get(Pos).getCusID(), dupl_status);
//                    printer.print();
//                }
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
        CustomerID = APHeaderArrayList.get(pos).getCusID();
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
//            if (APHeaderArrayList.get(pos).getStatus().equals("1")) {
//                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
//                        getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(pos));
//            } else {
//                showAlertDialog("", getResources().getString(R.string.The_App_number_not_found_please_check_whether_the_App_is_synced_or_not),
//                        getResources().getString(R.string.ok), "", "", "");
//            }
            indexValue = pos;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("advanceCollectionAH"),Context.RECEIVER_NOT_EXPORTED);
            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("advanceCollectionAH"));

//                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));
            }
//            registerReceiver(broadcast_reciever, new IntentFilter("advanceCollectionAH"));
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                DataSynchronizing dataSynchronizing = new DataSynchronizing(AdvPaymentHomeHistoryActivity.this, "advanceCollectionAH", AdvPaymentHomeHistoryActivity.activity);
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
            if (action.equals("advanceCollectionAH")) {
                unregisterReceiver(broadcast_reciever);
                //int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(APHeaderArrayList.get(indexValue).getCreatedDate()),
                //        APHeaderArrayList.get(indexValue).getCusID());
                CustomerID=APHeaderArrayList.get(indexValue).getCusID();
                int count=0;
                if (count == 0) {
//                    if (ARHeaderArrayList.get(indexValue).getStatus().equals("1")) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(indexValue));
//                    } else {
//                        showAlertDialog("", getResources().getString(R.string.The_AR_transaction_not_found_please_check_whether_the_AR_is_synced_or_not),
//                                getResources().getString(R.string.ok), "", "", "");
//                    }
                }
//                else
//                {
//                    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                            getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void sendahvoidApprovalPhp(int indx) {
        try{
            salno = APHeaderArrayList.get(indx).getAdvPaymentID();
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
                        .setValues(new String[]{APHeaderArrayList.get(indx).getAdvPaymentID(),StartEndDayProcessSharedPref.getUdpId(),"AP",LoginSharedPref.getUsrId(),cus_id,LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(indx)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsAHVoidTag,"");
            }
        }catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }


    public void callVoidPhp(int pos) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidAdvPaymentPHP)
                    .setKeys(voidAdvPaymentKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            APHeaderArrayList.get(pos).getAdvPaymentID(),"","",
                            getString(R.string.datakey)
                    })
                    .setTag(voidAdvPaymentTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch (Exception ex) {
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
            case voidAdvPaymentTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidAdvPaymentJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (Integer.parseInt(res[0][0]) > 0) {
                        APHeaderArrayList.get(sup).setVoidFlag("1");
                        adv_payment_Adapter.notifyItemChanged(sup);
                        AdvancePaymentHeaderTableAdapter.updatevoidflag(Integer.parseInt(String.valueOf(APHeaderArrayList.get(sup).getpKey())),key1,pass1);


                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                "Ok", "", "", "");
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
//                        AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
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
            case voidAdvPaymentTag: {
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

    private BroadcastReceiver LBMAction = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
           int pos = Integer.parseInt(intent.getStringExtra("pos"));
            APHeaderArrayList.get(pos).setVoidFlag("1");
            adv_payment_Adapter.notifyItemChanged(pos);
        }
    };


    @Override
    public void callVoidPhpNew(int pos, java.lang.String key, java.lang.String pass) {
        try{
            key1=key;
            pass1=pass;
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidAdvPaymentPHP)
                    .setKeys(voidAdvPaymentKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            APHeaderArrayList.get(pos).getAdvPaymentID(),key1,pass1,
                            getString(R.string.datakey)
                    })
                    .setTag(voidAdvPaymentTag)
                    .setListener(this)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        }catch (Exception ex) {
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

        APHeaderArrayList.get(sup).setVoidFlag("1");
        adv_payment_Adapter.notifyItemChanged(sup);
        AdvancePaymentHeaderTableAdapter.updatevoidflag(Integer.parseInt(String.valueOf(APHeaderArrayList.get(sup).getpKey())),key1,pass1);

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