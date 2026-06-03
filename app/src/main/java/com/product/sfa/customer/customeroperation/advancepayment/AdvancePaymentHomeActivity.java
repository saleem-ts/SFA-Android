package com.product.sfa.customer.customeroperation.advancepayment;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;

import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTransactionMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;

import com.product.sfa.utils.sqlite.model.AdvPaymentHeaderDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class AdvancePaymentHomeActivity extends AppCompact implements AdvancePaymentListener,
        CustomAlertDialog.OnAlertButtonClickListeners,Print.PrintCallBack,Rp4Printer.Rp4PrinterCallBack {

    private ArrayList<AdvancePaymentHomeArrayList> adv_list = new ArrayList<>();

    private RecyclerView rvAdvPaymentList;
    ImageView ivBack;
    TextView tvActivityTitle, tvAddNew, tvAPCount, tvAPAmount,tvSubtitle;
    RelativeLayout rl_title, relAddNewPayment,rlBack;
    View albView;
    private String customer_id, transaction_id, totalAmt,key="",pass="";
    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<AdvPaymentHeaderDataModel> advPaymentData;
    CustomerDataModel cusData;
    ProgressBar progressBar;
    private static AdvancePaymentHomeActivity activity;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    private AdvancePaymentHomeAdapter advPaymentAdapter;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ar_collection_home);
        try {
            CustomerTransactionMasterTableAdapter.init(this);
            AdvancePaymentHeaderTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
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
        super.onResume();
        try {
            //  getCustomerARDataFromDB(customer_id);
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
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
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
            advPaymentData = AdvancePaymentHeaderTableAdapter.getAllAdvPaymentHeaderData(transaction_id, customer_id);
            double total = 0.0;
            for (int i = 0; i < advPaymentData.size(); i++) {
                AdvancePaymentHomeArrayList model = new AdvancePaymentHomeArrayList();
                //   String amt = String.format("%.2f", Double.parseDouble(advPaymentData.get(i).getTotalCollectedAmount()));
                model.setApNumber(advPaymentData.get(i).getAdvPaymentID() + " - " + StartEndDayProcessSharedPref.getCurrency() + " ");
                model.setTotalAmount(advPaymentData.get(i).getTotalCollectedAmount());
                model.setApNo(advPaymentData.get(i).getAdvPaymentID());
                model.setStatus(advPaymentData.get(i).getStatus());
                model.setpKey(advPaymentData.get(i).getpKey());
                model.setVoidFlag(advPaymentData.get(i).getVoidFlag());
                model.setCreateddate(advPaymentData.get(i).getCreatedDate());
                DateTimeModel dateModel = new DateTimeModel();
                String date = advPaymentData.get(i).getCreatedDate();
                dateModel.setValue(date);
                dateModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                dateModel.setToFormat(DateTimeModel.DD_MM_YYYY);
                String dateNewFormat = DateTimeUtils.parseTwoDateFormats(dateModel);
                model.setApDate(dateNewFormat);
                DateTimeModel timeModel = new DateTimeModel();
                timeModel.setValue(advPaymentData.get(i).getCreatedDate());
                timeModel.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
                timeModel.setToFormat(DateTimeModel.HH_MM);
                String mode = advPaymentData.get(i).getPaymentMode();
                if (advPaymentData.get(i).getPaymentMode().equals("C")) {
                    model.setApTime(DateTimeUtils.parseTwoDateFormats(timeModel) + " | " + getResources().getString(R.string.cash) + "-" + advPaymentData.get(i).getCashSubType());
                } else {
                    model.setApTime(DateTimeUtils.parseTwoDateFormats(timeModel) + " | " + getResources().getString(R.string.cheque));
                }
                if (advPaymentData.get(i).getVoidFlag().equals("0")) {
                    double paymentAmt = Double.parseDouble(advPaymentData.get(i).getTotalCollectedAmount());
                    total = total + paymentAmt;
                }

                adv_list.add(model);
            }
            tvAPAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total));
            totalAmt = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
            tvAPCount.setText(String.valueOf(adv_list.size()));
            advPaymentAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }


    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
    }

    private void clearData() {
        adv_list.clear();
        advPaymentAdapter.notifyDataSetChanged();
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvAddNew = findViewById(R.id.tv_add_new_order_request_home);
            rl_title = albView.findViewById(R.id.rl_title);
            tvAPCount = findViewById(R.id.tv_ar_collection_count_ar_collection_home);
            tvAPAmount = findViewById(R.id.tv_collected_total_ar_collection_home);
            tvSubtitle = findViewById(R.id.tv_ar_collection_home);
            relAddNewPayment = findViewById(R.id.rl_add_ar_collection_home);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            progressBar.setCancelable(false);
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
        try {
            String name;
            if (languageManager.getLang().equals("en")) {

                name = CustomerTransactionMasterTableAdapter.getTRN_NameFromId("3");
            } else {
                name = CustomerTransactionMasterTableAdapter.getTRN_Arabic_NameFromId("3");

            }
            tvActivityTitle.setText(name);
            tvSubtitle.setText(getText(R.string.Advance_Pay));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvAdvPaymentList = findViewById(R.id.rv_add_ar_collection_home);
            rvAdvPaymentList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            advPaymentAdapter = new AdvancePaymentHomeAdapter(this, adv_list, customer_id);
            rvAdvPaymentList.setAdapter(advPaymentAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            relAddNewPayment.setOnClickListener(v -> {
                relAddNewPayment.startAnimation(fadeInAnimation);

                Intent intent = new Intent(AdvancePaymentHomeActivity.this, AdvancePaymentActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void deleteAdvPayment(int Pos, String apNo) {
        showAlertDialog(apNo, getResources().getString(R.string.Do_you_want_to_delete),  getResources().getString(R.string.yes),  getResources().getString(R.string.no), "delete", Pos);


    }

    @Override
    public void viewPdfAdvPayment(int Pos, String apNo) {
        try {
            if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                Intent intent = new Intent(AdvancePaymentHomeActivity.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", String.valueOf(adv_list.get(Pos).getpKey()));
                intent.putExtra("custid", customer_id);
                intent.putExtra("pageFlag", "ap");
                startActivity(intent);
            } else {
                printerlist.clear();
                printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                if (printerlist.size() == 1) {
//                String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(adv_list.get(Pos).getpKey()));
//                if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                    progressBar.setCancelable(false);
//                    progressBar.setTitle("");
//                    progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                    progressBar.show();
//                    Print print = new Print(AdvancePaymentHomeActivity.this,  String.valueOf(adv_list.get(Pos).getpKey()), customer_id, AdvancePaymentHomeActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                    print.printData();
//                } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                    progressBar.setCancelable(false);
//                    progressBar.setTitle("");
//                    progressBar.setDescription(getResources().getString(R.string.Printing_Advance_Collection));
//                    progressBar.show();
//                    String macAdd = printerlist.get(0).getMacID();
//                    String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                    Rp4Printer printer = new Rp4Printer(AdvancePaymentHomeActivity.this, path, macAdd, "ar", String.valueOf(adv_list.get(Pos).getpKey()),customer_id, dupl_status);
//                    printer.print();
//                }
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

            if (String.valueOf(tag).equals("delete")) {
                int pos = (int) supplementaryValues;
//                int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(adv_list.get(pos).getCreateddate()),
//                        customer_id);
                //CustomerID=ar_list.get(pos).getCusID();
                int count = 0;
                if (count == 0) {
                    AdvancePaymentHeaderTableAdapter.updatevoidflag(adv_list.get(pos).getpKey(), key, pass);
                    getArCollectedData();
                }
//                else {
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