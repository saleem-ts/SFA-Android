package com.product.sfa.customer.customeroperation.KPI.lastvisit.orderheaderlv.orderrequestlvdetails;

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
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailOrderPHP;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailOrderRequestKeys;
import static com.product.sfa.utils.volley.Constants.lastVisitDetailOrderTag;

public class OrderRequestLVDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack, ivSearch, ivClear, ivDot, ivFilter;
    RelativeLayout rl_title,rlBack;
    EditText etSearch;
    TextView tvSubTotal, tvVat, tvTotalPrice;
    TextView tvActivityTitle, tvNoData;
    View albView;
    public ProgressBar progressBar;
    private OrderRequestLVDetailAdapter orderRequestLVDetailAdapter;
    String orderId,isPage,inv_id,time,date;
    private LogFile logFile;
    LanguageManager languageManager;
    TextView tvinvoicenumber,tvtime,tvdate;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_order_request_l_v_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLastVisitDetailData();
            listener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("orderId")) {
            orderId = getIntent().getStringExtra("orderId");
            isPage = getIntent().getStringExtra("isPage");
            inv_id = getIntent().getStringExtra("invoicenumber");
            time = getIntent().getStringExtra("time");
            date = getIntent().getStringExtra("date");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        orderId = savedInstanceState.getString("orderId");
        isPage = savedInstanceState.getString("isPage");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("orderId", orderId);
        outState.putString("isPage", isPage);
    }

    private void getLastVisitDetailData() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + lastVisitDetailOrderPHP)
                    .setListener(this)
                    .setKeys(lastVisitDetailOrderRequestKeys)
                    .setValues(new String[]{orderId,getString(R.string.datakey)})
                    .setTag(lastVisitDetailOrderTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"","",null);
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_order_request_lv_details);
            etSearch = findViewById(R.id.et_search_order_request_lv_details);
            ivClear = findViewById(R.id.iv_clear_order_request_lv_details);
            ivDot = findViewById(R.id.iv_greendot_order_request_lv_details);
            ivFilter = findViewById(R.id.iv_filter_order_request_lv_details);
            tvTotalPrice = findViewById(R.id.tv_total_val_order_request_lv_details);
            tvSubTotal = findViewById(R.id.tv_sub_total_val_order_request_lv_details);
            tvVat = findViewById(R.id.tv_vat_val_order_request_lv_details);
            tvNoData = findViewById(R.id.tv_nodata_order_request_lv_details);
            rl_title = albView.findViewById(R.id.rl_title);
            tvinvoicenumber = findViewById(R.id.tv_invoice_number_invoice_list_adapter);
            tvtime = findViewById(R.id.tv_time_invoice_list_adapter);
            tvdate = findViewById(R.id.tv_date_invoice_list_adapter);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            new DismissKeyboard(this, findViewById(R.id.rl_order_request_lv_details));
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
            if (isPage.equals("orderLastVisit")) {
                tvActivityTitle.setText(getText(R.string.Last_Visit));
            } else if (isPage.equals("orderLastThirty")) {
                tvActivityTitle.setText(getText(R.string.Last_Thirty));
            } else if (isPage.equals("orderMonthTillDate")) {
                tvActivityTitle.setText(getText(R.string.Month_Till_Date));
            }
            tvinvoicenumber.setText(inv_id);
            tvtime.setText(time);
            tvdate.setText(date);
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
            rvItems = findViewById(R.id.rv_items_order_request_lv_details);
            setCustomerLayoutManager();
            orderRequestLVDetailAdapter = new OrderRequestLVDetailAdapter(this, collection_details);
            rvItems.setAdapter(orderRequestLVDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        collection_details.clear();
        orderRequestLVDetailAdapter.notifyDataSetChanged();
    }

    private void listener() {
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
                        orderRequestLVDetailAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        orderRequestLVDetailAdapter.updateList(collection_details);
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
    public ArrayList<CollectionReqDetailsDataModel> filter(String searchKey) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues){

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
        try {
            if (String.valueOf(tag).equals(Constants.lastVisitDetailOrderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.lastVisitDetailOrderPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.lastVisitDetailOrderJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        double subTotal = 0.00;
                        double vatPercent = 0.00;
                        for (int i = 0; i < res.length; i++) {
                            CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                            if (languageManager.getLang().equals("en")) {
                                model.setItm_name(res[i][0]);
                            } else {
                                model.setItm_name(res[i][12]);
                            }
                            model.setUpc(res[i][2]);
                            if (res[i][3].equals("")) {
                                model.setLineTotal(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setLineTotal(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][3]))));
                            }
                            if (res[i][4].equals("")) {
                                model.setVatPercent(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", 0.00));
                            } else {
                                model.setVatPercent(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            }
                            model.setCasePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][5]))));
                            model.setCaseQty(res[i][6]);
                            model.setSelectedHigherUom(res[i][7]);
                            model.setPiecePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][8]))));
                            model.setPieceQty((res[i][9]));
                            model.setSelectedLowerUom((res[i][10]));
                            collection_details.add(model);
                            if (res[i][3].equals("") && res[i][4].equals("")) {
                                subTotal = subTotal;
                                double vat = 0;
                                vatPercent = vatPercent + vat;
                            } else {
                                subTotal = subTotal + Double.valueOf(res[i][3]);
                                double vat = (Double.parseDouble(res[i][4]));
                                vatPercent = vatPercent + vat;
                            }

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvSubTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
                        tvVat.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                        tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
                        orderRequestLVDetailAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.lastVisitDetailOrderPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }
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
        if (String.valueOf(tag).equals(lastVisitDetailOrderTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.lastVisitDetailOrderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}