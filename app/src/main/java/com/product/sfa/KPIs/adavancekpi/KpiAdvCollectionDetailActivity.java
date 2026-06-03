package com.product.sfa.KPIs.adavancekpi;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.ShowImageDialogFragment3;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.actionhistory.advpayment.AHAdvPaymentListener;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.voidAdvPaymentKeys;
import static com.product.sfa.utils.volley.Constants.voidAdvPaymentTag;

public class KpiAdvCollectionDetailActivity extends AppCompact implements AHAdvPaymentListener, VoidListener,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, Print.PrintCallBack, Rp4Printer.Rp4PrinterCallBack {

    private ArrayList<ARCollectionDetailDataModel> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack,ivMenu;
    RelativeLayout rl_title,rlBack;
    String  payment_mode,date,time,attachment,signature;

    String pKey, pos,key="",pass="", uploadStatus, AdvPaymentID, customerId, cusName, cusCode, transactionId, dateTime, chequeNo, chequeDate, bankName, payment_type, collectedAmount, totalCollectedAmt, comment = "", voidFlag,cus_name_arabic,page;
    TextView tvActivityTitle, tvId, tvCusCode, tvName, tvPhone, tvDate, tvTime, tvTotalCollectionAmt, tvMode, tvBankName, tvChequeNoVal, tvChequeDateVal, tvDivide1, tvDivider2,
            tvBank, tvChequeNo, tvChequeDate, tvVoidFlag, tvActive,tvPreviewImage,tvPaySubType;
    View albView;
     TextView tvImgCash;
    String key1="",pass1="";
    RelativeLayout rlPdf;
    CardView cvPdf;
    ProgressBar progressBar;
    LanguageManager languageManager;
    private static KpiAdvCollectionDetailActivity activity;

    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String  pKeyGR = "0", pKeyBR = "0";



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        AdvancePaymentHeaderTableAdapter.init(this);
        PrinterTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);
        LoadHeaderTableAdapter.init(this);
        StockTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_adv_payment_details_history);
        cast();
        getIntentValues();
        initValuesToViews();
        getcustomerdata();
        listener();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transaction_id")) {
//            pKey = getIntent().getStringExtra("pKey");
            voidFlag = getIntent().getStringExtra("voidFlag");
            cusName = getIntent().getStringExtra("cus_name");
            cus_name_arabic = getIntent().getStringExtra("cus_name_arabic");
            cusCode = getIntent().getStringExtra("cus_code");
            transactionId = getIntent().getStringExtra("transaction_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            payment_type = getIntent().getStringExtra("payment_type");
            chequeNo = getIntent().getStringExtra("chequeno");
            chequeDate = getIntent().getStringExtra("chequedate");
            comment = getIntent().getStringExtra("comment");
            AdvPaymentID = getIntent().getStringExtra("AdvPaymentID");
            pos = getIntent().getStringExtra("pos");
            page = getIntent().getStringExtra("page");
            payment_mode = getIntent().getStringExtra("payment_mode");
            attachment = getIntent().getStringExtra("attachment");
            signature = getIntent().getStringExtra("signature");

//            customerId = getIntent().getStringExtra("customer_id");
            bankName = getIntent().getStringExtra("bankname");
            collectedAmount = getIntent().getStringExtra("collectedamount");
//            uploadStatus = getIntent().getStringExtra("uploadStatus");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusName = savedInstanceState.getString("cus_name");
        cus_name_arabic = savedInstanceState.getString("cus_name_arabic");
        voidFlag = savedInstanceState.getString("voidFlag");
        cusCode = savedInstanceState.getString("cus_code");
        transactionId = savedInstanceState.getString("transaction_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        payment_type = savedInstanceState.getString("payment_type");
        chequeNo = savedInstanceState.getString("chequeno");
        chequeDate = savedInstanceState.getString("chequedate");
        comment = savedInstanceState.getString("comment");
        AdvPaymentID = savedInstanceState.getString("AdvPaymentID");
        payment_mode = savedInstanceState.getString("payment_mode");
        pos = savedInstanceState.getString("pos");
        page = savedInstanceState.getString("page");
//        customerId = savedInstanceState.getString("customer_id");
//        pKey = savedInstanceState.getString("pKey");
//        uploadStatus = savedInstanceState.getString("uploadStatus");
        bankName = savedInstanceState.getString("bankname");
        collectedAmount = savedInstanceState.getString("collectedamount");
        attachment = savedInstanceState.getString("attachment");
        signature = savedInstanceState.getString("signature");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString("cus_name", cusName);
        outState.putString("cus_name_arabic", cus_name_arabic);
        outState.putString("voidFlag", voidFlag);
        outState.putString("cus_code", cusCode);
        outState.putString("transaction_id", transactionId);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("payment_type", payment_type);
        outState.putString("chequeno", chequeNo);
        outState.putString("chequedate", chequeDate);
        outState.putString("comment", comment);
        outState.putString("AdvPaymentID", AdvPaymentID);
        outState.putString("payment_mode", payment_mode);
        outState.putString("pos", pos);
        outState.putString("page", page);
        outState.putString("collectedamount", collectedAmount);
        outState.putString("attachment", attachment);
        outState.putString("signature", signature);
//        outState.putString("pKey", pKey);
//        outState.putString("customer_id", customerId);
//        outState.putString("uploadStatus", uploadStatus);
        outState.putString("bankname", bankName);

    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void getcustomerdata() {

        tvBankName.setText(" : " + bankName);
        tvChequeNoVal.setText(" : " + chequeNo);
        tvPaySubType.setText(" - " + payment_mode);
//        DateTimeModel model4 = new DateTimeModel();
//        model4.setValue(chequeDate);
//        model4.setFromFormat(DateTimeModel.YYYYMMDD);
//        model4.setToFormat(DateTimeModel.DDMMMYYYY);
        tvChequeDateVal.setText(chequeDate);
        tvTime.setVisibility(View.VISIBLE);
        if (languageManager.getLang().equals("en")) {
            tvName.setText(cusName);
        } else {
            tvName.setText(cus_name_arabic);
        }
        tvCusCode.setText(cusCode);
        if (voidFlag.equals("Active")) {
            tvActive.setText(getResources().getString(R.string.Active));
            tvActive.setTextColor(Color.parseColor("#33C81B"));
        } else {
            tvActive.setText(getResources().getString(R.string.Void));
            tvActive.setTextColor(Color.parseColor("#F7350A"));
        }
        tvPhone.setText(transactionId);
//        totalCollectedAmt = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(collectedAmount));
        tvTotalCollectionAmt.setText(" : " + collectedAmount);
        tvDate.setText(date);
        tvTime.setText(time);

//        DateTimeModel model2 = new DateTimeModel();
//        model2.setValue(dateTime);
//        model2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
//        model2.setToFormat(DateTimeModel.DDMMMYYYY);
//        tvDate.setText(DateTimeUtils.parseTwoDateFormats(model2));
//        DateTimeModel model3 = new DateTimeModel();
//        model3.setValue(dateTime);
//        model3.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
//        model3.setToFormat(DateTimeModel.HH_MM);
        if (payment_mode.equals("C")) {

            tvMode.setText(getText(R.string.cashh));
            if (payment_type.equals("OP")) {
                tvImgCash.setVisibility(View.VISIBLE);
                tvBank.setVisibility(View.GONE);
                tvChequeNo.setVisibility(View.GONE);
                tvChequeDate.setVisibility(View.GONE);
                tvBankName.setVisibility(View.GONE);
                tvChequeDateVal.setVisibility(View.GONE);
                tvChequeNoVal.setVisibility(View.GONE);
                tvPreviewImage.setVisibility(View.GONE);
                tvPaySubType.setVisibility(View.VISIBLE);
            } else if (payment_type.equals("HC")) {
                tvImgCash.setVisibility(View.GONE);
                tvBank.setVisibility(View.GONE);
                tvChequeNo.setVisibility(View.GONE);
                tvChequeDate.setVisibility(View.GONE);
                tvBankName.setVisibility(View.GONE);
                tvChequeDateVal.setVisibility(View.GONE);
                tvChequeNoVal.setVisibility(View.GONE);
                tvPreviewImage.setVisibility(View.VISIBLE);
                tvPaySubType.setVisibility(View.VISIBLE);
            } else {
                tvImgCash.setVisibility(View.VISIBLE);
                tvBank.setVisibility(View.GONE);
                tvChequeNo.setVisibility(View.GONE);
                tvChequeDate.setVisibility(View.GONE);
                tvBankName.setVisibility(View.GONE);
                tvChequeDateVal.setVisibility(View.GONE);
                tvChequeNoVal.setVisibility(View.GONE);
                tvPreviewImage.setVisibility(View.GONE);
                tvPaySubType.setVisibility(View.VISIBLE);
            }


        } else {
            tvMode.setText(getText(R.string.chequee));
            tvBank.setVisibility(View.VISIBLE);
            tvChequeNo.setVisibility(View.VISIBLE);
            tvChequeDate.setVisibility(View.VISIBLE);
            tvBankName.setVisibility(View.VISIBLE);
            tvChequeDateVal.setVisibility(View.VISIBLE);
            tvChequeNoVal.setVisibility(View.VISIBLE);
            tvPreviewImage.setVisibility(View.VISIBLE);
            tvImgCash.setVisibility(View.GONE);
            tvPaySubType.setVisibility(View.GONE);
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvName = findViewById(R.id.tv_customer_name_fully_container);
        tvCusCode = findViewById(R.id.tv_cus_code_fully_container);
        tvPhone = findViewById(R.id.tv_customer_id_fully_container);
        tvDate = findViewById(R.id.tv_customer_date_fully_container);
        tvTime = findViewById(R.id.tv_customer_time_fully_container);
        tvTotalCollectionAmt = findViewById(R.id.tv_total_amount_adv_payment_details_history);
        tvMode = findViewById(R.id.tv_mode_value_adv_payment_details_history);
        tvBankName = findViewById(R.id.tv_bank_name_adv_payment_details_history);
        tvChequeNoVal = findViewById(R.id.tv_cheque_no_adv_payment_details_history);
        tvChequeDateVal = findViewById(R.id.tv_check_date_value_adv_payment_details_history);
        tvChequeNo = findViewById(R.id.tv_cheque_adv_payment_details_history);
        tvChequeDate = findViewById(R.id.tv_check_date_adv_payment_details_history);
        tvBank = findViewById(R.id.tv_bank_adv_payment_details_history);
        tvVoidFlag = findViewById(R.id.tv_void_loadin_history_adapter);
        tvActive = findViewById(R.id.tv_Active_loadin_history_adapter);
        tvPreviewImage = findViewById(R.id.tv_prev_img_adv_payment_history);
        rl_title = albView.findViewById(R.id.rl_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        rlBack = albView.findViewById(R.id.rl_back);
        tvPaySubType =findViewById(R.id.tv_mode_sub_type_adv_payment_details_history);
        tvImgCash =findViewById(R.id.tv_prev_img_cash_adv_payment_history);
        new DismissKeyboard(this, findViewById(R.id.rl_adv_payment_details_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(this);

    }

    private void initValuesToViews() {
        if(page.equals("advanceKpi")){
            tvActivityTitle.setText(R.string.advance_payment);
            ivMenu.setVisibility(View.INVISIBLE);
        } else if(page.equals("advanceAh")) {
            tvActivityTitle.setText(getText(R.string.AH_Advance_Payment));
            if (voidFlag.equals("Active")) {
                ivMenu.setVisibility(View.VISIBLE);
            } else {
                ivMenu.setVisibility(View.INVISIBLE);
            }
        }

    }



    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_ar_collection_details_history);
        setCustomerLayoutManager();
//        adv_payment_ItemsAdapter = new ArCollectionDetailsHistoryAdapter(this, item_list);
    //    rvItems.setAdapter(adv_payment_ItemsAdapter);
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
        item_list.clear();
      //  adv_payment_ItemsAdapter.notifyDataSetChanged();
    }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                if (voidFlag.equals("0")) {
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
//                    if(StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.my_options_void_menu);
//                    }else {
//                        menuObject.inflate(R.menu.my_options_void_pdf);
//                    }
                }else{
                    menuObject.inflate(R.menu.my_options_void_menu);
                }
            }else{
                if (voidFlag.equals("0")) {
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
                        menuObject.inflate(R.menu.print_menu);
                    }
//                    else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                    else if(StartEndDayProcessSharedPref.getAppProcessComplete()){
                            menuObject.inflate(R.menu.print_menu);
                    }
//                        else {
//                            menuObject.inflate(R.menu.my_options_menu_print_sales);
//                        }
//                    }
                    else
                    {
                        menuObject.inflate(R.menu.my_options_menu_print_sales);
                    }
//                    if(StartEndDayProcessSharedPref.getAppProcessComplete()) {
//                        menuObject.inflate(R.menu.print_menu);
//                    }else {
//                        menuObject.inflate(R.menu.my_options_menu_print_sales);
//                    }
                }else{
                    menuObject.inflate(R.menu.print_menu);
                }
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
                                Intent intent = new Intent(KpiAdvCollectionDetailActivity.this, PdfCreatorActivity.class);
                                intent.putExtra("pkey", String.valueOf(pKey));
                                intent.putExtra("custid", customerId);
                                intent.putExtra("pageFlag", "ap");
                                startActivity(intent);
                            }
                            else{
                                printerlist.clear();
                                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                                if (printerlist.size() == 1) {
//                                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(pKey));
//                                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                                        progressBar.setCancelable(false);
//                                        progressBar.setTitle("");
//                                        progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                                        progressBar.show();
//                                        Print print = new Print(AdvPaymentDetailsHistoryActivity.this,  String.valueOf(pKey), customerId, AdvPaymentDetailsHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                                        print.printData();
//                                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                                        progressBar.setCancelable(false);
//                                        progressBar.setTitle("");
//                                        progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                                        progressBar.show();
//                                        String macAdd = printerlist.get(0).getMacID();
//                                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                                        Rp4Printer printer = new Rp4Printer(AdvPaymentDetailsHistoryActivity.this, path, macAdd, "ar", String.valueOf(pKey), customerId, dupl_status);
//                                        printer.print();
//                                    }
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                            getResources().getString(R.string.ok), "", "", null);

                                }
                            }
                            return true;
                        case R.id.delete: {
                            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                            if (onGoingTransaction_list.size() > 0) {
                                showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
                                        getResources().getString(R.string.ok), "", "", "");
                            } else {

                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    registerReceiver(broadcast_reciever, new IntentFilter("advanceCollectionAH"),Context.RECEIVER_NOT_EXPORTED);

                                } else {
                                    registerReceiver(broadcast_reciever, new IntentFilter("advanceCollectionAH"));

                                }
                                CheckNetworkStatus status = new CheckNetworkStatus(KpiAdvCollectionDetailActivity.this);
                                if (status.isConnected() != null) {
                                    DataSynchronizing dataSynchronizing = new DataSynchronizing(KpiAdvCollectionDetailActivity.this, "advanceCollectionAH", KpiAdvCollectionDetailActivity.activity);
                                    dataSynchronizing.callAllOfflineData();


                                } else {
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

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

//        ivMenu.setOnClickListener(v -> {
//            PopupMenu menuObject = new PopupMenu(this, v);
//            menuObject.inflate(R.menu.void_menu);
//            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
//                @Override
//                public boolean onMenuItemClick(MenuItem item) {
//                    switch ((item.getItemId())) {
//                        case R.id.delete:
//                            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
//                            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
//                            if(onGoingTransaction_list.size() > 0){
//                                showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
//                                        getResources().getString(R.string.ok), "", "", "");
//                            }
//                            else {
//                                registerReceiver(broadcast_reciever, new IntentFilter("advanceCollectionAH"));
//                                CheckNetworkStatus status = new CheckNetworkStatus(AdvPaymentDetailsHistoryActivity.this);
//                                if (status.isConnected() != null) {
//                                    DataSynchronizing dataSynchronizing = new DataSynchronizing(AdvPaymentDetailsHistoryActivity.this, "advanceCollectionAH", AdvPaymentDetailsHistoryActivity.activity);
//                                    dataSynchronizing.callAllOfflineData();
//
//
//                                } else {
//                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                                            getResources().getString(R.string.ok), "", "", "");
//                                }
//                                return true;
//                            }
//
//                    }
//                    return true;
//                }
//            });
//            menuObject.show();
//        });

        tvPreviewImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

//                byte[] byteArray = AdvancePaymentHeaderTableAdapter.getSingleImage(Integer.parseInt(pKey));
                if(attachment != null){
                    ShowImageDialogFragment3 showImageDialogFragment = new ShowImageDialogFragment3();
                    Bundle bundle = new Bundle();
                    bundle.putString("image", attachment);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                }else{
                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok), "", "", "");
                }
               // Bitmap imageBitmap = null;

             //   ByteArrayOutputStream stream = new ByteArrayOutputStream();
               // imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
               // byte[] byteArray = stream.toByteArray();

            }
        });
        tvImgCash.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

//                byte[] byteArray = AdvancePaymentHeaderTableAdapter.getCashImage(Integer.parseInt(pKey));
                if(attachment != null){
                    ShowImageDialogFragment3 showImageDialogFragment = new ShowImageDialogFragment3();
                    Bundle bundle = new Bundle();
                    bundle.putString("image", attachment);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                }else{
                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok), "", "", "");
                }
                // Bitmap imageBitmap = null;

                //   ByteArrayOutputStream stream = new ByteArrayOutputStream();
                // imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                // byte[] byteArray = stream.toByteArray();

            }
        });
    }
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            try {
                String action = intent.getAction();
                if (action.equals("advanceCollectionAH")) {
                    unregisterReceiver(broadcast_reciever);
                    int count = AdvancePaymentHeaderTableAdapter.getCountWithCondition(String.valueOf(pKey),customerId);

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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        if (String.valueOf(tag).equals("delete")) {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                callVoidPhp();
//            } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok), "", "", "");
//            }
//        }

        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
                if(cusData.getCus_enforce_void().equals("Y")) {
                    VoidDialogFragment voidDialog = new VoidDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customerId);
                    bundle.putString("feature_name", "Void");
                    bundle.putString("index", pos);
                    voidDialog.setArguments(bundle);
                    voidDialog.show(getSupportFragmentManager(), "Void");
                    return;

                }
                else {
                    callVoidPhp(0);
                }

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void callVoidPhp(int i) {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.voidAdvPaymentPHP)
                .setKeys(voidAdvPaymentKeys)
                .setValues(new String[]{
                        LoginSharedPref.getUsrId(),
                        StartEndDayProcessSharedPref.getUdpId(),
                        AdvPaymentID,"","",
                        getString(R.string.datakey)
                })
                .setTag(voidAdvPaymentTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidAdvPaymentTag: {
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
                        voidFlag = "1";
                        tvActive.setText(getResources().getString(R.string.Void));
                        tvActive.setTextColor(Color.parseColor("#F7350A"));
                        AdvancePaymentHeaderTableAdapter.updatevoidflag(Integer.parseInt(String.valueOf(pKey)),key,pass);


                        Intent intent = new Intent("voidAPBM");
                        intent.putExtra("pos", pos);
                        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);

                        finish();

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
        }
    }


    @Override
    public void viewPdfArCollection(int Pos, String arNo) {

    }

    @Override
    public void delete(int pos) {

    }

    @Override
    public void callVoidPhpNew(int pos, String key, String pass) {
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
                        AdvPaymentID,key1,pass1,
                        getString(R.string.datakey)
                })
                .setTag(voidAdvPaymentTag)
                .setListener(this)
                .setLogfile(true)
                .start();
    }

    @Override
    public void callback(String salno, String index) {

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