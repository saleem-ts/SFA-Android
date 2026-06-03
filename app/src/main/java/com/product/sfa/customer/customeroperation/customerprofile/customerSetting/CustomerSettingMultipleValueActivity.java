package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.routesetting.RouteSettingListDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderTag;

public class CustomerSettingMultipleValueActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    private ArrayList<RouteCustomerSettingDataModel> customer_list = new ArrayList<>();
    private CustomerSettingMultipleValueAdapter customerSettingMultipleValueAdapter;
    private RecyclerView rvCustomer;
    String customer_id, name,setting_values,setting_valuesOnline,setting_valuesOffline;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData,tvSettingName;
    public ProgressBar progressBar;
    RelativeLayout rl_title, rlBack;
    View albView;
    private LogFile logFile;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_customer_setting_multiple_value);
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
            name = getIntent().getStringExtra("name");
            setting_values = getIntent().getStringExtra("setting_values");
            setting_valuesOnline = getIntent().getStringExtra("setting_valuesOnline");
            setting_valuesOffline = getIntent().getStringExtra("setting_valuesOffline");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_new_service);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

            tvNoData = findViewById(R.id.tv_nodata);
            tvSettingName = findViewById(R.id.tv_settings_name);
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
        try {
            tvActivityTitle.setText(getResources().getString(R.string.settings_details));
            tvSettingName.setText(getResources().getString(R.string.functionality_name) + " : " + name);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCustomerRecyclerView() {
        try {
            rvCustomer = findViewById(R.id.rv_customer_settings);
            setCustomerLayoutManager();
            customerSettingMultipleValueAdapter = new CustomerSettingMultipleValueAdapter(this, customer_list);
            rvCustomer.setAdapter(customerSettingMultipleValueAdapter);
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
        try {
            customer_list.clear();

            List<String> onlineCodes = Arrays.asList(setting_valuesOnline.split("-"));
            List<String> offlineCodes = Arrays.asList(setting_valuesOffline.split(",|-"));

            Set<String> allCodes = new HashSet<>();
            allCodes.addAll(onlineCodes);
            allCodes.addAll(offlineCodes);

            for (String code : allCodes) {
                if (code == null || code.trim().isEmpty()) continue;

                String functionName = getNameForCode(code);

                RouteCustomerSettingDataModel model = new RouteCustomerSettingDataModel();
                model.setSettingName(functionName);

                boolean isOnline = onlineCodes.contains(code);
                boolean isOffline = offlineCodes.contains(code);

                model.setValueText(isOnline ? "Yes" : "No");
                model.setOfflineValue(isOffline ? "Yes" : "No");

                customer_list.add(model);
            }

            customerSettingMultipleValueAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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
    private String getNameForCode(String code) {
        for (Map.Entry<String, String> entry : nameToCodeMap.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(code.trim())) {
                return entry.getKey();
            }
        }
        return code;
    }


    private static final Map<String, String> nameToCodeMap = new HashMap<>();
    static {
        nameToCodeMap.put("Cash", "CS");
        nameToCodeMap.put("Credit", "CR");
        nameToCodeMap.put("Temporary Credit", "TC");
        nameToCodeMap.put("Open", "OP");
        nameToCodeMap.put("Restricted", "RE");
        nameToCodeMap.put("Scheduled", "SC");
        nameToCodeMap.put("Hard Cash", "HC");
        nameToCodeMap.put("OP", "OP");
        nameToCodeMap.put("POS", "POS");
        nameToCodeMap.put("Delivery Check", "DEC");
        nameToCodeMap.put("Out Of Stock", "OOS");
        nameToCodeMap.put("Customer Inventory", "CUI");
        nameToCodeMap.put("Item Availability", "ITA");
        nameToCodeMap.put("Item Pricing", "ITP");
        nameToCodeMap.put("Asset Tracking", "AT");
        nameToCodeMap.put("Service Request", "SR");
        nameToCodeMap.put("Service Job", "SJ");
        nameToCodeMap.put("Competitor Activities", "COA");
        nameToCodeMap.put("Customer Complaints", "CUC");
        nameToCodeMap.put("Survey", "SUY");
        nameToCodeMap.put("Display Agreements", "DIA");
        nameToCodeMap.put("Task", "TAS");
        nameToCodeMap.put("Image Capture", "IMC");
        nameToCodeMap.put("Customer Activity", "CUA");
        nameToCodeMap.put("Customer Request", "CUR");
        nameToCodeMap.put("Scheduled Return Request", "SRR");
        nameToCodeMap.put("Dispute Note Request", "DIS");
        nameToCodeMap.put("Credit Note request", "CNR");
        nameToCodeMap.put("Planogram", "PLG");
        nameToCodeMap.put("Customer Feedback", "CFB");
        nameToCodeMap.put("Expiry Alert", "EXA");
        nameToCodeMap.put("Customer FOC", "CFOC");
        nameToCodeMap.put("Special Pricing", "SPR");
        nameToCodeMap.put("Promotions", "PRM");
        nameToCodeMap.put("Outstanding", "OSB");
        nameToCodeMap.put("Customer Documents", "CDS");
        nameToCodeMap.put("Customer Itemlist", "CIM");
        nameToCodeMap.put("GeoCode", "GCD");
        nameToCodeMap.put("PaymentTerms", "PTH");
        nameToCodeMap.put("Payterms Details", "PTD");
        nameToCodeMap.put("Asset Delivery", "AD");
        nameToCodeMap.put("Customer Visit", "CUV");
        nameToCodeMap.put("Asset Return", "AR");
        nameToCodeMap.put("Sales Summary", "SAS");
        nameToCodeMap.put("Order Requests", "ORS");
        nameToCodeMap.put("Item Wise", "IW");
        nameToCodeMap.put("Item Wise Order", "IWO");
        nameToCodeMap.put("Account Recievable", "AR");
        nameToCodeMap.put("Advance Payment", "AP");
        nameToCodeMap.put("Order", "OR");
        nameToCodeMap.put("Sales", "SL");



    }

    @TargetApi(Build.VERSION_CODES.N)
    private String getCodeForName(String name) {
        if (name == null) return "";
        return nameToCodeMap.getOrDefault(name.trim(), "");
    }
}