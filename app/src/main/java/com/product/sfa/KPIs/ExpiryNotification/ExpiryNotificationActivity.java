package com.product.sfa.KPIs.ExpiryNotification;

import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.completedCreditnote.CompleteCreditnoteDetail.CompletedCreditNoteDetailedDataModel;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.notification.NotificationAdapter;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DocumentUploadAHPHP;
import static com.product.sfa.utils.volley.Constants.DocumentUploadAHTag;
import static com.product.sfa.utils.volley.Constants.LoadInHeaderListTag;
import static com.product.sfa.utils.volley.Constants.SelectExpiryNotificationsTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectExpiryNotificationCustomersPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelectExpiryNotificationCustomersTag;

public class ExpiryNotificationActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<NotificationArrayList> arList = new ArrayList<>();
    ExpiryNotificationAdapter expiryNotificationAdapter;

    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    Button btnProceed;
    TextView tvAppBarTitle, tvNoData,tvCount,tv_head;
    ProgressBar progressBar;
    LanguageManager languageManager;
    String customer_id;

    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;

    Spinner customerSpinner;
    SpinnerAdapter spinnerAdapterCustomer;
    ArrayList<SpinnerDataModel> customerList;

    Spinner customerListSpinner;
    SpinnerAdapter spinnerAdapterCustomerList;
    ArrayList<SpinnerDataModel> customerDetailList;
    String Type="0",Duration="0",cusID="0";


    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expiry_notification);
        ARCollectionHeaderTableAdapter.init(this);
        ARCollectionTableMasterAdapter.init(this);
        CustomerTableAdapter.init(this);
        getIntentValues();
        cast();
        getCustomerData();
        setCustomerListSpinner();
        initValuesToViews();
        initItemsRecylerView();
        setSpinnerCat();
        setSpinnerCategory();
        lisners();
    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.expiry_notification));
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            customer_id = "0";
        }

    }
    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata_In_Range);
//        tvCount = findViewById(R.id.tv_In_Range_count);
        btnProceed = findViewById(R.id.btn_proceed_sales);
        tv_head = findViewById(R.id.tv_In_Range);

        spinnerCat = findViewById(R.id.sp_sub_categories);
        customerSpinner = findViewById(R.id.sp_customer);
        customerListSpinner = findViewById(R.id.sp_customers);
        spinnerCatList = new ArrayList<>();
        customerList = new ArrayList<>();
        customerDetailList = new ArrayList<>();
        languageManager = new LanguageManager(this);
        progressBar=new ProgressBar(this);

    }

    private void setSpinnerCat() {
        String[] sections = {"Select Type", "Special Price", "Promotion", "Customer FOC"};
        String Id[] ={"0","S","P","C"};
        spinnerCatList.clear();;
        for (int i = 0; i < 4; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(Id[i]);
            spinnerCatList.add(model);
        }
        SpinnerCatAdapter = new SpinnerAdapter(ExpiryNotificationActivity.this, spinnerCatList);
        spinnerCat.setAdapter(SpinnerCatAdapter);
    }

    private void setSpinnerCategory() {
        customerList.clear();

        String Name[] ={"Select Duration","7 Days","15 Days","One Month"};
        String Id[] ={"0","7","15","30"};

        for (int i = 0; i < Id.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            if(languageManager.getLang().equals("en")) {
                model.setName(Name[i]);
            }else if(languageManager.getLang().equals("ar")){
                model.setName(Name[i]);
            }
            model.setId(Id[i]);
            customerList.add(model);
        }
        spinnerAdapterCustomer = new SpinnerAdapter(ExpiryNotificationActivity.this, customerList);
        customerSpinner.setAdapter(spinnerAdapterCustomer);
    }





    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_out_due_over);
        setCustomerLayoutManager();
        expiryNotificationAdapter = new ExpiryNotificationAdapter(this, arList);
        rvItems.setAdapter(expiryNotificationAdapter);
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
        arList.clear();
        expiryNotificationAdapter.notifyDataSetChanged();
    }



    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        customerSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {


            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//

              //  spinnerFilter(spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getName(), customerList.get(customerSpinner.getSelectedItemPosition()).getId());
//
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        btnProceed.setOnClickListener(view -> {
            callExpiry(customerList.get(customerSpinner.getSelectedItemPosition()).getId(),Duration,cusID);
        });
    }


    private void callExpiry(String type ,String duration, String cusID) {
       if(spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getId().equals("S"))
           tv_head.setText(R.string.Special_Price);
       else if(spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getId().equals("P"))
           tv_head.setText(R.string.Promotion);
       else if(spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getId().equals("C"))
           tv_head.setText(R.string.Customer_FOC);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + Constants.SelectExpiryNotificationsPHP)
                .setTag(SelectExpiryNotificationsTag)
                .setListener(this)
                .setKeys(Constants.SelectExpiryNotificationsRequestKeys)
                .setValues(new String[]{LoginSharedPref.getRouteId(), spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getId(),customerList.get(customerSpinner.getSelectedItemPosition()).getId(),customerDetailList.get(customerListSpinner.getSelectedItemPosition()).getId()})
                .setSupplementary(null)
                .setLogfile(true)
                .start();

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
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
        if (String.valueOf(tag).equals(SelectExpiryNotificationCustomersTag)) {
            customerDetailList.clear();

            SpinnerDataModel defaultCustomer = new SpinnerDataModel();
            defaultCustomer.setId("0");
            defaultCustomer.setName(getResources().getString(R.string.select_customer));
            customerDetailList.add(defaultCustomer);

            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                expiryNotificationAdapter.notifyDataSetChanged();
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelectExpiryNotificationCustomersJson, Constants.JSON_ARRAY_RESULT);
                int defaultPosition = 0;
                for (int i = 0; i < res.length; i++) {
                    SpinnerDataModel model = new SpinnerDataModel();
                    model.setCode(res[i][0]);
                    String cusName;
                    if (languageManager.getLang().equals("en"))
                        cusName = res[i][1];
                    else
                        cusName = res[i][3];

                    model.setName(res[i][0] + " - " + cusName);
                    model.setId(res[i][2]);
                    customerDetailList.add(model);
                    if (customer_id != null && customer_id.equals(res[i][2])) {
                        defaultPosition = i + 1;
                    }
                }

                spinnerAdapterCustomerList.notifyDataSetChanged();
                if (defaultPosition > 0) {
                    customerListSpinner.setSelection(defaultPosition);
                }
            }
        }

        if (String.valueOf(tag).equals(SelectExpiryNotificationsTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {

                arList.clear();
                expiryNotificationAdapter.notifyDataSetChanged();
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectExpiryNotificationsJson,
                        Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    arList.clear();
                    for (int i = 0; i < res.length; i++) {
                        // RotCode,RotName,CusCode,CusName,StartDate,EndDate,Name,PrdName,PrdCode,ComName,ComCode;
                        NotificationArrayList model = new NotificationArrayList();
                        model.setRotCode(res[i][0]);
                        model.setRotName(res[i][1]);
                        model.setCusCode(res[i][2]);
                        model.setCusName(res[i][3]);
                        model.setStartDate(res[i][4]);
                        model.setEndDate(res[i][5]);
                        model.setName(res[i][6]);
                        model.setPrdName(res[i][7]);
                        model.setPrdCode(res[i][8]);
                        model.setComName(res[i][9]);
                        model.setComCode(res[i][10]);
                        model.setCusID(res[i][11]);


                        arList.add(model);
                    }
                    expiryNotificationAdapter.notifyDataSetChanged();
                }

            }

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case SelectExpiryNotificationsTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");

            }
            case SelectExpiryNotificationCustomersTag: {

                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");

            }
        }
    }

    private void getCustomerData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW+ SelectExpiryNotificationCustomersPHP)
                    .setTag(SelectExpiryNotificationCustomersTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.SelectExpiryNotificationCustomersKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }
    private void setCustomerListSpinner() {
        SpinnerDataModel defaultCustomer = new SpinnerDataModel();
        defaultCustomer.setId("0");
        defaultCustomer.setName(getResources().getString(R.string.select_customer));
        customerDetailList.add(defaultCustomer);

        spinnerAdapterCustomerList = new SpinnerAdapter(this, customerDetailList);
        customerListSpinner.setAdapter(spinnerAdapterCustomerList);
        customerListSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                SpinnerDataModel selected = customerDetailList.get(position);
                if (selected.getId().equals("0")) {
                    clearData();
                } else {
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

}