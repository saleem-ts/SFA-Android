package com.product.sfa.KPIs.coupon.CouponRedeem;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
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
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelKpiCouponRedeemKeys;
import static com.product.sfa.utils.volley.Constants.SelKpiCouponRedeemPHP;
import static com.product.sfa.utils.volley.Constants.SelKpiCouponRedeemTag;

public class KpiCouponRedeemActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{

    private ArrayList<CustomerCouponDatamodel> coupon_list=new ArrayList<>();
    private List<CustomerCouponDatamodel> fullCouponList = new ArrayList<>();

    private RecyclerView rvCoupons;
    private KpiCouponRedeemAdapter couponAdapter;

    private Spinner spinnerCat;
    ArrayList<SpinnerDataModel> spinnerCatList;
    SpinnerAdapter SpinnerCatAdapter;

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
        setContentView(R.layout.activity_kpi_coupon_redeem);
        cast();
        listeners();
        initValuesToViews();
        initCouponRecyclerView();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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
        spinnerCat = findViewById(R.id.sp_sub_categories);
        spinnerCatList = new ArrayList<>();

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
                    .setUrl(URLNEW + SelKpiCouponRedeemPHP)
                    .setListener(this)
                    .setKeys(SelKpiCouponRedeemKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRotCompanyCode()})
                    .setTag(SelKpiCouponRedeemTag)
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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
        spinnerCat.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
                spinnerFilter(spinnerCatList.get(spinnerCat.getSelectedItemPosition()).getName());
//
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.redeemed_coupon));
    }
    private void initCouponRecyclerView() {
        try{
        rvCoupons = findViewById(R.id.rv_coupons);
        setCustomerLayoutManager();
        couponAdapter = new KpiCouponRedeemAdapter(this,coupon_list);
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
    private void spinnerFilter(String coupon) {

        List<CustomerCouponDatamodel> filteredList = new ArrayList<>();
        if (coupon.equalsIgnoreCase("All")) {
            filteredList.addAll(fullCouponList);
        }
        else {
            for (CustomerCouponDatamodel item : fullCouponList) {
                if (item.getCpm_Name().equalsIgnoreCase(coupon)) {
                    filteredList.add(item);
                }
            }
        }

        // Update the adapter list and refresh
        coupon_list.clear();
        coupon_list.addAll(filteredList);
        couponAdapter.notifyDataSetChanged();


        if (coupon_list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case SelKpiCouponRedeemTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelKpiCouponRedeemJson,
                            Constants.JSON_ARRAY_RESULT);
                    coupon_list.clear();
                    fullCouponList.clear();

                    Set<String> uniqueCouponNames = new LinkedHashSet<>();
                    for (int i = 0; i < res.length; i++) {
                        CustomerCouponDatamodel model = new CustomerCouponDatamodel();
                        if(languageManager.getLang().equals("en")) {
                            model.setCpm_Name(res[i][0]);
                        }else{
                            model.setCpm_Name(res[i][2]);

                        }
                        model.setLeaf(res[i][1]);
                        coupon_list.add(model);
                        fullCouponList.add(model);
                        uniqueCouponNames.add(res[i][0]);

                    }
                    couponAdapter.notifyDataSetChanged();

                    String[] sections = uniqueCouponNames.toArray(new String[0]);
                    spinnerCatList.clear();

                    SpinnerDataModel allModel = new SpinnerDataModel();
                    allModel.setName(getResources().getString(R.string.All));
                    allModel.setId("0");
                    spinnerCatList.add(allModel);

                    for (int i = 0; i < uniqueCouponNames.size(); i++) {
                        SpinnerDataModel model = new SpinnerDataModel();
                        model.setName(sections[i]);
                        model.setId(String.valueOf(i+1));
                        spinnerCatList.add(model);
                    }
                    SpinnerCatAdapter = new SpinnerAdapter(KpiCouponRedeemActivity.this, spinnerCatList);
                    spinnerCat.setAdapter(SpinnerCatAdapter);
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
            case Constants.SelKpiCouponRedeemTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.SelKpiCouponRedeemTag, null);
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