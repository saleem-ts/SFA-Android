package com.product.sfa.KPIs.OutstandingKpi;


import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.KPIs.TargetNdGoals.IntegerValueFormatter;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionTabletTempAdapter;
import com.product.sfa.utils.sqlite.adapter.AdvancePaymentHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARRequestsKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteWiseARTag;
import static com.product.sfa.utils.volley.Constants.SelectLoadReqPDFTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelOutstandingPDF;
import static com.product.sfa.utils.volley.ConstantsNew.SelOutstandingPDFKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelOutstandingPDFTag;

public class OustandingDOActivity extends AppCompact  implements  CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionArrayList> arList = new ArrayList<>();
    OutstandingDOAdapter outstandingDOAdapter;

    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack,rl_outstanding_report;
    ImageView iv_menu;
    TextView tvAppBarTitle, tvNoData,tvCount,tv_outstanding_total_invoice_value,tv_outstanding_due_value,tv_outstanding_overdue_value;
    LanguageManager languageManager;
    ProgressBar progressBar;
    LinearLayout ll_outstanding_sales,ll_outstanding_overdue;
    private PieChart pie_load_report;
    int Due,Overdue;
    RadioButton rbAllStatus,rbDue,rbOverDue;
    RadioGroup rgStatusFilter;

    public String selectedCustomerId = "";
    String frompage,customer_id;
    String selectedStatus;


    Spinner customerSpinner;
    SpinnerAdapter spinnerAdapterCustomer;
    ArrayList<SpinnerDataModel> customerList;
boolean isDataLoaded=false;
    private HashMap<String, CustomerDataModel> customerMap = new HashMap<>();


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_oustanding_d_o);
        ARCollectionHeaderTableAdapter.init(this);
        ARCollectionTableMasterAdapter.init(this);
        CustomerTableAdapter.init(this);
        cast();
        getIntentValues();
        initValuesToViews();
        initItemsRecylerView();
        loadAllCustomers();
        getCustomerARDataFromDB();
        setSpinnerCategory();
        lisners();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("frompage")) {
            frompage = getIntent().getStringExtra("frompage");
            customer_id = getIntent().getStringExtra("customer_id");


        } else {
            throw new RuntimeException("No data has been send via intent");
        }
    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.outstanding));
        iv_menu.setVisibility(View.VISIBLE);
        if(frompage.equals("insideCustomer"))
            selectedCustomerId=customer_id;
        else
            selectedCustomerId="";
    }


    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata_In_Range);
        tvCount = findViewById(R.id.tv_In_Range_count);
        iv_menu = inventView.findViewById(R.id.iv_menu);

        customerSpinner = findViewById(R.id.sp_customer);
        customerList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);

        rl_outstanding_report = findViewById(R.id.rl_outstanding_report);
        tv_outstanding_total_invoice_value = findViewById(R.id.tv_outstanding_total_invoice_value);
        tv_outstanding_due_value = findViewById(R.id.tv_outstanding_due_value);
        tv_outstanding_overdue_value = findViewById(R.id.tv_outstanding_overdue_value);
        ll_outstanding_sales = findViewById(R.id.ll_outstanding_sales);
        ll_outstanding_overdue = findViewById(R.id.ll_outstanding_overdue);
        pie_load_report = findViewById(R.id.pie_load_report);
        rgStatusFilter = findViewById(R.id.rgStatusFilter);
        rbAllStatus = findViewById(R.id.rbAll);
        rbDue = findViewById(R.id.rbDue);
        rbOverDue = findViewById(R.id.rbOverDue);

    }
    private void loadAllCustomers() {
        // Get all customers at once
        ArrayList<CustomerDataModel> allCustomers = CustomerTableAdapter.getAllCustomers();
        for (CustomerDataModel c : allCustomers) {
            customerMap.put(c.getCus_ID(), c);
        }
    }
    private String getCustomerName(String id) {
        CustomerDataModel c = customerMap.get(id);
        if (c == null) return "";
        return languageManager.getLang().equals("en") ? c.getCus_Name() : c.getCusNameArabic();
    }

    private String getCustomerCode(String id) {
        CustomerDataModel c = customerMap.get(id);
        if (c == null) return "";
        return c.getCus_Code();
    }

    private void setSpinnerCategory() {
        customerList.clear();
        ArrayList<CustomerDataModel> sections = ARCollectionTableMasterAdapter.getCustomerData();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_customer));
        customerList.add(dataModel);
        for (int i = 0; i < sections.size(); i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            if(languageManager.getLang().equals("en")) {
                model.setName(sections.get(i).getCus_Code()+"-"+sections.get(i).getCus_Name());
            }else if(languageManager.getLang().equals("ar")){
                model.setName(sections.get(i).getCus_Code()+"-"+sections.get(i).getCusNameArabic());
            }
            model.setId(sections.get(i).getCus_ID());



            customerList.add(model);
        }

        spinnerAdapterCustomer = new SpinnerAdapter(OustandingDOActivity.this, customerList);
        customerSpinner.setAdapter(spinnerAdapterCustomer);

        if (selectedCustomerId != null && !selectedCustomerId.equals("0")) {
            for (int i = 0; i < customerList.size(); i++) {
                if (customerList.get(i).getId().equals(selectedCustomerId)) {
                    customerSpinner.setSelection(i);
                    break;
                }
            }
        }
    }
    private void applyFilters() {
//        String selectedCustomer = customerList.get(customerSpinner.getSelectedItemPosition()).getId();
        selectedCustomerId = customerList.get(customerSpinner.getSelectedItemPosition()).getId();

        if (rbAllStatus.isChecked()) {
            selectedStatus = "all";
        } else if (rbDue.isChecked()) {
            selectedStatus = "due";
        } else {
            selectedStatus = "overdue";
        }

        filterData(selectedCustomerId, selectedStatus);
    }
    private void filterData(String customerId, String status) {
        ArrayList<ArCollectionArrayList> filteredList = new ArrayList<>();

        for (ArCollectionArrayList item : arList) {

            boolean match = true;

            // Customer filter
            if (!customerId.equals("0") && !item.getCustomer_id().equals(customerId)) {
                match = false;
            }

            // Status filter
            if (!status.equals("all")) {
                if (!item.getDueOverDueStatus().equalsIgnoreCase(status)) {
                    match = false;
                }
            }

            if (match) {
                filteredList.add(item);
            }
        }

        // Update adapter or chart
        outstandingDOAdapter.updateList(filteredList);
        tvCount.setText(String.valueOf(filteredList.size()));

        // ✅ Reset previous totals
        Due = 0;
        Overdue = 0;

        // ✅ Recalculate totals from filtered list
        double totalDueAmt = 0.0;
        double totalOverdueAmt = 0.0;

        for (ArCollectionArrayList item : filteredList) {
            if (item.getDueOverDueStatus().equals(getResources().getString(R.string.Due))) {
                totalDueAmt += Double.parseDouble(item.getBalAmount());
                Due++;
            } else if (item.getDueOverDueStatus().equals(getResources().getString(R.string.Overdue))) {
                totalOverdueAmt += Double.parseDouble(item.getBalAmount());
                Overdue++;
            }
        }

        // ✅ Update UI values
        double total = totalDueAmt + totalOverdueAmt;
        tv_outstanding_due_value.setText(Due + "/" + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalDueAmt));
        tv_outstanding_overdue_value.setText(Overdue + "/" + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalOverdueAmt));
        tv_outstanding_total_invoice_value.setText((Due + Overdue) + "/" + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total));

        // ✅ Refresh Pie Chart (uses new Due/Overdue)
        setPieChartReport();

        // ✅ No data case
        if (filteredList.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }

    }



    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_out_due_over);
        setCustomerLayoutManager();
        outstandingDOAdapter = new OutstandingDOAdapter(this, arList);
        rvItems.setAdapter(outstandingDOAdapter);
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
//    //Outstanding
//    @RequiresApi(api = Build.VERSION_CODES.O)
//    private void getCustomerARDataFromDB() {
//        try {
//            masterList.clear();
//            masterList = ARCollectionTableMasterAdapter.getARMasterData1();
//            getCustomerData();
//        }
//        catch (Exception e){
//            showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "","");
//        }
//
//    }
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


//    @RequiresApi(api = Build.VERSION_CODES.O)
//    private void getCustomerData() {
//        clearData();
//        for (int i = 0; i < masterList.size(); i++) {
//            ArCollectionArrayList model = new ArCollectionArrayList();
//            model.setInvoiceNumber(masterList.get(i).getInvNumber());
//            model.setBalanceAmount(masterList.get(i).getInvBalance());
//            model.setInvAmount(masterList.get(i).getInvTotalAmt());
//            model.setDate(masterList.get(i).getDate());
//            model.setCustomer_id(masterList.get(i).getCustomer_id());
//            model.setCustomer_name(CustomerTableAdapter.getSingleCustomerName(masterList.get(i).getCustomer_id()));
//            model.setCustomer_code(CustomerTableAdapter.getSingleCustomerCode(masterList.get(i).getCustomer_id()));
//            if (CheckDueDays(Long.parseLong(masterList.get(i).getCustomer_credit_days()),masterList.get(i).getDate())) {
//                model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
//            }else {
//                model.setDueOverDueStatus(getResources().getString(R.string.Due));
//
//            }
//            model.setBalAmount(masterList.get(i).getInvBalance());
//            arList.add(model);
//        }
//        outstandingDOAdapter.notifyDataSetChanged();
//        tvCount.setText(String.valueOf(arList.size()));
//        getCustomerARDataFromDB1();
//
//
//
//    }
@RequiresApi(api = Build.VERSION_CODES.O)
private void getCustomerARDataFromDB() {
    try {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData1();

        // Process in background
        new Thread(() -> getCustomerDataInBackground()).start();

    } catch (Exception e) {
        showAlertDialog(getString(R.string.Alert), String.valueOf(e), getString(R.string.ok), "", "", "");
    }
}

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void getCustomerDataInBackground() {
        ArrayList<ArCollectionArrayList> tempList = new ArrayList<>();

        // Optional: Preload all customer names/codes to avoid repeated DB queries

        for (int i = 0; i < masterList.size(); i++) {
            ArCollectionArrayList model = new ArCollectionArrayList();
            model.setInvoiceNumber(masterList.get(i).getInvNumber());
            model.setBalanceAmount(masterList.get(i).getInvBalance());
            model.setInvAmount(masterList.get(i).getInvTotalAmt());
            model.setDate(masterList.get(i).getDate());
            model.setCustomer_id(masterList.get(i).getCustomer_id());

            model.setCustomer_name(getCustomerName(masterList.get(i).getCustomer_id()));
            model.setCustomer_code(getCustomerCode(masterList.get(i).getCustomer_id()));

            if (CheckDueDays(Long.parseLong(masterList.get(i).getCustomer_credit_days()), masterList.get(i).getDate())) {
                model.setDueOverDueStatus(getResources().getString(R.string.Overdue));
            } else {
                model.setDueOverDueStatus(getResources().getString(R.string.Due));
            }

            model.setBalAmount(masterList.get(i).getInvBalance());
            tempList.add(model);
        }

        // Update UI on main thread
        runOnUiThread(() -> {
            arList.clear();
            arList.addAll(tempList);
            outstandingDOAdapter.notifyDataSetChanged();
            tvCount.setText(String.valueOf(arList.size()));
            getCustomerARDataFromDB1(); // update totals and pie chart
            isDataLoaded = true; // now spinner/filter listeners will work
            if (arList.isEmpty()) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }

            // ✅ Add this line to show filtered/default data on load
            applyFilters();
        });
    }
    private void getCustomerARDataFromDB1(){
        double totalDueAmt = 0.0;
        double totalOverdueAmt = 0.0;
        for (int i=0; i<arList.size();i++){
            if (arList.get(i).getDueOverDueStatus().equals(getResources().getString(R.string.Due))){
                double dueAmount = Double.parseDouble(arList.get(i).getBalAmount());
                totalDueAmt += dueAmount;
                Due++;
            }
            else {
                double overdueAmount = Double.parseDouble(arList.get(i).getBalAmount());
                totalOverdueAmt += overdueAmount;
                Overdue++;

            }
        }
        double total= totalDueAmt+totalOverdueAmt;



        tv_outstanding_due_value.setText(Due+"/"+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalDueAmt));
        tv_outstanding_overdue_value.setText(Overdue+"/"+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",totalOverdueAmt));
        tv_outstanding_total_invoice_value.setText(Due+Overdue + "/" + String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",total));

        setPieChartReport();
    }

    private void drawPieChartOutstanding(ArrayList<PieEntry> entries,
                                         PieChart pieChart, String chartName, int[] colorArray) {


        PieDataSet pieDataSet = new PieDataSet(entries, chartName);

        PieData data = new PieData(pieDataSet);
        pieChart.setData(data); // set the data and list of labels into chart
        pieChart.getDescription().setText("");  // set the description
        pieDataSet.setColors(colorArray);
        pieChart.getLegend().setEnabled(false);
        data.setValueTextColor(Color.BLACK);
        data.setValueTextSize(10f);
        data.setValueFormatter(new IntegerValueFormatter());

        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);

    }

    private void clearData() {
        arList.clear();
        outstandingDOAdapter.notifyDataSetChanged();
    }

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

    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });



        iv_menu.setOnClickListener(v -> {
//            viewPopUp = v;
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                PopupMenu menuObject = new PopupMenu(this, v);
                menuObject.inflate(R.menu.pdf_menu_van);

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                getDownloadPdf();
                                return true;
                        }
                        return true;
                    }
                });
                menuObject.show();
            }
            else
            {

            }


        });
        customerSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                applyFilters();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        rgStatusFilter.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                applyFilters();
            }
        });

    }
    private void getDownloadPdf() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
//            if(selectedCustomerId.equals("0"))
//                selectedCustomerId="";

            if(!progressBar.isShowing()&& !(isFinishing())) {
                progressBar.setCancelable(false);
                progressBar.show();
            }


            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelOutstandingPDF)
                    .setTag(SelOutstandingPDFTag)
                    .setListener(this)
                    .setKeys(SelOutstandingPDFKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),selectedCustomerId,selectedStatus})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void setPieChartReport() {

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        try {
//            if (Integer.parseInt(String.valueOf(Overdue)) > 0 &&
//                    Integer.parseInt(String.valueOf(Due)) > 0){
//                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Overdue)), ""));
//                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Due)), ""));
//                drawPieChartOutstanding(entries, pie_load_report, "",
//                        getResources().getIntArray(R.array.load_colors_yrO));
//            } else if (Integer.parseInt(String.valueOf(Overdue)) == 0 &&
//                    Integer.parseInt(String.valueOf(Due)) > 0 ) {
//
//
//                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Due)), ""));
//                drawPieChartOutstanding(entries, pie_load_report, "",
//                        getResources().getIntArray(R.array.load_colors_yrDue));
//            }else if (Integer.parseInt(String.valueOf(Overdue)) > 0 &&
//                    Integer.parseInt(String.valueOf(Due)) == 0 ) {
//                entries.add(new PieEntry(Integer.parseInt(String.valueOf(Overdue)), ""));
//                drawPieChartOutstanding(entries, pie_load_report, "",
//                        getResources().getIntArray(R.array.load_colors_yrOverDue));
//            }
            pie_load_report.clear();
            if (Overdue > 0 && Due > 0) {
                entries.add(new PieEntry(Overdue, ""));
                entries.add(new PieEntry(Due, ""));
                drawPieChartOutstanding(entries, pie_load_report, "",
                        getResources().getIntArray(R.array.load_colors_yrO));
            } else if (Overdue == 0 && Due > 0) {
                entries.add(new PieEntry(Due, ""));
                drawPieChartOutstanding(entries, pie_load_report, "",
                        getResources().getIntArray(R.array.load_colors_yrDue));
            } else if (Overdue > 0 && Due == 0) {
                entries.add(new PieEntry(Overdue, ""));
                drawPieChartOutstanding(entries, pie_load_report, "",
                        getResources().getIntArray(R.array.load_colors_yrOverDue));
            }else {
                // No data → blank chart
                pie_load_report.clear();
            }
            pie_load_report.notifyDataSetChanged();
            pie_load_report.invalidate();
        }catch (Exception e){}
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(String.valueOf(tag).equals(SelOutstandingPDFTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                Toast.makeText(this, getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later), Toast.LENGTH_SHORT).show();

            } else {
                String res = response;
                try {
                    JSONObject jsonObject = new JSONObject(res);
                    // Extract values from the JSON
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    JSONObject resultObject = resultArray.getJSONObject(0); // Assuming there's only one PDF URL
                    String pdfUrl = resultObject.getString("PDFurl");
//                    String status = resultObject.getString("Status");

//                    if (status.equals("success")) {
                        try {
                            Intent intent = new Intent(Intent.ACTION_VIEW);
                            intent.setDataAndType(Uri.parse(pdfUrl), "application/pdf");
                            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                            startActivity(intent);
                        } catch (ActivityNotFoundException e) {
                            Toast.makeText(this, getResources().getString(R.string.No_PDF_viewer_found), Toast.LENGTH_SHORT).show();
                        }
//                    } else {
//                        Toast.makeText(this, getResources().getString(R.string.not_approved_request), Toast.LENGTH_SHORT).show();
//                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelOutstandingPDFTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }
}