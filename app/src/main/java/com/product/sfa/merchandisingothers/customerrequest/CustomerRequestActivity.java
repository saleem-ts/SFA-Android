package com.product.sfa.merchandisingothers.customerrequest;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.closedRequest.ClosedCustomerRequestActivity;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class CustomerRequestActivity extends AppCompact {
    View inventView;
    RelativeLayout rlTitle,rl_add_request;
    TextView tvTitle,count,NoData;
    ImageView ivBack,ivMenu;
    RecyclerView rvReq;
    String customer_id, transaction_id,fromPage,CusVisit;
    private ArrayList<CustomerRequestDataModel> reqList = new ArrayList<>();
    private CustomerRequestAdapter reqAdapter;
    LanguageManager languageManager;
    LinearLayout ll_divider_add;
    String CustomerID="";
    private Spinner spCategories,spType;
    ArrayList<SpinnerDataModel> spinnerList;
    ArrayList<SpinnerDataModel> spinnerList2;
    SpinnerAdapter SpinnerAdapter,SpinnerAdapterType;
    String type="0",date="0",date1,typeData,dateData;
    Animation fadeInAnimation;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NewRequestTableAdapter.init(this);
        NewRequestTypeAdapter.init(this);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_customer_request);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
        setSpinnerData();
        setSpinnerData2();

        listner();
    }


    private void setSpinnerData() {
        ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllDateData(customer_id);
        if (fromPage.equals("kpi") || fromPage.equals("ahHome")) {
            spinnerList.clear();
            String date_time_string = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DDMMMYYYY);
            String date = "";
            String[] dateTimeParts = date_time_string.split("\\|");
            date1 = dateTimeParts[0].trim();
            spinnerList.clear();
            SpinnerDataModel model1 = new SpinnerDataModel();
            SpinnerDataModel model2 = new SpinnerDataModel();
            model1.setName(getResources().getString(R.string.Select_Date));
            model1.setId("0");

            spinnerList.add(model1);
            model2.setName(date1);
            model2.setId("1");
            spinnerList.add(model2);
        }

     else{
         spinnerList.clear();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.Select_Date));
        model1.setId("0");
        spinnerList.add(model1);
        for (int i = 0; i < list.size(); i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(list.get(i).getDate());
            model.setId(String.valueOf(i + 1));
            spinnerList.add(model);
        }
    }
        SpinnerAdapter = new SpinnerAdapter(this, spinnerList);
        spCategories.setAdapter(SpinnerAdapter);
    }
    private void setSpinnerData2() {
        ArrayList<CaptureImageAssetTrackingArrayList> data = NewRequestTypeAdapter.getAllReqTypes();
        spinnerList2.clear();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.Select_Request_Type));
        model1.setId("0");
        spinnerList2.add(model1);
        for (int i = 0; i < data.size(); i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            if(languageManager.getLang().equals("en"))
                model.setName(data.get(i).getName());
            else
                model.setName(data.get(i).getReqTypeArabic());
            model.setId(data.get(i).getID());
            spinnerList2.add(model);
        }
        SpinnerAdapterType = new SpinnerAdapter(this, spinnerList2);
        spType.setAdapter(SpinnerAdapterType);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if(customer_id.equals("")){
            getItemDataSpinnerOutsideCustomer();
        }
        else {
            getItemDataSpinner();
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            CusVisit = getIntent().getStringExtra("CusVisit");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        fromPage = savedInstanceState.getString("fromPage");
        CusVisit = savedInstanceState.getString("CusVisit");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("fromPage", fromPage);
        outState.putString("CusVisit", CusVisit);

    }
    private void cast() {
        inventView = findViewById(R.id.abl_title);
        rlTitle = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rvReq = findViewById(R.id.rv_request_home);
        NoData = findViewById(R.id.tv_nodata_return_retuest);
        rl_add_request = findViewById(R.id.rl_add_request_home);
        count = findViewById(R.id.tv_ar_collection_count_ar_collection_home);
        ll_divider_add = findViewById(R.id.lin_divider_add);
        languageManager=new LanguageManager(this);

        spCategories=findViewById(R.id.sp_categories);
        spType=findViewById(R.id.sp_type);
        spinnerList = new ArrayList<>();
        spinnerList2 = new ArrayList<>();
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        ivMenu = inventView.findViewById(R.id.iv_menu);
        ivBack = inventView.findViewById(R.id.iv_back);


    }


    private void initValuesToViews() {
        if (fromPage.equals("ah") || fromPage.equals("ahHome")){
        tvTitle.setText(getResources().getString(R.string.Customer_Request_ah));
            rl_add_request.setVisibility(View.GONE);
            ll_divider_add.setVisibility(View.GONE);}
        else if(fromPage.equals("kpi")){
            tvTitle.setText(getResources().getString(R.string.Customer_Request_kpi));
            rl_add_request.setVisibility(View.GONE);
            ll_divider_add.setVisibility(View.GONE);
        }
        else{
            tvTitle.setText(getResources().getString(R.string.Customer_Request));
            rl_add_request.setVisibility(View.VISIBLE);
            ll_divider_add.setVisibility(View.VISIBLE);
        }
        ivMenu.setVisibility(View.VISIBLE);

    }

    private void initItemsRecyclerView() {
        setCustomerLayoutManager();
        reqAdapter= new CustomerRequestAdapter( this, reqList,customer_id ,fromPage);
        rvReq.setAdapter( reqAdapter);
    }
    private void setCustomerLayoutManager() {
        rvReq.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );


    }


    private void getItemDataSpinner() {
        reqList.clear();
       if (date.equals("0") && type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list;
           if(CusVisit.equals("CusVisit")) {
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDatacusVisit(customer_id,transaction_id);
           }else{
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderData(customer_id);

           }
            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setDate(list.get(i).getDate());
                if(languageManager.getLang().equals("en")){
                    model.setStaus(list.get(i).getStaus());
                    model.setReq_response(list.get(i).getReq_response());
                }else
                {
                    model.setStaus(list.get(i).getStatusArabic());
                    model.setReq_response(list.get(i).getReq_responseArabic());
                }
                reqList.add(model); //saving data into arraylist

            }
       }else if ( !date.equals("0") && type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list;
           if(CusVisit.equals("CusVisit")) {
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDateCusVisit(customer_id,dateData,transaction_id);
           }else{
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDate(customer_id,dateData);

           }
           for (int i = 0; i < list.size(); i++) {
               CustomerRequestDataModel model = new CustomerRequestDataModel();
               model.setReq_code(list.get(i).getReq_code());
               model.setReq_ID(list.get(i).getReq_ID());
               model.setDate(list.get(i).getDate());
               model.setDate(list.get(i).getDate());
               if(languageManager.getLang().equals("en")){
                   model.setStaus(list.get(i).getStaus());
                   model.setReq_response(list.get(i).getReq_response());
               }else
               {
                   model.setStaus(list.get(i).getStatusArabic());
                   model.setReq_response(list.get(i).getReq_responseArabic());
               }
               reqList.add(model); //saving data into arraylist

           }
       }else if ( date.equals("0") && !type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list;
           if(CusVisit.equals("CusVisit")) {
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByReqIDCusVisit(customer_id,type,transaction_id);
           }else{
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByReqID(customer_id,type);

           }

           for (int i = 0; i < list.size(); i++) {
               CustomerRequestDataModel model = new CustomerRequestDataModel();
               model.setReq_code(list.get(i).getReq_code());
               model.setReq_ID(list.get(i).getReq_ID());
               model.setDate(list.get(i).getDate());
               model.setStaus(list.get(i).getStaus());
               model.setReq_response(list.get(i).getReq_response());
               model.setDate(list.get(i).getDate());
               reqList.add(model); //saving data into arraylist

           }
       }else if ( !date.equals("0") && !type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list;
           if(CusVisit.equals("CusVisit")) {
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDateAndReqIDCusVisit(customer_id,dateData,type,transaction_id);
           }else{
               list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDateAndReqID(customer_id,dateData,type);
           }

           for (int i = 0; i < list.size(); i++) {
               CustomerRequestDataModel model = new CustomerRequestDataModel();
               model.setReq_code(list.get(i).getReq_code());
               model.setReq_ID(list.get(i).getReq_ID());
               model.setDate(list.get(i).getDate());
               model.setStaus(list.get(i).getStaus());
               model.setReq_response(list.get(i).getReq_response());
               model.setDate(list.get(i).getDate());
               reqList.add(model); //saving data into arraylist

           }
       }

        if (reqList.size()==0)
            NoData.setVisibility(View.VISIBLE);
        else
            NoData.setVisibility(View.GONE);
        count.setText(String.valueOf(reqList.size()));
        reqAdapter.notifyDataSetChanged(); //notify to the adapater

    }
    private void getItemDataSpinnerOutsideCustomer() {
        date="1";
        reqList.clear();
        if (date.equals("0") && type.equals("0") ){
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataOutsideCustomer();

            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                reqList.add(model); //saving data into arraylist

            }
        }else if ( !date.equals("0") && type.equals("0") ){
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDateOutsideCus(date1);

            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                reqList.add(model); //saving data into arraylist

            }
        }else if ( date.equals("0") && !type.equals("0") ){
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByReqIDOutsideCus(type);

            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                reqList.add(model); //saving data into arraylist

            }
        }else if ( !date.equals("0") && !type.equals("0") ){
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDateAndReqIDOutsideCus(dateData,type);

            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                reqList.add(model); //saving data into arraylist

            }
        }

        if (reqList.size()==0)
            NoData.setVisibility(View.VISIBLE);
        else
            NoData.setVisibility(View.GONE);
        count.setText(String.valueOf(reqList.size()));
        reqAdapter.notifyDataSetChanged(); //notify to the adapater

    }

    private void getItemData() {
        reqList.clear();
        if(fromPage.equals("ahHome")) {
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataKPI();
            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                model.setCustId(list.get(i).getCustId());
                model.setCusCode(CustomerTableAdapter.getSingleCustomerCode(list.get(i).getCustId()));
                if (languageManager.getLang().equals("en")) {
                    model.setCusName(CustomerTableAdapter.getSingleCustomerName(list.get(i).getCustId()));
                } else {
                    model.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(list.get(i).getCustId()));
                }
                reqList.add(model);
            }
        }
        else if(fromPage.equals("kpi")) {
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataKPI();
            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                model.setCustId(list.get(i).getCustId());
                model.setCusCode(CustomerTableAdapter.getSingleCustomerCode(list.get(i).getCustId()));
                if (languageManager.getLang().equals("en")) {
                    model.setCusName(CustomerTableAdapter.getSingleCustomerName(list.get(i).getCustId()));
                } else {
                    model.setCusName(CustomerTableAdapter.getSingleCustomerNameArabic(list.get(i).getCustId()));
                }
                reqList.add(model);
            }
        }
        else {
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderData(customer_id);

            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = new CustomerRequestDataModel();
                model.setReq_code(list.get(i).getReq_code());
                model.setReq_ID(list.get(i).getReq_ID());
                model.setDate(list.get(i).getDate());
                model.setStaus(list.get(i).getStaus());
                model.setReq_response(list.get(i).getReq_response());
                model.setDate(list.get(i).getDate());
                reqList.add(model); //saving data into arraylist

            }

        }
        count.setText(String.valueOf(reqList.size()));
        reqAdapter.notifyDataSetChanged(); //notify to the adapater

    }
    private void listner() {
        ivBack.setOnClickListener(view -> {
            finish();
        });
        ivMenu.setOnClickListener(v -> {
            PopupMenu menuObject = new PopupMenu(this, v);

            menuObject.inflate(R.menu.closed_customer_request);

            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                @Override
                public boolean onMenuItemClick(MenuItem item) {
                    switch ((item.getItemId())) {

                        case R.id.requests:
                            Intent intent = new Intent(CustomerRequestActivity.this, ClosedCustomerRequestActivity.class);
//                            intent.putExtra("customer_id",customerId);
                            startActivity(intent);
                    }
                    return true;
                }
            });
            menuObject.show();
        });
        rl_add_request.setOnClickListener(view -> {

            rl_add_request.startAnimation(fadeInAnimation);

            Intent intent = new Intent(CustomerRequestActivity.this, NewRequestDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            // intent.putExtra("req_ID", reqID);
            startActivity(intent);
        });


        spCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                date = spinnerList.get(position).getId();
                dateData = spinnerList.get(position).getName();
                if(customer_id.equals("")){
                    getItemDataSpinnerOutsideCustomer();
                }
                else {
                    getItemDataSpinner();
                }
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                type = spinnerList2.get(position).getId();
                typeData = spinnerList2.get(position).getName();
                if(customer_id.equals("")){
                    getItemDataSpinnerOutsideCustomer();
                }
                else {
                    getItemDataSpinner();
                }
            }


            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
}