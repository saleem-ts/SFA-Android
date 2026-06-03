package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting;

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

import com.product.sfa.KPIs.loadtransfer.LoadTransferHeaderKpiAdpter;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetRestrictedReturnInvoiceHeaderTag;
import static com.product.sfa.utils.volley.Constants.LoadTransferGdListKpiTag;
import static com.product.sfa.utils.volley.Constants.returnItemsPHP;
import static com.product.sfa.utils.volley.Constants.returnItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.returnItemsTag;

public class RestrictedReturnInvoiceListingActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialogOld.OnAlertButtonClickListeners{
    private ArrayList<InvoiceListingDataModel> inv_list = new ArrayList<>();
    private RestrictedReturnInvoiceListingAdapter invoiceListingAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    private LogFile logFile;
    String page,customer_id,pagename,Returntype;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restricted_return_invoice_listing_new);
        ReturnItemsTableAdapter.init(this);

        try {
            getIntentValues();
            cast();
            initValuestoviews();
            initItemsRecylerView();
            InvoicelistData();
            lisners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cust_id")) {
            customer_id = getIntent().getStringExtra("cust_id");
            pagename = getIntent().getStringExtra("PageName");
            Returntype = getIntent().getStringExtra("retType");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + returnItemsPHP)
                    .setTag(returnItemsTag)
                    .setListener(this)
                    .setKeys(returnItemsRequestKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(), customer_id,getString(R.string.datakey)
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }

    private void lisners() {
        try {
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
                        invoiceListingAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        invoiceListingAdapter.updateList(inv_list);
                    }
                }

            });
            ivBack.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<InvoiceListingDataModel> filter(String searchKey) {
        ArrayList<InvoiceListingDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < inv_list.size(); i++) {
                InvoiceListingDataModel model = inv_list.get(i);
                if (model.getInv_ID().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        return list;
    }


    private void InvoicelistData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetRestrictedReturnInvoiceHeaderPhp)
                    .setKeys(Constants.GetRestrictedReturnInvoiceHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),"",customer_id,LoginSharedPref.getRotCompanyCode()})
                    .setTag(GetRestrictedReturnInvoiceHeaderTag)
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
        try {
            rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
            setCustomerLayoutManager();
            invoiceListingAdapter = new RestrictedReturnInvoiceListingAdapter(this, inv_list, pagename, customer_id, Returntype);
            rvCustomer.setAdapter(invoiceListingAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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

    private void initValuestoviews() {
        tvActivityTitle.setText(R.string.select_invoice);

    }

    private void cast() {
        try {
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
            if (String.valueOf(tag).equals(GetRestrictedReturnInvoiceHeaderTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(LoadTransferGdListKpiTag);
                        logFile.generateKeyValueLog("Response", response);

                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetRestrictedReturnInvoiceHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    inv_list.clear();
                    for (int i = 0; i < res.length; i++) {
                        InvoiceListingDataModel model = new InvoiceListingDataModel();
                        model.setInvoiceNumber(res[i][0]);
                        model.setDate(res[i][1]);
                        model.setInv_ID(res[i][2]);
//                    model.setSpa_prm_ID(res[i][3]);
//                    model.setPrm_Number(res[i][4]);

                        inv_list.add(model);
                    }
                    invoiceListingAdapter.notifyDataSetChanged();

                }
            } else if (String.valueOf(tag).equals(returnItemsTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }


                } else {
                    try {
                        //summaryList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.returnItemsJson,
                                Constants.JSON_ARRAY_RESULT);


                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            ReturnItemsTableAdapter.insertData(String.valueOf(resultArray));

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        //                   returnItemFilterAdapter.notifyDataSetChanged();
//                    tvServicejobCount.setText(String.valueOf(summaryList.size()));
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.returnItemsPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}