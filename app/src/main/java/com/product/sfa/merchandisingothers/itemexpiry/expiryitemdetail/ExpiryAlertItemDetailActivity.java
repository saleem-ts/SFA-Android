package com.product.sfa.merchandisingothers.itemexpiry.expiryitemdetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertAdapter;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetBatchDetailsExpiryNotifyKeys;
import static com.product.sfa.utils.volley.Constants.GetBatchDetailsExpiryNotifyPHP;
import static com.product.sfa.utils.volley.Constants.GetBatchDetailsExpiryNotifyTag;
import static com.product.sfa.utils.volley.Constants.GetSalesBatchExpiryNotifyKeys;
import static com.product.sfa.utils.volley.Constants.GetSalesBatchExpiryNotifyPHP;
import static com.product.sfa.utils.volley.Constants.GetSalesBatchExpiryNotifyTag;

public class ExpiryAlertItemDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    ArrayList<ExpiryAlertDataModel> expiryAlertDataModels = new ArrayList<>();
    private RecyclerView rvExpiry;
    TextView tvActivityTitle, tvNodata,tvCount,tvItemCode,tvItemName,tvExpiryCount,tvBatchCount;
    RelativeLayout rl_title,rlBack;
    ImageView ivBack;
    View albView;
    ProgressBar progressBar;
    private ExpiryAlertBatchListingAdapter expiryAlertAdapter;
    private LogFile logFile;
    Animation fadeInAnimation;

    String itemCode,itemName,itemId,batchCount,itemCount,days,customerId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expiry_alert_item_detail);
        getIntentValues();
        cast();
        listener();
        initValuesToViews();
        initCustomerRecyclerView();
    }
    @Override
    protected void onResume() {
        super.onResume();
        getBatchData();

    }

    private void getBatchData() {
        if (!(isFinishing()) && !progressBar.isShowing()) {
            progressBar.setCancelable(false);
            progressBar.show();
        }
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetBatchDetailsExpiryNotifyPHP)
                    .setTag(GetBatchDetailsExpiryNotifyTag)
                    .setListener(this)
                    .setKeys(GetBatchDetailsExpiryNotifyKeys)
                    .setValues(new String[]{days,customerId,itemId})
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
        tvCount = findViewById(R.id.tv_customer_count);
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
            itemCount= getIntent().getStringExtra("itemCount");
            days= getIntent().getStringExtra("days");
            customerId= getIntent().getStringExtra("customerId");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.expiry_alert)+" - "+getResources().getString(R.string.item_detail));
        tvItemCode.setText(itemCode);
        tvItemName.setText(itemName);
        tvExpiryCount.setText(itemCount);
        tvBatchCount.setText(batchCount);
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
        expiryAlertAdapter = new ExpiryAlertBatchListingAdapter(this, expiryAlertDataModels,days,customerId);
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
            case GetBatchDetailsExpiryNotifyTag: {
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
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetBatchDetailsExpiryNotifyJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ExpiryAlertDataModel model = new ExpiryAlertDataModel();
                            model.setItemCode(res[i][0]);
                            model.setBatchCode(res[i][1]);
                            model.setBatchCount(res[i][2]);
                            model.setItemUOM(res[i][3]);
                            model.setTotalPieces(res[i][4]);
                            model.setExpDate(res[i][5]);
                            model.setExpDays(res[i][6]);
                            model.setNumberOfInvoices(res[i][7]);
                            model.setItemId(res[i][8]);
                            model.setItemName(res[i][9]);
                            model.setNumberOfBatches(res[i][10]);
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
                            logFile.generateHeadLineLog(Constants.GetBatchDetailsExpiryNotifyPHP);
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
        if (tag == GetBatchDetailsExpiryNotifyTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetBatchDetailsExpiryNotifyPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetBatchDetailsExpiryNotifyTag);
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