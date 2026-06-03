package com.product.sfa.merchandisingothers.customerrequest.closedRequest;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTypeAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.volley.Constants.GetClosedCustomerRequestsKeys;
import static com.product.sfa.utils.volley.Constants.GetClosedCustomerRequestsPHP;
import static com.product.sfa.utils.volley.Constants.GetClosedCustomerRequestsTag;

public class ClosedCustomerRequestActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View inventView;
    RelativeLayout rlTitle;
    TextView tvTitle,count,NoData;
    ImageView ivBack;
    RecyclerView rvReq;
    String customer_id, transaction_id,fromPage;
    private ArrayList<CustomerRequestDataModel> reqList = new ArrayList<>();
    private ArrayList<CustomerRequestDataModel> reqListNew = new ArrayList<>();
    private ClosedCustomerRequestAdapter reqAdapter;
    LanguageManager languageManager;
    LinearLayout ll_divider_add;
    String[] uniqueDatesArray;
    String[] typeArray;
//    String CustomerID="";
    private Spinner spCategories,spType;
    ArrayList<SpinnerDataModel> spinnerList;
    ArrayList<SpinnerDataModel> spinnerList2;
    SpinnerAdapter SpinnerAdapter,SpinnerAdapterType;
    String type="0",date="0",typeData,dateData;
    Animation fadeInAnimation;
    ProgressBar progressBar;
    private LogFile logFile;

    SimpleDateFormat inputFormat = new SimpleDateFormat("yy-MM-dd | HH:mm", Locale.ENGLISH);

    // Define the format of the output date
    SimpleDateFormat dateFormat = new SimpleDateFormat("yy MMM dd", Locale.ENGLISH);

    // Define the format of the output time
    SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.ENGLISH);
    String outputDateString;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        NewRequestTableAdapter.init(this);
        NewRequestTypeAdapter.init(this);
        setContentView(R.layout.activity_closed_customer_request);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecyclerView();
//        setSpinnerData();
//        setSpinnerData2();
        getClosedRequestData();

        listner();
    }

    private void getClosedRequestData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URL + GetClosedCustomerRequestsPHP)
                    .setTag(GetClosedCustomerRequestsTag)
                    .setListener(this)
                    .setKeys(GetClosedCustomerRequestsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    private void setSpinnerData() {

        spinnerList.clear();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.Select_Date));
        model1.setId("0");
        spinnerList.add(model1);
        for (int i = 0; i < uniqueDatesArray.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(uniqueDatesArray[i]);
            model.setId(String.valueOf(i+1));
            spinnerList.add(model);
        }
        SpinnerAdapter = new SpinnerAdapter(this, spinnerList);
        spCategories.setAdapter(SpinnerAdapter);




    }
    private void setSpinnerData2() {
        spinnerList2.clear();
        SpinnerDataModel model1 = new SpinnerDataModel();
        model1.setName(getResources().getString(R.string.Select_Request_Type));
        model1.setId("0");
        spinnerList2.add(model1);
        for (int i = 0; i < typeArray.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(NewRequestTypeAdapter.getSingleReqTypeName(typeArray[i]));
            model.setId(typeArray[i]);
            spinnerList2.add(model);
        }
        SpinnerAdapterType = new SpinnerAdapter(this, spinnerList2);
        spType.setAdapter(SpinnerAdapterType);
    }

    @Override
    protected void onResume() {
        super.onResume();
//        if(customer_id.equals("")){
//            getItemDataSpinnerOutsideCustomer();
//        }
//        else {
//            getItemDataSpinner();
//        }
    }
    private void getIntentValues() {
//        if (getIntent().hasExtra("customer_id")) {
//            customer_id = getIntent().getStringExtra("customer_id");
//            transaction_id = getIntent().getStringExtra("transaction_id");
//            fromPage = getIntent().getStringExtra("fromPage");
//
//        } else {
//            throw new RuntimeException("No customerID has been send via intent");
//        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
//        customer_id = savedInstanceState.getString("customer_id");
//        transaction_id = savedInstanceState.getString("transaction_id");
//        fromPage = savedInstanceState.getString("fromPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
//        outState.putString("customer_id", customer_id);
//        outState.putString("transaction_id", transaction_id);
//        outState.putString("fromPage", fromPage);

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        inventView = findViewById(R.id.abl_title);
        rlTitle = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rvReq = findViewById(R.id.rv_request_home);
        NoData = findViewById(R.id.tv_nodata_return_retuest);
        count = findViewById(R.id.tv_ar_collection_count_ar_collection_home);
        ll_divider_add = findViewById(R.id.lin_divider_add);
        languageManager=new LanguageManager(this);

        spCategories=findViewById(R.id.sp_categories);
        spType=findViewById(R.id.sp_type);
        spinnerList = new ArrayList<>();
        spinnerList2 = new ArrayList<>();
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new  ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
    }


    private void initValuesToViews() {

            tvTitle.setText(getResources().getString(R.string.Closed_Customer_Request));

    }

    private void initItemsRecyclerView() {
        setCustomerLayoutManager();
        reqAdapter= new ClosedCustomerRequestAdapter( this, reqList);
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
            ArrayList<CustomerRequestDataModel> list = reqListNew;

            for (int i = 0; i < list.size(); i++) {
                CustomerRequestDataModel model = list.get(i);
                reqList.add(model); //saving data into arraylist

            }
       }else if ( !date.equals("0") && type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list = reqListNew;

           for (int i = 0; i < list.size(); i++) {
               CustomerRequestDataModel model = list.get(i);
               if(dateData.equals(list.get(i).getDateTime())) {
                   reqList.add(model); //saving data into arraylist
               }

           }
       }else if ( date.equals("0") && !type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list = reqListNew;

           for (int i = 0; i < list.size(); i++) {
               CustomerRequestDataModel model = list.get(i);
               if(type.equals(list.get(i).getReq_type())) {
                   reqList.add(model); //saving data into arraylist
               }//saving data into arraylist

           }
       }else if ( !date.equals("0") && !type.equals("0") ){
           ArrayList<CustomerRequestDataModel> list = reqListNew;

           for (int i = 0; i < list.size(); i++) {
               CustomerRequestDataModel model = list.get(i);
               if(type.equals(list.get(i).getReq_type()) && dateData.equals(list.get(i).getDateTime())) {
                   reqList.add(model); //saving data into arraylist
               }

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
            ArrayList<CustomerRequestDataModel> list = NewRequestTableAdapter.getAllCustomerRequestHeaderDataByDateOutsideCus(dateData);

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

    private void listner() {
        rlTitle.setOnClickListener(view -> {
            finish();
        });

        spCategories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                date = spinnerList.get(position).getId();
                dateData = spinnerList.get(position).getName();
                getItemDataSpinner();

//                spinnerFilter(spinnerList.get(position).getId(),spinnerList2.get(spType.getSelectedItemPosition()).getId());
//                spinnerFilter(spinnerList.get(spCategories.getSelectedItemPosition()).getId(),spinnerList2.get(spType.getSelectedItemPosition()).getId());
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
                getItemDataSpinner();
              //  spinnerFilter(spinnerList.get(spCategories.getSelectedItemPosition()).getId(), spinnerList2.get(position).getId());
//                spinnerFilter(spinnerList.get(spCategories.getSelectedItemPosition()).getId(), spinnerList2.get(spType.getSelectedItemPosition()).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }
    private void spinnerFilter(String date, String type) {
        ArrayList<CustomerRequestDataModel> list = new ArrayList<>();
        for (int i = 0; i < reqList.size(); i++) {
            CustomerRequestDataModel model = reqList.get(i);
            if (date.equals("0") && (type.equals("") || type.equals("0"))) {
                list.add(model);
            } else if (!(date.equals("0")) && (type.equals("") || type.equals("0"))) {
                if (date.equals(model.getDate())) {
                    list.add(model);
                }
            } else if (!(date.equals("") && (type.equals("") || type.equals("0")))) {
                if (date.equals(model.getDate()) && type.equals(model.getReq_type())) {
                    list.add(model);
                }
            }
        }
        reqAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            NoData.setVisibility(View.VISIBLE);
//            clFooter.setVisibility(View.GONE);
        } else {
            NoData.setVisibility(View.GONE);
//            clFooter.setVisibility(View.VISIBLE);
        }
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
            case GetClosedCustomerRequestsTag: {

                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    NoData.setVisibility(View.VISIBLE);
                    reqAdapter.notifyDataSetChanged();

                } else {
                    try {
                        NoData.setVisibility(View.GONE);
                        reqList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetClosedCustomerRequestsJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            CustomerRequestDataModel model = new CustomerRequestDataModel();
                            model.setReq_code(res[i][0]);
                            model.setReq_desc(res[i][1]);
                            model.setReq_type((res[i][2]));
                            model.setRei_image(res[i][4]);
                            if (languageManager.getLang().equals("en")) {
                                model.setStaus(res[i][5]);
                                model.setReq_response_type(res[i][3]);

                            }else {
                                model.setStaus(res[i][10]);
                                model.setReq_response_type(res[i][11]);

                            }
                            model.setCustId(res[i][6]);
                            model.setRemark(res[i][7]);
                            model.setReq_response_img(res[i][8]);
                            model.setDate(res[i][9]);
                            String dateTimeString = res[i][9];
                            try {
                                Date dateTime = inputFormat.parse(dateTimeString);
                                model.setDateTime(dateFormat.format(dateTime));
                                // Format the date and time separately
                                String formattedDate = dateFormat.format(dateTime);
                                Log.d("formattedDate", formattedDate);
                            } catch (ParseException e) {
                                e.printStackTrace();
                            }


                            reqList.add(model);
                            reqListNew.add(model);

                            SpinnerDataModel model2 = new SpinnerDataModel();
                            model2.setName(res[i][9]);
                            model2.setId(String.valueOf(i));
                            spinnerList.add(model2);

                            SpinnerDataModel model3 = new SpinnerDataModel();
                            model3.setName(NewRequestTypeAdapter.getSingleReqTypeName(res[i][2]));
                            model3.setId(String.valueOf(i));
                            spinnerList2.add(model3);
                        }
                        HashSet<String> uniqueDates = new HashSet<>();
                        HashSet<String> uniqueType = new HashSet<>();

                        // Iterate through the customerData ArrayList
                        for (CustomerRequestDataModel customer : reqList) {
                            // Assuming Customer class has a method getDate() that returns the date
                            String date = customer.getDateTime();
                            uniqueDates.add(date);
                            String type = customer.getReq_type();
                            uniqueType.add(type);
                        }

                        // Convert HashSet back to an array if needed
                        uniqueDatesArray = uniqueDates.toArray(new String[0]);
                        typeArray = uniqueType.toArray(new String[0]);

                        setSpinnerData();
                        setSpinnerData2();

                        reqAdapter.notifyDataSetChanged();
                        count.setText(String.valueOf(reqList.size()));
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetClosedCustomerRequestsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetClosedCustomerRequestsTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetClosedCustomerRequestsPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetClosedCustomerRequestsTag);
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
}