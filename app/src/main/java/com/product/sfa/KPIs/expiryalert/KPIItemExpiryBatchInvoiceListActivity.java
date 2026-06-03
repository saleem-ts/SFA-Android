package com.product.sfa.KPIs.expiryalert;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetInvoiceDetailsExpiryTag;
import static com.product.sfa.utils.volley.Constants.InsActualQtyExpiryAlertTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchDetInvoicesTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelectKPIBatchDetInvoicesTag;

public class KPIItemExpiryBatchInvoiceListActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ArrayList<ExpiryAlertDataModel> expiryAlertDataModels = new ArrayList<>();
    private RecyclerView rvExpiry;
    TextView tvActivityTitle, tvNodata,tvCount,tvItemCode,tvItemName,tvExpiryCount,tvBatchCount,tvBatchNumber,tvExpDate,tvInvoiceCount,tvExpDays,tv_out_of_stock;
    RelativeLayout rlBack,rlMinus,rlPlus;
    LinearLayout llActualQty;
    ImageView ivBack,ivCheck;
    EditText etActualQty;
    View albView;
    ProgressBar progressBar;
    private KPIItemExpiryBatchInvoiceListAdapter expiryAlertAdapter;
    private LogFile logFile;
    Animation fadeInAnimation;
    String expDate,expDays,batchNumber,invoiceCount,itemCode,itemName,itemId,batchCount,itemTotExpiryCount,days,customerId,NoOfBatches,batchUom;
    private boolean isChecked = false; // toggle state
    Button btSubmit;
    String ActQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpiitem_expiry_batch_detail);
        getIntentValues();
        cast();
        listener();
        initValuesToViews();
        initCustomerRecyclerView();
    }
    @Override
    protected void onResume() {
        super.onResume();
        getInvoiceData();
    }
    private void getInvoiceData() {
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + ConstantsNew.SelectKPIBatchDetInvoicesPHP)
                    .setTag(SelectKPIBatchDetInvoicesTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.SelectKPIBatchDetInvoicesKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),days,customerId,itemId,batchNumber})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void cast() {
        albView = findViewById(R.id.abl_prd_spec_comp);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        tvItemCode = findViewById(R.id.tv_item_code_good_stock_adapter);
        tvItemName = findViewById(R.id.tv_item_name_good_stock_adapter);
        tvExpiryCount = findViewById(R.id.tv_piece_count_adapter);
        tvBatchCount = findViewById(R.id.tv_number_of_batches);
        tvBatchNumber = findViewById(R.id.tv_batch_number);
        tvExpDate = findViewById(R.id.tv_batch_date);
        tvInvoiceCount = findViewById(R.id.tv_invoice_number);
        tvExpDays = findViewById(R.id.tv_expire_days);
        tvCount = findViewById(R.id.tv_customer_count);
        rlPlus = findViewById(R.id.rl_actual_qty_plus_value);
        rlMinus = findViewById(R.id.rl_actual_qty_minus_values);
        llActualQty = findViewById(R.id.lin_actual_qty_spinner);
        etActualQty = findViewById(R.id.et_actual_qty);
        ivCheck = findViewById(R.id.iv_tc_checked_out_of_stock);
        tv_out_of_stock = findViewById(R.id.tv_out_of_stock);
        btSubmit = findViewById(R.id.btn_submit);
        new DismissKeyboard(this, findViewById(R.id.cc_pscc_parent));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("itemCode")) {
            itemCode = getIntent().getStringExtra("itemCode");
            itemName = getIntent().getStringExtra("itemName");
            itemId = getIntent().getStringExtra("itemId");
            batchCount= getIntent().getStringExtra("batchCount");
            itemTotExpiryCount= getIntent().getStringExtra("itemTotExpiryCount");
            days= getIntent().getStringExtra("days");
            expDate= getIntent().getStringExtra("expDate");
            expDays= getIntent().getStringExtra("expDays");
            batchNumber= getIntent().getStringExtra("batchNumber");
            invoiceCount= getIntent().getStringExtra("invoiceCount");
            customerId= getIntent().getStringExtra("customerId");
            NoOfBatches= getIntent().getStringExtra("NoOfBatches");
            batchUom= getIntent().getStringExtra("batchUom");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.expiry_alert)+" - "+getResources().getString(R.string.batch_detail));
        tvItemCode.setText(itemCode);
        tvItemName.setText(itemName);
        tvExpiryCount.setText(batchCount+" "+batchUom);
        tvBatchCount.setText(NoOfBatches);
        tvBatchNumber.setText(batchNumber);
        tvExpDate.setText(expDate);
        tvInvoiceCount.setText(invoiceCount);
        tvExpDays.setText(expDays);
    }
    @Override
    public void onBackPressed() {
        finish();
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }

    private void initCustomerRecyclerView() {
        rvExpiry = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        expiryAlertAdapter = new KPIItemExpiryBatchInvoiceListAdapter(this, expiryAlertDataModels);
        rvExpiry.setAdapter(expiryAlertAdapter);
    }
    private void setCustomerLayoutManager() {
        rvExpiry.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
            case SelectKPIBatchDetInvoicesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    expiryAlertDataModels.clear();
                    tvNodata.setVisibility(View.VISIBLE);
                    expiryAlertAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        expiryAlertDataModels.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelectKPIBatchDetInvoicesJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ExpiryAlertDataModel model = new ExpiryAlertDataModel();
                            model.setInvoiceNumber(res[i][0]);
                            model.setInvDate(res[i][1]);
                            model.setInvTime(res[i][2]);
                            model.setNumberOfInvoices(res[i][3]);
                            model.setItemUOM(res[i][4]);
                            expiryAlertDataModels.add(model);
                        }
                        expiryAlertAdapter.notifyDataSetChanged();
                        tvCount.setText(String.valueOf(expiryAlertDataModels.size()));
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(ConstantsNew.SelectKPIBatchDetInvoicesPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == SelectKPIBatchDetInvoicesTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( ConstantsNew.SelectKPIBatchDetInvoicesPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SelectKPIBatchDetInvoicesTag);
        }

    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}