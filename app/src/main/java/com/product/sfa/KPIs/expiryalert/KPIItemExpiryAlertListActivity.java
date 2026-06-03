package com.product.sfa.KPIs.expiryalert;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.KPIsActivity;
import com.product.sfa.KPIs.RouteCustomers.RouteCustomersListActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertActivity;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertAdapter;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetSalesBatchExpiryNotifyKeys;
import static com.product.sfa.utils.volley.Constants.GetSalesBatchExpiryNotifyPHP;
import static com.product.sfa.utils.volley.Constants.GetSalesBatchExpiryNotifyTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchExpiryNotifyTag;

public class KPIItemExpiryAlertListActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ArrayList<ExpiryAlertDataModel> expiryAlertDataModels = new ArrayList<>();
    private RecyclerView rvExpiry;
    TextView tvActivityTitle, tvNodata,tvCount,tvCusName;
    RelativeLayout rl_title,rlBack;
    ImageView ivBack;
    View albView;
    Spinner sectionSpinner;
    String customerId,transaction_id,NoOfdays,days="0",customerCode,customerName;
    SpinnerAdapter spinnerAdapterSection;
    ArrayList<SpinnerDataModel> sectionList;
    ProgressBar progressBar;
    private KPIItemExpiryAlertListAdapter expiryAlertAdapter;
    private LogFile logFile;
    Animation fadeInAnimation;
    CardView cvCustomer;
    Spinner customerSpinner;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        setContentView(R.layout.activity_item_expiry_alert_list);
        cast();
        getIntentValues();
        setSpinnerSection();
        listener();
        initValuesToViews();
        initCustomerRecyclerView();
    }
    private void listener() {
        sectionSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                if (sectionList.get(position)!=null){
                    NoOfdays = sectionList.get(position).getName();
                    if (NoOfdays.equals("7 Days")){
                        days="7";
                    }
                    else if(NoOfdays.equals("15 Days")){
                        days="15";
                    }
                    else if(NoOfdays.equals("Today"))
                        days="0";

                    getItemData(days);
                    initCustomerRecyclerView();

                }

            }

            @Override
            public void onNothingSelected(AdapterView<?> adapterView) {
                days="0";
                getItemData(days);
                initCustomerRecyclerView();

            }

        });
        rlBack.setOnClickListener(view -> {
            Intent intent = new Intent(KPIItemExpiryAlertListActivity.this, ItemExpiryAlertCustomerListActivity.class);
            startActivity(intent);
            finish();
        });
        customerSpinner.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_DOWN) {
                Intent intent = new Intent(KPIItemExpiryAlertListActivity.this, ItemExpiryAlertCustomerListActivity.class);
                startActivity(intent);
            }
            return true; // return true to consume the touch event and prevent default dropdown
        });



    }

    @Override
    protected void onResume() {
        super.onResume();
        getItemData(days);

    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customerCode")) {
            customerId = getIntent().getStringExtra("customer_id");
            customerCode = getIntent().getStringExtra("customerCode");
            customerName = getIntent().getStringExtra("customerName");

        } else {
            customerId = getIntent().getStringExtra("customer_id");
            customerCode= CustomerTableAdapter.getSingleCustomerCode(customerId);
            customerName= CustomerTableAdapter.getSingleCustomerName(customerId);
        }
    }
    private void getItemData(String days) {
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelectKPIBatchExpiryNotifyPHP)
                    .setTag(SelectKPIBatchExpiryNotifyTag)
                    .setListener(this)
                    .setKeys(SelectKPIBatchExpiryNotifyKeys)
                    .setValues(new String[]{days,LoginSharedPref.getRouteId(), LoginSharedPref.getRotCompanyCode(),customerId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        sectionList = new ArrayList<SpinnerDataModel>();
        sectionSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
        tvCount = findViewById(R.id.tv_customer_count);
        customerSpinner = findViewById(R.id.sp_customer);
       tvCusName = findViewById(R.id.tv_hint);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_collection_home_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);

    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.item_expiry_alert));
        tvCusName.setText(" "+customerCode + " - "+customerName);
    }

    private void setSpinnerSection() {
        String[] sections = {getResources().getString(R.string.today_date),getResources().getString(R.string.Seven_days), getResources().getString(R.string.fifteen_days)};
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            sectionList.add(model);
        }
        spinnerAdapterSection = new SpinnerAdapter(KPIItemExpiryAlertListActivity.this, sectionList);
        sectionSpinner.setAdapter(spinnerAdapterSection);
    }

    private void initCustomerRecyclerView() {
        rvExpiry = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        expiryAlertAdapter = new KPIItemExpiryAlertListAdapter(this, expiryAlertDataModels,days,customerId);
        rvExpiry.setAdapter(expiryAlertAdapter);
    }


    private void setCustomerLayoutManager() {
        rvExpiry.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
            case SelectKPIBatchExpiryNotifyTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    expiryAlertDataModels.clear();
                    tvNodata.setVisibility(View.VISIBLE);
                    expiryAlertAdapter.notifyDataSetChanged();


                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        expiryAlertDataModels.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelectKPIBatchExpiryNotifyJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ExpiryAlertDataModel model = new ExpiryAlertDataModel();
                            model.setBatchCount(res[i][0]);
                            model.setItemCount(res[i][1]);
                            model.setItemUOM(res[i][2]);
                            model.setItemCode(res[i][3]);
                            model.setItemId(res[i][4]);
                            model.setItemName(res[i][5]);
                            expiryAlertDataModels.add(model);
                        }
                        expiryAlertAdapter.notifyDataSetChanged();
                        tvCount.setText(String.valueOf(expiryAlertDataModels.size()));
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(ConstantsNew.SelectKPIBatchExpiryNotifyPHP);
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
        if (tag == SelectKPIBatchExpiryNotifyTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( ConstantsNew.SelectKPIBatchExpiryNotifyPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetSalesBatchExpiryNotifyTag);
        }
    }
}