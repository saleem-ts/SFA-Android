package com.product.sfa.lmd.kpi.loadOut;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.lmd.customer.customeroperation.Return.ReturnDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.HashSet;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLoadOutHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetLoadOutHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetLoadOutHeaderTag;

public class KPILoadOutActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<ReturnDataModel> customer_list = new ArrayList<>();
    private RecyclerView rvCustomer;

    ImageView ivBack,ivSearch,ivClear;
    TextView tvActivityTitle,tvNoData;
    RelativeLayout rl_title;
    View albView;
    EditText etSearch;
    private Spinner spinnerOrder,spinnercus;
    ArrayList<SpinnerDataModel> spinnerOrderList,spinnercuslist;
    SpinnerAdapter SpinnerOrderAdapter,spinnercusAdapter;
    String orderStatus;
    private KPILoadOutAdapter Loadout_Adapter;
    ProgressBar progressBar;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpiload_out);
        cast();
        initValuesToViews();
        initCustomerRecyclerView ();
        getcustomerdata();
        listeners();
        setSpinnerOrderStatus();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listeners() {
        try{
        rl_title.setOnClickListener(view -> {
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
                    Loadout_Adapter.updateList(filter(editable.toString().toLowerCase()));
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    Loadout_Adapter.updateList(customer_list);
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        spinnerOrder.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (spinnerOrderList.get(position)!=null){
                    orderStatus = spinnerOrderList.get(position).getName();
                    if (orderStatus.equals("All Orders")){
                        Loadout_Adapter.updateList(customer_list);
//                        tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));
                    }else {
                        Loadout_Adapter.updateList(Filter(position));
                    }
                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {

            }

        });
        spinnercus.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position > 0) { // Skip "Select Customer"
                    String selectedCusId = spinnercuslist.get(position).getId();
                    Loadout_Adapter.updateList(filterByCustomer(selectedCusId));
                } else {
                    // Show all data if "Select Customer" chosen
                    Loadout_Adapter.updateList(customer_list);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private ArrayList<ReturnDataModel> filterByCustomer(String cusId) {
        ArrayList<ReturnDataModel> filteredList = new ArrayList<>();
        for (ReturnDataModel model : customer_list) {
            if (model.getCus_ID().equalsIgnoreCase(cusId)) {
                filteredList.add(model);
            }
        }

        if (filteredList.isEmpty()) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }

        return filteredList;
    }
    public ArrayList<ReturnDataModel> filter(String searchKey) {
        ArrayList<ReturnDataModel> filerList = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            ReturnDataModel model = customer_list.get(i);
            if (model.getRrh_RequestNumber().toLowerCase().contains(searchKey)) {
                filerList.add(model);
            }
        }
        return filerList;
    }

    private void initCustomerRecyclerView() {
        try{
        rvCustomer = findViewById(R.id.rv_customers_load_out_home_history);
        setCustomerLayoutManager();
        Loadout_Adapter = new KPILoadOutAdapter(this, customer_list);
        rvCustomer.setAdapter(Loadout_Adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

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

    public void onBackPressed() {
        finish();
    }
    private void getcustomerdata() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetLoadOutHeaderPHP)
                    .setTag(GetLoadOutHeaderTag)
                    .setListener(this)
                    .setKeys(GetLoadOutHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),""})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_load_out_home_history);
        etSearch = findViewById(R.id.tv_search_load_out_home_history);
        ivClear = findViewById(R.id.iv_clear_load_out_home_history);
        rl_title = albView.findViewById(R.id.rl_back);
        tvNoData = findViewById(R.id.tv_nodata);
        spinnerOrderList = new ArrayList<>();
        spinnerOrder = findViewById(R.id.sp_categories_load_out_home_history);
        spinnercus = findViewById(R.id.sp_categories_cus);
        new DismissKeyboard(this, findViewById(R.id.rl_load_out_home_history));
        progressBar = new ProgressBar(this);
        languageManager=new LanguageManager(this);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.KPI_Load_Out);
    }

    private void setSpinnerOrderStatus() {
        try{
        String[] sections = {getResources().getString(R.string.All),getResources().getString(R.string.partially_Delivered), getResources().getString(R.string.not_Delivered), getResources().getString(R.string.Not_Processed), getResources().getString(R.string.Good_Return),getResources().getString(R.string.Bad_Return)};
        spinnerOrderList.clear();;
        for (int i = 0; i < 6; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerOrderList.add(model);
        }
        SpinnerOrderAdapter = new SpinnerAdapter(KPILoadOutActivity.this, spinnerOrderList);
        spinnerOrder.setAdapter(SpinnerOrderAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private ArrayList<ReturnDataModel> Filter(int position) {
        ArrayList<ReturnDataModel> spinnerList = new ArrayList<>();
        if (position == 1) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("PD")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }
        else if (position == 2) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("ND")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }  else if (position == 3) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("NP")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }else if (position == 4) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("GR")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        }else if (position == 5) {
            for (int i = 0; i < customer_list.size(); i++) {
                if (customer_list.get(i).getStatus().equalsIgnoreCase("BR")) {
                    spinnerList.add(customer_list.get(i));
                }
            }
//            tvCount.setText(String.valueOf(spinnerList.size()));
            if(spinnerList.size() > 0){
                tvNoData.setVisibility(View.GONE);
            }else {
                tvNoData.setVisibility(View.VISIBLE);

            }
            return spinnerList;
        } else {
            return customer_list;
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
     try{
        switch (String.valueOf(tag)) {
            case GetLoadOutHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);
                        customer_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetLoadOutHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ReturnDataModel model = new ReturnDataModel();

                            model.setDate(res[i][0]);
                            model.setRrh_RequestNumber(res[i][1]);
                            model.setTime(res[i][2]);
                            model.setStatus(res[i][3]);
                            model.setDspID(res[i][4]);
                            model.setRrh_ID(res[i][5]);
                            model.setCus_ID(res[i][6]);
                            model.setCusCode(res[i][7]);
                            if(languageManager.getLang().equals("en"))
                            model.setCusName(res[i][8]);
                            else
                                model.setCusName(res[i][9]);

                            customer_list.add(model);
                        }
                        if (spinnercuslist == null) spinnercuslist = new ArrayList<>();
                        spinnercuslist.clear();

// Default item
                        SpinnerDataModel defaultItem = new SpinnerDataModel();
                        defaultItem.setId("");
                        defaultItem.setCode("");
                        defaultItem.setName(getResources().getString(R.string.select_customer));
                        spinnercuslist.add(defaultItem);

// To track unique IDs
                        HashSet<String> uniqueIds = new HashSet<>();

                        for (ReturnDataModel customer : customer_list) {

                            // Check if already added
                            if (!uniqueIds.contains(customer.getCus_ID())) {
                                uniqueIds.add(customer.getCus_ID()); // mark as added

                                SpinnerDataModel model = new SpinnerDataModel();
                                model.setId(customer.getCus_ID());
                                model.setCode(customer.getCusCode());
                                model.setName(customer.getCusName());

                                spinnercuslist.add(model);
                            }
                        }


// Setup spinner adapter
                        spinnercusAdapter = new SpinnerAdapter(KPILoadOutActivity.this, spinnercuslist);
                        spinnercus.setAdapter(spinnercusAdapter);

                        Loadout_Adapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e){
                        showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");

                    }
                }
            }
            break;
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
        if (tag == GetLoadOutHeaderTag) {
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "");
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