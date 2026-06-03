package com.product.sfa.actionhistory.ahCouponIssuing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.CashTypeCouponFragment;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingListAdapter;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.itemexpiry.ExpiryAlertDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeader;
import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeaderKeys;
import static com.product.sfa.utils.volley.Constants.AHSelIssuedCouponHeaderTag;

public class AHIssuedCouponHeaderAcitvity extends AppCompatActivity implements  CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private String customer_id, transaction_id,cseID,fromPage;
    private RecyclerView rvCouponIssuingList;
    ImageView ivBack;
    TextView tvActivityTitle,tvCouponIssuingCount,tvNodata,tvCount;
    RelativeLayout rl_title,rlBack;
    View albView;
    LanguageManager languageManager;
    ProgressBar progressBar;
    private ArrayList<CustomerCouponDatamodel> coupon_collection_list = new ArrayList<>();
    private IssuedCouponListAdapter CouponIssuingAdapter;
    Animation fadeInAnimation;
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahissued_coupon_header_acitvity);
            cast();
            getIntentValues();
            initCouponIssuingRecyclerView();
            listeners();
            initValuesToViews();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        getIssuedData();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }

    }

    private void getIssuedData() {
        try{
            if(fromPage.equals("ah")){
                customer_id="";
                transaction_id="";
                cseID = "";
            }
            else{
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            }
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + AHSelIssuedCouponHeader)
                        .setTag(AHSelIssuedCouponHeaderTag)
                        .setListener(this)
                        .setKeys(AHSelIssuedCouponHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),customer_id,LoginSharedPref.getRouteId(),cseID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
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
    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        tvCouponIssuingCount = findViewById(R.id.tv_coupon_issuing_sales_job_home);
        rvCouponIssuingList = findViewById(R.id.rv_coupon_issuing_list_home);
        tvNodata = findViewById(R.id.tv_nodata_ar_collection_home_history);
        tvCount = findViewById(R.id.tv_coupon_issuing_sales_job_home);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.issued_coupons));
    }
    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }
    private void initCouponIssuingRecyclerView() {
        setCustomerLayoutManager();
        CouponIssuingAdapter = new IssuedCouponListAdapter(this,coupon_collection_list);
        rvCouponIssuingList.setAdapter(CouponIssuingAdapter);
    }
    private void setCustomerLayoutManager() {
        rvCouponIssuingList.setLayoutManager(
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
            case AHSelIssuedCouponHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    coupon_collection_list.clear();
                    tvNodata.setVisibility(View.VISIBLE);
                    CouponIssuingAdapter.notifyDataSetChanged();


                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        coupon_collection_list.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.AHSelIssuedCouponHeaderJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                            model.setTransactionId(res[i][0]);
                            model.setRetTransNumber(res[i][1]);
                            model.setCusId(res[i][2]);
                            model.setDate(res[i][3]);
                            model.setTime(res[i][4]);
                            model.setStatus(res[i][5]);
                            model.setCpm_Image(res[i][6]);
                            coupon_collection_list.add(model);
                        }
                        CouponIssuingAdapter.notifyDataSetChanged();
                        tvCount.setText(String.valueOf(coupon_collection_list.size()));
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.AHSelIssuedCouponHeader);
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
        if (tag == AHSelIssuedCouponHeaderTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.AHSelIssuedCouponHeader);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), AHSelIssuedCouponHeaderTag);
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