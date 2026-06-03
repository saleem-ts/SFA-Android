package com.product.sfa.customer.customeroperation.customerprofile.customerSetting;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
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
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteSettingTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderDetailTag;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerRouteSettingHeaderTag;

public class RouteCustomerDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<RouteCustomerSettingDataModel> customer_list = new ArrayList<>();
    private RouteCustomerDetailAdapter routeCustomerDetailAdapter;
    private RecyclerView rvCustomer;
    String customer_id, code, name;
    ImageView ivBack,ivClear,ivSearch;
    TextView tvActivityTitle, tvNoData,tv_settings_details;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title, rlBack;
    View albView;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CustomerTableAdapter.init(this);
            setContentView(R.layout.activity_route_customer_detail);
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
            code = getIntent().getStringExtra("code");
            name = getIntent().getStringExtra("name");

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
            ivSearch = albView.findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            tvNoData = findViewById(R.id.tv_nodata);
            rl_title = albView.findViewById(R.id.rl_title);
            tv_settings_details = findViewById(R.id.tv_settings_details);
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
            tv_settings_details.setText(String.valueOf(name));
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
            routeCustomerDetailAdapter = new RouteCustomerDetailAdapter(this, customer_list);
            rvCustomer.setAdapter(routeCustomerDetailAdapter);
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
                    .setUrl(URLNEW + GetCustomerRouteSettingHeaderDetailPHP)
                    .setTag(GetCustomerRouteSettingHeaderDetailTag)
                    .setListener(this)
                    .setKeys(GetCustomerRouteSettingHeaderDetailKeys)
                    .setValues(new String[]{customer_id,LoginSharedPref.getRouteId(),LoginSharedPref.getRouteType(),code})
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
        try {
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
                        routeCustomerDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        routeCustomerDetailAdapter.updateList(customer_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public ArrayList<RouteCustomerSettingDataModel> filter(String searchKey) {
        ArrayList<RouteCustomerSettingDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            RouteCustomerSettingDataModel model = customer_list.get(i);
            if (model.getSettingName().toLowerCase().contains(searchKey)) {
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
        try {
            switch (String.valueOf(tag)) {
                case GetCustomerRouteSettingHeaderDetailTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerRouteSettingHeaderDetailJson,
                                    Constants.JSON_ARRAY_RESULT);

                            for (int i = 0; i < res.length; i++) {
                                RouteCustomerSettingDataModel model = new RouteCustomerSettingDataModel();
                                model.setSettingName(res[i][0]);
                                model.setColumnName(res[i][1]);
                                model.setValueText(res[i][2]);
                                String code = CustomerTableAdapter.getSettingValue(model.getColumnName());  // e.g., "Y"
                                String readableValue = mapOfflineValue(code);
                                model.setOfflineValue(readableValue);
                                model.setColumnValue(res[i][3]);
                                model.setType(res[i][4]);
                                model.setGroupCode(res[i][5]);
                                model.setId(customer_id);
                                customer_list.add(model);

                            }
                            routeCustomerDetailAdapter.notifyDataSetChanged();
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(GetCustomerRouteSettingHeaderDetailPHP);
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
        if (tag == GetCustomerRouteSettingHeaderDetailTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(GetCustomerRouteSettingHeaderDetailPHP);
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
    public static String mapOfflineValue(String code) {
        if (code == null) return "";

        switch (code.toUpperCase()) {
            case "O":
                return "Optional";
            case "SL":
                return "salesValue";
            case "HC":
                return "HardCash";
            case "R":
                return "Return";
            case "SF":
                return "SingleFreeGood";
            case "TC":
                return "TemporaryCredit";
            case "CR":
                return "Credit";
            case "M":
                return "Manual";
            case "OBD":
                return "OrderBaseDelivery";
            case "NC":
                return "DirectInvoicing";
            case "CS":
                return "CASH";
            case "NT":
                return "NetValue";
            case "S":
                return "Single";
            case "B":
                return "Barcode";
            case "G":
                return "GeoCode";
            case "MAN":
                return "Mandatory";
            case "Y":
                return "Yes";
            case "N":
                return "No";
            case "W":
                return "Web";
            case "A":
                return "App";
            case "PRT":
                return "Print";
            case "PDF":
                return "PDF";
            default:
                return code;
        }
    }
}