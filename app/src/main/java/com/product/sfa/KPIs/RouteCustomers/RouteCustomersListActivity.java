package com.product.sfa.KPIs.RouteCustomers;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Build;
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

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.LocationServices;
import com.product.sfa.HomeActivity;
import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.NewHomeActivity;
import com.product.sfa.R;

import com.product.sfa.customer.customerlist.CustomerListListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.AreaListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.TypeListTableAdapter;
import com.product.sfa.utils.sqlite.model.AreaModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.TypeModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.NotNull;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import javax.annotation.Nullable;

public class RouteCustomersListActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomerListListener {


private ArrayList<CustomerDataModel> customer_list = new ArrayList<>();
    private ArrayList<CustomerDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    private RecyclerView rvCustomer;
    LanguageManager languageManager;
    ProgressBar progressBar;
    RelativeLayout rl_title, rlBack;
    EditText etSearch;
    ImageView ivBack, ivSearch, ivClear, iv_menu;
    TextView tvActivityTitle, tv_customer_count;
    View albView,viewPopUp;
    String cus_id, transaction_id;
    private RouteCustomersListAdapter customerListAdapter;
    private Spinner scheduleSpinner, cusTypeSpinner, areaSpinner;
    String selectedCusType = "0", selectedArea = "0", selectedSch = "1";
    SpinnerAdapter schAdapter, typeAdapter, areaAdapter;
    boolean scheduledTouchFlag = false, areaTouchFlag = false, typeTouchFlag = false;
    private ArrayList<SpinnerDataModel> cusTypeList;
    private ArrayList<SpinnerDataModel> schList, areaList;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        CustomerTableAdapter.init(this);
        CustomerVisitStatusTableAdapter.init(this);
        LocationTableAdapter.init(this);
        AreaListTableAdapter.init(this);
        TypeListTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_customers_list);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getcustomerdata();
        initSpinners();
        listeners();
    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onResume() {
        super.onResume();
        getcustomerdata();
        //   clearData();
        // filteredCustomers();
        //   customer_list.clear();
        //  customer_list.addAll(CustomerTableAdapter.getAllRouteCustomers());
        initCustomerRecyclerView();
        filteredCustomers();

    }


    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        iv_menu = findViewById(R.id.iv_menu);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        rl_title = albView.findViewById(R.id.rl_title);
        tv_customer_count = findViewById(R.id.tv_customer_count);
        scheduleSpinner = findViewById(R.id.sp_schedule);
        areaSpinner = findViewById(R.id.sp_area_list);
        cusTypeSpinner = findViewById(R.id.sp_cus_type);
        languageManager = new LanguageManager(this);
//        scheduleSpinner.setFocusableInTouchMode(true);
        areaSpinner.setFocusableInTouchMode(true);
        cusTypeSpinner.setFocusableInTouchMode(true);
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Route_Customers));
    }
    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        customerListAdapter = new RouteCustomersListAdapter(this, customer_list, cus_id, transaction_id);
        rvCustomer.setAdapter(customerListAdapter);
    }

    private void clearData() {
        customer_list.clear();
        customerListAdapter.notifyDataSetChanged();
    }
  private void listeners() {

      rlBack.setOnClickListener(view -> {
//          Intent intent = new Intent(RouteCustomersListActivity.this, KPIsActivity.class);
//          startActivity(intent);
          finish();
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
                  customerListAdapter.updateList(filter(editable.toString().toLowerCase()));
                  ivClear.setVisibility(View.VISIBLE);
              } else {
                  customerListAdapter.updateList(customer_list);
                  ivClear.setVisibility(View.INVISIBLE);
              }
          }

      });
      ivClear.setOnClickListener(view -> {
          etSearch.setText("");
      });
      cusTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
          @RequiresApi(api = Build.VERSION_CODES.O)
          @Override
          public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
              if (typeTouchFlag) {
                  filteredCustomers();
                  cusTypeSpinner.clearFocus();
              }
          }

          @Override
          public void onNothingSelected(AdapterView<?> parent) {
              cusTypeSpinner.clearFocus();

          }
      });
      cusTypeSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
          @Override
          public void onFocusChange(View v, boolean hasFocus) {
              if (hasFocus) {
                  typeTouchFlag = true;
                  cusTypeSpinner.performClick();
              } else {
                  typeTouchFlag = false;
              }
          }
      });

      areaSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
          @RequiresApi(api = Build.VERSION_CODES.O)
          @Override
          public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
              if (areaTouchFlag) {
                  filteredCustomers();
                  areaSpinner.clearFocus();
              }

          }

          @Override
          public void onNothingSelected(AdapterView<?> parent) {
              areaSpinner.clearFocus();
          }
      });
      areaSpinner.setOnFocusChangeListener(new View.OnFocusChangeListener() {
          @Override
          public void onFocusChange(View v, boolean hasFocus) {
              if (hasFocus) {
                  areaTouchFlag = true;
                  areaSpinner.performClick();
              } else {
                  areaTouchFlag = false;

              }
          }
      });


  }
    public void initSpinners() {

        cusTypeList = new ArrayList<>();
        ArrayList<TypeModel> typeList = TypeListTableAdapter.getAllType();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.customer_category));
        cusTypeList.add(dataModel);
        for (int i = 0; i < typeList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(typeList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(typeList.get(i).getClsName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(typeList.get(i).getClsArabicName());
            }
            cusTypeList.add(data);
        }

        typeAdapter = new SpinnerAdapter(RouteCustomersListActivity.this, cusTypeList);
        cusTypeSpinner.setAdapter(typeAdapter);


        areaList = new ArrayList<>();
        ArrayList<AreaModel> areas = AreaListTableAdapter.getAllArea();
        dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.customer_area));
        areaList.add(dataModel);
        for (int i = 0; i < areas.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(areas.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(areas.get(i).getAreaName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(areas.get(i).getAreaArabicName());
            }
            areaList.add(data);
        }

        areaAdapter = new SpinnerAdapter(RouteCustomersListActivity.this, areaList);
        areaSpinner.setAdapter(areaAdapter);



    }

    private void getcustomerdata() {
        onGoingTransaction_list.clear();
        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
        if (onGoingTransaction_list.size() > 0) {
            cus_id = onGoingTransaction_list.get(0).getCusID();
            transaction_id = onGoingTransaction_list.get(0).getTransactionID();
        } else {
            cus_id = "0";
            transaction_id = "0";
        }

        customerListAdapter = new RouteCustomersListAdapter(this, customer_list, cus_id, transaction_id);
        rvCustomer.setAdapter(customerListAdapter);


    }

    @Override
    public void onBackPressed() {
        StartEndDayProcessSharedPref.setSearchText(etSearch.getText().toString());
//        Intent intent = new Intent(RouteCustomersListActivity.this, HomeActivity.class);
        Intent intent = new Intent(RouteCustomersListActivity.this, NewHomeActivity.class);
        startActivity(intent);
        finish();
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void filteredCustomers() {
        customer_list.clear();
        if (progressBar.isShowing()) {
            progressBar.show();
        }

              selectedSch = "0";

            getCustomerDataFilter();

        customerListAdapter.updateList(filter(etSearch.getText().toString()));
        tv_customer_count.setText(String.valueOf(customer_list.size()));
    }
    private void getCustomerDataFilter() {
        customer_list.clear();
        item_list = CustomerTableAdapter.getAllRouteCustomersWithConditions(selectedSch, areaList.get(areaSpinner.getSelectedItemPosition()).getId(), cusTypeList.get(cusTypeSpinner.getSelectedItemPosition()).getId(),getWhereQuery());
        for (int i = 0; i < item_list.size(); i++) {
            CustomerDataModel model = new CustomerDataModel();
            model.setpKey(item_list.get(i).getpKey());
            model.setCus_ID(item_list.get(i).getCus_ID());
            model.setCus_Name(item_list.get(i).getCus_Name());
            model.setCus_Code(item_list.get(i).getCus_Code());
            model.setCus_GeoCode(item_list.get(i).getCus_GeoCode());
            model.setCus_Email(item_list.get(i).getCus_Email());
            model.setCus_Address(item_list.get(i).getCus_Address());
            model.setTransaction_count(item_list.get(i).getTransaction_count());
            model.setIsScheduled(item_list.get(i).getIsScheduled());
            model.setCus_area(item_list.get(i).getCus_area());
            model.setCus_type(item_list.get(i).getCus_type());
            model.setCus_RecaptureGeo(item_list.get(i).getCus_RecaptureGeo());
            model.setRcs_SelectionType(item_list.get(i).getRcs_SelectionType());
            model.setRcs_FencingRadius(item_list.get(i).getRcs_FencingRadius());
            model.setVisit_seqNo(item_list.get(i).getVisit_seqNo());
            model.setCus_enforce_customerselection(item_list.get(i).getCus_enforce_customerselection());
            model.setCusNameArabic(item_list.get(i).getCusNameArabic());
            model.setArdata(item_list.get(i).getArdata());
            model.setOrddata(item_list.get(i).getOrddata());
            model.setInvdata(item_list.get(i).getInvdata());
            model.setCus_end_status(item_list.get(i).getCus_end_status());
            model.setCus_area_name(item_list.get(i).getCus_area_name());
            model.setCus_type_name(item_list.get(i).getCus_type_name());
            if (cus_id.equals(item_list.get(i).getCus_ID())) {
                customer_list.add(0, model);
            } else {
                customer_list.add(model);
            }

        }
        customerListAdapter.notifyDataSetChanged();


    }
    private String getWhereQuery(){
        String qry = "";
        return qry;
    }
    public ArrayList<CustomerDataModel> filter(String searchKey) {
        ArrayList<CustomerDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            CustomerDataModel model = customer_list.get(i);
            if (model.getCus_Name().toLowerCase().contains(searchKey) || model.getCus_Code().toLowerCase().contains(searchKey) || model.getCusNameArabic().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onConnected(@Nullable @org.jetbrains.annotations.Nullable Bundle bundle) {

    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    @Override
    public void onConnectionFailed(@NonNull @NotNull ConnectionResult connectionResult) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void OnClick() {

    }

    @Override
    public void popupforseqoverride(String custid, String custcode, String cusname, String cusnamearb, String transcount, String trnid, int prevsequence, int currentseq) {

    }

    @Override
    public void sequenceapprovalpage(String custid, String custcode, String cusname, String cusnamearb, String transcount, String trnid) {

    }
}