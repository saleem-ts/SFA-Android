package com.product.sfa.KPIs;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

public class RouteDeliveriesActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData,tvCount,tvCustomerName;
    EditText etSearch;
    RelativeLayout rl_title, rlBack;
    View albView;
    ProgressBar progressBar;
    CardView cvCustomer;
    String customer_id;
    Spinner customerSpinner;
    SpinnerAdapter spinnerAdapterCustomer;
    ArrayList<SpinnerDataModel> customerList;
    Spinner spDelivery;
    SpinnerAdapter spinnerDeliveryAdapter;
    private ArrayList<SpinnerDataModel> spinnerDeliveryList;
    private ArrayList<SalesHeaderDataModel> sales_header = new ArrayList<>();
    private RouteDeliveryAdapter routeDeliveryAdapter;
    private RecyclerView rvCustomer;
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    LanguageManager languageManager;
    String[] CusName = {"Jw Marious Marquit Hotel", "Jw Marious Marquit Hotel ", "Jw Marious Marquit Hotel", "Jw Marious Marquit Hotel", "Jw Marious Marquit Hotel"};
    private String currentStatus = "All";
    private String currentCustomerId = "0";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        RecentOrderDeliveryHeaderTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        setContentView(R.layout.routedeliveries);
        cast();
        getIntentValues();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getItemData("All");
        setSpinnerCash();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

    }

    private void initValuestoviews() {

        tvActivityTitle.setText(getResources().getString(R.string.Route_Deliveries));
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            customer_id = "0";
        }

    }
    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });


        spDelivery.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // Save current status ID
                currentStatus = spinnerDeliveryList.get(position).getId();
                applyCombinedFilter();

//                if (spinnerDeliveryList.get(position).getName().equals(getResources().getString(R.string.All))) {
//                    getItemData("All");
//                } else if (spinnerDeliveryList.get(position).getName().equals(getResources().getString(R.string.open))) {
//                    getItemData("OP");
//                }
//                else if (spinnerDeliveryList.get(position).getName().equals(getResources().getString(R.string.partially_Delivered))) {
//                    getItemData("PD");
//                }
//                else if (spinnerDeliveryList.get(position).getName().equals(getResources().getString(R.string.full_Delivered))) {
//                    getItemData("FD");
//                }
//                else if (spinnerDeliveryList.get(position).getName().equals(getResources().getString(R.string.not_Delivered))) {
//                    getItemDataND("ND");
//                }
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
                    tvCount.setText(String.valueOf(recent_list.size()));
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    routeDeliveryAdapter.updateList(filter(editable.toString().toLowerCase()));

                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    routeDeliveryAdapter.updateList(recent_list);


                }

            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            tvCount.setText(String.valueOf(recent_list.size()));
        });
    }

    public ArrayList<RecentSalesHomeModel> filter(String searchKey) {
        ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
        for (int i = 0; i < recent_list.size(); i++) {
            RecentSalesHomeModel model = recent_list.get(i);
            if (model.getCustName().toLowerCase().contains(searchKey) || model.getCustCode().toLowerCase().contains(searchKey) || model.getSalTxnId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        tvCount.setText(String.valueOf(list.size()));
        return list;
    }

    private void getItemData(String Status) {

        recent_list.clear();

        recent_list.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll(Status));
        tvCount.setText(String.valueOf(recent_list.size()));
        routeDeliveryAdapter.notifyDataSetChanged(); //notify to the adapater

        // --- Add spinner population logic ---
        customerList.clear();
        SpinnerDataModel defaultCustomer = new SpinnerDataModel();
        defaultCustomer.setId("0");
        defaultCustomer.setName(getResources().getString(R.string.select_customer));
        customerList.add(defaultCustomer);

        for (int i = 0; i < recent_list.size(); i++) {
            RecentSalesHomeModel model = recent_list.get(i);
            boolean alreadyAdded = false;

            for (SpinnerDataModel c : customerList) {
                if (c.getId().equals(model.getSalCusId())) {
                    alreadyAdded = true;
                    break;
                }
            }

            if (!alreadyAdded) {
                SpinnerDataModel cus = new SpinnerDataModel();
                cus.setId(model.getSalCusId());
                cus.setCode(model.getCustCode());

                String cusName;
                if (languageManager.getLang().equals("en"))
                    cusName = model.getCustName();
                else
                    cusName = model.getArabicName();

                cus.setName(model.getCustCode() + " - " + cusName);
                customerList.add(cus);
            }
        }

        setCustomerSpinner();  // call your spinner setup function here
    }
    private void getItemDataND(String Status) {

//        for (int i = 0; i < CusName.length; i++) {
//            SalesHeaderDataModel model = new SalesHeaderDataModel();
//            model.setCusName(CusName[i]);
//            sales_header.add(model); //saving data into arraylist
//
//        }
        recent_list.clear();

        recent_list.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll(Status));
        recent_list.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("OP"));
        tvCount.setText(String.valueOf(recent_list.size()));
        routeDeliveryAdapter.notifyDataSetChanged(); //notify to the adapater
    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_collection_home_history);
        etSearch = findViewById(R.id.tv_search_collection_home_history);
        ivClear = findViewById(R.id.iv_clear_collection_home_history);
        tvCount = findViewById(R.id.tv_invoice_count_sales_job_home);

        tvNoData = findViewById(R.id.tv_nodata_collection_home_history);
        spDelivery = findViewById(R.id.sp_deliveries);
        rl_title = albView.findViewById(R.id.rl_title);
        spinnerDeliveryList = new ArrayList<>();
        new DismissKeyboard(this, findViewById(R.id.rl_collection_home_history));
        cvCustomer=findViewById(R.id.cv_spinner_customer);
        tvCustomerName = findViewById(R.id.tv_hint);
        progressBar=new ProgressBar(this);
        languageManager= new LanguageManager(this);
        customerSpinner = findViewById(R.id.sp_customer);
        customerList = new ArrayList<>();

    }

    private void setSpinnerCash() {
        String[] sections = {getResources().getString(R.string.All),getResources().getString(R.string.Delivered),getResources().getString(R.string.partially_Delivered),getResources().getString(R.string.not_Delivered)};
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerDeliveryList.add(model);
        }
        spinnerDeliveryAdapter = new SpinnerAdapter(RouteDeliveriesActivity.this, spinnerDeliveryList);
        spDelivery.setAdapter(spinnerDeliveryAdapter);
    }

    private void initItemsRecylerView() {
        rvCustomer = findViewById(R.id.rv_customers_collection_home_history);
        setCustomerLayoutManager();
        routeDeliveryAdapter = new RouteDeliveryAdapter(this, recent_list);
        rvCustomer.setAdapter(routeDeliveryAdapter);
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
    private void setCustomerSpinner() {
        if (customerList.size() > 0) {
            spinnerAdapterCustomer = new SpinnerAdapter(this, customerList);
            customerSpinner.setAdapter(spinnerAdapterCustomer);

            int spPos = 0;
            if (customer_id != null && !customer_id.equals("0")) {
                for (int i = 0; i < customerList.size(); i++) {
                    if (customerList.get(i).getId().equals(customer_id)) {
                        spPos = i;
                        break;
                    }
                }
            }

            customerSpinner.setSelection(spPos);

            customerSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    SpinnerDataModel selected = customerList.get(position);

                    // Save selected customer ID
                    currentCustomerId = selected.getId();

                    if (selected.getId().equals("0")) {
                        tvCustomerName.setVisibility(View.VISIBLE);
                        spinnerFilter("0");
                    } else {
                        tvCustomerName.setVisibility(View.GONE);
                        spinnerFilter(selected.getId());
                    }
                    applyCombinedFilter();
                    spinnerFilter(selected.getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) { }
            });
        }
    }
    private void spinnerFilter(String cusId){
        try {
            if (recent_list.size() > 0) {
                ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
                for (int i = 0; i < recent_list.size(); i++) {
                    RecentSalesHomeModel model = recent_list.get(i);
                    if (cusId.equals("0")) {
                        list.add(model);
                    } else if (!(cusId.equals("0"))) {
                        if (cusId.equals(model.getSalCusId())) {
                            list.add(model);
                        }
                    }
                }
                routeDeliveryAdapter.updateList(list);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
//                tvRangeCount.setText(String.valueOf(list.size()));
//                if (list.size() == 0) {
//                    tvNoData.setVisibility(View.VISIBLE);
//                } else {
//                    tvNoData.setVisibility(View.GONE);
//                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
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
    private void applyCombinedFilter() {
        ArrayList<RecentSalesHomeModel> filteredList = new ArrayList<>();
        ArrayList<RecentSalesHomeModel> baseList = new ArrayList<>();

        // Map numeric spinner ID to actual status code
        String statusCode;
        switch (currentStatus) {
            case "0":  // All
                statusCode = "All";
                break;
            case "1":  // Delivered
                statusCode = "FD";
                break;
            case "2":  // Partially Delivered
                statusCode = "PD";
                break;
            case "3":  // Not Delivered
                statusCode = "ND";
                break;
            default:
                statusCode = "All";
                break;
        }

        // Load base data based on status
        if (statusCode.equals("ND")) {
            baseList.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("ND"));
            baseList.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("OP"));
        } else if (statusCode.equals("All")) {
            baseList.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll("All"));
        } else {
            baseList.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataAll(statusCode));
        }

        // Apply customer filter
        for (RecentSalesHomeModel model : baseList) {
            if (currentCustomerId.equals("0") || model.getSalCusId().equals(currentCustomerId)) {
                filteredList.add(model);
            }
        }

        // Update adapter and count
        routeDeliveryAdapter.updateList(filteredList);
        tvCount.setText(String.valueOf(filteredList.size()));
    }


}
