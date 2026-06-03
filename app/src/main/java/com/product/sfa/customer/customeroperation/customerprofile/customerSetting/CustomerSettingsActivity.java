package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderTag;


public class CustomerSettingsActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private ArrayList<RouteCustomerSettingDataModel> customer_list = new ArrayList<>();
    private CustomerSettingsAdapter customerSettingsAdapter;
    private RecyclerView rvCustomer;
    String customer_id, transaction_id;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData;
    public ProgressBar progressBar;
    RelativeLayout rl_title, rlBack;
    View albView;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_customer_settings);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getCustomerData();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

            tvNoData = findViewById(R.id.tv_nodata);
            rl_title = albView.findViewById(R.id.rl_title);
            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.rl_route_customer_settings));
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.customer_route_settings));
    }

    private void initCustomerRecyclerView() {
        try {
            rvCustomer = findViewById(R.id.rv_customers);
            setCustomerLayoutManager();
            customerSettingsAdapter = new CustomerSettingsAdapter(this, customer_list);
            rvCustomer.setAdapter(customerSettingsAdapter);
        }
        catch (Exception ex) {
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

    private void getCustomerData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCustomerRouteSettingHeaderPHP)
                    .setTag(GetCustomerRouteSettingHeaderTag)
                    .setListener(this)
                    .setKeys(GetCustomerRouteSettingHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getRouteType()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }

    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetCustomerRouteSettingHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerRouteSettingHeaderJson,
                                    Constants.JSON_ARRAY_RESULT);

                            for (int i = 0; i < res.length; i++) {
                                RouteCustomerSettingDataModel model = new RouteCustomerSettingDataModel();
                                model.setHeaderCode(res[i][0]);
                                model.setHeaderName(res[i][1]);
                                model.setId(customer_id);
                                customer_list.add(model);

                            }

                            customerSettingsAdapter.notifyDataSetChanged();
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetCustomerRouteSettingHeaderPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetCustomerRouteSettingHeaderTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetCustomerRouteSettingHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "","");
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
}
