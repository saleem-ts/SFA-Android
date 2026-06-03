package com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail;


import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionListInvoiceAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;

import com.product.sfa.utils.sqlite.adapter.ARCollectionTabletTempAdapter;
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

public class ARCollectionInvoiceSummaryActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners{

    private final ArrayList<ArCollectionArrayList> item_list = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list1 = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_listOrderByBal = new ArrayList<>();
    private ArCollectionListInvoiceAdapter ar_adapter;
    private RecyclerView rvItems;
    ImageView ivBack;
    TextView tvActivityTitle, tvAllocAmnt,tvTotOutstandingAmnt,tv_initial_amount,tv_balance_amount;
    RelativeLayout rl_title,rlBack;
    View albView;
    private String customer_id, transaction_id, totalCollectedAmt, totalBalanceAmount,totOutstandingAmt,tempTable;
    CustomerDataModel cusData;
    Button btSave;



    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterList1 = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListOrderByBal = new ArrayList<>();

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_arcollection_invoice_summary);
            ARCollectionTabletTempAdapter.init(this);
            CustomerTableAdapter.init(this);
            cast();
            initValuesToViews();
            getIntentValues();
            initCustomerRecyclerView();
            getCustomerDataTable();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerDataTable() {
        try {
            double sum = 0.00;
            masterList1 = ARCollectionTabletTempAdapter.getARsummaryData(customer_id);
            for (int i = 0; i < masterList1.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setIndex(i);
                model.setInvoiceID(masterList1.get(i).getInvId());
                model.setInvoiceNumber(masterList1.get(i).getInvNumber());
                model.setInvoiceAmount(masterList1.get(i).getInvTotalAmt());
                model.setBalanceAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(masterList1.get(i).getInvBalance())));
                model.setAllocatedAmount(masterList1.get(i).getStatus());
                model.setInvoiceDate(masterList1.get(i).getDate());
                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                long creditlimitdays = Long.parseLong(cusData.getRcs_CreditDays());
                if (CheckDueDays(creditlimitdays, masterList1.get(i).getDate())) {
                    model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
                } else {
                    model.setDueOverDueStatus(getResources().getString(R.string.Due));

                }
                sum += Double.parseDouble(masterList1.get(i).getStatus());
                item_list.add(model);

            }
//        if (sum!=Double.parseDouble(totalCollectedAmt)){
//            ARCollectionTabletTempAdapter.delete();
//            item_list.clear();
//            getCustomerARDataFromDB(customer_id);
//        }else
            {
                ar_adapter.notifyDataSetChanged();
            }
            tvAllocAmnt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", sum));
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

    private void listeners() {

        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //ARCollectionTabletTempAdapter.delete();
                finish();
            }
        });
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
        tempTable=savedInstanceState.getString("tempTable");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("totalCollectedAmount", totalCollectedAmt);
        outState.putString("totOutstandingAmt", totOutstandingAmt);
        outState.putString("tempTable", tempTable);

    }


    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvAllocAmnt = findViewById(R.id.tv_allocation_amount);
            tvTotOutstandingAmnt = findViewById(R.id.tv_outstanding_amount);

            tv_balance_amount = findViewById(R.id.tv_balance_amount);
            tv_initial_amount = findViewById(R.id.tv_initial_amount);
            btSave = findViewById(R.id.btn_confirm_ar_detail);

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
            ar_adapter = new ArCollectionListInvoiceAdapter(this, item_list);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}