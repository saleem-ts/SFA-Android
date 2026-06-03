package com.product.sfa.customer.customeroperation.KPI.lastvisit.salesheaderlv;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderSalesPHP;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderSalesRequestKeys;
import static com.product.sfa.utils.volley.Constants.lastVisitHeaderSalesTag;

public class SalesInvoiceLVActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<SalesHeaderDataModel> salesHeaderArrayList = new ArrayList<>();


    private RecyclerView rvSalesJobInvoicList;
    ImageView ivBack;
    ImageView ivSalesChecked, ivGdRtnChecked, ivBdRtnChecked, ivFocChecked;
    Boolean salesChecked = true, gdRtnChecked = true, bdRtnChecked = true, focChecked = true;
    TextView tvActivityTitle, tvNoData, tvSalesCount, tvSalesAmount,tvDate,tvTime;
    RelativeLayout rl_title,rlBack;
    View albView;
    private SalesInvoiceLVAdapter salesInvoiceLVAdapter;
    ProgressBar progressBar;
    String customer_id,date,time,page;
    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_sales_invoice_last_visit);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLastVisitData();
            listeners();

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

    @Override
    public void onBackPressed() {
        finish();
    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            page = getIntent().getStringExtra("page");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        page = savedInstanceState.getString("page");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("page", page);
    }

    private void getLastVisitData() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + lastVisitHeaderSalesPHP)
                        .setListener(this)
                        .setKeys(lastVisitHeaderSalesRequestKeys)
                        .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), customer_id, getString(R.string.datakey)})
                        .setTag(lastVisitHeaderSalesTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }

            tvDate.setText(date);
            tvTime.setText(time);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_sales_invoice_last_visit);
            rvSalesJobInvoicList = findViewById(R.id.rv_sales_invoice_last_visit);
            ivSalesChecked = findViewById(R.id.iv_sales_checked_sales_invoice_last_visit);
            ivGdRtnChecked = findViewById(R.id.iv_gd_return_checked_sales_invoice_last_visit);
            ivBdRtnChecked = findViewById(R.id.iv_bd_return_checked_sales_invoice_last_visit);
            ivFocChecked = findViewById(R.id.iv_foc_checked_sales_invoice_last_visit);
            tvSalesCount = findViewById(R.id.tv_count_sales_invoice_last_visit);
            tvSalesAmount = findViewById(R.id.tv_amount_sales_invoice_last_visit);
            tvDate = findViewById(R.id.tv_date_sales_invoice_last_visit);
            tvTime = findViewById(R.id.tv_time_sales_invoice_last_visit);
            progressBar = new ProgressBar(this);

            new DismissKeyboard(this, findViewById(R.id.rl_sales_invoice_last_visit));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getText(R.string.Last_Visit));
            ivSalesChecked.setImageResource(R.drawable.selected);
            ivGdRtnChecked.setImageResource(R.drawable.selected);
            ivBdRtnChecked.setImageResource(R.drawable.selected);
            ivFocChecked.setImageResource(R.drawable.selected);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvSalesJobInvoicList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            salesInvoiceLVAdapter = new SalesInvoiceLVAdapter(this, salesHeaderArrayList, page);
            rvSalesJobInvoicList.setAdapter(salesInvoiceLVAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void clearData() {
        salesHeaderArrayList.clear();
        salesInvoiceLVAdapter.notifyDataSetChanged();
    }


    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            ivSalesChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (salesChecked) {
                        salesChecked = false;
                        ivSalesChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        salesChecked = true;
                        ivSalesChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
            ivBdRtnChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (bdRtnChecked) {
                        bdRtnChecked = false;
                        ivBdRtnChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        bdRtnChecked = true;
                        ivBdRtnChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
            ivGdRtnChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (gdRtnChecked) {
                        gdRtnChecked = false;
                        ivGdRtnChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        gdRtnChecked = true;
                        ivGdRtnChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
            ivFocChecked.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (focChecked) {
                        focChecked = false;
                        ivFocChecked.setImageResource(R.drawable.unselected);
                        salesInvoiceLVAdapter.updateList(filter());
                    } else {
                        focChecked = true;
                        ivFocChecked.setImageResource(R.drawable.selected);
                        salesInvoiceLVAdapter.updateList(filter());
                    }
                }

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private ArrayList<SalesHeaderDataModel> filter() {
        Double totalamt = 0.00;
        int k = 0;
        HashSet<SalesHeaderDataModel> filterSet = new HashSet<>(); // Use HashSet to avoid duplicates

        for (SalesHeaderDataModel item : salesHeaderArrayList) {
            boolean isAdded = false; // Flag to count unique entries

            if (salesChecked && !item.getSalesAmount().isEmpty() && item.getTransType().contains("SL")) {
                filterSet.add(item);
                isAdded = true;
            }
            if (gdRtnChecked && !item.getGdAmount().isEmpty() && item.getTransType().contains("GR")) {
                filterSet.add(item);
                isAdded = true;
            }
            if (bdRtnChecked && !item.getBdAmount().isEmpty() && item.getTransType().contains("BR")) {
                filterSet.add(item);
                isAdded = true;
            }
            if (focChecked && !item.getFcAmount().isEmpty() && item.getTransType().contains("FC")) {
                filterSet.add(item);
                isAdded = true;
            }

            if (isAdded) {
                k++; // Count unique items
            }
        }

        ArrayList<SalesHeaderDataModel> filterList = new ArrayList<>(filterSet); // Convert HashSet to ArrayList

        // Update UI
        tvSalesCount.setText(String.valueOf(k));
        tvSalesAmount.setText(String.format(Locale.US, "%,."+ StartEndDayProcessSharedPref.getDecimalcount() + "f", totalamt) + " ");

        return filterList;
    }


//    private ArrayList<SalesHeaderDataModel> filter() {
//        Double totalamt = 0.00;
//        int k = 0;
//        int m = 0;
//        ArrayList<SalesHeaderDataModel> filerList = new ArrayList<>();
//        for (int i = 0; i < salesHeaderArrayList.size(); i++) {
//            m = 0;
//
//            if (salesChecked) {
//                if (!salesHeaderArrayList.get(i).getSalesAmount().equals("")) {
//                    if (Double.parseDouble(salesHeaderArrayList.get(i).getSalesAmount()) != 0) {
//                        totalamt = totalamt + Double.parseDouble(salesHeaderArrayList.get(i).getSalesAmount());
//
//
//                        if(m==0)
//                        {
//                            m = 1;
//                            k = k + 1;
//                            filerList.add(salesHeaderArrayList.get(i));
//                        }
////                        continue;
//                    }
//                }
//
//            }
//            if (gdRtnChecked) {
//                if (!salesHeaderArrayList.get(i).getGdAmount().equals("")) {
//                    if (Double.parseDouble(salesHeaderArrayList.get(i).getGdAmount()) != 0) {
//                        totalamt = totalamt + Double.parseDouble(salesHeaderArrayList.get(i).getGdAmount());
//
//                        if(m==0)
//                        {
//                            m = 1;
//                            k = k + 1;
//                            filerList.add(salesHeaderArrayList.get(i));
//                        }
////                        continue;
//                    }
//
//                }
//            }
//            if (bdRtnChecked) {
//                if (!salesHeaderArrayList.get(i).getBdAmount().equals("")) {
//                    if (Double.parseDouble(salesHeaderArrayList.get(i).getBdAmount()) != 0) {
//                        totalamt = totalamt + Double.parseDouble(salesHeaderArrayList.get(i).getBdAmount());
//
//
//                        if(m==0)
//                        {
//                            m = 1;
//                            k = k + 1;
//                            filerList.add(salesHeaderArrayList.get(i));
//                        }
////                        continue;
//                    }
//
//                }
//            }
//            if (focChecked) {
//                if (!salesHeaderArrayList.get(i).getFcAmount().equals("")) {
//                    if (Double.parseDouble(salesHeaderArrayList.get(i).getFcAmount()) != 0) {
//                        filerList.add(salesHeaderArrayList.get(i));
//                        if(m==0)
//                        {
//                            m = 1;
//                            k = k + 1;
//                            filerList.add(salesHeaderArrayList.get(i));
//                        }
////                        continue;
//                    }
//
//                }
//            }
//
//        }
//        tvSalesCount.setText(String.valueOf(k));
//        tvSalesAmount.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", totalamt) + " ");
//        return filerList;
//    }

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
        if (String.valueOf(tag).equals(Constants.lastVisitHeaderSalesTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.lastVisitHeaderSalesPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastVisitHeaderSalesJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    clearData();
                    double total = 0.00;
                    for (int i = 0; i < res.length; i++) {
                        SalesHeaderDataModel model = new SalesHeaderDataModel();
                        model.setSalId(res[i][0]);
                        model.setSaleNumber(res[i][1]);
                        model.setCreatedDate(res[i][2]);
                        model.setCreatedTime(res[i][3]);
                        model.setTransType(res[i][9]);
                        model.setSalesAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][4]))));
                        model.setGdAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][5]))));
                        model.setBdAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][7]))));
                        model.setFcAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][6]))));
                        model.setTotInvAmnt(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",(Double.parseDouble(res[i][8]))));
                        salesHeaderArrayList.add(model);
                        total = total + (Double.valueOf(res[i][4]) + Double.valueOf(res[i][5]) + Double.valueOf(res[i][6]) + Double.valueOf(res[i][7])) ;
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvSalesCount.setText(String.valueOf(salesHeaderArrayList.size()));
//                    tvSalesAmount.setText(String.format("%.2f", total) + " ");
                    tvSalesAmount.setText(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total) + " ");
                    salesInvoiceLVAdapter.notifyDataSetChanged();
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastVisitHeaderSalesPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (String.valueOf(tag).equals(lastVisitHeaderSalesTag)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.lastVisitHeaderSalesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
}