package com.product.sfa.actionhistory.ahCouponRedeem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponDatamodel;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponSalesActivity;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottlesSalesActivity;
import com.product.sfa.customer.customeroperation.customercoupon.ReturnEmptyBottlesSalesAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.ReturnEmptyBottleApprovalTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailKeys;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailPhp;
import static com.product.sfa.utils.volley.Constants.AHSelCouponRedeemedDetailTag;

public class AHCouponRedeemBottleActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCouponName, tvActivityTitle, tvCouponCount, tvNoData,tvCollectedQty;
    View albView;
    Button btnDone,btnApprove;
    String couponid,customer_id,transaction_id,count,Qty;
    private LogFile logFile;
    private ArrayList<SalesHeaderDataModel> item_header_list = new ArrayList<>();
    LoadInHomeIntentParcelable loadInHomeIntentParcelable;
    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();

    private AHCouponRedeemBottleAdapter customerCouponSalesAdapter;
    private RecyclerView rvItems;
    private String couponName,couponImage;
    Animation fadeInAnimation;
    public ProgressBar progressBar;
    CustomerDataModel cusData;

    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahcoupon_redeem_bottle);
            getIntentValue();
            cast();
            initValuesToViews();
            initCouponSalesRecyclerView();
            GetReturnItemDetails();
            listener();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void GetReturnItemDetails() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + AHSelCouponRedeemedDetailPhp)
                        .setListener(this)
                        .setKeys(AHSelCouponRedeemedDetailKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), couponid})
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

    private void listener() {
        rlBack.setOnClickListener(view -> {

            finish();
        });}
    private void getIntentValue() {
        if (getIntent().hasExtra("couponid")) {

            couponid = getIntent().getStringExtra("couponid");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.Return_Empty_Bottles);

    }
    private void initCouponSalesRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        customerCouponSalesAdapter = new AHCouponRedeemBottleAdapter(this, item_list);
        rvItems.setAdapter(customerCouponSalesAdapter);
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



    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvCouponName = findViewById(R.id.tv_coupon_name);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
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
            case AHSelCouponRedeemedDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    try {
//                        tvNodata.setVisibility(View.GONE);
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

//                        String[][] itemRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_ItemKeys, Constants.JSON_ARRAY_RESULT);
//                        String[][] leafRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_LeafKeys, Constants.JSON_ARRAY_LEAFDETAIL);
                        String[][] bottleRes = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponRedeemedDetail_BottleKeys, Constants.JSON_ARRAY_BOTTLEDETAIL);


                        for (int i = 0; i < bottleRes.length; i++) {
                            CouponRedeemDataModel model = new CouponRedeemDataModel();

                            model.setBottleID(bottleRes[i][3]);
                            model.setBottleName(bottleRes[i][1]);
                            model.setBottleQty(bottleRes[i][2]);

                            item_list.add(model);
                        }
                        customerCouponSalesAdapter.notifyDataSetChanged();
                        tvNoData.setVisibility(View.GONE);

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