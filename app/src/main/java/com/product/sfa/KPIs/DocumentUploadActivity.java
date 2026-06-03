package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.IntentFilter;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.FieldserviceKpi.ServiceRequestKpi.ServiceRequestKpiModel;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;

import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DocumentUploadAHPHP;
import static com.product.sfa.utils.volley.Constants.DocumentUploadAHTag;

public class DocumentUploadActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private RecyclerView rvItems,rvInvoices;
    private ArrayList<SalesHeaderDataModel> delNoteList = new ArrayList<>();
    View inventView;
    TextView tvAppBarTitle, tvNOData,tvCustomerName;
    RelativeLayout rlBack;
    CardView cvCustomer;
    ProgressBar progressBar;
    LanguageManager languageManager;
    String customer_id;
    EditText etSearch;
    ImageView ivClear;
    private DocumentAdapter dispatchedHeaderAdapter;
    Spinner customerSpinner;
    SpinnerAdapter spinnerAdapterCustomer;
    ArrayList<SpinnerDataModel> customerList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_copt_list);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        listners();

    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData();

    }

    private void listners() {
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
                    dispatchedHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    dispatchedHeaderAdapter.updateList(delNoteList);
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> etSearch.setText(""));

    }
    private void spinnerFilter(String cusId){
        try {
            if (delNoteList.size() > 0) {
                ArrayList<SalesHeaderDataModel> list = new ArrayList<>();
                for (int i = 0; i < delNoteList.size(); i++) {
                    SalesHeaderDataModel model = delNoteList.get(i);
                    if (cusId.equals("0")) {
                        list.add(model);
                    } else if (!(cusId.equals("0"))) {
                        if (cusId.equals(model.getCusId())) {
                            list.add(model);
                        }
                    }
                }
                dispatchedHeaderAdapter.updateList(list);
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
    public ArrayList<SalesHeaderDataModel> filter(String searchKey) {
        ArrayList<SalesHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < delNoteList.size(); i++) {
            SalesHeaderDataModel model = delNoteList.get(i);
            if (model.getSaleNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    @Override
    public void onBackPressed() {
        finish();
    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.document_capture));
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");

        } else {
            customer_id = "0";
        }

    }
    private void cast() {
        rvItems = findViewById(R.id.rv_customers);
        inventView =findViewById(R.id.rl_customer_operations_home);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        etSearch=findViewById(R.id.tv_search);
        ivClear=findViewById(R.id.iv_clear);
        tvNOData=findViewById(R.id.tv_no_data);
        cvCustomer=findViewById(R.id.cv_spinner_customer);
        tvCustomerName = findViewById(R.id.tv_hint);
        progressBar=new ProgressBar(this);
        languageManager= new LanguageManager(this);
        customerSpinner = findViewById(R.id.sp_customer);
        customerList = new ArrayList<>();
    }
//    private void getItemData() {
//
//        delNoteList.clear();
//        locationList.clear();
//        delNoteList.addAll(NewDeliveryHeaderTableAdapter.getAllDeliveryHeaderDataForAH());
//        if (delNoteList.size()==0){
//            tvNOData.setVisibility(View.VISIBLE);
//        }
//        else{
//            tvNOData.setVisibility(View.GONE);
//        }
//
//        dispatchedHeaderAdapter.notifyDataSetChanged();
//
//
//
//
//    }


    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW+ DocumentUploadAHPHP)
                    .setTag(DocumentUploadAHTag)
                    .setListener(this)
                    .setKeys(Constants.DocumentUploadRequestAHKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }


    private void initCustomerRecyclerView() {

        setCustomerLayoutManager();
        dispatchedHeaderAdapter = new DocumentAdapter(  this, delNoteList);
        rvItems.setAdapter(dispatchedHeaderAdapter);
//        setCustomerLayoutManager();
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(this,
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
            case DocumentUploadAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    delNoteList.clear();
                    tvNOData.setVisibility(View.VISIBLE);

                }
                else {
                    tvNOData.setVisibility(View.GONE);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DocumentUploadAHJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        delNoteList.clear();
                        customerList.clear();
                        SpinnerDataModel defaultCustomer = new SpinnerDataModel();
                        defaultCustomer.setId("0");
                        defaultCustomer.setName(getResources().getString(R.string.select_customer));
                        customerList.add(defaultCustomer);

                        for (int i = 0; i < res.length; i++) {
                            SalesHeaderDataModel model = new SalesHeaderDataModel();
                            model.setSaleNumber(res[i][1]);
                            model.setCreatedDate(res[i][2]);
                            model.setCreatedTime(res[i][3]);
                            model.setCusId(res[i][4]);
                            model.setCusCode(res[i][5]);
                            if(languageManager.getLang().equals("en"))
                                 model.setCusName(res[i][6]);
                            else
                                model.setCusName(res[i][13]);
                            delNoteList.add(model);
                            boolean alreadyAdded = false;
                            for (SpinnerDataModel c : customerList) {
                                if (c.getId().equals(res[i][4])) {
                                    alreadyAdded = true;
                                    break;
                                }
                            }
                            if (!alreadyAdded) {
                                SpinnerDataModel cus = new SpinnerDataModel();
                                cus.setId(res[i][4]);
                                cus.setCode(res[i][5]);
                                String cusName;
                                if (languageManager.getLang().equals("en"))
                                    cusName = res[i][6];
                                else
                                    cusName = res[i][13];
                                cus.setName(res[i][5] + " - " + cusName);
                                customerList.add(cus);
                            }
                        }
                        dispatchedHeaderAdapter.notifyDataSetChanged();
                        setCustomerSpinner();
                    }
                }

            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == DocumentUploadAHTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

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

                    if (selected.getId().equals("0")) {
                        tvCustomerName.setVisibility(View.VISIBLE);
                        spinnerFilter("0");
                    } else {
                        tvCustomerName.setVisibility(View.GONE);
                        spinnerFilter(selected.getId());
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) { }
            });
        }
    }





}