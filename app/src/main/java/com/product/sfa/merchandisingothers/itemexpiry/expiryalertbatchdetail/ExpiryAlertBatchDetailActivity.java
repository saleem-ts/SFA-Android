package com.product.sfa.merchandisingothers.itemexpiry.expiryalertbatchdetail;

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
import com.product.sfa.customer.customerlist.AddNewCustomerActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestDataModel;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.merchandisingothers.itemexpiry.expiryitemdetail.ExpiryAlertBatchListingAdapter;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.NewRequestTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetClosedRequestResponseTag;
import static com.product.sfa.utils.volley.Constants.GetInvoiceDetailsExpiryTag;
import static com.product.sfa.utils.volley.Constants.InsActualQtyExpiryAlertTag;
import static com.product.sfa.utils.volley.Constants.SelOpportunityCustomerTypeTag;


public class ExpiryAlertBatchDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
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
    private ExpiryAlertInvoiceListingAdapter expiryAlertAdapter;
    private LogFile logFile;
    Animation fadeInAnimation;
    String expDate,expDays,batchNumber,invoiceCount,itemCode,itemName,itemId,batchCount,itemTotExpiryCount,days,customerId,NoOfBatches,batchUom;
    private boolean isChecked = false; // toggle state
    Button btSubmit;
    String ActQty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expiry_alert_batch_detail);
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
                    .setUrl(MyApplication.URLNEW + Constants.GetInvoiceDetailsExpiryPHP)
                    .setTag(GetInvoiceDetailsExpiryTag)
                    .setListener(this)
                    .setKeys(Constants.GetInvoiceDetailsExpiryKeys)
                    .setValues(new String[]{days,customerId,itemId,batchNumber})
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
        btSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    showAlertDialog("", getResources().getString(R.string.do_you_want_to_submit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "save");

            }
        });
        rlPlus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {

                    if (etActualQty.getText().length() > 0) {
                        int val = Integer.parseInt(etActualQty.getText().toString());

                        val = val + 1;
                        etActualQty.setText(String.valueOf(val));
                        etActualQty.setSelection(etActualQty.getText().length());
                    }
                    else {
                    etActualQty.setText("0");
                    }
                }
            }
        });
        rlMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                {

                    if (etActualQty.getText().length() > 0) {
                        if (Integer.parseInt(etActualQty.getText().toString().trim()) != 0) {
                            int val = Integer.parseInt(etActualQty.getText().toString());
                            val = val - 1;
                            etActualQty.setText(String.valueOf(val));
                            etActualQty.setSelection(etActualQty.getText().length());

                        }
                    } else {
                        etActualQty.setText("");
                    }

                }
            }
        });
        // Clear and set to 0 when clicked

        etActualQty.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                etActualQty.setText("0");
                etActualQty.setSelection(etActualQty.getText().length()); // move cursor to end
            }
        });

        // Remove leading zeros while typing

        etActualQty.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                // no-op
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                // no-op
            }

            @Override
            public void afterTextChanged(Editable s) {
                String input = s.toString();

                // Avoid recursion and keep at least one digit
                if (input.length() > 1 && input.startsWith("0")) {
                    String trimmed = input.replaceFirst("^0+(?!$)", ""); // remove leading zeros
                    etActualQty.setText(trimmed);
                    etActualQty.setSelection(trimmed.length()); // move cursor to end
                }
            }
        });
        // Shared toggle listener
        View.OnClickListener toggleListener = view -> {
            isChecked = !isChecked;

            if (isChecked) {
                ivCheck.setImageResource(R.drawable.checked);
                setLayoutEnabled(llActualQty, false);
            } else {
                ivCheck.setImageResource(R.drawable.unchecked);
                setLayoutEnabled(llActualQty, true);
            }
        };

        // Apply to both views
        ivCheck.setOnClickListener(toggleListener);
        tv_out_of_stock.setOnClickListener(toggleListener); // the TextView saying "Out of Stock"
    }
    private void setLayoutEnabled(ViewGroup layout, boolean enabled) {
        layout.setEnabled(enabled);
        layout.setAlpha(enabled ? 1.0f : 0.5f); // optional: visually dim when disabled
        etActualQty.setText("0");

        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(enabled);
            if (child instanceof ViewGroup) {
                setLayoutEnabled((ViewGroup) child, enabled); // recursively disable children
            }
        }
    }
    private void initCustomerRecyclerView() {
        rvExpiry = findViewById(R.id.rv_customers_ar_collection_home_history);
        setCustomerLayoutManager();
        expiryAlertAdapter = new ExpiryAlertInvoiceListingAdapter(this, expiryAlertDataModels);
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
    public void uploadQty() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.InsActualQtyExpiryAlertPHP)
                    .setKeys(Constants.InsActualQtyExpiryAlertRequestsKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),batchNumber,ActQty})
                    .setListener(this)
                    .setTag(InsActualQtyExpiryAlertTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            if(isChecked)
                ActQty="0";
            else
                ActQty=String.valueOf(etActualQty.getText());

            uploadQty();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetInvoiceDetailsExpiryTag: {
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
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvoiceDetailsExpiryJson,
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
                            logFile.generateHeadLineLog(Constants.GetInvoiceDetailsExpiryPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;
            case InsActualQtyExpiryAlertTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsActualQtyExpiryAlertJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (Integer.parseInt(res[0][0]) > 0) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        etActualQty.setText("0");
                        ivCheck.setImageResource(R.drawable.unchecked);
                        Toast.makeText(ExpiryAlertBatchDetailActivity.this, getResources().getString(R.string.successfully_updated), Toast.LENGTH_SHORT).show();
                    }
                    else {
                        etActualQty.setText("0");
                        ivCheck.setImageResource(R.drawable.unchecked);
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "");
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                }
            }
            break;

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetInvoiceDetailsExpiryTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetInvoiceDetailsExpiryPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvoiceDetailsExpiryTag);
        }
        else if (tag == InsActualQtyExpiryAlertTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsActualQtyExpiryAlertPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), InsActualQtyExpiryAlertTag);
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
}