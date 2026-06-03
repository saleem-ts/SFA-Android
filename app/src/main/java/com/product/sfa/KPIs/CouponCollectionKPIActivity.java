package com.product.sfa.KPIs;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.coupon.issuedCoupons.CouponSalesDataModel;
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
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionHeaderPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionHeaderTag;

public class CouponCollectionKPIActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<CouponSalesDataModel> coupon_list=new ArrayList<>();
    private RecyclerView rvCoupons;
    private CouponCollectionKPIAdapter couponAdapter;

    RelativeLayout rl_title,rlBack;
    View albView;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData,tvtotal_count,tvcoll_count,tvno_colle_count;

    LanguageManager languageManager;
    public ProgressBar progressBar;
    String collectedcount,notcollected;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon_collection_kpiactivity);
        cast();
        getintentvalues();
        Initvaluestoview();
        initRecyclerview();
        getitemdata();
        listeners();
        
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });    }

    private void getitemdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponCollectionHeaderPHP)
                    .setListener(this)
                    .setKeys(SelCouponCollectionHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(SelCouponCollectionHeaderTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }

    private void initRecyclerview() {
        rvCoupons = findViewById(R.id.rv_items_collection);
        setCustomerLayoutManager();
        couponAdapter = new CouponCollectionKPIAdapter(this,coupon_list);
        rvCoupons.setAdapter(couponAdapter);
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

    private void Initvaluestoview() {
        tvActivityTitle.setText(getResources().getString(R.string.coupon_collection));
        tvcoll_count.setText(collectedcount);
        tvno_colle_count.setText(notcollected);

    }

    private void getintentvalues() {
        if (getIntent().hasExtra("collectedcount")) {
            collectedcount = getIntent().getStringExtra("collectedcount");
            notcollected = getIntent().getStringExtra("notcollected");
        }
        else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_collection);
        tvtotal_count = findViewById(R.id.tv_label_order_report_count);
        tvno_colle_count = findViewById(R.id.tv_order_request_quotation_value);
        tvcoll_count = findViewById(R.id.tv_order_request_sales_order);
        rl_title = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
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
            case SelCouponCollectionHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    tvtotal_count.setText("0");

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCouponCollectionHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CouponSalesDataModel model = new CouponSalesDataModel();
                        model.setTransID(res[i][0]);
                        model.setDate(res[i][1]);
                        model.setStatus(res[i][2]);
                        coupon_list.add(model);
                    }
                    tvNoData.setVisibility(View.GONE);
                    tvtotal_count.setText(String.valueOf(coupon_list.size()));

                    couponAdapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}