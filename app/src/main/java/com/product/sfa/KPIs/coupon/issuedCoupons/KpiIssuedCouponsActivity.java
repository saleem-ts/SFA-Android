package com.product.sfa.KPIs.coupon.issuedCoupons;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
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
import static com.product.sfa.utils.volley.Constants.SelKpiCouponIssuedCountKeys;
import static com.product.sfa.utils.volley.Constants.SelKpiCouponIssuedCountPHP;
import static com.product.sfa.utils.volley.Constants.SelKpiCouponIssuedCountTag;

public class KpiIssuedCouponsActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<CouponSalesDataModel> coupon_list=new ArrayList<>();
    private RecyclerView rvCoupons;
    private KpiIssuedCouponsAdapter couponAdapter;

    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    LanguageManager languageManager;
    View albView;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    SwipeRefreshLayout loadInSwipeRefresh;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_coupon_sales);
        cast();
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
        getDetailData();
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
    public void getDetailData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelKpiCouponIssuedCountPHP)
                    .setListener(this)
                    .setKeys(SelKpiCouponIssuedCountKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(SelKpiCouponIssuedCountTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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
                getDetailData();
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
        tvActivityTitle.setText(getResources().getString(R.string.KPI)+" - "+getResources().getString(R.string.issued_coupons));
    }
    private void initCouponRecyclerView() {
        try{
        rvCoupons = findViewById(R.id.rv_coupons);
        setCustomerLayoutManager();
        couponAdapter = new KpiIssuedCouponsAdapter(this,coupon_list);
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
            case SelKpiCouponIssuedCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelKpiCouponIssuedCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CouponSalesDataModel model = new CouponSalesDataModel();
                        model.setCouponName(res[i][0]);
                        model.setTotalCollected(res[i][1]);
                        model.setSold(res[i][2]);
                        model.setNotSold(res[i][3]);
                        model.setReturned(res[i][4]);
                        model.setCpmID(res[i][5]);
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
            case Constants.SelKpiCouponIssuedCountTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelKpiCouponIssuedCountTag, null);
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