package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails;


import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class ArCollectionListActivityNew extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners {

    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_listOrderByBal = new ArrayList<>();
    private ArCollectionListAdapterNew ar_adapter;
    private RecyclerView rvItems;
    ImageView ivBack,iv_menu;
    TextView tvActivityTitle, tvTotalInvoicesCount, tvTotalOverdueCountTop, tvTotOutstandingAmnt, tvTotOutstandingCount, tv_initial_amount;
    RelativeLayout rl_title,rlBack;
    View albView,viewPopUp;
    private String customer_id, transaction_id, totalCollectedAmt, totalBalanceAmount,totOutstandingAmt;
    CustomerDataModel cusData;
    LinearLayout llPdf;



    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListOrderByBal = new ArrayList<>();

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ar_collection_list_new);
            ARCollectionDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            CustomerTableAdapter.init(this);
            cast();
            initValuesToViews();
            getIntentValues();
            initCustomerRecyclerView();
            listeners();
            getCustomerARDataFromDB(customer_id);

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




    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            totalCollectedAmt = getIntent().getStringExtra("totalCollectedAmount");
            Log.d("totalCollectedAmount",totalCollectedAmt);
            totOutstandingAmt = getIntent().getStringExtra("totOutstandingAmt");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        totalCollectedAmt = savedInstanceState.getString("totalCollectedAmount");
        totOutstandingAmt=savedInstanceState.getString("totalCollectedAmount");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("totalCollectedAmount", totalCollectedAmt);
        outState.putString("totOutstandingAmt", totOutstandingAmt);

    }

    @Override
    public void onBackPressed() {
        finish();
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerData() {
        try {
            clearData();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNumber(masterList.get(i).getInvNumber());
                model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
                model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList.get(i).getInvBalance())));
                model.setAllocatedAmount("0");
                model.setInvoiceDate(masterList.get(i).getDate());
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                if (cusData.getCsh_DueDateSettings().equals("INV")) {
                    if (CheckDueDays(creditlimitdays, masterList.get(i).getDate())) {
                        model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                    } else {
                        model.setDueOverDueStatus(getResources().getString(R.string.Due));

                    }
                } else {
                    if (!masterList.get(i).getOid_InvoiceDueDate().equals("")) {
                        if (CheckDueDays(creditlimitdays, masterList.get(i).getOid_InvoiceDueDate())) {
                            model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                        } else {
                            model.setDueOverDueStatus(getResources().getString(R.string.Due));

                        }
                    } else {
                        model.setDueOverDueStatus("");
                    }
                }

                item_list.add(model);

            }
//        for (int i = 0; i < masterListOrderByBal.size(); i++) {
//            ArCollectionArrayList model = new ArCollectionArrayList();
//            model.setInvoiceID(masterListOrderByBal.get(i).getInvId());
//            model.setInvoiceNumber(masterListOrderByBal.get(i).getInvNumber());
//            model.setInvoiceAmount(masterListOrderByBal.get(i).getInvTotalAmt());
//            model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterListOrderByBal.get(i).getInvBalance())));
//            model.setAllocatedAmount("0");
//            model.setInvoiceDate(masterListOrderByBal.get(i).getDate());
//            item_listOrderByBal.add(model);
//
//        }
            resetAllocatedAmt();
            allocateAmountsToInvoices(Double.parseDouble(totalCollectedAmt));
            ar_adapter.notifyDataSetChanged();
            
            Double allocated = 0.00;
            Double balance = 0.00;
            for (int i = 0; i < item_list.size(); i++) {
                String amt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(item_list.get(i).getAllocatedAmount()))));
                allocated += Double.parseDouble(amt);
                String amtNew = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (allocated)));
                allocated = Double.parseDouble(amtNew);
            }
            balance = Double.parseDouble(totalCollectedAmt) - allocated;
            
            tv_initial_amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalCollectedAmt)));
            tvTotOutstandingAmnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalBalance()));
            tvTotOutstandingCount.setText(String.valueOf(item_list.size()));

            
            tvTotalInvoicesCount.setText(String.valueOf(item_list.size()));
            int overdueCount = 0;
            for(int i = 0; i < item_list.size(); i++) {
                if(item_list.get(i).getDueOverDueStatus() != null && item_list.get(i).getDueOverDueStatus().equals(getResources().getString(R.string.Overdue))) {
                    overdueCount++;
                }
            }
            tvTotalOverdueCountTop.setText(String.valueOf(overdueCount));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays,String date) {

        boolean exceeded = false;

        if (masterList.size() > 0) {
            String invdate = "";
                DateTimeModel model1 = new DateTimeModel();
                model1.setValue(date);
                model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
                model1.setToFormat("dd MMM yyyy");
            invdate = invdate + DateTimeUtils.parseTwoDateFormats(model1);


            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.US);
            Date date1 = null;
            try {
                date1 = sdf.parse(invdate);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            Date date2 = Calendar.getInstance().getTime(); // Get the current date

                // Calculate the difference in days
            long diff = date2.getTime() - date1.getTime();
            long daysBetween = TimeUnit.DAYS.convert(diff, TimeUnit.MILLISECONDS);
                if (credilitlimitdays < daysBetween) {
                    exceeded = true;
                }
                String s = "";

            return exceeded;
        } else {
            return exceeded;
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerARDataFromDB(String cusID) {
        try {
            masterList.clear();
            masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
            //masterListOrderByBal.clear();
            //masterListOrderByBal = ARCollectionTableMasterAdapter.getARMasterDataOrderByBal(cusID);
            getCustomerData();
//        tvAmount.setText(String.format("%s %s", getString(R.string.aed), getTotalBalance()));
            if (masterList.isEmpty()) {
                customAlertDialog("", getResources().getString(R.string.No_Collection_Data_available_for_this_customer), getResources().getString(R.string.ok), "", null, "Nodata");
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            iv_menu = albView.findViewById(R.id.iv_menu_ar);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvTotalInvoicesCount = findViewById(R.id.tv_total_invoices_count);
            tvTotalOverdueCountTop = findViewById(R.id.tv_total_overdue_count_top);
            tvTotOutstandingAmnt = findViewById(R.id.tv_outstanding_amount);
            tvTotOutstandingCount = findViewById(R.id.tv_outstanding_count);
            tv_initial_amount = findViewById(R.id.tv_initial_amount);
            llPdf = findViewById(R.id.ll_view_pdf);

            new DismissKeyboard(this, findViewById(R.id.rl_ar_Collection_list));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.ar_collection);
    }


    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_ar_collection_list);
            setCustomerLayoutManager();
            ar_adapter = new ArCollectionListAdapterNew(this, item_list);
            rvItems.setAdapter(ar_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        item_list.clear();
        // item_listOrderByBal.clear();
        ar_adapter.notifyDataSetChanged();
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> finish());
            llPdf.setOnClickListener(v -> {
                Intent intent = new Intent(ArCollectionListActivityNew.this, PdfCreatorActivity.class);
                intent.putExtra("pkey", String.valueOf(1));
                intent.putExtra("custid", customer_id);
                intent.putExtra("pageFlag", "aroOutstanding");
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

    private double getTotalBalance() {
        if (item_list.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list.size(); i++) {
                total = Double.parseDouble(item_list.get(i).balanceAmount) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }

    private void resetAllocatedAmt() {
        for (int i = 0; i < item_list.size(); i++) {
            item_list.get(i).setAllocatedAmount("0.00");
        }
//        for (int i = 0; i < item_listOrderByBal.size(); i++) {
//            item_listOrderByBal.get(i).setAllocatedAmount("0.00");
//        }
    }

    private void allocateAmountsToInvoices(Double amt) {
        try {
            double total = amt;
            if (total != 0.00) {
                double minusBalTotal = 0.0;
                if (item_list.size() > 0) {
                    for (int i = 0; i < item_list.size(); i++) {
                        if (Double.parseDouble(item_list.get(i).balanceAmount) < 0.0) {
                            minusBalTotal = minusBalTotal + Double.parseDouble(item_list.get(i).balanceAmount);
                        }


                    }
                }
                if (item_list.size() > 0) {
                    total = total - minusBalTotal;
                    boolean doneflag = false;
                    for (int i = 0; i < item_list.size(); i++) {
                        double balance = Double.parseDouble(item_list.get(i).balanceAmount);
                        if (balance > 0.0) {

                            if (!doneflag) {
                                if (balance <= total) {
                                    String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balance);
                                    item_list.get(i).setAllocatedAmount(strTotal);
                                    total = total - balance;
                                } else {
                                    String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
                                    item_list.get(i).setAllocatedAmount(strTotal);
                                    total = 0;
                                    //break;
                                    doneflag = true;
                                }
                            }
                        } else {
                            String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balance);
                            item_list.get(i).setAllocatedAmount(strTotal);
                        }
                    }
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

    private void customAlertDialog(String title, String descr, String postiveBtn, String negativeBtn, Object supplement, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setSupplementValues(supplement)
                .setDescription(descr)
                .setTitle(title)
                .setTag(tag)
                .setListener(this)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negativeBtn)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Nodata")) {
            finish();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
