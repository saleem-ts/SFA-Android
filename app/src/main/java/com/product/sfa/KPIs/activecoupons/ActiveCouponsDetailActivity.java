package com.product.sfa.KPIs.activecoupons;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositArrayList;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositHeaderAdapter;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceHeaderActivity;
import com.product.sfa.merchandisingothers.SpecialPrice.SpecialPriceItemSelectionActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;
import static com.product.sfa.utils.volley.Constants.KPISelectCouponCustomersTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelSecurityDepositHeaderCountKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelSecurityDepositHeaderCountPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelSecurityDepositHeaderCountTag;

public class ActiveCouponsDetailActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    VanToVanTransferViewPager viewPager;
    ImageView ivBack,ivMenu;
    CardView cvspinner;
    TextView currAvailableDeposit , currentRBStock,tvActivityTitle,tvcustomer;
    SecurityDepositHeaderAdapter pageAdapter;
    RelativeLayout rlTitle,rlPdf,rlBack;
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    ArrayList<SecurityDepositArrayList> invProductListNew = new ArrayList<>();
    String customer_id,isPage,cuscode,cusname;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CouponSecurityHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_active_coupon_detail);
        getIntentValues();
        setInitHeaderData();
        tabLayout = (TabLayout) findViewById(R.id.tablayout1);
        tabItem1 = (TabItem) findViewById(R.id.tab1);
        tabItem2 = (TabItem) findViewById(R.id.tab2);
        viewPager = (VanToVanTransferViewPager) findViewById(R.id.vpager);
        ivBack = findViewById(R.id.iv_back);
        rlBack = findViewById(R.id.rl_back);
        tvActivityTitle = findViewById(R.id.tv_activity_title);
        rlTitle = findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        currAvailableDeposit = findViewById(R.id.Current_Available_Deposit);
        currentRBStock = findViewById(R.id.Current_RB_Stock_Value);
        cvspinner = findViewById(R.id.cv_spinner_outlet);
        tvcustomer = findViewById(R.id.tv_route);

        pageAdapter = new SecurityDepositHeaderAdapter(getSupportFragmentManager(), tabLayout.getTabCount(),customer_id);
        viewPager.setAdapter(pageAdapter);
        viewPager.setSwipeable(false);

        tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());

                if (tab.getPosition() == 0 || tab.getPosition() == 1)
                    pageAdapter.notifyDataSetChanged();
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }

        });

        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        //listen for scroll or page change
        listeners();
        initValuesToViews();

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            cuscode = getIntent().getStringExtra("customer_code");
            cusname = getIntent().getStringExtra("customer_name");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void setInitHeaderData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + SelSecurityDepositHeaderCountPHP)
                    .setTag(SelSecurityDepositHeaderCountTag)
                    .setListener(this)
                    .setKeys(SelSecurityDepositHeaderCountKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getRouteId(),customer_id
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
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

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Security_Deposit_Details));
        tvcustomer.setText(cuscode +"-" + cusname);
//        currAvailableDeposit .setText(CouponSecurityHeaderTableAdapter.getCurrAvailableDeposit(customer_id));
//        currentRBStock .setText(CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id));
    }

    private void listeners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        cvspinner.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActiveCouponsDetailActivity.this, ActivecouponcustomersActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("fromPage", fromPage);
                startActivity(intent);
            }
        });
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
            case SelSecurityDepositHeaderCountTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelSecurityDepositHeaderCountJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        SecurityDepositArrayList model = new SecurityDepositArrayList();
                        //model.setPrdId(re[0]);
                        currAvailableDeposit.setText(res[i][2]);
                        currentRBStock.setText(res[i][3]);
//                        model.setPrdName(res[i][3]);
//                        model.setDepositValue(res[i][4]);
//                        model.setQuantity(res[i][5]);
//                        model.setLineTotal(res[i][6]);
//                        invProductListNew.add(model);


                    }
//                    tv_customer_count.setText(String.valueOf(customer_list.size()));
//                    customerListAdapter.notifyDataSetChanged();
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
            case GetCouponSecurityHeaderTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok),"", Constants.GetCouponSecurityHeaderTag, null);

                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }

    }
}