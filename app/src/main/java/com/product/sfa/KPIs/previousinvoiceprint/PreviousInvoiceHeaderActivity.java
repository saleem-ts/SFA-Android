package com.product.sfa.KPIs.previousinvoiceprint;


import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.BluetoothDevicesListPreviousInvoiceActivity;
import com.product.sfa.Print;
import com.product.sfa.PrintPreviousData;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.SalesJobHomeActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4PreviousInvoicePrinter;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PreviousInvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PreviousInvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageMerchandisingTableAdapter;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import static com.product.sfa.utils.volley.Constants.GetInvoiceHeaderKPITag;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceDetailKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceDetailPhp;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceDetailTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceHeaderKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceHeaderPhp;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelPrevInvoiceHeaderTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelRouteCustomerKeys;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelRouteCustomerPhp;
import static com.product.sfa.utils.volley.ConstantsNew.GetSelRouteCustomerTag;

public class PreviousInvoiceHeaderActivity extends AppCompatActivity implements KPIPreviousInvoiceListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, PrintPreviousData.PrintCallBack, Rp4PreviousInvoicePrinter.Rp4PrinterCallBack {

    private ArrayList<SalesHeaderDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private static PreviousInvoiceHeaderActivity activity;
    RelativeLayout rlBack;
    TextView tvAppBarTitle, tvNoData, tvFromDate, tvToDate,tvInvCount;
    PreviousInvoiceHeaderAdapter InvoiceAdapter;
    LanguageManager languageManager;
    ProgressBar progressBar;
    EditText etSearch;
    ImageView ivSearch, ivClear;
    Spinner sectionSpinner;
    SpinnerAdapter spinnerAdapterSection;
    ArrayList<SpinnerDataModel> sectionList;
    String cusId = "", fromDate = "", toDate = "";
    CardView cvDate1, cvDate2;
    private Calendar fromCal = Calendar.getInstance();
    private Calendar toCal = Calendar.getInstance();

    private final SimpleDateFormat sdf =
            new SimpleDateFormat("dd-MM-yyyy", Locale.getDefault());
    private final SimpleDateFormat apiDateFormat =
            new SimpleDateFormat("yyyyMMdd", Locale.getDefault());


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try{


        PreviousInvoiceHeaderTableAdapter.init(this);
        PreviousInvoiceDetailTableAdapter.init(this);
        setContentView(R.layout.activity_previous_invoice_header);
        cast();
        initValuestoviews();
        initItemsRecylerView();
        getCustomerData();
        setDefaultYesterdayDate();
        lisners();
        getInvoiceData();
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    @Override
    protected void onResume() {
        super.onResume();

    }


    private void setDefaultYesterdayDate() {

        fromCal = Calendar.getInstance();
        toCal = Calendar.getInstance();

        // Yesterday
        fromCal.add(Calendar.DAY_OF_MONTH, -1);
        toCal.add(Calendar.DAY_OF_MONTH, -1);

        // Set text
        tvFromDate.setText(sdf.format(fromCal.getTime()));
        tvToDate.setText(sdf.format(toCal.getTime()));

        fromDate = apiDateFormat.format(fromCal.getTime());
        toDate = apiDateFormat.format(toCal.getTime());

    }


    private void initValuestoviews() {
        tvAppBarTitle.setText(R.string.print_previous_invoices);

    }


    private void lisners() {
        try{
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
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
                    InvoiceAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    InvoiceAdapter.updateList(item_list);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        cvDate1.setOnClickListener(v -> {
            openFromDatePicker();
        });
        cvDate2.setOnClickListener(v -> {
            openToDatePicker();
        });
        sectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                cusId=sectionList.get(sectionSpinner.getSelectedItemPosition()).getId();

                getInvoiceData();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }
    }


    private void openFromDatePicker() {

        Calendar maxDate = Calendar.getInstance();
        maxDate.add(Calendar.DAY_OF_MONTH, -1); // yesterday

        Calendar minDate = Calendar.getInstance();
        minDate.add(Calendar.DAY_OF_MONTH, -31); // 30 days before yesterday

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    fromCal.set(year, month, dayOfMonth);
                    tvFromDate.setText(sdf.format(fromCal.getTime()));

                    // 🔒 Auto-adjust TO date
                    adjustToDateAfterFromChange();
                    fromDate = apiDateFormat.format(fromCal.getTime());

                    getInvoiceData();
                },
                fromCal.get(Calendar.YEAR),
                fromCal.get(Calendar.MONTH),
                fromCal.get(Calendar.DAY_OF_MONTH)
        );

        dialog.getDatePicker().setMaxDate(maxDate.getTimeInMillis());
        dialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
        dialog.show();
    }

    private void openToDatePicker() {

        // Min = FROM date
        Calendar minDate = (Calendar) fromCal.clone();

        // Max = FROM + 7 days OR yesterday (whichever is smaller)
        Calendar maxAllowed = (Calendar) fromCal.clone();
        maxAllowed.add(Calendar.DAY_OF_MONTH, 7);

        Calendar yesterday = Calendar.getInstance();
        yesterday.add(Calendar.DAY_OF_MONTH, -1);

        if (maxAllowed.after(yesterday)) {
            maxAllowed = yesterday;
        }

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    toCal.set(year, month, dayOfMonth);
                    tvToDate.setText(sdf.format(toCal.getTime()));

                    toDate = apiDateFormat.format(toCal.getTime());

                    getInvoiceData();
                },
                toCal.get(Calendar.YEAR),
                toCal.get(Calendar.MONTH),
                toCal.get(Calendar.DAY_OF_MONTH)
        );

        dialog.getDatePicker().setMinDate(minDate.getTimeInMillis());
        dialog.getDatePicker().setMaxDate(maxAllowed.getTimeInMillis());
        dialog.show();
    }

    private void adjustToDateAfterFromChange() {

        Calendar maxToDate = (Calendar) fromCal.clone();
        maxToDate.add(Calendar.DAY_OF_MONTH, 7);

        Calendar yesterday = Calendar.getInstance();
        yesterday.add(Calendar.DAY_OF_MONTH, -1);

        if (maxToDate.after(yesterday)) {
            maxToDate = yesterday;
        }

        // If current TO date is invalid, reset it
        if (toCal.before(fromCal) || toCal.after(maxToDate)) {
            toCal.setTime(fromCal.getTime());
            tvToDate.setText(sdf.format(toCal.getTime()));
        }
    }


    private void cast() {
        inventView = findViewById(R.id.rl_Order_kpi_activity_parent);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvNoData = inventView.findViewById(R.id.tv_nodata_Invoice_kpi);
        ivSearch = findViewById(R.id.iv_search_ar_collection_home_history);
        etSearch = findViewById(R.id.tv_search_ar_collection_home_history);
        ivClear = findViewById(R.id.iv_clear_ar_collection_home_history);
        cvDate1 = findViewById(R.id.cv_date_ar_mtd_header);
        cvDate2 = findViewById(R.id.cv_date2_ar_mtd_header);
        tvFromDate = findViewById(R.id.tv_date_ar_mtd_header);
        tvToDate = findViewById(R.id.tv_date2_ar_mtd_header);
        sectionSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
        tvInvCount = findViewById(R.id.tv_invoice_count);
        sectionList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }


    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_Invoice_kpi);
        setCustomerLayoutManager();
        InvoiceAdapter = new PreviousInvoiceHeaderAdapter(this, item_list);
        rvItems.setAdapter(InvoiceAdapter);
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

    private void getInvoiceData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetSelPrevInvoiceHeaderPhp)
                    .setTag(GetSelPrevInvoiceHeaderTag)
                    .setListener(this)
                    .setKeys(GetSelPrevInvoiceHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), cusId, "", fromDate, toDate})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void getCustomerData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetSelRouteCustomerPhp)
                    .setTag(GetSelRouteCustomerTag)
                    .setListener(this)
                    .setKeys(GetSelRouteCustomerKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        if (GetSelPrevInvoiceHeaderTag.equals(tag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                tvNoData.setVisibility(View.VISIBLE);
                item_list.clear();
                InvoiceAdapter.notifyDataSetChanged();
                tvInvCount.setText(String.valueOf(item_list.size()));
            } else {
                tvNoData.setVisibility(View.GONE);
                item_list.clear();
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetSelPrevInvoiceHeaderJson,
                        Constants.JSON_ARRAY_RESULT);
                for (int i = 0; i < res.length; i++) {
                    SalesHeaderDataModel model = new SalesHeaderDataModel();
                    model.setTransactionID(res[i][0]);
                    model.setSaleNumber(res[i][1]);
                    if (languageManager.getLang().equals("en")) {
                        model.setCusName(res[i][2]);

                    } else {
                        model.setCusName(res[i][3]);

                    }
                    model.setVoidFlag(res[i][7]);
                    model.setCusCode(res[i][4]);
                    model.setTransactiobDate(res[i][5]);
                    model.setTransactionTime(res[i][6]);
                    model.setPayment_type(res[i][11]);
                    model.setAttachment(res[i][8]);
                    model.setPaid_Amount(res[i][13]);
                    model.setInv_Amount(res[i][10]);
                    model.setBalance(res[i][12]);
                    model.setSignature(res[i][9]);
                    model.setTransType(res[i][14]);
                    item_list.add(model);
                }
                InvoiceAdapter.notifyDataSetChanged();
                tvInvCount.setText(String.valueOf(item_list.size()));
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }

        }
        else if (tag == GetSelRouteCustomerTag) {
            sectionList.clear();
            SpinnerDataModel model1 = new SpinnerDataModel();
            model1.setName(getResources().getString(R.string.select_customer));
            model1.setId("0");
            sectionList.add(model1);
            if (!response.contains(Constants.JSON_NO_DATA)) {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetSelRouteCustomerJson, Constants.JSON_ARRAY_RESULT);
                    int spPos = 0;
                    for (int i = 0; i < res.length; i++) {
                        SpinnerDataModel model2 = new SpinnerDataModel();
                        if (languageManager.getLang().equals("en"))
                           model2.setName(res[i][1] +" - "+res[i][2]);
                        else
                            model2.setName(res[i][1] +" - "+res[i][3]);
                        model2.setId(res[i][0]);

                        if (cusId != null && cusId.equals(res[i][0])) {
                            spPos = i + 1;
                        }
                        sectionList.add(model2);
                    }
                    spinnerAdapterSection = new SpinnerAdapter(PreviousInvoiceHeaderActivity.this, sectionList);
                    sectionSpinner.setAdapter(spinnerAdapterSection);
                    sectionSpinner.setSelection(spPos);
                    cusId = sectionList.get(sectionSpinner.getSelectedItemPosition()).getId();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        else if (GetSelPrevInvoiceDetailTag.equals(tag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }

            } else {
                try {

                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PreviousInvoiceHeaderTableAdapter.deleteData();
                        PreviousInvoiceDetailTableAdapter.deleteData();
                        PreviousInvoiceHeaderTableAdapter.insertData(String.valueOf(resultArray));
                        //new Handler(Looper.getMainLooper()).postDelayed(() -> {

                        printerlist.clear();
                        printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                        if (printerlist.size() == 1) {
                            String dupl_status = "Y";
                            if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                if (!(isFinishing()) && !progressBar.isShowing() && progressBar!=null) {


                                progressBar.setCancelable(false);
                                progressBar.setTitle("");
                                progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                progressBar.show();
                                }
                                PrintPreviousData print = new PrintPreviousData(PreviousInvoiceHeaderActivity.this, "0", "0", PreviousInvoiceHeaderActivity.activity, "Y", printerlist.get(0).getMacID(), "InvoiceReportPrevious");
                                print.printData();

                                //finish();
                            } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                //progressBar.setCancelable(false);
                                //progressBar.setTitle("");
                                //progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                //progressBar.show();
                                if (!(isFinishing()) && !progressBar.isShowing() && progressBar!=null) {


                                    progressBar.setCancelable(false);
                                    progressBar.setTitle("");
                                    progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
                                    progressBar.show();
                                }
                                String macAdd = printerlist.get(0).getMacID();
                                String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                Rp4PreviousInvoicePrinter printer = new Rp4PreviousInvoicePrinter(PreviousInvoiceHeaderActivity.this, path, macAdd, "inv", "0", "0", "Y");
                                printer.print();
                            }
                        } else {
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
//                        getResources().getString(R.string.ok), "", "", null);


                            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                            //        getResources().getString(R.string.ok), "", "Add_printer", null);
                            Intent intent = new Intent(PreviousInvoiceHeaderActivity.this, BluetoothDevicesListPreviousInvoiceActivity.class);
                            intent.putExtra("Print", "InvoiceReportPrevious");
                            intent.putExtra("printcustid", "0");
                            intent.putExtra("printpkey", "0");
                            startActivity(intent);
                        }
                        //}, 5000); // 5 seconds delay
                        //getInvoiceData();

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }

                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                } catch (Exception e) {
                    e.printStackTrace();


                }
            }
        }
        }
        catch (Exception ex) {
            showAlertDialog("Alert", String.valueOf(ex), "OK", "", "","");
        }

    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetSelPrevInvoiceHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvoiceHeaderKPITag);
        } else if (tag == GetSelRouteCustomerTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvoiceHeaderKPITag);
        } else if (tag == GetSelPrevInvoiceDetailTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("", getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvoiceHeaderKPITag);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void viewPrintInvoice(int pos, String invNo) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.setTitle("");
            progressBar.setDescription(getResources().getString(R.string.Printing_invoice));
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetSelPrevInvoiceDetailPhp)
                    .setTag(GetSelPrevInvoiceDetailTag)
                    .setListener(this)
                    .setKeys(GetSelPrevInvoiceDetailKeys)
                    .setValues(new String[]{invNo})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    public ArrayList<SalesHeaderDataModel> filter(String searchKey) {
        ArrayList<SalesHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            SalesHeaderDataModel model = item_list.get(i);
            if (model.getSaleNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
                getInvoiceData();
            }
        });

    }



//    @Override
//    public void OnErrorPrinting(String msg, String id, String cusid) {
//        runOnUiThread(new Runnable() {
//            @Override
//            public void run() {
//                if (progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
//
//                //showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
//                //        "", "PrintError", "");
//                Intent intent = new Intent(PreviousInvoiceHeaderActivity.this, BluetoothDevicesListPreviousInvoiceActivity.class);
//                intent.putExtra("Print", "InvoiceReportPrevious");
//                intent.putExtra("printcustid", "0");
//                intent.putExtra("printpkey", "0");
//                startActivity(intent);
//
//            }
//        });
//    }

    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

              //  showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
              //          "", "", "");
//                getInvoiceData();
                Intent intent = new Intent(PreviousInvoiceHeaderActivity.this, BluetoothDevicesListPreviousInvoiceActivity.class);
                intent.putExtra("Print", "InvoiceReportPrevious");
                intent.putExtra("printcustid", "0");
                intent.putExtra("printpkey", "0");
                startActivity(intent);

            }
        });
    }
}