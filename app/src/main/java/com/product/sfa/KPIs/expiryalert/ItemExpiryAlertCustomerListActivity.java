package com.product.sfa.KPIs.expiryalert;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.activecoupons.ActivecouponcustomersActivity;
import com.product.sfa.KPIs.activecoupons.ActivecouponcustomersAdapter;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.KPISelectCouponCustomersKeys;
import static com.product.sfa.utils.volley.Constants.KPISelectCouponCustomersPHP;
import static com.product.sfa.utils.volley.Constants.KPISelectCouponCustomersTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyCustomerKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyCustomerPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyCustomerTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyTag;

public class ItemExpiryAlertCustomerListActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    private ArrayList<CustomerDataModel> customer_list = new ArrayList<>();
    private ArrayList<CustomerDataModel> item_list = new ArrayList<>();
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    private RecyclerView rvCustomer;
    LanguageManager languageManager;
    ProgressBar progressBar;
    RelativeLayout rl_title, rlBack;
    EditText etSearch;
    ImageView ivBack, ivSearch, ivClear, iv_menu;
    TextView tvActivityTitle, tv_customer_count,tvNoData;
    View albView,viewPopUp;
    private ItemExpiryAlertCustomerListAdapter customerListAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_item_expiry_alert_customer_list);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();
        getActivecustomerdata();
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
        tvNoData = findViewById(R.id.tv_nodata_coupon_home);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);


    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.item_expiry_alert));
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers);
        setCustomerLayoutManager();
        customerListAdapter = new ItemExpiryAlertCustomerListAdapter(this,customer_list);
        rvCustomer.setAdapter(customerListAdapter);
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
    private void clearData() {
        customer_list.clear();
        customerListAdapter.notifyDataSetChanged();
    }
    private void listeners() {

        rlBack.setOnClickListener(view -> {
            Intent intent = new Intent(ItemExpiryAlertCustomerListActivity.this, KPIsActivity.class);
            startActivity(intent);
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
    public void getActivecustomerdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW +SelectKPIBatchExpiryNotifyCustomerPHP)
                    .setListener(this)
                    .setKeys(SelectKPIBatchExpiryNotifyCustomerKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(SelectKPIBatchExpiryNotifyCustomerTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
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
        switch (String.valueOf(tag)) {
            case SelectKPIBatchExpiryNotifyCustomerTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelectKPIBatchExpiryNotifyCustomerJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CustomerDataModel model = new CustomerDataModel();
                        model.setCus_ID(res[i][0]);
                        model.setCus_Code(res[i][1]);
                        model.setCus_Name(res[i][2]);
                        model.setCusNameArabic(res[i][2]);
                        customer_list.add(model);


                    }
                    tv_customer_count.setText(String.valueOf(customer_list.size()));
                    customerListAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelectKPIBatchExpiryNotifyCustomerTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), KPISelectCouponCustomersTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
}