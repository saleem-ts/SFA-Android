package com.product.sfa.customer.customeroperation.KPI.lastvisit.itemwiseOrder;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iwlastthirty.IWDetailAdapter;
import com.product.sfa.customer.customeroperation.KPI.lastthirtydays.iworderlastthirty.OrderIWDetailAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLastVisitOrderHeaderDataKeys;
import static com.product.sfa.utils.volley.Constants.GetLastVisitOrderHeaderDataPHP;
import static com.product.sfa.utils.volley.Constants.GetLastVisitOrderHeaderDataTag;
import static com.product.sfa.utils.volley.Constants.GetLastVisitSalesDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetLastVisitSalesDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetLastVisitSalesDetailTag;
import static com.product.sfa.utils.volley.Constants.GetOrderIWLastVisitDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetOrderIWLastVisitDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetOrderIWLastVisitDetailTag;

public class OrderIWLastVisitDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    private ArrayList<ARCollectionHeaderDataModel> iw_header_list = new ArrayList<>();
    private RecyclerView rvIWList;
    ImageView ivBack,ivClear;
    TextView tvActivityTitle, tvNoData, tvCount, tvDate, tvTime,tvIW,tv_item_qty,tv_item_code,tv_item_name,tv_invoice_count,tv_invoice_amount;
    RelativeLayout rl_title,rlBack;
    CardView cvSearch;
    View albView;
    String customer_id,date,time,spinner,item_id,item_code,item_name,invoice_amount,inv_count,inv_qty,ord_ID,ord_Number;
    private LogFile logFile;
    EditText etSearch;
    ProgressBar progressBar;
    private OrderIWDetailAdapter iwDetailAdapter;
    String page;
    LanguageManager languageManager;
    private Spinner arSpinner;
    SpinnerAdapter arAdapter;
    private ArrayList<SpinnerDataModel> spinnerArList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_order_iwlast_visit_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLastVisitDataupdated();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getLastVisitDataupdated() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetLastVisitOrderHeaderDataPHP)
                    .setListener(this)
                    .setKeys(GetLastVisitOrderHeaderDataKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),customer_id,item_id})
                    .setTag(GetLastVisitOrderHeaderDataTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

        tvDate.setText(date);
        tvTime.setText(time);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            page = getIntent().getStringExtra("page");
            item_id = getIntent().getStringExtra("item_id");
            item_code = getIntent().getStringExtra("item_code");
            item_name = getIntent().getStringExtra("item_name");
            invoice_amount = getIntent().getStringExtra("invoice_amount");
            inv_count = getIntent().getStringExtra("inv_count");
            inv_qty = getIntent().getStringExtra("inv_qty");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        page = savedInstanceState.getString("page");
        item_id = savedInstanceState.getString("item_id");
        item_code = savedInstanceState.getString("item_code");
        item_name = savedInstanceState.getString("item_name");
        invoice_amount = savedInstanceState.getString("invoice_amount");
        inv_count = savedInstanceState.getString("inv_count");
        inv_qty = savedInstanceState.getString("inv_qty");
        ord_ID = savedInstanceState.getString("ord_ID");
        ord_Number = savedInstanceState.getString("ord_Number");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("page", page);
        outState.putString("item_id", item_id);
        outState.putString("item_code", item_code);
        outState.putString("item_name", item_name);
        outState.putString("invoice_amount", invoice_amount);
        outState.putString("inv_count", inv_count);
        outState.putString("inv_qty", inv_qty);
        outState.putString("ord_ID", ord_ID);
        outState.putString("ord_Number", ord_Number);
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void getLastVisitData() {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetOrderIWLastVisitDetailPHP)
                    .setListener(this)
                    .setKeys(GetOrderIWLastVisitDetailKeys)
                    .setValues(new String[]{ord_ID,item_id,customer_id})
                    .setTag(GetOrderIWLastVisitDetailTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .setExcludePrinting("arp_Image1")
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

        tvDate.setText(date);
        tvTime.setText(time);

    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_iw_last_visit);
            rvIWList = findViewById(R.id.rv_iw_last_visit);
            tvDate = findViewById(R.id.tv_date_iw_last_visit);
            tvTime = findViewById(R.id.tv_time_iw_last_visit);
            tvCount = findViewById(R.id.tv_count_iw_last_visit);
            tvIW = findViewById(R.id.tv_iw_last_visit);
            tv_item_code = findViewById(R.id.tv_item_code);
            tv_item_name = findViewById(R.id.tv_item_name);
            tv_invoice_count = findViewById(R.id.tv_invoice_count);
            tv_invoice_amount = findViewById(R.id.tv_invoice_amount);
            tv_item_qty = findViewById(R.id.tv_item_qty);
            etSearch = findViewById(R.id.et_search);
            ivClear = findViewById(R.id.iv_clear);
            cvSearch = findViewById(R.id.cv_search);
            arSpinner = findViewById(R.id.sp_categories_ar_collection_home_history);
            spinnerArList = new ArrayList<>();

            progressBar = new ProgressBar(this);
            new DismissKeyboard(this, findViewById(R.id.rl_ar_last_visit));
            languageManager = new LanguageManager(this);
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
            tvActivityTitle.setText(getText(R.string.Last_Visit));
            tv_invoice_amount.setText(invoice_amount + " AED");
            tv_invoice_count.setText(inv_count + " Orders");
            tv_item_qty.setText(inv_qty + " Pcs");
            tv_item_code.setText(item_code);
            tv_item_name.setText(item_name);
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
            rvIWList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            iwDetailAdapter = new OrderIWDetailAdapter(this, iw_header_list, page);
            rvIWList.setAdapter(iwDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void clearData() {
        iw_header_list.clear();
        iwDetailAdapter.notifyDataSetChanged();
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
                    iwDetailAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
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
    public ArrayList<ARCollectionHeaderDataModel> filter(String searchKey) {
        ArrayList<ARCollectionHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < iw_header_list.size(); i++) {
            ARCollectionHeaderDataModel model = iw_header_list.get(i);
            if (model.getOrderNo().toLowerCase().contains(searchKey) || model.getCustomerCode().toLowerCase().contains(searchKey)|| model.getCustomerName().toLowerCase().contains(searchKey) ) {
                list.add(model);
            }
        }
        tvCount.setText(String.valueOf(list.size()));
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
            if (String.valueOf(tag).equals(GetLastVisitOrderHeaderDataTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetOrderIWLastVisitDetailPHP);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetLastVisitOrderHeaderDataJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        tvNoData.setVisibility(View.GONE);
                        clearData();
                        for (int i = 0; i < res.length; i++) {
                            ARCollectionHeaderDataModel model = new ARCollectionHeaderDataModel();
                            model.setOrderId(res[i][0]);
                            model.setOrderNo(res[i][1]);
                            model.setCustomerCode(res[i][2]);
                            if (languageManager.getLang().equals("en")) {
                                model.setCustomerName(res[i][3]);
                            } else {
                                model.setCustomerName(res[i][12]);
                            }
                            model.setGrandTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(res[i][4]))));
                            model.setTotalQty(res[i][5]);
                            model.setCreatedDate(res[i][6]);
                            model.setTime(res[i][7]);
                            model.setHUOM(res[i][8]);
                            model.setHqty(res[i][9]);
                            model.setLUOM(res[i][10]);
                            model.setLqty(res[i][11]);
                            iw_header_list.add(model);
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvCount.setText(String.valueOf(iw_header_list.size()));
                        iwDetailAdapter.notifyDataSetChanged();
                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetOrderIWLastVisitDetailPHP);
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
        if (String.valueOf(tag).equals(GetOrderIWLastVisitDetailTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetOrderIWLastVisitDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}