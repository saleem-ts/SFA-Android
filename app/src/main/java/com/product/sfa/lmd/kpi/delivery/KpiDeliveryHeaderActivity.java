package com.product.sfa.lmd.kpi.delivery;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelKpiDeliveryHeaderTag;


public class KpiDeliveryHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    View inventView;
    RelativeLayout rl1;
    ImageView ivBack, ivSearch, ivClear, ivFilter;
    EditText etSearch;
    TextView tvTitle, tvNodata;
    String fully_delivered, partially_delivered, not_delivered, not_processed, lo_not_processed, lo_not_delivered,lo_partially_delivered_count;
    TextView tvFully_delivered, tvPartially_delivered, tvNot_delivered, tvNot_processed, tvLo_not_processed, tvLo_not_delivered;
    RecyclerView rvItems;
    String[] Cus_Name = {"Divella Farfalle Farfalle Pasta 500g Offer Pack Farfalle Pasta 500g Offer Pack", "Small Granite Cheese 500g"};
    String[] date = {"PR72635", "PR72635"};
    String[] time = {"10.00", "777"};
    String[] delid = {"pqe", "epw"};
    private ArrayList<DeliveryHeaderDataModel> del_list = new ArrayList<>();
    private KpiDeliveryHeaderAdapter delAdapter;
    Boolean NotProcessed = true, Fullydelivered = true, Partially_delivered = true , Not_delivered = true,Lo_NotProcessed = true, Lo_Not_delivered = true,Lo_Partially_delivered = true;
    CardView cvNotProcessed, cvFully_delivered, cvPartially_delivered, cvNot_delivered, cvLO_NotProcessed,
            cvLO_Not_Delivered,cvLO_Partially_Delivered;
    public ProgressBar progressBar;
    LanguageManager languageManager;

    String selectedCustomerId = "0";
    Spinner customerSpinner;
    SpinnerAdapter spinnerAdapterCustomer;
    ArrayList<SpinnerDataModel> customerList;

    String frompage,customer_id;



    @Override
    protected void onCreate(Bundle savedInstanceState) {

        try{
        CustomerTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_delivery_header);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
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
        deliveryHeaderListPhp();

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("frompage")) {
            frompage = getIntent().getStringExtra("frompage");
            customer_id = getIntent().getStringExtra("customer_id");
            fully_delivered = getIntent().getStringExtra("fully_delivered_count");
            partially_delivered = getIntent().getStringExtra("partially_delivered_count");
            not_delivered = getIntent().getStringExtra("not_delivered_count");
            not_processed = getIntent().getStringExtra("not_processed_delivered_count");
            lo_not_processed = getIntent().getStringExtra("lo_not_processed_delivered_count");
            lo_not_delivered = getIntent().getStringExtra("lo_not_delivered_count");
            lo_partially_delivered_count = getIntent().getStringExtra("lo_partially_delivered_count");
            selectedCustomerId = getIntent().getStringExtra("customer_id");
            if (selectedCustomerId == null) {
                selectedCustomerId = "0"; // default to "All customers"
            }

        } else {
            throw new RuntimeException("No data has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fully_delivered = savedInstanceState.getString("fully_delivered_count");
        partially_delivered = savedInstanceState.getString("partially_delivered_count");
        not_delivered = savedInstanceState.getString("not_delivered_count");
        not_processed = savedInstanceState.getString("not_processed_delivered_count");
        lo_not_processed = savedInstanceState.getString("lo_not_processed_delivered_count");
        lo_not_delivered = savedInstanceState.getString("lo_not_delivered_count");
        lo_partially_delivered_count = savedInstanceState.getString("lo_partially_delivered_count");
        frompage = savedInstanceState.getString("frompage");
        customer_id = savedInstanceState.getString("customer_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("fully_delivered_count", fully_delivered);
        outState.putString("partially_delivered_count", partially_delivered);
        outState.putString("not_delivered_count", not_delivered);
        outState.putString("not_processed_delivered_count", not_processed);
        outState.putString("lo_not_processed_delivered_count", lo_not_processed);
        outState.putString("lo_not_delivered_count", lo_not_delivered);
        outState.putString("lo_partially_delivered_count", lo_partially_delivered_count);
        outState.putString("frompage", frompage);
        outState.putString("customer_id", customer_id);
    }

    private void cast() {
            inventView = findViewById(R.id.abl_Cus_item_list_);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            tvNodata = findViewById(R.id.tv_nodata);
            tvFully_delivered = findViewById(R.id.tv_fully_delivered_count_kpi);
            tvPartially_delivered = findViewById(R.id.tv_partially_delivered_count_kpi);
            tvNot_delivered = findViewById(R.id.tv_not_delivered_count_kpi);
            tvNot_processed = findViewById(R.id.tv_nt_processsed_in_kpi);
            tvLo_not_processed = findViewById(R.id.tvLnot_processed_count_kpi);
            tvLo_not_delivered = findViewById(R.id.tv_Lnot_delivered_count_kpi);
        inventView = findViewById(R.id.abl_Cus_item_list_);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata);
        tvFully_delivered = findViewById(R.id.tv_fully_delivered_count_kpi);
        tvPartially_delivered = findViewById(R.id.tv_partially_delivered_count_kpi);
        tvNot_delivered = findViewById(R.id.tv_not_delivered_count_kpi);
        tvNot_processed = findViewById(R.id.tv_nt_processsed_in_kpi);
        tvLo_not_processed = findViewById(R.id.tvLnot_processed_count_kpi);
        tvLo_not_delivered = findViewById(R.id.tv_Lnot_delivered_count_kpi);
        cvNotProcessed = findViewById(R.id.rl_not_processed_in_kpi);
        cvPartially_delivered = findViewById(R.id.rl_not_parially_delivered_kpi);
        cvFully_delivered = findViewById(R.id.rl_fully_delivered_in_kpi);
        cvNot_delivered = findViewById(R.id.rl_not_delivered_in_kpi);
        cvLO_NotProcessed = findViewById(R.id.rl_Lnot_processed_in_kpi);
        cvLO_Not_Delivered = findViewById(R.id.rl_Lnot_delivered_kpi);
        cvLO_Partially_Delivered = findViewById(R.id.rl_lo_partially_delivered_in_kpi);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

        customerSpinner = findViewById(R.id.sp_outlets);
        customerList = new ArrayList<>();
    }

    private void deliveryHeaderListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());

        if (status.isConnected() != null) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelKpiDeliveryHeaderPHP)
                    .setTag(Constants.SelKpiDeliveryHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.SelKpiDeliveryHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"0"})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.KPI_Delivery));

        cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvPartially_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvNot_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvFully_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvLO_NotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvLO_Not_Delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
        cvLO_Partially_Delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));

        tvPartially_delivered.setText(String.valueOf(partially_delivered));
        tvFully_delivered.setText(String.valueOf(fully_delivered));
        tvNot_delivered.setText(String.valueOf(not_delivered));
        tvNot_processed.setText(String.valueOf(not_processed));
        tvLo_not_processed.setText(String.valueOf(lo_not_processed));
        tvLo_not_delivered.setText(String.valueOf(lo_not_delivered));
        tvPartially_delivered.setText(String.valueOf(lo_partially_delivered_count));
        if(frompage.equals("insideCustomer"))
            selectedCustomerId=customer_id;
        else
            selectedCustomerId="0";

    }

    private void listner() {
        rl1.setOnClickListener(view -> {
            finish();
        });
        cvNotProcessed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (NotProcessed) {
                    NotProcessed = false;
                    cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());

                } else {
                    NotProcessed = true;
                    cvNotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }
            }

        });
        cvFully_delivered.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Fullydelivered) {
                    Fullydelivered = false;
                    cvFully_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());

                } else {
                    Fullydelivered = true;
                    cvFully_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }
            }

        });
        cvNot_delivered.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Not_delivered) {
                    Not_delivered = false;
                    cvNot_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());

                } else {
                    Not_delivered = true;
                    cvNot_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }

            }

        });
        cvPartially_delivered.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Partially_delivered) {
                    Partially_delivered = false;
                    cvPartially_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());
                } else {
                    Partially_delivered = true;
                    cvPartially_delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }
            }

        });
        cvLO_Not_Delivered.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Lo_Not_delivered) {
                    Lo_Not_delivered = false;
                    cvLO_Not_Delivered.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());

                } else {
                    Lo_Not_delivered = true;
                    cvLO_Not_Delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }
            }

        });
        cvLO_Partially_Delivered.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Lo_Partially_delivered) {
                    Lo_Partially_delivered = false;
                    cvLO_Partially_Delivered.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());

                } else {
                    Lo_Partially_delivered = true;
                    cvLO_Partially_Delivered.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }
            }

        });
        cvLO_NotProcessed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (Lo_NotProcessed) {
                    Lo_NotProcessed = false;
                    cvLO_NotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar));
                    delAdapter.updateList(filter());

                } else {
                    Lo_NotProcessed = true;
                    cvLO_NotProcessed.setBackground(getResources().getDrawable(R.drawable.background_ar_selected));
                    delAdapter.updateList(filter());

                }
            }

        });
        customerSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedCustomerId = customerList.get(position).getId();
                delAdapter.updateList(filter());            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    private ArrayList<DeliveryHeaderDataModel> filter() {
        ArrayList<DeliveryHeaderDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < del_list.size(); i++) {

            DeliveryHeaderDataModel item = del_list.get(i);

            if (!selectedCustomerId.equals("0")) { // "0" = All customers
                // Match customer name
                String selectedCustomerName = customerList.get(customerSpinner.getSelectedItemPosition()).getName();
                if (!item.getCus_name().equalsIgnoreCase(selectedCustomerName)) {
                    continue; // skip if not matching
                }
            }
            if (NotProcessed) {
                if (del_list.get(i).getDeliveryStatus().equals("NP")) {
                    filerList.add(del_list.get(i));
                }
            }

            if (Fullydelivered) {
                if (del_list.get(i).getDeliveryStatus().equals("FD")) {
                    filerList.add(del_list.get(i));
                }
            }

            if (Partially_delivered) {
                if (del_list.get(i).getDeliveryStatus().equals("PD")) {
                    filerList.add(del_list.get(i));
                }
            }

            if (Not_delivered) {
                if (del_list.get(i).getDeliveryStatus().equals("ND")) {
                    filerList.add(del_list.get(i));
                }
            }

            if (Lo_NotProcessed) {
                if (del_list.get(i).getDeliveryStatus().equals("LO-NP")) {
                    filerList.add(del_list.get(i));
                }
            }

            if (Lo_Not_delivered) {
                if (del_list.get(i).getDeliveryStatus().equals("LO-ND")) {
                    filerList.add(del_list.get(i));
                }
            }
            if (Lo_Partially_delivered) {
                if (del_list.get(i).getDeliveryStatus().equals("LO-PD")) {
                    filerList.add(del_list.get(i));
                }
            }
        }

        return filerList;
    }

    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_delivery_in_kpi);
        setCustomerLayoutManager();
        delAdapter = new KpiDeliveryHeaderAdapter(this, del_list);
        rvItems.setAdapter(delAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case SelKpiDeliveryHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelKpiDeliveryHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        del_list.clear();

                    LinkedHashMap<String, String> uniqueCustomers = new LinkedHashMap<>();


                    for (int i = 0; i < res.length; i++) {
                            DeliveryHeaderDataModel model = new DeliveryHeaderDataModel();
                            model.setOrder_id(res[i][0]);
                            model.setRot_ID(res[i][1]);
                            model.setRot_Code(res[i][2]);
                            model.setRot_Name(res[i][3]);
                            model.setCus_id(res[i][4]);
                            model.setCus_code(res[i][5]);
                            if(languageManager.getLang().equals("en"))
                                model.setCus_name(res[i][6]);
                            else
                                model.setCus_name(res[i][12]);

                            model.setDispatchID(res[i][7]);
                            model.setDispatchNo(res[i][8]);
                            model.setDate(res[i][9]);
                            model.setDeliveryStatus(res[i][10]);
                            model.setModifiedDate(res[i][11]);
                            model.setTime(res[i][13]);
                            model.setType(res[i][14]);
                            model.setPaymentType(res[i][15]);
                            model.setDsp_ord_id(res[i][16]);
                            model.setDelNoteInvoiceType(res[i][17]);


                        del_list.add(model);
                        if (res[i][6] != null && !res[i][6].trim().isEmpty()) {
                            if(languageManager.getLang().equals("en"))
                                uniqueCustomers.put(res[i][6].trim(), res[i][4]); // name → code
                            else
                                uniqueCustomers.put(res[i][12].trim(), res[i][4]); // name → code

                        }
                        }
                        delAdapter.notifyDataSetChanged();

                        customerList.clear();


                        //customer spinner
                        SpinnerDataModel outletModel = new SpinnerDataModel();
                        outletModel.setName(getResources().getString(R.string.all_customers));
                        outletModel.setId("0");
                        customerList.add(outletModel);

                        for (Map.Entry<String, String> entry : uniqueCustomers.entrySet()) {
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(entry.getKey());  // Customer name
                        model.setId(entry.getValue());  // Customer code
                        customerList.add(model);
                         }
                        spinnerAdapterCustomer = new SpinnerAdapter(this, customerList);
                        customerSpinner.setAdapter(spinnerAdapterCustomer);

                    // Set spinner selection based on selectedCustomerId
                    if (selectedCustomerId != null && !selectedCustomerId.equals("0")) {
                        for (int i = 0; i < customerList.size(); i++) {
                            if (customerList.get(i).getId().equals(selectedCustomerId)) {
                                customerSpinner.setSelection(i);
                                break;
                            }
                        }
                    }
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");

                    }

                }
            }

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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelKpiDeliveryHeaderTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.Alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }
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
}