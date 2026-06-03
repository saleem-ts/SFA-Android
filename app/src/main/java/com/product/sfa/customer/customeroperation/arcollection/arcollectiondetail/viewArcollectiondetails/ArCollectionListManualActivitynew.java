package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ProgressBar;


import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionTabletTempAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

public class ArCollectionListManualActivitynew extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,ManualListner {

    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list1 = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_listOrderByBal = new ArrayList<>();
    private ArCollectionListManualAdapterNew ar_adapter;
    private RecyclerView rvItems;
    ImageView ivBack;
    androidx.appcompat.widget.SwitchCompat swAutoAllocate;
    TextView tvActivityTitle, tvAllocAmnt,tvTotOutstandingAmnt,tv_initial_amount,tv_balance_amount,tvTotOutstandingCount, tvTotalInvoicesCount, tvTotalOverdueCountTop, tvAllocatedPercentage;
    ProgressBar pbAllocation;
    RelativeLayout rl_title,rlBack;
    LinearLayout liAllocate, ll_view_pdf;
    View albView;
    private String customer_id, transaction_id, totalCollectedAmt, totalBalanceAmount,totOutstandingAmt,tempTable;
    CustomerDataModel cusData;
    Button btSave;
    boolean AutoChecked= false;



    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList1 = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListOrderByBal = new ArrayList<>();

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ar_collection_list_manual_new);
            ARCollectionDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            ARCollectionTabletTempAdapter.init(this);
            CustomerTableAdapter.init(this);
            cast();
            initValuesToViews();
            getIntentValues();
            initCustomerRecyclerView();
            listeners();
            Log.d("tempTable", tempTable);
            if (tempTable.equals("Y")) {

                getCustomerDataTable();
            } else {
                getCustomerARDataFromDB(customer_id);
            }
//        tvAllocAmnt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(totalCollectedAmt)));
//        tvTotOutstandingAmnt.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", getTotalBalance()));
            PlusPressed();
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
    
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            totalCollectedAmt = getIntent().getStringExtra("totalCollectedAmount");
            totOutstandingAmt = getIntent().getStringExtra("totOutstandingAmt");
            tempTable = getIntent().getStringExtra("flag");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        totalCollectedAmt = savedInstanceState.getString("totalCollectedAmount");
        totOutstandingAmt=savedInstanceState.getString("totalCollectedAmount");
        tempTable=savedInstanceState.getString("flag");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("totalCollectedAmount", totalCollectedAmt);
        outState.putString("totOutstandingAmt", totOutstandingAmt);
        outState.putString("flag", tempTable);

    }

    @Override
    public void onBackPressed() {
       // ARCollectionTabletTempAdapter.delete();
        finish();
    }


    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerData() {
        try {
            clearData();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setIndex(i);
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNumber(masterList.get(i).getInvNumber());
                model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
                model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList.get(i).getInvBalance())));
                model.setAllocatedAmount("0");
                model.setInvoiceDate(masterList.get(i).getDate());
                model.setAllocated("N");
                model.setOid_InvoiceDueDate(masterList.get(i).getOid_InvoiceDueDate());
//            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//            long creditlimitdays=  Long.parseLong(cusData.getRcs_CreditDays());
//            if (!masterList.get(i).getDate().equals("")) {
//                if (CheckDueDays(creditlimitdays,masterList.get(i).getDate())) {
//                    model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
//                }else {
//                    model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
//
//                }}
//            else {
//                model.setDueOverDueStatus("");
//            }

                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                if (CheckDueDays(creditlimitdays, masterList.get(i).getDate())) {
                    model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                } else {
                    model.setDueOverDueStatus(getResources().getString(R.string.Due));

                }


                item_list.add(model);
                tvTotOutstandingCount.setText(String.valueOf(item_list.size()));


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
            Log.d("ArMAnualAlloc", StartEndDayProcessSharedPref.getARManualAlloc());
            if (StartEndDayProcessSharedPref.getARManualAlloc().equals("N")) {
                allocateAmountsToInvoices(Double.parseDouble(totalCollectedAmt));
                AutoChecked = true;
                swAutoAllocate.setChecked(true);
            }
            Log.d("size", String.valueOf(item_list.size()));
            ARCollectionTabletTempAdapter.insertArCollectionDataByTransaction(item_list, customer_id);
//        item_list.clear();
//        masterList = ARCollectionTabletTempAdapter.getARMasterData(customer_id);
//        Log.d("size", String.valueOf(masterList.size()));
//        for (int i = 0; i < masterList.size(); i++) {
//            ArCollectionArrayList model = new ArCollectionArrayList();
//            model.setIndex(i);
//            model.setInvoiceID(masterList.get(i).getInvId());
//            model.setInvoiceNumber(masterList.get(i).getInvNumber());
//            model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
//            model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));
//            model.setAllocatedAmount(masterList.get(i).getStatus());
//            model.setInvoiceDate(masterList.get(i).getDate());
//            model.setAllocated("N");
//            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//            long creditlimitdays=  Long.parseLong(cusData.getRcs_CreditDays());
//            if (CheckDueDays(creditlimitdays,masterList.get(i).getDate())) {
//                model.setDueOverDueStatus("Overdue");
//            }else {
//                model.setDueOverDueStatus("Due");
//
//            }
//
//            item_list.add(model);
//
//        }
            Log.d("size1", String.valueOf(item_list.size()));
            ar_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }     @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerDataAutoAllocate() {
        try {
            clearData();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setIndex(i);
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNumber(masterList.get(i).getInvNumber());
                model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
                model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList.get(i).getInvBalance())));
                model.setAllocatedAmount("0");
                model.setInvoiceDate(masterList.get(i).getDate());
                model.setAllocated("N");
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                if (cusData.getCsh_DueDateSettings().equals("INV")) {
                    if (!masterList.get(i).getDate().equals("")) {
                        if (CheckDueDays(creditlimitdays, masterList.get(i).getDate())) {
                            model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                        } else {
                            model.setDueOverDueStatus(getResources().getString(R.string.Due));

                        }
                    } else {
                        model.setDueOverDueStatus("");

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
                tvTotOutstandingCount.setText(String.valueOf(item_list.size()));

            }
            resetAllocatedAmt();
            Log.d("ArMAnualAlloc", StartEndDayProcessSharedPref.getARManualAlloc());

            allocateAmountsToInvoices(Double.parseDouble(totalCollectedAmt));
            AutoChecked = true;
            swAutoAllocate.setChecked(true);

            Log.d("size", String.valueOf(item_list.size()));
            ARCollectionTabletTempAdapter.insertArCollectionDataByTransaction(item_list, customer_id);
//        item_list.clear();
//        masterList = ARCollectionTabletTempAdapter.getARMasterData(customer_id);
//        Log.d("size", String.valueOf(masterList.size()));
//        for (int i = 0; i < masterList.size(); i++) {
//            ArCollectionArrayList model = new ArCollectionArrayList();
//            model.setIndex(i);
//            model.setInvoiceID(masterList.get(i).getInvId());
//            model.setInvoiceNumber(masterList.get(i).getInvNumber());
//            model.setInvoiceAmount(masterList.get(i).getInvTotalAmt());
//            model.setBalanceAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(masterList.get(i).getInvBalance())));
//            model.setAllocatedAmount(masterList.get(i).getStatus());
//            model.setInvoiceDate(masterList.get(i).getDate());
//            model.setAllocated("N");
//            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//            long creditlimitdays=  Long.parseLong(cusData.getRcs_CreditDays());
//            if (CheckDueDays(creditlimitdays,masterList.get(i).getDate())) {
//                model.setDueOverDueStatus("Overdue");
//            }else {
//                model.setDueOverDueStatus("Due");
//
//            }
//
//            item_list.add(model);
//
//        }
            Log.d("size", String.valueOf(item_list.size()));
            ar_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerDataTable() {
        try {
            double sum = 0.00;
            masterList1 = ARCollectionTabletTempAdapter.getARMasterData(customer_id);
            for (int i = 0; i < masterList1.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setIndex(i);
                model.setInvoiceID(masterList1.get(i).getInvId());
                model.setInvoiceNumber(masterList1.get(i).getInvNumber());
                model.setInvoiceAmount(masterList1.get(i).getInvTotalAmt());
                model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList1.get(i).getInvBalance())));
                model.setAllocatedAmount(masterList1.get(i).getStatus());
                if (Double.parseDouble(masterList1.get(i).getStatus()) == 0)
                    model.setAllocated("N");
                else
                    model.setAllocated("Y");
                model.setInvoiceDate(masterList1.get(i).getDate());
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                if (cusData.getCsh_DueDateSettings().equals("INV")) {
                    if (!masterList1.get(i).getDate().equals("")) {
                        if (CheckDueDaysTemp(creditlimitdays, masterList1.get(i).getDate())) {
                            model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                        } else {
                            model.setDueOverDueStatus(getResources().getString(R.string.Due));
                        }
                    } else {
                        model.setDueOverDueStatus("");

                    }
                } else {
                    if (!masterList1.get(i).getOid_InvoiceDueDate().equals("")) {
                        if (CheckDueDaysTempNew(creditlimitdays, masterList1.get(i).getOid_InvoiceDueDate())) {
                            model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                        } else {
                            model.setDueOverDueStatus(getResources().getString(R.string.Due));
                        }
                    } else {
                        model.setDueOverDueStatus("");

                    }
                }
                sum += Double.parseDouble(masterList1.get(i).getStatus());
                item_list.add(model);
                tvTotOutstandingCount.setText(String.valueOf(item_list.size()));


            }
            String total = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", sum);
            if (Double.parseDouble(total) != Double.parseDouble(totalCollectedAmt)) {
                ARCollectionTabletTempAdapter.delete();
                item_list.clear();
                getCustomerARDataFromDB(customer_id);
            } else {
                if (LoginSharedPref.getArChecked().equals("Y")) {
                    AutoChecked = true;
                    swAutoAllocate.setChecked(true);
                }
                ar_adapter.notifyDataSetChanged();
            }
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
//            String invdate = "";
//            DateTimeModel model1 = new DateTimeModel();
//            model1.setValue(date);
//            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
//            model1.setToFormat("dd MMM yyyy");
//            invdate = invdate + DateTimeUtils.parseTwoDateFormats(model1);


            String invdate = "";

            // Input format
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            // Output format
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yy");
            try {
                //date = item_list_AR.get(i).getOid_InvoiceDueDate();
                Date date1 = inputFormat.parse(date);
                String formattedDate = outputFormat.format(date1);
                System.out.println(formattedDate);  // Output: 17 Jun 25
                date = formattedDate;
            } catch (ParseException e) {
                e.printStackTrace();
                date = date;
            }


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
    private boolean CheckDueDaysTemp(long credilitlimitdays,String date) {

        boolean exceeded = false;

        if (masterList1.size() > 0) {
//            String invdate = "";
//            DateTimeModel model1 = new DateTimeModel();
//            model1.setValue(date);
//            model1.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
//            model1.setToFormat("dd MMM yyyy");
//            invdate = invdate + DateTimeUtils.parseTwoDateFormats(model1);

            String invdate = "";

            // Input format
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            // Output format
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yy");
            try {
                //date = item_list_AR.get(i).getOid_InvoiceDueDate();
                Date date1 = inputFormat.parse(date);
                String formattedDate = outputFormat.format(date1);
                System.out.println(formattedDate);  // Output: 17 Jun 25
                date = formattedDate;
            } catch (ParseException e) {
                e.printStackTrace();
                date = date;
            }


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
    private boolean CheckDueDaysTempNew(long credilitlimitdays,String date) {

        boolean exceeded = false;

        if (masterList1.size() > 0) {
            String invdate = "";

            // Input format
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd");
            // Output format
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd MMM yy");
            try {
                //date = item_list_AR.get(i).getOid_InvoiceDueDate();
                Date date1 = inputFormat.parse(date);
                String formattedDate = outputFormat.format(date1);
                System.out.println(formattedDate);  // Output: 17 Jun 25
                date = formattedDate;
            } catch (ParseException e) {
                e.printStackTrace();
                date = date;
            }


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
            item_list.clear();
            masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
            //masterListOrderByBal.clear();
            //masterListOrderByBal = ARCollectionTableMasterAdapter.getARMasterDataOrderByBal(cusID);
            if (AutoChecked) {
                getCustomerDataAutoAllocate();
            } else {
                getCustomerData();

            }
//        tvAmount.setText(String.format("%s %s", getString(R.string.aed), getTotalBalance()));
            if (item_list.isEmpty()) {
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
            rlBack = albView.findViewById(R.id.rl_back);
            liAllocate = albView.findViewById(R.id.li_Auto_allocate);
            swAutoAllocate = albView.findViewById(R.id.sw_auto_allocate);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvAllocAmnt = findViewById(R.id.tv_allocation_amount);
            tvTotOutstandingAmnt = findViewById(R.id.tv_outstanding_amount);
            tvTotOutstandingCount = findViewById(R.id.tv_outstanding_count);
            tv_balance_amount = findViewById(R.id.tv_balance_amount);
            tv_initial_amount = findViewById(R.id.tv_initial_amount);
            tvTotalInvoicesCount = findViewById(R.id.tv_total_invoices_count);
            tvTotalOverdueCountTop = findViewById(R.id.tv_total_overdue_count_top);
            tvAllocatedPercentage = findViewById(R.id.tv_allocated_percentage);
            pbAllocation = findViewById(R.id.pb_allocation);
            btSave = findViewById(R.id.btn_confirm_ar_detail);
            ll_view_pdf = findViewById(R.id.ll_view_pdf);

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
        if (StartEndDayProcessSharedPref.getARManualAlloc().equals("N")){
            AutoChecked=true;
            swAutoAllocate.setChecked(true);
        }
    }


    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items_ar_collection_list);
            setCustomerLayoutManager();
            ar_adapter = new ArCollectionListManualAdapterNew(this, item_list, totalCollectedAmt);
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
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    // ARCollectionTabletTempAdapter.delete();
                    finish();
                }
            });

            ll_view_pdf.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(ArCollectionListManualActivitynew.this, com.product.sfa.PdfCreatorActivity.class);
                    intent.putExtra("pkey", String.valueOf(1));
                    intent.putExtra("custid", customer_id);
                    intent.putExtra("pageFlag", "aroOutstanding");
                    startActivity(intent);
                }
            });

            liAllocate.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.O)
                @Override
                public void onClick(View v) {
                    ARCollectionTabletTempAdapter.delete();
                    Log.d("test", "Clicked");
                    if (AutoChecked) {
                        AutoChecked = false;
                        swAutoAllocate.setChecked(false);
                    } else {
                        AutoChecked = true;
                        swAutoAllocate.setChecked(true);

                    }

                    getCustomerARDataFromDB(customer_id);
                    PlusPressed();
                }
            });

            btSave.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Double Sum = 0.00;
                    int pos = 0;
                    String bk = "N";
                    for (int i = 0; i < item_list.size(); i++) {
                        DecimalFormat decimalFormat = new DecimalFormat("#.##");
                        double allocatedAmount = Double.parseDouble(item_list.get(i).getAllocatedAmount());
                        double BalanceAmount = Double.parseDouble(item_list.get(i).getBalanceAmount());
//                    Log.d("getAllocatedAmount",String.valueOf(Double.parseDouble(decimalFormat.format(allocatedAmount))));
//                    Log.d("getBalanceAmount", String.valueOf(Double.parseDouble(decimalFormat.format(BalanceAmount))));
//                    if(Double.parseDouble(decimalFormat.format(allocatedAmount))<=Double.parseDouble(decimalFormat.format(BalanceAmount))){
//
//                        Sum += Double.parseDouble(decimalFormat.format(allocatedAmount));
//                    }
                        if (allocatedAmount <= BalanceAmount) {
                            Sum += allocatedAmount;
                        }
                    }
                    String sumValue = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Sum);
                    String totalCollect = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalCollectedAmt));

                    //if (Sum == Double.parseDouble(totalCollectedAmt)) {
                    if (sumValue.equals(totalCollect)) {
                        for (int i = 0; i < item_list.size(); i++) {
                            //ARCollectionTabletTempAdapter.updateInvoiceBalance(item_list.get(i).getInvoiceID(), item_list.get(i).getAllocatedAmount());
                            ARCollectionTabletTempAdapter.updateInvoiceBalance(item_list.get(i).getInvoiceNumber(), item_list.get(i).getAllocatedAmount());

                        }
                        if (AutoChecked) {
                            LoginSharedPref.setArChecked("Y");

                        } else {
                            LoginSharedPref.setArChecked("N");
                        }
                        Intent intent = new Intent();
                        intent.putExtra("pickId", "Y");
                        //intent.putExtra("Count", String.valueOf(selectedCount));
                        setResult(RESULT_OK, intent);
                        finish();
                    } else {
                        // if (Sum > Double.parseDouble(totalCollectedAmt))
                        if (Double.parseDouble(sumValue) > Double.parseDouble(totalCollect))
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Allocated_Amount_greater_Initial_amount), getResources().getString(R.string.ok), "", getResources().getString(R.string.ok), "");
                        else
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Allocated_Amount_greater_Initial_amount), getResources().getString(R.string.ok), "", getResources().getString(R.string.ok), "");

                    }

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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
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
            item_list.get(i).setAllocated("N");
        }
//        for (int i = 0; i < item_listOrderByBal.size(); i++) {
//            item_listOrderByBal.get(i).setAllocatedAmount("0.00");
//        }
    }

    private void allocateAmountsToInvoices(Double amt) {
        double total = amt;
        if(total!=0.00) {
            double minusBalTotal=0.0;
            if (item_list.size() > 0) {
                for (int i = 0; i < item_list.size(); i++) {
                    if(Double.parseDouble(item_list.get(i).balanceAmount)<0.0) {
                        minusBalTotal = minusBalTotal + Double.parseDouble(item_list.get(i).balanceAmount);
                    }







                }
            }
            if (item_list.size() > 0) {
                total=total-minusBalTotal;
                boolean doneflag=false;
                for (int i = 0; i < item_list.size(); i++) {
                    double balance = Double.parseDouble(item_list.get(i).balanceAmount);
                    if(balance>0.0) {

                        if(!doneflag) {
                            if (balance <= total) {
                                String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balance);
                                item_list.get(i).setAllocatedAmount(strTotal);
                                item_list.get(i).setAllocated("Y");
                                total = total - balance;
                            } else {
                                String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total);
                                item_list.get(i).setAllocatedAmount(strTotal);
                                item_list.get(i).setAllocated("Y");
                                total = 0;
                                //break;
                                doneflag = true;
                            }
                        }
                    }
                    else
                    {
                        String strTotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balance);
                        item_list.get(i).setAllocatedAmount(strTotal);
                        item_list.get(i).setAllocated("Y");
                    }
                }
            }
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

    @Override
    public void PlusPressed() {
        try {
            Double.parseDouble(totalCollectedAmt);
            Double allocated = 0.00;
            Double balance = 0.00;
            for (int i = 0; i < item_list.size(); i++) {
                String amt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(item_list.get(i).getAllocatedAmount()))));
                Log.d("amt", String.valueOf(amt));
                allocated += Double.parseDouble(amt);
                String amtNew = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (allocated)));
                allocated = Double.parseDouble(amtNew);
                Log.d("allocated", String.valueOf(allocated));
            }
            balance = Double.parseDouble(totalCollectedAmt) - allocated;
            Log.d("totalCollectedAmt", (totalCollectedAmt));
            Log.d("Allocated", String.valueOf(allocated));
            Log.d("balance", String.valueOf(balance));


            tv_initial_amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(totalCollectedAmt)));
            tv_balance_amount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (balance)));
            tvAllocAmnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (allocated)));
            tvTotOutstandingAmnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", getTotalBalance()));

            tvTotalInvoicesCount.setText(String.valueOf(item_list.size()));
            int overdueCount = 0;
            for(int i = 0; i < item_list.size(); i++) {
                if(item_list.get(i).getDueOverDueStatus() != null && item_list.get(i).getDueOverDueStatus().equals(getResources().getString(R.string.Overdue))) {
                    overdueCount++;
                }
            }
            tvTotalOverdueCountTop.setText(String.valueOf(overdueCount));
            
            if(Double.parseDouble(totalCollectedAmt) > 0) {
                double perc = (allocated / Double.parseDouble(totalCollectedAmt)) * 100;
                pbAllocation.setProgress((int) perc);
                tvAllocatedPercentage.setText(String.format(Locale.US, "%.2f%% " + getResources().getString(R.string.allocated), perc));
            } else {
                pbAllocation.setProgress(0);
                tvAllocatedPercentage.setText("0.00% " +getResources().getString(R.string.allocated)) ;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

        //item_list.get(pos).setAllocatedAmount((allocated));
        //ARCollectionTabletTempAdapter.updateInvoiceBalance(item_list.get(pos).getInvoiceID(),String.valueOf(allocated));

      //  ar_adapter.notifyDataSetChanged();
       // ARCollectionTableMasterAdapter.updateInvoiceBalance(item_list.get(pos).getInvoiceID(),item_list.get(pos).getAllocatedAmount());
    }

    @Override
    public void Allocate(int pos) {
        try {
            String flag = "Y";
            if (item_list.get(pos).getAllocated().equals("Y")) {
                item_list.get(pos).setAllocatedAmount("0.00");
                item_list.get(pos).setAllocated("N");
                flag = "N";
            }
            Double allocated = 0.00;
            Double balance = 0.00;
            for (int i = 0; i < item_list.size(); i++) {
                String amt = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(item_list.get(i).getAllocatedAmount()))));
                Log.d("amt", String.valueOf(amt));
                allocated += Double.parseDouble(amt);
                String amtNew = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (allocated)));
                allocated = Double.parseDouble(amtNew);
                Log.d("allocated", String.valueOf(allocated));
            }
            balance = Double.parseDouble(totalCollectedAmt) - allocated;
            String balanceNew = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (balance)));
            if (flag.equals("Y")) {
                if (allocated != Double.parseDouble(totalCollectedAmt)) {
                    if (allocated < 0) {
                        if (Double.parseDouble(item_list.get(pos).getBalanceAmount()) > allocated) {
                            item_list.get(pos).setAllocatedAmount("0.0");
                            item_list.get(pos).setAllocated("N");
                            //    Toast.makeText(this.getApplicationContext(), "-ve amount can be applied to -ve invoices.", Toast.LENGTH_SHORT).show();

                        } else {
                            item_list.get(pos).setAllocatedAmount(item_list.get(pos).getBalanceAmount());
                            item_list.get(pos).setAllocated("Y");
                        }
                    } else {
                        Log.d("balanceNew", balanceNew);
                        Log.d("getBalAmount", item_list.get(pos).getBalanceAmount());
                        if (Double.parseDouble(balanceNew) > Double.parseDouble(item_list.get(pos).getBalanceAmount())) {
                            item_list.get(pos).setAllocatedAmount(item_list.get(pos).getBalanceAmount());
                            item_list.get(pos).setAllocated("Y");
                        } else {
                            if (Double.parseDouble(balanceNew) < 0) {
                                if (Double.parseDouble(item_list.get(pos).getBalanceAmount()) > 0) {
                                    item_list.get(pos).setAllocatedAmount("0.0");
                                    item_list.get(pos).setAllocated("N");
                                    Toast.makeText(this.getApplicationContext(), "-ve amount can be applied to -ve invoices.", Toast.LENGTH_SHORT).show();

                                } else {
                                    item_list.get(pos).setAllocatedAmount(balanceNew);
                                    item_list.get(pos).setAllocated("Y");
                                }
                            } else {
                                item_list.get(pos).setAllocatedAmount(balanceNew);
                                item_list.get(pos).setAllocated("Y");
                            }
                        }
                    }


                } else {
                    Toast.makeText(this.getApplicationContext(), "You have allocated all the amount to invoices", Toast.LENGTH_SHORT).show();

                }
            }
            ar_adapter.notifyDataSetChanged();
            PlusPressed();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    /*

        @Override
    public void Allocate(int pos) {
        String flag="Y";
        if (item_list.get(pos).getAllocated().equals("Y")){
            item_list.get(pos).setAllocatedAmount("0.00");
            item_list.get(pos).setAllocated("N");
            flag="N";
        }
        Double allocated =0.00;
        Double balance =0.00;
        for (int i = 0; i < item_list.size(); i++) {
            String amt=  (String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (Double.parseDouble(item_list.get(i).getAllocatedAmount()))));
            Log.d("amt",String.valueOf(amt));
            allocated += Double.parseDouble(amt);
            String amtNew=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (allocated)));
            allocated=Double.parseDouble(amtNew);
            Log.d("allocated",String.valueOf(allocated));
        }
        balance = Double.parseDouble(totalCollectedAmt)-allocated;
        String balanceNew=(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", (balance)));
        if(flag.equals("Y")){
            if (allocated!=Double.parseDouble(totalCollectedAmt)){
                Log.d("balanceNew",balanceNew);
                Log.d("getBalAmount",item_list.get(pos).getBalanceAmount());
                if(Double.parseDouble(balanceNew)>Double.parseDouble(item_list.get(pos).getBalanceAmount())){
                    item_list.get(pos).setAllocatedAmount(item_list.get(pos).getBalanceAmount());
                }else{
                    item_list.get(pos).setAllocatedAmount(balanceNew);

                }
                item_list.get(pos).setAllocated("Y");
            }
        }
        ar_adapter.notifyDataSetChanged();
        PlusPressed();
    }


     */

}
