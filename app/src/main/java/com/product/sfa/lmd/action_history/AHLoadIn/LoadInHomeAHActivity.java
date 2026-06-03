package com.product.sfa.lmd.action_history.AHLoadIn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;

import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.LoadInHomeArrayList;

import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelLoadInHeaderAHTag;

public class LoadInHomeAHActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private RecyclerView rvCustomer;
    ProgressBar progressBar;
    private LogFile logFile;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    RelativeLayout rl_title;
    View albView;
    LanguageManager languageManager;

    private LoadInHomeAHAdapter load_in_adapter;
    private ArrayList<LoadInHomeArrayList> itemList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_in_home_ahactivity);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        getItemData();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelLoadInHeaderAHPHP)
                    .setTag(SelLoadInHeaderAHTag)
                    .setKeys(Constants.SelLoadInHeaderAHRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"0"})
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("")
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }

    }

    private void listeners() {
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
                    load_in_adapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    load_in_adapter.updateList(itemList);
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_loadin_home_history);
        etSearch = findViewById(R.id.tv_search_loadin_home_history);
        ivClear = findViewById(R.id.iv_clear_loadin_home_history);
        tvNoData = findViewById(R.id.tv_nodata_load_in_home_history);
        rl_title = albView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
        if (logFile == null)
        logFile = new LogFile(this);
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_Load_In));

    }
    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        load_in_adapter = new LoadInHomeAHAdapter(this, itemList);
        rvCustomer.setAdapter(load_in_adapter);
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
    public ArrayList<LoadInHomeArrayList> filter(String searchKey) {
        ArrayList<LoadInHomeArrayList> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            LoadInHomeArrayList model = itemList.get(i);
            if (model.getCusCode().toLowerCase().contains(searchKey) || model.getOrdId().toLowerCase().contains(searchKey) || model.getCusName().toLowerCase().contains(searchKey)) {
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
        switch (String.valueOf(tag)) {
            case SelLoadInHeaderAHTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                }
                else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelLoadInHeaderAHJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {

                                for (int i = 0; i < res.length; i++) {
                                    LoadInHomeArrayList model = new LoadInHomeArrayList();
                                    model.setOrdId(res[i][0]);
                                    model.setRot_ID(res[i][1]);
                                    model.setRot_Code(res[0][2]);
                                    model.setRot_Name(res[i][3]);
                                    model.setCusId(res[i][4]);
                                    model.setCusCode(res[i][5]);
                                    model.setDispatchID(res[i][7]);
                                    model.setDispatchNo(res[i][8]);
                                    model.setDate(res[i][9]);
                                    model.setStatus(res[i][10]);
                                    model.setModifiedDate(res[i][11]);
                                    model.setTime(res[i][13]);
                                    model.setType(res[i][14]);
                                    model.setPaymentType(res[i][15]);
                                    model.setDsp_ord_id(res[i][16]);
                                    if(languageManager.getLang().equals("en"))
                                        model.setCusName(res[i][6]);
                                    else
                                        model.setCusNameAr(res[i][12]);

                                    itemList.add(model);
                                }
                                load_in_adapter.notifyDataSetChanged();
                            }
                            else {
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.SelLoadInHeaderAHTag);
                                    logFile.generateKeyValueLog("Response", response);

                                }
                            }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.SelLoadInHeaderAHPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.SelLoadInHeaderAHTag:
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadInPostDeliveryInvoiceListTag);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelLoadInHeaderAHTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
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
}