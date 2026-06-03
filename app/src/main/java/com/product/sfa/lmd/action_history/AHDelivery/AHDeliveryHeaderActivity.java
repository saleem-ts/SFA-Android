package com.product.sfa.lmd.action_history.AHDelivery;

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

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelAHDeliveryHeaderTag;

public class AHDeliveryHeaderActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private RecyclerView rvCustomer;

    ArrayList<DeliveryHeaderDataModel> deliveryHeaderArrayList = new ArrayList<>();
    private AHDeliveryHeaderAdapter delivery_adapter;

    ImageView ivBack, ivSearch, ivClear,ivMenu;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title;
    View albView;
    String CustomerID="";
    int voidPosition;
    String VoidID="";
    ProgressBar progressBar;
    String cus_id,transaction_id, fromPage;
    LanguageManager languageManager;
    int indexValue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahdelivery_header);
        intentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    @Override
    protected void onResume() {
        super.onResume();

        if(fromPage.equals("ahHome")) {
            deliveryHeaderListPhp();
        }else {
            deliveryHeaderCusListPhp();
        }
    }
    private void deliveryHeaderListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelAHDeliveryHeaderPHP)
                    .setTag(SelAHDeliveryHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.SelAHDeliveryHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),"0"})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "","");
        }

    }

    private void deliveryHeaderCusListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelAHDeliveryHeaderPHP)
                    .setTag(SelAHDeliveryHeaderTag)
                    .setListener(this)
                    .setKeys(Constants.SelAHDeliveryHeaderRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),cus_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        delivery_adapter = new AHDeliveryHeaderAdapter(this, deliveryHeaderArrayList,fromPage);
        rvCustomer.setAdapter(delivery_adapter);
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
    public void onBackPressed() {
        finish();
    }
    private void intentValues() {
        if (getIntent().hasExtra("fromPage")) {
            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        ivSearch = albView.findViewById(R.id.iv_search_loadin_home_history);
        etSearch = findViewById(R.id.tv_search_loadin_home_history);
        ivClear = findViewById(R.id.iv_clear_loadin_home_history);
        tvNoData = findViewById(R.id.tv_nodata_load_in_home_history);
        rl_title = albView.findViewById(R.id.rl_back);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager= new LanguageManager(this);
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_Delivery));
        ivMenu.setVisibility(View.INVISIBLE);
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
                    ivClear.setVisibility(View.VISIBLE);
                    delivery_adapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    delivery_adapter.updateList(deliveryHeaderArrayList);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }
    public ArrayList<DeliveryHeaderDataModel> filter(String searchKey) {
        ArrayList<DeliveryHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < deliveryHeaderArrayList.size(); i++) {
            DeliveryHeaderDataModel model = deliveryHeaderArrayList.get(i);
            if (model.getCus_name().toLowerCase().contains(searchKey) || model.getCus_code().toLowerCase().contains(searchKey) || model.getOrder_id().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelAHDeliveryHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    try {
                        tvNoData.setVisibility(View.GONE);

                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelAHDeliveryHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        deliveryHeaderArrayList.clear();
                        for (int i = 0; i < res.length; i++) {
                            DeliveryHeaderDataModel model = new DeliveryHeaderDataModel();
                            model.setOrder_id(res[i][0]);
                            model.setRot_ID(res[i][1]);
                            model.setRot_Code(res[i][2]);
                            model.setRot_Name(res[i][3]);
                            model.setCus_id(res[i][4]);
                            model.setCus_code(res[i][5]);
                            if(languageManager.getLang().equals("en"))
                                 model.setCus_name(res[i][6]);
                            else
                                model.setCus_name(res[i][12]);

                            model.setDispatchID(res[i][7]);
                            model.setDispatchNo(res[i][8]);
                            model.setDate(res[i][9]);
                            model.setDeliveryStatus(res[i][10]);
                            model.setModifiedDate(res[i][11]);
                            model.setTime(res[i][13]);
                            model.setType(res[i][14]);
                            model.setPaymentType(res[i][15]);
                            model.setDsp_ord_id(res[i][16]);
                            model.setDelNoteInvoiceType(res[i][17]);

                            deliveryHeaderArrayList.add(model);
                        }
                        delivery_adapter.notifyDataSetChanged();
                    }catch (Exception e){
                        showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");

                    }

                }
            }

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelAHDeliveryHeaderTag: {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                showAlertDialog(getResources().getString(R.string.Alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
}