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
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.MyApplication;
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
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.SelDeliveryHeader;
import static com.product.sfa.utils.volley.Constants.SelDeliveryHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelDeliveryHeaderTag;

public class KpiRouteDeliveriesActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData,tvCount,tvCustomerName;
    EditText etSearch;
    RelativeLayout rl_title, rlBack;
    View albView;
    ProgressBar progressBar;
    CardView cvCustomer;
    String customer_id;

    Spinner spDelivery,customerSpinner;
    SpinnerAdapter spinnerDeliveryAdapter;
    SpinnerAdapter spinnerAdapterCustomer;

    private ArrayList<SpinnerDataModel> spinnerDeliveryList;
    private ArrayList<SpinnerDataModel> customerList;
    private ArrayList<SalesHeaderDataModel> sales_header = new ArrayList<>();
    private KpiRouteDeliveryAdapter routeDeliveryAdapter;
    private RecyclerView rvCustomer;
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    String[] CusName = {"Jw Marious Marquit Hotel", "Jw Marious Marquit Hotel ", "Jw Marious Marquit Hotel", "Jw Marious Marquit Hotel", "Jw Marious Marquit Hotel"};

    LanguageManager languageManager;
    private String selectedCustomerId = "0";
    private String selectedStatus = "All";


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
        getItemData();
        setStatusFilter();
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
                selectedStatus = spinnerDeliveryList.get(position).getName();
                applyCombinedFilter();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });
//        spDelivery.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
////                spinnerFilter(spinnerDeliveryList.get(position).getName());
//                spinnerValue = spinnerDeliveryList.get(position).getName();
//                if (spinnerValue.equals("All")) {
//                    routeDeliveryAdapter.updateList(recent_list);
////                    tvCount.setText(String.valueOf(recent_list.size()));
//                } else {
//
//                    routeDeliveryAdapter.updateList(spinnerFilter(position));
//
//                }
//            }
//
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });



//        spDelivery.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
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
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });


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
//    private ArrayList<RecentSalesHomeModel> spinnerFilter(int position) {
//        ArrayList<RecentSalesHomeModel> spinnerList = new ArrayList<>();
//        if (position == 1) {
//            for (int i = 0; i < recent_list.size(); i++) {
//                if (recent_list.get(i).getOrdDelstatus() != null && recent_list.get(i).getOrdDelstatus().equals("Partially Delivered")) {
//                    spinnerList.add(recent_list.get(i));
//                }
//            }
//            return spinnerList;
//        } else if (position == 2) {
//            for (int i = 0; i < recent_list.size(); i++) {
//                if (recent_list.get(i).getOrdDelstatus() != null && recent_list.get(i).getOrdDelstatus().equals("Fully Delivered")) {
//                    spinnerList.add(recent_list.get(i));
//                }
//            }
//            return spinnerList;
//        } else if (position == 3) {
//            for (int i = 0; i < recent_list.size(); i++) {
//                if (recent_list.get(i).getOrdDelstatus() != null && recent_list.get(i).getOrdDelstatus().equals("Not Delivered")) {
//                    spinnerList.add(recent_list.get(i));
//                }
//            }
//            return spinnerList;
//        } else {
//            tvCount.setText(String.valueOf(recent_list.size()));
//            return recent_list;
//        }
//
//    }


    public ArrayList<RecentSalesHomeModel> filter(String searchKey) {
        ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
        for (int i = 0; i < recent_list.size(); i++) {
            RecentSalesHomeModel model = recent_list.get(i);
            if (model.getCustName().toLowerCase().contains(searchKey) || model.getCustCode().toLowerCase().contains(searchKey) || model.getOrderNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        tvCount.setText(String.valueOf(list.size()));
        return list;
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
                tvCount.setText(String.valueOf(list.size()));

                if (list.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }

    }

    private void getItemData() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);
        Date currentDate = new Date();
        String formattedDate = sdf.format(currentDate);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelDeliveryHeader)
                    .setTag(SelDeliveryHeaderTag)
                    .setListener(this)
                    .setKeys(SelDeliveryHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(), formattedDate})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }
    private void applyCombinedFilter() {
        try {
            ArrayList<RecentSalesHomeModel> filteredList = new ArrayList<>();

            for (RecentSalesHomeModel model : recent_list) {
                boolean customerMatch = selectedCustomerId.equals("0") || selectedCustomerId.equals(model.getSalCusId());
                boolean statusMatch = selectedStatus.equals(getString(R.string.All))
                        || (model.getOrdDelstatus() != null && model.getOrdDelstatus().equalsIgnoreCase(selectedStatus));

                if (customerMatch && statusMatch) {
                    filteredList.add(model);
                }
            }

            routeDeliveryAdapter.updateList(filteredList);
            tvCount.setText(String.valueOf(filteredList.size()));
            tvNoData.setVisibility(filteredList.isEmpty() ? View.VISIBLE : View.GONE);

        } catch (Exception e) {
            showAlertDialog("Alert", e.getMessage(), "OK", "", "", "");
        }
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
        customerList = new ArrayList<>();

        new DismissKeyboard(this, findViewById(R.id.rl_collection_home_history));
        progressBar= new ProgressBar(this);
        cvCustomer=findViewById(R.id.cv_spinner_customer);
        customerSpinner=findViewById(R.id.sp_customer);
        tvCustomerName = findViewById(R.id.tv_hint);
        languageManager= new LanguageManager(this);


    }

    private void setStatusFilter() {
        String[] sections = {getResources().getString(R.string.All),getResources().getString(R.string.partially_Delivered),getResources().getString(R.string.fully_Delivered),getResources().getString(R.string.not_Delivered)};
        for (int i = 0; i < sections.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerDeliveryList.add(model);
        }
        spinnerDeliveryAdapter = new SpinnerAdapter(KpiRouteDeliveriesActivity.this, spinnerDeliveryList);
        spDelivery.setAdapter(spinnerDeliveryAdapter);
    }

    private void initItemsRecylerView() {
        rvCustomer = findViewById(R.id.rv_customers_collection_home_history);
        setCustomerLayoutManager();
        routeDeliveryAdapter = new KpiRouteDeliveryAdapter(this, recent_list);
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelDeliveryHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    routeDeliveryAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    recent_list.clear();
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelDeliveryHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    customerList.clear();
                    SpinnerDataModel defaultCustomer = new SpinnerDataModel();
                    defaultCustomer.setId("0");
                    defaultCustomer.setName(getResources().getString(R.string.select_customer));
                    customerList.add(defaultCustomer);
                    for (int i = 0; i < res.length; i++) {
                        RecentSalesHomeModel model = new RecentSalesHomeModel();
                        model.setOrderId(res[i][0]);
                        model.setOrderNumber(res[i][1]);
                        model.setSalCusId(res[i][2]);
                        model.setCustCode(res[i][3]);
                        model.setSalesDate(res[i][6]);
                        model.setSalesTime(res[i][7]);
                        model.setOrd_paymode(res[i][9]);
                        model.setStatus(res[i][10]);
                        if(languageManager.getLang().equals("en")) {
                            model.setCustName(res[i][4]);
                            model.setStatus(res[i][10]);
                            model.setOrdDelstatus(res[i][8]);

                        }
                        else {
                            model.setCustName(res[i][5]);
                            model.setStatus(res[i][12]);
                            model.setOrdDelstatus(res[i][11]);

                        }
                        recent_list.add(model);
                        boolean alreadyAdded = false;
                        for (SpinnerDataModel c : customerList) {
                            if (c.getId().equals(res[i][2])) {
                                alreadyAdded = true;
                                break;
                            }
                        }
                        if (!alreadyAdded) {
                            SpinnerDataModel cus = new SpinnerDataModel();
                            cus.setId(res[i][2]);
                            cus.setCode(res[i][3]);
                            String cusName;
                            if (languageManager.getLang().equals("en"))
                                cusName = res[i][4];
                            else
                                cusName = res[i][5];
                            cus.setName(res[i][3] + " - " + cusName);
                            customerList.add(cus);
                        }
                    }
                    routeDeliveryAdapter.notifyDataSetChanged();
                    setCustomerSpinner();
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == SelDeliveryHeaderTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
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
                    selectedCustomerId = selected.getId();
                    applyCombinedFilter();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) { }
            });
        }
    }

}
