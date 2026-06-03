package com.product.sfa.routesetting;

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
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.CustomerSettingMultipleValueAdapter;
import com.product.sfa.customer.customeroperation.customerprofile.customerSetting.RouteCustomerSettingDataModel;
import com.product.sfa.login.LoginSharedPref;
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
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderTag;

public class MultipleRouteSettingListActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {

    private ArrayList<RouteSettingListDataModel> route_list = new ArrayList<>();
    private MultipleRouteSettingListAdapter routeSettingMultipleValueAdapter;
    private RecyclerView rvRoutesetting;
    String  name,setting_values,settingId,setting_valuesOnline,setting_valuesOffline;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData,tvSettingName;
    public ProgressBar progressBar;
    RelativeLayout rl_title, rlBack;
    View albView;
    private LogFile logFile;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_multile_route_setting_list);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        populateRouteList();
        listeners();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("settingId")) {

            settingId = getIntent().getStringExtra("settingId");
            name = getIntent().getStringExtra("name");
            setting_values = getIntent().getStringExtra("setting_values");
            setting_valuesOnline = getIntent().getStringExtra("setting_valuesOnline");
            setting_valuesOffline = getIntent().getStringExtra("setting_valuesOffline");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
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


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.routesettings_details));
        tvSettingName.setText(getResources().getString(R.string.functionality_name) + " : "+name);

    }

    private void initCustomerRecyclerView() {
        rvRoutesetting = findViewById(R.id.rv_route_settings);
        setCustomerLayoutManager();
        routeSettingMultipleValueAdapter = new MultipleRouteSettingListAdapter(this, route_list);
        rvRoutesetting.setAdapter(routeSettingMultipleValueAdapter);
    }


    private void setCustomerLayoutManager() {
        rvRoutesetting.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
    private void populateRouteList() {
        route_list.clear();

        // Split online/offline codes
        List<String> onlineCodes = Arrays.asList(setting_valuesOnline.split("-"));
        List<String> offlineCodes = Arrays.asList(setting_valuesOffline.split(",|-")); // supports both , and -

        // ✅ Combine both lists so we don’t miss any
        Set<String> allCodes = new HashSet<>();
        allCodes.addAll(onlineCodes);
        allCodes.addAll(offlineCodes);

        for (String code : allCodes) {
            if (code == null || code.trim().isEmpty()) continue;

            String functionName = getNameForCode(code);

            RouteSettingListDataModel model = new RouteSettingListDataModel();
            model.setSettingName(functionName);

            boolean isOnline = onlineCodes.contains(code);
            boolean isOffline = offlineCodes.contains(code);

            model.setValueText(isOnline ? "Yes" : "No");
            model.setOfflineValue(isOffline ? "Yes" : "No");

            route_list.add(model);
        }

        routeSettingMultipleValueAdapter.notifyDataSetChanged();
    }

    // 🔄 reverse lookup: code -> name
    private String getNameForCode(String code) {
        for (Map.Entry<String, String> entry : nameToCodeMap.entrySet()) {
            if (entry.getValue().equalsIgnoreCase(code.trim())) {
                return entry.getKey();
            }
        }
        return code; // fallback if name not found
    }


    private static final Map<String, String> nameToCodeMap = new HashMap<>();
    static {
        nameToCodeMap.put("Sales Job", "SJ");
        nameToCodeMap.put("Order Request", "OR");
        nameToCodeMap.put("Account Receivable", "AR");
        nameToCodeMap.put("Advance Payment", "AD");
        nameToCodeMap.put("Field Service", "FS");
        nameToCodeMap.put("Return Empty Bottle", "REB");
        nameToCodeMap.put("Load In", "LI");
        nameToCodeMap.put("Load Out", "LO");
        nameToCodeMap.put("Load Transfer", "LT");
        nameToCodeMap.put("Load Request", "LR");
        nameToCodeMap.put("Van Transfer", "VT");
        nameToCodeMap.put("Inventory Verification", "IV");
        nameToCodeMap.put("Coupon Collection", "CC");
        nameToCodeMap.put("Coupon Return", "CR");
        nameToCodeMap.put("Asset", "AST");
        nameToCodeMap.put("Deliver Check", "DEC");
        nameToCodeMap.put("Out Of Stock", "OOS");
        nameToCodeMap.put("Competitor Activities", "COA");
        nameToCodeMap.put("Customer Complaints", "CUC");
        nameToCodeMap.put("Item Availability", "ITA");
        nameToCodeMap.put("Item Pricing", "ITP");
        nameToCodeMap.put("Customer Inventory", "CUI");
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
        nameToCodeMap.put("Special Price Request", "SPR");
        nameToCodeMap.put("Instore Inventory", "ISI");
        nameToCodeMap.put("Journey Plan", "JPB");
        nameToCodeMap.put("Special Pricing", "SPB");
        nameToCodeMap.put("Promotions", "PRB");
        nameToCodeMap.put("Outstanding", "OSB");
        nameToCodeMap.put("Target and Goals", "TGB");
        nameToCodeMap.put("Attach Sign Copy", "ASB");
        nameToCodeMap.put("Order Status", "ODB");
        nameToCodeMap.put("Route delivery", "RDB");
        nameToCodeMap.put("Merchandising", "MRB");
        nameToCodeMap.put("Customer Visit", "CUV");
        nameToCodeMap.put("Target and Goals Chart", "TAG");
        nameToCodeMap.put("Outstanding Chart", "OTS");
        nameToCodeMap.put("Deliveries", "DEL");
        nameToCodeMap.put("Sales Summary", "SAS");
        nameToCodeMap.put("Order Requests", "ORS");
        nameToCodeMap.put("Accounts Receivable", "ACR");
        nameToCodeMap.put("Advance Collection", "ADC");
        nameToCodeMap.put("Van to Van Transfer", "VTV");
        nameToCodeMap.put("Time Duration", "TMD");
        nameToCodeMap.put("Settlement Details", "STD");
        nameToCodeMap.put("Item Wise", "IW");
        nameToCodeMap.put("Todays Service Job", "TSJ");
        nameToCodeMap.put("Open", "OP");
        nameToCodeMap.put("Restricted", "RE");
        nameToCodeMap.put("Scheduled", "SC");
        nameToCodeMap.put("Load In Descrepancy", "LID");
        nameToCodeMap.put("Load Out Descrepancy", "LOD");
        nameToCodeMap.put("Settlement", "LOS");
        nameToCodeMap.put("Inventory Reconfirmation", "IVR");




    }

    @TargetApi(Build.VERSION_CODES.N)
    private String getCodeForName(String name) {
        if (name == null) return "";
        return nameToCodeMap.getOrDefault(name.trim(), "");
    }



}