package com.product.sfa.KPIs.custimeduration;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;
import static com.product.sfa.utils.volley.Constants.selTimeDurationDetail;
import static com.product.sfa.utils.volley.Constants.selTimeDurationDetailKeys;
import static com.product.sfa.utils.volley.Constants.selTimeDurationDetailTag;

public class CustomerTimeDurationActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<CustomerVisitStatusDataModel> customerVisitStatusActivityList = new ArrayList<>();
    private RecyclerView rvCustomer;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    CustomerTimeDurationAdapter customerTimeDurationAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        CustomerVisitStatusTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in_home_action_history);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getCustomerData();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getCustomerData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + selTimeDurationDetail)
                    .setTag(selTimeDurationDetailTag)
                    .setListener(this)
                    .setKeys(selTimeDurationDetailKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId()})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
//        customerVisitStatusActivityList.clear();
//        customerVisitStatusActivityList.addAll(CustomerVisitStatusTableAdapter.getCusDuration());
//        customerTimeDurationAdapter.notifyDataSetChanged();
//
//        if(customerVisitStatusActivityList.size()>0){
//            tvNoData.setVisibility(View.GONE);
//        }
//        else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_loadin_home_history);
        etSearch = findViewById(R.id.tv_search_loadin_home_history);
        ivClear = findViewById(R.id.iv_clear_loadin_home_history);
        tvNoData = findViewById(R.id.tv_nodata_load_in_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.Time_spend_with_customer);
    }

    private void initCustomerRecyclerView() {
        try{
        rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        customerTimeDurationAdapter = new CustomerTimeDurationAdapter(this, customerVisitStatusActivityList);
        rvCustomer.setAdapter(customerTimeDurationAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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


    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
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
                    ivClear.setVisibility(View.VISIBLE);
                    customerTimeDurationAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    customerTimeDurationAdapter.updateList(customerVisitStatusActivityList);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }

    public ArrayList<CustomerVisitStatusDataModel> filter(String searchKey) {
        ArrayList<CustomerVisitStatusDataModel> list = new ArrayList<>();
        for (int i = 0; i < customerVisitStatusActivityList.size(); i++) {
            CustomerVisitStatusDataModel model = customerVisitStatusActivityList.get(i);
            if (model.getCustName().toLowerCase().contains(searchKey) || model.getCusCode().toLowerCase().contains(searchKey)) {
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
      try{
        switch (String.valueOf(tag)) {
            case selTimeDurationDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    customerTimeDurationAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    customerVisitStatusActivityList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.selTimeDurationDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CustomerVisitStatusDataModel model = new CustomerVisitStatusDataModel();
                        model.setCusID(res[i][0]);
                        model.setCusCode(res[i][1]);
                        model.setCustName(res[i][2]);
                        model.setCustNameArabic(res[i][3]);
                        model.setCreated_start_date(res[i][4]);
                        model.setStartTime(res[i][5]);
                        model.setEndTime(res[i][6]);
                        model.setDuration(res[i][7]);
                        customerVisitStatusActivityList.add(model);
                    }
                    customerTimeDurationAdapter.notifyDataSetChanged();
//                    tvCount.setText(String.valueOf(customer_list.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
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
          showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
      }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == selTimeDurationDetailTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), selTimeDurationDetailTag);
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
