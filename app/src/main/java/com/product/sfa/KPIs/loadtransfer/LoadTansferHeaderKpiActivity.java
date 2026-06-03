package com.product.sfa.KPIs.loadtransfer;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.LoadTransferBdListKpiTag;
import static com.product.sfa.utils.volley.Constants.LoadTransferGdListKpiTag;

public class LoadTansferHeaderKpiActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<LoadOutHeaderDataModel> customer_list = new ArrayList<>();
    private LoadTransferHeaderKpiAdpter loadTransferHeaderKpiAdpter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    private LogFile logFile;
    String page;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in_home_action_history);
        getIntentValues();
        cast();
        initValuestoviews();
        initItemsRecylerView();
        callLoadTransferData();
        lisners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        page = savedInstanceState.getString("page");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("page", page);
    }

    private void initValuestoviews() {
        if(page.equals("LtGdKpi")) {
            tvActivityTitle.setText(R.string.Load_Transfer_Good_Stock);
        }else if(page.equals("LtBdKpi")){
            tvActivityTitle.setText(R.string.Load_Transfer_bad_Stock);
        }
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
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);


    }
    private void lisners() {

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
                    ivClear.setVisibility(View.VISIBLE);
                    loadTransferHeaderKpiAdpter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    loadTransferHeaderKpiAdpter.updateList(customer_list);
                }
            }

        });
        ivBack.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    public ArrayList<LoadOutHeaderDataModel> filter(String searchKey) {
        ArrayList<LoadOutHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            LoadOutHeaderDataModel model = customer_list.get(i);
            if (model.getHeaderId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void callLoadTransferData() {
        if(page.equals("LtGdKpi")){
            callLoadTransferGdListPhp();
        }else if(page.equals("LtBdKpi")){
            callLoadTransferBdListPhp();
        }
    }

    private void callLoadTransferGdListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadTransferGdListKpiPHP)
                    .setKeys(Constants.LoadTransferGdListKpiRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setTag(Constants.LoadTransferGdListKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void callLoadTransferBdListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.LoadTransferBdListKpiPHP)
                    .setKeys(Constants.LoadTransferBdListKpiRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setTag(LoadTransferBdListKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void initItemsRecylerView() {
        rvCustomer= findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        loadTransferHeaderKpiAdpter= new LoadTransferHeaderKpiAdpter( this, customer_list,page);
        rvCustomer.setAdapter(loadTransferHeaderKpiAdpter);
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
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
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
        if (String.valueOf(tag).equals(LoadTransferGdListKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog(LoadTransferGdListKpiTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferGdListKpiJson,
                        Constants.JSON_ARRAY_RESULT);
                customer_list.clear();
                for (int i = 0; i < res.length; i++) {
                    LoadOutHeaderDataModel model = new LoadOutHeaderDataModel();
                    model.setHeaderId(res[i][0]);
                    model.setDate(res[i][7]);
                    model.setTime(res[i][8]);

                    customer_list.add(model);
                }
                loadTransferHeaderKpiAdpter.notifyDataSetChanged();

            }
        } else if (String.valueOf(tag).equals(LoadTransferBdListKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog(LoadTransferBdListKpiTag);
                    logFile.generateKeyValueLog("Response", response);

                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);

                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadTransferBdListKpiJson,
                        Constants.JSON_ARRAY_RESULT);
                customer_list.clear();
                for (int i = 0; i < res.length; i++) {
                    LoadOutHeaderDataModel model = new LoadOutHeaderDataModel();
                    model.setHeaderId(res[i][0]);
                    model.setDate(res[i][7]);
                    model.setTime(res[i][8]);

                    customer_list.add(model);
                }
                loadTransferHeaderKpiAdpter.notifyDataSetChanged();

            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.LoadTransferGdListKpiTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.LoadTransferGdListKpiPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
        }else if (String.valueOf(tag).equals(Constants.LoadTransferBdListKpiTag)) {
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadTransferBdListKpiPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
                progressBar.dismiss();
            }
    }
}
