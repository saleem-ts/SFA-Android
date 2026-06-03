package com.product.sfa.actionhistory.ahCouponRedeem;

import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailTag;


public class AHCouponRedeemLeafActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    ImageView ivBack,ivImage;
    RelativeLayout rlReason,rlTitle, rlBack;
    TextView tvItemName, tvActivityTitle, tvNoData,tvAvailableQty,tvRedeemQty,tvCollectedQty;
    View albView;
    Button btnDone;
    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();
    private AHCouponRedeemLeafAdapter customerLeafAdapter;
    private RecyclerView rvItems;
    Animation fadeInAnimation;
    private String couponName, transaction_id,count,couponid,customer_id,couponImage,Qty;
    String Checked  = "N";
    ImageView iv_un_checked;
    public ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;

    CustomerDataModel cusData;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcoupon_redeem_leaf);
            getIntentValues();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            listener();
            setItemDataofCoupon();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void setItemDataofCoupon() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHSelCouponRedeemedDetailPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponRedeemedDetailKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),couponid})
                        .setTag(AHSelCouponRedeemedDetailTag)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void getIntentValues() {
        if (getIntent().hasExtra("invoiceid")) {
            couponid = getIntent().getStringExtra("invoiceid");
        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }
    private void initCouponSalesRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        customerLeafAdapter = new AHCouponRedeemLeafAdapter(this, item_list);
        rvItems.setAdapter(customerLeafAdapter);
    }
    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.sales_coupon);
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rlReason = findViewById(R.id.rl_reason_serial);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvItemName = findViewById(R.id.tv_item_name);
        tvAvailableQty = findViewById(R.id.tv_available_qty);
        progressBar = new ProgressBar(this);
        tvRedeemQty = findViewById(R.id.tv_qty);
        iv_un_checked = findViewById(R.id.iv_must_sell);
        tvCollectedQty = findViewById(R.id.coll_qty);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        ivImage = findViewById(R.id.iv_item);
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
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
            case AHSelCouponRedeemedDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
//                    tvNodata.setVisibility(View.VISIBLE);
                } else {
                    try {
//                        tvNodata.setVisibility(View.GONE);
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

//                        String[][] itemRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_ItemKeys, Constants.JSON_ARRAY_RESULT);
                        String[][] leafRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_LeafKeys, Constants.JSON_ARRAY_LEAFDETAIL);

                        for (int i = 0; i < leafRes.length; i++) {
                            CouponRedeemDataModel model = new CouponRedeemDataModel();

                            if (i < leafRes.length) {
                                model.setBookID(leafRes[i][0]);
                                model.setBookNumber(leafRes[i][1]);
                                model.setLeafID(leafRes[i][2]);
                                model.setLeafNumber(leafRes[i][3]);
                            }

                            item_list.add(model);
                        }
                        customerLeafAdapter.notifyDataSetChanged();
//                        tvcount.setText(String.valueOf(expiryAlertDataModels.size()));
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();

                    }

                }
                break;
            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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