package com.product.sfa.KPIs.coupon.issuedCoupons;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailNotIssuedJson;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailNotIssuedKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailNotIssuedPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailNotIssuedTag;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailReturnedJson;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailReturnedKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailReturnedPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailReturnedTag;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailIssuedJson;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailIssuedKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailIssuedPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailIssuedTag;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailTotalCollectedJson;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailTotalCollectedKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailTotalCollectedPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponDetailTotalCollectedTag;

public class KpiIssuedCouponsDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<CustomerCouponDatamodel> coupon_list=new ArrayList<>();
    private RecyclerView rvCoupons;
    private KpiIssuedCouponsDetailAdapter couponAdapter;

    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    LanguageManager languageManager;
    View albView;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    SwipeRefreshLayout loadInSwipeRefresh;
    String flag,couponId;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_coupon_sales_detail);
        cast();
        getIntentValues();
        listeners();
        initValuesToViews();
        initCouponRecyclerView();
        } catch (Exception ex) {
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
        clearData();
        if(flag.equals("total"))
            getTotalCollectionData();
        else if(flag.equals("sold"))
            getIssuedData();
        else if(flag.equals("notsold"))
            getNotIssuedData();
        else if(flag.equals("returned"))
            getReturnedData();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("couponId")) {
            couponId = getIntent().getStringExtra("couponId");
            flag = getIntent().getStringExtra("flag");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_coupon_home);
        rl_title = albView.findViewById(R.id.rl_title);
        loadInSwipeRefresh = findViewById(R.id.sr_refresh_layout);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    public void getTotalCollectionData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponDetailTotalCollectedPHP)
                    .setListener(this)
                    .setKeys(SelCouponDetailTotalCollectedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),couponId})
                    .setTag(SelCouponDetailTotalCollectedTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    public void getIssuedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponDetailIssuedPHP)
                    .setListener(this)
                    .setKeys(SelCouponDetailIssuedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),couponId})
                    .setTag(SelCouponDetailIssuedTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    public void getNotIssuedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponDetailNotIssuedPHP)
                    .setListener(this)
                    .setKeys(SelCouponDetailNotIssuedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),couponId})
                    .setTag(SelCouponDetailNotIssuedTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    public void getReturnedData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponDetailReturnedPHP)
                    .setListener(this)
                    .setKeys(SelCouponDetailReturnedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode(),couponId})
                    .setTag(SelCouponDetailReturnedTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }

    private void listeners() {

        try{
        rlBack.setOnClickListener(view -> {
            finish();

        });

        loadInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                clearData();
                if(flag.equals("total"))
                    getTotalCollectionData();
                else if(flag.equals("sold"))
                    getIssuedData();
                else if(flag.equals("notsold"))
                    getNotIssuedData();
                else if(flag.equals("returned"))
                    getReturnedData();
                loadInSwipeRefresh.setRefreshing(false);
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initValuesToViews() {

        try{


        if(flag.equals("total"))
            tvActivityTitle.setText(getResources().getString(R.string.total_collected_coupons));
        else if(flag.equals("sold"))
            tvActivityTitle.setText(getResources().getString(R.string.issued_coupons));
        else if(flag.equals("notsold"))
            tvActivityTitle.setText(getResources().getString(R.string.not_issued_coupons));
        else if(flag.equals("returned"))
            tvActivityTitle.setText(getResources().getString(R.string.returned_coupons));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initCouponRecyclerView() {
        try{
        rvCoupons = findViewById(R.id.rv_coupons);
        setCustomerLayoutManager();
        couponAdapter = new KpiIssuedCouponsDetailAdapter(this,coupon_list);
        rvCoupons.setAdapter(couponAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvCoupons.setLayoutManager(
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
        try{
        switch (String.valueOf(tag)) {
            case SelCouponDetailTotalCollectedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, SelCouponDetailTotalCollectedJson,
                            Constants.JSON_ARRAY_RESULT);
                    coupon_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        CustomerCouponDatamodel model = new CustomerCouponDatamodel();

                        if(languageManager.getLang().equals("en")) {
                            model.setCpm_Name(res[i][0]);
                        }else{
                            model.setCpm_Name(res[i][2]);

                        }
                        model.setBookname(res[i][1]);
                        coupon_list.add(model);
                    }
                    couponAdapter.notifyDataSetChanged();

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;
            case SelCouponDetailIssuedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);


                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, SelCouponDetailIssuedJson,
                            Constants.JSON_ARRAY_RESULT);
                    coupon_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                        if(languageManager.getLang().equals("en")) {
                            model.setCpm_Name(res[i][0]);
                        }else{
                            model.setCpm_Name(res[i][2]);

                        }
                        model.setBookname(res[i][1]);
                        coupon_list.add(model);
                    }
                    couponAdapter.notifyDataSetChanged();

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;
            case SelCouponDetailNotIssuedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, SelCouponDetailNotIssuedJson,
                            Constants.JSON_ARRAY_RESULT);
                    coupon_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                        if(languageManager.getLang().equals("en")) {
                            model.setCpm_Name(res[i][0]);
                        }else{
                            model.setCpm_Name(res[i][2]);

                        }
                        model.setBookname(res[i][1]);
                        coupon_list.add(model);

                    }
                    couponAdapter.notifyDataSetChanged();

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;
            case SelCouponDetailReturnedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, SelCouponDetailReturnedJson,
                            Constants.JSON_ARRAY_RESULT);
                    coupon_list.clear();

                    for (int i = 0; i < res.length; i++) {
                        CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                        if(languageManager.getLang().equals("en")) {
                            model.setCpm_Name(res[i][0]);
                        }else{
                            model.setCpm_Name(res[i][2]);

                        } model.setBookname(res[i][1]);
                        coupon_list.add(model);

                    }
                    couponAdapter.notifyDataSetChanged();

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.SelCouponDetailTotalCollectedTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelCouponDetailTotalCollectedTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.SelCouponDetailIssuedTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelCouponDetailIssuedTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.SelCouponDetailNotIssuedTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelCouponDetailNotIssuedTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
            case Constants.SelCouponDetailReturnedTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelCouponDetailReturnedTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
    private void clearData() {
        coupon_list.clear();
        couponAdapter.notifyDataSetChanged();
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