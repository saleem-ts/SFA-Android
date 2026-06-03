package com.product.sfa.KPIs.coupon.SecurityDeposit;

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
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SecurityDepositKpiKeys;
import static com.product.sfa.utils.volley.Constants.SecurityDepositKpiPHP;
import static com.product.sfa.utils.volley.Constants.SecurityDepositKpiTag;

public class KPISecurityDepositActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    private ArrayList<SecurityDepositDataModel> deposit_list=new ArrayList<>();
    private RecyclerView rvSecurity;
    private KPISecurityDepositAdapter kpiSecurityDepositAdapter;

    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    LanguageManager languageManager;
    View albView;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData,tvTotalAmount;
    SwipeRefreshLayout loadInSwipeRefresh;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpisecurity_deposit);
        cast();
        listeners();
        initValuesToViews();
        initSecurityRecyclerView();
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
        tvTotalAmount = findViewById(R.id.tv_security_deposit_collected_value);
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
                    .setUrl(URLNEW + SecurityDepositKpiPHP)
                    .setListener(this)
                    .setKeys(SecurityDepositKpiKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId()})
                    .setTag(SecurityDepositKpiTag)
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
        tvActivityTitle.setText(getResources().getString(R.string.KPI)+" - "+getResources().getString(R.string.security_deposit));
    }
    private void initSecurityRecyclerView() {

        try{
        rvSecurity = findViewById(R.id.rv_security_deposit);
        setCustomerLayoutManager();
        kpiSecurityDepositAdapter = new KPISecurityDepositAdapter(this,deposit_list);
        rvSecurity.setAdapter(kpiSecurityDepositAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvSecurity.setLayoutManager(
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
            case SecurityDepositKpiTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SecurityDepositKpiJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        SecurityDepositDataModel model = new SecurityDepositDataModel();
                        model.setCouponCode(res[i][8]);
                        model.setCusCode(res[i][5]);
                        if(languageManager.getLang().equals("en"))
                            model.setCusName(res[i][6]);
                        else
                            model.setCusName(res[i][10]);
                        model.setDateTime(res[i][9]);
                        model.setDepositAmount(res[i][3]);

                        deposit_list.add(model);
                    }
                    if (res.length > 0) {
                        String totalAmount = res[0][0];
                        tvTotalAmount.setText(totalAmount);
                    }
                    kpiSecurityDepositAdapter.notifyDataSetChanged();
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
        switch (String.valueOf(tag)) {
            case SecurityDepositKpiTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), SecurityDepositKpiTag, null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }
    }
    private void clearData() {
        deposit_list.clear();
        kpiSecurityDepositAdapter.notifyDataSetChanged();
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