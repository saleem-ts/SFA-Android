package com.product.sfa.customer.customeroperation.customerprofile.securityDeposit;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabItem;
import com.google.android.material.tabs.TabLayout;
import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanTransferViewPager;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.master.CouponSecurityHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderPHP;
import static com.product.sfa.utils.volley.Constants.GetCouponSecurityHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobRequiredPartsTag;

public class SecurityDepostHeaderActivity extends AppCompatActivity implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    TabLayout tabLayout;
    TabItem tabItem1, tabItem2;
    VanToVanTransferViewPager viewPager;
    ImageView ivBack,ivMenu;
    TextView currAvailableDeposit , currentRBStock,tvActivityTitle;
    SecurityDepositHeaderAdapter pageAdapter;
    RelativeLayout rlTitle,rlPdf,rlBack;
    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    ArrayList<SecurityDepositArrayList> invProductListNew = new ArrayList<>();
    String customer_id,isPage;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CouponSecurityHeaderTableAdapter.init(this);
            setContentView(R.layout.activity_security_depost_header);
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

            pageAdapter = new SecurityDepositHeaderAdapter(getSupportFragmentManager(), tabLayout.getTabCount(), customer_id);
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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            isPage = getIntent().getStringExtra("isPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void setInitHeaderData() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetCouponSecurityHeaderPHP)
                    .setTag(GetCouponSecurityHeaderTag)
                    .setListener(this)
                    .setKeys(GetCouponSecurityHeaderKeys)
                    .setValues(new String[]{
                            "0"
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }
    private void SecurityDepositCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetCouponSecurityDetailsPHP)
                    .setTag(Constants.GetCouponSecurityDetailsTag)
                    .setKeys(Constants.GetCouponSecurityDetailsKeys)
                    .setValues(new String[]{customer_id})
                    // .setValues(new String[]{"557", "", "1", getString(R.string.datakey)})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityDetailsTag, null);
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
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {

                case GetCouponSecurityHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        CouponSecurityHeaderTableAdapter.deleteCustomerData();

                    } else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            CouponSecurityHeaderTableAdapter.insertData(String.valueOf(resultArray));
                            currAvailableDeposit.setText(CouponSecurityHeaderTableAdapter.getCurrAvailableDeposit(customer_id));
                            currentRBStock.setText(CouponSecurityHeaderTableAdapter.getRBStockValue(customer_id));
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }
                break;
                case Constants.GetCouponSecurityDetailsTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        invProductListNew.clear();


                    } else {

                        invProductListNew.clear();
//                    securityDepositAdapter.notifyDataSetChanged();
                        handleResponseLoadInDetail(response);
                    }

                    break;
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void handleResponseLoadInDetail(String response) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCouponSecurityDetailsJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                invProductListNew.clear();
                int i = 0;
                for (String[] re : res) {
                    SecurityDepositArrayList model = new SecurityDepositArrayList();
                    //model.setPrdId(re[0]);
                    model.setPrdCode(re[2]);
                    model.setPrdName(re[3]);
                    model.setDepositValue(re[4]);
                    model.setQuantity(re[5]);
                    model.setLineTotal(re[6]);
                    invProductListNew.add(model);


                }
//                securityDepositAdapter.notifyDataSetChanged();
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()){
                    progressBar.dismiss();
                }

            }
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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